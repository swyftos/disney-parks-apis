package p039cb;

import Ca.i;
import Xa.L;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: cb.d, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcb/d;", "LXa/L;", "LCa/i;", "context", "<init>", "(LCa/i;)V", "", "toString", "()Ljava/lang/String;", "a", "LCa/i;", "getCoroutineContext", "()LCa/i;", "coroutineContext", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoroutineScope implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i coroutineContext;

    public CoroutineScope(i iVar) {
        this.coroutineContext = iVar;
    }

    @Override // Xa.L
    public i getCoroutineContext() {
        return this.coroutineContext;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
