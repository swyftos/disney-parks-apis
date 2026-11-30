package com.assaabloy.seos.access.domain;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.m;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes13.dex */
public class Metadata extends WritableSeosObjectBase {
    public static final SeosTag METADATA_TAG = new SeosTag(65345);
    private final Map<Integer, byte[]> additionalFields;
    private final Calendar beginDate;
    private final String cardNumber;
    private final String configUrl;
    private final CredentialType credentialType;
    private final Calendar endDate;
    private final ExtendedMetadata extendedMetadata;
    private final String externalId;
    private final MetadataFormat format;
    private final String issuer;
    private final String label;
    private final byte[] oid;
    private final String type;

    public static class Builder {
        private Calendar beginDate;
        private String cardNumber;
        private String configUrl;
        private Calendar endDate;
        private ExtendedMetadata extendedMetadata;
        private String externalId;
        private final MetadataFormat format;
        private String issuer;
        private String label;
        private byte[] oid;
        private String type;
        private CredentialType credentialType = CredentialType.SEOS;
        private Map<Integer, byte[]> additionalFields = new HashMap();

        public Builder(MetadataFormat metadataFormat) {
            this.format = metadataFormat;
        }

        public Metadata build() {
            return new Metadata(this.format, this.oid, this.credentialType, this.externalId, this.label, this.beginDate, this.endDate, this.configUrl, this.issuer, this.type, this.cardNumber, this.additionalFields, this.extendedMetadata);
        }

        public Builder withAdditionalField(int i, byte[] bArr) {
            if (i > 31) {
                throw new IllegalArgumentException("Tag number must not be higher than 0x1F");
            }
            if (MetadataFormat.isReservedTag(i)) {
                StringBuilder sb = new StringBuilder("Tag ");
                sb.append(Integer.toHexString(i));
                sb.append(" is reserved");
                throw new IllegalArgumentException(sb.toString());
            }
            if (!this.additionalFields.containsKey(Integer.valueOf(i))) {
                this.additionalFields.put(Integer.valueOf(i), bArr);
                return this;
            }
            StringBuilder sb2 = new StringBuilder("Tag ");
            sb2.append(Integer.toHexString(i));
            sb2.append(" is already defined");
            throw new IllegalArgumentException(sb2.toString());
        }

        public Builder withBeginDate(Calendar calendar) {
            this.beginDate = calendar;
            return this;
        }

        public Builder withCardNumber(String str) {
            this.cardNumber = str;
            return this;
        }

        public Builder withConfigUrl(String str) {
            this.configUrl = str;
            return this;
        }

        public Builder withCredentialType(CredentialType credentialType) {
            this.credentialType = credentialType;
            return this;
        }

        public Builder withEndDate(Calendar calendar) {
            this.endDate = calendar;
            return this;
        }

        public Builder withExtendedMetadata(ExtendedMetadata extendedMetadata) {
            this.extendedMetadata = extendedMetadata;
            return this;
        }

        public Builder withExternalId(String str) {
            this.externalId = str;
            return this;
        }

        public Builder withIssuer(String str) {
            this.issuer = str;
            return this;
        }

        public Builder withLabel(String str) {
            this.label = str;
            return this;
        }

        public Builder withOid(byte[] bArr) {
            this.oid = ArrayUtils.copy(bArr);
            return this;
        }

        public Builder withType(String str) {
            this.type = str;
            return this;
        }
    }

    public enum CredentialType {
        SEOS((byte) 0),
        MIFARE((byte) 1),
        ICLASS((byte) 2);

        private final byte code;

        CredentialType(byte b) {
            this.code = b;
        }

        static CredentialType parse(byte[] bArr) {
            if (bArr.length != 1) {
                throw new IllegalArgumentException("Invalid octet length");
            }
            byte b = bArr[0];
            for (CredentialType credentialType : values()) {
                if (credentialType.code == b) {
                    return credentialType;
                }
            }
            return SEOS;
        }

        final byte code() {
            return this.code;
        }
    }

    public static class Parser implements Parsable<Metadata> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static int b;
        private static long c;
        private static int d;
        private static int e;
        private static int f;

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, short r6, int r7) {
            /*
                byte[] r0 = com.assaabloy.seos.access.domain.Metadata.Parser.$$a
                int r7 = r7 + 102
                int r6 = r6 * 2
                int r1 = r6 + 1
                int r5 = r5 * 2
                int r5 = r5 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L14
                r4 = r6
                r3 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r6) goto L20
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L20:
                int r3 = r3 + 1
                r4 = r0[r5]
            L24:
                int r7 = r7 + r4
                int r5 = r5 + 1
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Metadata.Parser.$$c(int, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            b = 0;
            f = 1;
            c = -5063132714524906105L;
            d = 739601799;
            a = (char) 8655;
            e = -2108220174;
        }

        Parser() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r33, int r34, int r35) {
            /*
                Method dump skipped, instruction units count: 2946
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Metadata.Parser.a(android.content.Context, int, int):java.lang.Object[]");
        }

        private static void g(String str, char c2, String str2, int i, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            String str4 = ResidentOffersDataFactory.EMPTY_STRING;
            int i2 = $10 + 47;
            int i3 = i2 % 128;
            $11 = i3;
            int i4 = 2;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (str3 != null) {
                $10 = (i3 + 109) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            if (str != null) {
                $10 = ($11 + 85) % 128;
                charArray2 = str.toCharArray();
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            h hVar = new h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = charArray3.length;
            char[] cArr4 = new char[length2];
            int i5 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(charArray3, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            cArr4[2] = (char) (cArr4[2] + ((char) i));
            int length3 = cArr2.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $10 = ($11 + 17) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = e.e(362015621);
                    if (objE == null) {
                        objE = e.a(TextUtils.indexOf(str4, str4, i5, i5) + 840, 16 - (ExpandableListView.getPackedPositionForGroup(i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == 0L ? 0 : -1)), (char) (59309 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i5;
                        byte b3 = b2;
                        objE2 = e.a(1200 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (ViewConfiguration.getLongPressTimeout() >> 16) + 18, (char) (TypedValue.complexToFloat(i5) > 0.0f ? 1 : (TypedValue.complexToFloat(i5) == 0.0f ? 0 : -1)), 1884845281, false, $$c(b2, b3, (byte) (b3 | 11)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                    int i10 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i4] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i10);
                    objArr4[i5] = hVar;
                    Object objE3 = e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        int i11 = (ViewConfiguration.getZoomControlsTimeout() > r13 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r13 ? 0 : -1)) + 2137;
                        int i12 = 21 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1));
                        int i13 = i5;
                        char cResolveSize = (char) View.resolveSize(i13, i13);
                        byte b4 = (byte) i13;
                        byte b5 = b4;
                        objE3 = e.a(i11, i12, cResolveSize, -668933860, false, $$c(b4, b5, (byte) (b5 | 10)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i14 = cArr3[iIntValue2] * 32718;
                    char c3 = cArr4[iIntValue];
                    int i15 = i4;
                    Object[] objArr5 = new Object[i15];
                    objArr5[1] = Integer.valueOf(c3);
                    objArr5[0] = Integer.valueOf(i14);
                    Object objE4 = e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE4 = e.a((Process.myPid() >> 22) + 2040, 20 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) View.resolveSize(0, 0), 1325999519, false, $$c(b10, b11, (byte) (b11 | 19)), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c4 = hVar.e;
                    cArr3[iIntValue2] = c4;
                    int i16 = hVar.d;
                    cArr5[i16] = (char) (((((long) (c4 ^ cArr2[i16])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) d) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) a) ^ (-5063132714524906105L)))));
                    hVar.d = i16 + 1;
                    i4 = i15;
                    str4 = str4;
                    obj = null;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr5);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0175  */
        /* JADX WARN: Code duplicated, block: B:41:0x0176  */
        private static void h(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i4;
            Throwable cause;
            int i5 = $11 + 123;
            int i10 = i5 % 128;
            $10 = i10;
            if (i5 % 2 != 0) {
                throw null;
            }
            if (str != null) {
                $11 = (i10 + 17) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            m mVar = new m();
            char[] cArr2 = new char[i];
            int i11 = 0;
            mVar.d = 0;
            while (true) {
                int i12 = mVar.d;
                if (i12 >= i) {
                    break;
                }
                char c2 = cArr[i12];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i12] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(e);
                    objArr2[i11] = Integer.valueOf(c3);
                    Object objE = e.e(-1799938123);
                    if (objE == null) {
                        int scrollBarFadeDuration = 1274 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int threadPriority = ((Process.getThreadPriority(i11) + 20) >> 6) + 19;
                        char cResolveSize = (char) View.resolveSize(i11, i11);
                        byte b2 = (byte) i11;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = e.a(scrollBarFadeDuration, threadPriority, cResolveSize, 852698796, false, str$$c, new Class[]{cls, cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[r13] = mVar;
                    objArr3[i11] = mVar;
                    Object objE2 = e.e(224540892);
                    if (objE2 == null) {
                        int i13 = i11;
                        byte b4 = (byte) i13;
                        objE2 = e.a(1160 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i13), (char) (4787 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1425669691, false, $$c(b4, b4, (byte) (-$$a[1])), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $11 = ($10 + 39) % 128;
                    i11 = 0;
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            if (i2 > 0) {
                mVar.c = i2;
                char[] cArr3 = new char[i];
                i4 = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i);
                int i14 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i - i14, i14);
                int i15 = mVar.c;
                System.arraycopy(cArr3, i15, cArr2, 0, i - i15);
                $11 = ($10 + 5) % 128;
            } else {
                i4 = 0;
            }
            if (z) {
                char[] cArr4 = new char[i];
                mVar.d = i4;
                while (true) {
                    int i16 = mVar.d;
                    if (i16 >= i) {
                        break;
                    }
                    cArr4[i16] = cArr2[(i - i16) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = e.e(224540892);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        objE3 = e.a(1160 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 19 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (View.combineMeasuredStates(0, 0) + 4786), -1425669691, false, $$c(b5, b5, (byte) (-$$a[1])), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        static void init$0() {
            $$a = new byte[]{60, -2, 33, -93};
            $$b = 115;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = b + 91;
            f = i % 128;
            if (i % 2 == 0) {
                seosTag.equals(Metadata.METADATA_TAG);
                throw null;
            }
            boolean zEquals = seosTag.equals(Metadata.METADATA_TAG);
            int i2 = f + 65;
            b = i2 % 128;
            if (i2 % 2 == 0) {
                return zEquals;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            f = (b + 57) % 128;
            Metadata metadata = parse(seosTag, seosTag2, bArr);
            b = (f + 29) % 128;
            return metadata;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public Metadata parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            MetadataFormat[] metadataFormatArrValues;
            int length;
            int i;
            int i2 = b + 123;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                metadataFormatArrValues = MetadataFormat.values();
                length = metadataFormatArrValues.length;
                i = 1;
            } else {
                metadataFormatArrValues = MetadataFormat.values();
                length = metadataFormatArrValues.length;
                i = 0;
            }
            while (i < length) {
                int i3 = f + 23;
                b = i3 % 128;
                try {
                    if (i3 % 2 == 0) {
                        return metadataFormatArrValues[i].parseContent(bArr);
                    }
                    int i4 = 5 / 0;
                    return metadataFormatArrValues[i].parseContent(bArr);
                } catch (Exception unused) {
                    i++;
                }
            }
            return MetadataFormat.SPECIFICATION.parseContent(bArr);
        }
    }

    Metadata(MetadataFormat metadataFormat, byte[] bArr, CredentialType credentialType, String str, String str2, Calendar calendar, Calendar calendar2, String str3, String str4, String str5, String str6, Map<Integer, byte[]> map, ExtendedMetadata extendedMetadata) {
        super(METADATA_TAG, new byte[0], false, AmrObjectPriority.RESERVED_TAGS_PRIORITY);
        this.format = metadataFormat;
        this.oid = ArrayUtils.copy(bArr);
        this.credentialType = credentialType;
        this.externalId = str;
        this.label = str2;
        this.beginDate = calendar;
        this.endDate = calendar2;
        this.configUrl = str3;
        this.issuer = str4;
        this.type = str5;
        this.cardNumber = str6;
        this.additionalFields = map;
        this.extendedMetadata = extendedMetadata;
    }

    public byte[] additionalField(int i) {
        Map<Integer, byte[]> map = this.additionalFields;
        if (i >= 128 && i <= 159) {
            i -= 128;
        }
        return map.get(Integer.valueOf(i));
    }

    public String additionalFieldAsString(int i) {
        byte[] bArrAdditionalField = additionalField(i);
        if (bArrAdditionalField != null) {
            return Strings.fromUTF8ByteArray(bArrAdditionalField);
        }
        return null;
    }

    Map<Integer, byte[]> additionalFields() {
        return Collections.unmodifiableMap(this.additionalFields);
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        return super.amrObjectPriority();
    }

    public Calendar beginDate() {
        return this.beginDate;
    }

    public String cardNumber() {
        return this.cardNumber;
    }

    public String configUrl() {
        return this.configUrl;
    }

    public CredentialType credentialType() {
        return this.credentialType;
    }

    public Calendar endDate() {
        return this.endDate;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ExtendedMetadata extendedMetadata() {
        return this.extendedMetadata;
    }

    public String externalId() {
        return this.externalId;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public String issuer() {
        return this.issuer;
    }

    public String label() {
        return this.label;
    }

    public byte[] oid() {
        return ArrayUtils.copy(this.oid);
    }

    public String readbackUrl() {
        return additionalFieldAsString(10);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public byte[] seosData() {
        return this.format.encodeContent(this);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public String type() {
        return this.type;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }
}
