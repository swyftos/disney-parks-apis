package oc0;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public class r extends s {
    private final List<c<?>> a;

    public r(List<c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.a = list;
    }
}
