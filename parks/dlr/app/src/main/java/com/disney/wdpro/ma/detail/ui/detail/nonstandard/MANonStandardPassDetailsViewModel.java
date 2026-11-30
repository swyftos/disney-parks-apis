package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetailModelsKt;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementParkModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementReasonModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementTypeModel;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.analytics.MANonStandardDetailsAnalyticsHelper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.FacilityRepositoryExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.v;
import ro.w;
import ro.x;
import ya0.o0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001TBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b!\u0010\"J&\u0010&\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0082@¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020 2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020 2\u0006\u0010-\u001a\u00020(2\u0006\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010,J\u0017\u0010/\u001a\u00020\u00182\u0006\u0010-\u001a\u00020(H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0018H\u0002¢\u0006\u0004\b1\u0010\u001aJ\u001f\u00102\u001a\u00020 2\u0006\u0010-\u001a\u00020(2\u0006\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b2\u0010,J!\u00105\u001a\u00020\u001b2\b\u00104\u001a\u0004\u0018\u0001032\u0006\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b5\u00106J\u001b\u00109\u001a\u00020\u00182\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001807¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0018¢\u0006\u0004\b=\u0010\u001aJ5\u0010A\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0018\u0010@\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u0012\u0012\u0004\u0012\u00020\u00180>¢\u0006\u0004\bA\u0010BJ+\u0010A\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010@\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010?\u0012\u0004\u0012\u00020\u00180>¢\u0006\u0004\bA\u0010CJ\r\u0010D\u001a\u00020\u0018¢\u0006\u0004\bD\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010HR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010KR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020 0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010OR\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020 0P8F¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006U"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;", "contentRepository", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;", "entitlementRepository", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailsVariantProvider;", "nonStandardVariantProvider", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/k;", "facilityTypeContainer", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/analytics/MANonStandardDetailsAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailsVariantProvider;Lyn/l;Lcom/disney/wdpro/facilityui/manager/k;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/analytics/MANonStandardDetailsAnalyticsHelper;Lcom/disney/wdpro/analytics/o;)V", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "parks", "Lro/v;", "getFinderItems", "(Ljava/util/List;)Ljava/util/List;", "", "onRedeemCtaClicked", "()V", "", "facilityId", "getFinderItem", "(Ljava/lang/String;)Lro/v;", "entitlementId", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "getPassDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "result", "getEntitlementDetails", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/result/Result$Success;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "entitlementDetails", "screenContent", "onGetEntitlementDetailsSuccess", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "entitlement", "getNOIUiState", "trackNonStandardPassDetailsRetrieval", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;)V", "setLoading", "getNONUiState", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;", "reason", "getScreenTitle", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;)Ljava/lang/String;", "Lkotlin/Function0;", "redeemListener", "init", "(Lkotlin/jvm/functions/Function0;)V", "getDetails", "(Ljava/lang/String;)V", "onGetDirectionsClicked", "Lkotlin/Function1;", "Lro/x;", "showMap", "onFindOnMapCtaClicked", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "onAccessibilityOtherInfoHeaderClicked", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailsVariantProvider;", "Lyn/l;", "Lcom/disney/wdpro/facilityui/manager/k;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/analytics/MANonStandardDetailsAnalyticsHelper;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Lkotlin/jvm/functions/Function0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMANonStandardPassDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MANonStandardPassDetailsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n1391#2:216\n1480#2,5:217\n1642#2,10:222\n1915#2:232\n1916#2:235\n1652#2:236\n1642#2,10:237\n1915#2:247\n1916#2:249\n1652#2:250\n1#3:233\n1#3:234\n1#3:248\n*S KotlinDebug\n*F\n+ 1 MANonStandardPassDetailsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel\n*L\n87#1:216\n87#1:217,5\n87#1:222,10\n87#1:232\n87#1:235\n87#1:236\n89#1:237,10\n89#1:247\n89#1:249\n89#1:250\n87#1:234\n89#1:248\n*E\n"})
public final class MANonStandardPassDetailsViewModel extends r1 {

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final MANonStandardDetailsAnalyticsHelper analyticsHelper;

    @NotNull
    private final PassDetailsContentRepository contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DetailsEntitlementRepository entitlementRepository;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.k facilityTypeContainer;

    @NotNull
    private final MANonStandardDetailsVariantProvider nonStandardVariantProvider;

    @Nullable
    private Function0<Unit> redeemListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "", "<init>", "()V", "Loading", "EntitlementInformationOutdated", "Error", "DetailsRetrieved", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$DetailsRetrieved;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$EntitlementInformationOutdated;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$Loading;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static abstract class UiState {

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$DetailsRetrieved;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "title", "", "items", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getDirectionsFacilityId", "entitlementParks", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getGetDirectionsFacilityId", "getEntitlementParks", "component1", "component2", "component3", "component4", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class DetailsRetrieved extends UiState {

            @Nullable
            private final List<EntitlementParkModel> entitlementParks;

            @Nullable
            private final String getDirectionsFacilityId;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DetailsRetrieved(@NotNull String str, @NotNull List<? extends MADiffUtilAdapterItem> list, @Nullable String str2, @Nullable List<EntitlementParkModel> list2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(list, "items");
                this.title = str;
                this.items = list;
                this.getDirectionsFacilityId = str2;
                this.entitlementParks = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DetailsRetrieved copy$default(DetailsRetrieved detailsRetrieved, String str, List list, String str2, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = detailsRetrieved.title;
                }
                if ((i & 2) != 0) {
                    list = detailsRetrieved.items;
                }
                if ((i & 4) != 0) {
                    str2 = detailsRetrieved.getDirectionsFacilityId;
                }
                if ((i & 8) != 0) {
                    list2 = detailsRetrieved.entitlementParks;
                }
                return detailsRetrieved.copy(str, list, str2, list2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.items;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getGetDirectionsFacilityId() {
                return this.getDirectionsFacilityId;
            }

            @Nullable
            public final List<EntitlementParkModel> component4() {
                return this.entitlementParks;
            }

            @NotNull
            public final DetailsRetrieved copy(@NotNull String title, @NotNull List<? extends MADiffUtilAdapterItem> items, @Nullable String getDirectionsFacilityId, @Nullable List<EntitlementParkModel> entitlementParks) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(items, "items");
                return new DetailsRetrieved(title, items, getDirectionsFacilityId, entitlementParks);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DetailsRetrieved)) {
                    return false;
                }
                DetailsRetrieved detailsRetrieved = (DetailsRetrieved) other;
                return Intrinsics.areEqual(this.title, detailsRetrieved.title) && Intrinsics.areEqual(this.items, detailsRetrieved.items) && Intrinsics.areEqual(this.getDirectionsFacilityId, detailsRetrieved.getDirectionsFacilityId) && Intrinsics.areEqual(this.entitlementParks, detailsRetrieved.entitlementParks);
            }

            @Nullable
            public final List<EntitlementParkModel> getEntitlementParks() {
                return this.entitlementParks;
            }

            @Nullable
            public final String getGetDirectionsFacilityId() {
                return this.getDirectionsFacilityId;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iHashCode = ((this.title.hashCode() * 31) + this.items.hashCode()) * 31;
                String str = this.getDirectionsFacilityId;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                List<EntitlementParkModel> list = this.entitlementParks;
                return iHashCode2 + (list != null ? list.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "DetailsRetrieved(title=" + this.title + ", items=" + this.items + ", getDirectionsFacilityId=" + this.getDirectionsFacilityId + ", entitlementParks=" + this.entitlementParks + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$EntitlementInformationOutdated;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class EntitlementInformationOutdated extends UiState {

            @NotNull
            public static final EntitlementInformationOutdated INSTANCE = new EntitlementInformationOutdated();

            private EntitlementInformationOutdated() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class Error extends UiState {

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class Loading extends UiState {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EntitlementTypeModel.values().length];
            try {
                iArr[EntitlementTypeModel.NON_STANDARD_NON_INVENTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementTypeModel.NON_STANDARD_INVENTORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementTypeModel.STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EntitlementReasonModel.values().length];
            try {
                iArr2[EntitlementReasonModel.ACCESSIBILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EntitlementReasonModel.ADVANCED_ACCESSIBILITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsViewModel$getDetails$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsViewModel$getDetails$1", f = "MANonStandardPassDetailsViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $entitlementId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MANonStandardPassDetailsViewModel.this.new AnonymousClass1(this.$entitlementId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MANonStandardPassDetailsViewModel.this.setLoading();
                r0 r0Var2 = MANonStandardPassDetailsViewModel.this._state;
                MANonStandardPassDetailsViewModel mANonStandardPassDetailsViewModel = MANonStandardPassDetailsViewModel.this;
                String str = this.$entitlementId;
                this.L$0 = r0Var2;
                this.label = 1;
                Object passDetails = mANonStandardPassDetailsViewModel.getPassDetails(str, this);
                if (passDetails == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = passDetails;
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsViewModel$getEntitlementDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsViewModel", f = "MANonStandardPassDetailsViewModel.kt", i = {o0.UNKNOWN_PREFIX_VALUE, o0.UNKNOWN_PREFIX_VALUE}, l = {132}, m = "getEntitlementDetails", n = {"entitlementId", "result"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00181(Continuation<? super C00181> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MANonStandardPassDetailsViewModel.this.getEntitlementDetails(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsViewModel$getPassDetails$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel$UiState;"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsViewModel$getPassDetails$2", f = "MANonStandardPassDetailsViewModel.kt", i = {o0.UNKNOWN_PREFIX_VALUE}, l = {121}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ String $entitlementId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MANonStandardPassDetailsViewModel.this.new AnonymousClass2(this.$entitlementId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Success screenContent = MANonStandardPassDetailsViewModel.this.contentRepository.getScreenContent();
                if (!(screenContent instanceof Result.Success)) {
                    if (!(screenContent instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MANonStandardPassDetailsViewModel.this.crashHelper.recordHandledException(new Exception("Failed to fetch pass Details for Entitlement id " + this.$entitlementId, ((Result.Failure) screenContent).getException()));
                    return UiState.Error.INSTANCE;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                this.label = 1;
                obj = MANonStandardPassDetailsViewModel.this.getEntitlementDetails(this.$entitlementId, screenContent, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (UiState) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MANonStandardPassDetailsViewModel(@NotNull PassDetailsContentRepository passDetailsContentRepository, @NotNull DetailsEntitlementRepository detailsEntitlementRepository, @NotNull MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, @NotNull l lVar, @NotNull com.disney.wdpro.facilityui.manager.k kVar, @NotNull MANonStandardDetailsAnalyticsHelper mANonStandardDetailsAnalyticsHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(passDetailsContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(detailsEntitlementRepository, "entitlementRepository");
        Intrinsics.checkNotNullParameter(mANonStandardDetailsVariantProvider, "nonStandardVariantProvider");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(kVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(mANonStandardDetailsAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.contentRepository = passDetailsContentRepository;
        this.entitlementRepository = detailsEntitlementRepository;
        this.nonStandardVariantProvider = mANonStandardDetailsVariantProvider;
        this.facilityRepository = lVar;
        this.facilityTypeContainer = kVar;
        this.analyticsHelper = mANonStandardDetailsAnalyticsHelper;
        this.crashHelper = oVar;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getEntitlementDetails(String str, Result.Success<PassDetailsScreenContent> success, Continuation<? super UiState> continuation) throws NoWhenBranchMatchedException {
        C00181 c00181;
        if (continuation instanceof C00181) {
            c00181 = (C00181) continuation;
            int i = c00181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00181.label = i - Integer.MIN_VALUE;
            } else {
                c00181 = new C00181(continuation);
            }
        } else {
            c00181 = new C00181(continuation);
        }
        Object entitlementDetails = c00181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00181.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(entitlementDetails);
            DetailsEntitlementRepository detailsEntitlementRepository = this.entitlementRepository;
            c00181.L$0 = str;
            c00181.L$1 = success;
            c00181.label = 1;
            entitlementDetails = detailsEntitlementRepository.getEntitlementDetails(str, c00181);
            if (entitlementDetails == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            success = (Result.Success) c00181.L$1;
            str = (String) c00181.L$0;
            ResultKt.throwOnFailure(entitlementDetails);
        }
        Result.Success success2 = (Result) entitlementDetails;
        if (success2 instanceof Result.Success) {
            EntitlementDetails entitlementDetails2 = (EntitlementDetails) success2.getData();
            return EntitlementDetailModelsKt.hasAtleastOneUseRemaining(entitlementDetails2.getGuests()) ? onGetEntitlementDetailsSuccess(entitlementDetails2, (PassDetailsScreenContent) success.getData()) : UiState.EntitlementInformationOutdated.INSTANCE;
        }
        if (!(success2 instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new Exception("Failed to fetch entitlement Details for id " + str, ((Result.Failure) success2).getException()));
        return UiState.Error.INSTANCE;
    }

    private final v getFinderItem(String facilityId) {
        w wVarD;
        Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId = FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(this.facilityRepository, facilityId);
        if (facilityExhaustiveSearchAttractionsAndEntertainmentForId == null || (wVarD = this.facilityTypeContainer.d(facilityExhaustiveSearchAttractionsAndEntertainmentForId)) == null) {
            return null;
        }
        return new v(facilityExhaustiveSearchAttractionsAndEntertainmentForId, wVarD);
    }

    private final List<v> getFinderItems(List<EntitlementParkModel> parks) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = parks.iterator();
        while (it.hasNext()) {
            List<String> includedExperienceIds = ((EntitlementParkModel) it.next()).getIncludedExperienceIds();
            if (includedExperienceIds == null) {
                includedExperienceIds = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, includedExperienceIds);
        }
        ArrayList<Facility> arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String str = (String) it2.next();
            Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId = str != null ? FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(this.facilityRepository, str) : null;
            if (facilityExhaustiveSearchAttractionsAndEntertainmentForId != null) {
                arrayList2.add(facilityExhaustiveSearchAttractionsAndEntertainmentForId);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Facility facility : arrayList2) {
            w wVarD = this.facilityTypeContainer.d(facility);
            v vVar = wVarD == null ? null : new v(facility, wVarD);
            if (vVar != null) {
                arrayList3.add(vVar);
            }
        }
        return arrayList3;
    }

    private final UiState getNOIUiState(EntitlementDetails entitlement, PassDetailsScreenContent screenContent) {
        List nonStandardInventoryViewTypes$ma_detail_ui_release$default = MANonStandardDetailsVariantProvider.getNonStandardInventoryViewTypes$ma_detail_ui_release$default(this.nonStandardVariantProvider, entitlement, screenContent, null, 4, null);
        trackNonStandardPassDetailsRetrieval(entitlement);
        String screenTitle = getScreenTitle(entitlement.getReason(), screenContent);
        Facility experienceFacility = entitlement.getExperienceFacility();
        return new UiState.DetailsRetrieved(screenTitle, nonStandardInventoryViewTypes$ma_detail_ui_release$default, experienceFacility != null ? experienceFacility.getId() : null, entitlement.getIncludedParks());
    }

    private final UiState getNONUiState(EntitlementDetails entitlement, PassDetailsScreenContent screenContent) {
        List<MADiffUtilAdapterItem> viewTypesBasedOnDates$ma_detail_ui_release;
        EntitlementReasonModel reason = entitlement.getReason();
        if (reason != null ? reason.isAccessibility() : false) {
            int i = WhenMappings.$EnumSwitchMapping$1[reason.ordinal()];
            if (i != 1) {
                viewTypesBasedOnDates$ma_detail_ui_release = i != 2 ? CollectionsKt.emptyList() : this.nonStandardVariantProvider.getFDSViewTypes$ma_detail_ui_release(entitlement, screenContent, new MANonStandardPassDetailsViewModel$getNONUiState$viewTypes$2(this));
            } else {
                viewTypesBasedOnDates$ma_detail_ui_release = this.nonStandardVariantProvider.getDisabilityAccessServiceViewTypes$ma_detail_ui_release(entitlement, screenContent, new MANonStandardPassDetailsViewModel$getNONUiState$viewTypes$1(this));
            }
        } else {
            viewTypesBasedOnDates$ma_detail_ui_release = this.nonStandardVariantProvider.getViewTypesBasedOnDates$ma_detail_ui_release(entitlement, screenContent, new MANonStandardPassDetailsViewModel$getNONUiState$viewTypes$3(this));
        }
        trackNonStandardPassDetailsRetrieval(entitlement);
        String screenTitle = getScreenTitle(reason, screenContent);
        Facility experienceFacility = entitlement.getExperienceFacility();
        return new UiState.DetailsRetrieved(screenTitle, viewTypesBasedOnDates$ma_detail_ui_release, experienceFacility != null ? experienceFacility.getId() : null, entitlement.getIncludedParks());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPassDetails(String str, Continuation<? super UiState> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }

    private final String getScreenTitle(EntitlementReasonModel reason, PassDetailsScreenContent screenContent) {
        int i = reason == null ? -1 : WhenMappings.$EnumSwitchMapping$1[reason.ordinal()];
        if (i != 1) {
            return i != 2 ? screenContent.getCommon().getTitle().getText() : screenContent.getFds().getTitle().getText();
        }
        return screenContent.getDas().getTitle().getText();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final UiState onGetEntitlementDetailsSuccess(EntitlementDetails entitlementDetails, PassDetailsScreenContent screenContent) throws NoWhenBranchMatchedException {
        EntitlementTypeModel type = entitlementDetails.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == -1) {
            this.crashHelper.recordHandledException(new Exception("Entitlement type is null in the response."));
            return UiState.Error.INSTANCE;
        }
        if (i == 1) {
            return getNONUiState(entitlementDetails, screenContent);
        }
        if (i == 2) {
            return getNOIUiState(entitlementDetails, screenContent);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new Exception("NonStandard ViewModel called with Standard Entitlement id"));
        return UiState.Error.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRedeemCtaClicked() {
        Function0<Unit> function0 = this.redeemListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoading() {
        this._state.setValue(UiState.Loading.INSTANCE);
    }

    private final void trackNonStandardPassDetailsRetrieval(EntitlementDetails entitlement) {
        MANonStandardDetailsAnalyticsHelper mANonStandardDetailsAnalyticsHelper = this.analyticsHelper;
        int size = entitlement.getGuests().size();
        LocalDateTime startDateTime = entitlement.getStartDateTime();
        LocalDateTime endDateTime = entitlement.getEndDateTime();
        EntitlementReasonModel reason = entitlement.getReason();
        mANonStandardDetailsAnalyticsHelper.trackSelectedNonStandardPassDetails(size, startDateTime, endDateTime, reason != null ? reason.isDisabilityAccessService() : false);
    }

    public final void getDetails(@NotNull String entitlementId) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(entitlementId, null), 3, (Object) null);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void init(@NotNull Function0<Unit> redeemListener) {
        Intrinsics.checkNotNullParameter(redeemListener, "redeemListener");
        this.redeemListener = redeemListener;
    }

    public final void onAccessibilityOtherInfoHeaderClicked() {
        this.analyticsHelper.trackAccessibilityOtherInfoExpandOrCollapse();
    }

    public final void onFindOnMapCtaClicked(@NotNull List<EntitlementParkModel> parks, @NotNull Function1<? super List<? extends x>, Unit> showMap) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(showMap, "showMap");
        showMap.invoke(getFinderItems(parks));
    }

    public final void onGetDirectionsClicked() {
        this.analyticsHelper.trackGetDirections();
    }

    public final void onFindOnMapCtaClicked(@NotNull String facilityId, @NotNull Function1<? super x, Unit> showMap) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(showMap, "showMap");
        showMap.invoke(getFinderItem(facilityId));
    }
}
