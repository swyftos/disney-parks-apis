package com.disney.commerce.hkdlcommercelib.di.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase;
import com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ConfigChangeUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ConfigProductListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.NavigationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.OnePlatformProductListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.PoiInformationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductBasketUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProfileRoleBenefitsUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProfileSessionUseCase;
import com.disney.commerce.hkdlcommercelib.domain.RecommendedListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ResourceStateUseCase;
import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.VoucherUseCase;
import com.disney.commerce.hkdlcommercelib.domain.WebCoordinatorUseCase;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferUseCase;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentProfileUseCase;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.DiscountUseCase;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.MembershipUseCase;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.StateFlow;
import ln0.d0;
import ln0.k;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bT\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BÙ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u0010\u0010>\u001a\u00020=H\u0086@¢\u0006\u0004\b>\u0010?J,\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010C2\u0006\u0010@\u001a\u00020:2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010AH\u0086@¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020:¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020:¢\u0006\u0004\bI\u0010HJ\r\u0010J\u001a\u00020:¢\u0006\u0004\bJ\u0010HJ\r\u0010K\u001a\u00020=¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010N\u001a\u0004\bO\u0010PR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010c\u001a\u0004\bd\u0010eR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010l\u001a\u0004\bm\u0010nR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010r\u001a\u0004\bs\u0010tR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010u\u001a\u0004\bv\u0010wR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010x\u001a\u0004\by\u0010zR\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010{\u001a\u0004\b|\u0010}R\u0018\u0010%\u001a\u00020$8\u0006¢\u0006\r\n\u0004\b%\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010'\u001a\u00020&8\u0006¢\u0006\u000f\n\u0005\b'\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010)\u001a\u00020(8\u0006¢\u0006\u000f\n\u0005\b)\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010+\u001a\u00020*8\u0006¢\u0006\u000f\n\u0005\b+\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010-\u001a\u00020,8\u0006¢\u0006\u000f\n\u0005\b-\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010/\u001a\u00020.8\u0006¢\u0006\u000f\n\u0005\b/\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u00101\u001a\u0002008\u0006¢\u0006\u000f\n\u0005\b1\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u00103\u001a\u0002028\u0006¢\u0006\u000f\n\u0005\b3\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u00105\u001a\u0002048\u0006¢\u0006\u000f\n\u0005\b5\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001f\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R$\u0010\u009e\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u009d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "context", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductListUseCase;", "productListUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase;", "configProductListUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ConfigChangeUseCase;", "configChangeUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/NavigationUseCase;", "navigationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/OnePlatformProductListUseCase;", "onePlatformProductListUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;", "profileSessionUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;", "productBasketUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductDetailUseCase;", "productDetailUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase;", "checkOutUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/VoucherUseCase;", "voucherUseCase", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferUseCase;", "applyOfferUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/WebCoordinatorUseCase;", "webCoordinatorUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationUseCase;", "poiInformationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;", "resourceStateUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "collectableUseCase", "Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", "standardRemoteAssetsUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/PoiLocationConfigUseCase;", "poiLocationConfigUseCase", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "dataResourceUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/RecommendedListUseCase;", "recommendedListUseCase", "Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase;", "membershipUseCase", "Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;", "discountUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;", "profileRoleBenefitsUseCase", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;", "paymentProfileUseCase", "<init>", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/domain/ProductListUseCase;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ConfigChangeUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/NavigationUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/OnePlatformProductListUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProductDetailUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/VoucherUseCase;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/WebCoordinatorUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/PoiLocationConfigUseCase;Lcom/disney/hkdlcore/domain/DataResourceUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/RecommendedListUseCase;Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase;Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;)V", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;", "resourcePath", C4Constants.LogDomain.DEFAULT, "readFromFileStorage", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "onBaseAppInitialCheckingCompleted", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "Lcom/disney/commerce/hkdlcommercelib/di/manager/EntryPoint;", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "fetchProductList", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/di/manager/EntryPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductJsonFromFileStorage", "()Ljava/lang/String;", "getOnePlatformConfigJsonFromFileStorage", "getCollectablesUIConfigsFromFileStorage", "onVersionUpgrade", "()V", "Landroid/content/Context;", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductListUseCase;", "getProductListUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ProductListUseCase;", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "getUiConfigUseCase", "()Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase;", "getConfigProductListUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/ConfigChangeUseCase;", "getConfigChangeUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ConfigChangeUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/NavigationUseCase;", "getNavigationUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/NavigationUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/OnePlatformProductListUseCase;", "getOnePlatformProductListUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/OnePlatformProductListUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;", "getProfileSessionUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;", "getProductBasketUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductDetailUseCase;", "getProductDetailUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ProductDetailUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase;", "getCheckOutUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/VoucherUseCase;", "getVoucherUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/VoucherUseCase;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferUseCase;", "getApplyOfferUseCase", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/WebCoordinatorUseCase;", "getWebCoordinatorUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/WebCoordinatorUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationUseCase;", "getPoiInformationUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;", "getResourceStateUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "getTranslationUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "getCollectableUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", "getStandardRemoteAssetsUseCase", "()Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/PoiLocationConfigUseCase;", "getPoiLocationConfigUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/PoiLocationConfigUseCase;", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "getDataResourceUseCase", "()Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/RecommendedListUseCase;", "getRecommendedListUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/RecommendedListUseCase;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase;", "getMembershipUseCase", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;", "getDiscountUseCase", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;", "getProfileRoleBenefitsUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;", "getPaymentProfileUseCase", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;", "Lln0/d0;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/ProductListResourceStatus;", "_productListResourceStatus", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "productListResourceStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getProductListResourceStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCommerceResourceManager {
    public static final int $stable = 8;
    private final d0<ProductListResourceStatus> _productListResourceStatus;
    private final ApplyOfferUseCase applyOfferUseCase;
    private final CheckOutUseCase checkOutUseCase;
    private final CollectableUseCase collectableUseCase;
    private final ConfigChangeUseCase configChangeUseCase;
    private final ConfigProductListUseCase configProductListUseCase;
    private final Context context;
    private final DataResourceUseCase dataResourceUseCase;
    private final DiscountUseCase discountUseCase;
    private final MembershipUseCase membershipUseCase;
    private final NavigationUseCase navigationUseCase;
    private final OnePlatformProductListUseCase onePlatformProductListUseCase;
    private final PaymentProfileUseCase paymentProfileUseCase;
    private final PoiInformationUseCase poiInformationUseCase;
    private final PoiLocationConfigUseCase poiLocationConfigUseCase;
    private final ProductBasketUseCase productBasketUseCase;
    private final ProductDetailUseCase productDetailUseCase;
    private final StateFlow<ProductListResourceStatus> productListResourceStatus;
    private final ProductListUseCase productListUseCase;
    private final ProfileRoleBenefitsUseCase profileRoleBenefitsUseCase;
    private final ProfileSessionUseCase profileSessionUseCase;
    private final RecommendedListUseCase recommendedListUseCase;
    private final ResourceStateUseCase resourceStateUseCase;
    private final StandardRemoteAssetsUseCase standardRemoteAssetsUseCase;
    private final TranslationUseCase translationUseCase;
    private final UiConfigUseCase uiConfigUseCase;
    private final VoucherUseCase voucherUseCase;
    private final WebCoordinatorUseCase webCoordinatorUseCase;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager$fetchProductList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager", f = "HKDLCommerceResourceManager.kt", i = {0, 0, 0, 0, 0}, l = {103}, m = "fetchProductList", n = {RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "productList", "$this$fetchProductList_u24lambda_u240", "$i$a$-runCatching-HKDLCommerceResourceManager$fetchProductList$2"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HKDLCommerceResourceManager.this.fetchProductList(null, null, this);
        }
    }

    @Inject
    public HKDLCommerceResourceManager(Context context, ProductListUseCase productListUseCase, UiConfigUseCase uiConfigUseCase, ConfigProductListUseCase configProductListUseCase, ConfigChangeUseCase configChangeUseCase, NavigationUseCase navigationUseCase, OnePlatformProductListUseCase onePlatformProductListUseCase, ProfileSessionUseCase profileSessionUseCase, ProductBasketUseCase productBasketUseCase, ProductDetailUseCase productDetailUseCase, CheckOutUseCase checkOutUseCase, VoucherUseCase voucherUseCase, ApplyOfferUseCase applyOfferUseCase, WebCoordinatorUseCase webCoordinatorUseCase, PoiInformationUseCase poiInformationUseCase, ResourceStateUseCase resourceStateUseCase, TranslationUseCase translationUseCase, CollectableUseCase collectableUseCase, StandardRemoteAssetsUseCase standardRemoteAssetsUseCase, PoiLocationConfigUseCase poiLocationConfigUseCase, DataResourceUseCase dataResourceUseCase, RecommendedListUseCase recommendedListUseCase, MembershipUseCase membershipUseCase, DiscountUseCase discountUseCase, ProfileRoleBenefitsUseCase profileRoleBenefitsUseCase, PaymentProfileUseCase paymentProfileUseCase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productListUseCase, "productListUseCase");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(configProductListUseCase, "configProductListUseCase");
        Intrinsics.checkNotNullParameter(configChangeUseCase, "configChangeUseCase");
        Intrinsics.checkNotNullParameter(navigationUseCase, "navigationUseCase");
        Intrinsics.checkNotNullParameter(onePlatformProductListUseCase, "onePlatformProductListUseCase");
        Intrinsics.checkNotNullParameter(profileSessionUseCase, "profileSessionUseCase");
        Intrinsics.checkNotNullParameter(productBasketUseCase, "productBasketUseCase");
        Intrinsics.checkNotNullParameter(productDetailUseCase, "productDetailUseCase");
        Intrinsics.checkNotNullParameter(checkOutUseCase, "checkOutUseCase");
        Intrinsics.checkNotNullParameter(voucherUseCase, "voucherUseCase");
        Intrinsics.checkNotNullParameter(applyOfferUseCase, "applyOfferUseCase");
        Intrinsics.checkNotNullParameter(webCoordinatorUseCase, "webCoordinatorUseCase");
        Intrinsics.checkNotNullParameter(poiInformationUseCase, "poiInformationUseCase");
        Intrinsics.checkNotNullParameter(resourceStateUseCase, "resourceStateUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(collectableUseCase, "collectableUseCase");
        Intrinsics.checkNotNullParameter(standardRemoteAssetsUseCase, "standardRemoteAssetsUseCase");
        Intrinsics.checkNotNullParameter(poiLocationConfigUseCase, "poiLocationConfigUseCase");
        Intrinsics.checkNotNullParameter(dataResourceUseCase, "dataResourceUseCase");
        Intrinsics.checkNotNullParameter(recommendedListUseCase, "recommendedListUseCase");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(discountUseCase, "discountUseCase");
        Intrinsics.checkNotNullParameter(profileRoleBenefitsUseCase, "profileRoleBenefitsUseCase");
        Intrinsics.checkNotNullParameter(paymentProfileUseCase, "paymentProfileUseCase");
        this.context = context;
        this.productListUseCase = productListUseCase;
        this.uiConfigUseCase = uiConfigUseCase;
        this.configProductListUseCase = configProductListUseCase;
        this.configChangeUseCase = configChangeUseCase;
        this.navigationUseCase = navigationUseCase;
        this.onePlatformProductListUseCase = onePlatformProductListUseCase;
        this.profileSessionUseCase = profileSessionUseCase;
        this.productBasketUseCase = productBasketUseCase;
        this.productDetailUseCase = productDetailUseCase;
        this.checkOutUseCase = checkOutUseCase;
        this.voucherUseCase = voucherUseCase;
        this.applyOfferUseCase = applyOfferUseCase;
        this.webCoordinatorUseCase = webCoordinatorUseCase;
        this.poiInformationUseCase = poiInformationUseCase;
        this.resourceStateUseCase = resourceStateUseCase;
        this.translationUseCase = translationUseCase;
        this.collectableUseCase = collectableUseCase;
        this.standardRemoteAssetsUseCase = standardRemoteAssetsUseCase;
        this.poiLocationConfigUseCase = poiLocationConfigUseCase;
        this.dataResourceUseCase = dataResourceUseCase;
        this.recommendedListUseCase = recommendedListUseCase;
        this.membershipUseCase = membershipUseCase;
        this.discountUseCase = discountUseCase;
        this.profileRoleBenefitsUseCase = profileRoleBenefitsUseCase;
        this.paymentProfileUseCase = paymentProfileUseCase;
        d0<ProductListResourceStatus> d0VarA = s0.a(ProductListResourceStatus.LOADING);
        this._productListResourceStatus = d0VarA;
        this.productListResourceStatus = k.c(d0VarA);
    }

    public static /* synthetic */ Object fetchProductList$default(HKDLCommerceResourceManager hKDLCommerceResourceManager, String str, EntryPoint entryPoint, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            entryPoint = null;
        }
        return hKDLCommerceResourceManager.fetchProductList(str, entryPoint, continuation);
    }

    private final String readFromFileStorage(HKDLCommonResourceManager.ResourcePath resourcePath) {
        String file = LocalFileUtils.INSTANCE.readFile(this.context, resourcePath);
        if (file != null) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchProductList(String str, EntryPoint entryPoint, Continuation<? super List<HKDLProductCatalog>> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
        Object obj;
        Ref.ObjectRef objectRef2;
        Throwable th;
        Object obj2;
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
        Object obj3 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            objectRef = new Ref.ObjectRef();
            this._productListResourceStatus.setValue(ProductListResourceStatus.LOADING);
            try {
                Result.Companion companion = Result.Companion;
                ProductListUseCase productListUseCase = this.productListUseCase;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = entryPoint;
                anonymousClass1.L$2 = objectRef;
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.L$4 = objectRef;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                Object objFetchRemoteProductList = productListUseCase.fetchRemoteProductList(str, anonymousClass1);
                if (objFetchRemoteProductList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objFetchRemoteProductList;
                objectRef2 = objectRef;
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) anonymousClass1.L$4;
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) anonymousClass1.L$2;
            EntryPoint entryPoint2 = (EntryPoint) anonymousClass1.L$1;
            try {
                ResultKt.throwOnFailure(obj3);
                obj = obj3;
                objectRef = objectRef3;
                entryPoint = entryPoint2;
            } catch (Throwable th3) {
                th = th3;
                objectRef = objectRef3;
                entryPoint = entryPoint2;
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        objectRef2.element = obj;
        obj2 = Result.constructor-impl(Unit.INSTANCE);
        if (Result.isSuccess-impl(obj2)) {
            this._productListResourceStatus.setValue(ProductListResourceStatus.SUCCESS);
        }
        if (Result.exceptionOrNull-impl(obj2) != null) {
            ProductListResourceStatus productListResourceStatus = ProductListResourceStatus.FAILURE;
            productListResourceStatus.setEntryPoint(entryPoint);
            this._productListResourceStatus.setValue(productListResourceStatus);
        }
        return objectRef.element;
    }

    public final ApplyOfferUseCase getApplyOfferUseCase() {
        return this.applyOfferUseCase;
    }

    public final CheckOutUseCase getCheckOutUseCase() {
        return this.checkOutUseCase;
    }

    public final CollectableUseCase getCollectableUseCase() {
        return this.collectableUseCase;
    }

    public final String getCollectablesUIConfigsFromFileStorage() {
        String fromFileStorage = readFromFileStorage(HKDLCommonResourceManager.ResourcePath.COLLECTABLES_UI_CONFIGS);
        return fromFileStorage == null ? C4Constants.LogDomain.DEFAULT : fromFileStorage;
    }

    public final ConfigChangeUseCase getConfigChangeUseCase() {
        return this.configChangeUseCase;
    }

    public final ConfigProductListUseCase getConfigProductListUseCase() {
        return this.configProductListUseCase;
    }

    public final DataResourceUseCase getDataResourceUseCase() {
        return this.dataResourceUseCase;
    }

    public final DiscountUseCase getDiscountUseCase() {
        return this.discountUseCase;
    }

    public final MembershipUseCase getMembershipUseCase() {
        return this.membershipUseCase;
    }

    public final NavigationUseCase getNavigationUseCase() {
        return this.navigationUseCase;
    }

    public final String getOnePlatformConfigJsonFromFileStorage() {
        String fromFileStorage = readFromFileStorage(HKDLCommonResourceManager.ResourcePath.ONE_PLATFORM_UI_CONFIG);
        return fromFileStorage == null ? C4Constants.LogDomain.DEFAULT : fromFileStorage;
    }

    public final OnePlatformProductListUseCase getOnePlatformProductListUseCase() {
        return this.onePlatformProductListUseCase;
    }

    public final PaymentProfileUseCase getPaymentProfileUseCase() {
        return this.paymentProfileUseCase;
    }

    public final PoiInformationUseCase getPoiInformationUseCase() {
        return this.poiInformationUseCase;
    }

    public final PoiLocationConfigUseCase getPoiLocationConfigUseCase() {
        return this.poiLocationConfigUseCase;
    }

    public final ProductBasketUseCase getProductBasketUseCase() {
        return this.productBasketUseCase;
    }

    public final ProductDetailUseCase getProductDetailUseCase() {
        return this.productDetailUseCase;
    }

    public final String getProductJsonFromFileStorage() {
        String fromFileStorage = readFromFileStorage(HKDLCommonResourceManager.ResourcePath.V2_PRODUCT_MOBILE_APP);
        return fromFileStorage == null ? C4Constants.LogDomain.DEFAULT : fromFileStorage;
    }

    public final StateFlow<ProductListResourceStatus> getProductListResourceStatus() {
        return this.productListResourceStatus;
    }

    public final ProductListUseCase getProductListUseCase() {
        return this.productListUseCase;
    }

    public final ProfileRoleBenefitsUseCase getProfileRoleBenefitsUseCase() {
        return this.profileRoleBenefitsUseCase;
    }

    public final ProfileSessionUseCase getProfileSessionUseCase() {
        return this.profileSessionUseCase;
    }

    public final RecommendedListUseCase getRecommendedListUseCase() {
        return this.recommendedListUseCase;
    }

    public final ResourceStateUseCase getResourceStateUseCase() {
        return this.resourceStateUseCase;
    }

    public final StandardRemoteAssetsUseCase getStandardRemoteAssetsUseCase() {
        return this.standardRemoteAssetsUseCase;
    }

    public final TranslationUseCase getTranslationUseCase() {
        return this.translationUseCase;
    }

    public final UiConfigUseCase getUiConfigUseCase() {
        return this.uiConfigUseCase;
    }

    public final VoucherUseCase getVoucherUseCase() {
        return this.voucherUseCase;
    }

    public final WebCoordinatorUseCase getWebCoordinatorUseCase() {
        return this.webCoordinatorUseCase;
    }

    public final Object onBaseAppInitialCheckingCompleted(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public final void onVersionUpgrade() {
        this.productBasketUseCase.removeAllBasket();
    }
}
