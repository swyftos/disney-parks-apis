package jq0;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/NoProvider;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n implements rrdmyaixwdidvtq.c {

    @NotNull
    public static final n f;
    public static int g = 0;
    public static int h = 1;
    public static int i = 2;
    public static int j = 45;

    static {
        n nVar = new n();
        int i2 = j;
        if ((i2 * (h + i2)) % i != 0) {
            j = 14;
            g = a();
        }
        f = nVar;
    }

    private n() {
    }

    public static int a() {
        return 32;
    }

    @NotNull
    public String toString() {
        if (((a() + h) * a()) % i != g) {
            g = 97;
        }
        return "No Provider";
    }
}
