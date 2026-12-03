package Mb;

import android.annotation.TargetApi;
import android.bluetooth.le.ScanFilter;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.altbeacon.beacon.BeaconParser;

/* JADX INFO: compiled from: ScanFilterUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@TargetApi(21)
public class g {

    /* JADX INFO: compiled from: ScanFilterUtils.java */
    class a {
        public Long a = null;
        public byte[] b = new byte[0];
        public int c;
        public byte[] d;
        public byte[] e;

        a() {
        }
    }

    public List<a> a(BeaconParser beaconParser, List<Gb.c> list) {
        ArrayList arrayList = new ArrayList();
        long jLongValue = beaconParser.l().longValue();
        int iN = beaconParser.n();
        int iM = beaconParser.m();
        byte[] bArrQ = BeaconParser.q(jLongValue, (iM - iN) + 1);
        byte b = -1;
        if (list != null && list.size() > 0 && list.get(0) != null && beaconParser.l().longValue() == 533) {
            int[] iArrJ = beaconParser.j();
            if (iArrJ.length > 0) {
                int i = iArrJ[0];
                a aVar = new a();
                aVar.c = i;
                int i2 = list.size() == 2 ? 20 : 18;
                if (list.size() == 3) {
                    i2 = 22;
                }
                byte[] bArr = new byte[i2];
                aVar.d = bArr;
                bArr[0] = bArrQ[0];
                bArr[1] = bArrQ[1];
                byte[] bArrN = list.get(0).n();
                for (int i3 = 0; i3 < bArrN.length; i3++) {
                    aVar.d[i3 + 2] = bArrN[i3];
                }
                if (list.size() > 1 && list.get(1) != null) {
                    byte[] bArrN2 = list.get(1).n();
                    for (int i4 = 0; i4 < bArrN2.length; i4++) {
                        aVar.d[i4 + 18] = bArrN2[i4];
                    }
                }
                if (list.size() > 2 && list.get(2) != null) {
                    byte[] bArrN3 = list.get(2).n();
                    for (int i5 = 0; i5 < bArrN3.length; i5++) {
                        aVar.d[i5 + 20] = bArrN3[i5];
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
        int[] iArrJ2 = beaconParser.j();
        int length = iArrJ2.length;
        int i7 = 0;
        while (i7 < length) {
            int i8 = iArrJ2[i7];
            a aVar2 = new a();
            Long lO = beaconParser.o();
            int i10 = iM - 1;
            byte[] bArr2 = new byte[0];
            byte b2 = b;
            byte[] bArr3 = new byte[0];
            if (i10 > 0) {
                bArr2 = new byte[i10];
                bArr3 = new byte[i10];
                for (int i11 = 2; i11 <= iM; i11++) {
                    int i12 = i11 - 2;
                    if (i11 < iN) {
                        bArr2[i12] = 0;
                        bArr3[i12] = 0;
                    } else {
                        bArr2[i12] = bArrQ[i11 - iN];
                        bArr3[i12] = b2;
                    }
                }
            }
            aVar2.c = i8;
            aVar2.d = bArr2;
            aVar2.e = bArr3;
            aVar2.a = lO;
            aVar2.b = beaconParser.p();
            arrayList.add(aVar2);
            i7++;
            b = b2;
        }
        return arrayList;
    }

    public List<ScanFilter> b(List<BeaconParser> list) {
        return c(list, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0153  */
    /* JADX WARN: Code duplicated, block: B:47:0x016a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0153, please report this as an issue */
    public List<ScanFilter> c(List<BeaconParser> list, List<org.altbeacon.beacon.e> list2) {
        ScanFilter scanFilterBuild;
        ArrayList<org.altbeacon.beacon.e> arrayList = new ArrayList();
        List<Gb.c> list3 = null;
        if (list2 == null) {
            arrayList.add(null);
        } else {
            arrayList.addAll(list2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (org.altbeacon.beacon.e eVar : arrayList) {
            Iterator<BeaconParser> it = list.iterator();
            while (it.hasNext()) {
                for (a aVar : a(it.next(), eVar == null ? list3 : eVar.c())) {
                    ScanFilter.Builder builder = new ScanFilter.Builder();
                    Long l = aVar.a;
                    if (l != null) {
                        String str = String.format("0000%04X-0000-1000-8000-00805f9b34fb", l);
                        ParcelUuid parcelUuidFromString = ParcelUuid.fromString(str);
                        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                        if (Jb.d.e()) {
                            Jb.d.a("ScanFilterUtils", "making scan filter for service: " + str + " " + parcelUuidFromString, new Object[0]);
                            Jb.d.a("ScanFilterUtils", "making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF " + parcelUuidFromString2, new Object[0]);
                        }
                        builder.setServiceUuid(parcelUuidFromString, parcelUuidFromString2);
                    } else {
                        byte[] bArr = aVar.b;
                        if (bArr.length != 0) {
                            String string = Gb.c.b(bArr, 0, 16, true).toString();
                            ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString(string);
                            ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                            if (Jb.d.e()) {
                                Jb.d.a("ScanFilterUtils", "making scan filter for service: " + string + " " + parcelUuidFromString3, new Object[0]);
                                Jb.d.a("ScanFilterUtils", "making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF " + parcelUuidFromString4, new Object[0]);
                            }
                            builder.setServiceUuid(parcelUuidFromString3, parcelUuidFromString4);
                        } else {
                            list3 = null;
                            builder.setServiceUuid(null);
                            builder.setManufacturerData(aVar.c, aVar.d, aVar.e);
                            if (Jb.d.e()) {
                                Jb.d.a("ScanFilterUtils", "making scan filter for manufacturer: " + aVar.c + " " + aVar.d, new Object[0]);
                            }
                        }
                        scanFilterBuild = builder.build();
                        if (Jb.d.e()) {
                            Jb.d.a("ScanFilterUtils", "Set up a scan filter: " + scanFilterBuild, new Object[0]);
                        }
                        arrayList2.add(scanFilterBuild);
                    }
                    list3 = null;
                    scanFilterBuild = builder.build();
                    if (Jb.d.e()) {
                        Jb.d.a("ScanFilterUtils", "Set up a scan filter: " + scanFilterBuild, new Object[0]);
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
