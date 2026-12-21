package Xa;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LXa/t;", "LXa/C0;", "LXa/p;", "child", "<init>", "(LXa/p;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "e", "LXa/p;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C2074t extends C0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final C2067p<?> child;

    public C2074t(C2067p<?> c2067p) {
        this.child = c2067p;
    }

    @Override // Xa.C0
    public boolean w() {
        return true;
    }

    @Override // Xa.C0
    public void x(Throwable cause) {
        C2067p<?> c2067p = this.child;
        c2067p.N(c2067p.y(v()));
    }
}
