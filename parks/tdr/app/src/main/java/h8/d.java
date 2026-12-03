package h8;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: PremierAccessFacilityInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\n\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lh8/d;", "LO8/c;", "", "E4", "()Ljava/lang/String;", "", "d", "()I", "setPerItemPrice", "(I)V", "perItemPrice", "", "a", "()Ljava/util/List;", "conflicts", "b", "unavailableTicketReason", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d extends O8.c {

    /* JADX INFO: compiled from: PremierAccessFacilityInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static String a(d dVar, Context context) {
            t.f(context, "context");
            return O8.c.a.a(dVar, context);
        }

        public static String b(d dVar, Context context) {
            t.f(context, "context");
            return O8.c.a.b(dVar, context);
        }

        public static String c(d dVar, Context context) {
            t.f(context, "context");
            return O8.c.a.d(dVar, context);
        }
    }

    String E4();

    List<String> a();

    int b();

    int d();
}
