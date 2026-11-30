package com.assaabloy.seos.access.internal.b;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.AndroidCharacter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class f {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int d;
    private static long e;
    public final List<j> b;

    public enum b {
        CRYPTOGRAM((byte) -123),
        LENGTH_EXPECTED((byte) -105),
        MAC((byte) -114),
        STATUS_WORD((byte) -103),
        ALGORITHM_INFO((byte) -51);

        final byte f;

        b(byte b) {
            this.f = b;
        }

        public static b b(byte b) {
            for (b bVar : values()) {
                if (bVar.f == b) {
                    return bVar;
                }
            }
            throw new EnumConstantNotPresentException(b.class, HexUtils.toHex(b));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r5, short r6, int r7) {
        /*
            int r5 = r5 * 4
            int r0 = 1 - r5
            byte[] r1 = com.assaabloy.seos.access.internal.b.f.$$c
            int r6 = r6 * 57
            int r6 = r6 + 65
            int r7 = r7 * 3
            int r7 = 3 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            int r5 = 0 - r5
            if (r1 != 0) goto L18
            r4 = r5
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            r4 = r1[r7]
            int r3 = r3 + 1
        L2a:
            int r6 = r6 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.internal.b.f.$$e(byte, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        c = 1;
        e = 4460448401426625611L;
    }

    private f(List<j> list) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.addAll(list);
    }

    public static f a(byte[] bArr) {
        f fVar = new f(d(bArr, true));
        int i = c + 99;
        d = i % 128;
        if (i % 2 == 0) {
            return fVar;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0135  */
    /* JADX WARN: Code duplicated, block: B:33:0x0136  */
    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i2;
        if (str != null) {
            $10 = ($11 + 87) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i3 = jVar.d;
            if (i3 >= cArr.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i3]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i2 = -1500649909;
                    byte b3 = (byte) (b2 + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1235, AndroidCharacter.getMirror('0') - 29, (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), 699471353, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (e ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - Color.argb(0, 0, 0, 0), Color.blue(0) + 19, (char) (8784 - View.MeasureSpec.getSize(0)), 15327058, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= cArr.length) {
                break;
            }
            $10 = ($11 + 45) % 128;
            cArr2[i4] = (char) jArr[i4];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b10 = (byte) 0;
                byte b11 = b10;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 976, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 8783), 15327058, false, $$e(b10, b11, b11), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
        String str2 = new String(cArr2);
        int i5 = $11 + 23;
        $10 = i5 % 128;
        if (i5 % 2 == 0) {
            objArr[0] = str2;
        } else {
            int i10 = 10 / 0;
            objArr[0] = str2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(byte r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r8 = r8 * 2
            int r8 = 4 - r8
            int r6 = r6 * 3
            int r6 = r6 + 99
            byte[] r1 = com.assaabloy.seos.access.internal.b.f.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r8
            goto L30
        L17:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L2a:
            r3 = r1[r6]
            r5 = r1
            r1 = r6
            r6 = r3
            r3 = r5
        L30:
            int r8 = r8 + r6
            int r6 = r1 + 1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.internal.b.f.g(byte, short, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{78, 118, -102, 0};
        $$b = 166;
    }

    static void init$1() {
        $$c = new byte[]{78, 74, -83, -43};
        $$d = 41;
    }

    public final j b(b bVar) {
        int i = d + 17;
        c = i % 128;
        if (i % 2 == 0) {
            this.b.iterator();
            throw null;
        }
        for (j jVar : this.b) {
            if (jVar.a == bVar) {
                int i2 = (c + 15) % 128;
                d = i2;
                c = (i2 + 49) % 128;
                return jVar;
            }
        }
        return null;
    }

    public final byte[] d() throws IOException {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        Iterator<j> it = this.b.iterator();
        d = (c + 125) % 128;
        while (it.hasNext()) {
            fluentOutputStream.write(it.next().e());
            c = (d + 71) % 128;
        }
        return fluentOutputStream.toByteArray();
    }

    public final byte[] e() throws IOException {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        for (j jVar : this.b) {
            c = (d + 103) % 128;
            if (jVar.a != b.MAC) {
                int i = d + 113;
                c = i % 128;
                if (i % 2 == 0) {
                    fluentOutputStream.write(jVar.e());
                    throw null;
                }
                fluentOutputStream.write(jVar.e());
            }
        }
        return fluentOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Iterator<j> it = this.b.iterator();
        d = (c + 31) % 128;
        while (it.hasNext()) {
            int i = d + 77;
            c = i % 128;
            if (i % 2 == 0) {
                sb.append(it.next());
                int i2 = 50 / 0;
                if (it.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append(it.next());
                if (it.hasNext()) {
                    sb.append(", ");
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public f(j... jVarArr) {
        this((List<j>) Arrays.asList(jVarArr));
    }

    private static List<j> d(byte[] bArr, boolean z) {
        ArrayList arrayList = new ArrayList();
        SeosInputStream seosInputStream = new SeosInputStream(bArr);
        try {
            for (SeosObject object = seosInputStream.readObject(); object != null; object = seosInputStream.readObject()) {
                try {
                    arrayList.add(new j(b.b((byte) object.seosTag().tag()), object.seosData()));
                } catch (EnumConstantNotPresentException unused) {
                    if (z) {
                        StringBuilder sb = new StringBuilder("Invalid tag encountered in secure data: ");
                        sb.append(object.seosTag().tag());
                        throw new SeosException(sb.toString());
                    }
                }
            }
            int i = (c + 27) % 128;
            d = i;
            c = (i + 35) % 128;
            return arrayList;
        } catch (IOException e2) {
            StringBuilder sb2 = new StringBuilder("Failed to read tag list from stream, data: ");
            sb2.append(HexUtils.toHex(bArr));
            throw new SeosException(sb2.toString(), e2);
        }
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 2289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.internal.b.f.e(int, int):java.lang.Object[]");
    }

    public static f d(byte[] bArr) {
        f fVar = new f(d(bArr, false));
        d = (c + 89) % 128;
        return fVar;
    }
}
