package ah;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface i {

    @Deprecated
    public static final i a = new a();
    public static final i b = new k.a().a();

    class a implements i {
        a() {
        }

        @Override // ah.i
        public Map<String, String> a() {
            return Collections.EMPTY_MAP;
        }
    }

    Map<String, String> a();
}
