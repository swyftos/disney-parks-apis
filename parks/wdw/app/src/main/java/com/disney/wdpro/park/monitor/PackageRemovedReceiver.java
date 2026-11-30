package com.disney.wdpro.park.monitor;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes22.dex */
public class PackageRemovedReceiver extends dagger.android.e {

    @Inject
    AuthenticationManager authManager;

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String dataString = intent.getDataString();
        String[] strArrSplit = TextUtils.isEmpty(dataString) ? null : dataString.split(":");
        if (strArrSplit == null || strArrSplit.length != 2) {
            return;
        }
        this.authManager.removeApplicationFromAccount(strArrSplit[1]);
    }
}
