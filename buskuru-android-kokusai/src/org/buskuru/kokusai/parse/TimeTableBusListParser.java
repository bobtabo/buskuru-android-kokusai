/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.parse;

/* $Id: TimeTableBusListParser.java 155 2014-05-18 10:35:45Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.kokusai.util.CollectionUtil;
import org.buskuru.kokusai.util.StringUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 時刻表／バスリストHTMLを解析するクラスです。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 155 $ $Date: 2014-05-18 19:35:45 +0900 (日, 18 5 2014) $
 */
public class TimeTableBusListParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Map<String, String>> parseList(String html) {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		try {
			int start = html
					.indexOf("<table border=\"0\" cellspacing=\"0\" cellpadding=\"0\" class=\"destlist_Table\">");
			int end = html.indexOf("</table>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</table>".length());
				html = html.replaceAll("<tbody>", "");
				html = html.replaceAll("</tbody>", "");
				html = html.replaceAll(" nowrap=\"norwap\"", "");
				html = html.replaceAll("<td><p class=\"fontGreen_komidashi01\">系統</p></td>", "");
				html = html.replaceAll("<td><p class=\"fontGreen_komidashi01\">行き先</p></td>", "");
				html = html.replaceAll("<span class=\"list-link\">", "");
				html = html.replaceAll("</span>", "");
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
	 * @return バス停マップのリスト
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings({ "unchecked" })
	protected List<Map<String, String>> htmlCleaner(String html) throws MalformedURLException,
			IOException {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();

		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> trList = tagNode.getElementListByName("tr", true);
		for (TagNode tr : trList) {
			List<TagNode> tdList = tr.getElementListByName("td", true);
			if (CollectionUtil.isNotEmpty(tdList)) {
				String link = null;

				StringBuilder name = new StringBuilder();
				for (TagNode td : tdList) {
					List<TagNode> aList = td.getElementListByName("a", false);
					if (StringUtil.isEmpty(link)) {
						link = aList.get(0).getAttributeByName("href").replaceFirst("../", "");
					}
					if (StringUtil.isEmpty(name.toString())) {
						name.append("【").append(aList.get(0).getText().toString()).append("】");
					} else {
						name.append(aList.get(0).getText().toString());
					}
				}
				Map<String, String> map = new LinkedHashMap<String, String>();
				map.put("name", name.toString());
				map.put("link", link);
				result.add(map);
			}
		}

		return result;
	}
}
