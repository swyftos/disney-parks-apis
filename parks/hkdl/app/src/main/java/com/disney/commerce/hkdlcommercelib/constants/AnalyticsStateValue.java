package com.disney.commerce.hkdlcommercelib.constants;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0014\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0014\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./¨\u00060"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", C4Constants.LogDomain.DEFAULT, "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Value", "Tools", "OnePlatform", "Menu", "ItemDetail", "ItemModify", "Order", "Checkout", "Confirmation", "Pending", "PaymentFailed", "ProductUnavailable", "RefundRequested", "PaymentCancelled", "PaymentPartiallyFailed", "Voucher", "Manual", "Scan", "RedeemableVouchers", "SystemError", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Checkout;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Confirmation;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$ItemDetail;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$ItemModify;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Manual;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Menu;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$OnePlatform;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Order;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$PaymentCancelled;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$PaymentFailed;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$PaymentPartiallyFailed;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Pending;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$ProductUnavailable;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$RedeemableVouchers;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$RefundRequested;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Scan;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$SystemError;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Tools;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Value;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Voucher;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class AnalyticsStateValue {
    public static final int $stable = 0;
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Checkout;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Checkout extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Checkout INSTANCE = new Checkout();

        private Checkout() {
            super("checkout", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Confirmation;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Confirmation extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Confirmation INSTANCE = new Confirmation();

        private Confirmation() {
            super("confirmation", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$ItemDetail;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ItemDetail extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final ItemDetail INSTANCE = new ItemDetail();

        private ItemDetail() {
            super("itemdetail", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$ItemModify;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ItemModify extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final ItemModify INSTANCE = new ItemModify();

        private ItemModify() {
            super("itemmodify", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Manual;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Manual extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Manual INSTANCE = new Manual();

        private Manual() {
            super("manual", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Menu;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Menu extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Menu INSTANCE = new Menu();

        private Menu() {
            super("menu", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$OnePlatform;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class OnePlatform extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final OnePlatform INSTANCE = new OnePlatform();

        private OnePlatform() {
            super("oneplatform", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Order;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Order extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Order INSTANCE = new Order();

        private Order() {
            super("order", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$PaymentCancelled;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class PaymentCancelled extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final PaymentCancelled INSTANCE = new PaymentCancelled();

        private PaymentCancelled() {
            super("paymentcancelled", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$PaymentFailed;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class PaymentFailed extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final PaymentFailed INSTANCE = new PaymentFailed();

        private PaymentFailed() {
            super("paymentfailed", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$PaymentPartiallyFailed;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class PaymentPartiallyFailed extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final PaymentPartiallyFailed INSTANCE = new PaymentPartiallyFailed();

        private PaymentPartiallyFailed() {
            super("paymentpartiallyfailed", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Pending;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Pending extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Pending INSTANCE = new Pending();

        private Pending() {
            super("pending", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$ProductUnavailable;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ProductUnavailable extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final ProductUnavailable INSTANCE = new ProductUnavailable();

        private ProductUnavailable() {
            super("productunavailable", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$RedeemableVouchers;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class RedeemableVouchers extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final RedeemableVouchers INSTANCE = new RedeemableVouchers();

        private RedeemableVouchers() {
            super("RedeemableVouchers", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$RefundRequested;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class RefundRequested extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final RefundRequested INSTANCE = new RefundRequested();

        private RefundRequested() {
            super("refundrequested", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Scan;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Scan extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Scan INSTANCE = new Scan();

        private Scan() {
            super("scan", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$SystemError;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class SystemError extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final SystemError INSTANCE = new SystemError();

        private SystemError() {
            super("systemerror", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Tools;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Tools extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Tools INSTANCE = new Tools();

        private Tools() {
            super("tools", null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Value;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "setValue", "applyValue", "newValue", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Value extends AnalyticsStateValue {
        public static final int $stable = 8;
        private String value;

        /* JADX WARN: Illegal instructions before constructor call */
        public Value() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ Value copy$default(Value value, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = value.value;
            }
            return value.copy(str);
        }

        public final Value applyValue(String newValue) {
            if (newValue == null) {
                newValue = C4Constants.LogDomain.DEFAULT;
            }
            setValue(newValue);
            return this;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Value copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Value(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Value) && Intrinsics.areEqual(this.value, ((Value) other).value);
        }

        @Override // com.disney.commerce.hkdlcommercelib.constants.AnalyticsStateValue
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public void setValue(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.value = str;
        }

        public String toString() {
            return "Value(value=" + this.value + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Value(String str) {
            super(C4Constants.LogDomain.DEFAULT, null);
            Intrinsics.checkNotNullParameter(str, "value");
            this.value = str;
        }

        public /* synthetic */ Value(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue$Voucher;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Voucher extends AnalyticsStateValue {
        public static final int $stable = 0;
        public static final Voucher INSTANCE = new Voucher();

        private Voucher() {
            super("voucher", null);
        }
    }

    public /* synthetic */ AnalyticsStateValue(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getValue() {
        return this.value;
    }

    private AnalyticsStateValue(String str) {
        this.value = str;
    }
}
