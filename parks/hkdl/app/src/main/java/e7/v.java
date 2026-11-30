package e7;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface v {
    public static final v a = new v() { // from class: e7.u
        @Override // e7.v
        public final q[] e() {
            return v.f();
        }
    };

    static /* synthetic */ q[] f() {
        return new q[0];
    }

    default v a(b8.s.a aVar) {
        return this;
    }

    @Deprecated
    default v b(boolean z) {
        return this;
    }

    default v c(int i) {
        return this;
    }

    default q[] d(Uri uri, Map<String, List<String>> map) {
        return e();
    }

    q[] e();
}
