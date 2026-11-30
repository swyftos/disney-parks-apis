package com.disney.wdpro.eservices_ui.resort.ui.views;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.OlciWidgetExternalPresenter;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class OlciWidget_MembersInjector implements im0.b<OlciWidget> {
    private final j<OlciWidgetExternalPresenter> presenterProvider;

    private OlciWidget_MembersInjector(j<OlciWidgetExternalPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static im0.b<OlciWidget> create(j<OlciWidgetExternalPresenter> jVar) {
        return new OlciWidget_MembersInjector(jVar);
    }

    public static void injectPresenter(OlciWidget olciWidget, OlciWidgetExternalPresenter olciWidgetExternalPresenter) {
        olciWidget.presenter = olciWidgetExternalPresenter;
    }

    public void injectMembers(OlciWidget olciWidget) {
        injectPresenter(olciWidget, (OlciWidgetExternalPresenter) this.presenterProvider.get());
    }
}
