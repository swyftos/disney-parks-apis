package rp0;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends Exception {
    private List<b.a> a;
    private k b;

    public c(String str, List<b.a> list, k kVar) {
        super(str);
        List list2 = Collections.EMPTY_LIST;
        this.a = list;
        this.b = kVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.getMessage());
        if (!this.a.isEmpty()) {
            sb.append(" Additional details: ");
            sb.append(this.a);
        }
        return sb.toString();
    }

    public c(String str, b.a aVar, Throwable th, k kVar) {
        super(str, th);
        this.a = Collections.EMPTY_LIST;
        this.b = kVar;
        this.a = Collections.singletonList(aVar);
    }
}
