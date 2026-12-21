package Pb;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BleAdvertisement.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<d> f9967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f9968b;

    public a(byte[] bArr) {
        this.f9968b = bArr;
        ArrayList<d> arrayList = new ArrayList<>();
        b(0, bArr.length < 31 ? bArr.length : 31, arrayList);
        if (bArr.length > 31) {
            b(31, bArr.length, arrayList);
        }
        this.f9967a = arrayList;
    }

    private void b(int i10, int i11, ArrayList<d> arrayList) {
        do {
            d dVarE = d.e(this.f9968b, i10);
            if (dVarE != null) {
                i10 = i10 + dVarE.a() + 1;
                arrayList.add(dVarE);
            }
            if (dVarE == null) {
                return;
            }
        } while (i10 < i11);
    }

    public List<d> a() {
        return this.f9967a;
    }
}
