package R7;

import L7.EnumC1448j0;
import L7.EnumC1451l;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: FastPassInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018R\u0016\u0010!\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0014R\u0016\u0010#\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u0016\u0010%\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0014R\u0014\u0010(\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u0004\u0018\u00010)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"LR7/c;", "LM7/f;", "LM7/c;", "Ljava/util/Date;", "S8", "()Ljava/util/Date;", "startDateTime", "ue", "endDateTime", "", "LM7/b;", "ff", "()Ljava/util/List;", "entitlements", "", "c4", "()Ljava/lang/String;", "caution", "", "bb", "()Ljava/lang/Integer;", "contentNotificationTime", "", "sc", "()Z", "isShowNextTime", "LL7/l;", "a6", "()LL7/l;", "facilityCategory", "Yl", "canMultiAssign", "um", "ticketIconImageRes", "E4", "showPlaceName", "B4", "showRunningTime", "Ha", "()I", "useTimeTitle", "LL7/j0;", "vf", "()LL7/j0;", "seatType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends M7.f, M7.c {

    /* JADX INFO: compiled from: FastPassInfoV2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static boolean a(c cVar) {
            return M7.c.a.a(cVar);
        }

        public static EnumC1448j0 b(c cVar) {
            return null;
        }

        public static String c(c cVar) {
            return null;
        }

        public static Integer d(c cVar) {
            return null;
        }

        public static int e(c cVar) {
            return R$string.label_fastpass_use_time_title;
        }
    }

    Integer B4();

    String E4();

    int Ha();

    /* JADX INFO: renamed from: S8 */
    Date getStartDateTime();

    boolean Yl();

    /* JADX INFO: renamed from: a6 */
    EnumC1451l getFacilityCategory();

    /* JADX INFO: renamed from: bb */
    Integer getContentNotificationTime();

    /* JADX INFO: renamed from: c4 */
    String getCaution();

    List<M7.b> ff();

    /* JADX INFO: renamed from: sc */
    boolean getIsShowNextTime();

    /* JADX INFO: renamed from: ue */
    Date getEndDateTime();

    /* JADX INFO: renamed from: um */
    Integer getTicketIconImageRes();

    EnumC1448j0 vf();
}
