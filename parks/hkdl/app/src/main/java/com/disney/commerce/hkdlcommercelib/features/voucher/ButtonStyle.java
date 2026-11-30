package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle;", C4Constants.LogDomain.DEFAULT, "buttonBorderColorRes", C4Constants.LogDomain.DEFAULT, "buttonColorRes", "buttonColorDisabledRes", "buttonTextColorRes", "<init>", "(IIII)V", "getButtonBorderColorRes", "()I", "getButtonColorRes", "getButtonColorDisabledRes", "getButtonTextColorRes", "Primary", "Secondary", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle$Primary;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle$Secondary;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ButtonStyle {
    public static final int $stable = 0;
    private final int buttonBorderColorRes;
    private final int buttonColorDisabledRes;
    private final int buttonColorRes;
    private final int buttonTextColorRes;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle$Primary;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Primary extends ButtonStyle {
        public static final int $stable = 0;
        public static final Primary INSTANCE = new Primary();

        /* JADX WARN: Illegal instructions before constructor call */
        private Primary() {
            int i = j70.c.hyperion_blue_700;
            super(i, i, j70.c.hyperion_blue_300, j70.c.white, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle$Secondary;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Secondary extends ButtonStyle {
        public static final int $stable = 0;
        public static final Secondary INSTANCE = new Secondary();

        /* JADX WARN: Illegal instructions before constructor call */
        private Secondary() {
            int i = j70.c.hyperion_blue_700;
            super(i, j70.c.white, j70.c.hyperion_blue_300, i, null);
        }
    }

    public /* synthetic */ ButtonStyle(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4);
    }

    public final int getButtonBorderColorRes() {
        return this.buttonBorderColorRes;
    }

    public final int getButtonColorDisabledRes() {
        return this.buttonColorDisabledRes;
    }

    public final int getButtonColorRes() {
        return this.buttonColorRes;
    }

    public final int getButtonTextColorRes() {
        return this.buttonTextColorRes;
    }

    private ButtonStyle(int i, int i2, int i3, int i4) {
        this.buttonBorderColorRes = i;
        this.buttonColorRes = i2;
        this.buttonColorDisabledRes = i3;
        this.buttonTextColorRes = i4;
    }
}
