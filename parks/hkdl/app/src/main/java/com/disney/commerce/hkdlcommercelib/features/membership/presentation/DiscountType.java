package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/DiscountType;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Membership", "Voucher", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/DiscountType$Membership;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/DiscountType$Voucher;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class DiscountType {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/DiscountType$Membership;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/DiscountType;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Membership extends DiscountType {
        public static final int $stable = 0;
        public static final Membership INSTANCE = new Membership();

        private Membership() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/DiscountType$Voucher;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/DiscountType;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Voucher extends DiscountType {
        public static final int $stable = 0;
        public static final Voucher INSTANCE = new Voucher();

        private Voucher() {
            super(null);
        }
    }

    public /* synthetic */ DiscountType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DiscountType() {
    }
}
