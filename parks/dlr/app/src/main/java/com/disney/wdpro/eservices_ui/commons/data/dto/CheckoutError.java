package com.disney.wdpro.eservices_ui.commons.data.dto;

import com.disney.wdpro.httpclient.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0097\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutError;", "Lcom/disney/wdpro/httpclient/i0;", "", "errorCode", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorCode", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckoutError extends i0 {

    @Nullable
    private final String errorCode;

    public CheckoutError(@Nullable String str) {
        this.errorCode = str;
    }

    public static /* synthetic */ CheckoutError copy$default(CheckoutError checkoutError, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = checkoutError.getErrorCode();
        }
        return checkoutError.copy(str);
    }

    @Nullable
    public final String component1() {
        return getErrorCode();
    }

    @NotNull
    public final CheckoutError copy(@Nullable String errorCode) {
        return new CheckoutError(errorCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckoutError) && Intrinsics.areEqual(getErrorCode(), ((CheckoutError) other).getErrorCode());
    }

    @Nullable
    public String getErrorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        if (getErrorCode() == null) {
            return 0;
        }
        return getErrorCode().hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutError(errorCode=" + getErrorCode() + ")";
    }
}
