package gb0;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class r extends s {
    private final List<c<?>> a;

    public r(List<c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.a = list;
    }
}
