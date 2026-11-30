package jq0;

import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/LackingDisclosure;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosure", "<init>", "(Lcom/inmobile/MMEConstants$DISCLOSURES;)V", "", "toString", "()Ljava/lang/String;", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "getDisclosure", "()Lcom/inmobile/MMEConstants$DISCLOSURES;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g implements rrdmyaixwdidvtq.c {
    public static int g = 95;
    public static int h = 0;
    public static int i = 1;
    public static int j = 2;

    @NotNull
    private final MMEConstants.DISCLOSURES f;

    public g(@NotNull MMEConstants.DISCLOSURES disclosures) {
        Intrinsics.checkNotNullParameter(disclosures, "disclosure");
        this.f = disclosures;
    }

    public static int b() {
        return 3;
    }

    public static int c() {
        return 1;
    }

    @NotNull
    public final MMEConstants.DISCLOSURES a() {
        int i2 = g;
        int i3 = i;
        int i4 = (i2 + i3) * i2;
        int i5 = j;
        if (i4 % i5 != h) {
            g = 19;
            h = 32;
            if ((19 * (i3 + 19)) % i5 != 0) {
                g = b();
                h = 33;
            }
        }
        return this.f;
    }

    @NotNull
    public String toString() {
        int i2 = g;
        if ((i2 * (i + i2)) % j != 0) {
            g = 47;
            h = b();
        }
        MMEConstants.DISCLOSURES disclosures = this.f;
        int i3 = g;
        if ((i3 * (c() + i3)) % j != 0) {
            g = b();
            h = 66;
        }
        return "Disclosure required: " + disclosures;
    }
}
