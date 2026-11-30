package com.disney.wdpro.ma.orion.domain.repositories.guest.di;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionGuestCacheTTLInSeconds;
import com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionGuestsCache;
import com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionInMemoryGuestsCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\b\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/di/OrionGuestRepositoryModule;", "", "<init>", "()V", "providesOrionGuestRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "repository", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepositoryImpl;", "provideOrionGuestsCache", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionGuestsCache;", "inMemoryGuestsCache", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionInMemoryGuestsCache;", "provideOrionGuestsCache$orion_domain_release", "provideGuestsCacheTTL", "", "provideOrionImageAssetHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionImageAssetHelper;", "defaultImageAssetHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGuestRepositoryModule {
    @OrionGuestCacheTTLInSeconds
    public final long provideGuestsCacheTTL() {
        return 60L;
    }

    @NotNull
    public final OrionGuestsCache provideOrionGuestsCache$orion_domain_release(@NotNull OrionInMemoryGuestsCache inMemoryGuestsCache) {
        Intrinsics.checkNotNullParameter(inMemoryGuestsCache, "inMemoryGuestsCache");
        return inMemoryGuestsCache;
    }

    @NotNull
    public final OrionImageAssetHelper provideOrionImageAssetHelper(@NotNull OrionDefaultImageAssetHelper defaultImageAssetHelper) {
        Intrinsics.checkNotNullParameter(defaultImageAssetHelper, "defaultImageAssetHelper");
        return defaultImageAssetHelper;
    }

    @NotNull
    public final OrionGuestsRepository providesOrionGuestRepository(@NotNull OrionGuestsRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }
}
