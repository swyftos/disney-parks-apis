package Pb;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BleAdvertisement.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class a {
    private List<d> a;
    private byte[] b;

    public a(byte[] bArr) {
        this.b = bArr;
        ArrayList<d> arrayList = new ArrayList<>();
        b(0, bArr.length < 31 ? bArr.length : 31, arrayList);
        if (bArr.length > 31) {
            b(31, bArr.length, arrayList);
        }
        this.a = arrayList;
    }

    private void b(int i, int i2, ArrayList<d> arrayList) {
        do {
            d dVarE = d.e(this.b, i);
            if (dVarE != null) {
                i = i + dVarE.a() + 1;
                arrayList.add(dVarE);
            }
            if (dVarE == null) {
                return;
            }
        } while (i < i2);
    }

    public List<d> a() {
        return this.a;
    }
}
