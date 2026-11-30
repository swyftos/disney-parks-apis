package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.k;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.adapter.delegates.MAReplacementExperienceDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.facility.FacilityRepositoryExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.v;
import ro.w;
import ro.x;
import ya0.o0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00012B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u00162\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020&0.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel;", "Landroidx/lifecycle/r1;", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/k;", "facilityTypeContainer", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "navigationOutputs", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "parkDestinationSpecificHandler", "<init>", "(Lyn/l;Lcom/disney/wdpro/facilityui/manager/k;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewTypeFactory;Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;)V", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "park", "", "Lro/x;", "getFinderItems", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;)Ljava/util/List;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementParkInfo;", "parks", "Lkotlinx/coroutines/f2;", "initFlow", "(Ljava/util/List;)Lkotlinx/coroutines/f2;", "onParkSelected", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;)Lkotlinx/coroutines/f2;", "Lkotlin/Function1;", "", "showMap", "onMapSelected", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/f2;", "Lyn/l;", "Lcom/disney/wdpro/facilityui/manager/k;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewTypeFactory;", "Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "currentParkSelected", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$Model;", "onExperienceSelected", "Lkotlin/jvm/functions/Function1;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAReplacementOptionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAReplacementOptionsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1642#2,10:199\n1915#2:209\n1916#2:211\n1652#2:212\n1642#2,10:213\n1915#2:223\n1916#2:225\n1652#2:226\n1#3:210\n1#3:224\n*S KotlinDebug\n*F\n+ 1 MAReplacementOptionsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel\n*L\n123#1:199,10\n123#1:209\n123#1:211\n123#1:212\n125#1:213,10\n125#1:223\n125#1:225\n125#1:226\n123#1:210\n125#1:224\n*E\n"})
public final class MAReplacementOptionsViewModel extends r1 {

    @NotNull
    private final r0<UiState> _state;

    @Nullable
    private MAReplacementParkInfoUiModel currentParkSelected;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final k facilityTypeContainer;

    @NotNull
    private final MADetailNavigationOutputs navigationOutputs;

    @NotNull
    private final Function1<MAReplacementExperienceDelegateAdapter.Model, Unit> onExperienceSelected;

    @NotNull
    private final ParkDestinationSpecificHandler parkDestinationSpecificHandler;

    @NotNull
    private final MAReplacementOptionsViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState;", "", "<init>", "()V", "Initialization", "ParkSelected", "Error", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$Initialization;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$ParkSelected;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static abstract class UiState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class Error extends UiState {

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013JT\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0013R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b)\u0010\u0013R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b*\u0010\u0013¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$Initialization;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "initialParkSelected", "", "parks", "Lro/x;", "finderItems", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "viewTypes", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "component1", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component2", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "component3", "()Ljava/util/List;", "component4", "component5", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$Initialization;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", MADetailCMSLabelInfo.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "getInitialParkSelected", "Ljava/util/List;", "getParks", "getFinderItems", "getViewTypes", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class Initialization extends UiState {

            @NotNull
            private final List<x> finderItems;

            @NotNull
            private final MAReplacementParkInfoUiModel initialParkSelected;

            @NotNull
            private final List<MAReplacementParkInfoUiModel> parks;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Initialization(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel, @NotNull List<MAReplacementParkInfoUiModel> list, @NotNull List<? extends x> list2, @NotNull List<? extends MADiffUtilAdapterItem> list3) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(mAReplacementParkInfoUiModel, "initialParkSelected");
                Intrinsics.checkNotNullParameter(list, "parks");
                Intrinsics.checkNotNullParameter(list2, "finderItems");
                Intrinsics.checkNotNullParameter(list3, "viewTypes");
                this.screenTitle = textWithAccessibility;
                this.initialParkSelected = mAReplacementParkInfoUiModel;
                this.parks = list;
                this.finderItems = list2;
                this.viewTypes = list3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Initialization copy$default(Initialization initialization, TextWithAccessibility textWithAccessibility, MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel, List list, List list2, List list3, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = initialization.screenTitle;
                }
                if ((i & 2) != 0) {
                    mAReplacementParkInfoUiModel = initialization.initialParkSelected;
                }
                if ((i & 4) != 0) {
                    list = initialization.parks;
                }
                if ((i & 8) != 0) {
                    list2 = initialization.finderItems;
                }
                if ((i & 16) != 0) {
                    list3 = initialization.viewTypes;
                }
                List list4 = list3;
                List list5 = list;
                return initialization.copy(textWithAccessibility, mAReplacementParkInfoUiModel, list5, list2, list4);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAReplacementParkInfoUiModel getInitialParkSelected() {
                return this.initialParkSelected;
            }

            @NotNull
            public final List<MAReplacementParkInfoUiModel> component3() {
                return this.parks;
            }

            @NotNull
            public final List<x> component4() {
                return this.finderItems;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component5() {
                return this.viewTypes;
            }

            @NotNull
            public final Initialization copy(@NotNull TextWithAccessibility screenTitle, @NotNull MAReplacementParkInfoUiModel initialParkSelected, @NotNull List<MAReplacementParkInfoUiModel> parks, @NotNull List<? extends x> finderItems, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(initialParkSelected, "initialParkSelected");
                Intrinsics.checkNotNullParameter(parks, "parks");
                Intrinsics.checkNotNullParameter(finderItems, "finderItems");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new Initialization(screenTitle, initialParkSelected, parks, finderItems, viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Initialization)) {
                    return false;
                }
                Initialization initialization = (Initialization) other;
                return Intrinsics.areEqual(this.screenTitle, initialization.screenTitle) && Intrinsics.areEqual(this.initialParkSelected, initialization.initialParkSelected) && Intrinsics.areEqual(this.parks, initialization.parks) && Intrinsics.areEqual(this.finderItems, initialization.finderItems) && Intrinsics.areEqual(this.viewTypes, initialization.viewTypes);
            }

            @NotNull
            public final List<x> getFinderItems() {
                return this.finderItems;
            }

            @NotNull
            public final MAReplacementParkInfoUiModel getInitialParkSelected() {
                return this.initialParkSelected;
            }

            @NotNull
            public final List<MAReplacementParkInfoUiModel> getParks() {
                return this.parks;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((((this.screenTitle.hashCode() * 31) + this.initialParkSelected.hashCode()) * 31) + this.parks.hashCode()) * 31) + this.finderItems.hashCode()) * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "Initialization(screenTitle=" + this.screenTitle + ", initialParkSelected=" + this.initialParkSelected + ", parks=" + this.parks + ", finderItems=" + this.finderItems + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b!\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$ParkSelected;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "selectedPark", "", "Lro/x;", "finderItems", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "viewTypes", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;Ljava/util/List;Ljava/util/List;)V", "component1", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "component2", "()Ljava/util/List;", "component3", "copy", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$UiState$ParkSelected;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", MADetailCMSLabelInfo.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "getSelectedPark", "Ljava/util/List;", "getFinderItems", "getViewTypes", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class ParkSelected extends UiState {

            @NotNull
            private final List<x> finderItems;

            @NotNull
            private final MAReplacementParkInfoUiModel selectedPark;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ParkSelected(@NotNull MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel, @NotNull List<? extends x> list, @NotNull List<? extends MADiffUtilAdapterItem> list2) {
                super(null);
                Intrinsics.checkNotNullParameter(mAReplacementParkInfoUiModel, "selectedPark");
                Intrinsics.checkNotNullParameter(list, "finderItems");
                Intrinsics.checkNotNullParameter(list2, "viewTypes");
                this.selectedPark = mAReplacementParkInfoUiModel;
                this.finderItems = list;
                this.viewTypes = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ParkSelected copy$default(ParkSelected parkSelected, MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAReplacementParkInfoUiModel = parkSelected.selectedPark;
                }
                if ((i & 2) != 0) {
                    list = parkSelected.finderItems;
                }
                if ((i & 4) != 0) {
                    list2 = parkSelected.viewTypes;
                }
                return parkSelected.copy(mAReplacementParkInfoUiModel, list, list2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAReplacementParkInfoUiModel getSelectedPark() {
                return this.selectedPark;
            }

            @NotNull
            public final List<x> component2() {
                return this.finderItems;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component3() {
                return this.viewTypes;
            }

            @NotNull
            public final ParkSelected copy(@NotNull MAReplacementParkInfoUiModel selectedPark, @NotNull List<? extends x> finderItems, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes) {
                Intrinsics.checkNotNullParameter(selectedPark, "selectedPark");
                Intrinsics.checkNotNullParameter(finderItems, "finderItems");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new ParkSelected(selectedPark, finderItems, viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ParkSelected)) {
                    return false;
                }
                ParkSelected parkSelected = (ParkSelected) other;
                return Intrinsics.areEqual(this.selectedPark, parkSelected.selectedPark) && Intrinsics.areEqual(this.finderItems, parkSelected.finderItems) && Intrinsics.areEqual(this.viewTypes, parkSelected.viewTypes);
            }

            @NotNull
            public final List<x> getFinderItems() {
                return this.finderItems;
            }

            @NotNull
            public final MAReplacementParkInfoUiModel getSelectedPark() {
                return this.selectedPark;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((this.selectedPark.hashCode() * 31) + this.finderItems.hashCode()) * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "ParkSelected(selectedPark=" + this.selectedPark + ", finderItems=" + this.finderItems + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewModel$initFlow$1", f = "MAReplacementOptionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMAReplacementOptionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAReplacementOptionsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$initFlow$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1606#2:199\n1617#2:200\n1924#2,2:201\n1926#2:204\n1618#2:205\n1#3:203\n*S KotlinDebug\n*F\n+ 1 MAReplacementOptionsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewModel$initFlow$1\n*L\n80#1:199\n80#1:200\n80#1:201,2\n80#1:204\n80#1:205\n80#1:203\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<MAReplacementOptionsFragment.MAReplacementParkInfo> $parks;
        int label;
        final /* synthetic */ MAReplacementOptionsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<MAReplacementOptionsFragment.MAReplacementParkInfo> list, MAReplacementOptionsViewModel mAReplacementOptionsViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$parks = list;
            this.this$0 = mAReplacementOptionsViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$parks, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String name;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List listSortedWith = CollectionsKt.sortedWith(this.$parks, this.this$0.parkDestinationSpecificHandler.getParkComparator());
            MAReplacementOptionsViewModel mAReplacementOptionsViewModel = this.this$0;
            List<MAReplacementOptionsFragment.MAReplacementParkInfo> list = this.$parks;
            ArrayList arrayList = new ArrayList();
            Iterator it = listSortedWith.iterator();
            int i = 0;
            while (true) {
                MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MAReplacementOptionsFragment.MAReplacementParkInfo mAReplacementParkInfo = (MAReplacementOptionsFragment.MAReplacementParkInfo) next;
                Facility facilityFindWithId = mAReplacementOptionsViewModel.facilityRepository.findWithId(FacilityRepositoryExtensionsKt.getDatabaseId(Facility.FacilityDataType.THEME_PARK, mAReplacementParkInfo.getParkId()));
                if (facilityFindWithId != null && (name = facilityFindWithId.getName()) != null) {
                    mAReplacementParkInfoUiModel = new MAReplacementParkInfoUiModel(mAReplacementParkInfo.getParkId(), name, name + " " + i2 + " of " + list.size(), mAReplacementParkInfo.getIncludedExperienceIds(), mAReplacementParkInfo.getExcludedExperienceIds());
                }
                if (mAReplacementParkInfoUiModel != null) {
                    arrayList.add(mAReplacementParkInfoUiModel);
                }
                i = i2;
            }
            MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel2 = this.this$0.currentParkSelected != null ? this.this$0.currentParkSelected : (MAReplacementParkInfoUiModel) CollectionsKt.firstOrNull(arrayList);
            if (mAReplacementParkInfoUiModel2 != null) {
                this.this$0.currentParkSelected = mAReplacementParkInfoUiModel2;
                this.this$0._state.setValue(new UiState.Initialization(new TextWithAccessibility("Experience Options", (String) null, 2, (DefaultConstructorMarker) null), mAReplacementParkInfoUiModel2, arrayList, this.this$0.getFinderItems(mAReplacementParkInfoUiModel2), this.this$0.viewTypeFactory.invoke(mAReplacementParkInfoUiModel2, this.this$0.onExperienceSelected)));
            } else {
                this.this$0._state.setValue(UiState.Error.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewModel$onMapSelected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewModel$onMapSelected$1", f = "MAReplacementOptionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00191 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<List<? extends x>, Unit> $showMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00191(Function1<? super List<? extends x>, Unit> function1, Continuation<? super C00191> continuation) {
            super(2, continuation);
            this.$showMap = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MAReplacementOptionsViewModel.this.new C00191(this.$showMap, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel = MAReplacementOptionsViewModel.this.currentParkSelected;
            if (mAReplacementParkInfoUiModel != null) {
                this.$showMap.invoke(MAReplacementOptionsViewModel.this.getFinderItems(mAReplacementParkInfoUiModel));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewModel$onParkSelected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewModel$onParkSelected$1", f = "MAReplacementOptionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00201 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MAReplacementParkInfoUiModel $park;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00201(MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel, Continuation<? super C00201> continuation) {
            super(2, continuation);
            this.$park = mAReplacementParkInfoUiModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MAReplacementOptionsViewModel.this.new C00201(this.$park, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MAReplacementOptionsViewModel.this.currentParkSelected = this.$park;
            r0 r0Var = MAReplacementOptionsViewModel.this._state;
            MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel = this.$park;
            r0Var.setValue(new UiState.ParkSelected(mAReplacementParkInfoUiModel, MAReplacementOptionsViewModel.this.getFinderItems(mAReplacementParkInfoUiModel), MAReplacementOptionsViewModel.this.viewTypeFactory.invoke(this.$park, MAReplacementOptionsViewModel.this.onExperienceSelected)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MAReplacementOptionsViewModel(@NotNull l lVar, @NotNull k kVar, @NotNull MAReplacementOptionsViewTypeFactory mAReplacementOptionsViewTypeFactory, @NotNull MADetailNavigationOutputs mADetailNavigationOutputs, @NotNull ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(kVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(mAReplacementOptionsViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(mADetailNavigationOutputs, "navigationOutputs");
        Intrinsics.checkNotNullParameter(parkDestinationSpecificHandler, "parkDestinationSpecificHandler");
        this.facilityRepository = lVar;
        this.facilityTypeContainer = kVar;
        this.viewTypeFactory = mAReplacementOptionsViewTypeFactory;
        this.navigationOutputs = mADetailNavigationOutputs;
        this.parkDestinationSpecificHandler = parkDestinationSpecificHandler;
        this._state = new r0<>();
        this.onExperienceSelected = new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.h
            public final Object invoke(Object obj) {
                return MAReplacementOptionsViewModel.onExperienceSelected$lambda$0(this.a, (MAReplacementExperienceDelegateAdapter.Model) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<x> getFinderItems(MAReplacementParkInfoUiModel park) {
        List<String> includedExperienceIds = park.getIncludedExperienceIds();
        ArrayList<Facility> arrayList = new ArrayList();
        Iterator<T> it = includedExperienceIds.iterator();
        while (it.hasNext()) {
            Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId = FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(this.facilityRepository, (String) it.next());
            if (facilityExhaustiveSearchAttractionsAndEntertainmentForId != null) {
                arrayList.add(facilityExhaustiveSearchAttractionsAndEntertainmentForId);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Facility facility : arrayList) {
            w wVarD = this.facilityTypeContainer.d(facility);
            v vVar = wVarD == null ? null : new v(facility, wVarD);
            if (vVar != null) {
                arrayList2.add(vVar);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onExperienceSelected$lambda$0(MAReplacementOptionsViewModel mAReplacementOptionsViewModel, MAReplacementExperienceDelegateAdapter.Model model) {
        Intrinsics.checkNotNullParameter(model, "it");
        mAReplacementOptionsViewModel.navigationOutputs.onNavigateToFinderDetails(model.getId());
        return Unit.INSTANCE;
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    @NotNull
    public final f2 initFlow(@NotNull List<MAReplacementOptionsFragment.MAReplacementParkInfo> parks) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(parks, this, null), 3, (Object) null);
    }

    @NotNull
    public final f2 onMapSelected(@NotNull Function1<? super List<? extends x>, Unit> showMap) {
        Intrinsics.checkNotNullParameter(showMap, "showMap");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00191(showMap, null), 3, (Object) null);
    }

    @NotNull
    public final f2 onParkSelected(@NotNull MAReplacementParkInfoUiModel park) {
        Intrinsics.checkNotNullParameter(park, "park");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00201(park, null), 3, (Object) null);
    }
}
