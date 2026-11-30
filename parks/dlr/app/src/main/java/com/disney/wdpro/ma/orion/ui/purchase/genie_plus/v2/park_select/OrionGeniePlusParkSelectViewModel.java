package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieParkSelectV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.UiState;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailabilityProduct;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.ProductHeaderDataRaw;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.OrionGeniePlusParkSelectAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.factory.OrionGeniePlusParkSelectViewFactory;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.navigation.OrionGeniePlusParkSelectNavOutputs;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020*058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;", "eligibleExperiencesScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/navigation/OrionGeniePlusParkSelectNavOutputs;", "navOutputs", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectAnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/navigation/OrionGeniePlusParkSelectNavOutputs;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectAnalyticsHelper;)V", "", "parkId", "", "onParkSelectedPressed", "(Ljava/lang/String;)V", "", "parkIds", "onLinkPressed", "(Ljava/util/List;Ljava/lang/String;)V", "onContinueCtaPressed", "()V", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "findParkById", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment$GenieParkSelectV2Config;", "config", "initialize", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment$GenieParkSelectV2Config;)V", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/navigation/OrionGeniePlusParkSelectNavOutputs;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectAnalyticsHelper;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "_uiStateLiveData", "Landroidx/lifecycle/r0;", "selectedPark", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment$GenieParkSelectV2Config;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "parkImageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Landroidx/lifecycle/m0;", "getUiStateLiveData", "()Landroidx/lifecycle/m0;", "uiStateLiveData", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusParkSelectViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusParkSelectViewModel.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n295#2,2:128\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusParkSelectViewModel.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectViewModel\n*L\n125#1:128,2\n*E\n"})
public final class OrionGeniePlusParkSelectViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _uiStateLiveData;

    @NotNull
    private final OrionGeniePlusParkSelectAnalyticsHelper analyticsHelper;
    private OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config config;

    @NotNull
    private final OrionEligibleExperiencesScreenNavigator eligibleExperiencesScreenNavigator;

    @NotNull
    private final OrionGeniePlusParkSelectNavOutputs navOutputs;
    private MAAssetType parkImageAsset;

    @Nullable
    private OrionGenieParkSelectV2ScreenContent screenContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent> screenContentRepository;

    @Nullable
    private OrionGeniePlusAvailabilityProduct selectedPark;

    @NotNull
    private final x time;

    @NotNull
    private final OrionGeniePlusParkSelectViewFactory viewItemsFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.OrionGeniePlusParkSelectViewModel$initialize$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.OrionGeniePlusParkSelectViewModel$initialize$1", f = "OrionGeniePlusParkSelectViewModel.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusParkSelectViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusParkSelectViewModel.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectViewModel$initialize$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n62#2:128\n63#2:132\n71#2,2:133\n774#3:129\n865#3,2:130\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusParkSelectViewModel.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectViewModel$initialize$1\n*L\n51#1:128\n51#1:132\n71#1:133,2\n63#1:129\n63#1:130,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$config = genieParkSelectV2Config;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusParkSelectViewModel.this.new AnonymousClass1(this.$config, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = OrionGeniePlusParkSelectViewModel.this.screenContentRepository;
                this.label = 1;
                obj = mAScreenContentSuspendRepository.getScreenContent(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            OrionGeniePlusParkSelectViewModel orionGeniePlusParkSelectViewModel = OrionGeniePlusParkSelectViewModel.this;
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config = this.$config;
            if (success instanceof Result.Success) {
                OrionGenieParkSelectV2ScreenContent orionGenieParkSelectV2ScreenContent = (OrionGenieParkSelectV2ScreenContent) success.getData();
                orionGeniePlusParkSelectViewModel.screenContent = orionGenieParkSelectV2ScreenContent;
                orionGeniePlusParkSelectViewModel._uiStateLiveData.setValue(orionGeniePlusParkSelectViewModel.viewItemsFactory.getUIStateFor(new OrionGeniePlusParkSelectViewFactory.ParkSelectInputModel(orionGenieParkSelectV2ScreenContent, genieParkSelectV2Config.getGeniePlusAvailability(), new OrionGeniePlusParkSelectViewModel$initialize$1$1$state$1(orionGeniePlusParkSelectViewModel), new OrionGeniePlusParkSelectViewModel$initialize$1$1$state$2(orionGeniePlusParkSelectViewModel), new OrionGeniePlusParkSelectViewModel$initialize$1$1$state$3(orionGeniePlusParkSelectViewModel))));
                List products = genieParkSelectV2Config.getGeniePlusAvailability().getProducts();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : products) {
                    if (((OrionGeniePlusAvailabilityProduct) obj2).getAvailable()) {
                        arrayList.add(obj2);
                    }
                }
                orionGeniePlusParkSelectViewModel.analyticsHelper.trackScreenLoadState(genieParkSelectV2Config.getGeniePlusAvailability().getDateTime(), arrayList, arrayList.size(), !genieParkSelectV2Config.getOnboardedIds().isEmpty());
            }
            OrionGeniePlusParkSelectViewModel orionGeniePlusParkSelectViewModel2 = OrionGeniePlusParkSelectViewModel.this;
            if (success instanceof Result.Failure) {
                ((Result.Failure) success).getException();
                orionGeniePlusParkSelectViewModel2._uiStateLiveData.setValue(UiState.ContentFailure.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGeniePlusParkSelectViewModel(@NotNull MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent> mAScreenContentSuspendRepository, @NotNull OrionGeniePlusParkSelectViewFactory orionGeniePlusParkSelectViewFactory, @NotNull OrionEligibleExperiencesScreenNavigator orionEligibleExperiencesScreenNavigator, @NotNull OrionGeniePlusParkSelectNavOutputs orionGeniePlusParkSelectNavOutputs, @NotNull x xVar, @NotNull OrionGeniePlusParkSelectAnalyticsHelper orionGeniePlusParkSelectAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionGeniePlusParkSelectViewFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(orionEligibleExperiencesScreenNavigator, "eligibleExperiencesScreenNavigator");
        Intrinsics.checkNotNullParameter(orionGeniePlusParkSelectNavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionGeniePlusParkSelectAnalyticsHelper, "analyticsHelper");
        this.screenContentRepository = mAScreenContentSuspendRepository;
        this.viewItemsFactory = orionGeniePlusParkSelectViewFactory;
        this.eligibleExperiencesScreenNavigator = orionEligibleExperiencesScreenNavigator;
        this.navOutputs = orionGeniePlusParkSelectNavOutputs;
        this.time = xVar;
        this.analyticsHelper = orionGeniePlusParkSelectAnalyticsHelper;
        this._uiStateLiveData = new r0<>();
    }

    private final OrionGeniePlusAvailabilityProduct findParkById(String parkId) {
        OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config = this.config;
        Object obj = null;
        if (genieParkSelectV2Config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            genieParkSelectV2Config = null;
        }
        for (Object obj2 : genieParkSelectV2Config.getGeniePlusAvailability().getProducts()) {
            if (Intrinsics.areEqual(((OrionGeniePlusAvailabilityProduct) obj2).getProductId(), parkId)) {
                obj = obj2;
                break;
            }
        }
        return (OrionGeniePlusAvailabilityProduct) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onContinueCtaPressed() {
        LocalDate localDate;
        OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct = this.selectedPark;
        if (orionGeniePlusAvailabilityProduct != null) {
            OrionGeniePlusParkSelectAnalyticsHelper orionGeniePlusParkSelectAnalyticsHelper = this.analyticsHelper;
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config = this.config;
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config2 = null;
            if (genieParkSelectV2Config == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                genieParkSelectV2Config = null;
            }
            orionGeniePlusParkSelectAnalyticsHelper.trackContinueAction(genieParkSelectV2Config.getGeniePlusAvailability().getDateTime(), orionGeniePlusAvailabilityProduct);
            OrionGeniePlusParkSelectNavOutputs orionGeniePlusParkSelectNavOutputs = this.navOutputs;
            String productId = orionGeniePlusAvailabilityProduct.getProductId();
            String displayPricePer = orionGeniePlusAvailabilityProduct.getDisplayPricePer();
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config3 = this.config;
            if (genieParkSelectV2Config3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                genieParkSelectV2Config3 = null;
            }
            String orderId = genieParkSelectV2Config3.getOrderId();
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config4 = this.config;
            if (genieParkSelectV2Config4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                genieParkSelectV2Config4 = null;
            }
            Set<String> onboardedIds = genieParkSelectV2Config4.getOnboardedIds();
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config5 = this.config;
            if (genieParkSelectV2Config5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                genieParkSelectV2Config5 = null;
            }
            String completionDeepLink = genieParkSelectV2Config5.getCompletionDeepLink();
            MAAssetType mAAssetType = this.parkImageAsset;
            if (mAAssetType == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkImageAsset");
                mAAssetType = null;
            }
            String productDisplayName = orionGeniePlusAvailabilityProduct.getProductDisplayName();
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config6 = this.config;
            if (genieParkSelectV2Config6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                genieParkSelectV2Config6 = null;
            }
            LocalDateTime dateTime = genieParkSelectV2Config6.getGeniePlusAvailability().getDateTime();
            if (dateTime == null || (localDate = dateTime.toLocalDate()) == null) {
                localDate = TimeExtensionsKt.toLocalDate(this.time);
            }
            ProductHeaderDataRaw productHeaderDataRaw = new ProductHeaderDataRaw(mAAssetType, productDisplayName, localDate);
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config7 = this.config;
            if (genieParkSelectV2Config7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                genieParkSelectV2Config2 = genieParkSelectV2Config7;
            }
            orionGeniePlusParkSelectNavOutputs.navigateToConfirmParty(productId, orderId, onboardedIds, completionDeepLink, productHeaderDataRaw, genieParkSelectV2Config2.getCameFromIntroScreen(), displayPricePer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLinkPressed(List<String> parkIds, String parkId) {
        OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProductFindParkById = this.selectedPark;
        if (orionGeniePlusAvailabilityProductFindParkById == null) {
            orionGeniePlusAvailabilityProductFindParkById = findParkById(parkId);
        }
        if (orionGeniePlusAvailabilityProductFindParkById != null) {
            this.analyticsHelper.trackSeeExperienceAction(orionGeniePlusAvailabilityProductFindParkById);
        }
        this.eligibleExperiencesScreenNavigator.navigateToEligibleExperiences(parkIds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onParkSelectedPressed(String parkId) {
        MAAssetType placeHolder;
        OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProductFindParkById = findParkById(parkId);
        if (orionGeniePlusAvailabilityProductFindParkById != null) {
            OrionGeniePlusParkSelectAnalyticsHelper orionGeniePlusParkSelectAnalyticsHelper = this.analyticsHelper;
            OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config genieParkSelectV2Config = this.config;
            if (genieParkSelectV2Config == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                genieParkSelectV2Config = null;
            }
            orionGeniePlusParkSelectAnalyticsHelper.trackSelectProductAction(genieParkSelectV2Config.getGeniePlusAvailability().getDateTime(), orionGeniePlusAvailabilityProductFindParkById);
        } else {
            orionGeniePlusAvailabilityProductFindParkById = null;
        }
        this.selectedPark = orionGeniePlusAvailabilityProductFindParkById;
        OrionGenieParkSelectV2ScreenContent orionGenieParkSelectV2ScreenContent = this.screenContent;
        if (orionGenieParkSelectV2ScreenContent != null) {
            Map geniePlusProductOptions = orionGenieParkSelectV2ScreenContent.getGeniePlusProductOptions();
            OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct = this.selectedPark;
            OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent orionGenieCommonV2ProductOptionScreenContent = (OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) geniePlusProductOptions.get(orionGeniePlusAvailabilityProduct != null ? orionGeniePlusAvailabilityProduct.getProductContentId() : null);
            if (orionGenieCommonV2ProductOptionScreenContent == null || (placeHolder = orionGenieCommonV2ProductOptionScreenContent.getAsset()) == null) {
                placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            }
            this.parkImageAsset = placeHolder;
        }
    }

    @NotNull
    public final m0<UiState> getUiStateLiveData() {
        return this._uiStateLiveData;
    }

    public final void initialize(@NotNull OrionGeniePlusParkSelectFragment.GenieParkSelectV2Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(config, null), 3, (Object) null);
    }
}
