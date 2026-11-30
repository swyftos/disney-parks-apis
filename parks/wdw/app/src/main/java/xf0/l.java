package xf0;

import java.util.Collections;
import java.util.List;
import vf0.o;

/* JADX INFO: loaded from: classes3.dex */
public class l {
    private final List<o> a;

    public l(List<o> list) {
        this.a = Collections.unmodifiableList(list);
    }

    public List<o> a() {
        return this.a;
    }
}
