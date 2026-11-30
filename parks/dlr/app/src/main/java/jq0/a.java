package jq0;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/NotApplicable;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements rrdmyaixwdidvtq.c {

    @NotNull
    public static final a f;
    public static int g = 32;
    public static int h = 0;
    public static int i = 1;
    public static int j = 2;

    static {
        int i2 = g;
        if ((i2 * (i + i2)) % j != 0) {
            g = a();
            h = 2;
        }
        f = new a();
        int i3 = g;
        if (((i + i3) * i3) % j != b()) {
            g = 56;
            h = a();
        }
    }

    private a() {
    }

    public static int a() {
        return 53;
    }

    public static int b() {
        return 0;
    }

    public static int c() {
        return 2;
    }

    @NotNull
    public String toString() {
        int i2 = g;
        if (((i + i2) * i2) % j != h) {
            g = a();
            h = a();
            int i3 = g;
            if ((i3 * (i + i3)) % c() != 0) {
                g = 90;
                h = a();
            }
        }
        return "Not Applicable";
    }
}
