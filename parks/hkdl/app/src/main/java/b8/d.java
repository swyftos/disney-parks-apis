package b8;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d {
    public byte[] a(List<y5.a> list, long j) {
        ArrayList<? extends Parcelable> arrayListB = z5.h.b(list, new com.google.common.base.h() { // from class: b8.c
            public final Object apply(Object obj) {
                return ((y5.a) obj).d();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListB);
        bundle.putLong(com.baidu.mapsdkplatform.comapi.d.a, j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
