package com.disney.wdpro.photopasslib.ui.playback;

import android.app.Application;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PlayerViewModel_Factory implements e<PlayerViewModel> {
    private final j<Application> applicationProvider;

    private PlayerViewModel_Factory(j<Application> jVar) {
        this.applicationProvider = jVar;
    }

    public static PlayerViewModel_Factory create(j<Application> jVar) {
        return new PlayerViewModel_Factory(jVar);
    }

    public static PlayerViewModel newInstance(Application application) {
        return new PlayerViewModel(application);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlayerViewModel m431get() {
        return newInstance((Application) this.applicationProvider.get());
    }
}
