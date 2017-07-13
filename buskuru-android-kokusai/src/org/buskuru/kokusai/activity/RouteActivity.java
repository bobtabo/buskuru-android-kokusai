/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.activity;

/* $Id: RouteActivity.java 428 2015-01-28 17:43:56Z nagashiba $ */

import java.text.MessageFormat;

import org.buskuru.kokusai.BusNaviApplication;
import org.buskuru.kokusai.R;
import org.buskuru.kokusai.dto.NavigationDto;
import org.buskuru.kokusai.dto.RouteDto;
import org.buskuru.kokusai.dto.StationFromToDto;
import org.buskuru.kokusai.util.MapUtil;
import org.buskuru.kokusai.util.MessageUtil;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;

/**
 * 経路検索画面を処理するアクティビティクラスです。
 * 
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 428 $ $Date: 2015-01-29 02:43:56 +0900 (木, 29 1 2015) $
 */
public class RouteActivity extends BaseActivity implements OnClickListener {

	private TextView fromStation;
	private Button fromSyllabary;
	private Button fromHistry;

	private TextView toStation;
	private Button toSyllabary;
	private Button toHistry;

	private Button search;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.route);

		fromStation = (TextView) findViewById(R.id.fromStation);
		fromSyllabary = (Button) findViewById(R.id.fromSyllabary);
		fromSyllabary.setOnClickListener(this);
		fromHistry = (Button) findViewById(R.id.fromHistry);
		fromHistry.setOnClickListener(this);

		toStation = (TextView) findViewById(R.id.toStation);
		toSyllabary = (Button) findViewById(R.id.toSyllabary);
		toSyllabary.setOnClickListener(this);
		toHistry = (Button) findViewById(R.id.toHistry);
		toHistry.setOnClickListener(this);

		search = (Button) findViewById(R.id.search);
		search.setOnClickListener(this);

		StationFromToDto stationFromToDto = getBusNaviApplication().getStationFromToDto();
		RouteDto routeDto = getBusNaviApplication().getRouteDto();

		if (MapUtil.isNotEmpty(stationFromToDto.getFrom().resultMap)) {
			routeDto.fromMap = stationFromToDto.getFrom().resultMap;
		}
		if (MapUtil.isNotEmpty(stationFromToDto.getTo().resultMap)) {
			routeDto.toMap = stationFromToDto.getTo().resultMap;
		}
		if (routeDto.fromMap != null && routeDto.fromMap.size() > 0) {
			fromStation.setText(routeDto.fromMap.get("name"));
		}
		if (routeDto.toMap != null && routeDto.toMap.size() > 0) {
			toStation.setText(routeDto.toMap.get("name"));
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onClick(View paramView) {
		if (paramView == fromSyllabary) {
			((ParentActivityGroup) getParent()).showActivity(StationActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "from");
		} else if (paramView == toSyllabary) {
			((ParentActivityGroup) getParent()).showActivity(StationActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "to");
		} else if (paramView == fromHistry) {
			((ParentActivityGroup) getParent()).showActivity(StationHistoryActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "from");
		} else if (paramView == toHistry) {
			((ParentActivityGroup) getParent()).showActivity(StationHistoryActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "fromto", "to");
		} else {
			BusNaviApplication app = (BusNaviApplication) this.getApplication();
			RouteDto routeDto = app.getRouteDto();

			// バス停選択を確認します
			if (routeDto.fromMap == null || routeDto.fromMap.get("link") == null) {
				MessageUtil.openError(this, "乗車バス停が選択されていません。");
				return;
			}
			if (routeDto.toMap == null || routeDto.toMap.get("link") == null) {
				MessageUtil.openError(this, "降車バス停が選択されていません。");
				return;
			}

			Object[] params = { routeDto.fromMap.get("link"), routeDto.toMap.get("link") };
			String url = MessageFormat.format(getString(R.string.kokusai_navigation), params);

			NavigationDto navigationDto = new NavigationDto();
			navigationDto.setFromId(Integer.valueOf(routeDto.fromMap.get("link")));
			navigationDto.setFrom(fromStation.getText().toString());
			navigationDto.setToId(Integer.valueOf(routeDto.toMap.get("link")));
			navigationDto.setTo(toStation.getText().toString());
			navigationDto.setUrl(url);

			((ParentActivityGroup) getParent()).showActivity(NavigationActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP, null, "navigationDto", navigationDto);
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_BACK) {
			((ParentActivityGroup) getParent()).showActivity(MainActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP);
		}
		return true;
	}
}