package jq0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/logging/Journals;", "", "<init>", "()V", "", "Lcom/inmobile/sse/logging/IJournal;", "journals", "Ljava/util/List;", "getJournals", "()Ljava/util/List;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class k1 {

    @NotNull
    public static final k1 a = new k1();

    @NotNull
    private static final List<d1> b;
    public static int c = 65;
    public static int d = 1;
    public static int e = 2;
    public static int f;

    static {
        int i = c;
        int i2 = d;
        int i3 = e;
        if (((i + i2) * i) % i3 != f) {
            if ((i * (i2 + i)) % i3 != 0) {
                c = b();
                f = b();
            }
            c = 84;
            f = b();
        }
        b = CollectionsKt.emptyList();
    }

    private k1() {
    }

    public static int b() {
        return 36;
    }

    @NotNull
    public final List<d1> a() {
        int i = c;
        int i2 = d;
        int i3 = e;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f) {
                c = b();
                f = b();
            }
            c = b();
            d = b();
        }
        return b;
    }
}
