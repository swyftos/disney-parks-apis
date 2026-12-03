package jp.tokyodisneyresort.portalapp.domain.apis.exceptions;

import O7.APIError;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ApiException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "LO7/a;", "errors", "<init>", "(Ljava/util/List;)V", "", "", "errorCodes", "", "c", "([Ljava/lang/String;)Z", "errorCode", "value", "d", "(Ljava/lang/String;Ljava/lang/String;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "()LO7/a;", "error", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List<APIError> errors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiException(List<APIError> list) {
        super(((APIError) q.l0(list)).getCode());
        t.f(list, "errors");
        this.errors = list;
    }

    public final APIError a() {
        return (APIError) q.l0(this.errors);
    }

    public final List<APIError> b() {
        return this.errors;
    }

    public final boolean c(String... errorCodes) {
        t.f(errorCodes, "errorCodes");
        Iterator<T> it = this.errors.iterator();
        while (it.hasNext()) {
            if (j.y(errorCodes, ((APIError) it.next()).getCode())) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(String errorCode, String value) {
        t.f(errorCode, "errorCode");
        t.f(value, "value");
        List<APIError> list = this.errors;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (APIError aPIError : list) {
            if (t.a(aPIError.getCode(), errorCode) && t.a(aPIError.getValue(), value)) {
                return true;
            }
        }
        return false;
    }
}
