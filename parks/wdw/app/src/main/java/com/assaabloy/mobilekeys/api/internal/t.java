package com.assaabloy.mobilekeys.api.internal;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.domain.SeosTag;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;

/* JADX INFO: loaded from: classes13.dex */
public final class t {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    public static final SeosTag c;
    public static final t d;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private final String a;
    private final int b;
    private final int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, int r6, int r7) {
        /*
            int r5 = r5 * 2
            int r5 = 104 - r5
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.t.$$a
            int r6 = r6 * 4
            int r1 = 1 - r6
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L18
            r3 = r6
            r4 = r2
            goto L28
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L26:
            r3 = r0[r7]
        L28:
            int r7 = r7 + 1
            int r3 = -r3
            int r5 = r5 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.t.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        f = 1;
        i = 0;
        j = 1;
        a();
        c = new SeosTag(65281);
        d = new t(1, null, -1);
        f = (h + 39) % 128;
    }

    private t(int i2, String str, int i3) {
        this.e = i2;
        this.a = str;
        this.b = i3;
    }

    public static t a(byte[] bArr) throws Throwable {
        try {
            ASN1InputStream aSN1InputStream = new ASN1InputStream(bArr);
            try {
                Enumeration objects = aSN1InputStream.readObject().getObjects();
                int iIntValue = ((ASN1Integer) objects.nextElement()).getValue().intValue();
                if (iIntValue != 1) {
                    InternalErrorCode internalErrorCode = InternalErrorCode.INTERNAL_ERROR;
                    Object[] objArr = new Object[1];
                    k(5 - ExpandableListView.getPackedPositionGroup(0L), false, "\uffc0\t\u000e\u0006\u000f￩\u000e\u0003\u000f\u0012\u0012\u0005\u0003\u0014\uffc0\ufff3\u0005\u000f\u0013", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20, 194 - KeyEvent.normalizeMetaState(0), objArr);
                    throw new ApiException(internalErrorCode, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.INCORRECT_SEOS_INFO);
                }
                t tVar = new t(iIntValue, String.valueOf(((ASN1Integer) objects.nextElement()).getPositiveValue()), ((ASN1Integer) objects.nextElement()).getPositiveValue().intValue());
                aSN1InputStream.close();
                int i2 = j + 43;
                i = i2 % 128;
                if (i2 % 2 == 0) {
                    return tVar;
                }
                throw null;
            } catch (Throwable th2) {
                try {
                    aSN1InputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException e) {
            InternalErrorCode internalErrorCode2 = InternalErrorCode.INTERNAL_ERROR;
            Object[] objArr2 = new Object[1];
            k((Process.myPid() >> 22) + 16, false, "\u0012\u0005\u0017\u0004\f\u0011ￃ\u0016\b\u0012\u0016ￃ\f\u0011\t\u0012￩\u0004\f\u000f\b\u0007ￃ\u0017\u0012ￃ", 26 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 191, objArr2);
            throw new ApiException(internalErrorCode2, e, ((String) objArr2[0]).intern(), MobileKeysApiAdditionalErrorCode.OBTAIN_SEOS_INFO_FAILED);
        }
    }

    static void init$0() {
        $$a = new byte[]{3, -86, -122, -41};
        $$b = 206;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0154  */
    /* JADX WARN: Code duplicated, block: B:39:0x0155  */
    private static void k(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        int i5;
        Throwable cause;
        int i10;
        if (str != null) {
            $11 = ($10 + 125) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c2 = cArr[i12];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i12] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(g);
                objArr2[i11] = Integer.valueOf(c3);
                Object objE = e.e(-1799938123);
                if (objE == null) {
                    int capsMode = 1274 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i11, i11);
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11) + 19;
                    char c4 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1);
                    i10 = 224540892;
                    byte b = (byte) 1;
                    byte b2 = (byte) (b - 1);
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = e.a(capsMode, iIndexOf, c4, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = e.e(i10);
                if (objE2 == null) {
                    int i13 = i11;
                    byte b3 = (byte) i13;
                    byte b4 = b3;
                    objE2 = e.a(1161 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i13), 19 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i13, i13), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 4786), -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
            char[] cArr3 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i14 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i14, i14);
            int i15 = mVar.c;
            System.arraycopy(cArr3, i15, cArr2, 0, i3 - i15);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i3) {
                    break;
                }
                cArr4[i16] = cArr2[(i3 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1162, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18, (char) (4786 - View.combineMeasuredStates(0, 0)), -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            $10 = ($11 + 1) % 128;
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    public final String c() {
        int i2 = (j + 123) % 128;
        i = i2;
        String str = this.a;
        int i3 = i2 + 9;
        j = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int d() {
        int i2 = i;
        int i3 = this.b;
        j = (i2 + 99) % 128;
        return i3;
    }

    public final boolean e() {
        int i2 = j;
        int i3 = i2 + 125;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 48 / 0;
            if (this != d) {
                return true;
            }
        } else if (this != d) {
            return true;
        }
        i = (i2 + 45) % 128;
        return false;
    }

    static void a() {
        g = -2108220214;
    }
}
