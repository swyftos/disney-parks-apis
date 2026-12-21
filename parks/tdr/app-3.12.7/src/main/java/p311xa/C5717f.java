package p311xa;

import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameramanExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "", "shouldShowCondition", "Ljava/util/Date;", "targetDate", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;ZLjava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5717f {
    public static final CameramanOperatingV2 a(CameramanConditionV2 cameramanConditionV2, boolean z10, Date targetDate) {
        C4448t.f(cameramanConditionV2, "<this>");
        C4448t.f(targetDate, "targetDate");
        Object next = null;
        if (!z10) {
            return null;
        }
        W<CameramanOperatingV2> wJn = cameramanConditionV2.Jn();
        ArrayList arrayList = new ArrayList();
        for (CameramanOperatingV2 cameramanOperatingV2 : wJn) {
            if (cameramanOperatingV2.Fn().after(targetDate)) {
                arrayList.add(cameramanOperatingV2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateKn = ((CameramanOperatingV2) next).Kn();
                do {
                    Object next2 = it.next();
                    Date dateKn2 = ((CameramanOperatingV2) next2).Kn();
                    if (dateKn.compareTo(dateKn2) > 0) {
                        next = next2;
                        dateKn = dateKn2;
                    }
                } while (it.hasNext());
            }
        }
        return (CameramanOperatingV2) next;
    }

    public static /* synthetic */ CameramanOperatingV2 b(CameramanConditionV2 cameramanConditionV2, boolean z10, Date date, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            date = new Date();
        }
        return a(cameramanConditionV2, z10, date);
    }
}
