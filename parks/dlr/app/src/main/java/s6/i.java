package s6;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class i implements w6.a<i> {
    public final String a;
    public final List<String> b;
    public final boolean c;

    protected i(String str, List<String> list, boolean z) {
        this.a = str;
        this.b = Collections.unmodifiableList(list);
        this.c = z;
    }
}
