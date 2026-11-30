package hb0;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
abstract class h {
    h() {
    }

    abstract h a(int i);

    abstract h b(Map map);

    abstract i c();

    abstract Map d();

    final i e() {
        b(Collections.unmodifiableMap(d()));
        return c();
    }
}
