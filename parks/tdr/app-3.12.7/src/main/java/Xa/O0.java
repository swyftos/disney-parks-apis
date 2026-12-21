package Xa;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LXa/O0;", "LXa/C0;", "LCa/e;", "Lza/G;", "continuation", "<init>", "(LCa/e;)V", "", "cause", "x", "(Ljava/lang/Throwable;)V", "e", "LCa/e;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class O0 extends C0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Ca.e<p337za.G> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public O0(Ca.e<? super p337za.G> eVar) {
        this.continuation = eVar;
    }

    @Override // Xa.C0
    public boolean w() {
        return false;
    }

    @Override // Xa.C0
    public void x(Throwable cause) {
        Ca.e<p337za.G> eVar = this.continuation;
        p337za.r.Companion companion = p337za.r.INSTANCE;
        eVar.resumeWith(p337za.r.b(p337za.G.f62060a));
    }
}
