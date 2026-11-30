package com.disney.wdpro.sag.monitoring.shopping_bag;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import hq.c;
import hq.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mq.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "", "initialization", "", "params", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;", "displayTutorial", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams;", "addToCart", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;", "scanItem", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams;", "checkOut", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams;", "displaySecondarySignIn", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;", "InitializationParams", "DisplayTutorialParams", "AddToCartParams", "ScanItemParams", "CheckoutParams", "DisplaySecondarySignInParams", "ErrorType", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface MobileCheckoutShoppingBagEventRecorder {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams$Failure;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams$Success;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class AddToCartParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ AddToCartParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private AddToCartParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ AddToCartParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.AddToCart.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "newItem", "cartItems", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getNewItem", "getCartItems", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends AddToCartParams {
            public static final int $stable = 0;

            @Nullable
            private final String cartItems;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String newItem;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.newItem = str2;
                this.cartItems = str3;
            }

            @Nullable
            public final String getCartItems() {
                return this.cartItems;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final String getNewItem() {
                return this.newItem;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams$Success;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "cartItems", "Lcom/disney/wdpro/sag/data/model/BagItem;", "newItem", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/data/model/BagItem;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getCartItems", "Lcom/disney/wdpro/sag/data/model/BagItem;", "getNewItem", "()Lcom/disney/wdpro/sag/data/model/BagItem;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Success extends AddToCartParams {
            public static final int $stable = 8;

            @Nullable
            private final String cartItems;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final BagItem newItem;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable BagItem bagItem) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.cartItems = str2;
                this.newItem = bagItem;
            }

            @Nullable
            public final String getCartItems() {
                return this.cartItems;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final BagItem getNewItem() {
                return this.newItem;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, BagItem bagItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bagItem);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams$Failure;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$AddToCartParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "errorType", "facilityId", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "errorCode", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "getFacilityId", "getSku", "getErrorCode", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Failure extends AddToCartParams {
            public static final int $stable = 0;

            @Nullable
            private final String errorCode;

            @Nullable
            private final String errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String sku;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = str;
                this.facilityId = str2;
                this.sku = str3;
                this.errorCode = str4;
            }

            @Nullable
            public final String getErrorCode() {
                return this.errorCode;
            }

            @Nullable
            public final String getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final String getSku() {
                return this.sku;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, (i & 4) != 0 ? "service" : str, str2, str3, str4);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams$Begin;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class CheckoutParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ CheckoutParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private CheckoutParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ CheckoutParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.CheckOut.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$CheckoutParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends CheckoutParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams$Failure;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams$Success;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class DisplaySecondarySignInParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ DisplaySecondarySignInParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private DisplaySecondarySignInParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ DisplaySecondarySignInParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.DisplaySecondarySignIn.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends DisplaySecondarySignInParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams$Success;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Success extends DisplaySecondarySignInParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams$Failure;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplaySecondarySignInParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "errorType", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getErrorType", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Failure extends DisplaySecondarySignInParams {
            public static final int $stable = 0;

            @NotNull
            private final String errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str2, "errorType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.errorType = str2;
            }

            @NotNull
            public final String getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, (i & 8) != 0 ? "user" : str2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams$Begin;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class DisplayTutorialParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ DisplayTutorialParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private DisplayTutorialParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ DisplayTutorialParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.DisplayTutorial.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$DisplayTutorialParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends DisplayTutorialParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "clientSettingsRequestFailed", "facilityDetails", "locationServicesOff", "preciseLocationOff", "notInRange", "service", "user", "notFound", "maxQuantityReached", "alcoholOrTobacco", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum ErrorType {
        Default,
        clientSettingsRequestFailed,
        facilityDetails,
        locationServicesOff,
        preciseLocationOff,
        notInRange,
        service,
        user,
        notFound,
        maxQuantityReached,
        alcoholOrTobacco;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams$Failure;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams$Success;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class InitializationParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ InitializationParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private InitializationParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ InitializationParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.Initialization.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "storeName", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getStoreName", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends InitializationParams {
            public static final int $stable = 0;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            @Nullable
            private final String storeName;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.storeName = str;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            public final String getStoreName() {
                return this.storeName;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams$Failure;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "errorType", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getErrorType", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Failure extends InitializationParams {
            public static final int $stable = 0;

            @Nullable
            private final String errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.errorType = str2;
            }

            @Nullable
            public final String getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams$Success;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "storeName", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getStoreName", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Success extends InitializationParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            @Nullable
            private final String storeName;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.storeName = str2;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            public final String getStoreName() {
                return this.storeName;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams$Begin;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class ScanItemParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ ScanItemParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ScanItemParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ScanItemParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.ScanItem.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams$Begin;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder$ScanItemParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends ScanItemParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }
    }

    void addToCart(@NotNull AddToCartParams params);

    void checkOut(@NotNull CheckoutParams params);

    void displaySecondarySignIn(@NotNull DisplaySecondarySignInParams params);

    void displayTutorial(@NotNull DisplayTutorialParams params);

    void initialization(@NotNull InitializationParams params);

    void scanItem(@NotNull ScanItemParams params);
}
