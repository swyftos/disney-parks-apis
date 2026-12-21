package Xa;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, d2 = {"LXa/z0;", "LXa/D0;", "LXa/A;", "LXa/y0;", "parent", "<init>", "(LXa/y0;)V", "", "O0", "()Z", "c", "Z", "O", "handlesException", "P", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C2087z0 extends D0 implements A {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean handlesException;

    public C2087z0(InterfaceC2085y0 interfaceC2085y0) {
        super(true);
        e0(interfaceC2085y0);
        this.handlesException = O0();
    }

    private final boolean O0() {
        D0 d0V;
        InterfaceC2076u interfaceC2076uV = V();
        C2078v c2078v = interfaceC2076uV instanceof C2078v ? (C2078v) interfaceC2076uV : null;
        if (c2078v != null && (d0V = c2078v.v()) != null) {
            while (!d0V.getHandlesException()) {
                InterfaceC2076u interfaceC2076uV2 = d0V.V();
                C2078v c2078v2 = interfaceC2076uV2 instanceof C2078v ? (C2078v) interfaceC2076uV2 : null;
                if (c2078v2 == null || (d0V = c2078v2.v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // Xa.D0
    /* JADX INFO: renamed from: O, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // Xa.D0
    public boolean P() {
        return true;
    }
}
