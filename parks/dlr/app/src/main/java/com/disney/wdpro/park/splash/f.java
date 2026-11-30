package com.disney.wdpro.park.splash;

import com.disney.wdpro.park.tutorial.p;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
public class f {
    private boolean distinctlyEnabled;
    private d splashAnimationConfig;

    @Inject
    public f(d dVar, p pVar) {
        this.splashAnimationConfig = dVar;
        this.distinctlyEnabled = (dVar == null || pVar.b()) ? false : true;
    }

    public d a() {
        return this.splashAnimationConfig;
    }

    public boolean b() {
        return this.distinctlyEnabled;
    }
}
