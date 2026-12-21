package org.altbeacon.beacon.service.scanner;

import android.annotation.TargetApi;
import android.bluetooth.le.ScanFilter;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Identifier;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@TargetApi(21)
public class ScanFilterUtils {

    class ScanFilterData {
        public byte[] filter;
        public int manufacturer;
        public byte[] mask;
        public Long serviceUuid = null;
        public byte[] serviceUuid128Bit = new byte[0];

        ScanFilterData() {
        }
    }

    public List<ScanFilter> createWildcardScanFilters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ScanFilter.Builder().build());
        return arrayList;
    }

    public List<ScanFilterData> createScanFilterDataForBeaconParser(BeaconParser beaconParser, List<Identifier> list) {
        ArrayList arrayList = new ArrayList();
        long jLongValue = beaconParser.getMatchingBeaconTypeCode().longValue();
        int matchingBeaconTypeCodeStartOffset = beaconParser.getMatchingBeaconTypeCodeStartOffset();
        int matchingBeaconTypeCodeEndOffset = beaconParser.getMatchingBeaconTypeCodeEndOffset();
        byte[] bArrLongToByteArray = BeaconParser.longToByteArray(jLongValue, (matchingBeaconTypeCodeEndOffset - matchingBeaconTypeCodeStartOffset) + 1);
        byte b = -1;
        if (list != null && list.size() > 0 && list.get(0) != null && beaconParser.getMatchingBeaconTypeCode().longValue() == 533) {
            int[] hardwareAssistManufacturers = beaconParser.getHardwareAssistManufacturers();
            if (hardwareAssistManufacturers.length > 0) {
                int i = hardwareAssistManufacturers[0];
                ScanFilterData scanFilterData = new ScanFilterData();
                scanFilterData.manufacturer = i;
                int i2 = list.size() == 2 ? 20 : 18;
                if (list.size() == 3) {
                    i2 = 22;
                }
                byte[] bArr = new byte[i2];
                scanFilterData.filter = bArr;
                bArr[0] = bArrLongToByteArray[0];
                bArr[1] = bArrLongToByteArray[1];
                byte[] byteArray = list.get(0).toByteArray();
                for (int i3 = 0; i3 < byteArray.length; i3++) {
                    scanFilterData.filter[i3 + 2] = byteArray[i3];
                }
                if (list.size() > 1 && list.get(1) != null) {
                    byte[] byteArray2 = list.get(1).toByteArray();
                    for (int i4 = 0; i4 < byteArray2.length; i4++) {
                        scanFilterData.filter[i4 + 18] = byteArray2[i4];
                    }
                }
                if (list.size() > 2 && list.get(2) != null) {
                    byte[] byteArray3 = list.get(2).toByteArray();
                    for (int i5 = 0; i5 < byteArray3.length; i5++) {
                        scanFilterData.filter[i5 + 20] = byteArray3[i5];
                    }
                }
                scanFilterData.mask = new byte[i2];
                for (int i6 = 0; i6 < i2; i6++) {
                    scanFilterData.mask[i6] = -1;
                }
                scanFilterData.serviceUuid = null;
                scanFilterData.serviceUuid128Bit = new byte[0];
                arrayList.add(scanFilterData);
                return arrayList;
            }
        }
        int[] hardwareAssistManufacturers2 = beaconParser.getHardwareAssistManufacturers();
        int length = hardwareAssistManufacturers2.length;
        int i7 = 0;
        while (i7 < length) {
            int i8 = hardwareAssistManufacturers2[i7];
            ScanFilterData scanFilterData2 = new ScanFilterData();
            Long serviceUuid = beaconParser.getServiceUuid();
            int i9 = matchingBeaconTypeCodeEndOffset - 1;
            byte[] bArr2 = new byte[0];
            byte b2 = b;
            byte[] bArr3 = new byte[0];
            if (i9 > 0) {
                bArr2 = new byte[i9];
                bArr3 = new byte[i9];
                for (int i10 = 2; i10 <= matchingBeaconTypeCodeEndOffset; i10++) {
                    int i11 = i10 - 2;
                    if (i10 < matchingBeaconTypeCodeStartOffset) {
                        bArr2[i11] = 0;
                        bArr3[i11] = 0;
                    } else {
                        bArr2[i11] = bArrLongToByteArray[i10 - matchingBeaconTypeCodeStartOffset];
                        bArr3[i11] = b2;
                    }
                }
            }
            scanFilterData2.manufacturer = i8;
            scanFilterData2.filter = bArr2;
            scanFilterData2.mask = bArr3;
            scanFilterData2.serviceUuid = serviceUuid;
            scanFilterData2.serviceUuid128Bit = beaconParser.getServiceUuid128Bit();
            arrayList.add(scanFilterData2);
            i7++;
            b = b2;
        }
        return arrayList;
    }

    public List<ScanFilter> createScanFiltersForBeaconParsers(List<BeaconParser> list) {
        return createScanFiltersForBeaconParsers(list, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0153  */
    /* JADX WARN: Code duplicated, block: B:47:0x016a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0153, please report this as an issue */
    public List<ScanFilter> createScanFiltersForBeaconParsers(List<BeaconParser> list, List<Region> list2) {
        ScanFilter scanFilterBuild;
        ArrayList<Region> arrayList = new ArrayList();
        List<Identifier> list3 = null;
        if (list2 == null) {
            arrayList.add(null);
        } else {
            arrayList.addAll(list2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Region region : arrayList) {
            Iterator<BeaconParser> it = list.iterator();
            while (it.hasNext()) {
                for (ScanFilterData scanFilterData : createScanFilterDataForBeaconParser(it.next(), region == null ? list3 : region.getIdentifiers())) {
                    ScanFilter.Builder builder = new ScanFilter.Builder();
                    Long l = scanFilterData.serviceUuid;
                    if (l != null) {
                        String str = String.format("0000%04X-0000-1000-8000-00805f9b34fb", l);
                        ParcelUuid parcelUuidFromString = ParcelUuid.fromString(str);
                        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                        if (LogManager.isVerboseLoggingEnabled()) {
                            LogManager.d("ScanFilterUtils", "making scan filter for service: " + str + " " + parcelUuidFromString, new Object[0]);
                            LogManager.d("ScanFilterUtils", "making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF " + parcelUuidFromString2, new Object[0]);
                        }
                        builder.setServiceUuid(parcelUuidFromString, parcelUuidFromString2);
                    } else {
                        byte[] bArr = scanFilterData.serviceUuid128Bit;
                        if (bArr.length != 0) {
                            String string = Identifier.fromBytes(bArr, 0, 16, true).toString();
                            ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString(string);
                            ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                            if (LogManager.isVerboseLoggingEnabled()) {
                                LogManager.d("ScanFilterUtils", "making scan filter for service: " + string + " " + parcelUuidFromString3, new Object[0]);
                                LogManager.d("ScanFilterUtils", "making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF " + parcelUuidFromString4, new Object[0]);
                            }
                            builder.setServiceUuid(parcelUuidFromString3, parcelUuidFromString4);
                        } else {
                            list3 = null;
                            builder.setServiceUuid(null);
                            builder.setManufacturerData(scanFilterData.manufacturer, scanFilterData.filter, scanFilterData.mask);
                            if (LogManager.isVerboseLoggingEnabled()) {
                                LogManager.d("ScanFilterUtils", "making scan filter for manufacturer: " + scanFilterData.manufacturer + " " + scanFilterData.filter, new Object[0]);
                            }
                        }
                        scanFilterBuild = builder.build();
                        if (LogManager.isVerboseLoggingEnabled()) {
                            LogManager.d("ScanFilterUtils", "Set up a scan filter: " + scanFilterBuild, new Object[0]);
                        }
                        arrayList2.add(scanFilterBuild);
                    }
                    list3 = null;
                    scanFilterBuild = builder.build();
                    if (LogManager.isVerboseLoggingEnabled()) {
                        LogManager.d("ScanFilterUtils", "Set up a scan filter: " + scanFilterBuild, new Object[0]);
                    }
                    arrayList2.add(scanFilterBuild);
                }
            }
        }
        return arrayList2;
    }
}
