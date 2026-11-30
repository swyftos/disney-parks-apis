package jq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/GeneralError;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", "message", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getMessage", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements rrdmyaixwdidvtq.c {
    public static int g = 4;
    public static int h = 0;
    public static int i = 1;
    public static int j = 2;

    @NotNull
    private final String f;

    public b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.f = str;
    }

    public static int b() {
        return 51;
    }

    public static int c() {
        return 2;
    }

    @NotNull
    public final String a() {
        int i2 = g;
        int i3 = i;
        int iB = b();
        if ((iB * (i + iB)) % c() != 0) {
            g = b();
            h = b();
        }
        if (((i2 + i3) * g) % j != h) {
            g = b();
            h = b();
        }
        return this.f;
    }

    @NotNull
    public String toString() {
        int i2 = g;
        if (((i + i2) * i2) % j != h) {
            g = b();
            h = 68;
        }
        if (((b() + i) * b()) % j != h) {
            g = 40;
            h = 85;
        }
        return this.f;
    }
}
