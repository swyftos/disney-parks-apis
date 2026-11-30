package com.disney.commerce.hkdlcommercelib.domain.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.domain.ProfileRoleBenefitsUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.DiscountResponse;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import ln0.d0;
import ln0.k;
import ln0.s0;
import t5.c;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\f\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020\u00132\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\b¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020\u00132\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\b¢\u0006\u0004\b,\u0010)J\u0019\u0010.\u001a\u0004\u0018\u00010\u00112\b\u0010-\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R#\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b058\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u001c\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00104R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011058\u0006¢\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\b>\u00109R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0016028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00104R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0016058\u0006¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\bA\u00109R(\u0010C\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001e0B028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00104R+\u0010D\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001e0B058\u0006¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u00109R\u001c\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u00104R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"058\u0006¢\u0006\f\n\u0004\b#\u00107\u001a\u0004\bG\u00109R\"\u0010H\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010\b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00104R%\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010\b058\u0006¢\u0006\f\n\u0004\b'\u00107\u001a\u0004\bI\u00109R \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u00104R#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\b058\u0006¢\u0006\f\n\u0004\bK\u00107\u001a\u0004\bL\u00109¨\u0006N"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;", "profileRoleBenefitsUseCase", "<init>", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "getStoredEligibility", "()Ljava/util/List;", C4Constants.LogDomain.DEFAULT, "isNoVoucherStoredInPurchaseFlow", "()Z", "voucherList", "entitlementList", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "storedCard", C4Constants.LogDomain.DEFAULT, "updateStoredDiscount", "(Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;)V", C4Constants.LogDomain.DEFAULT, "count", "updateStoredRemoveDiscountCount", "(I)V", "cleanAllDiscount", "()V", C4Constants.LogDomain.DEFAULT, "productListingsId", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "response", "updatePriceCalculateResponses", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;)V", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "availability", "updateAvailability", "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;)V", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "pricing", "updatePricing", "(Ljava/util/List;)V", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "productList", "updateProductList", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "getUserDiscountCard", "(Ljava/lang/String;)Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "Landroid/content/Context;", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;", "Lln0/d0;", "_storedEntitlement", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "storedEntitlement", "Lkotlinx/coroutines/flow/StateFlow;", "getStoredEntitlement", "()Lkotlinx/coroutines/flow/StateFlow;", "_storedVoucher", "storedVoucher", "getStoredVoucher", "_storedCard", "getStoredCard", "_storedRemoveDiscountCount", "storedRemoveDiscountCount", "getStoredRemoveDiscountCount", C4Constants.LogDomain.DEFAULT, "_priceCalculateResponses", "priceCalculateResponses", "getPriceCalculateResponses", "_availability", "getAvailability", "_pricing", "getPricing", "_rawProductList", "rawProductList", "getRawProductList", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductViewModel.kt\ncom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,174:1\n1056#2:175\n32#3:176\n69#3,2:177\n*S KotlinDebug\n*F\n+ 1 ProductViewModel.kt\ncom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel\n*L\n160#1:175\n30#1:176\n31#1:177,2\n*E\n"})
public final class ProductViewModel extends r1 {
    private static final u1.c Factory;
    private final d0<AvailabilityData> _availability;
    private final d0<Map<String, PricesCalculateData>> _priceCalculateResponses;
    private final d0<List<ProductDiscountPrice>> _pricing;
    private final d0<List<HKDLProductCatalog>> _rawProductList;
    private final d0<CardResponse> _storedCard;
    private final d0<List<VoucherEntity>> _storedEntitlement;
    private final d0<Integer> _storedRemoveDiscountCount;
    private final d0<List<VoucherEntity>> _storedVoucher;
    private final Context applicationContext;
    private final StateFlow<AvailabilityData> availability;
    private final StateFlow<Map<String, PricesCalculateData>> priceCalculateResponses;
    private final StateFlow<List<ProductDiscountPrice>> pricing;
    private final ProfileRoleBenefitsUseCase profileRoleBenefitsUseCase;
    private final StateFlow<List<HKDLProductCatalog>> rawProductList;
    private final StateFlow<CardResponse> storedCard;
    private final StateFlow<List<VoucherEntity>> storedEntitlement;
    private final StateFlow<Integer> storedRemoveDiscountCount;
    private final StateFlow<List<VoucherEntity>> storedVoucher;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return ProductViewModel.Factory;
        }

        private Companion() {
        }
    }

    static {
        c cVar = new c();
        cVar.a(Reflection.getOrCreateKotlinClass(ProductViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.viewmodel.b
            public final Object invoke(Object obj) {
                return ProductViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public ProductViewModel(Context context, ProfileRoleBenefitsUseCase profileRoleBenefitsUseCase) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(profileRoleBenefitsUseCase, "profileRoleBenefitsUseCase");
        this.applicationContext = context;
        this.profileRoleBenefitsUseCase = profileRoleBenefitsUseCase;
        d0<List<VoucherEntity>> d0VarA = s0.a(CollectionsKt.emptyList());
        this._storedEntitlement = d0VarA;
        this.storedEntitlement = d0VarA;
        d0<List<VoucherEntity>> d0VarA2 = s0.a(CollectionsKt.emptyList());
        this._storedVoucher = d0VarA2;
        this.storedVoucher = d0VarA2;
        d0<CardResponse> d0VarA3 = s0.a((Object) null);
        this._storedCard = d0VarA3;
        this.storedCard = d0VarA3;
        d0<Integer> d0VarA4 = s0.a(0);
        this._storedRemoveDiscountCount = d0VarA4;
        this.storedRemoveDiscountCount = d0VarA4;
        d0<Map<String, PricesCalculateData>> d0VarA5 = s0.a(new LinkedHashMap());
        this._priceCalculateResponses = d0VarA5;
        this.priceCalculateResponses = d0VarA5;
        d0<AvailabilityData> d0VarA6 = s0.a((Object) null);
        this._availability = d0VarA6;
        this.availability = k.c(d0VarA6);
        d0<List<ProductDiscountPrice>> d0VarA7 = s0.a((Object) null);
        this._pricing = d0VarA7;
        this.pricing = k.c(d0VarA7);
        d0<List<HKDLProductCatalog>> d0VarA8 = s0.a(CollectionsKt.emptyList());
        this._rawProductList = d0VarA8;
        this.rawProductList = k.c(d0VarA8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Application application = (Application) objA;
        Object applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
        HKDLCommerceComponent hKDLCommerceComponent = ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent();
        Context applicationContext2 = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return new ProductViewModel(applicationContext2, hKDLCommerceComponent.getCommerceResourceManager().getProfileRoleBenefitsUseCase());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateStoredDiscount$default(ProductViewModel productViewModel, List list, List list2, CardResponse cardResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            cardResponse = null;
        }
        productViewModel.updateStoredDiscount(list, list2, cardResponse);
    }

    public final void cleanAllDiscount() {
        this._storedVoucher.setValue(CollectionsKt.emptyList());
        this._storedEntitlement.setValue(CollectionsKt.emptyList());
        this._storedVoucher.setValue(CollectionsKt.emptyList());
        this._storedCard.setValue((Object) null);
    }

    public final StateFlow<AvailabilityData> getAvailability() {
        return this.availability;
    }

    public final StateFlow<Map<String, PricesCalculateData>> getPriceCalculateResponses() {
        return this.priceCalculateResponses;
    }

    public final StateFlow<List<ProductDiscountPrice>> getPricing() {
        return this.pricing;
    }

    public final StateFlow<List<HKDLProductCatalog>> getRawProductList() {
        return this.rawProductList;
    }

    public final StateFlow<CardResponse> getStoredCard() {
        return this.storedCard;
    }

    public final List<VoucherEntity> getStoredEligibility() {
        List<VoucherEntity> list = (List) this.storedVoucher.getValue();
        List<VoucherEntity> list2 = (List) this.storedEntitlement.getValue();
        if (!list.isEmpty()) {
            return list;
        }
        if (list2.isEmpty()) {
            return null;
        }
        return list2;
    }

    public final StateFlow<List<VoucherEntity>> getStoredEntitlement() {
        return this.storedEntitlement;
    }

    public final StateFlow<Integer> getStoredRemoveDiscountCount() {
        return this.storedRemoveDiscountCount;
    }

    public final StateFlow<List<VoucherEntity>> getStoredVoucher() {
        return this.storedVoucher;
    }

    public final CardResponse getUserDiscountCard(String poiCode) {
        DiscountResponse userDiscountCardFromRolesBenefit;
        if (poiCode == null || poiCode.length() == 0 || (userDiscountCardFromRolesBenefit = this.profileRoleBenefitsUseCase.getUserDiscountCardFromRolesBenefit()) == null) {
            return null;
        }
        return new CardResponse(userDiscountCardFromRolesBenefit.getCardCategory(), userDiscountCardFromRolesBenefit.getCardNumber());
    }

    public final boolean isNoVoucherStoredInPurchaseFlow() {
        return ((List) this._storedVoucher.getValue()).isEmpty() && ((List) this._storedEntitlement.getValue()).isEmpty();
    }

    public final void updateAvailability(AvailabilityData availability) {
        Intrinsics.checkNotNullParameter(availability, "availability");
        this._availability.setValue(availability);
    }

    public final void updatePriceCalculateResponses(String productListingsId, PricesCalculateData response) {
        Intrinsics.checkNotNullParameter(productListingsId, "productListingsId");
        if (response == null) {
            ((Map) this._priceCalculateResponses.getValue()).remove(productListingsId);
        } else {
            ((Map) this._priceCalculateResponses.getValue()).put(productListingsId, response);
        }
    }

    public final void updatePricing(List<ProductDiscountPrice> pricing) {
        this._pricing.setValue(pricing);
    }

    public final void updateProductList(List<HKDLProductCatalog> productList) {
        if (productList == null) {
            productList = CollectionsKt.emptyList();
        }
        this._rawProductList.setValue(CollectionsKt.sortedWith(productList, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel$updateProductList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((HKDLProductCatalog) t).getDisplayOrder()), Integer.valueOf(((HKDLProductCatalog) t2).getDisplayOrder()));
            }
        }));
    }

    public final void updateStoredDiscount(List<VoucherEntity> voucherList, List<VoucherEntity> entitlementList, CardResponse storedCard) {
        if ((storedCard != null ? storedCard.getCardCategory() : null) == null) {
            storedCard = null;
        }
        this._storedCard.setValue(storedCard);
        d0<List<VoucherEntity>> d0Var = this._storedEntitlement;
        if (entitlementList == null) {
            entitlementList = CollectionsKt.emptyList();
        }
        d0Var.setValue(entitlementList);
        d0<List<VoucherEntity>> d0Var2 = this._storedVoucher;
        if (voucherList == null) {
            voucherList = CollectionsKt.emptyList();
        }
        d0Var2.setValue(voucherList);
    }

    public final void updateStoredRemoveDiscountCount(int count) {
        this._storedRemoveDiscountCount.setValue(Integer.valueOf(count));
    }
}
