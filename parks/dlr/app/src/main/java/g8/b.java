package g8;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b {
    public e a(long j, byte[] bArr, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i, i2);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new e(h6.f.a(new com.google.common.base.k() { // from class: g8.a
            public final Object apply(Object obj) {
                return g6.a.b((Bundle) obj);
            }
        }, (ArrayList) com.google.common.base.s.s(bundle.getParcelableArrayList("c"))), j, bundle.getLong("d"));
    }
}
