package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;
import p038mb.h;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnb/v;", "Lnb/c;", "Lmb/b;", "json", "Lmb/h;", "value", "", "polymorphicDiscriminator", "<init>", "(Lmb/b;Lmb/h;Ljava/lang/String;)V", "Ljb/f;", "descriptor", "", "u", "(Ljb/f;)I", "tag", "m0", "(Ljava/lang/String;)Lmb/h;", "h", "Lmb/h;", "A0", "()Lmb/h;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class v extends AbstractC1446c {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final h value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AbstractC1415b json, h value, String str) {
        super(json, value, str, null);
        C1346t.f(json, "json");
        C1346t.f(value, "value");
        this.value = value;
        d0("primitive");
    }

    @Override // p041nb.AbstractC1446c
    /* JADX INFO: renamed from: A0, reason: from getter */
    public h getValue() {
        return this.value;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p041nb.AbstractC1446c
    public h m0(String tag) {
        C1346t.f(tag, "tag");
        if (tag == "primitive") {
            return getValue();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // p031kb.c
    public int u(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        return 0;
    }
}
