package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailabilityProduct;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.maps.OrionGeniePlusParkSelectProductSelectAndContinueContextMap;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.maps.OrionGeniePlusParkSelectScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.maps.OrionGeniePlusParkSelectSeeExperienceContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0018\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectProductStringHelper;", "multiProductStringHelper", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/commons/x;", "time", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectProductStringHelper;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/commons/x;Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Ljava/time/LocalDateTime;", "searchDateTime", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "products", "", "availableExperiences", "", "isOnboarded", "", "trackScreenLoadState", "(Ljava/time/LocalDateTime;Ljava/util/List;IZ)V", OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT, "trackSeeExperienceAction", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;)V", "trackSelectProductAction", "(Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;)V", "trackContinueAction", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectProductStringHelper;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusParkSelectAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusParkSelectAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,97:1\n1#2:98\n37#3,2:99\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusParkSelectAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectAnalyticsHelper\n*L\n44#1:99,2\n*E\n"})
public final class OrionGeniePlusParkSelectAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private final OrionGeniePlusParkSelectProductStringHelper multiProductStringHelper;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionGeniePlusParkSelectAnalyticsHelper(@NotNull OrionGeniePlusParkSelectProductStringHelper orionGeniePlusParkSelectProductStringHelper, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull x xVar, @MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(orionGeniePlusParkSelectProductStringHelper, "multiProductStringHelper");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.multiProductStringHelper = orionGeniePlusParkSelectProductStringHelper;
        this.dataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
        this.callingClass = str;
    }

    public final void trackContinueAction(@Nullable LocalDateTime searchDateTime, @NotNull OrionGeniePlusAvailabilityProduct product) {
        Intrinsics.checkNotNullParameter(product, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
        getAnalyticsHelper().b(OrionGeniePlusParkSelectAnalyticsConstants.ACTION_PARK_SELECT_CONTINUE, new OrionGeniePlusParkSelectProductSelectAndContinueContextMap(MAAnalyticsSearchDataFactory.create$default(this.dataFactory, searchDateTime != null ? LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchDateTime.toLocalTime()) : null, (LocalDateTime) null, searchDateTime != null ? searchDateTime.toLocalDate() : null, 2, (Object) null), TimeExtensionsKt.toLocalDate(this.time)).build(this.multiProductStringHelper.getSelectedProductAndEventString(product)).getContextMap());
    }

    public final void trackScreenLoadState(@Nullable LocalDateTime searchDateTime, @NotNull List<OrionGeniePlusAvailabilityProduct> products, int availableExperiences, boolean isOnboarded) {
        Intrinsics.checkNotNullParameter(products, "products");
        OrionGeniePlusParkSelectScreenLoadContextMap orionGeniePlusParkSelectScreenLoadContextMap = new OrionGeniePlusParkSelectScreenLoadContextMap(MAAnalyticsSearchDataFactory.create$default(this.dataFactory, searchDateTime != null ? LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchDateTime.toLocalTime()) : null, (LocalDateTime) null, searchDateTime != null ? searchDateTime.toLocalDate() : null, 2, (Object) null), TimeExtensionsKt.toLocalDate(this.time), availableExperiences, getAnalyticsOnboardingStatus(isOnboarded));
        OrionGeniePlusParkSelectProductStringHelper orionGeniePlusParkSelectProductStringHelper = this.multiProductStringHelper;
        OrionGeniePlusAvailabilityProduct[] orionGeniePlusAvailabilityProductArr = (OrionGeniePlusAvailabilityProduct[]) products.toArray(new OrionGeniePlusAvailabilityProduct[0]);
        getAnalyticsHelper().d(OrionGeniePlusParkSelectAnalyticsConstants.ACTION_GENIE_PLUS_PARK_SELECT_SCREEN, this.callingClass, orionGeniePlusParkSelectScreenLoadContextMap.build(orionGeniePlusParkSelectProductStringHelper.getProductsAndEvents((OrionGeniePlusAvailabilityProduct[]) Arrays.copyOf(orionGeniePlusAvailabilityProductArr, orionGeniePlusAvailabilityProductArr.length))).getContextMap());
    }

    public final void trackSeeExperienceAction(@NotNull OrionGeniePlusAvailabilityProduct product) {
        Intrinsics.checkNotNullParameter(product, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
        getAnalyticsHelper().b(OrionGeniePlusParkSelectAnalyticsConstants.ACTION_PARK_SELECT_SEE_EXPERIENCES, new OrionGeniePlusParkSelectSeeExperienceContextMap(this.multiProductStringHelper.getSelectedProductAndEventString(product)).build().getContextMap());
    }

    public final void trackSelectProductAction(@Nullable LocalDateTime searchDateTime, @NotNull OrionGeniePlusAvailabilityProduct product) {
        Intrinsics.checkNotNullParameter(product, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
        getAnalyticsHelper().b(OrionGeniePlusParkSelectAnalyticsConstants.ACTION_PARK_SELECT_SELECT_PRODUCT, new OrionGeniePlusParkSelectProductSelectAndContinueContextMap(MAAnalyticsSearchDataFactory.create$default(this.dataFactory, searchDateTime != null ? LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchDateTime.toLocalTime()) : null, (LocalDateTime) null, searchDateTime != null ? searchDateTime.toLocalDate() : null, 2, (Object) null), TimeExtensionsKt.toLocalDate(this.time)).build(this.multiProductStringHelper.getSelectedProductAndEventString(product)).getContextMap());
    }
}
