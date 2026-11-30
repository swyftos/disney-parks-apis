package vn0;

import android.annotation.TargetApi;
import android.bluetooth.le.ScanFilter;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@TargetApi(21)
public class g {

    class a {
        public Long a = null;
        public byte[] b = new byte[0];
        public int c;
        public byte[] d;
        public byte[] e;

        a() {
        }
    }

    public List<a> a(org.altbeacon.beacon.b bVar, List<pn0.e> list) {
        ArrayList arrayList = new ArrayList();
        long jLongValue = bVar.o().longValue();
        int iQ = bVar.q();
        int iP = bVar.p();
        byte[] bArrT = org.altbeacon.beacon.b.t(jLongValue, (iP - iQ) + 1);
        byte b = -1;
        if (list != null && list.size() > 0 && list.get(0) != null && bVar.o().longValue() == 533) {
            int[] iArrK = bVar.k();
            if (iArrK.length > 0) {
                int i = iArrK[0];
                a aVar = new a();
                aVar.c = i;
                int i2 = list.size() == 2 ? 20 : 18;
                if (list.size() == 3) {
                    i2 = 22;
                }
                byte[] bArr = new byte[i2];
                aVar.d = bArr;
                bArr[0] = bArrT[0];
                bArr[1] = bArrT[1];
                byte[] bArrL = list.get(0).l();
                for (int i3 = 0; i3 < bArrL.length; i3++) {
                    aVar.d[i3 + 2] = bArrL[i3];
                }
                if (list.size() > 1 && list.get(1) != null) {
                    byte[] bArrL2 = list.get(1).l();
                    for (int i4 = 0; i4 < bArrL2.length; i4++) {
                        aVar.d[i4 + 18] = bArrL2[i4];
                    }
                }
                if (list.size() > 2 && list.get(2) != null) {
                    byte[] bArrL3 = list.get(2).l();
                    for (int i5 = 0; i5 < bArrL3.length; i5++) {
                        aVar.d[i5 + 20] = bArrL3[i5];
                    }
                }
                aVar.e = new byte[i2];
                for (int i6 = 0; i6 < i2; i6++) {
                    aVar.e[i6] = -1;
                }
                aVar.a = null;
                aVar.b = new byte[0];
                arrayList.add(aVar);
                return arrayList;
            }
        }
        int[] iArrK2 = bVar.k();
        int length = iArrK2.length;
        int i7 = 0;
        while (i7 < length) {
            int i8 = iArrK2[i7];
            a aVar2 = new a();
            Long lR = bVar.r();
            int i9 = iP - 1;
            byte[] bArr2 = new byte[0];
            byte b2 = b;
            byte[] bArr3 = new byte[0];
            if (i9 > 0) {
                bArr2 = new byte[i9];
                bArr3 = new byte[i9];
                for (int i10 = 2; i10 <= iP; i10++) {
                    int i11 = i10 - 2;
                    if (i10 < iQ) {
                        bArr2[i11] = 0;
                        bArr3[i11] = 0;
                    } else {
                        bArr2[i11] = bArrT[i10 - iQ];
                        bArr3[i11] = b2;
                    }
                }
            }
            aVar2.c = i8;
            aVar2.d = bArr2;
            aVar2.e = bArr3;
            aVar2.a = lR;
            aVar2.b = bVar.s();
            arrayList.add(aVar2);
            i7++;
            b = b2;
        }
        return arrayList;
    }

    public List<ScanFilter> b(List<org.altbeacon.beacon.b> list) {
        return c(list, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0153  */
    /* JADX WARN: Code duplicated, block: B:47:0x016a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0153, please report this as an issue */
    public List<ScanFilter> c(List<org.altbeacon.beacon.b> list, List<Region> list2) {
        ScanFilter scanFilterBuild;
        ArrayList<Region> arrayList = new ArrayList();
        List<pn0.e> list3 = null;
        if (list2 == null) {
            arrayList.add(null);
        } else {
            arrayList.addAll(list2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Region region : arrayList) {
            Iterator<org.altbeacon.beacon.b> it = list.iterator();
            while (it.hasNext()) {
                for (a aVar : a(it.next(), region == null ? list3 : region.d())) {
                    ScanFilter.Builder builder = new ScanFilter.Builder();
                    Long l = aVar.a;
                    if (l != null) {
                        String str = String.format("0000%04X-0000-1000-8000-00805f9b34fb", l);
                        ParcelUuid parcelUuidFromString = ParcelUuid.fromString(str);
                        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                        if (sn0.e.e()) {
                            sn0.e.a("ScanFilterUtils", "making scan filter for service: " + str + " " + parcelUuidFromString, new Object[0]);
                            sn0.e.a("ScanFilterUtils", "making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF " + parcelUuidFromString2, new Object[0]);
                        }
                        builder.setServiceUuid(parcelUuidFromString, parcelUuidFromString2);
                    } else {
                        byte[] bArr = aVar.b;
                        if (bArr.length != 0) {
                            String string = pn0.e.c(bArr, 0, 16, true).toString();
                            ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString(string);
                            ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                            if (sn0.e.e()) {
                                sn0.e.a("ScanFilterUtils", "making scan filter for service: " + string + " " + parcelUuidFromString3, new Object[0]);
                                sn0.e.a("ScanFilterUtils", "making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF " + parcelUuidFromString4, new Object[0]);
                            }
                            builder.setServiceUuid(parcelUuidFromString3, parcelUuidFromString4);
                        } else {
                            list3 = null;
                            builder.setServiceUuid(null);
                            builder.setManufacturerData(aVar.c, aVar.d, aVar.e);
                            if (sn0.e.e()) {
                                sn0.e.a("ScanFilterUtils", "making scan filter for manufacturer: " + aVar.c + " " + aVar.d, new Object[0]);
                            }
                        }
                        scanFilterBuild = builder.build();
                        if (sn0.e.e()) {
                            sn0.e.a("ScanFilterUtils", "Set up a scan filter: " + scanFilterBuild, new Object[0]);
                        }
                        arrayList2.add(scanFilterBuild);
                    }
                    list3 = null;
                    scanFilterBuild = builder.build();
                    if (sn0.e.e()) {
                        sn0.e.a("ScanFilterUtils", "Set up a scan filter: " + scanFilterBuild, new Object[0]);
                    }
                    arrayList2.add(scanFilterBuild);
                }
            }
        }
        return arrayList2;
    }

    public List<ScanFilter> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ScanFilter.Builder().build());
        return arrayList;
    }
}
