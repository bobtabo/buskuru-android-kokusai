/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.parse;

/* $Id: TimeTableStationParser.java 138 2014-05-14 03:53:09Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 時刻表／バス停HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 138 $ $Date: 2014-05-14 12:53:09 +0900 (水, 14 5 2014) $
 */
public class TimeTableStationParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		Map<String, String> result = null;
		try {
			int start = html
					.indexOf("<table border=\"0\" cellspacing=\"0\" cellpadding=\"0\" class=\"list_Table\">");
			int end = html.indexOf("</table>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</table>".length());
				html = html.replaceAll("    ", "");
				html = html.replaceAll("  ", " ");
				html = html.replaceAll("　", "");
				html = html.replaceAll("<b>", "");
				html = html.replaceAll("</b>", "");
				html = html.replaceAll("<br>", "");
				html = html.replaceAll("\t", "");
				html = html.replaceAll("\n", "");
				html = html
						.replaceAll(
								"<tr><td align=\"left\"><p class=\"fontGreen_komidashi01\">停留所名</p></td><td align=\"left\"><p class=\"fontGreen_komidashi01\">停留所読み</p></td></tr>",
								"");
				html = html.replaceAll("nowrap=\"nowrap\"", "");
				html = html.replaceAll("<span class=\"list-link\">", "");
				html = html.replaceAll("</span>", "");
				html = html.replaceAll("<tbody>", "");
				html = html.replaceAll("</tbody>", "");
				html = html.replaceAll("  ", "");
				html = html.replaceAll("<tr> ", "<tr>");
				html = html.replaceAll("</td> ", "</td>");
				html = html
						.replaceAll(
								"<tr><td align=\"left\"><p class=\"fontGreen_komidashi01\">停留所名</p></td><td align=\"left\"><p class=\"fontGreen_komidashi01\">停留所読み</p></td></tr>",
								"");
				result = htmlCleaner(html);
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * HTMLを解析し、バス停マップを作成します。
	 * 
	 * @param html
	 *            HTML
	 * @return バス停マップ
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings("unchecked")
	protected Map<String, String> htmlCleaner(String html) throws MalformedURLException,
			IOException {
		Map<String, String> result = new LinkedHashMap<String, String>();

		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> trList = tagNode.getElementListByName("tr", true);
		for (TagNode tr : trList) {
			List<TagNode> tdList = tr.getElementListByName("td", true);
			List<TagNode> aList = tdList.get(0).getElementListByName("a", false);

			result.put(aList.get(0).getAttributeByName("href").replaceFirst("../", ""), aList
					.get(0).getText().toString());
		}

		return result;
	}
}
