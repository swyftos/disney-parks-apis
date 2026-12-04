package T7;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: FacilityType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\tj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"LT7/h;", "", "", "typeRes", "<init>", "(Ljava/lang/String;II)V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)Ljava/lang/String;", "a", "I", "getTypeRes", "()I", "c", "d", "e", "f", "g", "h", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum h {
    ATTRACTION(R$string.label_category_attraction),
    ENTERTAINMENT(R$string.label_category_entertainment),
    GREETING(R$string.label_category_greeting),
    RESTAURANT(R$string.label_category_restaurant),
    SHOP(R$string.label_category_shop),
    SERVICE_SPOT(R$string.label_category_service_spot),
    SNAP_PHOTO(R$string.label_category_snap_photo),
    HOTEL_SPOT(R$string.label_category_hotel_spot);

    private static final /* synthetic */ Ea.a k = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int typeRes;

    h(int i) {
        this.typeRes = i;
    }

    public final String b(Context context) {
        t.f(context, "context");
        String string = context.getString(this.typeRes);
        t.e(string, "getString(...)");
        return string;
    }
}
