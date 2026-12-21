package org.altbeacon.beacon;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothDevice;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.bluetooth.BleAdvertisement;
import org.altbeacon.bluetooth.Pdu;
import org.jivesoftware.smackx.privacy.packet.PrivacyItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Instrumented
public class BeaconParser implements Serializable {
    protected String mBeaconLayout;
    protected Integer mDBmCorrection;
    protected Boolean mExtraFrame;
    protected String mIdentifier;
    protected Integer mLayoutSize;
    private Long mMatchingBeaconTypeCode;
    protected Integer mMatchingBeaconTypeCodeEndOffset;
    protected Integer mMatchingBeaconTypeCodeStartOffset;
    protected Integer mPowerEndOffset;
    protected Integer mPowerStartOffset;
    protected Long mServiceUuid;
    protected Integer mServiceUuidEndOffset;
    protected Integer mServiceUuidStartOffset;
    private static final Pattern I_PATTERN = Pattern.compile("i\\:(\\d+)\\-(\\d+)([blv]*)?");
    private static final Pattern M_PATTERN = Pattern.compile("m\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f]+)");
    private static final Pattern S_PATTERN = Pattern.compile("s\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f\\-]+)");
    private static final Pattern D_PATTERN = Pattern.compile("d\\:(\\d+)\\-(\\d+)([bl]*)?");
    private static final Pattern P_PATTERN = Pattern.compile("p\\:(\\d+)?\\-(\\d+)?\\:?([\\-\\d]+)?");
    private static final Pattern X_PATTERN = Pattern.compile("x");
    private static final char[] HEX_ARRAY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    protected final List<Integer> mIdentifierStartOffsets = new ArrayList();
    protected final List<Integer> mIdentifierEndOffsets = new ArrayList();
    protected final List<Boolean> mIdentifierLittleEndianFlags = new ArrayList();
    protected final List<Integer> mDataStartOffsets = new ArrayList();
    protected final List<Integer> mDataEndOffsets = new ArrayList();
    protected final List<Boolean> mDataLittleEndianFlags = new ArrayList();
    protected final List<Boolean> mIdentifierVariableLengthFlags = new ArrayList();
    protected byte[] mServiceUuid128Bit = new byte[0];
    protected Boolean mAllowPduOverflow = Boolean.TRUE;
    protected int[] mHardwareAssistManufacturers = {76};
    protected List<BeaconParser> extraParsers = new ArrayList();

    public BeaconParser setBeaconLayout(String str) {
        int i;
        int i2;
        int i3;
        boolean z = false;
        LogManager.d("BeaconParser", "API setBeaconLayout " + str, new Object[0]);
        this.mBeaconLayout = str;
        LogInstrumentation.d("BeaconParser", "Parsing beacon layout: " + str);
        String[] strArrSplit = str.split(",");
        this.mExtraFrame = Boolean.FALSE;
        int length = strArrSplit.length;
        int i4 = 0;
        while (i4 < length) {
            String str2 = strArrSplit[i4];
            Matcher matcher = I_PATTERN.matcher(str2);
            boolean z2 = z;
            while (true) {
                i = 3;
                i2 = 2;
                i3 = 1;
                if (!matcher.find()) {
                    break;
                }
                try {
                    int i5 = Integer.parseInt(matcher.group(1));
                    int i6 = Integer.parseInt(matcher.group(2));
                    this.mIdentifierLittleEndianFlags.add(Boolean.valueOf(matcher.group(3).contains("l")));
                    this.mIdentifierVariableLengthFlags.add(Boolean.valueOf(matcher.group(3).contains("v")));
                    this.mIdentifierStartOffsets.add(Integer.valueOf(i5));
                    this.mIdentifierEndOffsets.add(Integer.valueOf(i6));
                    z2 = true;
                } catch (NumberFormatException unused) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher2 = D_PATTERN.matcher(str2);
            while (matcher2.find()) {
                try {
                    int i7 = Integer.parseInt(matcher2.group(1));
                    int i8 = Integer.parseInt(matcher2.group(2));
                    this.mDataLittleEndianFlags.add(Boolean.valueOf(matcher2.group(3).contains("l")));
                    this.mDataStartOffsets.add(Integer.valueOf(i7));
                    this.mDataEndOffsets.add(Integer.valueOf(i8));
                    z2 = true;
                } catch (NumberFormatException unused2) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher3 = P_PATTERN.matcher(str2);
            while (matcher3.find()) {
                try {
                    if (matcher3.group(1) != null && matcher3.group(2) != null) {
                        int i9 = Integer.parseInt(matcher3.group(1));
                        int i10 = Integer.parseInt(matcher3.group(2));
                        this.mPowerStartOffset = Integer.valueOf(i9);
                        this.mPowerEndOffset = Integer.valueOf(i10);
                    }
                    this.mDBmCorrection = Integer.valueOf(matcher3.group(3) != null ? Integer.parseInt(matcher3.group(3)) : 0);
                    z2 = true;
                } catch (NumberFormatException unused3) {
                    throw new BeaconLayoutException("Cannot parse integer power byte offset (" + PrivacyItem.SUBSCRIPTION_NONE + ") in term: " + str2);
                }
            }
            Matcher matcher4 = M_PATTERN.matcher(str2);
            while (matcher4.find()) {
                try {
                    int i11 = Integer.parseInt(matcher4.group(1));
                    int i12 = Integer.parseInt(matcher4.group(2));
                    this.mMatchingBeaconTypeCodeStartOffset = Integer.valueOf(i11);
                    this.mMatchingBeaconTypeCodeEndOffset = Integer.valueOf(i12);
                    String strGroup = matcher4.group(3);
                    try {
                        this.mMatchingBeaconTypeCode = Long.decode("0x" + strGroup);
                        z2 = true;
                    } catch (NumberFormatException unused4) {
                        throw new BeaconLayoutException("Cannot parse beacon type code: " + strGroup + " in term: " + str2);
                    }
                } catch (NumberFormatException unused5) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher5 = S_PATTERN.matcher(str2);
            while (matcher5.find()) {
                try {
                    int i13 = Integer.parseInt(matcher5.group(i3));
                    int i14 = Integer.parseInt(matcher5.group(i2));
                    this.mServiceUuidStartOffset = Integer.valueOf(i13);
                    this.mServiceUuidEndOffset = Integer.valueOf(i14);
                    String strGroup2 = matcher5.group(i);
                    if ((this.mServiceUuidEndOffset.intValue() - this.mServiceUuidStartOffset.intValue()) + i3 == i2) {
                        try {
                            this.mServiceUuid = Long.decode("0x" + strGroup2);
                        } catch (NumberFormatException unused6) {
                            throw new BeaconLayoutException("Cannot parse serviceUuid: " + strGroup2 + " in term: " + str2);
                        }
                    } else if ((this.mServiceUuidEndOffset.intValue() - this.mServiceUuidStartOffset.intValue()) + i3 == 16) {
                        String strReplace = strGroup2.replace("-", HttpUrl.FRAGMENT_ENCODE_SET);
                        if (strReplace.length() != 32) {
                            throw new BeaconLayoutException("128-bit ServiceUuid must be 16 bytes long: " + strGroup2 + " in term: " + str2);
                        }
                        this.mServiceUuid128Bit = new byte[16];
                        for (int i15 = 0; i15 < 16; i15++) {
                            int i16 = i15 * 2;
                            String strSubstring = strReplace.substring(i16, i16 + 2);
                            try {
                                this.mServiceUuid128Bit[15 - i15] = (byte) Integer.parseInt(strSubstring, 16);
                            } catch (NumberFormatException unused7) {
                                throw new BeaconLayoutException("Cannot parse serviceUuid byte " + strSubstring + " in term: " + str2);
                            }
                        }
                    } else {
                        throw new BeaconLayoutException("Cannot parse serviceUuid -- it must be 2 bytes or 16 bytes long: " + strGroup2 + " in term: " + str2);
                    }
                    z2 = true;
                    i = 3;
                    i2 = 2;
                    i3 = 1;
                } catch (NumberFormatException unused8) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str2);
                }
            }
            Matcher matcher6 = X_PATTERN.matcher(str2);
            while (matcher6.find()) {
                this.mExtraFrame = Boolean.TRUE;
                z2 = true;
            }
            if (!z2) {
                LogManager.d("BeaconParser", "cannot parse term %s", str2);
                throw new BeaconLayoutException("Cannot parse beacon layout term: " + str2);
            }
            i4++;
            z = false;
        }
        this.mLayoutSize = Integer.valueOf(calculateLayoutSize());
        return this;
    }

    public List<BeaconParser> getExtraDataParsers() {
        return new ArrayList(this.extraParsers);
    }

    public int[] getHardwareAssistManufacturers() {
        return this.mHardwareAssistManufacturers;
    }

    public Long getMatchingBeaconTypeCode() {
        Long l = this.mMatchingBeaconTypeCode;
        if (l == null) {
            return -1L;
        }
        return l;
    }

    public int getMatchingBeaconTypeCodeStartOffset() {
        Integer num = this.mMatchingBeaconTypeCodeStartOffset;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public int getMatchingBeaconTypeCodeEndOffset() {
        Integer num = this.mMatchingBeaconTypeCodeEndOffset;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Long getServiceUuid() {
        return this.mServiceUuid;
    }

    public byte[] getServiceUuid128Bit() {
        return this.mServiceUuid128Bit;
    }

    public Beacon fromScanData(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j) {
        return fromScanData(bArr, i, bluetoothDevice, j, new Beacon());
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0143  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v27 */
    protected Beacon fromScanData(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j, Beacon beacon) {
        String str;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        Iterator it;
        byte[] bArrEnsureMaxSize;
        boolean z4;
        String address;
        String name;
        byte[] bArr2 = bArr;
        BleAdvertisement bleAdvertisement = new BleAdvertisement(bArr2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Pdu> it2 = bleAdvertisement.getPdus().iterator();
        while (true) {
            str = "BeaconParser";
            if (!it2.hasNext()) {
                break;
            }
            Pdu next = it2.next();
            if ((next.getType() == 22 && this.mServiceUuid != null) || ((next.getType() == 33 && this.mServiceUuid128Bit.length != 0) || ((next.getType() == 7 && this.mServiceUuid128Bit.length != 0) || next.getType() == -1))) {
                arrayList.add(next);
                if (LogManager.isVerboseLoggingEnabled()) {
                    LogManager.d("BeaconParser", "Processing pdu type %02X: %s with startIndex: %d, endIndex: %d", Byte.valueOf(next.getType()), bytesToHex(bArr2), Integer.valueOf(next.getStartIndex()), Integer.valueOf(next.getEndIndex()));
                }
            } else if (LogManager.isVerboseLoggingEnabled()) {
                LogManager.d("BeaconParser", "Ignoring pdu type %02X", Byte.valueOf(next.getType()));
            }
        }
        int i3 = 0;
        int i4 = 0;
        if (arrayList.size() == 0) {
            if (LogManager.isVerboseLoggingEnabled()) {
                LogManager.d("BeaconParser", "No PDUs to process in this packet.", new Object[0]);
            }
            z2 = false;
            i2 = 0;
            str = "BeaconParser";
            z = true;
        } else {
            Iterator it3 = arrayList.iterator();
            i2 = 0;
            int iIntValue = 0;
            boolean z5 = false;
            while (true) {
                if (!it3.hasNext()) {
                    str = str;
                    z = true;
                    i4 = iIntValue;
                    z2 = false;
                    break;
                }
                Pdu pdu = (Pdu) it3.next();
                byte[] bArrLongToByteArray = new byte[i3];
                z = true;
                if (this.mMatchingBeaconTypeCodeEndOffset != null && this.mMatchingBeaconTypeCodeStartOffset.intValue() >= 0) {
                    bArrLongToByteArray = longToByteArray(getMatchingBeaconTypeCode().longValue(), (this.mMatchingBeaconTypeCodeEndOffset.intValue() - this.mMatchingBeaconTypeCodeStartOffset.intValue()) + 1);
                }
                byte[] serviceUuid128Bit = getServiceUuid128Bit();
                if (getServiceUuid() != null) {
                    serviceUuid128Bit = longToByteArray(getServiceUuid().longValue(), (this.mServiceUuidEndOffset.intValue() - this.mServiceUuidStartOffset.intValue()) + 1, i3);
                }
                int startIndex = pdu.getStartIndex();
                if (serviceUuid128Bit.length == 0) {
                    if (this.mMatchingBeaconTypeCodeEndOffset != null && byteArraysMatch(bArr2, this.mMatchingBeaconTypeCodeStartOffset.intValue() + startIndex, bArrLongToByteArray)) {
                        z3 = true;
                    }
                } else {
                    boolean z6 = pdu.getType() == 33 && serviceUuid128Bit.length == 16;
                    if (pdu.getType() == 7 && serviceUuid128Bit.length == 16) {
                        z6 = true;
                    }
                    if (pdu.getType() == 22 && serviceUuid128Bit.length == 2) {
                        z6 = true;
                    }
                    if (z6 && byteArraysMatch(bArr2, this.mServiceUuidStartOffset.intValue() + startIndex, serviceUuid128Bit)) {
                        if (this.mMatchingBeaconTypeCodeEndOffset != null) {
                            if (byteArraysMatch(bArr2, this.mMatchingBeaconTypeCodeStartOffset.intValue() + startIndex, bArrLongToByteArray)) {
                                z3 = true;
                            }
                        } else {
                            z3 = pdu.getType() == 22 || pdu.getType() == 33;
                        }
                    }
                }
                if (!z3) {
                    if (getServiceUuid() != null || getServiceUuid128Bit().length != 0) {
                        if (LogManager.isVerboseLoggingEnabled()) {
                            Integer num = this.mMatchingBeaconTypeCodeStartOffset;
                            it = it3;
                            LogManager.d(str, "This is not a matching Beacon advertisement. Was expecting %s at offset %d and %s at offset %d.  The bytes I see are: %s", byteArrayToString(serviceUuid128Bit), Integer.valueOf(this.mServiceUuidStartOffset.intValue() + startIndex), byteArrayToString(bArrLongToByteArray), Integer.valueOf((num != null ? num.intValue() : 0) + startIndex), bytesToHex(bArr2));
                        }
                    } else if (LogManager.isVerboseLoggingEnabled()) {
                        LogManager.d(str, "This is not a matching Beacon advertisement. (Was expecting %s.  The bytes I see are: %s", byteArrayToString(bArrLongToByteArray), bytesToHex(bArr2));
                    }
                    it = it3;
                } else {
                    it = it3;
                    if (LogManager.isVerboseLoggingEnabled()) {
                        LogManager.d(str, "This is a recognized beacon advertisement -- %s seen", byteArrayToString(bArrLongToByteArray));
                        LogManager.d(str, "Bytes are: %s", bytesToHex(bArr2));
                    }
                }
                if (z3) {
                    if (bArr2.length > this.mLayoutSize.intValue() + startIndex || !this.mAllowPduOverflow.booleanValue()) {
                        bArrEnsureMaxSize = bArr2;
                    } else {
                        if (LogManager.isVerboseLoggingEnabled()) {
                            LogManager.d(str, "Expanding buffer because it is too short to parse: " + bArr2.length + ", needed: " + (this.mLayoutSize.intValue() + startIndex), new Object[0]);
                        }
                        bArrEnsureMaxSize = ensureMaxSize(bArr2, this.mLayoutSize.intValue() + startIndex);
                    }
                    int i5 = 0;
                    z5 = z5;
                    while (i5 < this.mIdentifierEndOffsets.size()) {
                        int iIntValue2 = this.mIdentifierEndOffsets.get(i5).intValue() + startIndex;
                        if (iIntValue2 > pdu.getEndIndex() && this.mIdentifierVariableLengthFlags.get(i5).booleanValue()) {
                            if (LogManager.isVerboseLoggingEnabled()) {
                                LogManager.d(str, "Need to truncate identifier by " + (iIntValue2 - pdu.getEndIndex()), new Object[0]);
                            }
                            int iIntValue3 = this.mIdentifierStartOffsets.get(i5).intValue() + startIndex;
                            int endIndex = pdu.getEndIndex() + 1;
                            if (endIndex <= iIntValue3) {
                                LogManager.d(str, "PDU is too short for identifer.  Packet is malformed", new Object[0]);
                                return null;
                            }
                            arrayList2.add(Identifier.fromBytes(bArrEnsureMaxSize, iIntValue3, endIndex, this.mIdentifierLittleEndianFlags.get(i5).booleanValue()));
                        } else if (iIntValue2 > pdu.getEndIndex() && !this.mAllowPduOverflow.booleanValue()) {
                            if (LogManager.isVerboseLoggingEnabled()) {
                                LogManager.d(str, "Cannot parse identifier " + i5 + " because PDU is too short.  endIndex: " + iIntValue2 + " PDU endIndex: " + pdu.getEndIndex(), new Object[0]);
                            }
                            z5 = true;
                        } else {
                            arrayList2.add(Identifier.fromBytes(bArrEnsureMaxSize, this.mIdentifierStartOffsets.get(i5).intValue() + startIndex, iIntValue2 + 1, this.mIdentifierLittleEndianFlags.get(i5).booleanValue()));
                        }
                        i5++;
                        z5 = z5;
                    }
                    for (int i6 = 0; i6 < this.mDataEndOffsets.size(); i6++) {
                        int iIntValue4 = this.mDataEndOffsets.get(i6).intValue() + startIndex;
                        if (iIntValue4 > pdu.getEndIndex() && !this.mAllowPduOverflow.booleanValue()) {
                            if (LogManager.isVerboseLoggingEnabled()) {
                                LogManager.d(str, "Cannot parse data field " + i6 + " because PDU is too short.  endIndex: " + iIntValue4 + " PDU endIndex: " + pdu.getEndIndex() + ".  Setting value to 0", new Object[0]);
                            }
                            arrayList3.add(new Long(0L));
                        } else {
                            arrayList3.add(Long.decode(byteArrayToFormattedString(bArrEnsureMaxSize, this.mDataStartOffsets.get(i6).intValue() + startIndex, iIntValue4, this.mDataLittleEndianFlags.get(i6).booleanValue())));
                        }
                    }
                    if (this.mPowerStartOffset != null) {
                        int iIntValue5 = this.mPowerEndOffset.intValue() + startIndex;
                        try {
                            if (iIntValue5 > pdu.getEndIndex() && !this.mAllowPduOverflow.booleanValue()) {
                                try {
                                    if (LogManager.isVerboseLoggingEnabled()) {
                                        LogManager.d(str, "Cannot parse power field because PDU is too short.  endIndex: " + iIntValue5 + " PDU endIndex: " + pdu.getEndIndex(), new Object[0]);
                                    }
                                } catch (NullPointerException | NumberFormatException unused) {
                                }
                                z5 = true;
                            } else {
                                int i7 = Integer.parseInt(byteArrayToFormattedString(bArrEnsureMaxSize, this.mPowerStartOffset.intValue() + startIndex, this.mPowerEndOffset.intValue() + startIndex, false)) + this.mDBmCorrection.intValue();
                                if (i7 > 127) {
                                    i7 -= 256;
                                }
                                iIntValue = i7;
                            }
                        } catch (NullPointerException | NumberFormatException unused2) {
                        }
                    } else {
                        Integer num2 = this.mDBmCorrection;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                    }
                    bArr2 = bArrEnsureMaxSize;
                    if (!z5) {
                        i2 = startIndex;
                        i4 = iIntValue;
                        z2 = true;
                        break;
                    }
                }
                i2 = startIndex;
                str = str;
                it3 = it;
                i3 = 0;
                z5 = z5;
            }
        }
        if (!z2) {
            return null;
        }
        int i8 = this.mMatchingBeaconTypeCodeEndOffset != null ? Integer.parseInt(byteArrayToFormattedString(bArr2, this.mMatchingBeaconTypeCodeStartOffset.intValue() + i2, this.mMatchingBeaconTypeCodeEndOffset.intValue() + i2, false)) : -1;
        boolean z7 = z;
        int i9 = Integer.parseInt(byteArrayToFormattedString(bArr2, i2, i2 + 1, z7));
        if (bluetoothDevice != null) {
            address = bluetoothDevice.getAddress();
            try {
                name = bluetoothDevice.getName();
                z4 = false;
            } catch (SecurityException unused3) {
                z4 = false;
                LogManager.d(str, "Cannot read device name without Manifest.permission.BLUETOOTH_CONNECT", new Object[0]);
                name = null;
            }
        } else {
            z4 = false;
            address = null;
            name = null;
        }
        beacon.mIdentifiers = arrayList2;
        beacon.mDataFields = arrayList3;
        beacon.mRssi = i;
        beacon.mBeaconTypeCode = i8;
        Long l = this.mServiceUuid;
        if (l != null) {
            beacon.mServiceUuid = (int) l.longValue();
        } else {
            beacon.mServiceUuid = -1;
        }
        beacon.mBluetoothAddress = address;
        beacon.mBluetoothName = name;
        beacon.mManufacturer = i9;
        beacon.mParserIdentifier = this.mIdentifier;
        beacon.mMultiFrameBeacon = (this.extraParsers.size() > 0 || this.mExtraFrame.booleanValue()) ? z7 : z4;
        beacon.mFirstCycleDetectionTimestamp = j;
        beacon.mLastCycleDetectionTimestamp = j;
        beacon.mLastPacketRawBytes = bArr2;
        beacon.mTxPower = i4;
        return beacon;
    }

    @TargetApi(9)
    public byte[] getBeaconAdvertisementData(Beacon beacon) {
        if (beacon.getIdentifiers().size() != getIdentifierCount()) {
            throw new IllegalArgumentException("Beacon has " + beacon.getIdentifiers().size() + " identifiers but format requires " + getIdentifierCount());
        }
        Integer num = this.mMatchingBeaconTypeCodeEndOffset;
        int iIntValue = (num == null || num.intValue() <= -1) ? -1 : this.mMatchingBeaconTypeCodeEndOffset.intValue();
        Integer num2 = this.mPowerEndOffset;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.mPowerEndOffset.intValue();
        }
        for (int i = 0; i < this.mIdentifierEndOffsets.size(); i++) {
            if (this.mIdentifierEndOffsets.get(i) != null && this.mIdentifierEndOffsets.get(i).intValue() > iIntValue) {
                iIntValue = this.mIdentifierEndOffsets.get(i).intValue();
            }
        }
        for (int i2 = 0; i2 < this.mDataEndOffsets.size(); i2++) {
            if (this.mDataEndOffsets.get(i2) != null && this.mDataEndOffsets.get(i2).intValue() > iIntValue) {
                iIntValue = this.mDataEndOffsets.get(i2).intValue();
            }
        }
        int byteCount = 0;
        for (int i3 = 0; i3 < this.mIdentifierStartOffsets.size(); i3++) {
            if (this.mIdentifierVariableLengthFlags.get(i3).booleanValue()) {
                byteCount = (byteCount + beacon.getIdentifier(i3).getByteCount()) - ((this.mIdentifierEndOffsets.get(i3).intValue() - this.mIdentifierStartOffsets.get(i3).intValue()) + 1);
            }
        }
        byte[] bArr = new byte[(iIntValue + byteCount) - 1];
        if (this.mMatchingBeaconTypeCodeEndOffset != null) {
            getMatchingBeaconTypeCode().getClass();
            for (int iIntValue2 = this.mMatchingBeaconTypeCodeStartOffset.intValue(); iIntValue2 <= this.mMatchingBeaconTypeCodeEndOffset.intValue(); iIntValue2++) {
                bArr[iIntValue2 - 2] = (byte) ((getMatchingBeaconTypeCode().longValue() >> ((this.mMatchingBeaconTypeCodeEndOffset.intValue() - iIntValue2) * 8)) & 255);
            }
        }
        for (int i4 = 0; i4 < this.mIdentifierStartOffsets.size(); i4++) {
            byte[] byteArrayOfSpecifiedEndianness = beacon.getIdentifier(i4).toByteArrayOfSpecifiedEndianness(!this.mIdentifierLittleEndianFlags.get(i4).booleanValue());
            if (byteArrayOfSpecifiedEndianness.length < getIdentifierByteCount(i4)) {
                if (!this.mIdentifierVariableLengthFlags.get(i4).booleanValue()) {
                    if (this.mIdentifierLittleEndianFlags.get(i4).booleanValue()) {
                        byteArrayOfSpecifiedEndianness = Arrays.copyOf(byteArrayOfSpecifiedEndianness, getIdentifierByteCount(i4));
                    } else {
                        byte[] bArr2 = new byte[getIdentifierByteCount(i4)];
                        System.arraycopy(byteArrayOfSpecifiedEndianness, 0, bArr2, getIdentifierByteCount(i4) - byteArrayOfSpecifiedEndianness.length, byteArrayOfSpecifiedEndianness.length);
                        byteArrayOfSpecifiedEndianness = bArr2;
                    }
                }
                LogManager.d("BeaconParser", "Expanded identifier because it is too short.  It is now: " + byteArrayToString(byteArrayOfSpecifiedEndianness), new Object[0]);
            } else if (byteArrayOfSpecifiedEndianness.length > getIdentifierByteCount(i4)) {
                if (this.mIdentifierLittleEndianFlags.get(i4).booleanValue()) {
                    byteArrayOfSpecifiedEndianness = Arrays.copyOfRange(byteArrayOfSpecifiedEndianness, getIdentifierByteCount(i4) - byteArrayOfSpecifiedEndianness.length, getIdentifierByteCount(i4));
                } else {
                    byteArrayOfSpecifiedEndianness = Arrays.copyOf(byteArrayOfSpecifiedEndianness, getIdentifierByteCount(i4));
                }
                LogManager.d("BeaconParser", "Truncated identifier because it is too long.  It is now: " + byteArrayToString(byteArrayOfSpecifiedEndianness), new Object[0]);
            } else {
                LogManager.d("BeaconParser", "Identifier size is just right: " + byteArrayToString(byteArrayOfSpecifiedEndianness), new Object[0]);
            }
            for (int iIntValue3 = this.mIdentifierStartOffsets.get(i4).intValue(); iIntValue3 <= (this.mIdentifierStartOffsets.get(i4).intValue() + byteArrayOfSpecifiedEndianness.length) - 1; iIntValue3++) {
                bArr[iIntValue3 - 2] = byteArrayOfSpecifiedEndianness[iIntValue3 - this.mIdentifierStartOffsets.get(i4).intValue()];
            }
        }
        Integer num3 = this.mPowerStartOffset;
        if (num3 != null && this.mPowerEndOffset != null && num3.intValue() >= 2) {
            for (int iIntValue4 = this.mPowerStartOffset.intValue(); iIntValue4 <= this.mPowerEndOffset.intValue(); iIntValue4++) {
                bArr[iIntValue4 - 2] = (byte) ((beacon.getTxPower() >> ((iIntValue4 - this.mPowerStartOffset.intValue()) * 8)) & 255);
            }
        }
        for (int i5 = 0; i5 < this.mDataStartOffsets.size(); i5++) {
            long jLongValue = beacon.getDataFields().get(i5).longValue();
            int iIntValue5 = this.mDataEndOffsets.get(i5).intValue() - this.mDataStartOffsets.get(i5).intValue();
            for (int i6 = 0; i6 <= iIntValue5; i6++) {
                bArr[(this.mDataStartOffsets.get(i5).intValue() - 2) + (!this.mDataLittleEndianFlags.get(i5).booleanValue() ? iIntValue5 - i6 : i6)] = (byte) ((jLongValue >> (i6 * 8)) & 255);
            }
        }
        return bArr;
    }

    public int getIdentifierByteCount(int i) {
        return (this.mIdentifierEndOffsets.get(i).intValue() - this.mIdentifierStartOffsets.get(i).intValue()) + 1;
    }

    public int getIdentifierCount() {
        return this.mIdentifierStartOffsets.size();
    }

    public String getLayout() {
        return this.mBeaconLayout;
    }

    protected static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static class BeaconLayoutException extends RuntimeException {
        public BeaconLayoutException(String str) {
            super(str);
        }
    }

    public static byte[] longToByteArray(long j, int i) {
        return longToByteArray(j, i, true);
    }

    public static byte[] longToByteArray(long j, int i, boolean z) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = ((i - (z ? i2 : (i - i2) - 1)) - 1) * 8;
            bArr[i2] = (byte) ((j & (255 << i3)) >> i3);
        }
        return bArr;
    }

    private int calculateLayoutSize() {
        List<Integer> list = this.mIdentifierEndOffsets;
        int iIntValue = 0;
        if (list != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (iIntValue2 > iIntValue) {
                    iIntValue = iIntValue2;
                }
            }
        }
        List<Integer> list2 = this.mDataEndOffsets;
        if (list2 != null) {
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                int iIntValue3 = it2.next().intValue();
                if (iIntValue3 > iIntValue) {
                    iIntValue = iIntValue3;
                }
            }
        }
        Integer num = this.mPowerEndOffset;
        if (num != null && num.intValue() > iIntValue) {
            iIntValue = this.mPowerEndOffset.intValue();
        }
        Integer num2 = this.mServiceUuidEndOffset;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.mServiceUuidEndOffset.intValue();
        }
        return iIntValue + 1;
    }

    private boolean byteArraysMatch(byte[] bArr, int i, byte[] bArr2) {
        int length = bArr2.length;
        if (bArr.length - i < length) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private String byteArrayToString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private String byteArrayToFormattedString(byte[] bArr, int i, int i2, boolean z) {
        int i3 = i2 - i;
        int i4 = i3 + 1;
        byte[] bArr2 = new byte[i4];
        if (z) {
            for (int i5 = 0; i5 <= i3; i5++) {
                bArr2[i5] = bArr[((i + i4) - 1) - i5];
            }
        } else {
            for (int i6 = 0; i6 <= i3; i6++) {
                bArr2[i6] = bArr[i + i6];
            }
        }
        if (i4 < 5) {
            long jPow = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                jPow += ((long) (bArr2[(i4 - i7) - 1] & 255)) * ((long) Math.pow(256.0d, ((double) i7) * 1.0d));
            }
            return Long.toString(jPow);
        }
        String strBytesToHex = bytesToHex(bArr2);
        if (i4 == 16) {
            return strBytesToHex.substring(0, 8) + "-" + strBytesToHex.substring(8, 12) + "-" + strBytesToHex.substring(12, 16) + "-" + strBytesToHex.substring(16, 20) + "-" + strBytesToHex.substring(20, 32);
        }
        return "0x" + strBytesToHex;
    }

    @TargetApi(9)
    private byte[] ensureMaxSize(byte[] bArr, int i) {
        return bArr.length >= i ? bArr : Arrays.copyOf(bArr, i);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mMatchingBeaconTypeCode, this.mIdentifierStartOffsets, this.mIdentifierEndOffsets, this.mIdentifierLittleEndianFlags, this.mDataStartOffsets, this.mDataEndOffsets, this.mDataLittleEndianFlags, this.mIdentifierVariableLengthFlags, this.mMatchingBeaconTypeCodeStartOffset, this.mMatchingBeaconTypeCodeEndOffset, this.mServiceUuidStartOffset, this.mServiceUuidEndOffset, this.mServiceUuid, this.mServiceUuid128Bit, this.mExtraFrame, this.mPowerStartOffset, this.mPowerEndOffset, this.mDBmCorrection, this.mLayoutSize, this.mAllowPduOverflow, this.mIdentifier, this.mHardwareAssistManufacturers, this.extraParsers});
    }

    public boolean equals(Object obj) {
        String str;
        try {
            BeaconParser beaconParser = (BeaconParser) obj;
            String str2 = beaconParser.mBeaconLayout;
            return str2 != null && str2.equals(this.mBeaconLayout) && (str = beaconParser.mIdentifier) != null && str.equals(this.mIdentifier);
        } catch (ClassCastException unused) {
            return false;
        }
    }
}
