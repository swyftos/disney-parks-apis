package com.assaabloy.mobilekeys.api.ble.b;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ble.AttemptBlePredicate;
import com.assaabloy.mobilekeys.api.ble.BleSessionReport;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.ble.Device;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Random;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b implements ReaderConnectionListener, com.assaabloy.mobilekeys.api.ble.b.a.b, com.assaabloy.mobilekeys.api.ble.b.c.e.e, com.assaabloy.mobilekeys.api.ble.b.d.b.a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] r;
    private static long u;
    private static int v;
    private static int w;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.d.b.c a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.e.c b;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.g c;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.a d;

    @NotNull
    private final ReaderConnectionListener e;

    @NotNull
    private final Log4KeysLogger f;

    @Nullable
    private e g;
    private long h;

    @Nullable
    private Context i;

    @NotNull
    private final d.C0091d j;
    private boolean k;

    @Nullable
    private Function0<Unit> l;

    @Nullable
    private com.assaabloy.mobilekeys.api.ble.b.d.b.d m;
    private com.assaabloy.mobilekeys.api.ble.b.c.e.a n;
    private com.assaabloy.mobilekeys.api.internal.util.i o;

    @Nullable
    private ScanConfiguration p;
    private c q;
    private boolean s;
    private boolean t;

    static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int d;
        private static int e;
        private static int g;

        @NotNull
        private final BleSessionReport a;

        @NotNull
        private final Device b;

        @NotNull
        private final OpeningTriggerAction c;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, short r7, int r8) {
            /*
                int r6 = r6 * 2
                int r0 = r6 + 1
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.b.e.$$a
                int r8 = r8 + 4
                int r7 = r7 * 2
                int r7 = r7 + 102
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L16
                r3 = r1
                r4 = r2
                r1 = r8
                r8 = r6
                goto L2e
            L16:
                r3 = r2
            L17:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r6) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L24:
                int r3 = r3 + 1
                r4 = r1[r8]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L2e:
                int r7 = -r7
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.b.e.$$c(short, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            e = 0;
            g = 1;
            d = -2108220250;
        }

        public e(@NotNull Device device, @NotNull OpeningTriggerAction openingTriggerAction, @NotNull BleSessionReport bleSessionReport) {
            Intrinsics.checkNotNullParameter(device, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(openingTriggerAction, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bleSessionReport, ResidentOffersDataFactory.EMPTY_STRING);
            this.b = device;
            this.c = openingTriggerAction;
            this.a = bleSessionReport;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:46:0x01c7  */
        private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            Throwable cause;
            int i4;
            $11 = ($10 + 5) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr = new char[i2];
            mVar.d = 0;
            while (true) {
                int i5 = mVar.d;
                if (i5 >= i2) {
                    break;
                }
                $11 = ($10 + 67) % 128;
                char c = charArray[i5];
                mVar.e = c;
                char c2 = (char) (i3 + c);
                cArr[i5] = c2;
                try {
                    Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(d)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int i10 = 1274 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int scrollBarFadeDuration = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        char c3 = (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1);
                        i4 = 224540892;
                        byte b = (byte) 0;
                        byte b2 = b;
                        String str$$c = $$c(b, b2, (byte) (b2 - 1));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, scrollBarFadeDuration, c3, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 19 - View.combineMeasuredStates(0, 0), (char) ((TypedValue.complexToFloat(0) > 0 ? 1 : (TypedValue.complexToFloat(0) == 0 ? 0 : -1)) + 4786), -1425669691, false, $$c(b3, b4, (byte) (-b4)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $10 = ($11 + 19) % 128;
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
            if (i > 0) {
                mVar.c = i;
                char[] cArr2 = new char[i2];
                System.arraycopy(cArr, 0, cArr2, 0, i2);
                int i11 = mVar.c;
                System.arraycopy(cArr2, 0, cArr, i2 - i11, i11);
                int i12 = mVar.c;
                System.arraycopy(cArr2, i12, cArr, 0, i2 - i12);
            }
            if (z) {
                char[] cArr3 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i13 = mVar.d;
                    if (i13 >= i2) {
                        break;
                    }
                    int i14 = $11 + 99;
                    $10 = i14 % 128;
                    if (i14 % 2 != 0) {
                        cArr3[i13] = cArr[i2 + i13];
                        Object[] objArr4 = {mVar, mVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE3 == null) {
                            byte b5 = (byte) 0;
                            byte b10 = (byte) (b5 + 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4785), -1425669691, false, $$c(b5, b10, (byte) (-b10)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        cArr3[i13] = cArr[(i2 - i13) - 1];
                        Object[] objArr5 = {mVar, mVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE4 == null) {
                            byte b11 = (byte) 0;
                            byte b12 = (byte) (b11 + 1);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (Process.myPid() >> 22) + 19, (char) (4786 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), -1425669691, false, $$c(b11, b12, (byte) (-b12)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                }
                cArr = cArr3;
            }
            objArr[0] = new String(cArr);
        }

        static void init$0() {
            $$a = new byte[]{38, SeosApduFactory.INS_GET_DATA, -39, 62};
            $$b = 87;
        }

        @NotNull
        public final OpeningTriggerAction a() {
            int i = (g + 1) % 128;
            e = i;
            OpeningTriggerAction openingTriggerAction = this.c;
            g = (i + 1) % 128;
            return openingTriggerAction;
        }

        @NotNull
        public final Device b() {
            int i = (g + 115) % 128;
            e = i;
            Device device = this.b;
            int i2 = i + 107;
            g = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 82 / 0;
            }
            return device;
        }

        @NotNull
        public final BleSessionReport d() {
            int i = e;
            int i2 = i + 117;
            g = i2 % 128;
            int i3 = i2 % 2;
            BleSessionReport bleSessionReport = this.a;
            if (i3 == 0) {
                int i4 = 66 / 0;
            }
            int i5 = i + 59;
            g = i5 % 128;
            if (i5 % 2 != 0) {
                return bleSessionReport;
            }
            throw null;
        }

        public final boolean equals(@Nullable Object obj) {
            int i;
            if (this == obj) {
                g = (e + 103) % 128;
                return true;
            }
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (!Intrinsics.areEqual(this.b, eVar.b)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.c, eVar.c)) {
                    if (!Intrinsics.areEqual(this.a, eVar.a)) {
                        return false;
                    }
                    e = (g + 29) % 128;
                    return true;
                }
                i = e + 95;
            } else {
                i = e + 99;
            }
            g = i % 128;
            return false;
        }

        public final int hashCode() {
            int i = g + 23;
            e = i % 128;
            return i % 2 != 0 ? (((this.b.hashCode() % 5) / this.c.hashCode()) - 22) * this.a.hashCode() : (((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.a.hashCode();
        }

        @NotNull
        public final String toString() throws Throwable {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            f(13 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), true, "\u000f\u0001\uffef\n\u000b\u0005\u0010\uffff\u0001\n\n\u000b\uffdf\uffd9\u0001\uffff\u0005\u0012\u0001\u0000ￄ\n\u000b\u0005\u000f", 24 - ExpandableListView.getPackedPositionChild(0L), 115 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.b);
            Object[] objArr2 = new Object[1];
            f(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3, false, "\u0018\u0019￢\uffd1ￅ\u0017\n\u0016\u001a\n", 10 - Color.argb(0, 0, 0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 105, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.c);
            Object[] objArr3 = new Object[1];
            f(3 - ExpandableListView.getPackedPositionChild(0L), false, "\u0016\u0019\u001b￤ￓￇ\u0019\f\u0017", 9 - Color.red(0), 103 - View.MeasureSpec.getSize(0), objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(this.a);
            sb.append(')');
            String string = sb.toString();
            int i = e + 75;
            g = i % 128;
            if (i % 2 == 0) {
                int i2 = 64 / 0;
            }
            return string;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, byte r6, int r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.b.$$a
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r6 = 111 - r6
            int r5 = r5 * 4
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r5
            r6 = r7
            r4 = r2
            goto L28
        L15:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L26:
            r3 = r0[r6]
        L28:
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.b.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        w = 0;
        v = 1;
        char[] cArr = new char[609];
        ByteBuffer.wrap("d5£ïë¬3T{\u0013\u0082ÈÊÝ\u0012¦ZGb\u0018©Êñç9²ô°3j{)£Ñë\u0096\u0012MZX\u0082#ÊÌò\u009f9Kab©7ô\u00813c{.£Âë\u0087\u0012PZd\u0082#ÊËòÏ9Xah©=Ññ\u0019\u008e@T\u0088w°&øô \u0089o\u0013\u0097\u0019ß*\u0007þO\u008fvJ¾\u001fæg.äV¶\u009d_Å\u001f\rc5î}¿¤Cì\u0001\u0014Ú\\ø\u0084¤Ã\u0003ôã3n{/£\u0087ë\u0080\u0012KZj\u0082#ÊÆòÏô 3`{5£Éë\u0096\u0012\\Z\u007f\u00822ÊÇòÇ9\u0012a'©0Ñþ\u0019\u0087@[\u0088f°+ø» \u0090oZ\u0097\u000bß#\u0007\u00adOÃvK¾\u001eæ1.úV¼\u009dNÅW\r85òô\u00903j{(£Ôë\u009a\u0012PZe\u0082wÊÐò\u009b9Zas©6Ñ¿\u0019\u009e@G\u0088g°.øï \u0082oW\u0097_ß<\u0007þO\u0097vG¾\u0014æ2.çVÿ\u009dJÅ\u0019\r:5¯}¨¤Bì\u0000\u0014Ì\\â\u0084¸ÃMô\u00903{{:£Óë\u0096\u0012\u001fZ~\u0082'ÊÇò\u008e9Oab©7Ñ¥\u0019Ëô\u00813c{.£Âë\u0087\u0012PZd\u0082#ÊËòÏ9Xah©=Ññ\u0019\u008e@T\u0088w°&øô \u0089o\u0013\u0097\u001bß\"\u0007äO\u0080v@¾\u0015æ).öV¼\u009d_Å\u0012\r'5¯}¬¤Nì\u0007\u0014×\\«\u0084¬Ã^µ\u000brõ:¹âKª\u001eS\u0096\u001böÃ±\u008b\n³\u0002xÛ ýè¹\u0090yX\f\u0001ÐÉïñ¥¹faN.ÍÖ\u009f\u009e¶Fv\u000e\u00057Óÿ\u0086§îo{\u00178ÜÛ\u0084ÞL¹tc<!åÝ\u00ad\u0093UY\u001dlÅ~\u0082ÚJ\u0094rW:}â?«øS\u0096ô¬3a{\b£Óë\u009c\u0012OZ{\u00822ÊÇò®9_aq©6Ñí\u0019\u009f@^\u0088p°&øõ \u0080>\u0012ùß±¶im!,Øó\u0090ÁH\u008c\u0000y8\u0010óá«Ïc\u0088\u001bSÓ!\u008aàBÎz\u00982Kê>ðç7*\u007fV§\u008dïÑ\u0016\u0018^%\u0086xÎ»öÐ=\u0011e>\u00adlÕ\u0095\u001dÄD\n\u008c-´vü¤$Åk\u000b\u0093]Ûn\u0003»°õw8?Qç\u008a¯ËV\u0014\u001e&Æk\u008e\u009e¶ô}\u0007%?íi\u0095©]Ü\u0004/Ì>ô`¼§dÌ+\u001eÓO\u009baC§\u000bÔ2\u0011ô¬3a{\u001d£Æë\u009a\u0012SZn\u00823Êðò\u009b9Zau©'ÑÝ\u0019\u008e@V\u0088`° øõ ¦oW\u0097\tß.\u0007åO\u0097vF¾\bæ..ýV¸ô¬3a{\b£Óë\u009c\u0012OZ{\u00822ÊÇò\u00ad9^af©0Ñð\u0019\u0085@v\u0088g°9øþ \u0095oG\u0097\u0016ß8\u0007þO\u008dvHô\u00813c{.£Âë\u0087\u0012PZd\u0082#ÊËò¿9^au©:Ñï\u0019\u0083@R\u0088q°.ø÷ ªoR\u0097\u0011ß*\u0007ðO\u0086v]¾[æ$.áVº\u009dJÅ\u0003\r&5ëô\u00813c{.£Âë\u0087\u0012PZd\u0082#ÊËò¿9^au©:Ñï\u0019\u0083@R\u0088q°.ø÷ ªoR\u0097\u0011ß*\u0007ðO\u0086v]¾[æ4.çV¾\u009dYÅ\u0003\r&5ë§ü`\u0001(Qð¾¸üA;\t\u0017ÑR\u0099è¡åj<2\u001eú]\u0082\u0095Jä\u0013%ÛHãV«\u0095sý<-Äq\u008cST\u0088\u001cí% í<µ\f}\u0091\u0005ÓÎ.\u0096s^Zf\u008d.Þ÷+ô\u00873j{=£Âë\u0081\u0012MZb\u00829ÊÄòÏ9Oab©2Ñí\u0019\u008f@X\u0088t°!ø» \u0092o]\u0097\u000bß\"\u0007ûOÃvN¾\u001dæ3.öV\u00ad\u009d\u000bÅ\u0014\r65ý}©¤Bì\u001d\u0014Ë\\«\u0084\u0095ÃO\u000b\u001a3Þ{ó£¼êp\u0012\u001fZß\u0082£Ê¬ñt9\taÝ©\u009aÑ¨\u0018c@\n\u0088À°\u0095øç'uo6\u0097Åß\u009e\u0007°Ngv>¾Ô£Fd¤,éô\u0005¼@E\u0097\r£Õä\u009d\f¥xn\u00996²þý\u0086(ND\u0017\u0095ß¶çé¯0wm8\u0095ÀÖ\u0088íP7\u0018A!\u009aé\u009c±ôy1\u0001yÊ\u009e\u0092\u0090Zàb'*kó\u008e".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 609);
        r = cArr;
        u = 1249290218151883535L;
    }

    public b(@NotNull com.assaabloy.mobilekeys.api.internal.e.c cVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.b.c cVar2, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.a aVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.g gVar, @NotNull ReaderConnectionListener readerConnectionListener, @NotNull d.C0091d c0091d) throws Throwable {
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(gVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(readerConnectionListener, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(c0091d, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = cVar;
        this.a = cVar2;
        this.d = aVar;
        this.c = gVar;
        this.e = readerConnectionListener;
        this.j = c0091d;
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.f = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(703 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), View.MeasureSpec.getSize(0) + 42, (char) (View.getDefaultSize(0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static /* synthetic */ Object e(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i10) throws Throwable {
        int i11 = ~((~i) | i4 | i2);
        int i12 = ~((~i4) | i);
        int i13 = ~i2;
        int i14 = i12 | (~(i13 | i));
        int i15 = ~(i13 | i4);
        int i16 = i + i4 + i3 + ((-1568348280) * i10) + (1617068012 * i5);
        int i17 = i16 * i16;
        int i18 = (((-430874860) * i) - 739508224) + (1544986862 * i4) + (i11 * 987930861) + ((-987930861) * i14) + (987930861 * i15) + (557056000 * i3) + ((-1885339648) * i10) + (1743781888 * i5) + (858456064 * i17);
        int i19 = (i * (-973781596)) + 539565670 + (i4 * (-973779706)) + (i11 * 945) + (i14 * (-945)) + (i15 * 945) + (i3 * (-973780651)) + (i10 * 424585256) + (i5 * 537576796) + (i17 * 1078394880);
        int i20 = i18 + (i19 * i19 * 192741376);
        if (i20 == 1) {
            b bVar = (b) objArr[0];
            Reader reader = (Reader) objArr[1];
            OpeningType openingType = (OpeningType) objArr[2];
            v = (w + 87) % 128;
            Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
            bVar.e.onReaderConnectionOpened(reader, openingType);
            com.assaabloy.mobilekeys.api.internal.a.e.e(bVar.i).d(p.d(reader, openingType));
            w = (v + 33) % 128;
            return null;
        }
        if (i20 == 2) {
            return d(objArr);
        }
        if (i20 == 3) {
            return b(objArr);
        }
        if (i20 != 4) {
            return i20 != 5 ? a(objArr) : c(objArr);
        }
        b bVar2 = (b) objArr[0];
        com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar = (com.assaabloy.mobilekeys.api.ble.b.c.e.c) objArr[1];
        SessionState sessionState = (SessionState) objArr[2];
        v = (w + 57) % 128;
        Intrinsics.checkNotNullParameter(sessionState, ResidentOffersDataFactory.EMPTY_STRING);
        String strA = g.a(cVar);
        Log4KeysLogger log4KeysLogger = bVar2.f;
        Object[] objArr2 = new Object[1];
        x(41 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 166, objArr2);
        log4KeysLogger.debug(((String) objArr2[0]).intern(), strA);
        e eVar = bVar2.g;
        if (eVar != null) {
            v = (w + 17) % 128;
            eVar.d().onDisconnect(sessionState);
            if (cVar == eVar.b()) {
                w = (v + 87) % 128;
                com.assaabloy.mobilekeys.api.internal.i.d(n(), cVar);
                if (bVar2.k) {
                    w = (v + 49) % 128;
                    c(bVar2);
                }
            }
        }
        return null;
    }

    static void init$0() {
        $$a = new byte[]{38, SeosApduFactory.INS_GET_DATA, -39, 62};
        $$b = 222;
    }

    @NotNull
    private static com.assaabloy.mobilekeys.api.internal.util.i k() {
        return (com.assaabloy.mobilekeys.api.internal.util.i) e(-1994739712, (int) Process.getStartElapsedRealtime(), new Random().nextInt(), 1994739712, new Object[0], (int) SystemClock.elapsedRealtime(), Process.myPid());
    }

    private static MobileKeys l() {
        int i = v + 105;
        w = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(MobileKeysApi.getInstance().getMobileKeys(), ResidentOffersDataFactory.EMPTY_STRING);
            throw null;
        }
        MobileKeys mobileKeys = MobileKeysApi.getInstance().getMobileKeys();
        Intrinsics.checkNotNullExpressionValue(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        v = (w + 111) % 128;
        return mobileKeys;
    }

    private static com.assaabloy.mobilekeys.api.internal.j m() {
        return (com.assaabloy.mobilekeys.api.internal.j) e(-641002069, (int) Thread.currentThread().getId(), Process.myPid(), 641002071, new Object[0], (int) Process.getElapsedCpuTime(), Thread.activeCount());
    }

    private static com.assaabloy.mobilekeys.api.internal.i n() throws Throwable {
        int i = w + 47;
        v = i % 128;
        try {
            if (i % 2 == 0) {
                MobileKeys mobileKeysL = l();
                Intrinsics.checkNotNull(mobileKeysL, ResidentOffersDataFactory.EMPTY_STRING);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(13798580);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 45, Color.rgb(0, 0, 0) + 16777260, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), -1497975379, false, "b", new Class[0]);
                }
                throw null;
            }
            MobileKeys mobileKeysL2 = l();
            Intrinsics.checkNotNull(mobileKeysL2, ResidentOffersDataFactory.EMPTY_STRING);
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(13798580);
            if (objE2 == null) {
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(46 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getEdgeSlop() >> 16) + 44, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), -1497975379, false, "b", new Class[0]);
            }
            com.assaabloy.mobilekeys.api.internal.i iVar = (com.assaabloy.mobilekeys.api.internal.i) ((Method) objE2).invoke(mobileKeysL2, null);
            w = (v + 69) % 128;
            return iVar;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private static com.assaabloy.mobilekeys.api.internal.g o() {
        MobileKeys mobileKeysL;
        int i = v + 101;
        w = i % 128;
        if (i % 2 != 0) {
            mobileKeysL = l();
            int i2 = 87 / 0;
            if (!(mobileKeysL instanceof com.assaabloy.mobilekeys.api.internal.g)) {
                return null;
            }
        } else {
            mobileKeysL = l();
            if (!(mobileKeysL instanceof com.assaabloy.mobilekeys.api.internal.g)) {
                return null;
            }
        }
        com.assaabloy.mobilekeys.api.internal.g gVar = (com.assaabloy.mobilekeys.api.internal.g) mobileKeysL;
        w = (v + 49) % 128;
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c6  */
    private static void x(int i, char c, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i];
        oVar.a = 0;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            $10 = ($11 + 23) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(r[i2 + i4])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i3 = -171558535;
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217, 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 1794125508, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls});
                } else {
                    i3 = -171558535;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                Object[] objArr3 = {l, Long.valueOf(i4), Long.valueOf(u), Integer.valueOf(c)};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2100;
                    int i5 = 20 - (ViewConfiguration.getScrollFriction() > 0 ? 1 : (ViewConfiguration.getScrollFriction() == 0 ? 0 : -1));
                    char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 60986);
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    String str$$c = $$c(b3, b4, b4);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, i5, deadChar, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {oVar, oVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 2386, 16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (4678 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 115) % 128;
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
        char[] cArr = new char[i];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            int i11 = $11 + 87;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 17, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                int i12 = 88 / 0;
            } else {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 2386, (ViewConfiguration.getJumpTapTimeout() >> 16) + 17, (char) (Color.green(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    public final boolean a(@NotNull String str) {
        BluetoothMode bluetoothMode;
        Reader readerB;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        ScanConfiguration scanConfiguration = this.p;
        if (scanConfiguration != null) {
            w = (v + 19) % 128;
            bluetoothMode = scanConfiguration.bluetoothMode();
        } else {
            bluetoothMode = null;
        }
        if (bluetoothMode != BluetoothMode.DUAL) {
            w = (v + 115) % 128;
            return true;
        }
        v vVarA = this.j.a();
        if (vVarA == null || (readerB = vVarA.b(str)) == null) {
            return false;
        }
        w = (v + 25) % 128;
        return readerB.isEnhancedTapSupported();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.e
    public final void f() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = w + 67;
        v = i % 128;
        if (i % 2 == 0) {
            log4KeysLogger = this.f;
            Object[] objArr = new Object[1];
            x(11 - (ViewConfiguration.getMaximumDrawingCacheSize() + 84), (char) (31467 >> (TypedValue.complexToFraction(1, 2.0f, 2.0f) > 1.0f ? 1 : (TypedValue.complexToFraction(1, 2.0f, 2.0f) == 1.0f ? 0 : -1))), KeyEvent.getMaxKeyCode() + 22136, objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = this.f;
            Object[] objArr2 = new Object[1];
            x(24 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1099), 295 - (KeyEvent.getMaxKeyCode() >> 16), objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    public final void g() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = v + 69;
        w = i % 128;
        if (i % 2 != 0) {
            log4KeysLogger = this.f;
            Object[] objArr = new Object[1];
            x(15 / (ViewConfiguration.getJumpTapTimeout() - 39), (char) (ImageFormat.getBitsPerPixel(1) + 1), (ViewConfiguration.getFadingEdgeLength() / 54) + 122, objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = this.f;
            Object[] objArr2 = new Object[1];
            x((ViewConfiguration.getJumpTapTimeout() >> 16) + 13, (char) (ImageFormat.getBitsPerPixel(0) + 1), 13 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.e
    public final void h() throws Throwable {
        v = (w + 63) % 128;
        Log4KeysLogger log4KeysLogger = this.f;
        Object[] objArr = new Object[1];
        x(20 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (51902 - ExpandableListView.getPackedPositionType(0L)), 275 - (ViewConfiguration.getTouchSlop() >> 8), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        w = (v + 101) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.e
    public final void i() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = v + 45;
        w = i % 128;
        if (i % 2 != 0) {
            log4KeysLogger = this.f;
            Object[] objArr = new Object[1];
            x(78 << (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getTapTimeout() % 58), Gravity.getAbsoluteGravity(1, 0) * 1305, objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = this.f;
            Object[] objArr2 = new Object[1];
            x(27 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getTapTimeout() >> 16), 375 - Gravity.getAbsoluteGravity(0, 0), objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        v = (w + 83) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.e
    public final void j() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = w + 83;
        v = i % 128;
        if (i % 2 == 0) {
            log4KeysLogger = this.f;
            Object[] objArr = new Object[1];
            x(84 >>> View.MeasureSpec.getMode(1), (char) (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 32140 % (ViewConfiguration.getEdgeSlop() << 82), objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = this.f;
            Object[] objArr2 = new Object[1];
            x(View.MeasureSpec.getMode(0) + 20, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ViewConfiguration.getEdgeSlop() >> 16) + ApduCommand.APDU_DATA_MAX_LENGTH, objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionClosed(@Nullable Reader reader, @NotNull OpeningResult openingResult) {
        v = (w + 15) % 128;
        Intrinsics.checkNotNullParameter(openingResult, ResidentOffersDataFactory.EMPTY_STRING);
        this.e.onReaderConnectionClosed(reader, openingResult);
        com.assaabloy.mobilekeys.api.internal.a.e.e(this.i).d(p.d(reader, openingResult));
        w = (v + 21) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionFailed(@Nullable Reader reader, @Nullable OpeningType openingType, @NotNull OpeningStatus openingStatus) {
        int i = w + 53;
        v = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(openingStatus, ResidentOffersDataFactory.EMPTY_STRING);
            this.e.onReaderConnectionFailed(reader, openingType, openingStatus);
            com.assaabloy.mobilekeys.api.internal.a.e.e(this.i).d(p.a(reader, openingType, openingStatus));
        } else {
            Intrinsics.checkNotNullParameter(openingStatus, ResidentOffersDataFactory.EMPTY_STRING);
            this.e.onReaderConnectionFailed(reader, openingType, openingStatus);
            com.assaabloy.mobilekeys.api.internal.a.e.e(this.i).d(p.a(reader, openingType, openingStatus));
            int i2 = 24 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionOpened(@NotNull Reader reader, @NotNull OpeningType openingType) throws Throwable {
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        e(-1683203904, startUptimeMillis, iElapsedRealtime, 1683203905, new Object[]{this, reader, openingType}, (int) SystemClock.elapsedRealtime(), Process.myTid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(b bVar, Context context, ScanConfiguration scanConfiguration) throws Throwable {
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = bVar.f;
        Object[] objArr = new Object[1];
        x(34 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 400, objArr);
        log4KeysLogger.info(((String) objArr[0]).intern());
        bVar.i = context;
        bVar.k = false;
        bVar.p = scanConfiguration;
        c cVar = new c(CollectionsKt.toList(MobileKeysApi.getInstance().getReaderConnectionController().getScanConfiguration().lockServiceCodeUuids().keySet()));
        bVar.q = cVar;
        com.assaabloy.mobilekeys.api.ble.b.c.e.b.c cVar2 = com.assaabloy.mobilekeys.api.ble.b.c.e.b.b;
        com.assaabloy.mobilekeys.api.internal.e.c cVar3 = bVar.b;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar3, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        bVar.n = new com.assaabloy.mobilekeys.api.ble.b.c.e.a.c(context, cVar3, cVar, scanConfiguration, bVar);
        bVar.o = (com.assaabloy.mobilekeys.api.internal.util.i) e(-1994739712, (int) Process.getStartElapsedRealtime(), new Random().nextInt(), 1994739712, new Object[0], (int) SystemClock.elapsedRealtime(), Process.myPid());
        com.assaabloy.mobilekeys.api.internal.e.c cVar4 = bVar.b;
        c cVar5 = bVar.q;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            w = (v + 85) % 128;
            cVar5 = null;
        }
        com.assaabloy.mobilekeys.api.ble.b.d.b.d dVarE = com.assaabloy.mobilekeys.api.ble.b.d.b.c.e(cVar4, context, bVar, cVar5);
        dVarE.d();
        bVar.m = dVarE;
        w = (v + 3) % 128;
    }

    public static /* synthetic */ void c(b bVar) throws Throwable {
        w = (v + 21) % 128;
        bVar.d((Function0<Unit>) null);
        v = (w + 97) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void d(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.c.c cVar) {
        OpeningTriggerAction openingTriggerActionA;
        BleSessionReport bleSessionReportD;
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.d.b.d dVar = this.m;
        if (dVar != null) {
            dVar.e(SessionState.TIMEOUT);
        }
        e eVar = this.g;
        if (eVar != null && (bleSessionReportD = eVar.d()) != null) {
            bleSessionReportD.onTimeout(cVar);
        }
        e eVar2 = this.g;
        OpeningType openingType = null;
        Reader erVar = (eVar2 == null || (openingTriggerActionA = eVar2.a()) == null) ? null : openingTriggerActionA.reader();
        e eVar3 = this.g;
        if (eVar3 != null) {
            int i = v + 37;
            w = i % 128;
            if (i % 2 != 0) {
                eVar3.a();
                throw null;
            }
            OpeningTriggerAction openingTriggerActionA2 = eVar3.a();
            if (openingTriggerActionA2 != null) {
                int i2 = w + 113;
                v = i2 % 128;
                if (i2 % 2 == 0) {
                    openingType = openingTriggerActionA2.openingType();
                    int i3 = 66 / 0;
                } else {
                    openingType = openingTriggerActionA2.openingType();
                }
            }
        }
        onReaderConnectionFailed(erVar, openingType, OpeningStatus.TIMED_OUT);
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        b bVar = (b) objArr[0];
        Function0<Unit> function0 = (Function0) objArr[1];
        v = (w + 13) % 128;
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        e eVar = bVar.g;
        if (eVar != null && n().b(eVar.b())) {
            if (bVar.k) {
                v = (w + 49) % 128;
                Log4KeysLogger log4KeysLogger = bVar.f;
                Object[] objArr2 = new Object[1];
                x(37 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (21355 - (ViewConfiguration.getLongPressTimeout() >> 16)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 469, objArr2);
                log4KeysLogger.debug(((String) objArr2[0]).intern());
                return null;
            }
            Log4KeysLogger log4KeysLogger2 = bVar.f;
            Object[] objArr3 = new Object[1];
            x(Gravity.getAbsoluteGravity(0, 0) + 68, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 506, objArr3);
            log4KeysLogger2.debug(((String) objArr3[0]).intern());
            bVar.k = true;
            bVar.l = function0;
            v = (w + 75) % 128;
            return null;
        }
        com.assaabloy.mobilekeys.api.ble.b.c.e.a aVar = bVar.n;
        if (aVar != null) {
            int i = v + 29;
            int i2 = i % 128;
            w = i2;
            if (i % 2 != 0) {
                throw null;
            }
            if (aVar == null) {
                int i3 = i2 + 13;
                v = i3 % 128;
                if (i3 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    aVar = null;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    throw null;
                }
            }
            aVar.d();
        }
        Log4KeysLogger log4KeysLogger3 = bVar.f;
        Object[] objArr4 = new Object[1];
        x((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 36, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 22471), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 574, objArr4);
        log4KeysLogger3.info(((String) objArr4[0]).intern());
        com.assaabloy.mobilekeys.api.ble.b.d.b.d dVar = bVar.m;
        if (dVar != null) {
            com.assaabloy.mobilekeys.api.ble.b.d.b.d.e(-836650758, 836650758, (int) Process.getStartElapsedRealtime(), (int) SystemClock.elapsedRealtime(), new Object[]{dVar}, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().freeMemory());
            bVar.m = null;
        }
        Function0<Unit> function1 = bVar.l;
        if (function1 != null) {
            int i4 = w + 107;
            v = i4 % 128;
            if (i4 % 2 == 0) {
                function1.invoke();
                throw null;
            }
            function1.invoke();
        } else if (function0 != null) {
            function0.invoke();
        }
        bVar.t = false;
        bVar.s = false;
        int i5 = v + 99;
        w = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 53 / 0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(b bVar) throws Throwable {
        v = (w + 55) % 128;
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = bVar.f;
        Object[] objArr = new Object[1];
        x((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 33, (char) (ViewConfiguration.getTapTimeout() >> 16), Color.alpha(0) + 435, objArr);
        log4KeysLogger.info(((String) objArr[0]).intern());
        com.assaabloy.mobilekeys.api.ble.b.c.e.a aVar = bVar.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            aVar = null;
        }
        bVar.g = null;
        bVar.h = SystemClock.elapsedRealtime();
        aVar.b();
        w = (v + 101) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void d(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        e eVar = this.g;
        if (eVar != null) {
            int i = v + 97;
            w = i % 128;
            if (i % 2 != 0) {
                eVar.d();
                throw null;
            }
            BleSessionReport bleSessionReportD = eVar.d();
            if (bleSessionReportD != null) {
                bleSessionReportD.sendingFragment(bArr);
                v = (w + 7) % 128;
            }
        }
    }

    public final void a() throws Throwable {
        com.assaabloy.mobilekeys.api.ble.b.d.b.d dVar = this.m;
        if (dVar != null) {
            dVar.c();
        }
        com.assaabloy.mobilekeys.api.ble.b.c.e.a aVar = this.n;
        if (aVar != null) {
            int i = v;
            w = (i + 73) % 128;
            if (aVar == null) {
                w = (i + 67) % 128;
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                aVar = null;
            }
            aVar.e();
            v = (w + 37) % 128;
        }
        int i2 = v + 29;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void d(@NotNull final Context context, @NotNull final ScanConfiguration scanConfiguration) throws Throwable {
        v = (w + 85) % 128;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        if (!this.b.e()) {
            int i = (v + 49) % 128;
            w = i;
            this.t = true;
            v = (i + 89) % 128;
        }
        this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.z
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                b.b(this.a, context, scanConfiguration);
            }
        });
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void b(@NotNull byte[] bArr) {
        BleSessionReport bleSessionReportD;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        e eVar = this.g;
        if (eVar == null || (bleSessionReportD = eVar.d()) == null) {
            return;
        }
        w = (v + 1) % 128;
        bleSessionReportD.fragmentReceived(bArr);
        w = (v + 101) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    public final void e() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = w + 103;
        v = i % 128;
        if (i % 2 == 0) {
            log4KeysLogger = this.f;
            Object[] objArr = new Object[1];
            x(62 / TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 1), (char) (36997 >>> View.getDefaultSize(0, 0)), Color.blue(0), objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = this.f;
            Object[] objArr2 = new Object[1];
            x(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 13, (char) (View.getDefaultSize(0, 0) + 36997), Color.blue(0), objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        int i2 = v + 31;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        com.assaabloy.mobilekeys.api.internal.j jVarM = m();
        Intrinsics.checkNotNull(jVarM);
        com.assaabloy.mobilekeys.api.internal.statistics.h hVarC = jVarM.c();
        Intrinsics.checkNotNullExpressionValue(hVarC, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.g gVarO = o();
        Intrinsics.checkNotNull(gVarO);
        com.assaabloy.mobilekeys.api.internal.util.i iVar = new com.assaabloy.mobilekeys.api.internal.util.i(hVarC, gVarO.e());
        int i = v + 113;
        w = i % 128;
        if (i % 2 == 0) {
            return iVar;
        }
        throw null;
    }

    public final void d() throws Throwable {
        if (!this.b.e()) {
            int i = w + 11;
            v = i % 128;
            this.s = i % 2 != 0;
        }
        this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.x
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                b.a(this.a);
            }
        });
        w = (v + 17) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    public final void e(@NotNull SessionState sessionState) throws Throwable {
        v = (w + 69) % 128;
        Intrinsics.checkNotNullParameter(sessionState, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.d.b.d dVar = this.m;
        if (dVar != null) {
            w = (v + 123) % 128;
            dVar.e(SessionState.DISCONNECTING);
        }
        e eVar = this.g;
        if (eVar != null) {
            Log4KeysLogger log4KeysLogger = this.f;
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            x(View.MeasureSpec.getMode(0) + 41, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 26 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(eVar.b().address());
            Object[] objArr2 = new Object[1];
            x(11 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (AndroidCharacter.getMirror('0') - '0'), 67 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(sessionState.name());
            log4KeysLogger.warn(sb.toString());
            BleSessionReport bleSessionReportD = eVar.d();
            OpeningStatus openingStatus = OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED;
            bleSessionReportD.onClose(openingStatus);
            onReaderConnectionFailed(eVar.a().reader(), OpeningType.PROXIMITY_ENHANCED, openingStatus);
            com.assaabloy.mobilekeys.api.internal.util.i iVar = this.o;
            if (iVar == null) {
                int i = w + 69;
                v = i % 128;
                if (i % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    int i2 = 97 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                }
                iVar = null;
            }
            iVar.e(eVar.d(), this.h);
            int i3 = w + 17;
            v = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        b bVar = (b) objArr[0];
        int i = w + 105;
        v = i % 128;
        int i2 = i % 2;
        boolean z = bVar.s;
        if (i2 != 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if ((r12 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r13 != com.assaabloy.mobilekeys.api.ble.SessionState.CLOSED) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r0.d().onClose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r12 = r13.name();
        r13 = new java.lang.StringBuilder();
        r4 = java.lang.String.valueOf(r12.charAt(0));
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING);
        r5 = java.util.Locale.ROOT;
        r4 = r4.toUpperCase(r5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING);
        r13.append(r4);
        r6 = kotlin.text.StringsKt.drop(r12, 1).toLowerCase(r5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING);
        r13.append(kotlin.text.StringsKt.replace$default(r6, '_', ' ', false, 4, (java.lang.Object) null));
        r12 = r13.toString();
        r13 = r0.d();
        r0 = new java.lang.StringBuilder();
        r1 = new java.lang.Object[1];
        x(15 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16), (char) (android.view.ViewConfiguration.getTapTimeout() >> 16), (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16) + 152, r1);
        r0.append(((java.lang.String) r1[0]).intern());
        r0.append(r12);
        r13.logEvent(r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b2, code lost:
    
        r12 = com.assaabloy.mobilekeys.api.ble.SessionState.CONNECTING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b5, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b6, code lost:
    
        r12 = r12.f;
        r1 = new java.lang.Object[1];
        x(40 - (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 111 - android.view.View.combineMeasuredStates(0, 0), r1);
        r12.error(((java.lang.String) r1[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00df, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        r12 = com.assaabloy.mobilekeys.api.ble.b.b.v + 45;
        com.assaabloy.mobilekeys.api.ble.b.b.w = r12 % 128;
     */
    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(@org.jetbrains.annotations.NotNull com.assaabloy.mobilekeys.api.ble.SessionState r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.b.b(com.assaabloy.mobilekeys.api.ble.SessionState):void");
    }

    public final void d(@Nullable final Function0<Unit> function0) throws Throwable {
        v = (w + 115) % 128;
        this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.y
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                b.d(this.a, function0);
            }
        });
        w = (v + 49) % 128;
    }

    public final boolean c() {
        int i = w;
        boolean z = this.t;
        int i2 = i + 37;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            return z;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        MobileKeys mobileKeysL = l();
        if (!(mobileKeysL instanceof com.assaabloy.mobilekeys.api.internal.j)) {
            v = (w + 125) % 128;
            return null;
        }
        int i = v + 21;
        w = i % 128;
        com.assaabloy.mobilekeys.api.internal.j jVar = (com.assaabloy.mobilekeys.api.internal.j) mobileKeysL;
        if (i % 2 == 0) {
            return jVar;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    public final boolean c(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar) {
        Reader tVar;
        c cVar2;
        AttemptBlePredicate attemptBlePredicate;
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        v vVarA = this.j.a();
        if (vVarA != null) {
            String strAddress = cVar.address();
            Intrinsics.checkNotNullExpressionValue(strAddress, ResidentOffersDataFactory.EMPTY_STRING);
            tVar = vVarA.b(strAddress);
            if (tVar == null) {
                String strAddress2 = cVar.address();
                String name = cVar.getName();
                cVar2 = this.q;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    cVar2 = null;
                }
                tVar = new t(strAddress2, name, cVar2.c());
            }
        } else {
            String strAddress3 = cVar.address();
            String name2 = cVar.getName();
            cVar2 = this.q;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                cVar2 = null;
            }
            tVar = new t(strAddress3, name2, cVar2.c());
        }
        ScanConfiguration scanConfiguration = this.p;
        if (scanConfiguration != null && (attemptBlePredicate = scanConfiguration.attemptBlePredicate()) != null) {
            return attemptBlePredicate.attemptBle(tVar, OpeningType.PROXIMITY_ENHANCED);
        }
        Boolean bool = ScanConfiguration.DEFAULT_ATTEMPT_BLE;
        Intrinsics.checkNotNullExpressionValue(bool, ResidentOffersDataFactory.EMPTY_STRING);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b bVar, Function0 function0) throws Throwable {
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
        e(1227085024, iMaxMemory, iMaxMemory2, -1227085019, new Object[]{bVar, function0}, Process.myTid(), Process.myUid());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    @Nullable
    public final com.assaabloy.mobilekeys.api.ble.b.a.e e(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar) throws Throwable {
        Reader tVar;
        c cVar2;
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        c cVar3 = null;
        if (!n().c(cVar)) {
            return null;
        }
        v vVarA = this.j.a();
        if (vVarA != null) {
            String strAddress = cVar.address();
            Intrinsics.checkNotNullExpressionValue(strAddress, ResidentOffersDataFactory.EMPTY_STRING);
            tVar = vVarA.b(strAddress);
            if (tVar == null) {
                String strAddress2 = cVar.address();
                String name = cVar.getName();
                cVar2 = this.q;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    cVar2 = null;
                }
                tVar = new t(strAddress2, name, cVar2.c());
            }
        } else {
            String strAddress3 = cVar.address();
            String name2 = cVar.getName();
            cVar2 = this.q;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                cVar2 = null;
            }
            tVar = new t(strAddress3, name2, cVar2.c());
        }
        OpeningTriggerAction openingTriggerActionOpenReader = OpeningTriggerAction.openReader(tVar, OpeningType.PROXIMITY_ENHANCED);
        Intrinsics.checkNotNullExpressionValue(openingTriggerActionOpenReader, ResidentOffersDataFactory.EMPTY_STRING);
        this.g = new e(cVar, openingTriggerActionOpenReader, new BleSessionReport(openingTriggerActionOpenReader));
        com.assaabloy.mobilekeys.api.internal.util.i iVar = this.o;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            iVar = null;
        }
        iVar.e();
        Log4KeysLogger log4KeysLogger = this.f;
        Object[] objArr = new Object[1];
        x((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 33, (char) (ViewConfiguration.getTapTimeout() >> 16), AndroidCharacter.getMirror('0') + 29, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), cVar.address());
        Reader erVar = openingTriggerActionOpenReader.reader();
        Intrinsics.checkNotNullExpressionValue(erVar, ResidentOffersDataFactory.EMPTY_STRING);
        OpeningType openingType = openingTriggerActionOpenReader.openingType();
        Intrinsics.checkNotNullExpressionValue(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        e(-1683203904, (int) Process.getStartUptimeMillis(), (int) SystemClock.elapsedRealtime(), 1683203905, new Object[]{this, erVar, openingType}, (int) SystemClock.elapsedRealtime(), Process.myTid());
        com.assaabloy.mobilekeys.api.ble.b.a.a aVar = this.d;
        c cVar4 = this.q;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
        } else {
            cVar3 = cVar4;
        }
        return aVar.e(cVar3, this, this.b, this.c);
    }

    public final boolean b() {
        return ((Boolean) e(219872490, (int) Process.getStartElapsedRealtime(), (int) Process.getElapsedCpuTime(), -219872487, new Object[]{this}, (int) Runtime.getRuntime().maxMemory(), Process.myUid())).booleanValue();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void e(@NotNull byte[] bArr) throws Throwable {
        int i = w + 25;
        v = i % 128;
        com.assaabloy.mobilekeys.api.internal.util.i iVar = null;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            e eVar = this.g;
            if (eVar != null) {
                u uVar = new u(bArr);
                eVar.d().onEotReceived(uVar);
                if (uVar.b == OpeningStatus.SUCCESS) {
                    onReaderConnectionClosed(eVar.a().reader(), new OpeningResult(uVar.b, uVar.d, eVar.a().openingType()));
                } else {
                    Reader erVar = eVar.a().reader();
                    OpeningType openingType = eVar.a().openingType();
                    OpeningStatus openingStatus = uVar.b;
                    Intrinsics.checkNotNullExpressionValue(openingStatus, ResidentOffersDataFactory.EMPTY_STRING);
                    onReaderConnectionFailed(erVar, openingType, openingStatus);
                }
                com.assaabloy.mobilekeys.api.internal.util.i iVar2 = this.o;
                if (iVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    w = (v + 99) % 128;
                } else {
                    iVar = iVar2;
                }
                iVar.e(eVar.d(), this.h);
                return;
            }
            Log4KeysLogger log4KeysLogger = this.f;
            Object[] objArr = new Object[1];
            x(46 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (View.resolveSize(0, 0) + 16777), 208 - View.combineMeasuredStates(0, 0), objArr);
            log4KeysLogger.error(((String) objArr[0]).intern());
            return;
        }
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.a
    public final void e(@Nullable com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar, @NotNull SessionState sessionState) throws Throwable {
        int i = (int) Runtime.getRuntime().totalMemory();
        int iMyTid = Process.myTid();
        e(1059162676, i, iMyTid, -1059162672, new Object[]{this, cVar, sessionState}, (int) SystemClock.uptimeMillis(), new Random().nextInt());
    }
}
