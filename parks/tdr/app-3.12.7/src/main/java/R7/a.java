package R7;

import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ContentEntitlementInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"LR7/a;", "LM7/b;", "Landroid/content/Context;", "context", "", "Nh", "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/util/Date;", "G9", "()Ljava/util/Date;", "nextSelectionTime", "", "sj", "()I", "nextSelectionTimeResId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a extends M7.b {

    /* JADX INFO: renamed from: R7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentEntitlementInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0112a {
        public static String a(a aVar, Context context) {
            C4448t.f(context, "context");
            Date dateG9 = aVar.G9();
            if (dateG9 == null) {
                return null;
            }
            int iSj = aVar.sj();
            String string = context.getString(R$string.label_premier_access_ticket_next_selection_time);
            C4448t.e(string, "getString(...)");
            return context.getString(iSj, O.a(dateG9, string));
        }
    }

    Date G9();

    String Nh(Context context);

    int sj();
}
