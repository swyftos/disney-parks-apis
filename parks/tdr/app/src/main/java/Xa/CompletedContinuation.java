package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Xa.z, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BW\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013Jh\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R.\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0011\u0010(\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b#\u0010'¨\u0006)"}, d2 = {"LXa/z;", "R", "", "result", "LXa/k;", "cancelHandler", "Lkotlin/Function3;", "", "LCa/i;", "Lza/G;", "onCancellation", "idempotentResume", "cancelCause", "<init>", "(Ljava/lang/Object;LXa/k;LKa/q;Ljava/lang/Object;Ljava/lang/Throwable;)V", "LXa/n;", "cont", "cause", "d", "(LXa/n;Ljava/lang/Throwable;)V", "a", "(Ljava/lang/Object;LXa/k;LKa/q;Ljava/lang/Object;Ljava/lang/Throwable;)LXa/z;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "b", "LXa/k;", "c", "LKa/q;", "e", "Ljava/lang/Throwable;", "()Z", "cancelled", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final /* data */ class CompletedContinuation<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final R result;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC0544k cancelHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Ka.q<Throwable, R, Ca.i, p079za.G> onCancellation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Object idempotentResume;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Throwable cancelCause;

    /* JADX WARN: Multi-variable type inference failed */
    public CompletedContinuation(R r, InterfaceC0544k interfaceC0544k, Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> qVar, Object obj, Throwable th) {
        this.result = r;
        this.cancelHandler = interfaceC0544k;
        this.onCancellation = qVar;
        this.idempotentResume = obj;
        this.cancelCause = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompletedContinuation b(CompletedContinuation completedContinuation, Object obj, InterfaceC0544k interfaceC0544k, Ka.q qVar, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = completedContinuation.result;
        }
        if ((i & 2) != 0) {
            interfaceC0544k = completedContinuation.cancelHandler;
        }
        if ((i & 4) != 0) {
            qVar = completedContinuation.onCancellation;
        }
        if ((i & 8) != 0) {
            obj2 = completedContinuation.idempotentResume;
        }
        if ((i & 16) != 0) {
            th = completedContinuation.cancelCause;
        }
        Throwable th2 = th;
        Ka.q qVar2 = qVar;
        return completedContinuation.a(obj, interfaceC0544k, qVar2, obj2, th2);
    }

    public final CompletedContinuation<R> a(R result, InterfaceC0544k cancelHandler, Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> onCancellation, Object idempotentResume, Throwable cancelCause) {
        return new CompletedContinuation<>(result, cancelHandler, onCancellation, idempotentResume, cancelCause);
    }

    public final boolean c() {
        return this.cancelCause != null;
    }

    public final void d(C0550n<?> cont, Throwable cause) {
        InterfaceC0544k interfaceC0544k = this.cancelHandler;
        if (interfaceC0544k != null) {
            cont.n(interfaceC0544k, cause);
        }
        Ka.q<Throwable, R, Ca.i, p079za.G> qVar = this.onCancellation;
        if (qVar != null) {
            cont.p(qVar, cause, this.result);
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletedContinuation)) {
            return false;
        }
        CompletedContinuation completedContinuation = (CompletedContinuation) other;
        return C1346t.a(this.result, completedContinuation.result) && C1346t.a(this.cancelHandler, completedContinuation.cancelHandler) && C1346t.a(this.onCancellation, completedContinuation.onCancellation) && C1346t.a(this.idempotentResume, completedContinuation.idempotentResume) && C1346t.a(this.cancelCause, completedContinuation.cancelCause);
    }

    public int hashCode() {
        R r = this.result;
        int iHashCode = (r == null ? 0 : r.hashCode()) * 31;
        InterfaceC0544k interfaceC0544k = this.cancelHandler;
        int iHashCode2 = (iHashCode + (interfaceC0544k == null ? 0 : interfaceC0544k.hashCode())) * 31;
        Ka.q<Throwable, R, Ca.i, p079za.G> qVar = this.onCancellation;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj = this.idempotentResume;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th = this.cancelCause;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.result + ", cancelHandler=" + this.cancelHandler + ", onCancellation=" + this.onCancellation + ", idempotentResume=" + this.idempotentResume + ", cancelCause=" + this.cancelCause + ')';
    }

    public /* synthetic */ CompletedContinuation(Object obj, InterfaceC0544k interfaceC0544k, Ka.q qVar, Object obj2, Throwable th, int i, C1338k c1338k) {
        this(obj, (i & 2) != 0 ? null : interfaceC0544k, (i & 4) != 0 ? null : qVar, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
