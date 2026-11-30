package com.disney.wdpro.ma.das.ui.booking.primary_selection.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionScreenContentRepository;
import com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.domain.model.DasPrimaryParty;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.party_selection.di.MANavigationClass;
import com.disney.wdpro.ma.das.ui.booking.party_selection.navigation.DasBookingPartyNavData;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics.DasPrimarySelectionAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.factory.DasPrimarySelectionViewTypeFactory;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.navigation.DasPrimarySelectionNavData;
import com.disney.wdpro.ma.das.ui.common.models.DasFullScreenLoaderConfig;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import java.time.LocalDate;
import java.time.LocalTime;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0002IHBO\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\b\u0001\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0018¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00104R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00105R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00107R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u0018\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010:R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020$0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepository;", "screenContentRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;", "selectedPartyCache", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "screenActionController", "Ljava/lang/Class;", "navigationClass", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/analytics/DasPrimarySelectionAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory;Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepository;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;Ljava/lang/Class;Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/analytics/DasPrimarySelectionAnalyticsHelper;Lcom/disney/wdpro/analytics/o;)V", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "primaryGuestList", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenContent", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", _UrlKt.FRAGMENT_ENCODE_SET, "guestId", "setPrimaryGuest", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "bookingPartyNavData", "analyticsTrackContinueAction", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;)V", "onResumeFlow", "()V", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "radioIconData", "onCheckChanged", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;)V", "Lkotlinx/coroutines/f2;", "onContinueClicked", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepository;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "Ljava/lang/Class;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/analytics/DasPrimarySelectionAnalyticsHelper;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContent;", "primaryNavData", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "bookingNavData", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "selectedGuestId", "Ljava/lang/String;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "Companion", "UIState", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasPrimarySelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasPrimarySelectionViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,189:1\n1563#2:190\n1634#2,3:191\n1563#2:194\n1634#2,3:195\n295#2,2:198\n295#2,2:200\n62#3,2:202\n71#3,2:204\n*S KotlinDebug\n*F\n+ 1 DasPrimarySelectionViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel\n*L\n89#1:190\n89#1:191,3\n126#1:194\n126#1:195,3\n145#1:198,2\n172#1:200,2\n179#1:202,2\n182#1:204,2\n*E\n"})
public final class DasPrimarySelectionViewModel extends r1 implements MAHyperionRadioGroup.MAOnCheckedChangeListener {
    private static final int NO_PARTY_FOUND = -1;

    @NotNull
    private final DasPrimarySelectionAnalyticsHelper analyticsHelper;

    @Nullable
    private DasBookingPartyNavData bookingNavData;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final Class<?> navigationClass;
    private DasPrimarySelectionNavData primaryNavData;

    @NotNull
    private final DasGraphActionControllerWithBackNavigation screenActionController;
    private DasPrimarySelectionScreenContent screenContent;

    @NotNull
    private final DasPrimarySelectionScreenContentRepository screenContentRepository;

    @Nullable
    private String selectedGuestId;

    @NotNull
    private final DasSelectedPartyCache selectedPartyCache;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final DasPrimarySelectionViewTypeFactory viewTypeFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Loading", "ScreenContentObtained", "ResumeScreenState", "PrimarySelection", "Error", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$PrimarySelection;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$ScreenContentObtained;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UIState {
            public static final int $stable = 0;

            @NotNull
            private final DasFullScreenLoaderConfig loaderConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull DasFullScreenLoaderConfig dasFullScreenLoaderConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(dasFullScreenLoaderConfig, "loaderConfig");
                this.loaderConfig = dasFullScreenLoaderConfig;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, DasFullScreenLoaderConfig dasFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasFullScreenLoaderConfig = loading.loaderConfig;
                }
                return loading.copy(dasFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Loading copy(@NotNull DasFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new Loading(loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderConfig, ((Loading) other).loaderConfig);
            }

            @NotNull
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            public int hashCode() {
                return this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$PrimarySelection;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PrimarySelection extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final PrimarySelection INSTANCE = new PrimarySelection();

            private PrimarySelection() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "isContinueEnabled", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "getViewTypes", "()Ljava/util/List;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButtonText", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueButtonText;
            private final boolean isContinueEnabled;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "continueButtonText");
                this.viewTypes = list;
                this.screenTitle = textWithAccessibility;
                this.continueButtonText = textWithAccessibility2;
                this.isContinueEnabled = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resumeScreenState.viewTypes;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = resumeScreenState.screenTitle;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = resumeScreenState.continueButtonText;
                }
                if ((i & 8) != 0) {
                    z = resumeScreenState.isContinueEnabled;
                }
                return resumeScreenState.copy(list, textWithAccessibility, textWithAccessibility2, z);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility continueButtonText, boolean isContinueEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
                return new ResumeScreenState(viewTypes, screenTitle, continueButtonText, isContinueEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.viewTypes, resumeScreenState.viewTypes) && Intrinsics.areEqual(this.screenTitle, resumeScreenState.screenTitle) && Intrinsics.areEqual(this.continueButtonText, resumeScreenState.continueButtonText) && this.isContinueEnabled == resumeScreenState.isContinueEnabled;
            }

            @NotNull
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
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
                return (((((this.viewTypes.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.continueButtonText.hashCode()) * 31) + Boolean.hashCode(this.isContinueEnabled);
            }

            public final boolean isContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(viewTypes=" + this.viewTypes + ", screenTitle=" + this.screenTitle + ", continueButtonText=" + this.continueButtonText + ", isContinueEnabled=" + this.isContinueEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;Ljava/util/List;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButtonText", "getLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "getViewTypes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentObtained extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueButtonText;

            @NotNull
            private final DasFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentObtained(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull DasFullScreenLoaderConfig dasFullScreenLoaderConfig, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "continueButtonText");
                Intrinsics.checkNotNullParameter(dasFullScreenLoaderConfig, "loaderConfig");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.screenTitle = textWithAccessibility;
                this.continueButtonText = textWithAccessibility2;
                this.loaderConfig = dasFullScreenLoaderConfig;
                this.viewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenContentObtained copy$default(ScreenContentObtained screenContentObtained, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, DasFullScreenLoaderConfig dasFullScreenLoaderConfig, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentObtained.screenTitle;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = screenContentObtained.continueButtonText;
                }
                if ((i & 4) != 0) {
                    dasFullScreenLoaderConfig = screenContentObtained.loaderConfig;
                }
                if ((i & 8) != 0) {
                    list = screenContentObtained.viewTypes;
                }
                return screenContentObtained.copy(textWithAccessibility, textWithAccessibility2, dasFullScreenLoaderConfig, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component4() {
                return this.viewTypes;
            }

            @NotNull
            public final ScreenContentObtained copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility continueButtonText, @NotNull DasFullScreenLoaderConfig loaderConfig, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new ScreenContentObtained(screenTitle, continueButtonText, loaderConfig, viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentObtained)) {
                    return false;
                }
                ScreenContentObtained screenContentObtained = (ScreenContentObtained) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentObtained.screenTitle) && Intrinsics.areEqual(this.continueButtonText, screenContentObtained.continueButtonText) && Intrinsics.areEqual(this.loaderConfig, screenContentObtained.loaderConfig) && Intrinsics.areEqual(this.viewTypes, screenContentObtained.viewTypes);
            }

            @NotNull
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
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
                return (((((this.screenTitle.hashCode() * 31) + this.continueButtonText.hashCode()) * 31) + this.loaderConfig.hashCode()) * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentObtained(screenTitle=" + this.screenTitle + ", continueButtonText=" + this.continueButtonText + ", loaderConfig=" + this.loaderConfig + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", "errorType", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UIState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<MABannerAction, Unit> bannerActionListener;

            @NotNull
            private final DasErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull DasErrors dasErrors, @Nullable Function1<? super MABannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(dasErrors, "errorType");
                this.errorType = dasErrors;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, DasErrors dasErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasErrors = error.errorType;
                }
                if ((i & 2) != 0) {
                    function1 = error.bannerActionListener;
                }
                return error.copy(dasErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final Function1<MABannerAction, Unit> component2() {
                return this.bannerActionListener;
            }

            @NotNull
            public final Error copy(@NotNull DasErrors errorType, @Nullable Function1<? super MABannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new Error(errorType, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.errorType, error.errorType) && Intrinsics.areEqual(this.bannerActionListener, error.bannerActionListener);
            }

            @Nullable
            public final Function1<MABannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                int iHashCode = this.errorType.hashCode() * 31;
                Function1<MABannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ Error(DasErrors dasErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(dasErrors, (i & 2) != 0 ? null : function1);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionViewModel$getScreenContent$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionViewModel", f = "DasPrimarySelectionViewModel.kt", i = {0}, l = {97}, m = "getScreenContent", n = {"primaryGuestList"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasPrimarySelectionViewModel.this.getScreenContent(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionViewModel$initFlow$1", f = "DasPrimarySelectionViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00151 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<DasGuestModel> $primaryGuestList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00151(List<DasGuestModel> list, Continuation<? super C00151> continuation) {
            super(2, continuation);
            this.$primaryGuestList = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasPrimarySelectionViewModel.this.new C00151(this.$primaryGuestList, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DasPrimarySelectionViewModel dasPrimarySelectionViewModel = DasPrimarySelectionViewModel.this;
                List<DasGuestModel> list = this.$primaryGuestList;
                this.label = 1;
                if (dasPrimarySelectionViewModel.getScreenContent(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionViewModel$onContinueClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionViewModel$onContinueClicked$1", f = "DasPrimarySelectionViewModel.kt", i = {0, 0}, l = {164}, m = "invokeSuspend", n = {"it", "$i$a$-let-DasPrimarySelectionViewModel$onContinueClicked$1$1"}, s = {"L$1", "I$0"}, v = 1)
    static final class C00161 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        C00161(Continuation<? super C00161> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasPrimarySelectionViewModel.this.new C00161(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            DasBookingPartyNavData dasBookingPartyNavData;
            DasPrimarySelectionViewModel dasPrimarySelectionViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DasBookingPartyNavData dasBookingPartyNavData2 = DasPrimarySelectionViewModel.this.bookingNavData;
                if (dasBookingPartyNavData2 != null) {
                    DasPrimarySelectionViewModel dasPrimarySelectionViewModel2 = DasPrimarySelectionViewModel.this;
                    DasSelectedPartyCache dasSelectedPartyCache = dasPrimarySelectionViewModel2.selectedPartyCache;
                    String guestId = dasBookingPartyNavData2.getPrimaryGuest().getGuestId();
                    this.L$0 = dasPrimarySelectionViewModel2;
                    this.L$1 = dasBookingPartyNavData2;
                    this.I$0 = 0;
                    this.label = 1;
                    if (dasSelectedPartyCache.setSelectedPrimaryId(guestId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dasBookingPartyNavData = dasBookingPartyNavData2;
                    dasPrimarySelectionViewModel = dasPrimarySelectionViewModel2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dasBookingPartyNavData = (DasBookingPartyNavData) this.L$1;
            dasPrimarySelectionViewModel = (DasPrimarySelectionViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            MAGraphActionController.handleAction$default(dasPrimarySelectionViewModel.screenActionController, dasPrimarySelectionViewModel.navigationClass, new DasNavigationScreenAction.CreatePartyAction(dasBookingPartyNavData, true), (List) null, 4, (Object) null);
            dasPrimarySelectionViewModel.analyticsTrackContinueAction(dasBookingPartyNavData);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasPrimarySelectionViewModel(@NotNull DasPrimarySelectionViewTypeFactory dasPrimarySelectionViewTypeFactory, @NotNull DasPrimarySelectionScreenContentRepository dasPrimarySelectionScreenContentRepository, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull DasSelectedPartyCache dasSelectedPartyCache, @NotNull DasGraphActionControllerWithBackNavigation dasGraphActionControllerWithBackNavigation, @MANavigationClass @NotNull Class<?> cls, @NotNull DasPrimarySelectionAnalyticsHelper dasPrimarySelectionAnalyticsHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(dasPrimarySelectionViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(dasPrimarySelectionScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(dasSelectedPartyCache, "selectedPartyCache");
        Intrinsics.checkNotNullParameter(dasGraphActionControllerWithBackNavigation, "screenActionController");
        Intrinsics.checkNotNullParameter(cls, "navigationClass");
        Intrinsics.checkNotNullParameter(dasPrimarySelectionAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.viewTypeFactory = dasPrimarySelectionViewTypeFactory;
        this.screenContentRepository = dasPrimarySelectionScreenContentRepository;
        this.facilityRepository = mAFacilityRepository;
        this.selectedPartyCache = dasSelectedPartyCache;
        this.screenActionController = dasGraphActionControllerWithBackNavigation;
        this.navigationClass = cls;
        this.analyticsHelper = dasPrimarySelectionAnalyticsHelper;
        this.crashHelper = oVar;
        this.stateLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void analyticsTrackContinueAction(DasBookingPartyNavData bookingPartyNavData) {
        Object next;
        List guests;
        DasPrimarySelectionNavData dasPrimarySelectionNavData = this.primaryNavData;
        DasPrimarySelectionNavData dasPrimarySelectionNavData2 = null;
        if (dasPrimarySelectionNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
            dasPrimarySelectionNavData = null;
        }
        Iterator<T> it = dasPrimarySelectionNavData.getPrimaryParties().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DasPrimaryParty) next).getPrimaryGuest().getGuestId(), bookingPartyNavData.getPrimaryGuest().getGuestId()));
        DasPrimaryParty dasPrimaryParty = (DasPrimaryParty) next;
        int size = (dasPrimaryParty == null || (guests = dasPrimaryParty.getGuests()) == null) ? NO_PARTY_FOUND : guests.size();
        MAFacilityRepository mAFacilityRepository = this.facilityRepository;
        DasPrimarySelectionNavData dasPrimarySelectionNavData3 = this.primaryNavData;
        if (dasPrimarySelectionNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
            dasPrimarySelectionNavData3 = null;
        }
        Result.Success successFindWithId = mAFacilityRepository.findWithId(dasPrimarySelectionNavData3.getFacilityInfo().getDbId());
        if (successFindWithId instanceof Result.Success) {
            MAFacility mAFacility = (MAFacility) successFindWithId.getData();
            DasPrimarySelectionAnalyticsHelper dasPrimarySelectionAnalyticsHelper = this.analyticsHelper;
            String name = mAFacility.getName();
            DasPrimarySelectionNavData dasPrimarySelectionNavData4 = this.primaryNavData;
            if (dasPrimarySelectionNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
            } else {
                dasPrimarySelectionNavData2 = dasPrimarySelectionNavData4;
            }
            dasPrimarySelectionAnalyticsHelper.trackActionContinue(size, name, dasPrimarySelectionNavData2.getFacilityInfo().getOneSourceId());
        }
        if (successFindWithId instanceof Result.Failure) {
            this.crashHelper.recordHandledException(new Exception(((Result.Failure) successFindWithId).getException()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getScreenContent(List<DasGuestModel> list, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object screenContent = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(screenContent);
            DasPrimarySelectionScreenContentRepository dasPrimarySelectionScreenContentRepository = this.screenContentRepository;
            anonymousClass1.L$0 = list;
            anonymousClass1.label = 1;
            screenContent = dasPrimarySelectionScreenContentRepository.getScreenContent(anonymousClass1);
            if (screenContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(screenContent);
        }
        Result.Success success = (Result) screenContent;
        if (success instanceof Result.Success) {
            DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent = (DasPrimarySelectionScreenContent) success.getData();
            this.screenContent = dasPrimarySelectionScreenContent;
            this.stateLiveData.setValue(new UIState.ScreenContentObtained(dasPrimarySelectionScreenContent.getScreenTitle(), dasPrimarySelectionScreenContent.getContinueCta(), new DasFullScreenLoaderConfig(false, dasPrimarySelectionScreenContent.getLoader().getText(), R.style.DasOnlyFadeOutAnimation), this.viewTypeFactory.getViewTypes(dasPrimarySelectionScreenContent, this.selectedGuestId, list, this)));
            setPrimaryGuest(this.selectedGuestId);
            this.analyticsHelper.trackStatePrimarySelectionScreenLoad(list.size());
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.stateLiveData.setValue(new UIState.Error(new DasErrors.General(false, null, 2, null), new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.e
                public final Object invoke(Object obj) {
                    return DasPrimarySelectionViewModel.getScreenContent$lambda$0(this.a, (MABannerAction) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getScreenContent$lambda$0(DasPrimarySelectionViewModel dasPrimarySelectionViewModel, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        dasPrimarySelectionViewModel.screenActionController.navigateOneStepBack();
        return Unit.INSTANCE;
    }

    private final void setPrimaryGuest(String guestId) {
        Object next;
        this.selectedGuestId = guestId;
        DasPrimarySelectionNavData dasPrimarySelectionNavData = this.primaryNavData;
        DasPrimarySelectionNavData dasPrimarySelectionNavData2 = null;
        if (dasPrimarySelectionNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
            dasPrimarySelectionNavData = null;
        }
        Iterator<T> it = dasPrimarySelectionNavData.getPrimaryParties().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DasPrimaryParty) next).getPrimaryGuest().getGuestId(), guestId));
        DasPrimaryParty dasPrimaryParty = (DasPrimaryParty) next;
        if (dasPrimaryParty != null) {
            DasPrimarySelectionNavData dasPrimarySelectionNavData3 = this.primaryNavData;
            if (dasPrimarySelectionNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
                dasPrimarySelectionNavData3 = null;
            }
            String bookingGuestId = dasPrimarySelectionNavData3.getBookingGuestId();
            DasGuestModel primaryGuest = dasPrimaryParty.getPrimaryGuest();
            List guests = dasPrimaryParty.getGuests();
            DasPrimarySelectionNavData dasPrimarySelectionNavData4 = this.primaryNavData;
            if (dasPrimarySelectionNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
                dasPrimarySelectionNavData4 = null;
            }
            MAFacility facilityInfo = dasPrimarySelectionNavData4.getFacilityInfo();
            DasPrimarySelectionNavData dasPrimarySelectionNavData5 = this.primaryNavData;
            if (dasPrimarySelectionNavData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
                dasPrimarySelectionNavData5 = null;
            }
            LocalDate validOnDate = dasPrimarySelectionNavData5.getValidOnDate();
            DasPrimarySelectionNavData dasPrimarySelectionNavData6 = this.primaryNavData;
            if (dasPrimarySelectionNavData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
                dasPrimarySelectionNavData6 = null;
            }
            LocalTime returnTime = dasPrimarySelectionNavData6.getReturnTime();
            DasPrimarySelectionNavData dasPrimarySelectionNavData7 = this.primaryNavData;
            if (dasPrimarySelectionNavData7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
                dasPrimarySelectionNavData7 = null;
            }
            List<DasPrimaryParty> primaryParties = dasPrimarySelectionNavData7.getPrimaryParties();
            DasPrimarySelectionNavData dasPrimarySelectionNavData8 = this.primaryNavData;
            if (dasPrimarySelectionNavData8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
            } else {
                dasPrimarySelectionNavData2 = dasPrimarySelectionNavData8;
            }
            this.bookingNavData = new DasBookingPartyNavData(bookingGuestId, primaryGuest, guests, facilityInfo, validOnDate, returnTime, true, primaryParties, dasPrimarySelectionNavData2.getCompletionDeeplink());
            this.stateLiveData.setValue(UIState.PrimarySelection.INSTANCE);
        }
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull DasPrimarySelectionNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.primaryNavData = navData;
        this.selectedGuestId = navData.getSelectedGuestId();
        List<DasPrimaryParty> primaryParties = navData.getPrimaryParties();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(primaryParties, 10));
        Iterator<T> it = primaryParties.iterator();
        while (it.hasNext()) {
            arrayList.add(((DasPrimaryParty) it.next()).getPrimaryGuest());
        }
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00151(arrayList, null), 3, (Object) null);
    }

    public void onCheckChanged(@Nullable MAHyperionRadioIconButton.RadioIconData radioIconData) {
        setPrimaryGuest(radioIconData != null ? radioIconData.getUniqueId() : null);
        this.analyticsHelper.trackActionSelectPrimary();
    }

    @NotNull
    public final f2 onContinueClicked() {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00161(null), 3, (Object) null);
    }

    public final void onResumeFlow() {
        DasPrimarySelectionViewTypeFactory dasPrimarySelectionViewTypeFactory = this.viewTypeFactory;
        DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent = this.screenContent;
        DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent2 = null;
        if (dasPrimarySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasPrimarySelectionScreenContent = null;
        }
        String str = this.selectedGuestId;
        DasPrimarySelectionNavData dasPrimarySelectionNavData = this.primaryNavData;
        if (dasPrimarySelectionNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryNavData");
            dasPrimarySelectionNavData = null;
        }
        List<DasPrimaryParty> primaryParties = dasPrimarySelectionNavData.getPrimaryParties();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(primaryParties, 10));
        Iterator<T> it = primaryParties.iterator();
        while (it.hasNext()) {
            arrayList.add(((DasPrimaryParty) it.next()).getPrimaryGuest());
        }
        List<MADiffUtilAdapterItem> viewTypes = dasPrimarySelectionViewTypeFactory.getViewTypes(dasPrimarySelectionScreenContent, str, arrayList, this);
        r0<UIState> r0Var = this.stateLiveData;
        DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent3 = this.screenContent;
        if (dasPrimarySelectionScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasPrimarySelectionScreenContent3 = null;
        }
        TextWithAccessibility screenTitle = dasPrimarySelectionScreenContent3.getScreenTitle();
        DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent4 = this.screenContent;
        if (dasPrimarySelectionScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            dasPrimarySelectionScreenContent2 = dasPrimarySelectionScreenContent4;
        }
        r0Var.setValue(new UIState.ResumeScreenState(viewTypes, screenTitle, dasPrimarySelectionScreenContent2.getContinueCta(), this.selectedGuestId != null));
    }
}
