package com.assaabloy.mobilekeys.api.analytics.c.b;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static long e;
    private static int g;

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final JSONObject d;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, short r6, byte r7) {
        /*
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r7 = r7 * 2
            int r0 = 1 - r7
            int r5 = r5 * 57
            int r5 = r5 + 65
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.b.c.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L18
            r4 = r7
            r3 = r2
            goto L28
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            int r3 = r3 + 1
            r4 = r1[r6]
        L28:
            int r4 = -r4
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.b.c.$$c(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        g = 1;
        e = 2782583618276185165L;
    }

    public c(@NotNull JSONObject jSONObject, int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(jSONObject, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = jSONObject;
        this.b = i;
        this.a = str;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ab  */
    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        float f;
        int i2;
        if (str != null) {
            $11 = ($10 + 13) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        j jVar = new j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i3 = jVar.d;
            if (i3 >= cArr.length) {
                break;
            }
            $10 = ($11 + 47) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i3]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    int modifierMetaStateMask = 1235 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int i4 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    f = 0.0f;
                    char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    byte b = (byte) ($$b & 5);
                    byte b2 = (byte) (b - 1);
                    i2 = -1500649909;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, i4, maximumFlingVelocity, 699471353, false, $$c(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    f = 0.0f;
                    i2 = -1500649909;
                }
                jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (e ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 975, 19 - (ViewConfiguration.getTapTimeout() >> 16), (char) ((AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1)) + 8783), 15327058, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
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
        $11 = ($10 + 23) % 128;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            int i10 = $11 + 107;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                cArr2[i5] = (char) jArr[i5];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 976, 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 8784), 15327058, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = 10 / 0;
            } else {
                cArr2[i5] = (char) jArr[i5];
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(977 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (Gravity.getAbsoluteGravity(0, 0) + 8784), 15327058, false, $$c(b11, b12, b12), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{42, 76, SeosApduFactory.INS_SELECT_ADF, -56};
        $$b = 227;
    }

    public final boolean equals(@Nullable Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!Intrinsics.areEqual(this.d, cVar.d)) {
            return false;
        }
        if (this.b != cVar.b) {
            i = c + 37;
        } else {
            if (Intrinsics.areEqual(this.a, cVar.a)) {
                return true;
            }
            i = c + 15;
        }
        g = i % 128;
        return false;
    }

    public final int hashCode() {
        int i = c + 97;
        g = i % 128;
        return (i % 2 == 0 ? (this.d.hashCode() << 100) >>> Integer.hashCode(this.b) : ((this.d.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.a.hashCode();
    }

    @NotNull
    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        f("⏙쀗\ue43b街걥傉璷ᣜ㳣ℼ씷\ue940赧놔喱秒ᶠȌ☼쩎\uee62銙뚞嫝绯挑ܧ⭑콰\uf38c鞣믔待", 58336 - ExpandableListView.getPackedPositionChild(0L), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.d);
        Object[] objArr2 = new Object[1];
        f("⎴咻췷䛵ﾩ", 30467 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(this.b);
        Object[] objArr3 = new Object[1];
        f("⎴뷗ἥ\uf8a0婗㯇镭盼킩눛Ᏻ", 40559 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(this.a);
        sb.append(')');
        String string = sb.toString();
        c = (g + 109) % 128;
        return string;
    }
}
