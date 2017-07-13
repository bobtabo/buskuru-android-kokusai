/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.parse;

/* $Id: HtmlParser.java 132 2014-05-10 10:56:53Z nagashiba $ */

import java.util.List;
import java.util.Map;

/**
 * HTML解析機能を提供するインターフェースです。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 132 $ $Date: 2014-05-10 19:56:53 +0900 (土, 10 5 2014) $
 */
public interface HtmlParser<K, V> {

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果マップ
	 */
	public Map<K, V> parse(String html);

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果マップ
	 */
	public List<Map<K, V>> parseList(String html);

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果
	 */
	public String parseString(String html);

	/**
	 * HTMLを解析します。
	 * 
	 * @param html
	 *            HTMLソース
	 * @return 解析結果
	 */
	public String[] parseStrings(String html);
}
