package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;", C4Constants.LogDomain.DEFAULT, "name", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "ApplyVoucher", "ViewAppliedVoucher", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint$ApplyVoucher;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint$ViewAppliedVoucher;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class VoucherInfoEntryPoint {
    public static final int $stable = 0;
    private final String name;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint$ApplyVoucher;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ApplyVoucher extends VoucherInfoEntryPoint {
        public static final int $stable = 0;
        public static final ApplyVoucher INSTANCE = new ApplyVoucher();

        private ApplyVoucher() {
            super("APPLY_VOUCHER", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint$ViewAppliedVoucher;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewAppliedVoucher extends VoucherInfoEntryPoint {
        public static final int $stable = 0;
        public static final ViewAppliedVoucher INSTANCE = new ViewAppliedVoucher();

        private ViewAppliedVoucher() {
            super("VIEW_APPLIED_VOUCHER", null);
        }
    }

    public /* synthetic */ VoucherInfoEntryPoint(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getName() {
        return this.name;
    }

    private VoucherInfoEntryPoint(String str) {
        this.name = str;
    }
}
