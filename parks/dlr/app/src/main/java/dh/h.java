package dh;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public interface h {

    @Deprecated
    public static final h a = new a();
    public static final h b = new j.a().a();

    class a implements h {
        a() {
        }

        @Override // dh.h
        public Map<String, String> a() {
            return Collections.EMPTY_MAP;
        }
    }

    Map<String, String> a();
}
