/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.parse;

/* $Id: AccessNoticeParser.java 143 2014-05-17 18:44:47Z nagashiba $ */

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.kokusai.util.MapUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 接近情報HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 143 $ $Date: 2014-05-18 03:44:47 +0900 (日, 18 5 2014) $
 */
public class AccessNoticeParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		Map<String, String> result = new LinkedHashMap<String, String>();

		int start = html
				.indexOf("<table width=\"650\" border=\"0\" cellspacing=\"1\" cellpadding=\"0\" class=\"R_Table\">");
		int end = html.indexOf("</table>", start);
		if (start > -1 && end > -1) {
			html = html.substring(start, end + "</table>".length());
			html = html.replaceAll("    ", "");
			html = html.replaceAll("  ", " ");
			html = html.replaceAll("　", "");
			html = html.replaceAll("<b>", "");
			html = html.replaceAll("</b>", "");
			html = html.replaceAll("<tbody>", "");
			html = html.replaceAll("</tbody>", "");
			html = html.replaceAll("<th ", "<td ");
			html = html.replaceAll("</th>", "</td>");
		}
		result = htmlCleaner(html);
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
	@SuppressWarnings("unchecked")
	public Map<String, String> htmlCleaner(String html) {
		Map<String, String> result = new LinkedHashMap<String, String>();
		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		int target = -1;

		List<TagNode> trList = tagNode.getElementListByName("tr", true);
		for (TagNode tr : trList) {
			if (MapUtil.isNotEmpty(result)) {
				break;
			}
			List<TagNode> tdList = tr.getElementListByName("td", true);
			for (int i = 0; i < tdList.size(); i++) {
				TagNode td = tdList.get(i);
				if (target == -1) {
					if ("到着予測".equals(td.getText().toString())) {
						target = i;
						break;
					}
				}
				if (i == target) {
					String text = td.getText().toString().replaceAll("&nbsp;", "");
					result.put("notice", text);
					break;
				}
			}
		}

		return result;
	}
}
