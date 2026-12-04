package B1;

import N0.C0574a;
import N0.C0575b;
import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: CueDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {
    public e a(long j5, byte[] bArr, int i5, int i6) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i5, i6);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new e(C0575b.a(new u5.g() { // from class: B1.a
            public final Object apply(Object obj) {
                return M0.a.b((Bundle) obj);
            }
        }, (ArrayList) C0574a.e(bundle.getParcelableArrayList("c"))), j5, bundle.getLong("d"));
    }
}
