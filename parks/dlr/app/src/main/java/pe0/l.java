package pe0;

import java.util.Collections;
import java.util.List;
import ne0.o;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class l {
    private final List<o> a;

    public l(List<o> list) {
        this.a = Collections.unmodifiableList(list);
    }

    public List<o> a() {
        return this.a;
    }
}
