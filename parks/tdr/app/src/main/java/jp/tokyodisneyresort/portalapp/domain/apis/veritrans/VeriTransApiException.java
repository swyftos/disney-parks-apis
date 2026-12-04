package jp.tokyodisneyresort.portalapp.domain.apis.veritrans;

import I7.VeriTransError;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: VeriTransApiException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/veritrans/VeriTransApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "LI7/d;", "error", "<init>", "(LI7/d;)V", "", "", "errorCodes", "", "b", "([Ljava/lang/String;)Z", "a", "LI7/d;", "()LI7/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VeriTransApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final VeriTransError error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VeriTransApiException(VeriTransError veriTransError) {
        super(veriTransError.getCode());
        t.f(veriTransError, "error");
        this.error = veriTransError;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final VeriTransError getError() {
        return this.error;
    }

    public final boolean b(String... errorCodes) {
        t.f(errorCodes, "errorCodes");
        return j.y(errorCodes, this.error.getCode());
    }
}
