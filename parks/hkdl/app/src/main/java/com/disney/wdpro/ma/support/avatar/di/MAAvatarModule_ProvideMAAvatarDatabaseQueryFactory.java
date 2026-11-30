package com.disney.wdpro.ma.support.avatar.di;

import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class MAAvatarModule_ProvideMAAvatarDatabaseQueryFactory implements e<MAAvatarRepository> {
    private final j<MAAvatarRepositoryImpl> implProvider;
    private final MAAvatarModule module;

    private MAAvatarModule_ProvideMAAvatarDatabaseQueryFactory(MAAvatarModule mAAvatarModule, j<MAAvatarRepositoryImpl> jVar) {
        this.module = mAAvatarModule;
        this.implProvider = jVar;
    }

    public static MAAvatarModule_ProvideMAAvatarDatabaseQueryFactory create(MAAvatarModule mAAvatarModule, j<MAAvatarRepositoryImpl> jVar) {
        return new MAAvatarModule_ProvideMAAvatarDatabaseQueryFactory(mAAvatarModule, jVar);
    }

    public static MAAvatarRepository provideMAAvatarDatabaseQuery(MAAvatarModule mAAvatarModule, MAAvatarRepositoryImpl mAAvatarRepositoryImpl) {
        return (MAAvatarRepository) i.e(mAAvatarModule.provideMAAvatarDatabaseQuery(mAAvatarRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAvatarRepository m5get() {
        return provideMAAvatarDatabaseQuery(this.module, (MAAvatarRepositoryImpl) this.implProvider.get());
    }
}
