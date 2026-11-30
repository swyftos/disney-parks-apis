package jf0;

import hf0.o;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class l {
    private final List<o> a;

    public l(List<o> list) {
        this.a = Collections.unmodifiableList(list);
    }

    public List<o> a() {
        return this.a;
    }
}
