/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.util;

/* $Id: MapUtil.java 76 2014-04-20 05:13:57Z nagashiba $ */

import java.util.Map;

/**
 * マップに対する共通処理を行います。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 76 $ $Date: 2014-04-20 14:13:57 +0900 (日, 20 4 2014) $
 */
public final class MapUtil {

	public static final String EMPTY = "";

	/**
	 * マップが空であるか確認します。
	 * 
	 * @param map
	 *            マップ
	 * @return 空の場合 true を返します
	 */
	@SuppressWarnings("rawtypes")
	public static boolean isEmpty(Map map) {
		return map == null || map.size() == 0;
	}

	/**
	 * マップが空ではないか確認します。
	 * 
	 * @param map
	 *            マップ
	 * @return 空ではない場合 true を返します
	 */
	@SuppressWarnings("rawtypes")
	public static boolean isNotEmpty(Map map) {
		return (!isEmpty(map));
	}
}
