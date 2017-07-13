/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.dto;

/* $Id: RouteDto.java 76 2014-04-20 05:13:57Z nagashiba $ */

import java.io.Serializable;
import java.util.Map;

/**
 * 
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 76 $ $Date: 2014-04-20 14:13:57 +0900 (日, 20 4 2014) $
 */
public class RouteDto implements Serializable {
	private static final long serialVersionUID = 8146709634185146453L;

	public Integer busId;
	public String fromto;
	public Map<String, String> fromMap;
	public Map<String, String> toMap;
}
