package com.disney.cruise.disneycruise.feature.more.di;

import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MoreScreenModule_ProvideMoreScreenDaoFactory implements Factory<MoreScreenDao> {
    private final MoreScreenModule module;
    private final Provider<MoreScreenDatabase> moreScreenDatabaseProvider;

    private MoreScreenModule_ProvideMoreScreenDaoFactory(MoreScreenModule module, Provider<MoreScreenDatabase> moreScreenDatabaseProvider) {
        this.module = module;
        this.moreScreenDatabaseProvider = moreScreenDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public MoreScreenDao get() {
        return provideMoreScreenDao(this.module, this.moreScreenDatabaseProvider.get());
    }

    public static MoreScreenModule_ProvideMoreScreenDaoFactory create(MoreScreenModule module, Provider<MoreScreenDatabase> moreScreenDatabaseProvider) {
        return new MoreScreenModule_ProvideMoreScreenDaoFactory(module, moreScreenDatabaseProvider);
    }

    public static MoreScreenDao provideMoreScreenDao(MoreScreenModule instance, MoreScreenDatabase moreScreenDatabase) {
        return (MoreScreenDao) Preconditions.checkNotNullFromProvides(instance.provideMoreScreenDao(moreScreenDatabase));
    }
}
