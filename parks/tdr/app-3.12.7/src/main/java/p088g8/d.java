package p088g8;

import N8.c;
import android.content.Context;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PremierAccessFacilityInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\n\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lg8/d;", "LN8/c;", "", "E4", "()Ljava/lang/String;", "", "d", "()I", "setPerItemPrice", "(I)V", "perItemPrice", "", "a", "()Ljava/util/List;", "conflicts", "b", "unavailableTicketReason", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d extends c {

    /* JADX INFO: compiled from: PremierAccessFacilityInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static String a(d dVar, Context context) {
            C4448t.f(context, "context");
            return c.a.a(dVar, context);
        }

        public static String b(d dVar, Context context) {
            C4448t.f(context, "context");
            return c.a.b(dVar, context);
        }

        public static String c(d dVar, Context context) {
            C4448t.f(context, "context");
            return c.a.d(dVar, context);
        }
    }

    String E4();

    List<String> a();

    int b();

    int d();
}
