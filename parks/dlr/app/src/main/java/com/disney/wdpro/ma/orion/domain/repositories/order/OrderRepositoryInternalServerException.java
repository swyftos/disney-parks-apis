package com.disney.wdpro.ma.orion.domain.repositories.order;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrderRepositoryInternalServerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderRepositoryInternalServerException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public OrderRepositoryInternalServerException() {
        String str = null;
        this(str, 1, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderRepositoryInternalServerException(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
    }

    public /* synthetic */ OrderRepositoryInternalServerException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Internal Server Error" : str);
    }
}
