package com.disney.wdpro.support.permission.source;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AppActivitySource extends Source {
    private Activity mActivity;

    public AppActivitySource(Activity activity) {
        this.mActivity = activity;
    }

    @Override // com.disney.wdpro.support.permission.source.Source
    public Context getContext() {
        return this.mActivity;
    }

    @Override // com.disney.wdpro.support.permission.source.Source
    public void startActivity(Intent intent) {
        this.mActivity.startActivity(intent);
    }

    @Override // com.disney.wdpro.support.permission.source.Source
    public void startActivityForResult(Intent intent, int i) {
        this.mActivity.startActivityForResult(intent, i);
    }
}
