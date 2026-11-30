package com.disney.wdpro.flutter.park.di;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class ParkFlutterLibDeeplinkProvider_Factory implements e<ParkFlutterLibDeeplinkProvider> {
    private final j<Context> contextProvider;

    private ParkFlutterLibDeeplinkProvider_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ParkFlutterLibDeeplinkProvider_Factory create(j<Context> jVar) {
        return new ParkFlutterLibDeeplinkProvider_Factory(jVar);
    }

    public static ParkFlutterLibDeeplinkProvider newInstance(Context context) {
        return new ParkFlutterLibDeeplinkProvider(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkFlutterLibDeeplinkProvider m157get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
