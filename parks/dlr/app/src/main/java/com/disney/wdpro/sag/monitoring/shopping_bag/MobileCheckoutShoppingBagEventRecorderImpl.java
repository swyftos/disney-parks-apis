package com.disney.wdpro.sag.monitoring.shopping_bag;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u001b\u0010*\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "resourceWrapper", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "Lcom/disney/wdpro/sag/data/model/BagItem;", "bagItem", "", "missingContent", "(Lcom/disney/wdpro/sag/data/model/BagItem;)Ljava/lang/String;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;", "params", "", "initialization", "(Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;)V", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams;", "displayTutorial", "(Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams;)V", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;", "addToCart", "(Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;)V", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams;", "scanItem", "(Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams;)V", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams;", "checkOut", "(Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams;)V", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;", "displaySecondarySignIn", "(Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutShoppingBagEventRecorderImpl implements MobileCheckoutShoppingBagEventRecorder {

    @NotNull
    private static final String MISSING_CONTENT_DESCRIPTION = "description";

    @NotNull
    private static final String MISSING_CONTENT_IMAGE = "image";

    @NotNull
    private static final String MISSING_CONTENT_PRICE = "price";

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    @NotNull
    private final MobileCheckoutEventRecorderResourceWrapper resourceWrapper;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl$Companion;", "", "<init>", "()V", "MISSING_CONTENT_IMAGE", "", "MISSING_CONTENT_PRICE", "MISSING_CONTENT_DESCRIPTION", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public MobileCheckoutShoppingBagEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.monitoring.shopping_bag.a
            public final Object invoke() {
                return MobileCheckoutShoppingBagEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    private final String missingContent(BagItem bagItem) {
        ArrayList arrayList = new ArrayList();
        if (bagItem != null && !bagItem.getHasImage()) {
            arrayList.add(MISSING_CONTENT_IMAGE);
        }
        if (bagItem != null && !bagItem.getHasPrice()) {
            arrayList.add(MISSING_CONTENT_PRICE);
        }
        if (bagItem != null && !bagItem.getHasName()) {
            arrayList.add(MISSING_CONTENT_DESCRIPTION);
        }
        return this.resourceWrapper.shoppingBagAddToCartSuccessMissingContent(arrayList.isEmpty() ? "" : CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.BAR_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutShoppingBagEventRecorderImpl mobileCheckoutShoppingBagEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileCheckoutShoppingBagEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void addToCart(@NotNull MobileCheckoutShoppingBagEventRecorder.AddToCartParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Begin) {
            String swid = getSwid();
            String section = nq.a.ShoppingBag.getSection();
            String eventName = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(lq.a.Description.getKey(), this.resourceWrapper.getShoppingBagAddToCartBeginDescription());
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = lq.a.NewItem.getKey();
            String newItem = begin.getNewItem();
            if (newItem == null) {
                newItem = "";
            }
            map.put(key2, newItem);
            String key3 = lq.a.CartItems.getKey();
            String cartItems = begin.getCartItems();
            map.put(key3, cartItems != null ? cartItems : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Success) {
            String swid2 = getSwid();
            String section2 = nq.a.ShoppingBag.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Success success = (MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key4 = lq.a.Description.getKey();
            MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper = this.resourceWrapper;
            BagItem newItem2 = success.getNewItem();
            map2.put(key4, mobileCheckoutEventRecorderResourceWrapper.shoppingBagAddToCartSuccessDescription(newItem2 != null ? newItem2.getSku() : null));
            String key5 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key5, facilityId2);
            map2.put(lq.a.MissingContent.getKey(), missingContent(success.getNewItem()));
            String key6 = lq.a.CartItems.getKey();
            String cartItems2 = success.getCartItems();
            map2.put(key6, cartItems2 != null ? cartItems2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = nq.a.ShoppingBag.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Failure failure = (MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(lq.a.Description.getKey(), this.resourceWrapper.shoppingBagAddToCartFailureDescription(failure.getSku(), failure.getErrorCode()));
            String key7 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key7, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void checkOut(@NotNull MobileCheckoutShoppingBagEventRecorder.CheckoutParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.CheckoutParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.ShoppingBag.getSection();
        String eventName = params.getEventName();
        MobileCheckoutShoppingBagEventRecorder.CheckoutParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.CheckoutParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(lq.a.Description.getKey(), this.resourceWrapper.getShoppingBagCheckoutBeginDescription());
        String key = lq.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void displaySecondarySignIn(@NotNull MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Begin) {
            String swid = getSwid();
            String section = nq.a.ShoppingBag.getSection();
            String eventName = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(lq.a.Description.getKey(), this.resourceWrapper.getShoppingBagSecondaryLoginBeginDescription());
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Success) {
            String swid2 = getSwid();
            String section2 = nq.a.ShoppingBag.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Success success = (MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(lq.a.Description.getKey(), this.resourceWrapper.getShoppingBagSecondaryLoginSuccessDescription());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = nq.a.ShoppingBag.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Failure failure = (MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(lq.a.Description.getKey(), this.resourceWrapper.getShoppingBagSecondaryLoginFailureDescription());
            String key3 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void displayTutorial(@NotNull MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.ShoppingBag.getSection();
        String eventName = params.getEventName();
        MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(lq.a.Description.getKey(), this.resourceWrapper.getShoppingBagDisplayTutorialBeginDescription());
        String key = lq.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void initialization(@NotNull MobileCheckoutShoppingBagEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutShoppingBagEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = nq.a.ShoppingBag.getSection();
            String eventName = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.InitializationParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.InitializationParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(lq.a.Description.getKey(), this.resourceWrapper.shoppingBagInitializationBeginDescription(begin.getStoreName()));
            pair = new Pair(bVar, map);
        } else {
            if (params instanceof MobileCheckoutShoppingBagEventRecorder.InitializationParams.Success) {
                String swid2 = getSwid();
                String eventName2 = params.getEventName();
                MobileCheckoutShoppingBagEventRecorder.InitializationParams.Success success = (MobileCheckoutShoppingBagEventRecorder.InitializationParams.Success) params;
                hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.ShoppingBag.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
                HashMap map2 = new HashMap();
                map2.put(lq.a.Description.getKey(), this.resourceWrapper.shoppingBagInitializationSuccessDescription(success.getStoreName()));
                String key = lq.a.FacilityId.getKey();
                String facilityId = success.getFacilityId();
                map2.put(key, facilityId != null ? facilityId : "");
                pair = new Pair(bVar2, map2);
            } else {
                if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                String swid3 = getSwid();
                String section2 = nq.a.ShoppingBag.getSection();
                String eventName3 = params.getEventName();
                MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure failure = (MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure) params;
                hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType(), 194, (DefaultConstructorMarker) null);
                HashMap map3 = new HashMap();
                String key2 = lq.a.Description.getKey();
                String errorType = failure.getErrorType();
                if (errorType == null) {
                    errorType = "";
                }
                map3.put(key2, errorType);
                String key3 = lq.a.FacilityId.getKey();
                String facilityId2 = failure.getFacilityId();
                map3.put(key3, facilityId2 != null ? facilityId2 : "");
                pair = new Pair(bVar3, map3);
            }
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void scanItem(@NotNull MobileCheckoutShoppingBagEventRecorder.ScanItemParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.ScanItemParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.ShoppingBag.getSection();
        String eventName = params.getEventName();
        MobileCheckoutShoppingBagEventRecorder.ScanItemParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.ScanItemParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(lq.a.Description.getKey(), this.resourceWrapper.getShoppingBagScanItemBeginDescription());
        String key = lq.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
