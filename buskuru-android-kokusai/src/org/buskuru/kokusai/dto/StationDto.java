/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.dto;

/* $Id: StationDto.java 76 2014-04-20 05:13:57Z nagashiba $ */

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 76 $ $Date: 2014-04-20 14:13:57 +0900 (日, 20 4 2014) $
 */
public class StationDto implements Serializable {
	private static final long serialVersionUID = 2400384159109814701L;

	public String fromto;
	public List<Map<String, String>> stationMapList;

	public Map<String, String> resultMap;
}
