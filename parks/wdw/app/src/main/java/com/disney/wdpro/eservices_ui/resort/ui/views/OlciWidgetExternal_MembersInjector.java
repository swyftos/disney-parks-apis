package com.disney.wdpro.eservices_ui.resort.ui.views;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.OlciWidgetExternalPresenter;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class OlciWidgetExternal_MembersInjector implements im0.b<OlciWidgetExternal> {
    private final j<OlciWidgetExternalPresenter> externalPresenterProvider;
    private final j<OlciWidgetExternalPresenter> presenterProvider;

    private OlciWidgetExternal_MembersInjector(j<OlciWidgetExternalPresenter> jVar, j<OlciWidgetExternalPresenter> jVar2) {
        this.presenterProvider = jVar;
        this.externalPresenterProvider = jVar2;
    }

    public static im0.b<OlciWidgetExternal> create(j<OlciWidgetExternalPresenter> jVar, j<OlciWidgetExternalPresenter> jVar2) {
        return new OlciWidgetExternal_MembersInjector(jVar, jVar2);
    }

    public static void injectExternalPresenter(OlciWidgetExternal olciWidgetExternal, OlciWidgetExternalPresenter olciWidgetExternalPresenter) {
        olciWidgetExternal.externalPresenter = olciWidgetExternalPresenter;
    }

    public void injectMembers(OlciWidgetExternal olciWidgetExternal) {
        OlciWidget_MembersInjector.injectPresenter(olciWidgetExternal, (OlciWidgetExternalPresenter) this.presenterProvider.get());
        injectExternalPresenter(olciWidgetExternal, (OlciWidgetExternalPresenter) this.externalPresenterProvider.get());
    }
}
