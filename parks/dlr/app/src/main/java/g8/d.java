package g8;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d {
    public byte[] a(List<g6.a> list, long j) {
        ArrayList<Bundle> arrayListB = h6.f.b(list, new com.google.common.base.k() { // from class: g8.c
            public final Object apply(Object obj) {
                return ((g6.a) obj).d();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListB);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
