package com.disney.wdpro.park.monitor;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PackageRemovedReceiver extends dagger.android.e {

    @Inject
    com.disney.wdpro.httpclient.authentication.f authManager;

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String dataString = intent.getDataString();
        String[] strArrSplit = TextUtils.isEmpty(dataString) ? null : dataString.split(":");
        if (strArrSplit == null || strArrSplit.length != 2) {
            return;
        }
        this.authManager.s(strArrSplit[1]);
    }
}
