package jq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/PermissionDenied;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", "permission", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getPermission", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i implements rrdmyaixwdidvtq.c {
    public static int g = 46;
    public static int h = 0;
    public static int i = 1;
    public static int j = 2;

    @NotNull
    private final String f;

    public i(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "permission");
        this.f = str;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 39;
    }

    @NotNull
    public final String a() {
        String str = this.f;
        int i2 = g;
        if (((i + i2) * i2) % j != h) {
            g = 19;
            h = c();
        }
        return str;
    }

    @NotNull
    public String toString() {
        if (((c() + i) * c()) % j != h) {
            int i2 = g;
            if (((i + i2) * i2) % b() != h) {
                g = c();
                h = 93;
            }
            g = c();
            h = c();
        }
        return "Permission denied: " + this.f;
    }
}
