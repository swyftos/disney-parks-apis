package com.assaabloy.seos.c.d;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeysetFlags;
import com.assaabloy.seos.access.domain.Parsable;
import com.assaabloy.seos.access.domain.PrivacyKeysetFlags;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.SymmetricKeysetObject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g extends SymmetricKeysetObject<PrivacyKeysetFlags> implements l<g> {
    private static int h = 1;
    private static int i;
    private final EncryptionAlgorithm a;
    private final com.assaabloy.seos.c.c.a b;
    private final byte[] c;
    private final byte[] d;
    private final byte[] e;
    private final com.assaabloy.seos.c.c.i g;

    public static class b implements Parsable<g> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static char[] e;
        private static int g;
        private static boolean h;
        private static boolean i;
        private static int j;
        private final com.assaabloy.seos.c.j.r<SymmetricKeyPair> a;
        private final com.assaabloy.seos.c.c.a c;
        private final com.assaabloy.seos.c.c.i d;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, short r7, int r8) {
            /*
                int r8 = r8 * 4
                int r8 = 103 - r8
                int r7 = r7 * 2
                int r7 = 3 - r7
                byte[] r0 = com.assaabloy.seos.c.d.g.b.$$a
                int r6 = r6 * 3
                int r6 = 1 - r6
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r6
                r5 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r8
                int r5 = r3 + 1
                r1[r3] = r4
                int r7 = r7 + 1
                if (r5 != r6) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r3 = r0[r7]
            L28:
                int r8 = r8 + r3
                r3 = r5
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.g.b.$$c(int, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            j = 1;
            e = new char[]{10250, 10349, 10325, 10338, 10351, 10346, 10343, 10275, 10344, 10342, 10330, 10327, 10336, 10348, 10321, 10240, 10254, 10242, 10341, 10248, 10246, 10323, 10320, 10350};
            b = 359803075;
            h = true;
            i = true;
        }

        public b(com.assaabloy.seos.c.j.r<SymmetricKeyPair> rVar, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) {
            this.a = rVar;
            this.c = aVar;
            this.d = iVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x00ad, code lost:
        
            if (r19.a.b() == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x00af, code lost:
        
            com.assaabloy.seos.c.d.g.b.g = (com.assaabloy.seos.c.d.g.b.j + 13) % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x00c7, code lost:
        
            if (r1.e(r19.a.c().macKey()) == false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x00c9, code lost:
        
            r3 = r19.a.c().encryptionKey();
            r5 = r1.d;
            r6 = r19.c;
            java.util.Objects.requireNonNull(r6);
            r2 = new java.util.ArrayList(com.assaabloy.seos.c.j.p.b(r3.unprotect(r5, new com.assaabloy.seos.c.d.t(r6)), new com.assaabloy.seos.c.d.u()));
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x00f7, code lost:
        
            if (r2.size() != 2) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x00fa, code lost:
        
            com.assaabloy.seos.c.d.g.b.g = (com.assaabloy.seos.c.d.g.b.j + 15) % 128;
            r1 = new java.lang.Object[1];
            f(null, (android.view.ViewConfiguration.getTapTimeout() >> 16) + com.assaabloy.mobilekeys.api.ble.filter.SignalFilter.MAX_RSSI, null, "\u0084\u008c\u0084\u0087\u0088\u008b\u008a\u0089\u0088\u0087\u008a\u0098\u008f\u008e\u0093\u0085\u0084\u0091", r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x011e, code lost:
        
            throw com.assaabloy.seos.c.j.x.a(((java.lang.String) r1[0]).intern());
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x011f, code lost:
        
            r1 = new java.lang.Object[1];
            f(null, 127 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), null, "\u0097\u008b\u008a\u0089\u0088\u0087\u008a\u008c\u008d\u008a\u008c\u008e\u008f\u0096\u0088\u0094\u0095\u0094\u0088\u008f\u008e\u0093\u0088\u0090\u0092\u0091\u0090\u0088\u008c\u008d\u008a\u008f\u008f\u008e\u008d\u0082\u0081", r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x013b, code lost:
        
            throw com.assaabloy.seos.c.j.x.d(((java.lang.String) r1[0]).intern());
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x013c, code lost:
        
            r2 = r1.b.keySize();
            r3 = new java.util.ArrayList(2);
            r5 = 0;
            r6 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0149, code lost:
        
            if (r5 >= 2) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x014b, code lost:
        
            com.assaabloy.seos.c.d.g.b.g = (com.assaabloy.seos.c.d.g.b.j + 37) % 128;
            r10 = r6 + r2;
            r3.add(java.util.Arrays.copyOfRange(r1.d, r6, r10));
            r5 = r5 + 1;
            r6 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0162, code lost:
        
            r2 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x018b, code lost:
        
            return new com.assaabloy.seos.c.d.g(r1.c, (com.assaabloy.seos.access.domain.PrivacyKeysetFlags) r1.a, r1.b, (byte[]) r2.get(0), (byte[]) r2.get(1), r1.e, r19.c, r19.d);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x018c, code lost:
        
            r1 = new java.lang.Object[1];
            f(null, 127 - android.view.View.combineMeasuredStates(0, 0), null, "\u0084\u008c\u0084\u0087\u0088\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x01a6, code lost:
        
            throw com.assaabloy.seos.c.j.x.a(((java.lang.String) r1[0]).intern());
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x005f, code lost:
        
            if (r1.d.length == (r1.b.keySize() * 5)) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x00a5, code lost:
        
            if (r1.d.length == (r1.b.keySize() * 2)) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private g b(SeosTag seosTag, byte[] bArr) throws Throwable {
            com.assaabloy.seos.c.j.k.e eVar;
            int i2 = j + 11;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                eVar = (com.assaabloy.seos.c.j.k.e) com.assaabloy.seos.c.j.k.b(1734524959, new Object[]{seosTag, bArr, new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.d.v
                    @Override // com.assaabloy.seos.c.j.n
                    public final Object apply(Object obj) {
                        return PrivacyKeysetFlags.fromKeysetData((byte[]) obj);
                    }
                }}, (int) Thread.currentThread().getId(), new Random().nextInt(701935838), (int) Thread.currentThread().getId(), -1734524959, new Random().nextInt(1700542202));
            } else {
                eVar = (com.assaabloy.seos.c.j.k.e) com.assaabloy.seos.c.j.k.b(1734524959, new Object[]{seosTag, bArr, new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.d.v
                    @Override // com.assaabloy.seos.c.j.n
                    public final Object apply(Object obj) {
                        return PrivacyKeysetFlags.fromKeysetData((byte[]) obj);
                    }
                }}, (int) Thread.currentThread().getId(), new Random().nextInt(701935838), (int) Thread.currentThread().getId(), -1734524959, new Random().nextInt(1700542202));
            }
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0019  */
        private static void f(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            int length;
            char[] cArr;
            String str3 = str2;
            int i3 = $11 + 101;
            $10 = i3 % 128;
            Object bytes = str3;
            if (i3 % 2 != 0) {
                int i4 = 84 / 0;
                if (str3 != null) {
                    bytes = str3;
                    bytes = str3.getBytes("ISO-8859-1");
                }
            } else if (str3 != null) {
                bytes = str3;
                bytes = str3.getBytes("ISO-8859-1");
            }
            bytes = str3;
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                int i5 = $10 + 53;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    charArray = str.toCharArray();
                    int i10 = 38 / 0;
                } else {
                    charArray = str.toCharArray();
                }
                $11 = ($10 + 99) % 128;
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr3 = e;
            Class cls = Integer.TYPE;
            if (cArr3 != null) {
                int i11 = $11 + 31;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
                    length = cArr3.length;
                    cArr = new char[length];
                } else {
                    length = cArr3.length;
                    cArr = new char[length];
                }
                for (int i12 = 0; i12 < length; i12++) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i12])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetAfter("", 0) + 282, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 46, (char) Color.green(0), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr;
            }
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 1679, 20 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (8385 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (i) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    int i15 = $10 + 45;
                    $11 = i15 % 128;
                    if (i15 % 2 == 0) {
                        cArr4[i13] = (char) (cArr3[bArr[(i14 - 1) * i13] / i2] % iIntValue);
                        Object[] objArr4 = {iVar, iVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE3 == null) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((Process.getElapsedCpuTime() > r13 ? 1 : (Process.getElapsedCpuTime() == r13 ? 0 : -1)) + 235, 47 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0', 0) + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        cArr4[i13] = (char) (cArr3[bArr[(i14 - 1) - i13] + i2] - iIntValue);
                        Object[] objArr5 = {iVar, iVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE4 == null) {
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0 ? 1 : (AudioTrack.getMaxVolume() == 0 ? 0 : -1)) + 235, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 47, (char) (TextUtils.getOffsetBefore("", 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                }
            } else if (h) {
                $10 = ($11 + 45) % 128;
                int length3 = cArr2.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i16 = iVar.a;
                    int i17 = iVar.d;
                    if (i16 >= i17) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    $10 = ($11 + 97) % 128;
                    cArr5[i16] = (char) (cArr3[cArr2[(i17 - 1) - i16] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(235 - Process.getGidForName(""), View.resolveSizeAndState(0, 0, 0) + 46, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i18 = iVar.a;
                    int i19 = iVar.d;
                    if (i18 >= i19) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i18] = (char) (cArr3[iArr[(i19 - 1) - i18] - i2] - iIntValue);
                        iVar.a = i18 + 1;
                    }
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{102, 79, -15, 122};
            $$b = 226;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i2 = g + 89;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                KeyNumber.isKeysetTag(seosTag);
                throw null;
            }
            if (!KeyNumber.isKeysetTag(seosTag) || KeysetFlags.getKeyType(bArr) != KeysetFlags.KeyType.PRIVACY_KEY) {
                return false;
            }
            int i3 = g + 69;
            j = i3 % 128;
            return i3 % 2 != 0;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) throws Throwable {
            g = (j + 41) % 128;
            g gVarB = b(seosTag, bArr);
            j = (g + 25) % 128;
            return gVarB;
        }
    }

    public g(KeyNumber keyNumber, PrivacyKeysetFlags privacyKeysetFlags, EncryptionAlgorithm encryptionAlgorithm, byte[] bArr, byte[] bArr2, byte[] bArr3, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) {
        super(keyNumber, privacyKeysetFlags);
        writtenTo(null, null, encryptionAlgorithm, HashAlgorithm.SHA_256, 0);
        this.a = encryptionAlgorithm;
        this.c = bArr;
        this.d = bArr2;
        this.e = bArr3;
        this.b = aVar;
        this.g = iVar;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        g gVar = (g) objArr[0];
        int i2 = i;
        int i3 = ((i2 | 14) << 1) - (i2 ^ 14);
        int i4 = (i3 ^ (-1)) + (i3 << 1);
        h = i4 % 128;
        if (i4 % 2 != 0) {
            return com.assaabloy.seos.c.j.t.e(gVar.b, gVar.g, gVar.a, gVar.c);
        }
        int i5 = 85 / 0;
        return com.assaabloy.seos.c.j.t.e(gVar.b, gVar.g, gVar.a, gVar.c);
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        g gVar = (g) objArr[0];
        int i2 = h;
        i = (((i2 | 75) << 1) - (i2 ^ 75)) % 128;
        SymmetricKey symmetricKeyE = com.assaabloy.seos.c.j.t.e(gVar.b, gVar.g, gVar.a, gVar.d);
        int i3 = h;
        int i4 = i3 & 43;
        int i5 = -(-((i3 ^ 43) | i4));
        int i10 = (i4 ^ i5) + ((i5 & i4) << 1);
        i = i10 % 128;
        if (i10 % 2 == 0) {
            return symmetricKeyE;
        }
        throw null;
    }

    public static /* synthetic */ Object c(Object[] objArr, int i2, int i3, int i4, int i5, int i10, int i11) {
        int i12 = ~i4;
        int i13 = ~i2;
        int i14 = (~(i12 | i13)) | (~(i12 | i3)) | (~(i13 | i3));
        int i15 = ~(i2 | i12);
        int i16 = i3 | i15 | (~(i13 | i4));
        int i17 = i3 + i4 + i5 + (1997535707 * i10) + (1930545336 * i11);
        int i18 = i17 * i17;
        int i19 = ((-1352905585) * i3) + 1468203008 + ((-417352845) * i4) + (i14 * 1679707278) + (1679707278 * i15) + ((-1679707278) * i16) + (1262354432 * i5) + ((-1408630784) * i10) + ((-2070937600) * i11) + (392888320 * i18);
        int i20 = (i3 * (-2054695253)) + 138751921 + (i4 * (-2054693473)) + (i14 * (-890)) + (i15 * (-890)) + (i16 * 890) + (i5 * (-2054694363)) + (i10 * 1502648999) + (i11 * 931574424) + (i18 * (-2139684864));
        switch (i19 + (i20 * i20 * (-174260224))) {
            case 1:
                return a(objArr);
            case 2:
                return c(objArr);
            case 3:
                g gVar = (g) objArr[0];
                int i21 = h;
                i = ((i21 & 69) + (i21 | 69)) % 128;
                List listAsList = Arrays.asList((SymmetricKey) c(new Object[]{gVar}, (int) SystemClock.uptimeMillis(), -150879249, 150879250, (int) Process.getElapsedCpuTime(), (int) Process.getElapsedCpuTime(), Process.myTid()), (SymmetricKey) c(new Object[]{gVar}, (int) Process.getStartElapsedRealtime(), -1472025497, 1472025502, Process.myUid(), Thread.currentThread().getPriority(), new Random().nextInt(95868561)));
                int i22 = h;
                int i23 = (i22 ^ 62) + ((i22 & 62) << 1);
                i = ((i23 ^ (-1)) + (i23 << 1)) % 128;
                return listAsList;
            case 4:
                return d(objArr);
            case 5:
                return b(objArr);
            case 6:
                return g(objArr);
            case 7:
                return j(objArr);
            default:
                return e(objArr);
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        g gVar = (g) objArr[0];
        int i2 = i;
        int i3 = i2 & 107;
        int i4 = (i2 | 107) & (~i3);
        int i5 = i3 << 1;
        h = ((i4 ^ i5) + ((i4 & i5) << 1)) % 128;
        byte[] bArr = (byte[]) gVar.e.clone();
        int i10 = h;
        int i11 = (i10 ^ 103) + ((i10 & 103) << 1);
        i = i11 % 128;
        if (i11 % 2 == 0) {
            return bArr;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        g gVar = (g) objArr[0];
        ArrayList arrayList = new ArrayList();
        arrayList.add(gVar.c);
        arrayList.add(gVar.d);
        int i2 = h;
        int i3 = (i2 ^ 15) + ((i2 & 15) << 1);
        i = i3 % 128;
        if (i3 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        g gVar;
        g gVar2 = (g) objArr[0];
        com.assaabloy.seos.c.c.j jVar = (com.assaabloy.seos.c.c.j) objArr[1];
        int i2 = i;
        int i3 = ((i2 ^ 73) - (~(-(-((i2 & 73) << 1))))) - 1;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            gVar = (g) c(new Object[]{gVar2, jVar}, Process.myUid(), -351372691, 351372698, new Random().nextInt(1114955226), Process.myTid(), (int) Process.getStartElapsedRealtime());
            int i4 = 74 / 0;
        } else {
            gVar = (g) c(new Object[]{gVar2, jVar}, Process.myUid(), -351372691, 351372698, new Random().nextInt(1114955226), Process.myTid(), (int) Process.getStartElapsedRealtime());
        }
        i = (h + 77) % 128;
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object j(Object[] objArr) {
        g gVar = (g) objArr[0];
        com.assaabloy.seos.c.c.j jVar = (com.assaabloy.seos.c.c.j) objArr[1];
        KeyNumber keyNumber = gVar.getKeyNumber();
        PrivacyKeysetFlags privacyKeysetFlags = (PrivacyKeysetFlags) gVar.getKeyFlags();
        EncryptionAlgorithm encryptionAlgorithm = gVar.a;
        g gVar2 = new g(keyNumber, privacyKeysetFlags, encryptionAlgorithm, jVar.a(encryptionAlgorithm, gVar.c), jVar.a(gVar.a, gVar.d), gVar.e, gVar.b, gVar.g);
        int i2 = i;
        int i3 = i2 & 75;
        int i4 = -(-((i2 ^ 75) | i3));
        int i5 = (i3 ^ i4) + ((i4 & i3) << 1);
        h = i5 % 128;
        if (i5 % 2 != 0) {
            return gVar2;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.l
    public final List<byte[]> i() {
        return (List) c(new Object[]{this}, (int) Thread.currentThread().getId(), -940732541, 940732541, Process.myTid(), (int) Thread.currentThread().getId(), Thread.activeCount());
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    public final List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        return (List) c(new Object[]{this, encryptionAlgorithm}, Thread.activeCount(), 1898610718, -1898610715, Process.myTid(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().maxMemory());
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject, com.assaabloy.seos.access.domain.KeysetObject, com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final byte[] seosData() {
        return (byte[]) c(new Object[]{this}, Thread.currentThread().getPriority(), -1553801845, 1553801847, (int) SystemClock.elapsedRealtime(), (int) Process.getStartUptimeMillis(), (int) SystemClock.uptimeMillis());
    }

    private g b(com.assaabloy.seos.c.c.j jVar) {
        return (g) c(new Object[]{this, jVar}, Process.myUid(), -351372691, 351372698, new Random().nextInt(1114955226), Process.myTid(), (int) Process.getStartElapsedRealtime());
    }

    @Override // com.assaabloy.seos.c.d.l
    public final /* synthetic */ SymmetricKeysetObject a(com.assaabloy.seos.c.c.j jVar) {
        return (SymmetricKeysetObject) c(new Object[]{this, jVar}, (int) SystemClock.elapsedRealtime(), 1801115465, -1801115459, (int) Process.getStartElapsedRealtime(), (int) SystemClock.elapsedRealtime(), (int) Runtime.getRuntime().freeMemory());
    }

    public final SymmetricKey d() {
        return (SymmetricKey) c(new Object[]{this}, (int) SystemClock.uptimeMillis(), -150879249, 150879250, (int) Process.getElapsedCpuTime(), (int) Process.getElapsedCpuTime(), Process.myTid());
    }

    public final byte[] b() {
        return (byte[]) c(new Object[]{this}, Process.myUid(), -624550688, 624550692, Process.myPid(), (int) Thread.currentThread().getId(), (int) Process.getStartUptimeMillis());
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.assaabloy.seos.access.domain.KeysetFlags] */
    private static /* synthetic */ Object c(Object[] objArr) {
        g gVar = (g) objArr[0];
        int i2 = h;
        int i3 = i2 & 113;
        int i4 = (i2 ^ 113) | i3;
        i = ((i3 ^ i4) + ((i4 & i3) << 1)) % 128;
        int priority = Thread.currentThread().getPriority();
        Object[] objArr2 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime()), gVar.getKeyFlags().encode()};
        int i5 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr3 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr2, 254970047, -254970034, i5, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), gVar.c};
        int i10 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr4 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr3, 254970047, -254970034, i10, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), gVar.d};
        int i11 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr5 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr4, 254970047, -254970034, i11, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), gVar.e};
        int i12 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr6 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr5, 254970047, -254970034, i12, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr6, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i13 = i;
        int i14 = (i13 & 65) + (i13 | 65);
        h = i14 % 128;
        if (i14 % 2 == 0) {
            int i15 = 57 / 0;
        }
        return bArr;
    }

    public final SymmetricKey c() {
        return (SymmetricKey) c(new Object[]{this}, (int) Process.getStartElapsedRealtime(), -1472025497, 1472025502, Process.myUid(), Thread.currentThread().getPriority(), new Random().nextInt(95868561));
    }
}
