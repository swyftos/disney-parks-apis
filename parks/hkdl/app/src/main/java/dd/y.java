package dd;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class y implements a0 {
    Map<String, z<?>> a = new HashMap();

    @Override // dd.a0
    public Object a(String str, Object obj) {
        z<?> zVar = this.a.get(str);
        return zVar == null ? obj : zVar.a(obj);
    }

    public void b(String str, z<?> zVar) {
        this.a.put(str, zVar);
    }
}
