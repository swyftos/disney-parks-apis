package p058ta;

import Ea.a;
import Ea.b;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: ReservationType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lta/e;", "", "", "labelRes", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum e {
    RESTAURANT(R.string.label_reservation_type_restaurant),
    SHOW_RESTAURANT(R.string.label_reservation_type_show_restaurant),
    HOTEL(R.string.label_reservation_type_hotel),
    NEHOPS_HOTEL(R.string.label_reservation_type_hotel),
    BBQ(R.string.label_reservation_type_bbq),
    SHOW(R.string.label_reservation_type_show),
    GREETING(R.string.label_reservation_type_greeting),
    PROGRAM(R.string.label_reservation_type_program),
    STANDBY_PASS_ATTRACTION(R.string.label_reservation_type_standby_pass_attraction),
    STANDBY_PASS_GREETING(R.string.label_reservation_type_standby_pass_greeting),
    STANDBY_PASS_RESTAURANT(R.string.label_reservation_type_standby_pass_restaurant),
    STANDBY_PASS_SHOP(R.string.label_reservation_type_standby_pass_shop),
    FASTPASS_DAS(R.string.label_fastpass_nonstandard_das),
    FASTPASS_RDS(R.string.label_fastpass_nonstandard_rds),
    FASTPASS_LRT(R.string.label_fastpass_nonstandard_lrt),
    FASTPASS_PRIORITY(R.string.label_fast_pass_non_standard),
    PREMIER_ACCESS_ATTRACTION(R.string.label_reservation_type_premier_access_attraction),
    PREMIER_ACCESS_GREETING(R.string.label_reservation_type_premier_access_greeting),
    MOBILE_ORDER(R.string.label_reservation_type_mobile_order),
    PREMIER_ACCESS_ENTERTAINMENT(R.string.label_reservation_type_premier_access_entertainment),
    PRIORITY_PASS(R.string.label_priority_pass_non_new_line);

    private static final /* synthetic */ a x = b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int labelRes;

    e(int i) {
        this.labelRes = i;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getLabelRes() {
        return this.labelRes;
    }
}
