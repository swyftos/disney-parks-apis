package com.disney.wdpro.ma.orion.domain.repositories.order;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrderExpiredException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "statusCode", "", "message", "", "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderExpiredException extends Exception {
    private final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderExpiredException(int i, @NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
        this.statusCode = i;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public /* synthetic */ OrderExpiredException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "Order has Expired" : str);
    }
}
