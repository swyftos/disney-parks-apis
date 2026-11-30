package com.assaabloy.mobilekeys.api.internal.l.e;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public interface a {

    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static int c;
        private static char d;
        private static char e;
        private static int i;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, byte r7, int r8) {
            /*
                int r6 = r6 * 3
                int r6 = 3 - r6
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.e.a.e.$$c
                int r8 = r8 * 4
                int r8 = 114 - r8
                int r7 = r7 * 4
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L18
                r3 = r0
                r4 = r2
                r0 = r8
                r8 = r6
                goto L30
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r8
                r1[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                int r6 = r6 + 1
                int r3 = r3 + 1
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L30:
                int r6 = -r6
                int r6 = r6 + r0
                r0 = r8
                r8 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.a.e.$$e(byte, byte, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            c = 0;
            i = 1;
            a = (char) 7086;
            e = (char) 39747;
            b = (char) 63287;
            d = (char) 52437;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] c(android.content.Context r28, int r29, int r30, int r31) {
            /*
                Method dump skipped, instruction units count: 1372
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.a.e.c(android.content.Context, int, int, int):java.lang.Object[]");
        }

        @NotNull
        public static List<KeyNumber> d(@NotNull Oid oid) {
            int i2 = c + 1;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(oid, ResidentOffersDataFactory.EMPTY_STRING);
                return CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(oid, ResidentOffersDataFactory.EMPTY_STRING);
            CollectionsKt.emptyList();
            throw null;
        }

        private static void f(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            k kVar = new k();
            char[] cArr = new char[charArray.length];
            int i3 = 0;
            kVar.c = 0;
            int i4 = 2;
            char[] cArr2 = new char[2];
            $10 = ($11 + 73) % 128;
            while (true) {
                int i5 = kVar.c;
                if (i5 >= charArray.length) {
                    String str2 = new String(cArr, 0, i2);
                    $11 = ($10 + 23) % 128;
                    objArr[0] = str2;
                    return;
                }
                $11 = ($10 + 97) % 128;
                cArr2[i3] = charArray[i5];
                char c2 = 1;
                cArr2[1] = charArray[i5 + 1];
                int i10 = 58224;
                int i11 = i3;
                while (i11 < 16) {
                    char c3 = cArr2[c2];
                    char c4 = cArr2[i3];
                    char c5 = c2;
                    int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i13 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(d);
                        objArr2[i4] = Integer.valueOf(i13);
                        objArr2[c5] = Integer.valueOf(i12);
                        objArr2[i3] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i3;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((KeyEvent.getMaxKeyCode() >> 16) + 2001, 19 - ((Process.getThreadPriority(i3) + 20) >> 6), (char) (36921 - View.combineMeasuredStates(i3, i3)), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c10 = cArr2[i3];
                        int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                        int i15 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(e);
                        objArr3[i4] = Integer.valueOf(i15);
                        objArr3[c5] = Integer.valueOf(i14);
                        objArr3[i3] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) i3;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - Color.alpha(i3), 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (36921 - ExpandableListView.getPackedPositionGroup(0L)), -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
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
                int i16 = i4;
                char c11 = c2;
                int i17 = kVar.c;
                cArr[i17] = cArr2[0];
                cArr[i17 + 1] = cArr2[c11];
                Object[] objArr4 = new Object[i16];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - View.resolveSizeAndState(0, 0, 0), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 16, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = i16;
                i3 = 0;
            }
        }

        private static void g(int i2, short s, int i3, Object[] objArr) {
            int i4 = 4 - (i2 * 4);
            int i5 = i3 + 98;
            int i10 = s * 2;
            byte[] bArr = $$a;
            byte[] bArr2 = new byte[1 - i10];
            int i11 = 0 - i10;
            int i12 = -1;
            if (bArr == null) {
                i5 = (-i4) + i11;
                i4++;
                bArr = bArr;
                i12 = -1;
            }
            while (true) {
                int i13 = i12 + 1;
                bArr2[i13] = (byte) i5;
                if (i13 == i11) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                int i14 = i5;
                byte[] bArr3 = bArr;
                i5 = (-bArr[i4]) + i14;
                i4++;
                bArr = bArr3;
                i12 = i13;
            }
        }

        static void init$0() {
            $$a = new byte[]{37, 18, -90, 120};
            $$b = 132;
        }

        static void init$1() {
            $$c = new byte[]{68, -28, -128, 79};
            $$d = 93;
        }
    }

    @NotNull
    ReaderSession a(@NotNull byte[] bArr, boolean z);

    void a(@Nullable byte[] bArr);

    boolean a();

    @NotNull
    Session b(@NotNull SessionParameters sessionParameters) throws SessionException;

    @NotNull
    byte[] c();

    @NotNull
    SecureElementConnection.UninstallResult d(@Nullable AsynchronousUninstallParameters asynchronousUninstallParameters);

    void d(@NotNull String str);

    @NotNull
    com.assaabloy.mobilekeys.api.internal.l.e e(@NotNull com.assaabloy.mobilekeys.api.internal.l.b bVar);

    @NotNull
    List<KeyNumber> e(@NotNull Oid oid);
}
