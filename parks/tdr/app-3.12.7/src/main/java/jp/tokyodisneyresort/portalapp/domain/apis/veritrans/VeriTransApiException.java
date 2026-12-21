package jp.tokyodisneyresort.portalapp.domain.apis.veritrans;

import F7.VeriTransError;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: VeriTransApiException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/veritrans/VeriTransApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "LF7/d;", "error", "<init>", "(LF7/d;)V", "", "", "errorCodes", "", "b", "([Ljava/lang/String;)Z", "a", "LF7/d;", "()LF7/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VeriTransApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final VeriTransError error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VeriTransApiException(VeriTransError error) {
        super(error.getCode());
        C4448t.f(error, "error");
        this.error = error;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final VeriTransError getError() {
        return this.error;
    }

    public final boolean b(String... errorCodes) {
        C4448t.f(errorCodes, "errorCodes");
        return C4416j.y(errorCodes, this.error.getCode());
    }
}
