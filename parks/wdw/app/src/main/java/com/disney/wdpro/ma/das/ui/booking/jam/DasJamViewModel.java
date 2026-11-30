package com.disney.wdpro.ma.das.ui.booking.jam;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContent;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.DasJamAcceptAndCloseAnalyticsData;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.DasJamAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamNavData;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamConflictType;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModelKt;
import com.disney.wdpro.ma.das.ui.booking.party_selection.di.MANavigationClass;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.config.DasReviewAndConfirmNavData;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.model.DasJamGuestModelToReviewSelectionGuestModelTransformer;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.jam.MAJamSectionsManager;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import kotlinx.coroutines.p0;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001MB\u008b\u0001\b\u0007\u0012\f\b\u0001\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012,\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000f0\tj\u0002`\u0010\u0012\u001e\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130%H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001d0)¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0014¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u00020\u00152\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001301¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0015¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0015¢\u0006\u0004\b7\u00106R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010:R:\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000f0\tj\u0002`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010;R,\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010<R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010=R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010>R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00130?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010DR\u0016\u0010.\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010IR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001d0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel;", "Landroidx/lifecycle/r1;", "Ljava/lang/Class;", "navigationClass", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasGraphActionController;", "screenActionController", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "sectionsManagerFactory", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasJamGuestModelToReviewSelectionGuestModelTransformer;", "reviewGuestModelTransformer", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAnalyticsHelper;Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory;Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasJamGuestModelToReviewSelectionGuestModelTransformer;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", "getDisplayItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "content", "getDisplayItemsSuccess", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;)Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", "getDisplayItemsFailure", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "guests", "navigateToReviewAndConfirm", "(Ljava/util/Set;)V", "Landroidx/lifecycle/m0;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "jamConfig", "screenConfig", "initFlow", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;)V", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "section", "onSectionRemoved", "(Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;)V", "onContinueButtonPressed", "()V", "acceptAndCloseClicked", "Ljava/lang/Class;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasJamGuestModelToReviewSelectionGuestModelTransformer;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager;", "sectionsManager", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager;", "remainingPartyMembers", "Ljava/util/Set;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAcceptAndCloseAnalyticsData;", "acceptAndCloseAnalyticsData", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAcceptAndCloseAnalyticsData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasJamViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasJamViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n59#2,2:236\n61#2,3:244\n1761#3,3:238\n774#3:241\n865#3,2:242\n774#3:247\n865#3,2:248\n1563#3:250\n1634#3,3:251\n1563#3:254\n1634#3,3:255\n*S KotlinDebug\n*F\n+ 1 DasJamViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel\n*L\n114#1:236,2\n114#1:244,3\n122#1:238,3\n126#1:241\n126#1:242,2\n221#1:247\n221#1:248,2\n221#1:250\n221#1:251,3\n222#1:254\n222#1:255,3\n*E\n"})
public final class DasJamViewModel extends r1 {
    public static final int $stable = 8;
    private DasJamAcceptAndCloseAnalyticsData acceptAndCloseAnalyticsData;

    @NotNull
    private final DasJamAnalyticsHelper analyticsHelper;
    private DasJamScreenContent content;

    @NotNull
    private final MAScreenContentSuspendRepository<DasJamScreenContent> contentRepository;

    @NotNull
    private final o crashHelper;
    private DasJamNavData jamConfig;

    @NotNull
    private final Class<?> navigationClass;
    private Set<DasJamGuestModel> remainingPartyMembers;

    @NotNull
    private final DasJamGuestModelToReviewSelectionGuestModelTransformer reviewGuestModelTransformer;

    @NotNull
    private final MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> screenActionController;
    private DasJamScreenConfig screenConfig;
    private MAJamSectionsManager<DasJamGuestModel> sectionsManager;

    @NotNull
    private final MAJamSectionsManager.Factory<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit> sectionsManagerFactory;

    @NotNull
    private final r0<UIState> stateLiveData;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "InitialConflictSections", "InitialConflictSectionsWithDeadEnd", "UpdateSections", "NoRemainingGuestToContinue", "AllSetState", "Failure", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$AllSetState;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$InitialConflictSections;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$InitialConflictSectionsWithDeadEnd;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$NoRemainingGuestToContinue;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$UpdateSections;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$AllSetState;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", "screenTitle", _UrlKt.FRAGMENT_ENCODE_SET, "allSetSection", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;)V", "getScreenTitle", "()Ljava/lang/String;", "getAllSetSection", "()Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllSetState extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final MAJamSection<DasJamGuestModel> allSetSection;

            @NotNull
            private final String screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllSetState(@NotNull String str, @NotNull MAJamSection<DasJamGuestModel> mAJamSection) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "screenTitle");
                Intrinsics.checkNotNullParameter(mAJamSection, "allSetSection");
                this.screenTitle = str;
                this.allSetSection = mAJamSection;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllSetState copy$default(AllSetState allSetState, String str, MAJamSection mAJamSection, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = allSetState.screenTitle;
                }
                if ((i & 2) != 0) {
                    mAJamSection = allSetState.allSetSection;
                }
                return allSetState.copy(str, mAJamSection);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final MAJamSection<DasJamGuestModel> component2() {
                return this.allSetSection;
            }

            @NotNull
            public final AllSetState copy(@NotNull String screenTitle, @NotNull MAJamSection<DasJamGuestModel> allSetSection) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(allSetSection, "allSetSection");
                return new AllSetState(screenTitle, allSetSection);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllSetState)) {
                    return false;
                }
                AllSetState allSetState = (AllSetState) other;
                return Intrinsics.areEqual(this.screenTitle, allSetState.screenTitle) && Intrinsics.areEqual(this.allSetSection, allSetState.allSetSection);
            }

            @NotNull
            public final MAJamSection<DasJamGuestModel> getAllSetSection() {
                return this.allSetSection;
            }

            @NotNull
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (this.screenTitle.hashCode() * 31) + this.allSetSection.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllSetState(screenTitle=" + this.screenTitle + ", allSetSection=" + this.allSetSection + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final Failure INSTANCE = new Failure();

            private Failure() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$InitialConflictSections;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueCTA", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/commons/adapter/g;", "sections", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$InitialConflictSections;", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueCTA", "Ljava/util/List;", "getSections", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InitialConflictSections extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueCTA;

            @NotNull
            private final List<com.disney.wdpro.commons.adapter.g> sections;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitialConflictSections(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "continueCTA");
                Intrinsics.checkNotNullParameter(list, "sections");
                this.title = str;
                this.continueCTA = textWithAccessibility;
                this.sections = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InitialConflictSections copy$default(InitialConflictSections initialConflictSections, String str, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = initialConflictSections.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = initialConflictSections.continueCTA;
                }
                if ((i & 4) != 0) {
                    list = initialConflictSections.sections;
                }
                return initialConflictSections.copy(str, textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getContinueCTA() {
                return this.continueCTA;
            }

            @NotNull
            public final List<com.disney.wdpro.commons.adapter.g> component3() {
                return this.sections;
            }

            @NotNull
            public final InitialConflictSections copy(@NotNull String title, @NotNull TextWithAccessibility continueCTA, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> sections) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(continueCTA, "continueCTA");
                Intrinsics.checkNotNullParameter(sections, "sections");
                return new InitialConflictSections(title, continueCTA, sections);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InitialConflictSections)) {
                    return false;
                }
                InitialConflictSections initialConflictSections = (InitialConflictSections) other;
                return Intrinsics.areEqual(this.title, initialConflictSections.title) && Intrinsics.areEqual(this.continueCTA, initialConflictSections.continueCTA) && Intrinsics.areEqual(this.sections, initialConflictSections.sections);
            }

            @NotNull
            public final TextWithAccessibility getContinueCTA() {
                return this.continueCTA;
            }

            @NotNull
            public final List<com.disney.wdpro.commons.adapter.g> getSections() {
                return this.sections;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((this.title.hashCode() * 31) + this.continueCTA.hashCode()) * 31) + this.sections.hashCode();
            }

            @NotNull
            public String toString() {
                return "InitialConflictSections(title=" + this.title + ", continueCTA=" + this.continueCTA + ", sections=" + this.sections + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$InitialConflictSectionsWithDeadEnd;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "deadEndCTA", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/commons/adapter/g;", "sections", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$InitialConflictSectionsWithDeadEnd;", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDeadEndCTA", "Ljava/util/List;", "getSections", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InitialConflictSectionsWithDeadEnd extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility deadEndCTA;

            @NotNull
            private final List<com.disney.wdpro.commons.adapter.g> sections;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitialConflictSectionsWithDeadEnd(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "deadEndCTA");
                Intrinsics.checkNotNullParameter(list, "sections");
                this.title = str;
                this.deadEndCTA = textWithAccessibility;
                this.sections = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InitialConflictSectionsWithDeadEnd copy$default(InitialConflictSectionsWithDeadEnd initialConflictSectionsWithDeadEnd, String str, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = initialConflictSectionsWithDeadEnd.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = initialConflictSectionsWithDeadEnd.deadEndCTA;
                }
                if ((i & 4) != 0) {
                    list = initialConflictSectionsWithDeadEnd.sections;
                }
                return initialConflictSectionsWithDeadEnd.copy(str, textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getDeadEndCTA() {
                return this.deadEndCTA;
            }

            @NotNull
            public final List<com.disney.wdpro.commons.adapter.g> component3() {
                return this.sections;
            }

            @NotNull
            public final InitialConflictSectionsWithDeadEnd copy(@NotNull String title, @NotNull TextWithAccessibility deadEndCTA, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> sections) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(deadEndCTA, "deadEndCTA");
                Intrinsics.checkNotNullParameter(sections, "sections");
                return new InitialConflictSectionsWithDeadEnd(title, deadEndCTA, sections);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InitialConflictSectionsWithDeadEnd)) {
                    return false;
                }
                InitialConflictSectionsWithDeadEnd initialConflictSectionsWithDeadEnd = (InitialConflictSectionsWithDeadEnd) other;
                return Intrinsics.areEqual(this.title, initialConflictSectionsWithDeadEnd.title) && Intrinsics.areEqual(this.deadEndCTA, initialConflictSectionsWithDeadEnd.deadEndCTA) && Intrinsics.areEqual(this.sections, initialConflictSectionsWithDeadEnd.sections);
            }

            @NotNull
            public final TextWithAccessibility getDeadEndCTA() {
                return this.deadEndCTA;
            }

            @NotNull
            public final List<com.disney.wdpro.commons.adapter.g> getSections() {
                return this.sections;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((this.title.hashCode() * 31) + this.deadEndCTA.hashCode()) * 31) + this.sections.hashCode();
            }

            @NotNull
            public String toString() {
                return "InitialConflictSectionsWithDeadEnd(title=" + this.title + ", deadEndCTA=" + this.deadEndCTA + ", sections=" + this.sections + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$NoRemainingGuestToContinue;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoRemainingGuestToContinue extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final NoRemainingGuestToContinue INSTANCE = new NoRemainingGuestToContinue();

            private NoRemainingGuestToContinue() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$UpdateSections;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/commons/adapter/g;", "sections", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$UpdateSections;", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSections", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdateSections extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final List<com.disney.wdpro.commons.adapter.g> sections;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateSections(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "sections");
                this.sections = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpdateSections copy$default(UpdateSections updateSections, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = updateSections.sections;
                }
                return updateSections.copy(list);
            }

            @NotNull
            public final List<com.disney.wdpro.commons.adapter.g> component1() {
                return this.sections;
            }

            @NotNull
            public final UpdateSections copy(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> sections) {
                Intrinsics.checkNotNullParameter(sections, "sections");
                return new UpdateSections(sections);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateSections) && Intrinsics.areEqual(this.sections, ((UpdateSections) other).sections);
            }

            @NotNull
            public final List<com.disney.wdpro.commons.adapter.g> getSections() {
                return this.sections;
            }

            public int hashCode() {
                return this.sections.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdateSections(sections=" + this.sections + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.jam.DasJamViewModel$getDisplayItems$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.jam.DasJamViewModel", f = "DasJamViewModel.kt", i = {}, l = {104}, m = "getDisplayItems", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasJamViewModel.this.getDisplayItems(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.jam.DasJamViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.jam.DasJamViewModel$initFlow$1", f = "DasJamViewModel.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00101 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C00101(Continuation<? super C00101> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasJamViewModel.this.new C00101(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = DasJamViewModel.this.stateLiveData;
                DasJamViewModel dasJamViewModel = DasJamViewModel.this;
                this.L$0 = r0Var2;
                this.label = 1;
                Object displayItems = dasJamViewModel.getDisplayItems(this);
                if (displayItems == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = displayItems;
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.jam.DasJamViewModel$onSectionRemoved$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.jam.DasJamViewModel$onSectionRemoved$1", f = "DasJamViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00111 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MAJamSection<DasJamGuestModel> $section;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00111(MAJamSection<DasJamGuestModel> mAJamSection, Continuation<? super C00111> continuation) {
            super(2, continuation);
            this.$section = mAJamSection;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasJamViewModel.this.new C00111(this.$section, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object updateSections;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DasJamAnalyticsHelper dasJamAnalyticsHelper = DasJamViewModel.this.analyticsHelper;
            DasJamNavData dasJamNavData = DasJamViewModel.this.jamConfig;
            DasJamScreenContent dasJamScreenContent = null;
            if (dasJamNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                dasJamNavData = null;
            }
            String pageDetailName = dasJamNavData.getInitData().getPageDetailName();
            DasJamNavData dasJamNavData2 = DasJamViewModel.this.jamConfig;
            if (dasJamNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                dasJamNavData2 = null;
            }
            dasJamAnalyticsHelper.trackActionRemoveSection(this.$section.getTitle().getText(), this.$section.getConflictType() + ":" + this.$section.getPartyMembers().size(), this.$section.getDescription().getText(), pageDetailName, dasJamNavData2.getInitData().getFacilityInfo().getOneSourceId(), this.$section.getPartyMembers());
            MAJamSectionsManager mAJamSectionsManager = DasJamViewModel.this.sectionsManager;
            if (mAJamSectionsManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                mAJamSectionsManager = null;
            }
            mAJamSectionsManager.removeConflictSection(this.$section);
            r0 r0Var = DasJamViewModel.this.stateLiveData;
            MAJamSectionsManager mAJamSectionsManager2 = DasJamViewModel.this.sectionsManager;
            if (mAJamSectionsManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                mAJamSectionsManager2 = null;
            }
            if (mAJamSectionsManager2.areAllConflictsResolved()) {
                MAJamSectionsManager mAJamSectionsManager3 = DasJamViewModel.this.sectionsManager;
                if (mAJamSectionsManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                    mAJamSectionsManager3 = null;
                }
                MAJamSection allSetSection = mAJamSectionsManager3.getAllSetSection();
                if (allSetSection == null) {
                    obj2 = UIState.NoRemainingGuestToContinue.INSTANCE;
                } else {
                    DasJamViewModel.this.remainingPartyMembers = CollectionsKt.toSet(allSetSection.getPartyMembers());
                    DasJamScreenContent dasJamScreenContent2 = DasJamViewModel.this.content;
                    if (dasJamScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("content");
                    } else {
                        dasJamScreenContent = dasJamScreenContent2;
                    }
                    updateSections = new UIState.AllSetState(dasJamScreenContent.getConflictsResolvedState().getScreenTitle().getText(), allSetSection);
                }
                r0Var.setValue(obj2);
                return Unit.INSTANCE;
            }
            DasJamScreenContent dasJamScreenContent3 = DasJamViewModel.this.sectionsManager;
            if (dasJamScreenContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
            } else {
                dasJamScreenContent = dasJamScreenContent3;
            }
            updateSections = new UIState.UpdateSections(ListExtensionsKt.intersperse(dasJamScreenContent.getSectionsToDisplay(), new MAHorzLineDelegateAdapter.MAHorzLineViewType(MAHorzLineDelegateAdapter.DividerType.THICK_DIVIDER, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null)));
            obj2 = updateSections;
            r0Var.setValue(obj2);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasJamViewModel(@MANavigationClass @NotNull Class<?> cls, @NotNull MAScreenContentSuspendRepository<DasJamScreenContent> mAScreenContentSuspendRepository, @NotNull DasJamAnalyticsHelper dasJamAnalyticsHelper, @NotNull MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> mAGraphActionController, @NotNull MAJamSectionsManager.Factory<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit> factory, @NotNull DasJamGuestModelToReviewSelectionGuestModelTransformer dasJamGuestModelToReviewSelectionGuestModelTransformer, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(cls, "navigationClass");
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(dasJamAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mAGraphActionController, "screenActionController");
        Intrinsics.checkNotNullParameter(factory, "sectionsManagerFactory");
        Intrinsics.checkNotNullParameter(dasJamGuestModelToReviewSelectionGuestModelTransformer, "reviewGuestModelTransformer");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.navigationClass = cls;
        this.contentRepository = mAScreenContentSuspendRepository;
        this.analyticsHelper = dasJamAnalyticsHelper;
        this.screenActionController = mAGraphActionController;
        this.sectionsManagerFactory = factory;
        this.reviewGuestModelTransformer = dasJamGuestModelToReviewSelectionGuestModelTransformer;
        this.crashHelper = oVar;
        this.stateLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDisplayItems(Continuation<? super UIState> continuation) throws NoWhenBranchMatchedException {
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
            MAScreenContentSuspendRepository<DasJamScreenContent> mAScreenContentSuspendRepository = this.contentRepository;
            anonymousClass1.label = 1;
            screenContent = mAScreenContentSuspendRepository.getScreenContent(anonymousClass1);
            if (screenContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(screenContent);
        }
        Result.Success success = (Result) screenContent;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return getDisplayItemsFailure();
            }
            throw new NoWhenBranchMatchedException();
        }
        DasJamScreenContent dasJamScreenContent = (DasJamScreenContent) success.getData();
        this.content = dasJamScreenContent;
        if (dasJamScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("content");
            dasJamScreenContent = null;
        }
        return getDisplayItemsSuccess(dasJamScreenContent);
    }

    private final UIState getDisplayItemsFailure() {
        return UIState.Failure.INSTANCE;
    }

    private final UIState getDisplayItemsSuccess(DasJamScreenContent content) {
        Result.Success failure;
        DasJamScreenConfig dasJamScreenConfig;
        List sectionsToDisplay;
        Object initialConflictSections;
        String text;
        TextWithAccessibility description;
        o oVar = this.crashHelper;
        try {
            MAJamSectionsManager.Factory<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit> factory = this.sectionsManagerFactory;
            DasJamNavData dasJamNavData = this.jamConfig;
            DasJamNavData dasJamNavData2 = null;
            if (dasJamNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                dasJamNavData = null;
            }
            Set set = CollectionsKt.toSet(dasJamNavData.getInitData().getOriginalPartyMembers());
            DasJamConflictType dasJamConflictType = DasJamConflictType.ELIGIBLE;
            DasJamScreenConfig dasJamScreenConfig2 = this.screenConfig;
            if (dasJamScreenConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
                dasJamScreenConfig = null;
            } else {
                dasJamScreenConfig = dasJamScreenConfig2;
            }
            this.sectionsManager = factory.createSectionsManager(set, content, dasJamConflictType, dasJamScreenConfig, Unit.INSTANCE);
            DasJamNavData dasJamNavData3 = this.jamConfig;
            if (dasJamNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                dasJamNavData3 = null;
            }
            List<DasJamGuestModel> originalPartyMembers = dasJamNavData3.getInitData().getOriginalPartyMembers();
            boolean z = false;
            if (!(originalPartyMembers instanceof Collection) || !originalPartyMembers.isEmpty()) {
                Iterator<T> it = originalPartyMembers.iterator();
                while (it.hasNext()) {
                    if (DasJamGuestModelKt.isPrimaryAndConflicted((DasJamGuestModel) it.next())) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                MAJamSectionsManager<DasJamGuestModel> mAJamSectionsManager = this.sectionsManager;
                if (mAJamSectionsManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                    mAJamSectionsManager = null;
                }
                List sectionsToDisplay2 = mAJamSectionsManager.getSectionsToDisplay();
                sectionsToDisplay = new ArrayList();
                for (Object obj : sectionsToDisplay2) {
                    if (((MAJamSection) obj).getConflictType() != DasJamConflictType.ELIGIBLE) {
                        sectionsToDisplay.add(obj);
                    }
                }
            } else {
                MAJamSectionsManager<DasJamGuestModel> mAJamSectionsManager2 = this.sectionsManager;
                if (mAJamSectionsManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                    mAJamSectionsManager2 = null;
                }
                sectionsToDisplay = mAJamSectionsManager2.getSectionsToDisplay();
            }
            List listIntersperse = ListExtensionsKt.intersperse(sectionsToDisplay, new MAHorzLineDelegateAdapter.MAHorzLineViewType(MAHorzLineDelegateAdapter.DividerType.THICK_DIVIDER, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null));
            DasJamAnalyticsHelper dasJamAnalyticsHelper = this.analyticsHelper;
            DasJamNavData dasJamNavData4 = this.jamConfig;
            if (dasJamNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                dasJamNavData4 = null;
            }
            List<DasJamGuestModel> originalPartyMembers2 = dasJamNavData4.getInitData().getOriginalPartyMembers();
            DasJamNavData dasJamNavData5 = this.jamConfig;
            if (dasJamNavData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                dasJamNavData5 = null;
            }
            String pageDetailName = dasJamNavData5.getInitData().getPageDetailName();
            DasJamNavData dasJamNavData6 = this.jamConfig;
            if (dasJamNavData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                dasJamNavData6 = null;
            }
            dasJamAnalyticsHelper.trackStateJAMScreenLoad(pageDetailName, dasJamNavData6.getInitData().getFacilityInfo().getOneSourceId(), originalPartyMembers2);
            if (z) {
                String strJoinToString$default = CollectionsKt.joinToString$default(sectionsToDisplay, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.h
                    public final Object invoke(Object obj2) {
                        return DasJamViewModel.getDisplayItemsSuccess$lambda$0$2((MAJamSection) obj2);
                    }
                }, 30, (Object) null);
                String strJoinToString$default2 = CollectionsKt.joinToString$default(sectionsToDisplay, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.i
                    public final Object invoke(Object obj2) {
                        return DasJamViewModel.getDisplayItemsSuccess$lambda$0$3((MAJamSection) obj2);
                    }
                }, 30, (Object) null);
                if (sectionsToDisplay.size() > 1) {
                    text = "Multiple";
                } else {
                    MAJamSection mAJamSection = (MAJamSection) CollectionsKt.firstOrNull(sectionsToDisplay);
                    if (mAJamSection == null || (description = mAJamSection.getDescription()) == null || (text = description.getText()) == null) {
                        text = _UrlKt.FRAGMENT_ENCODE_SET;
                    }
                }
                String str = text;
                DasJamNavData dasJamNavData7 = this.jamConfig;
                if (dasJamNavData7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                    dasJamNavData7 = null;
                }
                String pageDetailName2 = dasJamNavData7.getInitData().getPageDetailName();
                DasJamNavData dasJamNavData8 = this.jamConfig;
                if (dasJamNavData8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                    dasJamNavData8 = null;
                }
                String oneSourceId = dasJamNavData8.getInitData().getFacilityInfo().getOneSourceId();
                DasJamNavData dasJamNavData9 = this.jamConfig;
                if (dasJamNavData9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
                } else {
                    dasJamNavData2 = dasJamNavData9;
                }
                this.acceptAndCloseAnalyticsData = new DasJamAcceptAndCloseAnalyticsData(strJoinToString$default, strJoinToString$default2, str, pageDetailName2, oneSourceId, CollectionsKt.toList(dasJamNavData2.getInitData().getOriginalPartyMembers()));
                initialConflictSections = new UIState.InitialConflictSectionsWithDeadEnd(content.getPageTitle().getText(), content.getDeadEndCTA(), listIntersperse);
            } else {
                initialConflictSections = new UIState.InitialConflictSections(content.getPageTitle().getText(), content.getConflictsResolvedState().getContinueCta(), listIntersperse);
            }
            failure = new Result.Success(initialConflictSections);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        return (UIState) com.disney.wdpro.ma.support.core.result.ResultKt.successOr(failure, UIState.Failure.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getDisplayItemsSuccess$lambda$0$2(MAJamSection mAJamSection) {
        Intrinsics.checkNotNullParameter(mAJamSection, "it");
        return mAJamSection.getTitle().getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getDisplayItemsSuccess$lambda$0$3(MAJamSection mAJamSection) {
        Intrinsics.checkNotNullParameter(mAJamSection, "it");
        return mAJamSection.getConflictType() + ":" + mAJamSection.getPartyMembers().size();
    }

    private final void navigateToReviewAndConfirm(Set<DasJamGuestModel> guests) {
        DasJamNavData dasJamNavData = this.jamConfig;
        DasJamNavData dasJamNavData2 = null;
        if (dasJamNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
            dasJamNavData = null;
        }
        String bookingGuestId = dasJamNavData.getInitData().getBookingGuestId();
        DasJamNavData dasJamNavData3 = this.jamConfig;
        if (dasJamNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
            dasJamNavData3 = null;
        }
        MAFacility facilityInfo = dasJamNavData3.getInitData().getFacilityInfo();
        DasJamNavData dasJamNavData4 = this.jamConfig;
        if (dasJamNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
            dasJamNavData4 = null;
        }
        LocalDate validOnDate = dasJamNavData4.getInitData().getValidOnDate();
        DasJamNavData dasJamNavData5 = this.jamConfig;
        if (dasJamNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
            dasJamNavData5 = null;
        }
        LocalTime returnTime = dasJamNavData5.getInitData().getReturnTime();
        Set<DasJamGuestModel> set = guests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((DasJamGuestModel) obj).isDasPrimary()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((DasJamGuestModel) it.next()).getUniqueId());
        }
        String str = (String) CollectionsKt.firstOrNull(arrayList2);
        if (str == null) {
            str = "-1";
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList3.add(this.reviewGuestModelTransformer.invoke((DasJamGuestModel) it2.next()));
        }
        DasJamNavData dasJamNavData6 = this.jamConfig;
        if (dasJamNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
        } else {
            dasJamNavData2 = dasJamNavData6;
        }
        MAGraphActionController.handleAction$default(this.screenActionController, this.navigationClass, new DasNavigationScreenAction.ReviewAndConfirmAction(new DasReviewAndConfirmNavData(bookingGuestId, facilityInfo, validOnDate, returnTime, str, arrayList3, dasJamNavData2.getCompletionDeeplink())), (List) null, 4, (Object) null);
    }

    public final void acceptAndCloseClicked() {
        DasJamAnalyticsHelper dasJamAnalyticsHelper = this.analyticsHelper;
        DasJamAcceptAndCloseAnalyticsData dasJamAcceptAndCloseAnalyticsData = this.acceptAndCloseAnalyticsData;
        if (dasJamAcceptAndCloseAnalyticsData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptAndCloseAnalyticsData");
            dasJamAcceptAndCloseAnalyticsData = null;
        }
        dasJamAnalyticsHelper.trackActionAcceptAndClose(dasJamAcceptAndCloseAnalyticsData);
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull DasJamNavData jamConfig, @NotNull DasJamScreenConfig screenConfig) {
        Intrinsics.checkNotNullParameter(jamConfig, "jamConfig");
        Intrinsics.checkNotNullParameter(screenConfig, "screenConfig");
        this.jamConfig = jamConfig;
        this.screenConfig = screenConfig;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00101(null), 3, (Object) null);
    }

    public final void onContinueButtonPressed() {
        DasJamAnalyticsHelper dasJamAnalyticsHelper = this.analyticsHelper;
        Set<DasJamGuestModel> set = this.remainingPartyMembers;
        Set<DasJamGuestModel> set2 = null;
        if (set == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remainingPartyMembers");
            set = null;
        }
        DasJamNavData dasJamNavData = this.jamConfig;
        if (dasJamNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
            dasJamNavData = null;
        }
        String pageDetailName = dasJamNavData.getInitData().getPageDetailName();
        DasJamNavData dasJamNavData2 = this.jamConfig;
        if (dasJamNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamConfig");
            dasJamNavData2 = null;
        }
        dasJamAnalyticsHelper.trackActionContinue(pageDetailName, dasJamNavData2.getInitData().getFacilityInfo().getOneSourceId(), set);
        Set<DasJamGuestModel> set3 = this.remainingPartyMembers;
        if (set3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remainingPartyMembers");
        } else {
            set2 = set3;
        }
        navigateToReviewAndConfirm(set2);
    }

    public final void onSectionRemoved(@NotNull MAJamSection<DasJamGuestModel> section) {
        Intrinsics.checkNotNullParameter(section, "section");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00111(section, null), 3, (Object) null);
    }
}
