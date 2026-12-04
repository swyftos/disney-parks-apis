package p035lb;

import Ua.s;
import java.lang.annotation.Annotation;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p028jb.m;
import p028jb.n;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionDescriptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010%\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001bR\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0001\u0005*+,-.¨\u0006/"}, d2 = {"Llb/e0;", "Ljb/f;", "elementDescriptor", "<init>", "(Ljb/f;)V", "", "index", "", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "i", "(I)Z", "", "", "f", "(I)Ljava/util/List;", "g", "(I)Ljb/f;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljb/f;", "getElementDescriptor", "()Ljb/f;", "b", "I", "d", "elementsCount", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "Llb/d;", "Llb/e;", "Llb/P;", "Llb/c0;", "Llb/L0;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1372e0 implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f elementDescriptor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int elementsCount;

    public /* synthetic */ AbstractC1372e0(f fVar, C1338k c1338k) {
        this(fVar);
    }

    @Override // p028jb.f
    public int c(String name) {
        C1346t.f(name, "name");
        Integer numP = s.p(name);
        if (numP != null) {
            return numP.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid list index");
    }

    @Override // p028jb.f
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getElementsCount() {
        return this.elementsCount;
    }

    @Override // p028jb.f
    public String e(int index) {
        return String.valueOf(index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbstractC1372e0)) {
            return false;
        }
        AbstractC1372e0 abstractC1372e0 = (AbstractC1372e0) other;
        return C1346t.a(this.elementDescriptor, abstractC1372e0.elementDescriptor) && C1346t.a(h(), abstractC1372e0.h());
    }

    @Override // p028jb.f
    public List<Annotation> f(int index) {
        if (index >= 0) {
            return C1321q.k();
        }
        throw new IllegalArgumentException(("Illegal index " + index + ", " + h() + " expects only non-negative indices").toString());
    }

    @Override // p028jb.f
    public f g(int index) {
        if (index >= 0) {
            return this.elementDescriptor;
        }
        throw new IllegalArgumentException(("Illegal index " + index + ", " + h() + " expects only non-negative indices").toString());
    }

    @Override // p028jb.f
    public m getKind() {
        return n.b.a;
    }

    public int hashCode() {
        return (this.elementDescriptor.hashCode() * 31) + h().hashCode();
    }

    @Override // p028jb.f
    public boolean i(int index) {
        if (index >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + index + ", " + h() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return h() + '(' + this.elementDescriptor + ')';
    }

    private AbstractC1372e0(f fVar) {
        this.elementDescriptor = fVar;
        this.elementsCount = 1;
    }
}
