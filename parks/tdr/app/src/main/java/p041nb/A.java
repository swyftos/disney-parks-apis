package p041nb;

import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;
import p038mb.h;
import p038mb.i;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, d2 = {"Lnb/A;", "Lnb/y;", "Lmb/b;", "json", "Lmb/A;", "value", "<init>", "(Lmb/b;Lmb/A;)V", "Ljb/f;", "descriptor", "", "index", "", "g0", "(Ljb/f;I)Ljava/lang/String;", "u", "(Ljb/f;)I", "tag", "Lmb/h;", "m0", "(Ljava/lang/String;)Lmb/h;", "Lza/G;", "d", "(Ljb/f;)V", "l", "Lmb/A;", "F0", "()Lmb/A;", "", "m", "Ljava/util/List;", "keys", "n", "I", "size", "o", "position", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class A extends y {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final p038mb.A value;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final List<String> keys;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(AbstractC1415b json, p038mb.A value) {
        super(json, value, null, null, 12, null);
        C1346t.f(json, "json");
        C1346t.f(value, "value");
        this.value = value;
        List<String> listC1 = C1321q.c1(A0().keySet());
        this.keys = listC1;
        this.size = listC1.size() * 2;
        this.position = -1;
    }

    @Override // p041nb.y, p041nb.AbstractC1446c
    /* JADX INFO: renamed from: F0, reason: from getter and merged with bridge method [inline-methods] */
    public p038mb.A getValue() {
        return this.value;
    }

    @Override // p041nb.y, p041nb.AbstractC1446c, p031kb.c
    public void d(f descriptor) {
        C1346t.f(descriptor, "descriptor");
    }

    @Override // p041nb.y, p035lb.AbstractC1392o0
    protected String g0(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return this.keys.get(index / 2);
    }

    @Override // p041nb.y, p041nb.AbstractC1446c
    protected h m0(String tag) {
        C1346t.f(tag, "tag");
        return this.position % 2 == 0 ? i.a(tag) : (h) M.i(A0(), tag);
    }

    @Override // p041nb.y, p031kb.c
    public int u(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        int i = this.position;
        if (i >= this.size - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.position = i2;
        return i2;
    }
}
