package com.assaabloy.seos.access.grapefruit;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.Adf;
import com.assaabloy.seos.access.domain.AdfDto;
import com.assaabloy.seos.access.domain.AdfDtoEntry;
import com.assaabloy.seos.access.domain.AdfKeysetProtectedKey;
import com.assaabloy.seos.access.domain.KeyProtectionWrapProvider;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.StrictByteArrayInputStream;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class PartnerLiteEncoder {
    private static final ApduCommand AMR_COMMAND;
    private static final SeosTag AMR_TAG = new SeosTag(97);
    private static final int APDU_HEADER_SIZE = 5;
    public static final int ENCODE_SCRIPT_MAX_SIZE;
    private static final byte[] SUBKEY_MAC_BUFFER;

    static class NoKeyProtectionProvider implements KeyProtectionWrapProvider {
        NoKeyProtectionProvider() {
        }

        @Override // com.assaabloy.seos.access.domain.KeyProtectionWrapProvider
        public AdfKeysetProtectedKey protect(SymmetricKey symmetricKey) {
            return new AdfKeysetProtectedKey(symmetricKey.getBytes(), "plain");
        }
    }

    public static class NoKeyReWrapper implements KeyReWrapper {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int c;
        private static long d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r6, byte r7, byte r8) {
            /*
                int r8 = r8 * 2
                int r0 = r8 + 1
                int r6 = r6 * 3
                int r6 = 3 - r6
                byte[] r1 = com.assaabloy.seos.access.grapefruit.PartnerLiteEncoder.NoKeyReWrapper.$$c
                int r7 = r7 * 57
                int r7 = r7 + 65
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L18
                r7 = r6
                r3 = r1
                r4 = r2
                r1 = r8
                goto L30
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r7
                int r6 = r6 + 1
                r0[r3] = r4
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L26:
                int r3 = r3 + 1
                r4 = r1[r6]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L30:
                int r6 = -r6
                int r6 = r6 + r1
                r1 = r7
                r7 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.grapefruit.PartnerLiteEncoder.NoKeyReWrapper.$$e(short, byte, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            e = 0;
            c = 1;
            d = 379604950768939908L;
        }

        NoKeyReWrapper() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x01fc  */
        /* JADX WARN: Code duplicated, block: B:47:0x01fd  */
        private static void a(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            long j;
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 41) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            j jVar = new j();
            jVar.c = i;
            int length = cArr.length;
            long[] jArr = new long[length];
            int i2 = 0;
            jVar.d = 0;
            while (true) {
                int i3 = jVar.d;
                if (i3 >= cArr.length) {
                    break;
                }
                int i4 = $11 + 77;
                $10 = i4 % 128;
                int i5 = i4 % 2;
                Class cls = Integer.TYPE;
                if (i5 != 0) {
                    char c2 = cArr[i3];
                    try {
                        Object[] objArr2 = new Object[3];
                        objArr2[2] = jVar;
                        objArr2[1] = jVar;
                        objArr2[i2] = Integer.valueOf(c2);
                        Object objE = e.e(-1881854752);
                        if (objE == null) {
                            byte b = (byte) i2;
                            byte b2 = (byte) (b + 1);
                            j = -7096014240360990763L;
                            objE = e.a(1237 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i2), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 699471353, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{cls, Object.class, Object.class});
                        } else {
                            j = -7096014240360990763L;
                        }
                        jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() % (d % j);
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = jVar;
                        objArr3[i2] = jVar;
                        Object objE2 = e.e(-1500649909);
                        if (objE2 == null) {
                            byte b3 = (byte) i2;
                            byte b4 = b3;
                            objE2 = e.a(976 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(i2) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i2) == 0.0d ? 0 : -1)), (char) (8784 - View.MeasureSpec.getSize(i2)), 15327058, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE2).invoke(null, objArr3);
                    } catch (Throwable th2) {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    char c3 = cArr[i3];
                    Object[] objArr4 = new Object[3];
                    objArr4[2] = jVar;
                    objArr4[1] = jVar;
                    objArr4[i2] = Integer.valueOf(c3);
                    Object objE3 = e.e(-1881854752);
                    if (objE3 == null) {
                        byte b5 = (byte) i2;
                        byte b10 = (byte) (b5 + 1);
                        objE3 = e.a(1236 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i2, i2), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i2, i2) + 19, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), 699471353, false, $$e(b5, b10, (byte) (b10 - 1)), new Class[]{cls, Object.class, Object.class});
                    }
                    jArr[i3] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (d ^ (-7096014240360990763L));
                    Object[] objArr5 = new Object[2];
                    objArr5[1] = jVar;
                    objArr5[i2] = jVar;
                    Object objE4 = e.e(-1500649909);
                    if (objE4 == null) {
                        byte b11 = (byte) i2;
                        byte b12 = b11;
                        objE4 = e.a(976 - (ViewConfiguration.getLongPressTimeout() >> 16), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 8783), 15327058, false, $$e(b11, b12, b12), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    i2 = 0;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr2 = new char[length];
            jVar.d = 0;
            while (true) {
                int i10 = jVar.d;
                if (i10 >= cArr.length) {
                    String str2 = new String(cArr2);
                    $11 = ($10 + 107) % 128;
                    objArr[0] = str2;
                    return;
                }
                $11 = ($10 + 67) % 128;
                cArr2[i10] = (char) jArr[i10];
                Object[] objArr6 = {jVar, jVar};
                Object objE5 = e.e(-1500649909);
                if (objE5 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE5 = e.a(977 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getEdgeSlop() >> 16) + 19, (char) (8783 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 15327058, false, $$e(b13, b14, b14), new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0029  */
        /* JADX WARN: Code duplicated, block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void b(int r5, byte r6, short r7, java.lang.Object[] r8) {
            /*
                int r7 = r7 * 3
                int r0 = r7 + 1
                int r6 = r6 * 4
                int r6 = 99 - r6
                byte[] r1 = com.assaabloy.seos.access.grapefruit.PartnerLiteEncoder.NoKeyReWrapper.$$a
                int r5 = r5 * 4
                int r5 = 3 - r5
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L17
                r3 = r6
                r6 = r7
                r4 = r2
                goto L2b
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                int r5 = r5 + 1
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L29
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L29:
                r3 = r1[r5]
            L2b:
                int r6 = r6 + r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.grapefruit.PartnerLiteEncoder.NoKeyReWrapper.b(int, byte, short, java.lang.Object[]):void");
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(int r36, int r37) {
            /*
                Method dump skipped, instruction units count: 2511
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.grapefruit.PartnerLiteEncoder.NoKeyReWrapper.d(int, int):java.lang.Object[]");
        }

        static void init$0() {
            $$a = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
            $$b = 245;
        }

        static void init$1() {
            $$c = new byte[]{104, -108, 33, 122};
            $$d = SignalFilter.MAX_RSSI;
        }

        @Override // com.assaabloy.seos.access.grapefruit.KeyReWrapper
        public byte[] reWrap(byte[] bArr) {
            int i = e + 105;
            int i2 = i % 128;
            c = i2;
            if (i % 2 == 0) {
                throw null;
            }
            e = (i2 + 71) % 128;
            return bArr;
        }
    }

    static {
        EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
        SUBKEY_MAC_BUFFER = new byte[encryptionAlgorithm.blockSize()];
        AMR_COMMAND = SeosApduFactory.amrCommand();
        ENCODE_SCRIPT_MAX_SIZE = 254 - encryptionAlgorithm.blockSize();
    }

    private PartnerLiteEncoder() {
    }

    private static ScriptLine cycleOutputStream(ScriptLine scriptLine, List<ScriptLine> list) {
        if (scriptLine.length() > 0) {
            list.add(scriptLine);
        }
        return new ScriptLine();
    }

    public static List<ScriptLine> encode(Adf adf) {
        return splitAndAppendAmrHeader(adf.serialize(new NoKeyProtectionProvider(), EncryptionAlgorithm.AES_128, HashAlgorithm.SHA_256), new NoKeyReWrapper(), new NullSafeSeosDataFilter(), ENCODE_SCRIPT_MAX_SIZE);
    }

    private static int keysetEntryLength(AdfDtoEntry adfDtoEntry) {
        int length = adfDtoEntry.getValue().length;
        int size = adfDtoEntry.getKeys().size();
        EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
        return length + (size * encryptionAlgorithm.keySize()) + encryptionAlgorithm.blockSize();
    }

    public static List<ScriptLine> split(AdfDto adfDto, KeyReWrapper keyReWrapper, SeosDataFilter seosDataFilter, int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        ScriptLine scriptLine = new ScriptLine();
        for (AdfDtoEntry adfDtoEntry : adfDto.getEntries()) {
            if (adfDtoEntry.getType() == AdfDtoEntry.Type.KEYSET) {
                scriptLine.append(new FluentOutputStream().write(adfDtoEntry.seosTag().toBytes()).writeLength(keysetEntryLength(adfDtoEntry)).write(adfDtoEntry.getValue()));
                ScriptLine scriptLineCycleOutputStream = cycleOutputStream(scriptLine, arrayList);
                Iterator<AdfKeysetProtectedKey> it = adfDtoEntry.getKeys().iterator();
                while (it.hasNext()) {
                    scriptLineCycleOutputStream.appendKey(keyReWrapper.reWrap(it.next().getProtectedData()));
                }
                scriptLine = cycleOutputStream(scriptLineCycleOutputStream, arrayList);
                scriptLine.append(SUBKEY_MAC_BUFFER);
            } else {
                byte[] bArrFilter = seosDataFilter.filter(adfDtoEntry);
                scriptLine.append(new FluentOutputStream().write(new SeosTag(adfDtoEntry.getTag()).toBytes()).writeLength(bArrFilter.length).write(bArrFilter));
            }
        }
        cycleOutputStream(scriptLine, arrayList);
        Iterator it2 = arrayList.iterator();
        int length = 0;
        while (it2.hasNext()) {
            length += ((ScriptLine) it2.next()).length();
        }
        ((ScriptLine) arrayList.get(0)).appendPrefix(new FluentOutputStream().write(AMR_TAG.toBytes()).writeLength(length, 2).toByteArray());
        return splitToMaxLength(arrayList, i);
    }

    public static List<ScriptLine> splitAndAppendAmrHeader(AdfDto adfDto, KeyReWrapper keyReWrapper, SeosDataFilter seosDataFilter, int i) throws IOException {
        List<ScriptLine> listSplit = split(adfDto, keyReWrapper, seosDataFilter, i - 5);
        for (int i2 = 0; i2 < listSplit.size(); i2++) {
            ScriptLine scriptLine = listSplit.get(i2);
            boolean z = true;
            ScriptLine scriptLineAppendPrefix = scriptLine.appendPrefix(new byte[]{(byte) scriptLine.length()});
            ApduCommand apduCommand = AMR_COMMAND;
            if (i2 >= listSplit.size() - 1) {
                z = false;
            }
            scriptLineAppendPrefix.appendPrefix(apduCommand.copyWithoutData(false, z).getHeader());
        }
        return listSplit;
    }

    private static List<ScriptLine> splitToMaxLength(List<ScriptLine> list, int i) {
        ArrayList arrayList = new ArrayList();
        Iterator<ScriptLine> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(splitToMaxLength(it.next(), i));
        }
        return arrayList;
    }

    static List<ScriptLine> splitToMaxLength(ScriptLine scriptLine, int i) {
        if (!scriptLine.isEncrypted() && scriptLine.length() > i) {
            ArrayList arrayList = new ArrayList();
            StrictByteArrayInputStream strictByteArrayInputStream = new StrictByteArrayInputStream(scriptLine.bytes());
            while (strictByteArrayInputStream.available() > 0) {
                arrayList.add(new ScriptLine(strictByteArrayInputStream.read(Math.min(i, strictByteArrayInputStream.available())), false));
            }
            return arrayList;
        }
        return Collections.singletonList(scriptLine);
    }
}
