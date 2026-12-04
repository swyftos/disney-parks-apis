package U7;

import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameramanExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "", "shouldShowCondition", "Ljava/util/Date;", "targetDate", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;ZLjava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1922f {
    public static final CameramanOperatingV2 a(CameramanConditionV2 cameramanConditionV2, boolean z, Date targetDate) {
        C1346t.f(cameramanConditionV2, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wDn = cameramanConditionV2.dn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wDn) {
            if (((CameramanOperatingV2) obj).Zm().after(targetDate)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateEn = ((CameramanOperatingV2) next).en();
                do {
                    Object next2 = it.next();
                    Date dateEn2 = ((CameramanOperatingV2) next2).en();
                    if (dateEn.compareTo(dateEn2) > 0) {
                        next = next2;
                        dateEn = dateEn2;
                    }
                } while (it.hasNext());
            }
        }
        return (CameramanOperatingV2) next;
    }

    public static /* synthetic */ CameramanOperatingV2 b(CameramanConditionV2 cameramanConditionV2, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return a(cameramanConditionV2, z, date);
    }
}
