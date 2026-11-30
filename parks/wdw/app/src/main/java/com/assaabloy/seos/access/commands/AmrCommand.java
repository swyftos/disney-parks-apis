package com.assaabloy.seos.access.commands;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.Adf;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class AmrCommand extends VoidResultCommand implements KekProtected {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static int d;
    private final Adf adf;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r5, short r6, int r7) {
        /*
            int r6 = r6 * 3
            int r0 = r6 + 1
            int r5 = r5 * 2
            int r5 = r5 + 102
            byte[] r1 = com.assaabloy.seos.access.commands.AmrCommand.$$c
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r5 = r6
            r4 = r7
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L23:
            int r3 = r3 + 1
            r4 = r1[r7]
        L27:
            int r7 = r7 + 1
            int r5 = r5 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AmrCommand.$$g(byte, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        a = 1;
        b = -2108220265;
    }

    AmrCommand(Adf adf) {
        this.adf = adf;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 2960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AmrCommand.d(int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0196  */
    /* JADX WARN: Code duplicated, block: B:46:0x0197  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    private static void f(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
        Object charArray;
        char[] cArr;
        Throwable cause;
        int i4 = $10 + 119;
        $11 = i4 % 128;
        int i5 = 2;
        int i10 = 0;
        if (i4 % 2 == 0) {
            int i11 = 1 / 0;
            if (str != null) {
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = (char[]) charArray;
        m mVar = new m();
        char[] cArr3 = new char[i];
        mVar.d = 0;
        $10 = ($11 + 119) % 128;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i) {
                break;
            }
            $10 = ($11 + 111) % 128;
            char c = cArr2[i12];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr3[i12] = c2;
            try {
                Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(b)};
                Object objE = e.e(-1799938123);
                if (objE == null) {
                    int i13 = 1275 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    int i14 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 18;
                    char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    String str$$g = $$g(b2, b3, b3);
                    Class cls = Integer.TYPE;
                    objE = e.a(i13, i14, packedPositionGroup, 852698796, false, str$$g, new Class[]{cls, cls});
                }
                cArr3[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = e.e(224540892);
                if (objE2 == null) {
                    byte b4 = (byte) 1;
                    byte b5 = (byte) (b4 - 1);
                    objE2 = e.a(View.MeasureSpec.getSize(0) + 1161, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) ((-16772430) - Color.rgb(0, 0, 0)), -1425669691, false, $$g(b4, b5, b5), new Class[]{Object.class, Object.class});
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
        if (i2 > 0) {
            $10 = ($11 + 93) % 128;
            mVar.c = i2;
            char[] cArr4 = new char[i];
            System.arraycopy(cArr3, 0, cArr4, 0, i);
            int i15 = mVar.c;
            System.arraycopy(cArr4, 0, cArr3, i - i15, i15);
            int i16 = mVar.c;
            System.arraycopy(cArr4, i16, cArr3, 0, i - i16);
            $11 = ($10 + 89) % 128;
        }
        if (z) {
            int i17 = $11 + 95;
            $10 = i17 % 128;
            if (i17 % 2 != 0) {
                cArr = new char[i];
                mVar.d = 1;
            } else {
                cArr = new char[i];
                mVar.d = 0;
            }
            while (true) {
                int i18 = mVar.d;
                if (i18 >= i) {
                    break;
                }
                $11 = ($10 + 89) % 128;
                cArr[i18] = cArr3[(i - i18) - 1];
                Object[] objArr4 = new Object[i5];
                objArr4[1] = mVar;
                objArr4[i10] = mVar;
                Object objE3 = e.e(224540892);
                if (objE3 == null) {
                    byte b10 = (byte) 1;
                    byte b11 = (byte) (b10 - 1);
                    objE3 = e.a(1161 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10) + 20, (char) (4787 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -1425669691, false, $$g(b10, b11, b11), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i10 = i10;
                i5 = 2;
            }
            cArr3 = cArr;
        }
        objArr[i10] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void h(byte r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 99 - r8
            int r9 = r9 + 4
            byte[] r0 = com.assaabloy.seos.access.commands.AmrCommand.$$a
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2d
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            int r9 = r9 + 1
            r1[r3] = r5
            if (r4 != r7) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2d:
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AmrCommand.h(byte, short, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{0, -12, -24, SeosApduFactory.INS_PUT_DATA};
        $$b = 43;
    }

    static void init$1() {
        $$c = new byte[]{100, 45, -127, -123};
        $$f = 60;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        d = (a + 75) % 128;
        ApduCommand apduCommandAmrCommand = SeosApduFactory.amrCommand();
        apduCommandAmrCommand.setData(this.adf.toApplicationManagementRequestData(selectionResult.encryptionAlgorithm(), selectionResult.hashAlgorithm(), 5));
        int i = d + 29;
        a = i % 128;
        if (i % 2 == 0) {
            int i2 = 38 / 0;
        }
        return apduCommandAmrCommand;
    }

    @Override // com.assaabloy.seos.access.commands.KekProtected
    public void protect(SymmetricKeyPair symmetricKeyPair) {
        int i = a + 19;
        d = i % 128;
        if (i % 2 == 0) {
            this.adf.protectWith(symmetricKeyPair);
        } else {
            this.adf.protectWith(symmetricKeyPair);
            int i2 = 59 / 0;
        }
    }

    public String toString() {
        a = (d + 57) % 128;
        return "Application Management Request";
    }
}
