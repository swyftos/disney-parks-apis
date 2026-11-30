package com.disney.wdpro.ma.orion.domain.repositories.virtual_queue;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionMultiVQDeepLinkExceptionHelper;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "", "reportException", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;)V", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "getBannerFactory", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionMultiVQDeepLinkExceptionHelper {

    @NotNull
    private final MABannerFactory bannerFactory;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionMultiVQDeepLinkExceptionHelper(@NotNull o oVar, @NotNull MABannerFactory mABannerFactory) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mABannerFactory, "bannerFactory");
        this.crashHelper = oVar;
        this.bannerFactory = mABannerFactory;
    }

    @NotNull
    public final MABannerFactory getBannerFactory() {
        return this.bannerFactory;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    public final void reportException(@NotNull OrionVirtualQueue vq) {
        Intrinsics.checkNotNullParameter(vq, "vq");
        this.crashHelper.recordHandledException(new OrionMultiVQDeepLinkException(vq.getDisplayType(), vq.getGroupingId()));
    }
}
