package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;
import p038mb.C1416c;
import p038mb.h;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Lnb/z;", "Lnb/c;", "Lmb/b;", "json", "Lmb/c;", "value", "<init>", "(Lmb/b;Lmb/c;)V", "Ljb/f;", "descriptor", "", "index", "", "g0", "(Ljb/f;I)Ljava/lang/String;", "tag", "Lmb/h;", "m0", "(Ljava/lang/String;)Lmb/h;", "u", "(Ljb/f;)I", "h", "Lmb/c;", "D0", "()Lmb/c;", "i", "I", "size", "j", "currentIndex", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class z extends AbstractC1446c {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final C1416c value;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int currentIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AbstractC1415b json, C1416c value) {
        super(json, value, null, 4, null);
        C1346t.f(json, "json");
        C1346t.f(value, "value");
        this.value = value;
        this.size = getValue().size();
        this.currentIndex = -1;
    }

    @Override // p041nb.AbstractC1446c
    /* JADX INFO: renamed from: D0, reason: from getter */
    public C1416c getValue() {
        return this.value;
    }

    @Override // p035lb.AbstractC1392o0
    protected String g0(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return String.valueOf(index);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p041nb.AbstractC1446c
    public h m0(String tag) {
        C1346t.f(tag, "tag");
        return getValue().get(Integer.parseInt(tag));
    }

    @Override // p031kb.c
    public int u(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        int i = this.currentIndex;
        if (i >= this.size - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.currentIndex = i2;
        return i2;
    }
}
