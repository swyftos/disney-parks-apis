package Mb;

import android.annotation.TargetApi;
import android.bluetooth.le.ScanFilter;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.altbeacon.beacon.BeaconParser;

/* JADX INFO: compiled from: ScanFilterUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@TargetApi(21)
public class g {

    /* JADX INFO: compiled from: ScanFilterUtils.java */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f8900a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f8901b = new byte[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f8903d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f8904e;

        a() {
        }
    }

    public List<a> a(BeaconParser beaconParser, List<Gb.c> list) {
        ArrayList arrayList = new ArrayList();
        long jLongValue = beaconParser.l().longValue();
        int iN = beaconParser.n();
        int iM = beaconParser.m();
        byte[] bArrQ = BeaconParser.q(jLongValue, (iM - iN) + 1);
        byte b10 = -1;
        if (list != null && list.size() > 0 && list.get(0) != null && beaconParser.l().longValue() == 533) {
            int[] iArrJ = beaconParser.j();
            if (iArrJ.length > 0) {
                int i10 = iArrJ[0];
                a aVar = new a();
                aVar.f8902c = i10;
                int i11 = list.size() == 2 ? 20 : 18;
                if (list.size() == 3) {
                    i11 = 22;
                }
                byte[] bArr = new byte[i11];
                aVar.f8903d = bArr;
                bArr[0] = bArrQ[0];
                bArr[1] = bArrQ[1];
                byte[] bArrN = list.get(0).n();
                for (int i12 = 0; i12 < bArrN.length; i12++) {
                    aVar.f8903d[i12 + 2] = bArrN[i12];
                }
                if (list.size() > 1 && list.get(1) != null) {
                    byte[] bArrN2 = list.get(1).n();
                    for (int i13 = 0; i13 < bArrN2.length; i13++) {
                        aVar.f8903d[i13 + 18] = bArrN2[i13];
                    }
                }
                if (list.size() > 2 && list.get(2) != null) {
                    byte[] bArrN3 = list.get(2).n();
                    for (int i14 = 0; i14 < bArrN3.length; i14++) {
                        aVar.f8903d[i14 + 20] = bArrN3[i14];
                    }
                }
                aVar.f8904e = new byte[i11];
                for (int i15 = 0; i15 < i11; i15++) {
                    aVar.f8904e[i15] = -1;
                }
                aVar.f8900a = null;
                aVar.f8901b = new byte[0];
                arrayList.add(aVar);
                return arrayList;
            }
        }
        int[] iArrJ2 = beaconParser.j();
        int length = iArrJ2.length;
        int i16 = 0;
        while (i16 < length) {
            int i17 = iArrJ2[i16];
            a aVar2 = new a();
            Long lO = beaconParser.o();
            int i18 = iM - 1;
            byte[] bArr2 = new byte[0];
            byte b11 = b10;
            byte[] bArr3 = new byte[0];
            if (i18 > 0) {
                bArr2 = new byte[i18];
                bArr3 = new byte[i18];
                for (int i19 = 2; i19 <= iM; i19++) {
                    int i20 = i19 - 2;
                    if (i19 < iN) {
                        bArr2[i20] = 0;
                        bArr3[i20] = 0;
                    } else {
                        bArr2[i20] = bArrQ[i19 - iN];
                        bArr3[i20] = b11;
                    }
                }
            }
            aVar2.f8902c = i17;
            aVar2.f8903d = bArr2;
            aVar2.f8904e = bArr3;
            aVar2.f8900a = lO;
            aVar2.f8901b = beaconParser.p();
            arrayList.add(aVar2);
            i16++;
            b10 = b11;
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
                    Long l10 = aVar.f8900a;
                    if (l10 != null) {
                        String str = String.format("0000%04X-0000-1000-8000-00805f9b34fb", l10);
                        ParcelUuid parcelUuidFromString = ParcelUuid.fromString(str);
                        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                        if (Jb.d.e()) {
                            Jb.d.a("ScanFilterUtils", "making scan filter for service: " + str + " " + parcelUuidFromString, new Object[0]);
                            Jb.d.a("ScanFilterUtils", "making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF " + parcelUuidFromString2, new Object[0]);
                        }
                        builder.setServiceUuid(parcelUuidFromString, parcelUuidFromString2);
                    } else {
                        byte[] bArr = aVar.f8901b;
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
                            builder.setManufacturerData(aVar.f8902c, aVar.f8903d, aVar.f8904e);
                            if (Jb.d.e()) {
                                Jb.d.a("ScanFilterUtils", "making scan filter for manufacturer: " + aVar.f8902c + " " + aVar.f8903d, new Object[0]);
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
