package dd0;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class f implements e {
    private final String a;
    private final c b;
    private final ConcurrentHashMap<String, j> c;
    private final ConcurrentHashMap<Integer, j> d;

    f(String str, c cVar) {
        this.c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
        this.a = str;
        this.b = cVar;
    }

    private boolean c(int i) {
        List<String> list = b.a().get(Integer.valueOf(i));
        return list.size() == 1 && "001".equals(list.get(0));
    }

    @Override // dd0.e
    public j a(String str) {
        return d.a(str, this.c, this.a, this.b);
    }

    @Override // dd0.e
    public j b(int i) {
        if (c(i)) {
            return d.a(Integer.valueOf(i), this.d, this.a, this.b);
        }
        return null;
    }

    f(c cVar) {
        this("/com/google/i18n/phonenumbers/data/PhoneNumberMetadataProto", cVar);
    }
}
