package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.AccessListParser;
import com.assaabloy.seos.access.domain.Metadata;
import com.assaabloy.seos.access.domain.MetadataFormat;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.Parsable;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class t {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char b;
    private static char c;
    private static int d;
    private static char e;
    private static int h;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, int r8) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r0 = com.assaabloy.seos.c.j.t.$$a
            int r8 = r8 * 2
            int r8 = r8 + 114
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r6
            r3 = r7
            r4 = r2
            goto L2a
        L17:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r2
        L1b:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            r3 = r0[r8]
        L2a:
            int r6 = r6 + r3
            int r8 = r8 + 1
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.t.$$c(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        h = 1;
        b = (char) 44297;
        e = (char) 12727;
        c = (char) 51055;
        a = (char) 41934;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if ((r3 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        return r3.e(r4.getBytes()).c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if ((r4 instanceof com.assaabloy.seos.c.d.f) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if ((r4 instanceof com.assaabloy.seos.c.d.f) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r2 = r2.e(r4.getBytes());
        r3 = com.assaabloy.seos.c.j.t.d + 53;
        com.assaabloy.seos.c.j.t.h = r3 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.assaabloy.seos.access.crypto.EccPrivateKey c(com.assaabloy.seos.c.c.a r2, com.assaabloy.seos.c.c.i r3, com.assaabloy.seos.access.crypto.EccPrivateKey r4) {
        /*
            int r0 = com.assaabloy.seos.c.j.t.h
            int r0 = r0 + 81
            int r1 = r0 % 128
            com.assaabloy.seos.c.j.t.d = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L15
            boolean r0 = r4 instanceof com.assaabloy.seos.c.d.f
            r1 = 31
            int r1 = r1 / 0
            if (r0 == 0) goto L30
            goto L19
        L15:
            boolean r0 = r4 instanceof com.assaabloy.seos.c.d.f
            if (r0 == 0) goto L30
        L19:
            byte[] r3 = r4.getBytes()
            com.assaabloy.seos.access.crypto.EccPrivateKey r2 = r2.e(r3)
            int r3 = com.assaabloy.seos.c.j.t.d
            int r3 = r3 + 53
            int r4 = r3 % 128
            com.assaabloy.seos.c.j.t.h = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L2e
            return r2
        L2e:
            r2 = 0
            throw r2
        L30:
            byte[] r2 = r4.getBytes()     // Catch: java.lang.UnsupportedOperationException -> L3f
            com.assaabloy.seos.c.j.r r2 = r3.e(r2)     // Catch: java.lang.UnsupportedOperationException -> L3f
            java.lang.Object r2 = r2.c(r4)     // Catch: java.lang.UnsupportedOperationException -> L3f
            com.assaabloy.seos.access.crypto.EccPrivateKey r2 = (com.assaabloy.seos.access.crypto.EccPrivateKey) r2     // Catch: java.lang.UnsupportedOperationException -> L3f
            return r2
        L3f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.t.c(com.assaabloy.seos.c.c.a, com.assaabloy.seos.c.c.i, com.assaabloy.seos.access.crypto.EccPrivateKey):com.assaabloy.seos.access.crypto.EccPrivateKey");
    }

    public static List<Oid> e(byte[] bArr) throws Throwable {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            r<com.assaabloy.seos.c.j.d.c.a> rVarD = com.assaabloy.seos.c.j.d.c.d(bArr, i);
            if (!rVarD.b()) {
                if (i == bArr.length) {
                    return arrayList;
                }
                throw x.a();
            }
            com.assaabloy.seos.c.j.d.c.a aVarC = rVarD.c();
            int i2 = aVarC.d;
            boolean z = i2 == 13;
            if (!z && i2 != 6) {
                Object[] objArr = new Object[1];
                f("竭᭺⠞❴\ud895飀Ꝃ愫Ở崥\ue1b3\u0d53쟫쎓", 14 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
                throw x.a(((String) objArr[0]).intern());
            }
            if (aVarC.e > bArr.length) {
                Object[] objArr2 = new Object[1];
                f("\u2fd8䌼≵ᦁ\ue760켑뢙頶\ue8f1㝻\ue8b1ᮍֈ\ued63쾣碶", 15 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr2);
                throw x.a(((String) objArr2[0]).intern());
            }
            arrayList.add(new Oid(z ? Oid.Type.RELATIVE : Oid.Type.FULL, Arrays.copyOfRange(bArr, aVarC.b, aVarC.e)));
            i = aVarC.e;
        }
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        int i2;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr = new char[charArray.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr2 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i);
                return;
            }
            $10 = ($11 + 41) % 128;
            cArr2[i3] = charArray[i5];
            char c2 = 1;
            cArr2[1] = charArray[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                $10 = ($11 + 103) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[i3];
                char c5 = c2;
                int i12 = i11;
                int i13 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                int i14 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(a);
                    objArr2[i4] = Integer.valueOf(i14);
                    objArr2[c5] = Integer.valueOf(i13);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        i2 = 36921;
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(i3) + 2001, 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (36921 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i3, i3)), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    } else {
                        i2 = 36921;
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c10 = cArr2[i3];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i4] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int iLastIndexOf = 2000 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int iMyTid = (Process.myTid() >> 22) + 19;
                        int i17 = i3;
                        char offsetBefore = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i17) + i2);
                        byte b4 = (byte) i17;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iMyTid, offsetBefore, -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11 = i12 + 1;
                    c2 = c5;
                    i4 = i4;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i4;
            char c11 = c2;
            int i19 = kVar.c;
            cArr[i19] = cArr2[0];
            cArr[i19 + 1] = cArr2[c11];
            Object[] objArr4 = new Object[i18];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), Color.green(0) + 16, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            $11 = ($10 + 67) % 128;
            i4 = i18;
            i3 = 0;
        }
    }

    static void init$0() {
        $$a = new byte[]{10, -106, 126, 55};
        $$b = 176;
    }

    public static SymmetricKey e(com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar, EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
        int i = d + 61;
        h = i % 128;
        int i2 = i % 2;
        SymmetricKey symmetricKeyC = iVar.d(encryptionAlgorithm, bArr).c(aVar.e(encryptionAlgorithm, bArr));
        if (i2 == 0) {
            int i3 = 88 / 0;
        }
        return symmetricKeyC;
    }

    public static SeosInputStream e(SeosInputStream seosInputStream, r<SymmetricKeyPair> rVar, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) {
        seosInputStream.addCustomDataParser(new Parsable<Metadata>() { // from class: com.assaabloy.seos.c.j.t.1
            private static int c = 0;
            private static int e = 1;

            private static /* synthetic */ Object b(Object[] objArr) {
                SeosTag seosTag = (SeosTag) objArr[1];
                int i = c;
                int i2 = ((i & 76) + (i | 76)) - 1;
                e = i2 % 128;
                int i3 = i2 % 2;
                boolean zEquals = seosTag.equals(Metadata.METADATA_TAG);
                if (i3 == 0) {
                    int i4 = 23 / 0;
                }
                int i5 = e;
                int i10 = i5 & 91;
                c = ((i10 - (~((i5 ^ 91) | i10))) - 1) % 128;
                return Boolean.valueOf(zEquals);
            }

            public static /* synthetic */ Object d(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
                int i11 = ~i2;
                int i12 = ~((~i5) | i11 | i);
                int i13 = (~i) | i11;
                int i14 = i12 | (~(i13 | i5)) | (~(i2 | i5 | i));
                int i15 = ~i13;
                int i16 = (~(i | i2)) | i5 | i15;
                int i17 = (~(i11 | i5)) | i15;
                int i18 = i2 + i5 + i3 + (933655473 * i4) + ((-1037598838) * i10);
                int i19 = i18 * i18;
                int i20 = (((-1556109539) * i2) - 925892608) + (470833381 * i5) + (i14 * (-1134012188)) + (1134012188 * i16) + ((-1134012188) * i17) + (1604845568 * i3) + ((-1691877376) * i4) + ((-393216000) * i10) + ((-1633878016) * i19);
                int i21 = ((i2 * (-727610197)) - 1081761860) + (i5 * (-727608285)) + (i14 * 956) + (i16 * (-956)) + (i17 * 956) + (i3 * (-727609241)) + (i4 * 1532828727) + (i10 * (-747900794)) + (i19 * 556466176);
                int i22 = i20 + (i21 * i21 * (-1911357440));
                if (i22 != 1) {
                    return i22 != 2 ? e(objArr) : d(objArr);
                }
                return b(objArr);
            }

            private static /* synthetic */ Object e(Object[] objArr) {
                byte[] bArr = (byte[]) objArr[3];
                int i = c;
                int i2 = (i ^ 19) + ((i & 19) << 1);
                e = i2 % 128;
                if (i2 % 2 != 0) {
                    return (Metadata) d(Process.myTid(), -695133745, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().maxMemory(), 695133747, new Object[]{bArr}, Thread.currentThread().getPriority());
                }
                throw null;
            }

            @Override // com.assaabloy.seos.access.domain.Parsable
            public final boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
                return ((Boolean) d(Thread.activeCount(), -1051700642, Process.myPid(), (int) SystemClock.uptimeMillis(), 1051700643, new Object[]{this, seosTag, seosTag2, bArr}, new Random().nextInt(322885805))).booleanValue();
            }

            @Override // com.assaabloy.seos.access.domain.Parsable
            public final /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
                return (SeosObject) d(Thread.currentThread().getPriority(), -911115691, Process.myUid(), (int) Process.getStartUptimeMillis(), 911115691, new Object[]{this, seosTag, seosTag2, bArr}, (int) Runtime.getRuntime().totalMemory());
            }

            private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
                byte[] bArr = (byte[]) objArr[0];
                int i = e;
                int i2 = i & 103;
                int i3 = ((i ^ 103) | i2) << 1;
                int i4 = -((i | 103) & (~i2));
                c = ((i3 & i4) + (i4 | i3)) % 128;
                Metadata content = MetadataFormat.SPECIFICATION_STRICT.parseContent(bArr);
                int i5 = c + 77;
                e = i5 % 128;
                if (i5 % 2 != 0) {
                    return content;
                }
                throw null;
            }

            private static Metadata d(byte[] bArr) {
                return (Metadata) d(Process.myTid(), -695133745, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().maxMemory(), 695133747, new Object[]{bArr}, Thread.currentThread().getPriority());
            }
        });
        seosInputStream.addCustomDataParser(AccessListParser.getParser());
        seosInputStream.addCustomDataParser(new com.assaabloy.seos.c.d.d.e(rVar, aVar, iVar));
        seosInputStream.addCustomDataParser(new com.assaabloy.seos.c.d.g.b(rVar, aVar, iVar));
        seosInputStream.addCustomDataParser(new com.assaabloy.seos.c.d.i.d(rVar, aVar, iVar));
        seosInputStream.addCustomDataParser(new com.assaabloy.seos.c.d.c.a());
        seosInputStream.addCustomDataParser(new com.assaabloy.seos.c.d.h.d());
        seosInputStream.addCustomDataParser(new com.assaabloy.seos.c.d.h.e());
        int i = h + 75;
        d = i % 128;
        if (i % 2 == 0) {
            return seosInputStream;
        }
        throw null;
    }
}
