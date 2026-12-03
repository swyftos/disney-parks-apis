package p035lb;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p028jb.m;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\rR \u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b\u001f\u0010)R\u0014\u0010,\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010+R\u0014\u00100\u001a\u00020-8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\b8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u0010+R\u0014\u00103\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b2\u0010\u0010R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Llb/Q0;", "Ljb/f;", "Llb/n;", "original", "<init>", "(Ljb/f;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "index", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "f", "(I)Ljava/util/List;", "g", "(I)Ljb/f;", "i", "(I)Z", "a", "Ljb/f;", "j", "()Ljb/f;", "b", "Ljava/lang/String;", "h", "serialName", "", "Ljava/util/Set;", "()Ljava/util/Set;", "serialNames", "()Z", "isNullable", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "isInline", "d", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Q0 implements f, InterfaceC1389n {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f original;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String serialName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set<String> serialNames;

    public Q0(f original) {
        C1346t.f(original, "original");
        this.original = original;
        this.serialName = original.getSerialName() + '?';
        this.serialNames = B0.a(original);
    }

    @Override // p035lb.InterfaceC1389n
    public Set<String> a() {
        return this.serialNames;
    }

    @Override // p028jb.f
    public boolean b() {
        return true;
    }

    @Override // p028jb.f
    public int c(String name) {
        C1346t.f(name, "name");
        return this.original.c(name);
    }

    @Override // p028jb.f
    /* JADX INFO: renamed from: d */
    public int getElementsCount() {
        return this.original.getElementsCount();
    }

    @Override // p028jb.f
    public String e(int index) {
        return this.original.e(index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Q0) && C1346t.a(this.original, ((Q0) other).original);
    }

    @Override // p028jb.f
    public List<Annotation> f(int index) {
        return this.original.f(index);
    }

    @Override // p028jb.f
    public f g(int index) {
        return this.original.g(index);
    }

    @Override // p028jb.f
    public List<Annotation> getAnnotations() {
        return this.original.getAnnotations();
    }

    @Override // p028jb.f
    public m getKind() {
        return this.original.getKind();
    }

    @Override // p028jb.f
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getSerialName() {
        return this.serialName;
    }

    public int hashCode() {
        return this.original.hashCode() * 31;
    }

    @Override // p028jb.f
    public boolean i(int index) {
        return this.original.i(index);
    }

    @Override // p028jb.f
    public boolean isInline() {
        return this.original.isInline();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final f getOriginal() {
        return this.original;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.original);
        sb2.append('?');
        return sb2.toString();
    }
}
