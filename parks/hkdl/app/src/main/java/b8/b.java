package b8;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public e a(long j, byte[] bArr, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i, i2);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new e(z5.h.a(new com.google.common.base.h() { // from class: b8.a
            public final Object apply(Object obj) {
                return y5.a.b((Bundle) obj);
            }
        }, (ArrayList) com.google.common.base.p.s(bundle.getParcelableArrayList("c"))), j, bundle.getLong(com.baidu.mapsdkplatform.comapi.d.a));
    }
}
