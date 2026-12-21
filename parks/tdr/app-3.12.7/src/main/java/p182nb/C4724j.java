package p182nb;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.B;
import p337za.E;
import p337za.x;
import p337za.z;

/* JADX INFO: renamed from: nb.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnb/j;", "Lnb/h;", "Lnb/o;", "writer", "", "forceQuoting", "<init>", "(Lnb/o;Z)V", "", "v", "Lza/G;", "i", "(I)V", "", "j", "(J)V", "", "e", "(B)V", "", "l", "(S)V", "c", "Z", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4724j extends C4722h {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean forceQuoting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4724j(o writer, boolean z10) {
        super(writer);
        C4448t.f(writer, "writer");
        this.forceQuoting = z10;
    }

    @Override // p182nb.C4722h
    public void e(byte v10) {
        boolean z10 = this.forceQuoting;
        String strJ = x.j(x.b(v10));
        if (z10) {
            n(strJ);
        } else {
            k(strJ);
        }
    }

    @Override // p182nb.C4722h
    public void i(int v10) {
        boolean z10 = this.forceQuoting;
        String unsignedString = Integer.toUnsignedString(z.b(v10));
        if (z10) {
            n(unsignedString);
        } else {
            k(unsignedString);
        }
    }

    @Override // p182nb.C4722h
    public void j(long v10) {
        boolean z10 = this.forceQuoting;
        String unsignedString = Long.toUnsignedString(B.b(v10));
        if (z10) {
            n(unsignedString);
        } else {
            k(unsignedString);
        }
    }

    @Override // p182nb.C4722h
    public void l(short v10) {
        boolean z10 = this.forceQuoting;
        String strJ = E.j(E.b(v10));
        if (z10) {
            n(strJ);
        } else {
            k(strJ);
        }
    }
}
