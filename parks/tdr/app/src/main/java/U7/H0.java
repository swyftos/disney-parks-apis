package U7;

import O7.U;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoDataExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "", "", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;)Ljava/util/List;", "", "amount", "a", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;I)Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class H0 {
    public static final String a(PhotoMasterResponse photoMasterResponse, int i) {
        C1346t.f(photoMasterResponse, "<this>");
        Iterator it = photoMasterResponse.cn().iterator();
        boolean z = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((PhotoProduct) next).Zm() == U.c) {
                if (!z) {
                    z = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        PhotoProduct photoProduct = (PhotoProduct) obj;
        if (photoProduct == null) {
            return null;
        }
        for (PhotoPrice photoPrice : photoProduct.cn()) {
            int iCn = photoPrice.cn();
            if (i <= photoPrice.bn() && iCn <= i) {
                return photoPrice.an();
            }
        }
        return null;
    }

    public static final List<String> b(PhotoMasterResponse photoMasterResponse) {
        C1346t.f(photoMasterResponse, "<this>");
        Iterator it = photoMasterResponse.cn().iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (((PhotoProduct) next).Zm() == U.c) {
                if (z) {
                    break;
                }
                z = true;
                obj2 = next;
            }
        }
        PhotoProduct photoProduct = (PhotoProduct) obj;
        if (photoProduct == null) {
            return C1321q.k();
        }
        W wCn = photoProduct.cn();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = wCn.iterator();
        while (it2.hasNext()) {
            String strAn = ((PhotoPrice) it2.next()).an();
            if (strAn != null) {
                arrayList.add(strAn);
            }
        }
        return arrayList;
    }
}
