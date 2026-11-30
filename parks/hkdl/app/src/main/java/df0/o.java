package df0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.Headers;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class o implements n {
    private static final n b = new o(Collections.EMPTY_LIST);
    private final List<n.a> a;

    private o(List<n.a> list) {
        this.a = list;
    }

    static n a(Headers headers) {
        if (headers == null || headers.size() == 0) {
            return b;
        }
        ArrayList arrayList = new ArrayList(headers.size());
        for (int i = 0; i < headers.size(); i++) {
            arrayList.add(new n.a(headers.name(i), headers.value(i)));
        }
        return new o(Collections.unmodifiableList(arrayList));
    }

    public String toString() {
        return "ResponseHeaders(" + this.a.size() + " headers)";
    }
}
