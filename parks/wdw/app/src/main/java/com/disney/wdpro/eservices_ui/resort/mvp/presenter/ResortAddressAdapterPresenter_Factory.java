package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortAddressAdapterPresenter_Factory implements e<ResortAddressAdapterPresenter> {
    private final j<Context> contextProvider;

    private ResortAddressAdapterPresenter_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ResortAddressAdapterPresenter_Factory create(j<Context> jVar) {
        return new ResortAddressAdapterPresenter_Factory(jVar);
    }

    public static ResortAddressAdapterPresenter newInstance(Context context) {
        return new ResortAddressAdapterPresenter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortAddressAdapterPresenter m342get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
