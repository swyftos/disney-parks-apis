package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import android.app.Application;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.domain.ProfileSessionUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.MembershipUseCase;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountOfferDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsActionHelper;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogDisplayModel;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.ForbiddenError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.data.datasource.entity.UnauthorizedError;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.views.loading.LoadingState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \u0084\u00012\u00020\u0001:\u0002\u0084\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\u001d\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0019¢\u0006\u0004\b%\u0010$J\u001d\u0010)\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0002¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0019¢\u0006\u0004\b2\u0010$J\r\u00103\u001a\u00020\u0019¢\u0006\u0004\b3\u0010$J\r\u00104\u001a\u00020\u0019¢\u0006\u0004\b4\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b\u0005\u00109R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010CR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010DR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020J0M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001c\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010R0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010LR\u001f\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010R0M8\u0006¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010QR \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0\u00060I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010LR#\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0\u00060M8\u0006¢\u0006\f\n\u0004\bX\u0010O\u001a\u0004\bY\u0010QR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010LR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00020M8\u0006¢\u0006\f\n\u0004\b[\u0010O\u001a\u0004\b\\\u0010QR\u001c\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010LR\u001f\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0M8\u0006¢\u0006\f\n\u0004\b^\u0010O\u001a\u0004\b_\u0010QR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00190`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00190c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR \u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010LR#\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060M8\u0006¢\u0006\f\n\u0004\bi\u0010O\u001a\u0004\bj\u0010QR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00190`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010bR\u001c\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010bR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u001f0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010bR0\u0010o\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060n0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010bR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001f0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010bR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020q0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010bR\u001c\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010bR\u001f\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020c8\u0006¢\u0006\f\n\u0004\bt\u0010e\u001a\u0004\bu\u0010gR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00040I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010LR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020\u001f0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010LR\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00190c8F¢\u0006\u0006\u001a\u0004\bx\u0010gR\u0019\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0c8F¢\u0006\u0006\u001a\u0004\bz\u0010gR\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020\u001f0c8F¢\u0006\u0006\u001a\u0004\b|\u0010gR-\u0010\u007f\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060n0c8F¢\u0006\u0006\u001a\u0004\b~\u0010gR\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0c8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010gR\u0019\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020q0c8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010g¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel;", "Landroidx/lifecycle/r1;", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "checkoutEntitlementList", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "checkoutSelectedCard", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "commerceResourceManager", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Ljava/lang/String;ZLjava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", C4Constants.LogDomain.DEFAULT, "exception", C4Constants.LogDomain.DEFAULT, "handleSystemError", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDisplayModel;", "getMembershipList", "(Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "pageIndex", "onScrolledPage", "(I)V", "onClickConfirm", "()V", "onClickApplyVoucher", "isConfirmed", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipPopUpType;", "popupType", "onPopUpResult", "(ZLcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipPopUpType;)V", MethodChannelParams.ID, "onClickDiscount", "(Ljava/lang/String;)V", "itemId", "offerId", "onClickEntitlement", "(Ljava/lang/String;Ljava/lang/String;)V", "onClickToggleAllEntitlement", "onClickErrorRetry", "onLoginSuccess", "Ljava/lang/String;", "getListingId", "()Ljava/lang/String;", "Z", "()Z", "Ljava/util/List;", "getCheckoutEntitlementList", "()Ljava/util/List;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "getCheckoutSelectedCard", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "Lqm/n;", "Lln0/d0;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "_loadingState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "loadingState", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "_emptyViewState", "emptyViewState", "getEmptyViewState", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/TabLabelDisplayModel;", "_tabLabelList", "tabLabelList", "getTabLabelList", "_toolbarTitle", "toolbarTitle", "getToolbarTitle", "_membershipDisplayModel", "membershipDisplayModel", "getMembershipDisplayModel", "Lkn0/g;", "_routeToLoginEvent", "Lkn0/g;", "Lln0/i;", "routeToLoginEvent", "Lln0/i;", "getRouteToLoginEvent", "()Lln0/i;", "_previousEntitlementList", "previousEntitlementList", "getPreviousEntitlementList", "_routeToApplyVoucherEvent", "_confirmCardEvent", "_scrollPageEvent", "Lkotlin/Pair;", "_confirmEntitlementEvent", "_sendRemovedEntitlementCountEvent", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;", "_showPopUpDialogEvent", "_routeToMaintenanceEvent", "routeToMaintenanceEvent", "getRouteToMaintenanceEvent", "_isToggleOnAllEntitlement", "currentPageIndex", "getRouteToApplyVoucherEvent", "routeToApplyVoucherEvent", "getConfirmCardEvent", "confirmCardEvent", "getScrollPageEvent", "scrollPageEvent", "getConfirmEntitlementEvent", "confirmEntitlementEvent", "getSendRemovedEntitlementCountEvent", "sendRemovedEntitlementCountEvent", "getShowPopUpDialogEvent", "showPopUpDialogEvent", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MembershipViewModel extends r1 {
    public static final String BUNDLE_KEY_IS_ROUTE_TO_APPLY_VOUCHER = "BUNDLE_KEY_IS_ROUTE_TO_APPLY_VOUCHER";
    public static final int PAGE_TYPE_ENTITLEMENT = 1;
    public static final int PAGE_TYPE_MEMBERSHIP_CARD = 0;
    public static final String REQUEST_KEY_MEMBERSHIP_FRAGMENT = "REQUEST_KEY_MEMBERSHIP_FRAGMENT";
    public static final String REQUEST_KEY_MEMBERSHIP_POP_UP = "REQUEST_KEY_MEMBERSHIP_POP_UP";
    private final kn0.g<CardResponse> _confirmCardEvent;
    private final kn0.g<Pair<CardResponse, List<VoucherEntity>>> _confirmEntitlementEvent;
    private final ln0.d0<EmptyStatus> _emptyViewState;
    private final ln0.d0<Boolean> _isToggleOnAllEntitlement;
    private final ln0.d0<LoadingState> _loadingState;
    private final ln0.d0<MembershipDisplayModel> _membershipDisplayModel;
    private final ln0.d0<List<VoucherEntity>> _previousEntitlementList;
    private final kn0.g<Unit> _routeToApplyVoucherEvent;
    private final kn0.g<Unit> _routeToLoginEvent;
    private final kn0.g<String> _routeToMaintenanceEvent;
    private final kn0.g<Integer> _scrollPageEvent;
    private final kn0.g<Integer> _sendRemovedEntitlementCountEvent;
    private final kn0.g<GenericPopUpDialogDisplayModel> _showPopUpDialogEvent;
    private final ln0.d0<List<TabLabelDisplayModel>> _tabLabelList;
    private final ln0.d0<String> _toolbarTitle;
    private final AnalyticsTracker analyticsTracker;
    private final List<VoucherEntity> checkoutEntitlementList;
    private final CardResponse checkoutSelectedCard;
    private final HKDLCommerceResourceManager commerceResourceManager;
    private final HKDLCommonResourceManager commonResourceManager;
    private final qm.n crashHelper;
    private final ln0.d0<Integer> currentPageIndex;
    private final StateFlow<EmptyStatus> emptyViewState;
    private final boolean isAppliedEntitlement;
    private final String listingId;
    private final StateFlow<LoadingState> loadingState;
    private final MaintenanceUseCase maintenanceUseCase;
    private final StateFlow<MembershipDisplayModel> membershipDisplayModel;
    private final StateFlow<List<VoucherEntity>> previousEntitlementList;
    private final ln0.i<Unit> routeToLoginEvent;
    private final ln0.i<String> routeToMaintenanceEvent;
    private final StateFlow<List<TabLabelDisplayModel>> tabLabelList;
    private final StateFlow<String> toolbarTitle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1", f = "MembershipViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {162, 166, 174}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MembershipViewModel$1$1", "$this$launch", "it", "$i$a$-onFailure-MembershipViewModel$1$2"}, s = {"L$0", "L$0", "L$2", "I$0", "L$0", "L$3", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3", f = "MembershipViewModel.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nMembershipViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$1$3\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,449:1\n17#2:450\n19#2:454\n46#3:451\n51#3:453\n105#4:452\n*S KotlinDebug\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$1$3\n*L\n179#1:450\n179#1:454\n179#1:451\n179#1:453\n179#1:452\n*E\n"})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MembershipViewModel this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3$2", f = "MembershipViewModel.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ MembershipViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(MembershipViewModel membershipViewModel, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = membershipViewModel;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        kn0.g gVar = this.this$0._routeToMaintenanceEvent;
                        Object value = this.this$0._toolbarTitle.getValue();
                        this.label = 1;
                        if (gVar.o(value, this) == coroutine_suspended) {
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

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(MembershipViewModel membershipViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = membershipViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final StateFlow<Boolean> stateFlowIsCommerceMaintenance = this.this$0.maintenanceUseCase.isCommerceMaintenance();
                    ln0.i<Boolean> iVar = new ln0.i<Boolean>() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3$invokeSuspend$$inlined$filter$1

                        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$1$3\n*L\n1#1,49:1\n18#2:50\n19#2:52\n179#3:51\n*E\n"})
                        public static final class AnonymousClass2<T> implements ln0.j {
                            final /* synthetic */ ln0.j $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$1$3$invokeSuspend$$inlined$filter$1$2", f = "MembershipViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int I$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(ln0.j jVar) {
                                this.$this_unsafeFlow = jVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            public final Object emit(Object obj, Continuation continuation) {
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
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    ln0.j jVar = this.$this_unsafeFlow;
                                    if (((Boolean) obj).booleanValue()) {
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                                        anonymousClass1.I$0 = 0;
                                        anonymousClass1.label = 1;
                                        if (jVar.emit(obj, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                } else {
                                    if (i2 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        public Object collect(ln0.j jVar, Continuation continuation) {
                            Object objCollect = stateFlowIsCommerceMaintenance.collect(new AnonymousClass2(jVar), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(iVar, anonymousClass2, this) == coroutine_suspended) {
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

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MembershipViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x012a  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x015f, code lost:
        
            if (r0.handleSystemError(r5, r12) == r2) goto L33;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:31:0x012a, please report this as an issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            MembershipViewModel membershipViewModel;
            Throwable th;
            ln0.d0 d0Var;
            MembershipViewModel membershipViewModel2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MembershipViewModel.this._tabLabelList.setValue(CollectionsKt.listOf(new TabLabelDisplayModel[]{new TabLabelDisplayModel(MembershipViewModel.this.commerceResourceManager.getTranslationUseCase().localize("membership_offer.label.discount.text"), AutomationID.MEMBERSHIP_OFFER_BTN_PAGER_DISCOUNT.getValue()), new TabLabelDisplayModel(MembershipViewModel.this.commerceResourceManager.getTranslationUseCase().localize("membership_offer.label.entitlement.text"), AutomationID.MEMBERSHIP_OFFER_BTN_PAGER_ENTITLEMENT.getValue())}));
                    MembershipViewModel.this._toolbarTitle.setValue(MembershipViewModel.this.commerceResourceManager.getTranslationUseCase().localize("discount.title.nav_bar.text"));
                    if (MembershipViewModel.this.getIsAppliedEntitlement()) {
                        kn0.g gVar = MembershipViewModel.this._scrollPageEvent;
                        Integer numBoxInt = Boxing.boxInt(1);
                        this.L$0 = p0Var;
                        this.label = 1;
                        if (gVar.o(numBoxInt, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        d0Var = (ln0.d0) this.L$3;
                        membershipViewModel2 = (MembershipViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        d0Var.setValue(obj);
                        membershipViewModel2._previousEntitlementList.setValue(membershipViewModel2.getCheckoutEntitlementList());
                        membershipViewModel2._loadingState.setValue(LoadingState.Completed.INSTANCE);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        membershipViewModel = MembershipViewModel.this;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            membershipViewModel.crashHelper.recordHandledException(new Exception("init Error retry =" + th.getLocalizedMessage()));
                            this.L$0 = p0Var;
                            this.L$1 = obj2;
                            this.L$2 = membershipViewModel;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                            this.I$0 = 0;
                            this.label = 3;
                        }
                        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(MembershipViewModel.this, null), 3, (Object) null);
                        return Unit.INSTANCE;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    membershipViewModel = (MembershipViewModel) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                membershipViewModel._loadingState.setValue(LoadingState.Completed.INSTANCE);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(MembershipViewModel.this, null), 3, (Object) null);
                return Unit.INSTANCE;
                MembershipViewModel membershipViewModel3 = MembershipViewModel.this;
                Result.Companion companion = Result.Companion;
                membershipViewModel3._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                d0Var = membershipViewModel3._membershipDisplayModel;
                CardResponse checkoutSelectedCard = membershipViewModel3.getCheckoutSelectedCard();
                List<VoucherEntity> checkoutEntitlementList = membershipViewModel3.getCheckoutEntitlementList();
                this.L$0 = p0Var;
                this.L$1 = membershipViewModel3;
                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$3 = d0Var;
                this.I$0 = 0;
                this.label = 2;
                Object membershipList = membershipViewModel3.getMembershipList(checkoutSelectedCard, checkoutEntitlementList, this);
                if (membershipList != coroutine_suspended) {
                    membershipViewModel2 = membershipViewModel3;
                    obj = membershipList;
                    d0Var.setValue(obj);
                    membershipViewModel2._previousEntitlementList.setValue(membershipViewModel2.getCheckoutEntitlementList());
                    membershipViewModel2._loadingState.setValue(LoadingState.Completed.INSTANCE);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                    membershipViewModel = MembershipViewModel.this;
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        membershipViewModel.crashHelper.recordHandledException(new Exception("init Error retry =" + th.getLocalizedMessage()));
                        this.L$0 = p0Var;
                        this.L$1 = obj2;
                        this.L$2 = membershipViewModel;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(th);
                        this.I$0 = 0;
                        this.label = 3;
                    }
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(MembershipViewModel.this, null), 3, (Object) null);
                    return Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            return coroutine_suspended;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "checkoutEntitlementList", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "checkoutSelectedCard", "Landroidx/lifecycle/u1$c;", "createFactory", "(Ljava/lang/String;ZLjava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;)Landroidx/lifecycle/u1$c;", C4Constants.LogDomain.DEFAULT, "PAGE_TYPE_MEMBERSHIP_CARD", "I", "PAGE_TYPE_ENTITLEMENT", MembershipViewModel.REQUEST_KEY_MEMBERSHIP_FRAGMENT, "Ljava/lang/String;", MembershipViewModel.BUNDLE_KEY_IS_ROUTE_TO_APPLY_VOUCHER, MembershipViewModel.REQUEST_KEY_MEMBERSHIP_POP_UP, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nMembershipViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$Companion\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,449:1\n32#2:450\n69#2,2:451\n*S KotlinDebug\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$Companion\n*L\n61#1:450\n62#1:451,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MembershipViewModel createFactory$lambda$0$0(String str, boolean z, List list, CardResponse cardResponse, t5.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
            Object objA = aVar.a(u1.a.e);
            if (objA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            po.b bVar = (Application) objA;
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
            po.a aVarS = bVar.s();
            Object applicationContext = bVar.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
            HKDLCommerceComponent hKDLCommerceComponent = ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent();
            Object applicationContext2 = bVar.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
            HKDLCommonResourceManager commonResourceManager = hKDLCommerceComponent.getCommonResourceManager();
            HKDLCommerceResourceManager commerceResourceManager = hKDLCommerceComponent.getCommerceResourceManager();
            AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
            MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext2).getHKDLCoreComponent().manager().getMaintenanceUseCase();
            qm.n nVarA = aVarS.a();
            Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
            return new MembershipViewModel(str, z, list, cardResponse, commonResourceManager, commerceResourceManager, maintenanceUseCase, analyticsTracker, nVarA);
        }

        public final u1.c createFactory(final String listingId, final boolean isAppliedEntitlement, final List<VoucherEntity> checkoutEntitlementList, final CardResponse checkoutSelectedCard) {
            Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
            Intrinsics.checkNotNullParameter(checkoutEntitlementList, "checkoutEntitlementList");
            t5.c cVar = new t5.c();
            cVar.a(Reflection.getOrCreateKotlinClass(MembershipViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.s0
                public final Object invoke(Object obj) {
                    return MembershipViewModel.Companion.createFactory$lambda$0$0(listingId, isAppliedEntitlement, checkoutEntitlementList, checkoutSelectedCard, (t5.a) obj);
                }
            });
            return cVar.b();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$getMembershipList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDisplayModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDisplayModel;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$getMembershipList$2", f = "MembershipViewModel.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super MembershipDisplayModel>, Object> {
        final /* synthetic */ List<VoucherEntity> $checkoutEntitlementList;
        final /* synthetic */ CardResponse $checkoutSelectedCard;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CardResponse cardResponse, List<VoucherEntity> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$checkoutSelectedCard = cardResponse;
            this.$checkoutEntitlementList = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipViewModel.this.new AnonymousClass2(this.$checkoutSelectedCard, this.$checkoutEntitlementList, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MembershipUseCase membershipUseCase = MembershipViewModel.this.commerceResourceManager.getMembershipUseCase();
            String listingId = MembershipViewModel.this.getListingId();
            CardResponse cardResponse = this.$checkoutSelectedCard;
            List<VoucherEntity> list = this.$checkoutEntitlementList;
            this.label = 1;
            Object membershipDisplayModel = membershipUseCase.getMembershipDisplayModel(listingId, cardResponse, list, this);
            return membershipDisplayModel == coroutine_suspended ? coroutine_suspended : membershipDisplayModel;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super MembershipDisplayModel> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$handleSystemError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel", f = "MembershipViewModel.kt", i = {0, 1}, l = {192, 193}, m = "handleSystemError", n = {"exception", "exception"}, s = {"L$0", "L$0"}, v = 1)
    static final class C02391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02391(Continuation<? super C02391> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MembershipViewModel.this.handleSystemError(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickApplyVoucher$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickApplyVoucher$1", f = "MembershipViewModel.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02401 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02401(Continuation<? super C02401> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipViewModel.this.new C02401(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = MembershipViewModel.this._showPopUpDialogEvent;
                GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel = new GenericPopUpDialogDisplayModel(MembershipPopUpType.ChangeToVoucher.INSTANCE, MembershipViewModel.this.commerceResourceManager.getTranslationUseCase().localize("popup.title.change_to_voucher.text"), CollectionsKt.listOf(MembershipViewModel.this.commerceResourceManager.getTranslationUseCase().localize("popup.description.change_to_voucher.text")), MembershipViewModel.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.cancel.text"), MembershipViewModel.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.confirm.text"), null, AutomationID.SWITCH_TO_MEAL_VOUCHERS_TITLE.getValue(), AutomationID.SWITCH_TO_MEAL_VOUCHERS_DESCRIPTION.getValue(), AutomationID.SWITCH_TO_MEAL_VOUCHERS_CANCEL_BTN.getValue(), AutomationID.SWITCH_TO_MEAL_VOUCHERS_CONFIRM_BTN.getValue(), null, 0, 3104, null);
                this.label = 1;
                if (gVar.o(genericPopUpDialogDisplayModel, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickConfirm$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickConfirm$1", f = "MembershipViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {239, 277, 278}, m = "invokeSuspend", n = {"currentCardListDisplayModel", "selectedItem", "entity", "currentEntitlementListDisplayModel", "selectedItemList", "selectedEntitlementList", "voucherCode", "selectedCard", "removeEntitlementCount", "currentEntitlementListDisplayModel", "selectedItemList", "selectedEntitlementList", "voucherCode", "selectedCard", "removeEntitlementCount"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nMembershipViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickConfirm$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,449:1\n295#2:450\n1761#2,3:451\n296#2:454\n774#2:455\n865#2:456\n1761#2,3:457\n866#2:460\n1563#2:461\n1634#2,2:462\n774#2:464\n865#2,2:465\n1636#2:467\n*S KotlinDebug\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickConfirm$1\n*L\n230#1:450\n231#1:451,3\n230#1:454\n246#1:455\n246#1:456\n247#1:457,3\n246#1:460\n248#1:461\n248#1:462,2\n249#1:464\n249#1:465,2\n248#1:467\n*E\n"})
    static final class C02411 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        C02411(Continuation<? super C02411> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipViewModel.this.new C02411(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:68:0x01e7, code lost:
        
            if (r9.o(r10, r21) == r1) goto L99;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x027d, code lost:
        
            if (r3.o(r6, r21) == r1) goto L99;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MembershipDiscountSectionDisplayModel discountSectionDisplayModel;
            DiscountItemDisplayModel discountItemDisplayModel;
            CardResponse cardByCardNumber;
            Object next;
            MembershipEntitlementSectionDisplayModel entitlementDisplayModel;
            List<DiscountItemDisplayModel> list;
            String id;
            CardResponse cardResponse;
            List<VoucherEntity> list2;
            int i;
            DiscountItemDisplayModel discountItemDisplayModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                } else if (i2 == 2) {
                    i = this.I$0;
                    cardResponse = (CardResponse) this.L$4;
                    id = (String) this.L$3;
                    list2 = (List) this.L$2;
                    list = (List) this.L$1;
                    entitlementDisplayModel = (MembershipEntitlementSectionDisplayModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    kn0.g gVar = MembershipViewModel.this._confirmEntitlementEvent;
                    Pair pair = new Pair(cardResponse, list2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(entitlementDisplayModel);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(id);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(cardResponse);
                    this.I$0 = i;
                    this.label = 3;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) MembershipViewModel.this.currentPageIndex.getValue()).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    MembershipDisplayModel membershipDisplayModel = (MembershipDisplayModel) MembershipViewModel.this._membershipDisplayModel.getValue();
                    if (membershipDisplayModel == null || (entitlementDisplayModel = membershipDisplayModel.getEntitlementDisplayModel()) == null) {
                        return Unit.INSTANCE;
                    }
                    List<DiscountItemDisplayModel> itemList = entitlementDisplayModel.getItemList();
                    if (itemList != null) {
                        ArrayList<DiscountItemDisplayModel> arrayList = new ArrayList();
                        for (Object obj2 : itemList) {
                            List<DiscountOfferDisplayModel> offerDisplayList = ((DiscountItemDisplayModel) obj2).getOfferDisplayList();
                            if (!(offerDisplayList instanceof Collection) || !offerDisplayList.isEmpty()) {
                                Iterator<T> it = offerDisplayList.iterator();
                                while (it.hasNext()) {
                                    if (((DiscountOfferDisplayModel) it.next()).isSelected()) {
                                        arrayList.add(obj2);
                                        break;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                        for (DiscountItemDisplayModel discountItemDisplayModel3 : arrayList) {
                            List<DiscountOfferDisplayModel> offerDisplayList2 = discountItemDisplayModel3.getOfferDisplayList();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : offerDisplayList2) {
                                if (((DiscountOfferDisplayModel) obj3).isSelected()) {
                                    arrayList3.add(obj3);
                                }
                            }
                            arrayList2.add(DiscountItemDisplayModel.copy$default(discountItemDisplayModel3, null, null, null, null, null, null, null, arrayList3, null, 383, null));
                        }
                        list = arrayList2;
                    } else {
                        list = null;
                    }
                    List<VoucherEntity> voucherEntityBySelectedItem = list != null ? MembershipViewModel.this.commerceResourceManager.getMembershipUseCase().getVoucherEntityBySelectedItem(list) : null;
                    id = (list == null || (discountItemDisplayModel2 = (DiscountItemDisplayModel) CollectionsKt.firstOrNull(list)) == null) ? null : discountItemDisplayModel2.getId();
                    cardByCardNumber = id != null ? MembershipViewModel.this.commerceResourceManager.getMembershipUseCase().getCardByVoucherCode(id) : null;
                    int removedDiscountEntityCount = MembershipViewModel.this.commerceResourceManager.getMembershipUseCase().getRemovedDiscountEntityCount((List) MembershipViewModel.this._previousEntitlementList.getValue(), voucherEntityBySelectedItem == null ? CollectionsKt.emptyList() : voucherEntityBySelectedItem);
                    kn0.g gVar2 = MembershipViewModel.this._sendRemovedEntitlementCountEvent;
                    Integer numBoxInt = Boxing.boxInt(removedDiscountEntityCount);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(entitlementDisplayModel);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$2 = voucherEntityBySelectedItem;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(id);
                    this.L$4 = cardByCardNumber;
                    this.I$0 = removedDiscountEntityCount;
                    this.label = 2;
                    if (gVar2.o(numBoxInt, this) != coroutine_suspended) {
                        cardResponse = cardByCardNumber;
                        list2 = voucherEntityBySelectedItem;
                        i = removedDiscountEntityCount;
                        kn0.g gVar3 = MembershipViewModel.this._confirmEntitlementEvent;
                        Pair pair2 = new Pair(cardResponse, list2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(entitlementDisplayModel);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(id);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(cardResponse);
                        this.I$0 = i;
                        this.label = 3;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            MembershipDisplayModel membershipDisplayModel2 = (MembershipDisplayModel) MembershipViewModel.this._membershipDisplayModel.getValue();
            if (membershipDisplayModel2 == null || (discountSectionDisplayModel = membershipDisplayModel2.getDiscountSectionDisplayModel()) == null) {
                return Unit.INSTANCE;
            }
            List<DiscountItemDisplayModel> itemList2 = discountSectionDisplayModel.getItemList();
            if (itemList2 != null) {
                Iterator<T> it2 = itemList2.iterator();
                loop4: while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    List<DiscountOfferDisplayModel> offerDisplayList3 = ((DiscountItemDisplayModel) next).getOfferDisplayList();
                    if (!(offerDisplayList3 instanceof Collection) || !offerDisplayList3.isEmpty()) {
                        Iterator<T> it3 = offerDisplayList3.iterator();
                        while (it3.hasNext()) {
                            if (((DiscountOfferDisplayModel) it3.next()).isSelected()) {
                                break loop4;
                            }
                        }
                    }
                }
                discountItemDisplayModel = (DiscountItemDisplayModel) next;
            } else {
                discountItemDisplayModel = null;
            }
            cardByCardNumber = discountItemDisplayModel != null ? MembershipViewModel.this.commerceResourceManager.getMembershipUseCase().getCardByCardNumber(discountItemDisplayModel.getId()) : null;
            kn0.g gVar4 = MembershipViewModel.this._confirmCardEvent;
            this.L$0 = SpillingKt.nullOutSpilledVariable(discountSectionDisplayModel);
            this.L$1 = SpillingKt.nullOutSpilledVariable(discountItemDisplayModel);
            this.L$2 = SpillingKt.nullOutSpilledVariable(cardByCardNumber);
            this.label = 1;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickDiscount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickDiscount$1", f = "MembershipViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMembershipViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickDiscount$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,449:1\n1563#2:450\n1634#2,2:451\n1563#2:453\n1634#2,3:454\n1563#2:457\n1634#2,3:458\n1636#2:461\n*S KotlinDebug\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickDiscount$1\n*L\n334#1:450\n334#1:451,2\n336#1:453\n336#1:454,3\n342#1:457\n342#1:458,3\n334#1:461\n*E\n"})
    static final class C02421 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02421(String str, Continuation<? super C02421> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipViewModel.this.new C02421(this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MembershipDiscountSectionDisplayModel discountSectionDisplayModel;
            List<DiscountItemDisplayModel> itemList;
            DiscountItemDisplayModel discountItemDisplayModelCopy$default;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MembershipDisplayModel membershipDisplayModel = (MembershipDisplayModel) MembershipViewModel.this._membershipDisplayModel.getValue();
            if (membershipDisplayModel != null && (itemList = (discountSectionDisplayModel = membershipDisplayModel.getDiscountSectionDisplayModel()).getItemList()) != null) {
                ln0.d0 d0Var = MembershipViewModel.this._membershipDisplayModel;
                List<DiscountItemDisplayModel> list = itemList;
                String str = this.$id;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (DiscountItemDisplayModel discountItemDisplayModel : list) {
                    if (Intrinsics.areEqual(discountItemDisplayModel.getId(), str)) {
                        List<DiscountOfferDisplayModel> offerDisplayList = discountItemDisplayModel.getOfferDisplayList();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(offerDisplayList, 10));
                        Iterator<T> it = offerDisplayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(DiscountOfferDisplayModel.copy$default((DiscountOfferDisplayModel) it.next(), null, null, null, null, true, false, 0, 0, null, 495, null));
                        }
                        discountItemDisplayModelCopy$default = DiscountItemDisplayModel.copy$default(discountItemDisplayModel, null, null, null, null, null, null, null, arrayList2, null, 383, null);
                    } else {
                        List<DiscountOfferDisplayModel> offerDisplayList2 = discountItemDisplayModel.getOfferDisplayList();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(offerDisplayList2, 10));
                        Iterator<T> it2 = offerDisplayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(DiscountOfferDisplayModel.copy$default((DiscountOfferDisplayModel) it2.next(), null, null, null, null, false, false, 0, 0, null, 495, null));
                        }
                        discountItemDisplayModelCopy$default = DiscountItemDisplayModel.copy$default(discountItemDisplayModel, null, null, null, null, null, null, null, arrayList3, null, 383, null);
                    }
                    arrayList.add(discountItemDisplayModelCopy$default);
                }
                d0Var.setValue(MembershipDisplayModel.copy$default(membershipDisplayModel, MembershipDiscountSectionDisplayModel.copy$default(discountSectionDisplayModel, null, arrayList, null, 5, null), null, 2, null));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickEntitlement$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickEntitlement$1", f = "MembershipViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMembershipViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickEntitlement$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,449:1\n295#2,2:450\n1563#2:452\n1634#2,3:453\n1563#2:456\n1634#2,3:457\n*S KotlinDebug\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickEntitlement$1\n*L\n360#1:450,2\n362#1:452\n362#1:453,3\n369#1:456\n369#1:457,3\n*E\n"})
    static final class C02431 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $itemId;
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02431(String str, String str2, Continuation<? super C02431> continuation) {
            super(2, continuation);
            this.$itemId = str;
            this.$offerId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipViewModel.this.new C02431(this.$itemId, this.$offerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MembershipEntitlementSectionDisplayModel entitlementDisplayModel;
            List<DiscountItemDisplayModel> itemList;
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MembershipDisplayModel membershipDisplayModel = (MembershipDisplayModel) MembershipViewModel.this._membershipDisplayModel.getValue();
            if (membershipDisplayModel != null && (itemList = (entitlementDisplayModel = membershipDisplayModel.getEntitlementDisplayModel()).getItemList()) != null) {
                List<DiscountItemDisplayModel> list = itemList;
                String str = this.$itemId;
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((DiscountItemDisplayModel) next).getId(), str));
                DiscountItemDisplayModel discountItemDisplayModel = (DiscountItemDisplayModel) next;
                if (discountItemDisplayModel == null) {
                    return Unit.INSTANCE;
                }
                List<DiscountOfferDisplayModel> offerDisplayList = discountItemDisplayModel.getOfferDisplayList();
                String str2 = this.$offerId;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(offerDisplayList, 10));
                for (DiscountOfferDisplayModel discountOfferDisplayModelCopy$default : offerDisplayList) {
                    if (Intrinsics.areEqual(str2, discountOfferDisplayModelCopy$default.getId())) {
                        discountOfferDisplayModelCopy$default = DiscountOfferDisplayModel.copy$default(discountOfferDisplayModelCopy$default, null, null, null, null, !discountOfferDisplayModelCopy$default.isSelected(), false, 0, 0, null, 495, null);
                    }
                    arrayList.add(discountOfferDisplayModelCopy$default);
                }
                String str3 = this.$itemId;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (DiscountItemDisplayModel discountItemDisplayModelCopy$default : list) {
                    if (Intrinsics.areEqual(discountItemDisplayModelCopy$default.getId(), str3)) {
                        discountItemDisplayModelCopy$default = DiscountItemDisplayModel.copy$default(discountItemDisplayModelCopy$default, null, null, null, null, null, null, null, arrayList, null, 383, null);
                    }
                    arrayList2.add(discountItemDisplayModelCopy$default);
                }
                MembershipViewModel.this._membershipDisplayModel.setValue(MembershipDisplayModel.copy$default(membershipDisplayModel, null, MembershipEntitlementSectionDisplayModel.copy$default(entitlementDisplayModel, null, null, MembershipViewModel.this.commerceResourceManager.getDiscountUseCase().getToggleAllCheckboxRes(arrayList2), arrayList2, null, 19, null), 1, null));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickErrorRetry$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickErrorRetry$1", f = "MembershipViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {C4Constants.HttpError.IM_A_TEAPOT, 426}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MembershipViewModel$onClickErrorRetry$1$1", "$this$launch", "it", "$i$a$-onFailure-MembershipViewModel$onClickErrorRetry$1$2"}, s = {"L$0", "L$2", "I$0", "L$0", "L$3", "I$0"}, v = 1)
    static final class C02441 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C02441(Continuation<? super C02441> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02441 c02441 = MembershipViewModel.this.new C02441(continuation);
            c02441.L$0 = obj;
            return c02441;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            MembershipViewModel membershipViewModel;
            ln0.d0 d0Var;
            MembershipViewModel membershipViewModel2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        d0Var = (ln0.d0) this.L$3;
                        membershipViewModel2 = (MembershipViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        membershipViewModel = (MembershipViewModel) this.L$2;
                        ResultKt.throwOnFailure(obj);
                    }
                    membershipViewModel._loadingState.setValue(LoadingState.Completed.INSTANCE);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                MembershipViewModel membershipViewModel3 = MembershipViewModel.this;
                Result.Companion companion = Result.Companion;
                membershipViewModel3._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                d0Var = membershipViewModel3._membershipDisplayModel;
                CardResponse checkoutSelectedCard = membershipViewModel3.getCheckoutSelectedCard();
                List<VoucherEntity> checkoutEntitlementList = membershipViewModel3.getCheckoutEntitlementList();
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = membershipViewModel3;
                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$3 = d0Var;
                this.I$0 = 0;
                this.label = 1;
                Object membershipList = membershipViewModel3.getMembershipList(checkoutSelectedCard, checkoutEntitlementList, this);
                if (membershipList != coroutine_suspended) {
                    membershipViewModel2 = membershipViewModel3;
                    obj = membershipList;
                }
                return coroutine_suspended;
                d0Var.setValue(obj);
                membershipViewModel2._emptyViewState.setValue((Object) null);
                membershipViewModel2._loadingState.setValue(LoadingState.Completed.INSTANCE);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            MembershipViewModel membershipViewModel4 = MembershipViewModel.this;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                membershipViewModel4.crashHelper.recordHandledException(new Exception("onClick Error retry =" + th2.getLocalizedMessage()));
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = obj2;
                this.L$2 = membershipViewModel4;
                this.L$3 = SpillingKt.nullOutSpilledVariable(th2);
                this.I$0 = 0;
                this.label = 2;
                if (membershipViewModel4.handleSystemError(th2, this) != coroutine_suspended) {
                    membershipViewModel = membershipViewModel4;
                    membershipViewModel._loadingState.setValue(LoadingState.Completed.INSTANCE);
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickToggleAllEntitlement$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onClickToggleAllEntitlement$1", f = "MembershipViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMembershipViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickToggleAllEntitlement$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,449:1\n1563#2:450\n1634#2,2:451\n1563#2:453\n1634#2,3:454\n1636#2:457\n*S KotlinDebug\n*F\n+ 1 MembershipViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel$onClickToggleAllEntitlement$1\n*L\n397#1:450\n397#1:451,2\n398#1:453\n398#1:454,3\n397#1:457\n*E\n"})
    static final class C02451 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02451(Continuation<? super C02451> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipViewModel.this.new C02451(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MembershipEntitlementSectionDisplayModel entitlementDisplayModel;
            List<DiscountItemDisplayModel> itemList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MembershipViewModel.this._isToggleOnAllEntitlement.setValue(Boxing.boxBoolean(!((Boolean) MembershipViewModel.this._isToggleOnAllEntitlement.getValue()).booleanValue()));
            boolean zBooleanValue = ((Boolean) MembershipViewModel.this._isToggleOnAllEntitlement.getValue()).booleanValue();
            MembershipDisplayModel membershipDisplayModel = (MembershipDisplayModel) MembershipViewModel.this._membershipDisplayModel.getValue();
            if (membershipDisplayModel != null && (itemList = (entitlementDisplayModel = membershipDisplayModel.getEntitlementDisplayModel()).getItemList()) != null) {
                List<DiscountItemDisplayModel> list = itemList;
                int i = 10;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (DiscountItemDisplayModel discountItemDisplayModel : list) {
                    List<DiscountOfferDisplayModel> offerDisplayList = discountItemDisplayModel.getOfferDisplayList();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(offerDisplayList, i));
                    Iterator<T> it = offerDisplayList.iterator();
                    while (it.hasNext()) {
                        ArrayList arrayList3 = arrayList2;
                        arrayList3.add(DiscountOfferDisplayModel.copy$default((DiscountOfferDisplayModel) it.next(), null, null, null, null, zBooleanValue, false, 0, 0, null, 495, null));
                        arrayList2 = arrayList3;
                        arrayList = arrayList;
                        entitlementDisplayModel = entitlementDisplayModel;
                        i = i;
                    }
                    arrayList.add(DiscountItemDisplayModel.copy$default(discountItemDisplayModel, null, null, null, null, null, null, null, arrayList2, null, 383, null));
                    entitlementDisplayModel = entitlementDisplayModel;
                }
                ArrayList arrayList4 = arrayList;
                MembershipViewModel.this._membershipDisplayModel.setValue(MembershipDisplayModel.copy$default(membershipDisplayModel, null, MembershipEntitlementSectionDisplayModel.copy$default(entitlementDisplayModel, null, null, MembershipViewModel.this.commerceResourceManager.getDiscountUseCase().getToggleAllCheckboxRes(arrayList4), arrayList4, null, 19, null), 1, null));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onLoginSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onLoginSuccess$1", f = "MembershipViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {436, 443}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MembershipViewModel$onLoginSuccess$1$1", "$this$launch", "it", "$i$a$-onFailure-MembershipViewModel$onLoginSuccess$1$2"}, s = {"L$0", "L$2", "I$0", "L$0", "L$3", "I$0"}, v = 1)
    static final class C02461 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C02461(Continuation<? super C02461> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02461 c02461 = MembershipViewModel.this.new C02461(continuation);
            c02461.L$0 = obj;
            return c02461;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            MembershipViewModel membershipViewModel;
            ln0.d0 d0Var;
            MembershipViewModel membershipViewModel2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        d0Var = (ln0.d0) this.L$3;
                        membershipViewModel2 = (MembershipViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        membershipViewModel = (MembershipViewModel) this.L$2;
                        ResultKt.throwOnFailure(obj);
                    }
                    membershipViewModel._loadingState.setValue(LoadingState.Completed.INSTANCE);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                MembershipViewModel membershipViewModel3 = MembershipViewModel.this;
                Result.Companion companion = Result.Companion;
                membershipViewModel3._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                d0Var = membershipViewModel3._membershipDisplayModel;
                CardResponse checkoutSelectedCard = membershipViewModel3.getCheckoutSelectedCard();
                List<VoucherEntity> checkoutEntitlementList = membershipViewModel3.getCheckoutEntitlementList();
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = membershipViewModel3;
                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$3 = d0Var;
                this.I$0 = 0;
                this.label = 1;
                Object membershipList = membershipViewModel3.getMembershipList(checkoutSelectedCard, checkoutEntitlementList, this);
                if (membershipList != coroutine_suspended) {
                    membershipViewModel2 = membershipViewModel3;
                    obj = membershipList;
                }
                return coroutine_suspended;
                d0Var.setValue(obj);
                membershipViewModel2._loadingState.setValue(LoadingState.Completed.INSTANCE);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            MembershipViewModel membershipViewModel4 = MembershipViewModel.this;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                membershipViewModel4.crashHelper.recordHandledException(new Exception("onLoginSuccess error=" + th2.getLocalizedMessage()));
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = obj2;
                this.L$2 = membershipViewModel4;
                this.L$3 = SpillingKt.nullOutSpilledVariable(th2);
                this.I$0 = 0;
                this.label = 2;
                if (membershipViewModel4.handleSystemError(th2, this) != coroutine_suspended) {
                    membershipViewModel = membershipViewModel4;
                    membershipViewModel._loadingState.setValue(LoadingState.Completed.INSTANCE);
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onPopUpResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onPopUpResult$1", f = "MembershipViewModel.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02471 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isConfirmed;
        final /* synthetic */ MembershipPopUpType $popupType;
        int label;
        final /* synthetic */ MembershipViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02471(MembershipPopUpType membershipPopUpType, MembershipViewModel membershipViewModel, boolean z, Continuation<? super C02471> continuation) {
            super(2, continuation);
            this.$popupType = membershipPopUpType;
            this.this$0 = membershipViewModel;
            this.$isConfirmed = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02471(this.$popupType, this.this$0, this.$isConfirmed, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(this.$popupType, MembershipPopUpType.ChangeToVoucher.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                AnalyticsActionHelper.INSTANCE.trackActionOnClickChangeToVoucherPopUp(this.this$0.getAnalyticsTracker(), this.$isConfirmed);
                if (this.$isConfirmed) {
                    kn0.g gVar = this.this$0._routeToApplyVoucherEvent;
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    if (gVar.o(unit, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onScrolledPage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipViewModel$onScrolledPage$1", f = "MembershipViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02481 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $pageIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02481(int i, Continuation<? super C02481> continuation) {
            super(2, continuation);
            this.$pageIndex = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipViewModel.this.new C02481(this.$pageIndex, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MembershipViewModel.this.currentPageIndex.setValue(Boxing.boxInt(this.$pageIndex));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MembershipViewModel(String str, boolean z, List<VoucherEntity> list, CardResponse cardResponse, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, MaintenanceUseCase maintenanceUseCase, AnalyticsTracker analyticsTracker, qm.n nVar) {
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(list, "checkoutEntitlementList");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "commerceResourceManager");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.listingId = str;
        this.isAppliedEntitlement = z;
        this.checkoutEntitlementList = list;
        this.checkoutSelectedCard = cardResponse;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.commerceResourceManager = hKDLCommerceResourceManager;
        this.maintenanceUseCase = maintenanceUseCase;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        ln0.d0<LoadingState> d0VarA = ln0.s0.a(LoadingState.Completed.INSTANCE);
        this._loadingState = d0VarA;
        this.loadingState = d0VarA;
        ln0.d0<EmptyStatus> d0VarA2 = ln0.s0.a((Object) null);
        this._emptyViewState = d0VarA2;
        this.emptyViewState = d0VarA2;
        ln0.d0<List<TabLabelDisplayModel>> d0VarA3 = ln0.s0.a(CollectionsKt.emptyList());
        this._tabLabelList = d0VarA3;
        this.tabLabelList = d0VarA3;
        ln0.d0<String> d0VarA4 = ln0.s0.a(C4Constants.LogDomain.DEFAULT);
        this._toolbarTitle = d0VarA4;
        this.toolbarTitle = d0VarA4;
        ln0.d0<MembershipDisplayModel> d0VarA5 = ln0.s0.a((Object) null);
        this._membershipDisplayModel = d0VarA5;
        this.membershipDisplayModel = d0VarA5;
        kn0.g<Unit> gVarB = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToLoginEvent = gVarB;
        this.routeToLoginEvent = ln0.k.W(gVarB);
        ln0.d0<List<VoucherEntity>> d0VarA6 = ln0.s0.a(CollectionsKt.emptyList());
        this._previousEntitlementList = d0VarA6;
        this.previousEntitlementList = d0VarA6;
        this._routeToApplyVoucherEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._confirmCardEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._scrollPageEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._confirmEntitlementEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._sendRemovedEntitlementCountEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._showPopUpDialogEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        kn0.g<String> gVarB2 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToMaintenanceEvent = gVarB2;
        this.routeToMaintenanceEvent = ln0.k.W(gVarB2);
        this._isToggleOnAllEntitlement = ln0.s0.a(Boolean.FALSE);
        this.currentPageIndex = ln0.s0.a(0);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMembershipList(CardResponse cardResponse, List<VoucherEntity> list, Continuation<? super MembershipDisplayModel> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(cardResponse, list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (r5.o(r7, r0) == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleSystemError(Throwable th, Continuation<? super Unit> continuation) {
        C02391 c02391;
        if (continuation instanceof C02391) {
            c02391 = (C02391) continuation;
            int i = c02391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02391.label = i - Integer.MIN_VALUE;
            } else {
                c02391 = new C02391(continuation);
            }
        } else {
            c02391 = new C02391(continuation);
        }
        Object obj = c02391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02391.label;
        if (i2 != 0) {
            if (i2 == 1) {
                th = (Throwable) c02391.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (!(th instanceof SessionExpiredError) && !(th instanceof UnauthorizedError) && !(th instanceof ForbiddenError) && !(th instanceof A2SAccessTokenNotFoundError)) {
            this._emptyViewState.setValue(EmptyStatus.SystemError);
            return Unit.INSTANCE;
        }
        ProfileSessionUseCase profileSessionUseCase = this.commerceResourceManager.getProfileSessionUseCase();
        c02391.L$0 = SpillingKt.nullOutSpilledVariable(th);
        c02391.label = 1;
        if (profileSessionUseCase.signOut(c02391) != coroutine_suspended) {
        }
        return coroutine_suspended;
        kn0.g<Unit> gVar = this._routeToLoginEvent;
        Unit unit = Unit.INSTANCE;
        c02391.L$0 = SpillingKt.nullOutSpilledVariable(th);
        c02391.label = 2;
    }

    public final AnalyticsTracker getAnalyticsTracker() {
        return this.analyticsTracker;
    }

    public final List<VoucherEntity> getCheckoutEntitlementList() {
        return this.checkoutEntitlementList;
    }

    public final CardResponse getCheckoutSelectedCard() {
        return this.checkoutSelectedCard;
    }

    public final HKDLCommonResourceManager getCommonResourceManager() {
        return this.commonResourceManager;
    }

    public final ln0.i<CardResponse> getConfirmCardEvent() {
        return ln0.k.W(this._confirmCardEvent);
    }

    public final ln0.i<Pair<CardResponse, List<VoucherEntity>>> getConfirmEntitlementEvent() {
        return ln0.k.W(this._confirmEntitlementEvent);
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final String getListingId() {
        return this.listingId;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final StateFlow<MembershipDisplayModel> getMembershipDisplayModel() {
        return this.membershipDisplayModel;
    }

    public final StateFlow<List<VoucherEntity>> getPreviousEntitlementList() {
        return this.previousEntitlementList;
    }

    public final ln0.i<Unit> getRouteToApplyVoucherEvent() {
        return ln0.k.W(this._routeToApplyVoucherEvent);
    }

    public final ln0.i<Unit> getRouteToLoginEvent() {
        return this.routeToLoginEvent;
    }

    public final ln0.i<String> getRouteToMaintenanceEvent() {
        return this.routeToMaintenanceEvent;
    }

    public final ln0.i<Integer> getScrollPageEvent() {
        return ln0.k.W(this._scrollPageEvent);
    }

    public final ln0.i<Integer> getSendRemovedEntitlementCountEvent() {
        return ln0.k.W(this._sendRemovedEntitlementCountEvent);
    }

    public final ln0.i<GenericPopUpDialogDisplayModel> getShowPopUpDialogEvent() {
        return ln0.k.W(this._showPopUpDialogEvent);
    }

    public final StateFlow<List<TabLabelDisplayModel>> getTabLabelList() {
        return this.tabLabelList;
    }

    public final StateFlow<String> getToolbarTitle() {
        return this.toolbarTitle;
    }

    /* JADX INFO: renamed from: isAppliedEntitlement, reason: from getter */
    public final boolean getIsAppliedEntitlement() {
        return this.isAppliedEntitlement;
    }

    public final void onClickApplyVoucher() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02401(null), 3, (Object) null);
    }

    public final void onClickConfirm() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02411(null), 3, (Object) null);
    }

    public final void onClickDiscount(String id) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02421(id, null), 3, (Object) null);
    }

    public final void onClickEntitlement(String itemId, String offerId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02431(itemId, offerId, null), 3, (Object) null);
    }

    public final void onClickErrorRetry() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02441(null), 3, (Object) null);
    }

    public final void onClickToggleAllEntitlement() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02451(null), 3, (Object) null);
    }

    public final void onLoginSuccess() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02461(null), 3, (Object) null);
    }

    public final void onPopUpResult(boolean isConfirmed, MembershipPopUpType popupType) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02471(popupType, this, isConfirmed, null), 3, (Object) null);
    }

    public final void onScrolledPage(int pageIndex) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02481(pageIndex, null), 3, (Object) null);
    }
}
