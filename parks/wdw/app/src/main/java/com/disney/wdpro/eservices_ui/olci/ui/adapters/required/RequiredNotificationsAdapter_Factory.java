package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class RequiredNotificationsAdapter_Factory implements jm0.e<RequiredNotificationsAdapter> {
    private final jm0.j<Context> contextProvider;

    private RequiredNotificationsAdapter_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static RequiredNotificationsAdapter_Factory create(jm0.j<Context> jVar) {
        return new RequiredNotificationsAdapter_Factory(jVar);
    }

    public static RequiredNotificationsAdapter newInstance(Context context) {
        return new RequiredNotificationsAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredNotificationsAdapter m185get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
