package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.DLRApplication;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
public interface z extends dagger.android.b<dagger.android.support.b>, com.disney.wdpro.park.g0, com.disney.wdpro.dlr.c {
    rk.b b();

    void f(DLRApplication dLRApplication);

    com.disney.wdpro.commons.x getTime();
}
