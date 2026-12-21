package p157lb;

import Ka.a;
import java.util.Iterator;
import p130jb.f;
import p130jb.j;
import p130jb.m;
import p130jb.n;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Llb/G;", "Llb/H0;", "", "name", "", "elementsCount", "<init>", "(Ljava/lang/String;I)V", "index", "Ljb/f;", "g", "(I)Ljb/f;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "Ljb/m;", "m", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "", "n", "Lza/k;", "z", "()[Ljb/f;", "elementDescriptors", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G extends H0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final m kind;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final k elementDescriptors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(final String name, final int i10) {
        super(name, null, i10, 2, null);
        C4448t.f(name, "name");
        this.kind = m.b.f37702a;
        this.elementDescriptors = l.a(new a() { // from class: lb.F
            @Override // Ka.a
            public final Object invoke() {
                return G.y(i10, name, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f[] y(int i10, String str, G g10) {
        f[] fVarArr = new f[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fVarArr[i11] = p130jb.l.e(str + '.' + g10.e(i11), n.d.f37706a, new f[0], null, 8, null);
        }
        return fVarArr;
    }

    private final f[] z() {
        return (f[]) this.elementDescriptors.getValue();
    }

    @Override // p157lb.H0
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof f)) {
            return false;
        }
        f fVar = (f) other;
        return fVar.getKind() == m.b.f37702a && C4448t.a(getSerialName(), fVar.getSerialName()) && C4448t.a(B0.a(this), B0.a(fVar));
    }

    @Override // p157lb.H0, p130jb.f
    public f g(int index) {
        return z()[index];
    }

    @Override // p157lb.H0, p130jb.f
    public m getKind() {
        return this.kind;
    }

    @Override // p157lb.H0
    public int hashCode() {
        int iHashCode = getSerialName().hashCode();
        Iterator<String> it = j.b(this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            int i10 = iHashCode2 * 31;
            String next = it.next();
            iHashCode2 = i10 + (next != null ? next.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // p157lb.H0
    public String toString() {
        return C4423q.v0(j.b(this), ", ", getSerialName() + '(', ")", 0, null, null, 56, null);
    }
}
