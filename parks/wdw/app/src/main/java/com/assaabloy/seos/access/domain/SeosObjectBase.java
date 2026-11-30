package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
abstract class SeosObjectBase implements SeosObject {
    private static final byte[] $$i = null;
    private static final int $$j = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int HASH_CODE_CONSTANT = 31;
    private static char a;
    private static char b;
    private static char c;
    private static int d;
    private static char e;
    private static int f;
    private final byte[] data;
    private final SeosTag seosTag;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$k(short r6, byte r7, int r8) {
        /*
            int r6 = r6 * 2
            int r6 = 114 - r6
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r0 = com.assaabloy.seos.access.domain.SeosObjectBase.$$i
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            int r8 = r8 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r8]
        L26:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.SeosObjectBase.$$k(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        f = 1;
        e = (char) 31308;
        a = (char) 23097;
        b = (char) 19364;
        c = (char) 7414;
    }

    SeosObjectBase(SeosTag seosTag, byte[] bArr) throws Throwable {
        DataValidator.notNull(seosTag, "seosTag");
        Object[] objArr = new Object[1];
        p("ࢪᓃﮯꎌ", 4 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr);
        DataValidator.notNull(bArr, ((String) objArr[0]).intern());
        this.seosTag = seosTag;
        this.data = ArrayUtils.copy(bArr);
    }

    static void init$0() {
        $$i = new byte[]{70, -45, 102, 25};
        $$j = 215;
    }

    private static void p(String str, int i, Object[] objArr) throws Throwable {
        char c2 = 1;
        $11 = ($10 + 1) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        k kVar = new k();
        char[] cArr = new char[charArray.length];
        int i2 = 0;
        kVar.c = 0;
        int i3 = 2;
        char[] cArr2 = new char[2];
        $10 = ($11 + 93) % 128;
        while (true) {
            int i4 = kVar.c;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i);
                return;
            }
            cArr2[i2] = charArray[i4];
            cArr2[c2] = charArray[i4 + 1];
            int i5 = 58224;
            int i10 = i2;
            while (i10 < 16) {
                $11 = ($10 + 97) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[i2];
                char c5 = c2;
                int i11 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                int i12 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(c);
                    objArr2[i3] = Integer.valueOf(i12);
                    objArr2[c5] = Integer.valueOf(i11);
                    objArr2[i2] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int i13 = 2001 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int scrollBarFadeDuration = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        char threadPriority = (char) (36921 - ((Process.getThreadPriority(i2) + 20) >> 6));
                        byte b2 = (byte) i2;
                        byte b3 = b2;
                        objE = e.a(i13, scrollBarFadeDuration, threadPriority, -1173732311, false, $$k(b2, b3, (byte) (b3 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c10 = cArr2[i2];
                    int i14 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                    int i15 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(a);
                    objArr3[i3] = Integer.valueOf(i15);
                    objArr3[c5] = Integer.valueOf(i14);
                    objArr3[i2] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        byte b4 = (byte) i2;
                        byte b5 = b4;
                        objE2 = e.a(2001 - ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19, (char) (Color.alpha(i2) + 36921), -1173732311, false, $$k(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i10++;
                    c2 = c5;
                    i3 = i3;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            char c11 = c2;
            int i16 = i3;
            int i17 = kVar.c;
            cArr[i17] = cArr2[0];
            cArr[i17 + 1] = cArr2[c11];
            Object[] objArr4 = new Object[i16];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(872 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 17, (char) (52121 - (ViewConfiguration.getEdgeSlop() >> 16)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = i16;
            c2 = c11;
            i2 = 0;
        }
    }

    public boolean equals(Object obj) {
        int i = d + 15;
        int i2 = i % 128;
        f = i2;
        if (i % 2 == 0) {
            throw null;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof SeosObject) {
            SeosObject seosObject = (SeosObject) obj;
            return this.seosTag.equals(seosObject.seosTag()) && Arrays.equals(this.data, seosObject.seosData());
        }
        d = (i2 + 55) % 128;
        return false;
    }

    public int hashCode() {
        d = (f + 41) % 128;
        int iHashCode = (this.seosTag.hashCode() * HASH_CODE_CONSTANT) + Arrays.hashCode(this.data);
        int i = d + 121;
        f = i % 128;
        if (i % 2 == 0) {
            int i2 = 58 / 0;
        }
        return iHashCode;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public byte[] seosData() {
        d = (f + 73) % 128;
        byte[] bArrCopy = ArrayUtils.copy(this.data);
        int i = d + 107;
        f = i % 128;
        if (i % 2 != 0) {
            return bArrCopy;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public SeosTag seosTag() {
        int i = d + 97;
        int i2 = i % 128;
        f = i2;
        if (i % 2 == 0) {
            throw null;
        }
        SeosTag seosTag = this.seosTag;
        d = (i2 + 79) % 128;
        return seosTag;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SeosObjectBase{tag=");
        sb.append(this.seosTag);
        sb.append(", data=");
        sb.append(HexUtils.toHex(this.data));
        sb.append('}');
        String string = sb.toString();
        d = (f + 83) % 128;
        return string;
    }
}
