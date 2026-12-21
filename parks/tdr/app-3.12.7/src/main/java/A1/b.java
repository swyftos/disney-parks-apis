package A1;

import M0.C1466a;
import M0.C1467b;
import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: CueDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {
    public e a(long j10, byte[] bArr, int i10, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i10, i11);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new e(C1467b.a(new p254t5.g() { // from class: A1.a
            @Override // p254t5.g
            public final Object apply(Object obj) {
                return L0.a.b((Bundle) obj);
            }
        }, (ArrayList) C1466a.e(bundle.getParcelableArrayList("c"))), j10, bundle.getLong("d"));
    }
}
