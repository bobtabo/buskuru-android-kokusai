/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.dto;

/* $Id: TimeTableDto.java 132 2014-05-10 10:56:53Z nagashiba $ */

import java.io.Serializable;
import java.util.Map;

/**
 * 
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 132 $ $Date: 2014-05-10 19:56:53 +0900 (土, 10 5 2014) $
 */
public class TimeTableDto implements Serializable {
	private static final long serialVersionUID = 906497744700518838L;

	public Map<String, String> nameLinkMap;
}
