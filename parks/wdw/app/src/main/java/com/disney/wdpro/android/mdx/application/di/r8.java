package com.disney.wdpro.android.mdx.application.di;

import com.disney.dpep_core.location.DpepCoreLocationRepository;
import com.disney.wdpro.android.mdx.application.MdxApplication;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
public interface r8 extends dagger.android.b<dagger.android.support.b>, com.disney.wdpro.park.g0, com.disney.wdpro.android.mdx.application.f {
    rk.b b();

    void g(com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans.e eVar);

    com.disney.wdpro.commons.x getTime();

    void j(MdxApplication mdxApplication);

    DpepCoreLocationRepository n();
}
