package jq0;

import com.google.gson.Gson;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"defaultGson", "Lcom/google/gson/Gson;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class l1 {

    @NotNull
    private static final Gson a = new Gson();
    public static int b = 87;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    static {
        int i = b;
        if (((d + i) * i) % e != c) {
            int iC = c();
            b = iC;
            c = 62;
            if ((iC * (d + iC)) % e != 0) {
                b = 83;
                c = 78;
            }
        }
    }

    public static int a() {
        return 2;
    }

    public static int b() {
        return 1;
    }

    public static int c() {
        return 97;
    }

    public static final /* synthetic */ Gson d() {
        int i = b;
        if (((d + i) * i) % a() != c) {
            b = 78;
            c = c();
        }
        int i2 = b;
        if ((i2 * (b() + i2)) % e != 0) {
            b = c();
            c = c();
        }
        return a;
    }
}
