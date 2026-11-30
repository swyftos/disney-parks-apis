package jq0;

import com.inmobile.InMobileException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/InMobileCollectionError;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "Lcom/inmobile/InMobileException;", "exception", "<init>", "(Lcom/inmobile/InMobileException;)V", "", "toString", "()Ljava/lang/String;", "Lcom/inmobile/InMobileException;", "getException", "()Lcom/inmobile/InMobileException;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class j implements rrdmyaixwdidvtq.c {
    public static int g = 49;
    public static int h = 0;
    public static int i = 2;
    public static int j = 1;

    @NotNull
    private final InMobileException f;

    public j(@NotNull InMobileException inMobileException) {
        Intrinsics.checkNotNullParameter(inMobileException, "exception");
        this.f = inMobileException;
    }

    public static int b() {
        return 50;
    }

    public static int c() {
        return 1;
    }

    @NotNull
    public final InMobileException a() {
        InMobileException inMobileException = this.f;
        int iC = g + c();
        int i2 = g;
        int i3 = i;
        int i4 = (iC * i2) % i3;
        int i5 = h;
        if ((i2 * (j + i2)) % i3 != 0) {
            g = 20;
            h = b();
        }
        if (i4 != i5) {
            g = 55;
            h = b();
        }
        return inMobileException;
    }

    @NotNull
    public String toString() {
        int i2 = g;
        int i3 = j;
        int i4 = i;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = h;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                g = b();
                h = b();
            }
            g = 42;
            h = b();
        }
        return this.f.toString();
    }
}
