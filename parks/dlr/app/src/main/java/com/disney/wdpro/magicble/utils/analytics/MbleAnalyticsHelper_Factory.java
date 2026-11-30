package com.disney.wdpro.magicble.utils.analytics;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleAnalyticsHelper_Factory implements e<MbleAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<f> authenticationManagerProvider;
    private final j<BluetoothManager> bluetoothManagerProvider;
    private final j<Context> contextProvider;

    private MbleAnalyticsHelper_Factory(j<Context> jVar, j<k> jVar2, j<BluetoothManager> jVar3, j<f> jVar4) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.bluetoothManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static MbleAnalyticsHelper_Factory create(j<Context> jVar, j<k> jVar2, j<BluetoothManager> jVar3, j<f> jVar4) {
        return new MbleAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MbleAnalyticsHelper newInstance(Context context, k kVar, BluetoothManager bluetoothManager, f fVar) {
        return new MbleAnalyticsHelper(context, kVar, bluetoothManager, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleAnalyticsHelper m36get() {
        return newInstance((Context) this.contextProvider.get(), (k) this.analyticsHelperProvider.get(), (BluetoothManager) this.bluetoothManagerProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
