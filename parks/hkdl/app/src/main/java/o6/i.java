package o6;

import java.util.Collections;
import java.util.List;
import s6.m;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class i implements m<i> {
    public final String a;
    public final List<String> b;
    public final boolean c;

    protected i(String str, List<String> list, boolean z) {
        this.a = str;
        this.b = Collections.unmodifiableList(list);
        this.c = z;
    }
}
