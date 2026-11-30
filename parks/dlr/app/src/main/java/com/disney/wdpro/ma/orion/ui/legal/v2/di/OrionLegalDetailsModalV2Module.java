package com.disney.wdpro.ma.orion.ui.legal.v2.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2Activity;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\rJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0001¢\u0006\u0002\b\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/di/OrionLegalDetailsModalV2Module;", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2Activity;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2Activity;)V", "getActivity", "()Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2Activity;", "provideScreenContentRepositoryV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentV2;", "legalDetailsRepositoryV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2;", "provideScreenContentRepositoryV2$orion_ui_release", "provideScreenContentRepositoryV1", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "legalDetailsRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContentRepository;", "provideScreenContentRepositoryV1$orion_ui_release", "provideCallingClass", "", "provideBannerImplementation", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLegalDetailsModalV2Module {
    public static final int $stable = 8;

    @NotNull
    private final OrionLegalDetailsModalV2Activity activity;

    public OrionLegalDetailsModalV2Module(@NotNull OrionLegalDetailsModalV2Activity orionLegalDetailsModalV2Activity) {
        Intrinsics.checkNotNullParameter(orionLegalDetailsModalV2Activity, "activity");
        this.activity = orionLegalDetailsModalV2Activity;
    }

    @NotNull
    public final OrionLegalDetailsModalV2Activity getActivity() {
        return this.activity;
    }

    @NotNull
    public final MABannerFactory provideBannerImplementation() {
        OrionLegalDetailsModalV2Activity orionLegalDetailsModalV2Activity = this.activity;
        return new MADefaultBannerFactory(orionLegalDetailsModalV2Activity, orionLegalDetailsModalV2Activity.getLifecycle());
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = OrionLegalDetailsModalV2Activity.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final OrionScreenContentRepository<OrionLegalDetailsScreenContent> provideScreenContentRepositoryV1$orion_ui_release(@NotNull OrionLegalDetailsScreenContentRepository legalDetailsRepository) {
        Intrinsics.checkNotNullParameter(legalDetailsRepository, "legalDetailsRepository");
        return legalDetailsRepository;
    }

    @NotNull
    public final OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2> provideScreenContentRepositoryV2$orion_ui_release(@NotNull OrionGenieLegalDetailsScreenContentRepositoryV2 legalDetailsRepositoryV2) {
        Intrinsics.checkNotNullParameter(legalDetailsRepositoryV2, "legalDetailsRepositoryV2");
        return legalDetailsRepositoryV2;
    }
}
