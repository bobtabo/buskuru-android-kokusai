/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.parse;

/**
 * 時刻表乗車バス停HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 369 $ $Date: 2015-01-26 01:49:08 +0900 (月, 26 1 2015) $
 */
public class TimeTableFromParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String parseString(String html) {
		int start = html.indexOf("<span class=\"fontBK_ll\">");
		int end = html.indexOf("</span>", start);
		if (start > -1 && end > -1) {
			html = html.substring(start, end + "</span>".length());
			html = html.replaceAll("<span class=\"fontBK_ll\">", "");
			html = html.replaceAll("</span>", "");
		}

		return html;
	}
}
