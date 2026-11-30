package com.disney.wdpro.ma.support.core.result;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/core/result/NetworkStatusException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "statusCode", OppStringUtils.EMPTY_STRING, "message", OppStringUtils.EMPTY_STRING, "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getMessage", "()Ljava/lang/String;", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkStatusException extends Exception {

    @NotNull
    private final String message;
    private final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkStatusException(int i, @NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
        this.statusCode = i;
        this.message = str;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NetworkStatusException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            str = "Unexpected status code: " + i;
        }
        this(i, str);
    }
}
