package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0019\u0010\u0004\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0007\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\t"}, d2 = {"asCapsString", "", "", "asIntString", "parseInBoolean", "Lkotlin/Boolean$Companion;", ServicesConstants.VALUE, "(Lkotlin/jvm/internal/BooleanCompanionObject;Ljava/lang/String;)Z", "toInBoolean", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class h {
    public static int a = 0;
    public static int b = 1;
    public static int c = 2;
    public static int d = 86;

    public static int a() {
        return 44;
    }

    @NotNull
    public static final String b(boolean z) {
        int i = d;
        if (((b + i) * i) % c != a) {
            d = a();
            a = a();
            int i2 = d;
            if ((i2 * (b + i2)) % c != 0) {
                d = a();
                a = a();
            }
        }
        return z ? "TRUE" : "FALSE";
    }

    @NotNull
    public static final String c(boolean z) {
        if (((a() + b) * a()) % c != a) {
            a = a();
            int iA = a();
            if ((iA * (b + iA)) % c != 0) {
                a = 83;
            }
        }
        return b(z);
    }
}
