package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.app.Application;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.domain.VoucherUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountBannerAccessibility;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountBannerDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.DiscountUseCase;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsActionHelper;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogDisplayModel;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.views.loading.LoadingState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \u009b\u00012\u00020\u0001:\u0002\u009b\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"H\u0082@¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b'\u0010!J\u0015\u0010(\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b(\u0010!J\r\u0010)\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0019¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u0019¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\u0019¢\u0006\u0004\b-\u0010*J\r\u0010.\u001a\u00020\u0019¢\u0006\u0004\b.\u0010*J\r\u0010/\u001a\u00020\u0019¢\u0006\u0004\b/\u0010*J\u001f\u00100\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0019¢\u0006\u0004\b2\u0010*J\u001d\u00106\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u00172\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b;\u0010:R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010CR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010GR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00060H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010<R\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00190J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00190J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010LR \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020O0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010LR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010LR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00190J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010LR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00190T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00190J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010LR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00190T8\u0006¢\u0006\f\n\u0004\bZ\u0010V\u001a\u0004\b[\u0010XR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010LR\u001f\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020T8\u0006¢\u0006\f\n\u0004\b]\u0010V\u001a\u0004\b^\u0010XR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020`0c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001c\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010bR\u001f\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0c8\u0006¢\u0006\f\n\u0004\bj\u0010e\u001a\u0004\bk\u0010gR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010bR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00020c8\u0006¢\u0006\f\n\u0004\bm\u0010e\u001a\u0004\bn\u0010gR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010bR\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020c8\u0006¢\u0006\f\n\u0004\bp\u0010e\u001a\u0004\bq\u0010gR\u001c\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010bR\u001f\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020c8\u0006¢\u0006\f\n\u0004\bs\u0010e\u001a\u0004\bt\u0010gR\u001c\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010bR\u001f\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020c8\u0006¢\u0006\f\n\u0004\bv\u0010e\u001a\u0004\bw\u0010gR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010bR\u001f\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020c8\u0006¢\u0006\f\n\u0004\by\u0010e\u001a\u0004\bz\u0010gR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010bR\u001f\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020c8\u0006¢\u0006\f\n\u0004\b|\u0010e\u001a\u0004\b}\u0010gR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020O0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010bR\u001e\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020O0c8\u0006¢\u0006\r\n\u0004\b\u007f\u0010e\u001a\u0005\b\u0080\u0001\u0010gR%\u0010\u0082\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u00050_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010bR)\u0010\u0083\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u00050c8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010e\u001a\u0005\b\u0084\u0001\u0010gR%\u0010\u0085\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u00050_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010bR)\u0010\u0086\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u00050c8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010e\u001a\u0005\b\u0087\u0001\u0010gR\u001e\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010bR\"\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020c8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010e\u001a\u0005\b\u008a\u0001\u0010gR\u001f\u0010\u008c\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008b\u00010_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010bR#\u0010\u008d\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008b\u00010c8\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010e\u001a\u0005\b\u008e\u0001\u0010gR\u001c\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010bR\u0018\u0010\u0090\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u00108R\u0019\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190T8F¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010XR\u0019\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190T8F¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010XR\u001f\u0010\u0096\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050T8F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010XR\u0019\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020O0T8F¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010XR\u0019\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020Q0T8F¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010X¨\u0006\u009c\u0001"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2;", "Landroidx/lifecycle/r1;", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "checkoutVoucherList", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "commerceResourceManager", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", "Lkotlinx/coroutines/l0;", "dispatcher", "code", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, C4Constants.LogDomain.DEFAULT, "invalidateVoucherList", "(Lkotlinx/coroutines/l0;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showDuplicateVoucherPopUp", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showVoucherIsNotEligiblePopUp", "voucherId", "removeVoucher", "(Ljava/lang/String;)V", C4Constants.LogDomain.DEFAULT, "exception", "handleSystemError", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MethodChannelParams.ID, "onVoucherItemOfferSelected", "onClickRemove", "onClickClose", "()V", "onClickConfirm", "onClickApplyMembershipOffer", "onClickAddVoucher", "onClickErrorRetry", "onClickToggleAllVoucher", "onScannedVoucher", "(Ljava/lang/String;Z)V", "onLoginSuccess", "isConfirmed", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherPopUpType;", "popupType", "onPopUpResult", "(ZLcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherPopUpType;)V", "Ljava/lang/String;", "getListingId", "()Ljava/lang/String;", "getEntryPoint", "Ljava/util/List;", "getCheckoutVoucherList", "()Ljava/util/List;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "Lqm/n;", C4Constants.LogDomain.DEFAULT, "currentVoucherEntityList", "Lkn0/g;", "_routeToVoucherScanScreenEvent", "Lkn0/g;", "_routeToApplyMembershipEvent", "_confirmVoucherEvent", C4Constants.LogDomain.DEFAULT, "_confirmVoucherRemovedCount", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;", "_showPopUpDialogEvent", "_routeToLoginEvent", "Lln0/i;", "routeToLoginEvent", "Lln0/i;", "getRouteToLoginEvent", "()Lln0/i;", "_popBackEvent", "popBackEvent", "getPopBackEvent", "_routeToMaintenanceEvent", "routeToMaintenanceEvent", "getRouteToMaintenanceEvent", "Lln0/d0;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "_loadingState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "loadingState", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "_emptyViewState", "emptyViewState", "getEmptyViewState", "_toolbarTitle", "toolbarTitle", "getToolbarTitle", "_title", "title", "getTitle", "_subtitle", "subtitle", "getSubtitle", "_emptyVoucher", "emptyVoucher", "getEmptyVoucher", "_addVoucherButton", "addVoucherButton", "getAddVoucherButton", "_toggleOnAllVoucherLabel", "toggleOnAllVoucherLabel", "getToggleOnAllVoucherLabel", "_toggleOnAllVoucherCheckboxRes", "toggleOnAllVoucherCheckboxRes", "getToggleOnAllVoucherCheckboxRes", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "_voucherDisplayList", "voucherDisplayList", "getVoucherDisplayList", "_previousVoucherDisplayList", "previousVoucherDisplayList", "getPreviousVoucherDisplayList", "_confirmButton", "confirmButton", "getConfirmButton", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerDisplayModel;", "_discountBannerDisplayModel", "discountBannerDisplayModel", "getDiscountBannerDisplayModel", "_isToggleOnAllVoucher", "currentCode", "getRouteToVoucherScanScreenEvent", "routeToVoucherScanScreenEvent", "getRouteToApplyMembershipEvent", "routeToApplyMembershipEvent", "getConfirmVoucherEvent", "confirmVoucherEvent", "getConfirmVoucherRemovedCount", "confirmVoucherRemovedCount", "getShowPopUpDialogEvent", "showPopUpDialogEvent", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class VoucherViewModelV2 extends androidx.lifecycle.r1 {
    public static final String BUNDLE_KEY_IS_ROUTE_TO_APPLY_MEMBERSHIP = "BUNDLE_KEY_IS_ROUTE_TO_APPLY_MEMBERSHIP";
    private static final int MAX_VOUCHER = 5;
    public static final String REQUEST_KEY_VOUCHER_FRAGMENT = "REQUEST_KEY_VOUCHER_FRAGMENT";
    public static final String REQUEST_KEY_VOUCHER_POP_UP = "REQUEST_KEY_VOUCHER_POP_UP";
    public static final String REQUEST_KEY_VOUCHER_SCAN = "REQUEST_KEY_VOUCHER_SCAN";
    public static final String VOUCHER_REGEX = "^\\d{19}$";
    private final ln0.d0<String> _addVoucherButton;
    private final ln0.d0<String> _confirmButton;
    private final kn0.g<List<VoucherEntity>> _confirmVoucherEvent;
    private final kn0.g<Integer> _confirmVoucherRemovedCount;
    private final ln0.d0<DiscountBannerDisplayModel> _discountBannerDisplayModel;
    private final ln0.d0<EmptyStatus> _emptyViewState;
    private final ln0.d0<String> _emptyVoucher;
    private final ln0.d0<Boolean> _isToggleOnAllVoucher;
    private final ln0.d0<LoadingState> _loadingState;
    private final kn0.g<Unit> _popBackEvent;
    private final ln0.d0<List<DiscountItemDisplayModel>> _previousVoucherDisplayList;
    private final kn0.g<Unit> _routeToApplyMembershipEvent;
    private final kn0.g<Unit> _routeToLoginEvent;
    private final kn0.g<String> _routeToMaintenanceEvent;
    private final kn0.g<Unit> _routeToVoucherScanScreenEvent;
    private final kn0.g<GenericPopUpDialogDisplayModel> _showPopUpDialogEvent;
    private final ln0.d0<String> _subtitle;
    private final ln0.d0<String> _title;
    private final ln0.d0<Integer> _toggleOnAllVoucherCheckboxRes;
    private final ln0.d0<String> _toggleOnAllVoucherLabel;
    private final ln0.d0<String> _toolbarTitle;
    private final ln0.d0<List<DiscountItemDisplayModel>> _voucherDisplayList;
    private final StateFlow<String> addVoucherButton;
    private final AnalyticsTracker analyticsTracker;
    private final List<VoucherEntity> checkoutVoucherList;
    private final HKDLCommerceResourceManager commerceResourceManager;
    private final HKDLCommonResourceManager commonResourceManager;
    private final StateFlow<String> confirmButton;
    private final qm.n crashHelper;
    private String currentCode;
    private List<VoucherEntity> currentVoucherEntityList;
    private final StateFlow<DiscountBannerDisplayModel> discountBannerDisplayModel;
    private final StateFlow<EmptyStatus> emptyViewState;
    private final StateFlow<String> emptyVoucher;
    private final String entryPoint;
    private final String listingId;
    private final StateFlow<LoadingState> loadingState;
    private final MaintenanceUseCase maintenanceUseCase;
    private final ln0.i<Unit> popBackEvent;
    private final StateFlow<List<DiscountItemDisplayModel>> previousVoucherDisplayList;
    private final ln0.i<Unit> routeToLoginEvent;
    private final ln0.i<String> routeToMaintenanceEvent;
    private final StateFlow<String> subtitle;
    private final StateFlow<String> title;
    private final StateFlow<Integer> toggleOnAllVoucherCheckboxRes;
    private final StateFlow<String> toggleOnAllVoucherLabel;
    private final StateFlow<String> toolbarTitle;
    private final StateFlow<List<DiscountItemDisplayModel>> voucherDisplayList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1", f = "VoucherViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$1", f = "VoucherViewModelV2.kt", i = {}, l = {214}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00811 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ VoucherViewModelV2 this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$1$1", f = "VoucherViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00821 extends SuspendLambda implements Function2<List<? extends DiscountItemDisplayModel>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ VoucherViewModelV2 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00821(VoucherViewModelV2 voucherViewModelV2, Continuation<? super C00821> continuation) {
                    super(2, continuation);
                    this.this$0 = voucherViewModelV2;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00821 c00821 = new C00821(this.this$0, continuation);
                    c00821.L$0 = obj;
                    return c00821;
                }

                public final Object invokeSuspend(Object obj) {
                    List<DiscountItemDisplayModel> list = (List) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    int size = list != null ? list.size() : 0;
                    String strLocalize = null;
                    this.this$0._emptyVoucher.setValue(size < 1 ? this.this$0.commerceResourceManager.getTranslationUseCase().localize("page_detail.description.no_voucher.text") : null);
                    this.this$0._addVoucherButton.setValue(size < 5 ? this.this$0.commerceResourceManager.getTranslationUseCase().localize("page_detail.cta.add_voucher.text") : null);
                    this.this$0._title.setValue(size + this.this$0.commerceResourceManager.getTranslationUseCase().localize("page_header.title.imported_of.text") + "5" + this.this$0.commerceResourceManager.getTranslationUseCase().localize("page_header.title.imported.text"));
                    ln0.d0 d0Var = this.this$0._toggleOnAllVoucherLabel;
                    if (list != null && (!list.isEmpty())) {
                        strLocalize = this.this$0.commerceResourceManager.getTranslationUseCase().localize("page_detail.label.select_all_voucher.text");
                    }
                    d0Var.setValue(strLocalize);
                    this.this$0._toggleOnAllVoucherCheckboxRes.setValue(Boxing.boxInt(this.this$0.commerceResourceManager.getDiscountUseCase().getToggleAllCheckboxRes(list)));
                    this.this$0._confirmButton.setValue(this.this$0.commerceResourceManager.getVoucherUseCase().getConfirmLabel(this.this$0.getCheckoutVoucherList(), this.this$0.currentVoucherEntityList));
                    return Unit.INSTANCE;
                }

                public final Object invoke(List<DiscountItemDisplayModel> list, Continuation<? super Unit> continuation) {
                    return create(list, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00811(VoucherViewModelV2 voucherViewModelV2, Continuation<? super C00811> continuation) {
                super(2, continuation);
                this.this$0 = voucherViewModelV2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00811(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.d0 d0Var = this.this$0._voucherDisplayList;
                    C00821 c00821 = new C00821(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(d0Var, c00821, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2", f = "VoucherViewModelV2.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModelV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$1$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,574:1\n17#2:575\n19#2:579\n46#3:576\n51#3:578\n105#4:577\n*S KotlinDebug\n*F\n+ 1 VoucherViewModelV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$1$2\n*L\n256#1:575\n256#1:579\n256#1:576\n256#1:578\n256#1:577\n*E\n"})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ VoucherViewModelV2 this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2$2, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2$2", f = "VoucherViewModelV2.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00832 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ VoucherViewModelV2 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00832(VoucherViewModelV2 voucherViewModelV2, Continuation<? super C00832> continuation) {
                    super(2, continuation);
                    this.this$0 = voucherViewModelV2;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00832(this.this$0, continuation);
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
            AnonymousClass2(VoucherViewModelV2 voucherViewModelV2, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = voucherViewModelV2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final StateFlow<Boolean> stateFlowIsCommerceMaintenance = this.this$0.maintenanceUseCase.isCommerceMaintenance();
                    ln0.i<Boolean> iVar = new ln0.i<Boolean>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2$invokeSuspend$$inlined$filter$1

                        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 VoucherViewModelV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$1$2\n*L\n1#1,49:1\n18#2:50\n19#2:52\n256#3:51\n*E\n"})
                        public static final class AnonymousClass2<T> implements ln0.j {
                            final /* synthetic */ ln0.j $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$1$2$invokeSuspend$$inlined$filter$1$2", f = "VoucherViewModelV2.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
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
                    C00832 c00832 = new C00832(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(iVar, c00832, this) == coroutine_suspended) {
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
            AnonymousClass1 anonymousClass1 = VoucherViewModelV2.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(VoucherViewModelV2.this.getEntryPoint(), VoucherFragmentV2.BUNDLE_VALUE_ENTRY_POINT_CHECKOUT)) {
                VoucherViewModelV2.this.currentVoucherEntityList.addAll(VoucherViewModelV2.this.getCheckoutVoucherList());
                List voucherListDisplayModel$default = VoucherUseCase.getVoucherListDisplayModel$default(VoucherViewModelV2.this.commerceResourceManager.getVoucherUseCase(), Boxing.boxBoolean(true), VoucherViewModelV2.this.currentVoucherEntityList, null, 4, null);
                VoucherViewModelV2.this._voucherDisplayList.setValue(voucherListDisplayModel$default);
                VoucherViewModelV2.this._previousVoucherDisplayList.setValue(voucherListDisplayModel$default);
            }
            VoucherViewModelV2.this._toolbarTitle.setValue(VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("page_header.title.use_voucher.text"));
            VoucherViewModelV2.this._confirmButton.setValue(VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("cta.lable.btn_confirm.text"));
            VoucherViewModelV2.this._addVoucherButton.setValue(VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("page_detail.cta.add_voucher.text"));
            VoucherViewModelV2.this._subtitle.setValue(VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("page_detail.description.voucher_selection.text"));
            VoucherViewModelV2.this._discountBannerDisplayModel.setValue(new DiscountBannerDisplayModel(VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("page_detail.title.change_to_membership.text"), VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("page_detail.cta.change_to_membership.text"), 0, new DiscountBannerAccessibility(AutomationID.VOUCHER_BTN_SUBMIT.getValue(), AutomationID.VOUCHER_TEXT_CHANGE_TO_MEMBERSHIP_OFFER.getValue(), AutomationID.VOUCHER_BTN_CHANGE_TO_MEMBERSHIP_OFFER.getValue()), 4, null));
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00811(VoucherViewModelV2.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(VoucherViewModelV2.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "checkoutVoucherList", "Landroidx/lifecycle/u1$c;", "createFactory", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Landroidx/lifecycle/u1$c;", VoucherViewModelV2.REQUEST_KEY_VOUCHER_FRAGMENT, "Ljava/lang/String;", VoucherViewModelV2.BUNDLE_KEY_IS_ROUTE_TO_APPLY_MEMBERSHIP, VoucherViewModelV2.REQUEST_KEY_VOUCHER_SCAN, VoucherViewModelV2.REQUEST_KEY_VOUCHER_POP_UP, "VOUCHER_REGEX", C4Constants.LogDomain.DEFAULT, "MAX_VOUCHER", "I", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nVoucherViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModelV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$Companion\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,574:1\n32#2:575\n69#2,2:576\n*S KotlinDebug\n*F\n+ 1 VoucherViewModelV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$Companion\n*L\n62#1:575\n63#1:576,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VoucherViewModelV2 createFactory$lambda$0$0(String str, String str2, List list, t5.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
            Object objA = aVar.a(androidx.lifecycle.u1.a.e);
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
            MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext2).getHKDLCoreComponent().manager().getMaintenanceUseCase();
            AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
            qm.n nVarA = aVarS.a();
            Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
            return new VoucherViewModelV2(str, str2, list, commonResourceManager, commerceResourceManager, maintenanceUseCase, analyticsTracker, nVarA);
        }

        public final androidx.lifecycle.u1.c createFactory(final String listingId, final String entryPoint, final List<VoucherEntity> checkoutVoucherList) {
            Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
            Intrinsics.checkNotNullParameter(entryPoint, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
            Intrinsics.checkNotNullParameter(checkoutVoucherList, "checkoutVoucherList");
            t5.c cVar = new t5.c();
            cVar.a(Reflection.getOrCreateKotlinClass(VoucherViewModelV2.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.e2
                public final Object invoke(Object obj) {
                    return VoucherViewModelV2.Companion.createFactory$lambda$0$0(listingId, entryPoint, checkoutVoucherList, (t5.a) obj);
                }
            });
            return cVar.b();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$invalidateVoucherList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$invalidateVoucherList$2", f = "VoucherViewModelV2.kt", i = {1, 1}, l = {489, 495}, m = "invokeSuspend", n = {"scannedVoucher", "isScannedVoucherEligible"}, s = {"L$0", "Z$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ boolean $isManual;
        Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$code = str;
            this.$isManual = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new AnonymousClass2(this.$code, this.$isManual, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
        
            if (r3.showVoucherIsNotEligiblePopUp(r7) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws SessionExpiredError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                AnalyticsActionHelper.INSTANCE.trackActionOnVoucherScan(VoucherViewModelV2.this.getAnalyticsTracker(), Boxing.boxBoolean(this.$isManual), false);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            VoucherUseCase voucherUseCase = VoucherViewModelV2.this.commerceResourceManager.getVoucherUseCase();
            String str = this.$code;
            String listingId = VoucherViewModelV2.this.getListingId();
            this.label = 1;
            obj = voucherUseCase.retrieveVoucherList(str, listingId, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            List<VoucherEntity> list = (List) obj;
            boolean zIsEligibleVoucher = VoucherViewModelV2.this.commerceResourceManager.getVoucherUseCase().isEligibleVoucher(list);
            if (zIsEligibleVoucher) {
                AnalyticsActionHelper.INSTANCE.trackActionOnVoucherScan(VoucherViewModelV2.this.getAnalyticsTracker(), Boxing.boxBoolean(this.$isManual), true);
                VoucherViewModelV2.this.currentVoucherEntityList.addAll(list);
                VoucherViewModelV2.this._voucherDisplayList.setValue(VoucherUseCase.getVoucherListDisplayModel$default(VoucherViewModelV2.this.commerceResourceManager.getVoucherUseCase(), null, VoucherViewModelV2.this.currentVoucherEntityList, (List) VoucherViewModelV2.this._voucherDisplayList.getValue(), 1, null));
                return Unit.INSTANCE;
            }
            VoucherViewModelV2 voucherViewModelV2 = VoucherViewModelV2.this;
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.Z$0 = zIsEligibleVoucher;
            this.label = 2;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickAddVoucher$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickAddVoucher$1", f = "VoucherViewModelV2.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02961 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02961(Continuation<? super C02961> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new C02961(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = VoucherViewModelV2.this._routeToVoucherScanScreenEvent;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (gVar.o(unit, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickApplyMembershipOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickApplyMembershipOffer$1", f = "VoucherViewModelV2.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02971 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02971(Continuation<? super C02971> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new C02971(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = VoucherViewModelV2.this._showPopUpDialogEvent;
                GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel = new GenericPopUpDialogDisplayModel(VoucherPopUpType.ChangeToMembershipOffer.INSTANCE, VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.title.change_to_membership.text"), CollectionsKt.listOf(VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.description.change_to_membership.text")), null, VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.confirm.text"), VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.cancel.text"), AutomationID.SWITCH_TO_MEMBER_BENEFITS_TITLE.getValue(), AutomationID.SWITCH_TO_MEMBER_BENEFITS_DESCRIPTION.getValue(), null, AutomationID.SWITCH_TO_MEMBER_BENEFITS_CONFIRM_BTN.getValue(), AutomationID.SWITCH_TO_MEMBER_BENEFITS_CANCEL_BTN.getValue(), 0, 2312, null);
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickClose$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickClose$1", f = "VoucherViewModelV2.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02981 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02981(Continuation<? super C02981> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new C02981(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = VoucherViewModelV2.this._showPopUpDialogEvent;
                GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel = new GenericPopUpDialogDisplayModel(VoucherPopUpType.PopBack.INSTANCE, VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.title.discard_voucher_changes.text"), CollectionsKt.listOf(VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.description.discard_voucher_changes.text")), VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.cancel.text"), VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.confirm.text"), null, AutomationID.DISCARD_CHANGES_TITLE.getValue(), AutomationID.DISCARD_CHANGES_DESCRIPTION.getValue(), AutomationID.DISCARD_CHANGES_CANCEL_BTN.getValue(), AutomationID.DISCARD_CHANGES_CONFIRM_BTN.getValue(), null, 0, 3104, null);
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickConfirm$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickConfirm$1", f = "VoucherViewModelV2.kt", i = {}, l = {311, 320}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02991 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02991(Continuation<? super C02991> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new C02991(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
        
            if (r7.o(r1, r6) == r0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            kn0.g gVar = VoucherViewModelV2.this._confirmVoucherEvent;
            VoucherUseCase voucherUseCase = VoucherViewModelV2.this.commerceResourceManager.getVoucherUseCase();
            List<VoucherEntity> list = VoucherViewModelV2.this.currentVoucherEntityList;
            List<DiscountItemDisplayModel> listEmptyList = (List) VoucherViewModelV2.this._voucherDisplayList.getValue();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<VoucherEntity> confirmedVoucherEntity = voucherUseCase.getConfirmedVoucherEntity(list, listEmptyList);
            this.label = 1;
            if (gVar.o(confirmedVoucherEntity, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            kn0.g gVar2 = VoucherViewModelV2.this._confirmVoucherRemovedCount;
            VoucherUseCase voucherUseCase2 = VoucherViewModelV2.this.commerceResourceManager.getVoucherUseCase();
            List<DiscountItemDisplayModel> listEmptyList2 = (List) VoucherViewModelV2.this._previousVoucherDisplayList.getValue();
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List<DiscountItemDisplayModel> listEmptyList3 = (List) VoucherViewModelV2.this._voucherDisplayList.getValue();
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            Integer numBoxInt = Boxing.boxInt(voucherUseCase2.getRemovedDiscountEntityCount(listEmptyList2, listEmptyList3));
            this.label = 2;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickErrorRetry$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickErrorRetry$1", f = "VoucherViewModelV2.kt", i = {0, 0, 0, 1, 1, 1}, l = {359, 367}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-VoucherViewModelV2$onClickErrorRetry$1$1", "$this$launch", "it", "$i$a$-onFailure-VoucherViewModelV2$onClickErrorRetry$1$3"}, s = {"L$0", "L$1", "I$0", "L$0", "L$2", "I$0"}, v = 1)
    static final class C03001 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C03001(Continuation<? super C03001> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03001 c03001 = VoucherViewModelV2.this.new C03001(continuation);
            c03001.L$0 = obj;
            return c03001;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00e4, code lost:
        
            if (r13.handleSystemError(r0, r9) == r2) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C03001 c03001;
            Throwable th;
            Object obj2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    try {
                        ResultKt.throwOnFailure(obj);
                        c03001 = this;
                    } catch (Throwable th2) {
                        th = th2;
                        c03001 = this;
                        Result.Companion companion = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            VoucherViewModelV2 voucherViewModelV2 = VoucherViewModelV2.this;
            try {
                Result.Companion companion2 = Result.Companion;
                voucherViewModelV2._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                String str = voucherViewModelV2.currentCode;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.I$0 = 0;
                this.label = 1;
                c03001 = this;
                try {
                    if (VoucherViewModelV2.invalidateVoucherList$default(voucherViewModelV2, null, str, false, c03001, 5, null) == coroutine_suspended) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
                c03001 = this;
                th = th;
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return coroutine_suspended;
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            VoucherViewModelV2 voucherViewModelV3 = VoucherViewModelV2.this;
            if (Result.isSuccess-impl(obj2)) {
                voucherViewModelV3._loadingState.setValue(LoadingState.Completed.INSTANCE);
                voucherViewModelV3._emptyViewState.setValue((Object) null);
                voucherViewModelV3.currentCode = C4Constants.LogDomain.DEFAULT;
            }
            VoucherViewModelV2 voucherViewModelV4 = VoucherViewModelV2.this;
            Throwable th5 = Result.exceptionOrNull-impl(obj2);
            if (th5 != null) {
                voucherViewModelV4._loadingState.setValue(LoadingState.Completed.INSTANCE);
                voucherViewModelV4.crashHelper.recordHandledException(new Exception("onClick Error retry =" + th5.getLocalizedMessage()));
                c03001.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                c03001.L$1 = obj2;
                c03001.L$2 = SpillingKt.nullOutSpilledVariable(th5);
                c03001.I$0 = 0;
                c03001.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickRemove$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickRemove$1", f = "VoucherViewModelV2.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03011 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $voucherId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03011(String str, Continuation<? super C03011> continuation) {
            super(2, continuation);
            this.$voucherId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new C03011(this.$voucherId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = VoucherViewModelV2.this._showPopUpDialogEvent;
                GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel = new GenericPopUpDialogDisplayModel(new VoucherPopUpType.RemoveVoucher(this.$voucherId), VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.title.remove_voucher.text"), CollectionsKt.emptyList(), VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.cancel.text"), VoucherViewModelV2.this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.confirm.text"), null, null, null, null, null, null, 0, 4064, null);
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickToggleAllVoucher$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onClickToggleAllVoucher$1", f = "VoucherViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nVoucherViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModelV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$onClickToggleAllVoucher$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,574:1\n1563#2:575\n1634#2,2:576\n1563#2:578\n1634#2,3:579\n1636#2:582\n*S KotlinDebug\n*F\n+ 1 VoucherViewModelV2.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2$onClickToggleAllVoucher$1\n*L\n376#1:575\n376#1:576,2\n377#1:578\n377#1:579,3\n376#1:582\n*E\n"})
    static final class C03021 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C03021(Continuation<? super C03021> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new C03021(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) VoucherViewModelV2.this._voucherDisplayList.getValue();
            if (list == null) {
                return Unit.INSTANCE;
            }
            VoucherViewModelV2.this._isToggleOnAllVoucher.setValue(Boxing.boxBoolean(!((Boolean) VoucherViewModelV2.this._isToggleOnAllVoucher.getValue()).booleanValue()));
            ln0.d0 d0Var = VoucherViewModelV2.this._voucherDisplayList;
            List<DiscountItemDisplayModel> list2 = list;
            VoucherViewModelV2 voucherViewModelV2 = VoucherViewModelV2.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (DiscountItemDisplayModel discountItemDisplayModel : list2) {
                List<DiscountOfferDisplayModel> offerDisplayList = discountItemDisplayModel.getOfferDisplayList();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(offerDisplayList, 10));
                Iterator<T> it = offerDisplayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(DiscountOfferDisplayModel.copy$default((DiscountOfferDisplayModel) it.next(), null, null, null, null, ((Boolean) voucherViewModelV2._isToggleOnAllVoucher.getValue()).booleanValue(), false, 0, 0, null, 495, null));
                }
                arrayList.add(DiscountItemDisplayModel.copy$default(discountItemDisplayModel, null, null, null, null, null, null, null, arrayList2, null, 383, null));
            }
            d0Var.setValue(arrayList);
            ln0.d0 d0Var2 = VoucherViewModelV2.this._toggleOnAllVoucherCheckboxRes;
            DiscountUseCase discountUseCase = VoucherViewModelV2.this.commerceResourceManager.getDiscountUseCase();
            List<DiscountItemDisplayModel> listEmptyList = (List) VoucherViewModelV2.this._voucherDisplayList.getValue();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            d0Var2.setValue(Boxing.boxInt(discountUseCase.getToggleAllCheckboxRes(listEmptyList)));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onLoginSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onLoginSuccess$1", f = "VoucherViewModelV2.kt", i = {0, 0, 0, 1, 1, 1}, l = {C4Constants.HttpError.IM_A_TEAPOT, 426}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-VoucherViewModelV2$onLoginSuccess$1$1", "$this$launch", "it", "$i$a$-onFailure-VoucherViewModelV2$onLoginSuccess$1$3"}, s = {"L$0", "L$1", "I$0", "L$0", "L$2", "I$0"}, v = 1)
    static final class C03031 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C03031(Continuation<? super C03031> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03031 c03031 = VoucherViewModelV2.this.new C03031(continuation);
            c03031.L$0 = obj;
            return c03031;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00e4, code lost:
        
            if (r13.handleSystemError(r0, r9) == r2) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C03031 c03031;
            Throwable th;
            Object obj2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    try {
                        ResultKt.throwOnFailure(obj);
                        c03031 = this;
                    } catch (Throwable th2) {
                        th = th2;
                        c03031 = this;
                        Result.Companion companion = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            VoucherViewModelV2 voucherViewModelV2 = VoucherViewModelV2.this;
            try {
                Result.Companion companion2 = Result.Companion;
                voucherViewModelV2._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                String str = voucherViewModelV2.currentCode;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.I$0 = 0;
                this.label = 1;
                c03031 = this;
                try {
                    if (VoucherViewModelV2.invalidateVoucherList$default(voucherViewModelV2, null, str, false, c03031, 5, null) == coroutine_suspended) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
                c03031 = this;
                th = th;
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return coroutine_suspended;
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            VoucherViewModelV2 voucherViewModelV3 = VoucherViewModelV2.this;
            if (Result.isSuccess-impl(obj2)) {
                voucherViewModelV3._loadingState.setValue(LoadingState.Completed.INSTANCE);
                voucherViewModelV3._emptyViewState.setValue((Object) null);
                voucherViewModelV3.currentCode = C4Constants.LogDomain.DEFAULT;
            }
            VoucherViewModelV2 voucherViewModelV4 = VoucherViewModelV2.this;
            Throwable th5 = Result.exceptionOrNull-impl(obj2);
            if (th5 != null) {
                voucherViewModelV4._loadingState.setValue(LoadingState.Completed.INSTANCE);
                voucherViewModelV4.crashHelper.recordHandledException(new Exception("onLoginSuccess error=" + th5.getLocalizedMessage()));
                c03031.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                c03031.L$1 = obj2;
                c03031.L$2 = SpillingKt.nullOutSpilledVariable(th5);
                c03031.I$0 = 0;
                c03031.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onPopUpResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onPopUpResult$1", f = "VoucherViewModelV2.kt", i = {}, l = {441, 449, 455, 471}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03041 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isConfirmed;
        final /* synthetic */ VoucherPopUpType $popupType;
        int label;
        final /* synthetic */ VoucherViewModelV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03041(VoucherPopUpType voucherPopUpType, boolean z, VoucherViewModelV2 voucherViewModelV2, Continuation<? super C03041> continuation) {
            super(2, continuation);
            this.$popupType = voucherPopUpType;
            this.$isConfirmed = z;
            this.this$0 = voucherViewModelV2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03041(this.$popupType, this.$isConfirmed, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        
            if (r7.o(r1, r6) == r0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
        
            if (r7.o(r1, r6) == r0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
        
            if (r7.o(r1, r6) == r0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00af, code lost:
        
            if (r7.o(r1, r6) == r0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VoucherPopUpType voucherPopUpType = this.$popupType;
                if (Intrinsics.areEqual(voucherPopUpType, VoucherPopUpType.DuplicatedVoucher.INSTANCE)) {
                    if (!this.$isConfirmed) {
                        kn0.g gVar = this.this$0._routeToVoucherScanScreenEvent;
                        Unit unit = Unit.INSTANCE;
                        this.label = 1;
                    }
                } else if (Intrinsics.areEqual(voucherPopUpType, VoucherPopUpType.NotEligible.INSTANCE)) {
                    if (!this.$isConfirmed) {
                        kn0.g gVar2 = this.this$0._routeToVoucherScanScreenEvent;
                        Unit unit2 = Unit.INSTANCE;
                        this.label = 2;
                    }
                } else if (Intrinsics.areEqual(voucherPopUpType, VoucherPopUpType.PopBack.INSTANCE)) {
                    if (this.$isConfirmed) {
                        kn0.g gVar3 = this.this$0._popBackEvent;
                        Unit unit3 = Unit.INSTANCE;
                        this.label = 3;
                    }
                } else if (voucherPopUpType instanceof VoucherPopUpType.RemoveVoucher) {
                    if (this.$isConfirmed) {
                        this.this$0.removeVoucher(((VoucherPopUpType.RemoveVoucher) this.$popupType).getId());
                    }
                } else {
                    if (!Intrinsics.areEqual(voucherPopUpType, VoucherPopUpType.ChangeToMembershipOffer.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (this.$isConfirmed) {
                        kn0.g gVar4 = this.this$0._routeToApplyMembershipEvent;
                        Unit unit4 = Unit.INSTANCE;
                        this.label = 4;
                    }
                }
            } else {
                if (i != 1 && i != 2 && i != 3 && i != 4) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onScannedVoucher$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onScannedVoucher$1", f = "VoucherViewModelV2.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {397, 402, C4Constants.HttpError.CONFLICT}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-VoucherViewModelV2$onScannedVoucher$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-VoucherViewModelV2$onScannedVoucher$1$1", "$this$launch", "it", "$i$a$-onFailure-VoucherViewModelV2$onScannedVoucher$1$3"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$2", "I$0"}, v = 1)
    static final class C03051 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ boolean $isManual;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03051(String str, boolean z, Continuation<? super C03051> continuation) {
            super(2, continuation);
            this.$code = str;
            this.$isManual = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03051 c03051 = VoucherViewModelV2.this.new C03051(this.$code, this.$isManual, continuation);
            c03051.L$0 = obj;
            return c03051;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        
            if (r5.showDuplicateVoucherPopUp(r12) == r2) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0115, code lost:
        
            if (r13.handleSystemError(r0, r9) == r2) goto L42;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:40:0x00d5, please report this as an issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            C03051 c03051;
            Object obj2;
            VoucherViewModelV2 voucherViewModelV2;
            VoucherViewModelV2 voucherViewModelV3;
            Throwable th2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1 || i == 2) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                VoucherViewModelV2 voucherViewModelV4 = VoucherViewModelV2.this;
                String str = this.$code;
                boolean z = this.$isManual;
                try {
                    Result.Companion companion = Result.Companion;
                    voucherViewModelV4.currentCode = str;
                    if (voucherViewModelV4.commerceResourceManager.getVoucherUseCase().isDuplicateVoucher(str, voucherViewModelV4.currentVoucherEntityList)) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.I$0 = 0;
                        this.label = 1;
                    } else {
                        voucherViewModelV4._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.I$0 = 0;
                        this.label = 2;
                        c03051 = this;
                        try {
                            if (VoucherViewModelV2.invalidateVoucherList$default(voucherViewModelV4, null, str, z, c03051, 1, null) != coroutine_suspended) {
                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                voucherViewModelV2 = VoucherViewModelV2.this;
                                if (Result.isSuccess-impl(obj2)) {
                                    voucherViewModelV2._loadingState.setValue(LoadingState.Completed.INSTANCE);
                                    voucherViewModelV2._emptyViewState.setValue((Object) null);
                                }
                                voucherViewModelV3 = VoucherViewModelV2.this;
                                th2 = Result.exceptionOrNull-impl(obj2);
                                if (th2 != null) {
                                    voucherViewModelV3._loadingState.setValue(LoadingState.Completed.INSTANCE);
                                    voucherViewModelV3.crashHelper.recordHandledException(new Exception("onScannedVoucher error=" + th2.getLocalizedMessage()));
                                    c03051.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    c03051.L$1 = obj2;
                                    c03051.L$2 = SpillingKt.nullOutSpilledVariable(th2);
                                    c03051.I$0 = 0;
                                    c03051.label = 3;
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c03051 = this;
                    th = th;
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                return coroutine_suspended;
                c03051 = this;
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th5) {
                th = th5;
                c03051 = this;
            }
            voucherViewModelV2 = VoucherViewModelV2.this;
            if (Result.isSuccess-impl(obj2)) {
                voucherViewModelV2._loadingState.setValue(LoadingState.Completed.INSTANCE);
                voucherViewModelV2._emptyViewState.setValue((Object) null);
            }
            voucherViewModelV3 = VoucherViewModelV2.this;
            th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                voucherViewModelV3._loadingState.setValue(LoadingState.Completed.INSTANCE);
                voucherViewModelV3.crashHelper.recordHandledException(new Exception("onScannedVoucher error=" + th2.getLocalizedMessage()));
                c03051.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                c03051.L$1 = obj2;
                c03051.L$2 = SpillingKt.nullOutSpilledVariable(th2);
                c03051.I$0 = 0;
                c03051.label = 3;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onVoucherItemOfferSelected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModelV2$onVoucherItemOfferSelected$1", f = "VoucherViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03061 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03061(String str, Continuation<? super C03061> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModelV2.this.new C03061(this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<DiscountItemDisplayModel> list = (List) VoucherViewModelV2.this._voucherDisplayList.getValue();
            if (list == null) {
                return Unit.INSTANCE;
            }
            VoucherViewModelV2.this._voucherDisplayList.setValue(VoucherViewModelV2.this.commerceResourceManager.getVoucherUseCase().getSelectedVoucherDisplayList(list, this.$id));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VoucherViewModelV2(String str, String str2, List<VoucherEntity> list, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, MaintenanceUseCase maintenanceUseCase, AnalyticsTracker analyticsTracker, qm.n nVar) {
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(str2, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        Intrinsics.checkNotNullParameter(list, "checkoutVoucherList");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "commerceResourceManager");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.listingId = str;
        this.entryPoint = str2;
        this.checkoutVoucherList = list;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.commerceResourceManager = hKDLCommerceResourceManager;
        this.maintenanceUseCase = maintenanceUseCase;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        this.currentVoucherEntityList = new ArrayList();
        this._routeToVoucherScanScreenEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToApplyMembershipEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._confirmVoucherEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._confirmVoucherRemovedCount = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._showPopUpDialogEvent = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        kn0.g<Unit> gVarB = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToLoginEvent = gVarB;
        this.routeToLoginEvent = ln0.k.W(gVarB);
        kn0.g<Unit> gVarB2 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._popBackEvent = gVarB2;
        this.popBackEvent = ln0.k.W(gVarB2);
        kn0.g<String> gVarB3 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToMaintenanceEvent = gVarB3;
        this.routeToMaintenanceEvent = ln0.k.W(gVarB3);
        ln0.d0<LoadingState> d0VarA = ln0.s0.a(LoadingState.Completed.INSTANCE);
        this._loadingState = d0VarA;
        this.loadingState = d0VarA;
        ln0.d0<EmptyStatus> d0VarA2 = ln0.s0.a((Object) null);
        this._emptyViewState = d0VarA2;
        this.emptyViewState = d0VarA2;
        ln0.d0<String> d0VarA3 = ln0.s0.a(C4Constants.LogDomain.DEFAULT);
        this._toolbarTitle = d0VarA3;
        this.toolbarTitle = d0VarA3;
        ln0.d0<String> d0VarA4 = ln0.s0.a((Object) null);
        this._title = d0VarA4;
        this.title = d0VarA4;
        ln0.d0<String> d0VarA5 = ln0.s0.a((Object) null);
        this._subtitle = d0VarA5;
        this.subtitle = d0VarA5;
        ln0.d0<String> d0VarA6 = ln0.s0.a((Object) null);
        this._emptyVoucher = d0VarA6;
        this.emptyVoucher = d0VarA6;
        ln0.d0<String> d0VarA7 = ln0.s0.a((Object) null);
        this._addVoucherButton = d0VarA7;
        this.addVoucherButton = d0VarA7;
        ln0.d0<String> d0VarA8 = ln0.s0.a((Object) null);
        this._toggleOnAllVoucherLabel = d0VarA8;
        this.toggleOnAllVoucherLabel = d0VarA8;
        ln0.d0<Integer> d0VarA9 = ln0.s0.a(Integer.valueOf(R.drawable.icon_checkbox_unselected));
        this._toggleOnAllVoucherCheckboxRes = d0VarA9;
        this.toggleOnAllVoucherCheckboxRes = d0VarA9;
        ln0.d0<List<DiscountItemDisplayModel>> d0VarA10 = ln0.s0.a((Object) null);
        this._voucherDisplayList = d0VarA10;
        this.voucherDisplayList = d0VarA10;
        ln0.d0<List<DiscountItemDisplayModel>> d0VarA11 = ln0.s0.a((Object) null);
        this._previousVoucherDisplayList = d0VarA11;
        this.previousVoucherDisplayList = d0VarA11;
        ln0.d0<String> d0VarA12 = ln0.s0.a((Object) null);
        this._confirmButton = d0VarA12;
        this.confirmButton = d0VarA12;
        ln0.d0<DiscountBannerDisplayModel> d0VarA13 = ln0.s0.a((Object) null);
        this._discountBannerDisplayModel = d0VarA13;
        this.discountBannerDisplayModel = d0VarA13;
        this._isToggleOnAllVoucher = ln0.s0.a(Boolean.FALSE);
        this.currentCode = C4Constants.LogDomain.DEFAULT;
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSystemError(Throwable th, Continuation<? super Unit> continuation) {
        if (!(th instanceof SessionExpiredError) && !(th instanceof A2SAccessTokenNotFoundError)) {
            this._emptyViewState.setValue(EmptyStatus.SystemError);
            return Unit.INSTANCE;
        }
        kn0.g<Unit> gVar = this._routeToLoginEvent;
        Unit unit = Unit.INSTANCE;
        Object objO = gVar.o(unit, continuation);
        return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object invalidateVoucherList(kotlinx.coroutines.l0 l0Var, String str, boolean z, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(l0Var, new AnonymousClass2(str, z, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    static /* synthetic */ Object invalidateVoucherList$default(VoucherViewModelV2 voucherViewModelV2, kotlinx.coroutines.l0 l0Var, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            l0Var = kotlinx.coroutines.g1.b();
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return voucherViewModelV2.invalidateVoucherList(l0Var, str, z, continuation);
    }

    public static /* synthetic */ void onScannedVoucher$default(VoucherViewModelV2 voucherViewModelV2, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        voucherViewModelV2.onScannedVoucher(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeVoucher(final String voucherId) {
        List mutableList;
        List<VoucherEntity> list = this.currentVoucherEntityList;
        final Function1 function1 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.a2
            public final Object invoke(Object obj) {
                return Boolean.valueOf(VoucherViewModelV2.removeVoucher$lambda$0(voucherId, (VoucherEntity) obj));
            }
        };
        list.removeIf(new Predicate() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.b2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return VoucherViewModelV2.removeVoucher$lambda$1(function1, obj);
            }
        });
        ln0.d0<List<DiscountItemDisplayModel>> d0Var = this._voucherDisplayList;
        List list2 = (List) d0Var.getValue();
        if (list2 == null || (mutableList = CollectionsKt.toMutableList(list2)) == null) {
            mutableList = null;
        } else {
            final Function1 function2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.c2
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(VoucherViewModelV2.removeVoucher$lambda$2$0(voucherId, (DiscountItemDisplayModel) obj));
                }
            };
            mutableList.removeIf(new Predicate() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.d2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return VoucherViewModelV2.removeVoucher$lambda$2$1(function2, obj);
                }
            });
        }
        d0Var.setValue(mutableList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeVoucher$lambda$0(String str, VoucherEntity voucherEntity) {
        Intrinsics.checkNotNullParameter(voucherEntity, "it");
        return Intrinsics.areEqual(voucherEntity.getCode(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeVoucher$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeVoucher$lambda$2$0(String str, DiscountItemDisplayModel discountItemDisplayModel) {
        Intrinsics.checkNotNullParameter(discountItemDisplayModel, "it");
        return Intrinsics.areEqual(discountItemDisplayModel.getId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeVoucher$lambda$2$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showDuplicateVoucherPopUp(Continuation<? super Unit> continuation) {
        Object objO = this._showPopUpDialogEvent.o(new GenericPopUpDialogDisplayModel(VoucherPopUpType.DuplicatedVoucher.INSTANCE, this.commerceResourceManager.getTranslationUseCase().localize("popup.title.voucher_already_added.text"), CollectionsKt.listOf(this.commerceResourceManager.getTranslationUseCase().localize("popup.description.voucher_already_added.text")), null, this.commerceResourceManager.getTranslationUseCase().localize("btn.label.ok.text"), this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.add_other_voucher.text"), null, null, null, null, null, 0, 4040, null), continuation);
        return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showVoucherIsNotEligiblePopUp(Continuation<? super Unit> continuation) {
        Object objO = this._showPopUpDialogEvent.o(new GenericPopUpDialogDisplayModel(VoucherPopUpType.DuplicatedVoucher.INSTANCE, this.commerceResourceManager.getTranslationUseCase().localize("popup.title.not_eligible_voucher.text"), CollectionsKt.listOf(this.commerceResourceManager.getTranslationUseCase().localize("popup.description.not_eligible_voucher.text")), null, this.commerceResourceManager.getTranslationUseCase().localize("btn.label.ok.text"), this.commerceResourceManager.getTranslationUseCase().localize("popup.btn.add_other_voucher.text"), null, null, null, null, null, 0, 4040, null), continuation);
        return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
    }

    public final StateFlow<String> getAddVoucherButton() {
        return this.addVoucherButton;
    }

    public final AnalyticsTracker getAnalyticsTracker() {
        return this.analyticsTracker;
    }

    public final List<VoucherEntity> getCheckoutVoucherList() {
        return this.checkoutVoucherList;
    }

    public final HKDLCommonResourceManager getCommonResourceManager() {
        return this.commonResourceManager;
    }

    public final StateFlow<String> getConfirmButton() {
        return this.confirmButton;
    }

    public final ln0.i<List<VoucherEntity>> getConfirmVoucherEvent() {
        return ln0.k.W(this._confirmVoucherEvent);
    }

    public final ln0.i<Integer> getConfirmVoucherRemovedCount() {
        return ln0.k.W(this._confirmVoucherRemovedCount);
    }

    public final StateFlow<DiscountBannerDisplayModel> getDiscountBannerDisplayModel() {
        return this.discountBannerDisplayModel;
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final StateFlow<String> getEmptyVoucher() {
        return this.emptyVoucher;
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final String getListingId() {
        return this.listingId;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final ln0.i<Unit> getPopBackEvent() {
        return this.popBackEvent;
    }

    public final StateFlow<List<DiscountItemDisplayModel>> getPreviousVoucherDisplayList() {
        return this.previousVoucherDisplayList;
    }

    public final ln0.i<Unit> getRouteToApplyMembershipEvent() {
        return ln0.k.W(this._routeToApplyMembershipEvent);
    }

    public final ln0.i<Unit> getRouteToLoginEvent() {
        return this.routeToLoginEvent;
    }

    public final ln0.i<String> getRouteToMaintenanceEvent() {
        return this.routeToMaintenanceEvent;
    }

    public final ln0.i<Unit> getRouteToVoucherScanScreenEvent() {
        return ln0.k.W(this._routeToVoucherScanScreenEvent);
    }

    public final ln0.i<GenericPopUpDialogDisplayModel> getShowPopUpDialogEvent() {
        return ln0.k.W(this._showPopUpDialogEvent);
    }

    public final StateFlow<String> getSubtitle() {
        return this.subtitle;
    }

    public final StateFlow<String> getTitle() {
        return this.title;
    }

    public final StateFlow<Integer> getToggleOnAllVoucherCheckboxRes() {
        return this.toggleOnAllVoucherCheckboxRes;
    }

    public final StateFlow<String> getToggleOnAllVoucherLabel() {
        return this.toggleOnAllVoucherLabel;
    }

    public final StateFlow<String> getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final StateFlow<List<DiscountItemDisplayModel>> getVoucherDisplayList() {
        return this.voucherDisplayList;
    }

    public final void onClickAddVoucher() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02961(null), 3, (Object) null);
    }

    public final void onClickApplyMembershipOffer() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02971(null), 3, (Object) null);
    }

    public final void onClickClose() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02981(null), 3, (Object) null);
    }

    public final void onClickConfirm() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02991(null), 3, (Object) null);
    }

    public final void onClickErrorRetry() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C03001(null), 3, (Object) null);
    }

    public final void onClickRemove(String voucherId) {
        Intrinsics.checkNotNullParameter(voucherId, "voucherId");
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C03011(voucherId, null), 3, (Object) null);
    }

    public final void onClickToggleAllVoucher() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C03021(null), 3, (Object) null);
    }

    public final void onLoginSuccess() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C03031(null), 3, (Object) null);
    }

    public final void onPopUpResult(boolean isConfirmed, VoucherPopUpType popupType) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C03041(popupType, isConfirmed, this, null), 3, (Object) null);
    }

    public final void onScannedVoucher(String code, boolean isManual) {
        Intrinsics.checkNotNullParameter(code, "code");
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C03051(code, isManual, null), 3, (Object) null);
    }

    public final void onVoucherItemOfferSelected(String id) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C03061(id, null), 3, (Object) null);
    }
}
