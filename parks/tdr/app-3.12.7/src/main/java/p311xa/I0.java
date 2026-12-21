package p311xa;

import L7.U;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoDataExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "", "", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;)Ljava/util/List;", "", "amount", "a", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;I)Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class I0 {
    public static final String a(PhotoMasterResponse photoMasterResponse, int i10) {
        C4448t.f(photoMasterResponse, "<this>");
        Iterator<PhotoProduct> it = photoMasterResponse.In().iterator();
        boolean z10 = false;
        PhotoProduct photoProduct = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            PhotoProduct next = it.next();
            if (next.Fn() == U.DL) {
                if (!z10) {
                    z10 = true;
                    photoProduct = next;
                }
            }
            photoProduct = null;
            break;
        }
        PhotoProduct photoProduct2 = photoProduct;
        if (photoProduct2 == null) {
            return null;
        }
        for (PhotoPrice photoPrice : photoProduct2.In()) {
            int iIn = photoPrice.In();
            if (i10 <= photoPrice.Hn() && iIn <= i10) {
                return photoPrice.Gn();
            }
        }
        return null;
    }

    public static final List<String> b(PhotoMasterResponse photoMasterResponse) {
        C4448t.f(photoMasterResponse, "<this>");
        Iterator<PhotoProduct> it = photoMasterResponse.In().iterator();
        PhotoProduct photoProduct = null;
        boolean z10 = false;
        PhotoProduct photoProduct2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                photoProduct = photoProduct2;
                break;
            }
            PhotoProduct next = it.next();
            if (next.Fn() == U.DL) {
                if (z10) {
                    break;
                }
                z10 = true;
                photoProduct2 = next;
            }
        }
        PhotoProduct photoProduct3 = photoProduct;
        if (photoProduct3 == null) {
            return C4423q.k();
        }
        W<PhotoPrice> wIn = photoProduct3.In();
        ArrayList arrayList = new ArrayList();
        Iterator<PhotoPrice> it2 = wIn.iterator();
        while (it2.hasNext()) {
            String strGn = it2.next().Gn();
            if (strGn != null) {
                arrayList.add(strGn);
            }
        }
        return arrayList;
    }
}
