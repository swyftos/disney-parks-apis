package p023e1;

import B1.r;
import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtractorsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f17164a = new u() { // from class: e1.t
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return u.d();
        }
    };

    static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[0];
    }

    default InterfaceC1161p[] c(Uri uri, Map<String, List<String>> map) {
        return e();
    }

    InterfaceC1161p[] e();

    default u a(r.a aVar) {
        return this;
    }

    @Deprecated
    default u b(boolean z4) {
        return this;
    }
}
