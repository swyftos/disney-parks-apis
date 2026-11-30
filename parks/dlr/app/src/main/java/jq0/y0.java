package jq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/networking/NetworkInterceptors;", "", "<init>", "()V", "Lokhttp3/OkHttpClient$Builder;", "builder", "inject", "(Lokhttp3/OkHttpClient$Builder;)Lokhttp3/OkHttpClient$Builder;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class y0 {

    @NotNull
    public static final y0 a = new y0();
    public static int b = 43;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    static {
        int iB = b();
        if ((iB * (d + iB)) % e != 0) {
            int iB2 = b();
            b = iB2;
            c = 78;
            if ((iB2 * (d + iB2)) % e != 0) {
                b = 92;
                c = b();
            }
        }
    }

    private y0() {
    }

    public static int b() {
        return 36;
    }

    @NotNull
    public final OkHttpClient.Builder a(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iB = b();
        if ((iB * (d + iB)) % e != 0) {
            b = b();
            c = 0;
        }
        return builder;
    }
}
