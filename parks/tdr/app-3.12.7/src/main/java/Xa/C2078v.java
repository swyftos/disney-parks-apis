package Xa;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LXa/v;", "LXa/C0;", "LXa/u;", "LXa/w;", "childJob", "<init>", "(LXa/w;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "", "b", "(Ljava/lang/Throwable;)Z", "e", "LXa/w;", "LXa/y0;", "getParent", "()LXa/y0;", "parent", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C2078v extends C0 implements InterfaceC2076u {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final InterfaceC2080w childJob;

    public C2078v(InterfaceC2080w interfaceC2080w) {
        this.childJob = interfaceC2080w;
    }

    @Override // Xa.InterfaceC2076u
    public boolean b(Throwable cause) {
        return v().C(cause);
    }

    @Override // Xa.InterfaceC2076u
    public InterfaceC2085y0 getParent() {
        return v();
    }

    @Override // Xa.C0
    public boolean w() {
        return true;
    }

    @Override // Xa.C0
    public void x(Throwable cause) {
        this.childJob.N0(v());
    }
}
