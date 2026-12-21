package Xa;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LXa/C0;", "Lcb/n;", "LXa/e0;", "LXa/u0;", "<init>", "()V", "Lza/G;", "g", "", "toString", "()Ljava/lang/String;", "", "cause", "x", "(Ljava/lang/Throwable;)V", "LXa/D0;", "d", "LXa/D0;", "v", "()LXa/D0;", "y", "(LXa/D0;)V", "job", "", "w", "()Z", "onCancelling", "a", "isActive", "LXa/I0;", "c", "()LXa/I0;", "list", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class C0 extends p039cb.n implements InterfaceC2046e0, InterfaceC2077u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public D0 job;

    @Override // Xa.InterfaceC2077u0
    /* JADX INFO: renamed from: a */
    public boolean getIsActive() {
        return true;
    }

    @Override // Xa.InterfaceC2077u0
    /* JADX INFO: renamed from: c */
    public I0 getList() {
        return null;
    }

    @Override // Xa.InterfaceC2046e0
    public void g() {
        v().x0(this);
    }

    @Override // p039cb.n
    public String toString() {
        return P.a(this) + '@' + P.b(this) + "[job@" + P.b(v()) + ']';
    }

    public final D0 v() {
        D0 d10 = this.job;
        if (d10 != null) {
            return d10;
        }
        C4448t.w("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable cause);

    public final void y(D0 d10) {
        this.job = d10;
    }
}
