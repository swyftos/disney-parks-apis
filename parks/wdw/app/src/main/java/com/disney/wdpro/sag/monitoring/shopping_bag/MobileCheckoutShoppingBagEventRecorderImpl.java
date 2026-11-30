package com.disney.wdpro.sag.monitoring.shopping_bag;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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
import xq.b;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resourceWrapper", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "initialization", "", "params", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;", "displayTutorial", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams;", "addToCart", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;", "scanItem", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams;", "checkOut", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams;", "displaySecondarySignIn", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;", "missingContent", "bagItem", "Lcom/disney/wdpro/sag/data/model/BagItem;", "Companion", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutShoppingBagEventRecorderImpl implements MobileCheckoutShoppingBagEventRecorder {

    @NotNull
    private static final String MISSING_CONTENT_DESCRIPTION = "description";

    @NotNull
    private static final String MISSING_CONTENT_IMAGE = "image";

    @NotNull
    private static final String MISSING_CONTENT_PRICE = "price";

    @NotNull
    private final AuthenticationManager authenticationManager;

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

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl$Companion;", "", "<init>", "()V", "MISSING_CONTENT_IMAGE", "", "MISSING_CONTENT_PRICE", "MISSING_CONTENT_DESCRIPTION", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public MobileCheckoutShoppingBagEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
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
            arrayList.add("description");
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
            String section = dr.a.ShoppingBag.getSection();
            String eventName = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(br.a.Description.getKey(), this.resourceWrapper.getShoppingBagAddToCartBeginDescription());
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = br.a.NewItem.getKey();
            String newItem = begin.getNewItem();
            if (newItem == null) {
                newItem = "";
            }
            map.put(key2, newItem);
            String key3 = br.a.CartItems.getKey();
            String cartItems = begin.getCartItems();
            map.put(key3, cartItems != null ? cartItems : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Success) {
            String swid2 = getSwid();
            String section2 = dr.a.ShoppingBag.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Success success = (MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key4 = br.a.Description.getKey();
            MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper = this.resourceWrapper;
            BagItem newItem2 = success.getNewItem();
            map2.put(key4, mobileCheckoutEventRecorderResourceWrapper.shoppingBagAddToCartSuccessDescription(newItem2 != null ? newItem2.getSku() : null));
            String key5 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key5, facilityId2);
            map2.put(br.a.MissingContent.getKey(), missingContent(success.getNewItem()));
            String key6 = br.a.CartItems.getKey();
            String cartItems2 = success.getCartItems();
            map2.put(key6, cartItems2 != null ? cartItems2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = dr.a.ShoppingBag.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Failure failure = (MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(br.a.Description.getKey(), this.resourceWrapper.shoppingBagAddToCartFailureDescription(failure.getSku(), failure.getErrorCode()));
            String key7 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key7, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void checkOut(@NotNull MobileCheckoutShoppingBagEventRecorder.CheckoutParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.CheckoutParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = dr.a.ShoppingBag.getSection();
        String eventName = params.getEventName();
        MobileCheckoutShoppingBagEventRecorder.CheckoutParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.CheckoutParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(br.a.Description.getKey(), this.resourceWrapper.getShoppingBagCheckoutBeginDescription());
        String key = br.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void displaySecondarySignIn(@NotNull MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Begin) {
            String swid = getSwid();
            String section = dr.a.ShoppingBag.getSection();
            String eventName = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(br.a.Description.getKey(), this.resourceWrapper.getShoppingBagSecondaryLoginBeginDescription());
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Success) {
            String swid2 = getSwid();
            String section2 = dr.a.ShoppingBag.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Success success = (MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(br.a.Description.getKey(), this.resourceWrapper.getShoppingBagSecondaryLoginSuccessDescription());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = dr.a.ShoppingBag.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Failure failure = (MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(br.a.Description.getKey(), this.resourceWrapper.getShoppingBagSecondaryLoginFailureDescription());
            String key3 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void displayTutorial(@NotNull MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = dr.a.ShoppingBag.getSection();
        String eventName = params.getEventName();
        MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(br.a.Description.getKey(), this.resourceWrapper.getShoppingBagDisplayTutorialBeginDescription());
        String key = br.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void initialization(@NotNull MobileCheckoutShoppingBagEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutShoppingBagEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = dr.a.ShoppingBag.getSection();
            String eventName = params.getEventName();
            MobileCheckoutShoppingBagEventRecorder.InitializationParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(br.a.Description.getKey(), this.resourceWrapper.shoppingBagInitializationBeginDescription(begin.getStoreName()));
            pair = new Pair(bVar, map);
        } else {
            if (params instanceof MobileCheckoutShoppingBagEventRecorder.InitializationParams.Success) {
                String swid2 = getSwid();
                String eventName2 = params.getEventName();
                MobileCheckoutShoppingBagEventRecorder.InitializationParams.Success success = (MobileCheckoutShoppingBagEventRecorder.InitializationParams.Success) params;
                b bVar2 = new b(swid2, (String) null, dr.a.ShoppingBag.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
                HashMap map2 = new HashMap();
                map2.put(br.a.Description.getKey(), this.resourceWrapper.shoppingBagInitializationSuccessDescription(success.getStoreName()));
                String key = br.a.FacilityId.getKey();
                String facilityId = success.getFacilityId();
                map2.put(key, facilityId != null ? facilityId : "");
                pair = new Pair(bVar2, map2);
            } else {
                if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                String swid3 = getSwid();
                String section2 = dr.a.ShoppingBag.getSection();
                String eventName3 = params.getEventName();
                MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure failure = (MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure) params;
                b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType(), 194, (DefaultConstructorMarker) null);
                HashMap map3 = new HashMap();
                String key2 = br.a.Description.getKey();
                String errorType = failure.getErrorType();
                if (errorType == null) {
                    errorType = "";
                }
                map3.put(key2, errorType);
                String key3 = br.a.FacilityId.getKey();
                String facilityId2 = failure.getFacilityId();
                map3.put(key3, facilityId2 != null ? facilityId2 : "");
                pair = new Pair(bVar3, map3);
            }
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder
    public void scanItem(@NotNull MobileCheckoutShoppingBagEventRecorder.ScanItemParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutShoppingBagEventRecorder.ScanItemParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = dr.a.ShoppingBag.getSection();
        String eventName = params.getEventName();
        MobileCheckoutShoppingBagEventRecorder.ScanItemParams.Begin begin = (MobileCheckoutShoppingBagEventRecorder.ScanItemParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(br.a.Description.getKey(), this.resourceWrapper.getShoppingBagScanItemBeginDescription());
        String key = br.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
