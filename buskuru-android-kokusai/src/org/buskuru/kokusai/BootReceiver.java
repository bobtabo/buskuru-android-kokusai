/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai;

/* $Id: BootReceiver.java 76 2014-04-20 05:13:57Z nagashiba $ */

import org.buskuru.kokusai.service.AccessNoticeService;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * 端末の電源オンを受け取る受信クラスです。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 76 $ $Date: 2014-04-20 14:13:57 +0900 (日, 20 4 2014) $
 */
public class BootReceiver extends BroadcastReceiver {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onReceive(Context context, Intent intent) {
		String action = intent.getAction();
		if (action.equals(Intent.ACTION_BOOT_COMPLETED)) {
			context.startService(new Intent(context, AccessNoticeService.class));
		}
	}
}
