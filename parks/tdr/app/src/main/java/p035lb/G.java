package p035lb;

import Ka.a;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p028jb.j;
import p028jb.m;
import p028jb.n;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.k;
import p079za.l;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Llb/G;", "Llb/H0;", "", "name", "", "elementsCount", "<init>", "(Ljava/lang/String;I)V", "index", "Ljb/f;", "g", "(I)Ljb/f;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "Ljb/m;", "m", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "", "n", "Lza/k;", "z", "()[Ljb/f;", "elementDescriptors", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G extends H0 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final m kind;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final k elementDescriptors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(final String name, final int i) {
        super(name, null, i, 2, null);
        C1346t.f(name, "name");
        this.kind = m.b.a;
        this.elementDescriptors = l.a(new a() { // from class: lb.F
            @Override // Ka.a
            public final Object invoke() {
                return G.y(i, name, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f[] y(int i, String str, G g) {
        f[] fVarArr = new f[i];
        for (int i2 = 0; i2 < i; i2++) {
            fVarArr[i2] = p028jb.l.e(str + '.' + g.e(i2), n.d.a, new f[0], null, 8, null);
        }
        return fVarArr;
    }

    private final f[] z() {
        return (f[]) this.elementDescriptors.getValue();
    }

    @Override // p035lb.H0
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof f)) {
            return false;
        }
        f fVar = (f) other;
        return fVar.getKind() == m.b.a && C1346t.a(getSerialName(), fVar.getSerialName()) && C1346t.a(B0.a(this), B0.a(fVar));
    }

    @Override // p035lb.H0, p028jb.f
    public f g(int index) {
        return z()[index];
    }

    @Override // p035lb.H0, p028jb.f
    public m getKind() {
        return this.kind;
    }

    @Override // p035lb.H0
    public int hashCode() {
        int iHashCode = getSerialName().hashCode();
        Iterator<String> it = j.b(this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            int i = iHashCode2 * 31;
            String next = it.next();
            iHashCode2 = i + (next != null ? next.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // p035lb.H0
    public String toString() {
        return C1321q.v0(j.b(this), ", ", getSerialName() + '(', ")", 0, null, null, 56, null);
    }
}
