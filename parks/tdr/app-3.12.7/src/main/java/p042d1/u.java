package p042d1;

import A1.r;
import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtractorsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f32671a = new u() { // from class: d1.t
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return u.d();
        }
    };

    static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[0];
    }

    default InterfaceC3281p[] c(Uri uri, Map<String, List<String>> map) {
        return e();
    }

    InterfaceC3281p[] e();

    default u a(r.a aVar) {
        return this;
    }

    @Deprecated
    default u b(boolean z10) {
        return this;
    }
}
