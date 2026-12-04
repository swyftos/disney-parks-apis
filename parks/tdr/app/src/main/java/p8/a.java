package p8;

import O7.N;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ContentTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lp8/a;", "", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "LO7/N;", "parkType", "", "c", "(LO7/N;)Z", "f", "()Ljava/lang/Boolean;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "nextSelectionDate", "b", "()Z", "isDisplayNextSelectionTime", "d", "()Ljava/lang/String;", "notIssueReasonText", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: p8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentTicket.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0095a {
        public static boolean a(a aVar, Date date) {
            t.f(date, "date");
            Date dateA = aVar.a();
            if (dateA != null) {
                return dateA.before(date);
            }
            return true;
        }
    }

    Date a();

    boolean b();

    boolean c(N parkType);

    String d();

    String e(Context context);

    Boolean f();

    TicketGroupTicketV3 g();
}
