package j7;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface v {
    public static final v a = new v() { // from class: j7.u
        @Override // j7.v
        public final q[] createExtractors() {
            return v.d();
        }
    };

    static /* synthetic */ q[] d() {
        return new q[0];
    }

    default v a(g8.s.a aVar) {
        return this;
    }

    @Deprecated
    default v b(boolean z) {
        return this;
    }

    default v c(int i) {
        return this;
    }

    q[] createExtractors();

    default q[] createExtractors(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }
}
