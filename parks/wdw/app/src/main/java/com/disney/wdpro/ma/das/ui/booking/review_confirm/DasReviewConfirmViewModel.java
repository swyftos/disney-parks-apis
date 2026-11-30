package com.disney.wdpro.ma.das.ui.booking.review_confirm;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.DasReviewConfirmScreenContentRepository;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepository;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV3;
import com.disney.wdpro.ma.das.ui.booking.party_selection.di.MANavigationClass;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.DasReviewConfirmAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.config.DasReviewAndConfirmGuest;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNullPointerException;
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
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import okhttp3.internal.url._UrlKt;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001rB\u0085\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012,\u0010\u0018\u001a(\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u0002`\u00160\u0010j\u0002`\u0017\u0012\f\b\u0001\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b%\u0010!J\u0017\u0010(\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0018\u0010,\u001a\u00020$2\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020$2\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001f\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u001f2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u001fH\u0002¢\u0006\u0004\b:\u0010#J\u000f\u0010;\u001a\u00020\u001fH\u0002¢\u0006\u0004\b;\u0010#J\u0017\u0010=\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020&H\u0002¢\u0006\u0004\b=\u0010)J\u000f\u0010>\u001a\u00020\u001fH\u0002¢\u0006\u0004\b>\u0010#J\u000f\u0010?\u001a\u00020\u001fH\u0002¢\u0006\u0004\b?\u0010#JC\u0010L\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020@2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u001f¢\u0006\u0004\bN\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010RR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010TR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010UR:\u0010\u0018\u001a(\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u0002`\u00160\u0010j\u0002`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010VR\u0018\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010WR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010XR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020$0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010\\R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010]R\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010^R\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010_R\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010`R\u0016\u0010H\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010]R\u0016\u0010a\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010]R\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010dR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001c\u0010m\u001a\b\u0012\u0004\u0012\u00020l0I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010fR\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020$0n8F¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006s"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepository;", "singleExperienceAvailabilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepository;", "createBookingRepository", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/DasReviewConfirmScreenContentRepository;", "screenContentRepository", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasGraphActionController;", "screenActionController", "Ljava/lang/Class;", "navigationClass", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/analytics/DasReviewConfirmAnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory;Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepository;Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepository;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/DasReviewConfirmScreenContentRepository;Loo/m;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;Ljava/lang/Class;Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/analytics/DasReviewConfirmAnalyticsHelper;)V", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showContentRetrievedAndGetAvailability", "()V", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "createDasBooking", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "action", "retryCreateDasBooking", "(Lcom/disney/wdpro/ma/support/banner/MABannerAction;)V", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "screenContent", "getSingleExperienceAvailability", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/facility/model/Facility;", "currentFacility", "checkNullabilityOfNameOrAncestorLand", "(Lcom/disney/wdpro/facility/model/Facility;)V", "Lkotlin/Function1;", "retryAction", "showUnableToDisplay", "(Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", _UrlKt.FRAGMENT_ENCODE_SET, "isExpanded", "onPartyContainerChanged", "(Z)V", "onSeeImportantDetailsClicked", "onViewMyPlansClicked", "bannerAction", "retrySingleExperienceAvailability", "onContinueCtaClicked", "makeCreateDasBookingServiceCall", _UrlKt.FRAGMENT_ENCODE_SET, "bookingGuestId", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "facilityInfo", "Ljava/time/LocalDate;", "validOnDate", "Ljava/time/LocalTime;", "returnTime", "primaryGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmGuest;", "guests", "initFlow", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/facility/model/MAFacility;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/List;)V", "resumeFlow", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory;", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/DasReviewConfirmScreenContentRepository;", "Loo/m;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Ljava/lang/Class;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/analytics/DasReviewConfirmAnalyticsHelper;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Ljava/time/LocalDate;", "Ljava/time/LocalTime;", "bookingExperienceId", "Ljava/time/LocalDateTime;", "startLocalDateTime", "Ljava/time/LocalDateTime;", "endLocalDateTime", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "existingViewTypes", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasReviewConfirmViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasReviewConfirmViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1563#2:312\n1634#2,3:313\n1#3:316\n*S KotlinDebug\n*F\n+ 1 DasReviewConfirmViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel\n*L\n168#1:312\n168#1:313,3\n*E\n"})
public final class DasReviewConfirmViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final DasReviewConfirmAnalyticsHelper analyticsHelper;
    private String bookingExperienceId;
    private String bookingGuestId;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final CreateDASBookingRepository createBookingRepository;

    @NotNull
    private final MADispatchers dispatchers;
    private LocalDateTime endLocalDateTime;

    @NotNull
    private List<? extends MADiffUtilAdapterItem> existingViewTypes;

    @Nullable
    private Facility facility;
    private MAFacility facilityInfo;

    @NotNull
    private final m facilityRepository;
    private List<DasReviewAndConfirmGuest> guests;

    @NotNull
    private final Class<?> navigationClass;
    private String primaryGuestId;
    private LocalTime returnTime;

    @NotNull
    private final MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> screenActionController;
    private ReviewConfirmScreenContent screenContent;

    @NotNull
    private final DasReviewConfirmScreenContentRepository screenContentRepository;
    private TextWithAccessibility screenTitle;

    @NotNull
    private final DasSingleExperienceAvailabilityRepository singleExperienceAvailabilityRepository;
    private LocalDateTime startLocalDateTime;
    private LocalDate validOnDate;

    @NotNull
    private final DasReviewConfirmViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Loading", "ScreenContentRetrieved", "DisplayReviewStateContent", "DisplayConfirmStateContent", "ResumeScreenState", "Error", "UnableToDisplay", "OnViewMyPlansCTAClicked", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$DisplayConfirmStateContent;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$DisplayReviewStateContent;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$OnViewMyPlansCTAClicked;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$UnableToDisplay;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$DisplayConfirmStateContent;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "items", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayConfirmStateContent extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayConfirmStateContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(list, "items");
                this.title = textWithAccessibility;
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DisplayConfirmStateContent copy$default(DisplayConfirmStateContent displayConfirmStateContent, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = displayConfirmStateContent.title;
                }
                if ((i & 2) != 0) {
                    list = displayConfirmStateContent.items;
                }
                return displayConfirmStateContent.copy(textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.items;
            }

            @NotNull
            public final DisplayConfirmStateContent copy(@NotNull TextWithAccessibility title, @NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(items, "items");
                return new DisplayConfirmStateContent(title, items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DisplayConfirmStateContent)) {
                    return false;
                }
                DisplayConfirmStateContent displayConfirmStateContent = (DisplayConfirmStateContent) other;
                return Intrinsics.areEqual(this.title, displayConfirmStateContent.title) && Intrinsics.areEqual(this.items, displayConfirmStateContent.items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayConfirmStateContent(title=" + this.title + ", items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$DisplayReviewStateContent;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "items", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayReviewStateContent extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayReviewStateContent(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DisplayReviewStateContent copy$default(DisplayReviewStateContent displayReviewStateContent, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = displayReviewStateContent.items;
                }
                return displayReviewStateContent.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            public final DisplayReviewStateContent copy(@NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new DisplayReviewStateContent(items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DisplayReviewStateContent) && Intrinsics.areEqual(this.items, ((DisplayReviewStateContent) other).items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayReviewStateContent(items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "loaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loaderText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
                this.loaderText = textWithAccessibility;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.loaderText;
                }
                return loading.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility loaderText) {
                Intrinsics.checkNotNullParameter(loaderText, "loaderText");
                return new Loading(loaderText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderText, ((Loading) other).loaderText);
            }

            @NotNull
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            public int hashCode() {
                return this.loaderText.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderText=" + this.loaderText + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$OnViewMyPlansCTAClicked;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnViewMyPlansCTAClicked extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final OnViewMyPlansCTAClicked INSTANCE = new OnViewMyPlansCTAClicked();

            private OnViewMyPlansCTAClicked() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "items", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(list, "items");
                this.title = textWithAccessibility;
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = resumeScreenState.title;
                }
                if ((i & 2) != 0) {
                    list = resumeScreenState.items;
                }
                return resumeScreenState.copy(textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.items;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull TextWithAccessibility title, @NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(items, "items");
                return new ResumeScreenState(title, items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.title, resumeScreenState.title) && Intrinsics.areEqual(this.items, resumeScreenState.items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(title=" + this.title + ", items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentRetrieved extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loaderText;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentRetrieved(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
                this.title = textWithAccessibility;
                this.loaderText = textWithAccessibility2;
            }

            public static /* synthetic */ ScreenContentRetrieved copy$default(ScreenContentRetrieved screenContentRetrieved, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentRetrieved.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = screenContentRetrieved.loaderText;
                }
                return screenContentRetrieved.copy(textWithAccessibility, textWithAccessibility2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            @NotNull
            public final ScreenContentRetrieved copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility loaderText) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(loaderText, "loaderText");
                return new ScreenContentRetrieved(title, loaderText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentRetrieved)) {
                    return false;
                }
                ScreenContentRetrieved screenContentRetrieved = (ScreenContentRetrieved) other;
                return Intrinsics.areEqual(this.title, screenContentRetrieved.title) && Intrinsics.areEqual(this.loaderText, screenContentRetrieved.loaderText);
            }

            @NotNull
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.loaderText.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentRetrieved(title=" + this.title + ", loaderText=" + this.loaderText + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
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

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState$UnableToDisplay;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "screenTitle", _UrlKt.FRAGMENT_ENCODE_SET, "items", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "errorType", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;Lkotlin/jvm/functions/Function1;)V", "getScreenTitle", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getErrorType", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnableToDisplay extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<MABannerAction, Unit> bannerActionListener;

            @NotNull
            private final DasErrors errorType;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final String screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToDisplay(@NotNull String str, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull DasErrors dasErrors, @Nullable Function1<? super MABannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "screenTitle");
                Intrinsics.checkNotNullParameter(list, "items");
                Intrinsics.checkNotNullParameter(dasErrors, "errorType");
                this.screenTitle = str;
                this.items = list;
                this.errorType = dasErrors;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UnableToDisplay copy$default(UnableToDisplay unableToDisplay, String str, List list, DasErrors dasErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = unableToDisplay.screenTitle;
                }
                if ((i & 2) != 0) {
                    list = unableToDisplay.items;
                }
                if ((i & 4) != 0) {
                    dasErrors = unableToDisplay.errorType;
                }
                if ((i & 8) != 0) {
                    function1 = unableToDisplay.bannerActionListener;
                }
                return unableToDisplay.copy(str, list, dasErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.items;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final Function1<MABannerAction, Unit> component4() {
                return this.bannerActionListener;
            }

            @NotNull
            public final UnableToDisplay copy(@NotNull String screenTitle, @NotNull List<? extends MADiffUtilAdapterItem> items, @NotNull DasErrors errorType, @Nullable Function1<? super MABannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new UnableToDisplay(screenTitle, items, errorType, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UnableToDisplay)) {
                    return false;
                }
                UnableToDisplay unableToDisplay = (UnableToDisplay) other;
                return Intrinsics.areEqual(this.screenTitle, unableToDisplay.screenTitle) && Intrinsics.areEqual(this.items, unableToDisplay.items) && Intrinsics.areEqual(this.errorType, unableToDisplay.errorType) && Intrinsics.areEqual(this.bannerActionListener, unableToDisplay.bannerActionListener);
            }

            @Nullable
            public final Function1<MABannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                int iHashCode = ((((this.screenTitle.hashCode() * 31) + this.items.hashCode()) * 31) + this.errorType.hashCode()) * 31;
                Function1<MABannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "UnableToDisplay(screenTitle=" + this.screenTitle + ", items=" + this.items + ", errorType=" + this.errorType + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ UnableToDisplay(String str, List list, DasErrors dasErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, list, dasErrors, (i & 8) != 0 ? null : function1);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$createDasBooking$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel", f = "DasReviewConfirmViewModel.kt", i = {}, l = {165}, m = "createDasBooking", n = {}, s = {}, v = 1)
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
            return DasReviewConfirmViewModel.this.createDasBooking(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$createDasBooking$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass4(Object obj) {
            super(0, obj, DasReviewConfirmViewModel.class, "onViewMyPlansClicked", "onViewMyPlansClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m77invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m77invoke() {
            ((DasReviewConfirmViewModel) ((CallableReference) this).receiver).onViewMyPlansClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$createDasBooking$5, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<MABannerAction, Unit> {
        AnonymousClass5(Object obj) {
            super(1, obj, DasReviewConfirmViewModel.class, "retryCreateDasBooking", "retryCreateDasBooking(Lcom/disney/wdpro/ma/support/banner/MABannerAction;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((MABannerAction) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(MABannerAction mABannerAction) {
            Intrinsics.checkNotNullParameter(mABannerAction, "p0");
            ((DasReviewConfirmViewModel) ((CallableReference) this).receiver).retryCreateDasBooking(mABannerAction);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getScreenContent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel", f = "DasReviewConfirmViewModel.kt", i = {}, l = {135}, m = "getScreenContent", n = {}, s = {}, v = 1)
    static final class C00171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00171(Continuation<? super C00171> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasReviewConfirmViewModel.this.getScreenContent(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getSingleExperienceAvailability$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getSingleExperienceAvailability$2", f = "DasReviewConfirmViewModel.kt", i = {0, 0}, l = {198}, m = "invokeSuspend", n = {"currentFacility", "parkId"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDasReviewConfirmViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasReviewConfirmViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$getSingleExperienceAvailability$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,311:1\n1563#2:312\n1634#2,3:313\n*S KotlinDebug\n*F\n+ 1 DasReviewConfirmViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$getSingleExperienceAvailability$2\n*L\n201#1:312\n201#1:313,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ ReviewConfirmScreenContent $screenContent;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getSingleExperienceAvailability$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
            AnonymousClass1(Object obj) {
                super(1, obj, DasReviewConfirmViewModel.class, "onPartyContainerChanged", "onPartyContainerChanged(Z)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                ((DasReviewConfirmViewModel) ((CallableReference) this).receiver).onPartyContainerChanged(z);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getSingleExperienceAvailability$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00002 extends FunctionReferenceImpl implements Function0<Unit> {
            C00002(Object obj) {
                super(0, obj, DasReviewConfirmViewModel.class, "onSeeImportantDetailsClicked", "onSeeImportantDetailsClicked()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m78invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m78invoke() {
                ((DasReviewConfirmViewModel) ((CallableReference) this).receiver).onSeeImportantDetailsClicked();
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getSingleExperienceAvailability$2$3, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
            AnonymousClass3(Object obj) {
                super(0, obj, DasReviewConfirmViewModel.class, "onContinueCtaClicked", "onContinueCtaClicked()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m79invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m79invoke() {
                ((DasReviewConfirmViewModel) ((CallableReference) this).receiver).onContinueCtaClicked();
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getSingleExperienceAvailability$2$4, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<MABannerAction, Unit> {
            AnonymousClass4(Object obj) {
                super(1, obj, DasReviewConfirmViewModel.class, "retrySingleExperienceAvailability", "retrySingleExperienceAvailability(Lcom/disney/wdpro/ma/support/banner/MABannerAction;)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MABannerAction) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(MABannerAction mABannerAction) {
                Intrinsics.checkNotNullParameter(mABannerAction, "p0");
                ((DasReviewConfirmViewModel) ((CallableReference) this).receiver).retrySingleExperienceAvailability(mABannerAction);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$getSingleExperienceAvailability$2$5, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<MABannerAction, Unit> {
            AnonymousClass5(Object obj) {
                super(1, obj, DasReviewConfirmViewModel.class, "retrySingleExperienceAvailability", "retrySingleExperienceAvailability(Lcom/disney/wdpro/ma/support/banner/MABannerAction;)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MABannerAction) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(MABannerAction mABannerAction) {
                Intrinsics.checkNotNullParameter(mABannerAction, "p0");
                ((DasReviewConfirmViewModel) ((CallableReference) this).receiver).retrySingleExperienceAvailability(mABannerAction);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ReviewConfirmScreenContent reviewConfirmScreenContent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$screenContent = reviewConfirmScreenContent;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasReviewConfirmViewModel.this.new AnonymousClass2(this.$screenContent, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object singleExperienceAvailabilityForGuests;
            Facility facility;
            String ancestorThemeParkId;
            List listSplit$default;
            LocalDate localDate;
            LocalDateTime localDateTime;
            LocalDateTime localDateTime2;
            List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m mVar = DasReviewConfirmViewModel.this.facilityRepository;
                MAFacility mAFacility = DasReviewConfirmViewModel.this.facilityInfo;
                if (mAFacility == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    mAFacility = null;
                }
                Facility facilityFindWithId = mVar.findWithId(mAFacility.getDbId());
                DasReviewConfirmViewModel.this.facility = facilityFindWithId;
                String str = (facilityFindWithId == null || (ancestorThemeParkId = facilityFindWithId.getAncestorThemeParkId()) == null || (listSplit$default = StringsKt.split$default(ancestorThemeParkId, new String[]{";"}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default);
                if (facilityFindWithId == null || str == null) {
                    return DasReviewConfirmViewModel.showUnableToDisplay$default(DasReviewConfirmViewModel.this, null, 1, null);
                }
                DasSingleExperienceAvailabilityRepository dasSingleExperienceAvailabilityRepository = DasReviewConfirmViewModel.this.singleExperienceAvailabilityRepository;
                MAFacility mAFacility2 = DasReviewConfirmViewModel.this.facilityInfo;
                if (mAFacility2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                    mAFacility2 = null;
                }
                String oneSourceId = mAFacility2.getOneSourceId();
                String str2 = DasReviewConfirmViewModel.this.primaryGuestId;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("primaryGuestId");
                    str2 = null;
                }
                List list2 = DasReviewConfirmViewModel.this.guests;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guests");
                    list2 = null;
                }
                List list3 = list2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DasReviewAndConfirmGuest) it.next()).getId());
                }
                this.L$0 = facilityFindWithId;
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                singleExperienceAvailabilityForGuests = dasSingleExperienceAvailabilityRepository.getSingleExperienceAvailabilityForGuests(oneSourceId, str2, arrayList, this);
                if (singleExperienceAvailabilityForGuests == coroutine_suspended) {
                    return coroutine_suspended;
                }
                facility = facilityFindWithId;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Facility facility2 = (Facility) this.L$0;
                ResultKt.throwOnFailure(obj);
                singleExperienceAvailabilityForGuests = obj;
                facility = facility2;
            }
            Result.Success success = (Result) singleExperienceAvailabilityForGuests;
            if (!(success instanceof Result.Success)) {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                DasReviewConfirmViewModel.this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                return new UiState.Error(new DasErrors.ReviewUnableToLoadSomeInformation(true, null, 2, null), new AnonymousClass5(DasReviewConfirmViewModel.this));
            }
            DasExperienceAvailabilityResponse dasExperienceAvailabilityResponse = (DasExperienceAvailabilityResponse) success.getData();
            if (!dasExperienceAvailabilityResponse.getAvailable()) {
                return new UiState.Error(new DasErrors.ReviewUnableToLoadSomeInformation(true, null, 2, null), new AnonymousClass4(DasReviewConfirmViewModel.this));
            }
            DasReviewConfirmViewModel.this.bookingExperienceId = dasExperienceAvailabilityResponse.getFacilityId();
            DasReviewConfirmViewModel.this.startLocalDateTime = dasExperienceAvailabilityResponse.getNextAvailableStartDateTime();
            DasReviewConfirmViewModel.this.endLocalDateTime = dasExperienceAvailabilityResponse.getNextAvailableEndDateTime();
            DasReviewConfirmViewModel.this.checkNullabilityOfNameOrAncestorLand(facility);
            DasReviewConfirmAnalyticsHelper dasReviewConfirmAnalyticsHelper = DasReviewConfirmViewModel.this.analyticsHelper;
            String name = facility.getName();
            String str3 = name == null ? _UrlKt.FRAGMENT_ENCODE_SET : name;
            List list4 = DasReviewConfirmViewModel.this.guests;
            if (list4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guests");
                list4 = null;
            }
            int size = list4.size();
            String type = dasExperienceAvailabilityResponse.getType();
            String facilityId = dasExperienceAvailabilityResponse.getFacilityId();
            String ancestorLand = facility.getAncestorLand();
            dasReviewConfirmAnalyticsHelper.trackStateScreenLoad(str3, size, type, facilityId, ancestorLand == null ? _UrlKt.FRAGMENT_ENCODE_SET : ancestorLand);
            LocalTime localTime = DasReviewConfirmViewModel.this.returnTime;
            if (localTime == null) {
                Intrinsics.throwUninitializedPropertyAccessException("returnTime");
                localTime = null;
            }
            LocalDateTime localDateTime3 = DasReviewConfirmViewModel.this.startLocalDateTime;
            if (localDateTime3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startLocalDateTime");
                localDateTime3 = null;
            }
            boolean z = localTime.compareTo(localDateTime3.toLocalTime()) != 0;
            SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule = dasExperienceAvailabilityResponse.getShowTimeSchedule();
            boolean experienceEndsBeforeParkClose = dasExperienceAvailabilityResponse.getExperienceEndsBeforeParkClose();
            DasReviewConfirmViewModel dasReviewConfirmViewModel = DasReviewConfirmViewModel.this;
            DasReviewConfirmViewTypeFactory dasReviewConfirmViewTypeFactory = dasReviewConfirmViewModel.viewTypeFactory;
            LocalDate localDate2 = DasReviewConfirmViewModel.this.validOnDate;
            if (localDate2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("validOnDate");
                localDate = null;
            } else {
                localDate = localDate2;
            }
            LocalDateTime localDateTime4 = DasReviewConfirmViewModel.this.startLocalDateTime;
            if (localDateTime4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startLocalDateTime");
                localDateTime = null;
            } else {
                localDateTime = localDateTime4;
            }
            LocalDateTime localDateTime5 = DasReviewConfirmViewModel.this.endLocalDateTime;
            if (localDateTime5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endLocalDateTime");
                localDateTime2 = null;
            } else {
                localDateTime2 = localDateTime5;
            }
            ReviewConfirmScreenContent reviewConfirmScreenContent = this.$screenContent;
            List list5 = DasReviewConfirmViewModel.this.guests;
            if (list5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guests");
                list = null;
            } else {
                list = list5;
            }
            dasReviewConfirmViewModel.existingViewTypes = dasReviewConfirmViewTypeFactory.getViewTypes(new DasReviewConfirmViewTypeFactory.ScreenState.WithExperiences(facility, localDate, localDateTime, localDateTime2, z, reviewConfirmScreenContent, list, new AnonymousClass1(DasReviewConfirmViewModel.this), new C00002(DasReviewConfirmViewModel.this), new AnonymousClass3(DasReviewConfirmViewModel.this), showTimeSchedule, experienceEndsBeforeParkClose));
            return new UiState.DisplayReviewStateContent(DasReviewConfirmViewModel.this.existingViewTypes);
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$initFlow$1", f = "DasReviewConfirmViewModel.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00181 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00181(Continuation<? super C00181> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasReviewConfirmViewModel.this.new C00181(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DasReviewConfirmViewModel dasReviewConfirmViewModel = DasReviewConfirmViewModel.this;
                this.label = 1;
                if (dasReviewConfirmViewModel.getScreenContent(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$makeCreateDasBookingServiceCall$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$makeCreateDasBookingServiceCall$1", f = "DasReviewConfirmViewModel.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00191 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C00191(Continuation<? super C00191> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasReviewConfirmViewModel.this.new C00191(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = DasReviewConfirmViewModel.this._state;
                ReviewConfirmScreenContent reviewConfirmScreenContent = DasReviewConfirmViewModel.this.screenContent;
                if (reviewConfirmScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    reviewConfirmScreenContent = null;
                }
                r0Var2.setValue(new UiState.Loading(reviewConfirmScreenContent.getLoaderContent()));
                r0 r0Var3 = DasReviewConfirmViewModel.this._state;
                DasReviewConfirmViewModel dasReviewConfirmViewModel = DasReviewConfirmViewModel.this;
                this.L$0 = r0Var3;
                this.label = 1;
                Object objCreateDasBooking = dasReviewConfirmViewModel.createDasBooking(this);
                if (objCreateDasBooking == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objCreateDasBooking;
                r0Var = r0Var3;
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$showContentRetrievedAndGetAvailability$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmViewModel$showContentRetrievedAndGetAvailability$2", f = "DasReviewConfirmViewModel.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00202 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C00202(Continuation<? super C00202> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasReviewConfirmViewModel.this.new C00202(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = DasReviewConfirmViewModel.this._state;
                DasReviewConfirmViewModel dasReviewConfirmViewModel = DasReviewConfirmViewModel.this;
                ReviewConfirmScreenContent reviewConfirmScreenContent = dasReviewConfirmViewModel.screenContent;
                if (reviewConfirmScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    reviewConfirmScreenContent = null;
                }
                this.L$0 = r0Var2;
                this.label = 1;
                Object singleExperienceAvailability = dasReviewConfirmViewModel.getSingleExperienceAvailability(reviewConfirmScreenContent, this);
                if (singleExperienceAvailability == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = singleExperienceAvailability;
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

    @Inject
    public DasReviewConfirmViewModel(@NotNull o oVar, @NotNull DasReviewConfirmViewTypeFactory dasReviewConfirmViewTypeFactory, @NotNull DasSingleExperienceAvailabilityRepository dasSingleExperienceAvailabilityRepository, @NotNull CreateDASBookingRepository createDASBookingRepository, @NotNull DasReviewConfirmScreenContentRepository dasReviewConfirmScreenContentRepository, @NotNull m mVar, @NotNull MADispatchers mADispatchers, @NotNull MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> mAGraphActionController, @MANavigationClass @NotNull Class<?> cls, @NotNull DasReviewConfirmAnalyticsHelper dasReviewConfirmAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasReviewConfirmViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(dasSingleExperienceAvailabilityRepository, "singleExperienceAvailabilityRepository");
        Intrinsics.checkNotNullParameter(createDASBookingRepository, "createBookingRepository");
        Intrinsics.checkNotNullParameter(dasReviewConfirmScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(mAGraphActionController, "screenActionController");
        Intrinsics.checkNotNullParameter(cls, "navigationClass");
        Intrinsics.checkNotNullParameter(dasReviewConfirmAnalyticsHelper, "analyticsHelper");
        this.crashHelper = oVar;
        this.viewTypeFactory = dasReviewConfirmViewTypeFactory;
        this.singleExperienceAvailabilityRepository = dasSingleExperienceAvailabilityRepository;
        this.createBookingRepository = createDASBookingRepository;
        this.screenContentRepository = dasReviewConfirmScreenContentRepository;
        this.facilityRepository = mVar;
        this.dispatchers = mADispatchers;
        this.screenActionController = mAGraphActionController;
        this.navigationClass = cls;
        this.analyticsHelper = dasReviewConfirmAnalyticsHelper;
        this._state = new r0<>();
        this.existingViewTypes = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkNullabilityOfNameOrAncestorLand(Facility currentFacility) {
        if (currentFacility.getName() == null) {
            this.crashHelper.recordHandledException(new KotlinNullPointerException("currentFacility.name is null"));
        }
        if (currentFacility.getAncestorLand() == null) {
            this.crashHelper.recordHandledException(new KotlinNullPointerException("currentFacility.ancestorLand is null"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object createDasBooking(Continuation<? super UiState> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        String str;
        String str2;
        String str3;
        LocalDateTime localDateTime;
        LocalDateTime localDateTime2;
        TextWithAccessibility textWithAccessibilityEmpty;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objCreateDasBooking = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        TextWithAccessibility textWithAccessibility = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateDasBooking);
            CreateDASBookingRepository createDASBookingRepository = this.createBookingRepository;
            String str4 = this.bookingGuestId;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookingGuestId");
                str = null;
            } else {
                str = str4;
            }
            String str5 = this.primaryGuestId;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryGuestId");
                str2 = null;
            } else {
                str2 = str5;
            }
            List<DasReviewAndConfirmGuest> list = this.guests;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guests");
                list = null;
            }
            List<DasReviewAndConfirmGuest> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((DasReviewAndConfirmGuest) it.next()).getId());
            }
            String str6 = this.bookingExperienceId;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookingExperienceId");
                str3 = null;
            } else {
                str3 = str6;
            }
            LocalDateTime localDateTime3 = this.startLocalDateTime;
            if (localDateTime3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startLocalDateTime");
                localDateTime = null;
            } else {
                localDateTime = localDateTime3;
            }
            LocalDateTime localDateTime4 = this.endLocalDateTime;
            if (localDateTime4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endLocalDateTime");
                localDateTime2 = null;
            } else {
                localDateTime2 = localDateTime4;
            }
            anonymousClass2.label = 1;
            objCreateDasBooking = createDASBookingRepository.createDasBooking(str, str2, arrayList, str3, localDateTime, localDateTime2, anonymousClass2);
            if (objCreateDasBooking == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCreateDasBooking);
        }
        Result result = (Result) objCreateDasBooking;
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Failure) {
                return new UiState.Error(new DasErrors.ReviewUnableToLoadSomeInformation(true, null, 2, null), new AnonymousClass5(this));
            }
            throw new NoWhenBranchMatchedException();
        }
        Facility facility = this.facility;
        if (facility != null) {
            DasReviewConfirmAnalyticsHelper dasReviewConfirmAnalyticsHelper = this.analyticsHelper;
            String name = facility.getName();
            String str7 = _UrlKt.FRAGMENT_ENCODE_SET;
            if (name == null) {
                name = _UrlKt.FRAGMENT_ENCODE_SET;
            }
            List<DasReviewAndConfirmGuest> list3 = this.guests;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guests");
                list3 = null;
            }
            int size = list3.size();
            MAFacility mAFacility = this.facilityInfo;
            if (mAFacility == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                mAFacility = null;
            }
            String type = mAFacility.getType();
            String ancestorLand = facility.getAncestorLand();
            if (ancestorLand != null) {
                str7 = ancestorLand;
            }
            dasReviewConfirmAnalyticsHelper.trackStateConfirmStateLoad(name, size, type, str7);
        }
        ReviewConfirmScreenContent reviewConfirmScreenContent = this.screenContent;
        if (reviewConfirmScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            reviewConfirmScreenContent = null;
        }
        ReviewConfirmScreenContent.ReviewStateScreenContent reviewStateScreenContent = (ReviewConfirmScreenContent.ReviewStateScreenContent) reviewConfirmScreenContent.getState().get("CONFIRMED");
        if (reviewStateScreenContent == null || (textWithAccessibilityEmpty = reviewStateScreenContent.getTitle()) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        this.screenTitle = textWithAccessibilityEmpty;
        DasReviewConfirmViewTypeFactory dasReviewConfirmViewTypeFactory = this.viewTypeFactory;
        ReviewConfirmScreenContent reviewConfirmScreenContent2 = this.screenContent;
        if (reviewConfirmScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            reviewConfirmScreenContent2 = null;
        }
        this.existingViewTypes = dasReviewConfirmViewTypeFactory.getConfirmStateViewTypes(reviewConfirmScreenContent2, this.existingViewTypes, new AnonymousClass4(this));
        TextWithAccessibility textWithAccessibility2 = this.screenTitle;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenTitle");
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        return new UiState.DisplayConfirmStateContent(textWithAccessibility, this.existingViewTypes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getScreenContent(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00171 c00171;
        if (continuation instanceof C00171) {
            c00171 = (C00171) continuation;
            int i = c00171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00171.label = i - Integer.MIN_VALUE;
            } else {
                c00171 = new C00171(continuation);
            }
        } else {
            c00171 = new C00171(continuation);
        }
        Object screenContent = c00171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(screenContent);
            DasReviewConfirmScreenContentRepository dasReviewConfirmScreenContentRepository = this.screenContentRepository;
            c00171.label = 1;
            screenContent = dasReviewConfirmScreenContentRepository.getScreenContent(c00171);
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
        if (success instanceof Result.Success) {
            this.screenContent = (ReviewConfirmScreenContent) success.getData();
            showContentRetrievedAndGetAvailability();
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Function1 function1 = null;
            this._state.setValue(new UiState.Error(new DasErrors.General(false, null, 2, null), function1, 2, function1));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getSingleExperienceAvailability(ReviewConfirmScreenContent reviewConfirmScreenContent, Continuation<? super UiState> continuation) {
        return i.g(this.dispatchers.getIoDispatcher(), new AnonymousClass2(reviewConfirmScreenContent, null), continuation);
    }

    private final void makeCreateDasBookingServiceCall() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00191(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onContinueCtaClicked() {
        String str;
        String str2;
        makeCreateDasBookingServiceCall();
        Facility facility = this.facility;
        if (facility != null) {
            DasReviewConfirmAnalyticsHelper dasReviewConfirmAnalyticsHelper = this.analyticsHelper;
            String name = facility.getName();
            if (name == null) {
                name = _UrlKt.FRAGMENT_ENCODE_SET;
            }
            List<DasReviewAndConfirmGuest> list = this.guests;
            MAFacility mAFacility = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guests");
                list = null;
            }
            int size = list.size();
            MAFacility mAFacility2 = this.facilityInfo;
            if (mAFacility2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                mAFacility2 = null;
            }
            String type = mAFacility2.getType();
            MAFacility mAFacility3 = this.facilityInfo;
            if (mAFacility3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
            } else {
                mAFacility = mAFacility3;
            }
            String oneSourceId = mAFacility.getOneSourceId();
            String ancestorLand = facility.getAncestorLand();
            if (ancestorLand == null) {
                str2 = _UrlKt.FRAGMENT_ENCODE_SET;
                str = type;
            } else {
                str = type;
                str2 = ancestorLand;
            }
            dasReviewConfirmAnalyticsHelper.trackActionConfirm(name, size, str, oneSourceId, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPartyContainerChanged(boolean isExpanded) {
        Facility facility = this.facility;
        if (facility != null) {
            DasReviewConfirmAnalyticsHelper dasReviewConfirmAnalyticsHelper = this.analyticsHelper;
            String name = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            MAFacility mAFacility = this.facilityInfo;
            if (mAFacility == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                mAFacility = null;
            }
            dasReviewConfirmAnalyticsHelper.trackActionPartyExpandCollapse(isExpanded, name, mAFacility.getOneSourceId());
        }
        this.existingViewTypes = this.viewTypeFactory.getViewTypes(new DasReviewConfirmViewTypeFactory.ScreenState.PartyContainerStateUpdated(this.existingViewTypes, isExpanded));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeeImportantDetailsClicked() {
        MAGraphActionController.handleAction$default(this.screenActionController, this.navigationClass, DasNavigationScreenAction.ImportantDetailsAction.INSTANCE, (List) null, 4, (Object) null);
        Facility facility = this.facility;
        if (facility != null) {
            DasReviewConfirmAnalyticsHelper dasReviewConfirmAnalyticsHelper = this.analyticsHelper;
            String name = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            MAFacility mAFacility = this.facilityInfo;
            if (mAFacility == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityInfo");
                mAFacility = null;
            }
            dasReviewConfirmAnalyticsHelper.trackActionSeeImportantDetails(name, mAFacility.getOneSourceId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onViewMyPlansClicked() {
        this.analyticsHelper.trackActionViewMyPlans();
        this._state.setValue(UiState.OnViewMyPlansCTAClicked.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryCreateDasBooking(MABannerAction action) {
        if (action instanceof MABannerAction.Retry) {
            makeCreateDasBookingServiceCall();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrySingleExperienceAvailability(MABannerAction bannerAction) {
        if (bannerAction instanceof MABannerAction.Retry) {
            showContentRetrievedAndGetAvailability();
        }
    }

    private final void showContentRetrievedAndGetAvailability() {
        TextWithAccessibility textWithAccessibilityEmpty;
        ReviewConfirmScreenContent reviewConfirmScreenContent = this.screenContent;
        if (reviewConfirmScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            reviewConfirmScreenContent = null;
        }
        ReviewConfirmScreenContent.ReviewStateScreenContent reviewStateScreenContent = (ReviewConfirmScreenContent.ReviewStateScreenContent) reviewConfirmScreenContent.getState().get("AVAILABLE");
        if (reviewStateScreenContent == null || (textWithAccessibilityEmpty = reviewStateScreenContent.getTitle()) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
            this.crashHelper.recordHandledException(new IllegalStateException("Das Review and Confirm Title Was Empty"));
        }
        this.screenTitle = textWithAccessibilityEmpty;
        r0<UiState> r0Var = this._state;
        TextWithAccessibility textWithAccessibility = this.screenTitle;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenTitle");
            textWithAccessibility = null;
        }
        ReviewConfirmScreenContent reviewConfirmScreenContent2 = this.screenContent;
        if (reviewConfirmScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            reviewConfirmScreenContent2 = null;
        }
        r0Var.setValue(new UiState.ScreenContentRetrieved(textWithAccessibility, reviewConfirmScreenContent2.getLoaderContent()));
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00202(null), 3, (Object) null);
    }

    private final UiState showUnableToDisplay(Function1<? super MABannerAction, Unit> retryAction) {
        ReviewConfirmScreenContent reviewConfirmScreenContent = this.screenContent;
        if (reviewConfirmScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            reviewConfirmScreenContent = null;
        }
        String screenTitle = reviewConfirmScreenContent.getFailedToLoadAnythingError().getScreenTitle();
        DasReviewConfirmViewTypeFactory dasReviewConfirmViewTypeFactory = this.viewTypeFactory;
        ReviewConfirmScreenContent reviewConfirmScreenContent2 = this.screenContent;
        if (reviewConfirmScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            reviewConfirmScreenContent2 = null;
        }
        return new UiState.UnableToDisplay(screenTitle, dasReviewConfirmViewTypeFactory.getViewTypes(new DasReviewConfirmViewTypeFactory.ScreenState.UnableToLoadAnything(reviewConfirmScreenContent2)), new DasErrors.ReviewUnableToLoadSomeInformation(retryAction != null, null, 2, null), retryAction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ UiState showUnableToDisplay$default(DasReviewConfirmViewModel dasReviewConfirmViewModel, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return dasReviewConfirmViewModel.showUnableToDisplay(function1);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void initFlow(@NotNull String bookingGuestId, @NotNull MAFacility facilityInfo, @NotNull LocalDate validOnDate, @NotNull LocalTime returnTime, @NotNull String primaryGuestId, @NotNull List<DasReviewAndConfirmGuest> guests) {
        Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
        Intrinsics.checkNotNullParameter(returnTime, "returnTime");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        this.bookingGuestId = bookingGuestId;
        this.facilityInfo = facilityInfo;
        this.validOnDate = validOnDate;
        this.returnTime = returnTime;
        this.primaryGuestId = primaryGuestId;
        this.guests = guests;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00181(null), 3, (Object) null);
    }

    public final void resumeFlow() {
        r0<UiState> r0Var = this._state;
        TextWithAccessibility textWithAccessibility = this.screenTitle;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenTitle");
            textWithAccessibility = null;
        }
        r0Var.setValue(new UiState.ResumeScreenState(textWithAccessibility, this.existingViewTypes));
    }
}
