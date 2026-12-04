package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;

/* JADX INFO: renamed from: nb.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, d2 = {"Lnb/k;", "Lnb/h;", "Lnb/o;", "writer", "Lmb/b;", "json", "<init>", "(Lnb/o;Lmb/b;)V", "Lza/G;", "b", "()V", "q", "c", "d", "p", "Lmb/b;", "", "I", "level", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1454k extends C1451h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AbstractC1415b json;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int level;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1454k(o writer, AbstractC1415b json) {
        super(writer);
        C1346t.f(writer, "writer");
        C1346t.f(json, "json");
        this.json = json;
    }

    @Override // p041nb.C1451h
    public void b() {
        o(true);
        this.level++;
    }

    @Override // p041nb.C1451h
    public void c() {
        o(false);
        k("\n");
        int i = this.level;
        for (int i2 = 0; i2 < i; i2++) {
            k(this.json.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override // p041nb.C1451h
    public void d() {
        if (getWritingFirst()) {
            o(false);
        } else {
            c();
        }
    }

    @Override // p041nb.C1451h
    public void p() {
        f(' ');
    }

    @Override // p041nb.C1451h
    public void q() {
        this.level--;
    }
}
