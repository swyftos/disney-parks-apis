package V7;

import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.E, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001b"}, d2 = {"LV7/E;", "LW7/c;", "LV7/C;", "apiCall", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(LV7/C;Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "LV7/C;", "a", "()LV7/C;", "c", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupApiCallResult extends W7.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final C apiCall;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception exception;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartupApiCallResult(C apiCall, Exception exc) {
        super(C4423q.e(exc));
        C4448t.f(apiCall, "apiCall");
        this.apiCall = apiCall;
        this.exception = exc;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C getApiCall() {
        return this.apiCall;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupApiCallResult)) {
            return false;
        }
        StartupApiCallResult startupApiCallResult = (StartupApiCallResult) other;
        return this.apiCall == startupApiCallResult.apiCall && C4448t.a(this.exception, startupApiCallResult.exception);
    }

    public int hashCode() {
        int iHashCode = this.apiCall.hashCode() * 31;
        Exception exc = this.exception;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    public String toString() {
        return "StartupApiCallResult(apiCall=" + this.apiCall + ", exception=" + this.exception + ")";
    }
}
