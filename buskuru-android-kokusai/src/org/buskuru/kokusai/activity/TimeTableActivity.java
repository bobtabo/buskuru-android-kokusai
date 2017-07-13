/*
 * BusKuru is a Busnavi program developed by BobTabo.
 *
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.kokusai.activity;

/* $Id: TimeTableActivity.java 141 2014-05-15 17:56:08Z nagashiba $ */

import java.util.concurrent.TimeUnit;

import org.buskuru.kokusai.R;
import org.buskuru.kokusai.annotation.UseMenu;
import org.buskuru.kokusai.db.entity.TimeTableFavorites;
import org.buskuru.kokusai.db.logic.TimeTableFavoritesLogic;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebSettings.ZoomDensity;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * 時刻表画面を処理するアクティビティクラスです。
 *
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 141 $ $Date: 2014-05-16 02:56:08 +0900 (金, 16 5 2014) $
 */
@SuppressWarnings("deprecation")
@UseMenu
public class TimeTableActivity extends BaseActivity implements Runnable {
	private ProgressDialog progressDialog;
	private WebView webView;
	private Handler handler = new Handler();

	private TimeTableFavoritesLogic timeTableFavoritesLogic;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.time_table);

		timeTableFavoritesLogic = new TimeTableFavoritesLogic(this);

		progressDialog = new ProgressDialog(TimeTableActivity.this);
		progressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
		progressDialog.setMessage("読み込み中...");
		progressDialog.setCancelable(false);
		progressDialog.show();

		new Thread(this).start();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void run() {
		try {
			TimeUnit.SECONDS.sleep(1);
		} catch (InterruptedException e) {
		}

		handler.post(new Runnable() {
			@Override
			public void run() {

				String param = getIntent().getStringExtra("param");
				String url = getString(R.string.kokusai_time_bus_url) + param;

				webView = (WebView) findViewById(R.id.webview);
				webViewSetting();
				webView.loadUrl(url);
			}
		});
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		TimeTableFavorites entity = new TimeTableFavorites();
		entity.setName(getIntent().getStringExtra("station"));
		entity.setUrl(getIntent().getStringExtra("param"));
		entity.setNextTime("0");
		timeTableFavoritesLogic.insertOrUpdate(entity);
		return true;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		for (int i = 0; i < menu.size(); i++) {
			MenuItem menuItem = menu.getItem(i);
			menuItem.setVisible((menuItem.getItemId() == R.id.favorites));
		}
		return true;
	}

	/**
	 * WebView設定を行います。
	 */
	@SuppressLint("SetJavaScriptEnabled")
	private void webViewSetting() {
		webView.setWebViewClient(new WebViewClient() {
			public void onPageFinished(WebView view, String url) {
				if (progressDialog != null) {
					progressDialog.dismiss();
					progressDialog = null;
				}
			}
		});

		webView.setWebChromeClient(new WebChromeClient() {
			public void onProgressChanged(WebView view, int progress) {
				setProgress(progress * 1000);
			}
		});

		WebSettings ws = webView.getSettings();
		ws.setBuiltInZoomControls(true);
		ws.setSupportZoom(true);
		ws.setJavaScriptEnabled(true);
		ws.setDefaultZoom(ZoomDensity.FAR);
//		ws.setPluginsEnabled(true);
		ws.setLoadWithOverviewMode(true);
		ws.setUseWideViewPort(true);

		webView.setInitialScale(1);
	}
}
