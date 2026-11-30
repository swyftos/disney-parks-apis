package com.assaabloy.mobilekeys.api.internal.statistics;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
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
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.EventParameters;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.analytics.AuthorizationResponse;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.util.ContextUtilKtKt;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class i implements com.assaabloy.mobilekeys.api.internal.statistics.h {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int A;
    private static short[] B;
    private static int C;
    private static int D;
    private static int E;
    private static int H;
    private static int u;
    private static int v;

    @NotNull
    private static final d.e w;
    private static int x;
    private static byte[] z;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.c.c a;

    @NotNull
    private final String b;

    @NotNull
    private final ApiConfiguration c;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.b.a d;

    @NotNull
    private final Context e;

    @NotNull
    private final ab f;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.f.c g;

    @NotNull
    private d.e h;

    @NotNull
    private final List<k> i;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.b.e j;
    private final boolean k;
    private com.assaabloy.mobilekeys.api.analytics.e l;
    private final EventParameters m;

    @NotNull
    private final Log4KeysLogger n;

    @Nullable
    private AuthorizationResponse o;

    @NotNull
    private String p;

    @NotNull
    private final m0 q;

    @Nullable
    private Region r;

    @NotNull
    private String s;

    @NotNull
    private String t;

    @NotNull
    private final p0 y;

    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static byte[] f;
        private static int g;
        private static int h;
        private static int i;
        private static int k;
        private static short[] l;
        private static int m;
        private /* synthetic */ String a;
        private /* synthetic */ String b;
        private int d;
        private Object e;
        private /* synthetic */ String j;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, byte r7, byte r8) {
            /*
                int r7 = r7 * 4
                int r7 = r7 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.a.$$a
                int r6 = 101 - r6
                int r8 = r8 * 3
                int r1 = r8 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2d
            L15:
                r3 = r7
                r7 = r6
                r6 = r3
                r3 = r2
            L19:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r3 = r0[r6]
                r5 = r7
                r7 = r6
                r6 = r3
                r3 = r0
                r0 = r5
            L2d:
                int r6 = -r6
                int r7 = r7 + 1
                int r6 = r6 + r0
                r0 = r7
                r7 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.a.$$c(byte, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            m = 0;
            k = 1;
            g = 105010099;
            i = 1280141358;
            h = 221733860;
            f = new byte[]{-28, 22, SeosApduFactory.INS_FS_OPS, -20, SeosApduFactory.INS_CORE_ADMINISTRATION, -18, 16, 31, 80, -85, -25, 24, -31, 68, -22, -47, -23, -17, -22, 27, 22, 81, 20, -88, -32, 16, 26, 18, 16, 81, -22, -47, -21, -21, 17, 29, -32, 88, 20, -94, -24, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -89, 19, 24, SeosApduFactory.INS_REMOVE, 44};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.a = str;
            this.b = str2;
            this.j = str3;
        }

        @Nullable
        private Object d(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) throws Throwable {
            m = (k + 107) % 128;
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            int i2 = k + 33;
            m = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 51 / 0;
            }
            return objInvokeSuspend;
        }

        static void init$0() {
            $$a = new byte[]{34, -4, 47, 77};
            $$b = 155;
        }

        private static void n(byte b, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
            int i5;
            int i10;
            long j;
            int i11;
            int i12;
            int i13;
            com.e.b.l lVar = new com.e.b.l();
            StringBuilder sb = new StringBuilder();
            try {
                int i14 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(i)};
                int i15 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int packedPositionGroup = 1142 - ExpandableListView.getPackedPositionGroup(0L);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b2 = (byte) ($$b & 5);
                    byte b3 = (byte) (b2 - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, scrollBarSize, cIndexOf, -1683136635, false, $$c(b2, b3, b3), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                if (iIntValue == -1) {
                    int i16 = ($11 + 121) % 128;
                    $10 = i16;
                    $11 = (i16 + 21) % 128;
                    i5 = 1;
                } else {
                    i5 = 0;
                }
                if (i5 != 0) {
                    int i17 = $11 + 55;
                    int i18 = i17 % 128;
                    $10 = i18;
                    if (i17 % 2 != 0) {
                        throw null;
                    }
                    byte[] bArr = f;
                    if (bArr != null) {
                        j = -4629929882874451924L;
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        $11 = (i18 + 49) % 128;
                        int i19 = 0;
                        while (i19 < length) {
                            int i20 = i14;
                            Object[] objArr3 = {Integer.valueOf(bArr[i19])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                byte b4 = (byte) i15;
                                byte b5 = b4;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1348 - KeyEvent.getDeadChar(i15, i15), 19 - KeyEvent.normalizeMetaState(i15), (char) (40574 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 174696306, false, $$c(b4, b5, b5), new Class[]{cls});
                            }
                            bArr2[i19] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i19++;
                            i14 = i20;
                            i15 = i15;
                        }
                        bArr = bArr2;
                    } else {
                        j = -4629929882874451924L;
                    }
                    i10 = i14;
                    int i21 = i15;
                    if (bArr != null) {
                        byte[] bArr3 = f;
                        Object[] objArr4 = new Object[2];
                        objArr4[i10] = Integer.valueOf(g);
                        objArr4[i21] = Integer.valueOf(i3);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            int i22 = 1141 - (ExpandableListView.getPackedPositionForChild(i21, i21) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(i21, i21) == 0 ? 0 : -1));
                            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i21) + 20;
                            char c = (char) (TypedValue.complexToFraction(i21, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i21, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            byte b10 = (byte) ($$b & 5);
                            byte b11 = (byte) (b10 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i22, iIndexOf, c, -1683136635, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j)) + ((int) (((long) i) ^ j)));
                        $11 = ($10 + 33) % 128;
                    } else {
                        iIntValue = (short) (((short) (((long) l[i3 + ((int) (((long) g) ^ j))]) ^ j)) + ((int) (((long) i) ^ j)));
                    }
                } else {
                    i10 = 1;
                    j = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) g) ^ j)) + i5;
                    int i23 = h;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i23);
                    objArr5[i10] = Integer.valueOf(i2);
                    objArr5[0] = lVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE4 == null) {
                        int i24 = 2157 - (ExpandableListView.getPackedPositionForChild(0, 0) > r12 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r12 ? 0 : -1));
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 20;
                        char c2 = (char) (9700 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
                        byte b12 = (byte) ($$b & 7);
                        byte b13 = (byte) (b12 - 3);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i24, tapTimeout, c2, 936435359, false, $$c(b12, b13, b13), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = f;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        for (int i25 = 0; i25 < length2; i25++) {
                            bArr5[i25] = (byte) (((long) bArr4[i25]) ^ j);
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        i12 = i10;
                        i11 = i12;
                    } else {
                        i11 = i10;
                        i12 = 0;
                    }
                    while (true) {
                        lVar.e = i11;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i12 != 0) {
                            int i26 = $11 + 119;
                            $10 = i26 % 128;
                            if (i26 % 2 != 0) {
                                byte[] bArr6 = f;
                                int i27 = lVar.c;
                                lVar.c = i27;
                                i13 = lVar.a * (((byte) (((byte) (((long) bArr6[i27]) + j)) >>> s)) ^ b);
                            } else {
                                byte[] bArr7 = f;
                                int i28 = lVar.c;
                                lVar.c = i28 - 1;
                                i13 = lVar.a + (((byte) (((byte) (((long) bArr7[i28]) ^ j)) + s)) ^ b);
                            }
                            lVar.b = (char) i13;
                        } else {
                            short[] sArr = l;
                            int i29 = lVar.c;
                            lVar.c = i29 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i29]) ^ j)) + s)) ^ b));
                            $11 = ($10 + 33) % 128;
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i11 = lVar.e + 1;
                    }
                }
                objArr[0] = sb.toString();
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = i.this.new a(this.a, this.b, this.j, continuation);
            k = (m + 115) % 128;
            return aVar;
        }

        public final /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
            int i2 = k + 87;
            m = i2 % 128;
            p0 p0Var = (p0) obj;
            Continuation<? super Unit> continuation = (Continuation) obj2;
            if (i2 % 2 == 0) {
                return d(p0Var, continuation);
            }
            d(p0Var, continuation);
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0187  */
        /* JADX WARN: Code duplicated, block: B:47:0x0193  */
        /* JADX WARN: Code duplicated, block: B:48:0x0197  */
        /* JADX WARN: Code duplicated, block: B:50:0x019b  */
        /* JADX WARN: Code duplicated, block: B:57:0x01bf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x01c0  */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            String displayName;
            com.assaabloy.mobilekeys.api.analytics.e eVar;
            i iVar;
            Object objC;
            i iVar2;
            int i2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.d;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                if (i.c(i.this) == d.e.a) {
                    i iVar3 = i.this;
                    String strDisplayName = com.assaabloy.mobilekeys.api.internal.r.a.d(((com.assaabloy.mobilekeys.api.internal.b.a) i.b((int) Process.getStartUptimeMillis(), new Object[]{iVar3}, Thread.activeCount(), -1110170906, new Random().nextInt(), 1110170907, Thread.currentThread().getPriority())).q()).displayName();
                    Intrinsics.checkNotNullExpressionValue(strDisplayName, ResidentOffersDataFactory.EMPTY_STRING);
                    i.d(iVar3, d.e.C0106d.a(strDisplayName, i.i(i.this)));
                }
                d.e eVarC = i.c(i.this);
                AuthorizationResponse authorizationResponseA = i.a(i.this);
                com.assaabloy.mobilekeys.api.analytics.e eVar2 = null;
                String url = authorizationResponseA != null ? authorizationResponseA.getUrl() : null;
                AuthorizationResponse authorizationResponseA2 = i.a(i.this);
                if (authorizationResponseA2 != null) {
                    m = (k + 123) % 128;
                    displayName = authorizationResponseA2.getDisplayName();
                } else {
                    displayName = null;
                }
                if (eVarC != d.e.C0106d.d(url, displayName)) {
                    i.b(i.this, (AuthorizationResponse) null);
                }
                String str = this.a;
                if (str != null && str.length() != 0) {
                    m = (k + 67) % 128;
                    String str2 = this.b;
                    if (str2 != null && str2.length() != 0) {
                        i.d(i.this, this.a);
                        i.b((int) Process.getStartUptimeMillis(), new Object[]{i.this, this.b}, (int) SystemClock.uptimeMillis(), 1185573455, (int) Process.getStartUptimeMillis(), -1185573450, Process.myUid());
                    }
                    eVar = (com.assaabloy.mobilekeys.api.analytics.e) i.b(new Random().nextInt(), new Object[]{i.this}, (int) Runtime.getRuntime().freeMemory(), 1241017655, Process.myUid(), -1241017655, (int) Runtime.getRuntime().freeMemory());
                    if (eVar == null) {
                        i2 = k + 3;
                        m = i2 % 128;
                        if (i2 % 2 == 0) {
                            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                            throw null;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    } else {
                        eVar2 = eVar;
                    }
                    eVar2.d();
                    if (i.a(i.this) != null || i.b(i.a(i.this))) {
                        iVar = i.this;
                        this.e = iVar;
                        this.d = 1;
                        objC = iVar.c((Continuation<? super AuthorizationResponse>) this);
                        if (objC == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objC;
                        iVar2 = iVar;
                    }
                    return Unit.INSTANCE;
                }
                k = (m + 25) % 128;
                String str3 = this.j;
                if (str3 != null) {
                    int i4 = m + 121;
                    k = i4 % 128;
                    if (i4 % 2 == 0) {
                        throw null;
                    }
                    if (str3.length() != 0) {
                        i.b(i.this, this.j);
                    }
                }
                eVar = (com.assaabloy.mobilekeys.api.analytics.e) i.b(new Random().nextInt(), new Object[]{i.this}, (int) Runtime.getRuntime().freeMemory(), 1241017655, Process.myUid(), -1241017655, (int) Runtime.getRuntime().freeMemory());
                if (eVar == null) {
                    i2 = k + 3;
                    m = i2 % 128;
                    if (i2 % 2 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                } else {
                    eVar2 = eVar;
                }
                eVar2.d();
                if (i.a(i.this) != null) {
                }
                iVar = i.this;
                this.e = iVar;
                this.d = 1;
                objC = iVar.c((Continuation<? super AuthorizationResponse>) this);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objC;
                iVar2 = iVar;
            } else {
                if (i3 != 1) {
                    Object[] objArr = new Object[1];
                    n((byte) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 63), Color.blue(0) - 1098517349, (-1242512288) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (short) KeyEvent.getDeadChar(0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 45, objArr);
                    throw new IllegalStateException(((String) objArr[0]).intern());
                }
                iVar2 = (i) this.e;
                ResultKt.throwOnFailure(obj);
            }
            i.b(iVar2, (AuthorizationResponse) obj);
            return Unit.INSTANCE;
        }
    }

    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int e;
        private static int i;
        private int c;
        private Object d;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, byte r7, short r8) {
            /*
                int r7 = r7 * 2
                int r7 = r7 + 4
                int r6 = r6 * 3
                int r0 = 1 - r6
                int r8 = r8 * 2
                int r8 = 104 - r8
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.i.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L1a
                r8 = r7
                r3 = r1
                r4 = r2
                r1 = r6
                goto L30
            L1a:
                r3 = r2
            L1b:
                byte r4 = (byte) r8
                r0[r3] = r4
                if (r3 != r6) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L26:
                int r3 = r3 + 1
                r4 = r1[r7]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L30:
                int r7 = -r7
                int r7 = r7 + r1
                int r8 = r8 + 1
                r1 = r8
                r8 = r7
                r7 = r1
                r1 = r3
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.b.$$c(int, byte, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            i = 1;
            e = -2108220412;
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Nullable
        private Object a(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) throws Throwable {
            a = (i + 43) % 128;
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            int i2 = a + 9;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return objInvokeSuspend;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x016c  */
        /* JADX WARN: Code duplicated, block: B:43:0x016d  */
        /* JADX WARN: Code duplicated, block: B:8:0x0019  */
        /* JADX WARN: Code duplicated, block: B:9:0x001e  */
        private static void f(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
            Object charArray;
            int i5;
            Throwable cause;
            int i10;
            int i11 = $11 + 59;
            $10 = i11 % 128;
            int i12 = 0;
            if (i11 % 2 != 0) {
                int i13 = 31 / 0;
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
            char[] cArr = (char[]) charArray;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr2 = new char[i3];
            mVar.d = 0;
            while (true) {
                int i14 = mVar.d;
                if (i14 >= i3) {
                    break;
                }
                char c = cArr[i14];
                mVar.e = c;
                char c2 = (char) (i4 + c);
                cArr2[i14] = c2;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(e);
                    objArr2[i12] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int deadChar = KeyEvent.getDeadChar(i12, i12) + 1274;
                        int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 19;
                        char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        i10 = 224540892;
                        byte b = (byte) i12;
                        byte b2 = b;
                        String str$$c = $$c(b, b2, (byte) (b2 + 1));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, fadingEdgeLength, maxKeyCode, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i10 = 224540892;
                    }
                    cArr2[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i12] = mVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                    if (objE2 == null) {
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1161;
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                        int i15 = i12;
                        char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i15, i15) + 4786);
                        byte b3 = (byte) i15;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, scrollDefaultDelay, capsMode, -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i12 = 0;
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
                $11 = ($10 + 57) % 128;
                mVar.c = i2;
                char[] cArr3 = new char[i3];
                i5 = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i3);
                int i16 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i3 - i16, i16);
                int i17 = mVar.c;
                System.arraycopy(cArr3, i17, cArr2, 0, i3 - i17);
                $11 = ($10 + 69) % 128;
            } else {
                i5 = 0;
            }
            if (z) {
                char[] cArr4 = new char[i3];
                mVar.d = i5;
                while (true) {
                    int i18 = mVar.d;
                    if (i18 >= i3) {
                        break;
                    }
                    cArr4[i18] = cArr2[(i3 - i18) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - Color.green(0), 19 - (Process.myTid() >> 22), (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 4786), -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        static void init$0() {
            $$a = new byte[]{123, 88, -28, 122};
            $$b = 209;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            b bVar = i.this.new b(continuation);
            a = (i + 49) % 128;
            return bVar;
        }

        public final /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
            i = (a + 65) % 128;
            Object objA = a((p0) obj, (Continuation) obj2);
            i = (a + 13) % 128;
            return objA;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0101  */
        /* JADX WARN: Code duplicated, block: B:27:0x010d  */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            i iVar;
            com.assaabloy.mobilekeys.api.analytics.e eVar;
            i = (a + 5) % 128;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            com.assaabloy.mobilekeys.api.analytics.e eVar2 = null;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (i.i(i.this) == Region.CN) {
                    i = (a + 61) % 128;
                    Object[] objArr = {i.this};
                    com.assaabloy.mobilekeys.api.analytics.e eVar3 = (com.assaabloy.mobilekeys.api.analytics.e) i.b(new Random().nextInt(), objArr, (int) Runtime.getRuntime().freeMemory(), 1241017655, Process.myUid(), -1241017655, (int) Runtime.getRuntime().freeMemory());
                    if (eVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    } else {
                        eVar2 = eVar3;
                    }
                    final i iVar2 = i.this;
                    eVar2.e(new Function0<Unit>() { // from class: com.assaabloy.mobilekeys.api.internal.statistics.i.b.1
                        {
                            super(0);
                        }

                        public final /* synthetic */ Object invoke() throws Throwable {
                            Object[] objArr2 = {iVar2};
                            i.b((int) Thread.currentThread().getId(), objArr2, new Random().nextInt(1279747364), 1144040465, (int) SystemClock.uptimeMillis(), -1144040459, (int) Process.getStartUptimeMillis());
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    if (i.a(i.this) == null || i.b(i.a(i.this))) {
                        i iVar3 = i.this;
                        this.d = iVar3;
                        this.c = 1;
                        Object objC = iVar3.c((Continuation<? super AuthorizationResponse>) this);
                        if (objC == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iVar = iVar3;
                        obj = objC;
                    }
                    Object[] objArr2 = {i.this};
                    eVar = (com.assaabloy.mobilekeys.api.analytics.e) i.b(new Random().nextInt(), objArr2, (int) Runtime.getRuntime().freeMemory(), 1241017655, Process.myUid(), -1241017655, (int) Runtime.getRuntime().freeMemory());
                    if (eVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                        i = (a + 97) % 128;
                    } else {
                        eVar2 = eVar;
                    }
                    final i iVar4 = i.this;
                    eVar2.d(new Function0<Unit>() { // from class: com.assaabloy.mobilekeys.api.internal.statistics.i.b.5
                        {
                            super(0);
                        }

                        public final /* synthetic */ Object invoke() throws Throwable {
                            Object[] objArr3 = {iVar4};
                            i.b((int) Thread.currentThread().getId(), objArr3, new Random().nextInt(1279747364), 1144040465, (int) SystemClock.uptimeMillis(), -1144040459, (int) Process.getStartUptimeMillis());
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                Object[] objArr3 = new Object[1];
                f(Color.blue(0) + 8, true, "ￄ\u0013\u0018ￄ\u0010\u0010\u0005\u0007\t\u0012\r\u0018\u0019\u0013\u0016\u0013\u0007ￄ\f\u0018\r\u001bￄￋ\t\u000f\u0013\u001a\u0012\rￋￄ\t\u0016\u0013\n\t\u0006ￄￋ\t\u0011\u0019\u0017\t\u0016ￋ", 46 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 264, objArr3);
                throw new IllegalStateException(((String) objArr3[0]).intern());
            }
            iVar = (i) this.d;
            ResultKt.throwOnFailure(obj);
            i.b(iVar, (AuthorizationResponse) obj);
            Object[] objArr4 = {i.this};
            eVar = (com.assaabloy.mobilekeys.api.analytics.e) i.b(new Random().nextInt(), objArr4, (int) Runtime.getRuntime().freeMemory(), 1241017655, Process.myUid(), -1241017655, (int) Runtime.getRuntime().freeMemory());
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                i = (a + 97) % 128;
            } else {
                eVar2 = eVar;
            }
            final i iVar5 = i.this;
            eVar2.d(new Function0<Unit>() { // from class: com.assaabloy.mobilekeys.api.internal.statistics.i.b.5
                {
                    super(0);
                }

                public final /* synthetic */ Object invoke() throws Throwable {
                    Object[] objArr5 = {iVar5};
                    i.b((int) Thread.currentThread().getId(), objArr5, new Random().nextInt(1279747364), 1144040465, (int) SystemClock.uptimeMillis(), -1144040459, (int) Process.getStartUptimeMillis());
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
    }

    static final class c implements com.assaabloy.mobilekeys.api.analytics.a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char[] b;
        private static int d;
        private static char e;

        public static final class b extends ContinuationImpl {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10;
            private static int $11;
            private static int f;
            private static char g;
            private static char h;
            private static char i;
            private static char j;
            private static int n;
            Object a;
            /* synthetic */ Object c;
            int d;
            Object e;

            /* JADX WARN: Code duplicated, block: B:10:0x0027  */
            /* JADX WARN: Code duplicated, block: B:8:0x0021  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            private static java.lang.String $$e(int r7, int r8, byte r9) {
                /*
                    int r9 = r9 * 2
                    int r9 = 114 - r9
                    int r8 = r8 * 4
                    int r8 = r8 + 1
                    int r7 = r7 * 3
                    int r7 = 3 - r7
                    byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.c.b.$$c
                    byte[] r1 = new byte[r8]
                    r2 = 0
                    if (r0 != 0) goto L17
                    r9 = r7
                    r3 = r8
                    r4 = r2
                    goto L2c
                L17:
                    r3 = r2
                L18:
                    int r4 = r3 + 1
                    byte r5 = (byte) r9
                    r1[r3] = r5
                    int r7 = r7 + 1
                    if (r4 != r8) goto L27
                    java.lang.String r7 = new java.lang.String
                    r7.<init>(r1, r2)
                    return r7
                L27:
                    r3 = r0[r7]
                    r6 = r9
                    r9 = r7
                    r7 = r6
                L2c:
                    int r3 = -r3
                    int r7 = r7 + r3
                    r3 = r9
                    r9 = r7
                    r7 = r3
                    r3 = r4
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.c.b.$$e(int, int, byte):java.lang.String");
            }

            static {
                init$1();
                $10 = 0;
                $11 = 1;
                init$0();
                f = 0;
                n = 1;
                i = (char) 10069;
                g = (char) 51594;
                h = (char) 36573;
                j = (char) 44041;
            }

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            /* JADX WARN: Code duplicated, block: B:48:0x039a  */
            /* JADX WARN: Code duplicated, block: B:50:0x03a4 A[Catch: Exception -> 0x03a2, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x03a2, blocks: (B:46:0x0378, B:50:0x03a4, B:52:0x03cd, B:54:0x03d5, B:55:0x03db, B:51:0x03ae), top: B:98:0x0378, inners: #2 }] */
            /* JADX WARN: Code duplicated, block: B:59:0x0403  */
            /* JADX WARN: Code duplicated, block: B:61:0x040d A[Catch: Exception -> 0x040b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x040b, blocks: (B:57:0x03de, B:61:0x040d, B:63:0x0434, B:65:0x043c, B:66:0x0442, B:62:0x0417), top: B:90:0x03de, inners: #6 }] */
            /* JADX WARN: Code duplicated, block: B:68:0x0445  */
            /* JADX WARN: Code duplicated, block: B:70:0x0451 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:71:0x0453  */
            /* JADX WARN: Code duplicated, block: B:74:0x04b4  */
            /* JADX WARN: Code duplicated, block: B:90:0x03de A[EXC_TOP_SPLITTER, SYNTHETIC] */
            public static Object[] e(int i2, int i3) throws Throwable {
                Object[] objArr;
                Object[] objArr2;
                String str;
                boolean zEquals;
                boolean zEquals2;
                int i4;
                File file;
                FileReader fileReader;
                BufferedReader bufferedReader;
                File file2;
                FileReader fileReader2;
                BufferedReader bufferedReader2;
                n = (f + 71) % 128;
                try {
                    Object[] objArr3 = new Object[1];
                    k("덾맕ㄾ봀鷍ޚ馷軐씗꠴ⲭ\ue672\ue6fc\uebaf㮾愥ꝟ䯮ᜄ㖝", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19, objArr3);
                    String strIntern = ((String) objArr3[0]).intern();
                    Object[] objArr4 = new Object[1];
                    k("췍짭ℿ穥砚⑰ᜀ༥Ꮔ俧ㄾ봀鷍ޚ馷軐씗꠴", 18 - View.resolveSize(0, 0), objArr4);
                    String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                    int i5 = 0;
                    while (true) {
                        if (i5 >= 2) {
                            objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                            int iUptimeMillis = (int) SystemClock.uptimeMillis();
                            int i10 = (~((-429152879) | iUptimeMillis)) | 293603366;
                            int i11 = i3 + 559098084 + (i10 * 992) + ((i10 | (~((~iUptimeMillis) | 434110078))) * (-496)) + ((iUptimeMillis | 298560566) * 496);
                            int i12 = (i11 << 13) ^ i11;
                            int i13 = i12 ^ (i12 >>> 17);
                            ((int[]) objArr[3])[0] = i13 ^ (i13 << 5);
                            break;
                        }
                        f = (n + 87) % 128;
                        String str2 = strArr[i5];
                        Object[] objArr5 = new Object[1];
                        k("쎑꺠퉨軐荊\uf8af\ude5e閟\uf4f4├㈰茾ꈧ쁭鸸\uf1fa", 16 - (Process.myPid() >> 22), objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                            int i14 = ~iMaxMemory;
                            int i15 = i3 + 922895945 + (((~((-914162608) | i14)) | (~(186449162 | iMaxMemory))) * 217) + (((~(iMaxMemory | (-914162608))) | 878772901) * 217) + (((~(186449162 | i14)) | 914162607) * 217) + 16;
                            int i16 = (i15 << 13) ^ i15;
                            int i17 = i16 ^ (i16 >>> 17);
                            ((int[]) objArr[3])[0] = i17 ^ (i17 << 5);
                            break;
                        }
                        i5++;
                    }
                } catch (Exception unused) {
                    objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 2}, null, new int[]{i ^ (i << 5)}};
                    int i18 = ~i2;
                    int i19 = i3 + 283809747 + (((~((-16282654) | i18)) | (~(i2 | 711430791))) * 333) + (((~(i18 | 711430791)) | (~((-16282654) | i2))) * 333) + 16;
                    int i20 = (i19 << 13) ^ i19;
                    int i21 = i20 ^ (i20 >>> 17);
                }
                if (i2 != ((int[]) objArr[1])[0]) {
                    return objArr;
                }
                try {
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                    if (objE == null) {
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1916;
                        int scrollBarFadeDuration = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        char keyRepeatDelay = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 51163);
                        byte b = (byte) 0;
                        byte b2 = (byte) (b - 1);
                        Object[] objArr6 = new Object[1];
                        l(b, b2, (byte) (b2 + 1), objArr6);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, scrollBarFadeDuration, keyRepeatDelay, -895790441, false, (String) objArr6[0], new Class[0]);
                    }
                    long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                    long j2 = -1627441780;
                    long j3 = 306;
                    long j4 = ((long) 610) + (j3 * j2) + (j3 * jLongValue);
                    long j5 = 305;
                    long j10 = -1;
                    long j11 = i2;
                    long j12 = j4 + ((((j2 | jLongValue) ^ j10) | ((j2 | j11) ^ j10)) * j5) + (j5 * ((jLongValue ^ j10) | (((j11 ^ j10) | j2) ^ j10))) + ((long) 1976640603);
                    int i22 = (int) (j12 >> 32);
                    int iNextInt = new Random().nextInt();
                    int i23 = ~iNextInt;
                    if (((i22 & ((-1362861366) + (((~(i23 | 706339474)) | (~((-730886937) | i23)) | 25170184) * 464) + (((-705716753) | iNextInt) * (-464)) + (((~(iNextInt | 706339474)) | 25170184) * 464))) | (((int) j12) & ((-960285455) + (((~((-884570198) | i2)) | 552656212) * (-668)) + (((-884570198) | (~(552656212 | i2))) * 1336) + (((-336142338) | i2) * 668)))) == 1) {
                        objArr2 = new Object[]{new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i ^ (i << 5)}};
                        int i24 = i3 + 107695804 + (((~((-415631106) | i2)) | (-312082340)) * (-948)) + ((~((-276825858) | (~i2))) * (-948)) + 1556610140;
                        int i25 = (i24 << 13) ^ i24;
                        int i26 = i25 ^ (i25 >>> 17);
                    } else {
                        objArr2 = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                        int i27 = ~i2;
                        int i28 = i3 + (-539897872) + ((i2 | 538411024) * 988) + (((~(632791733 | i27)) | 541002) * (-1976)) + ((538411024 | (~((-94921712) | i2)) | (~(i27 | 94921711))) * 988);
                        int i29 = (i28 << 13) ^ i28;
                        int i30 = i29 ^ (i29 >>> 17);
                    }
                    if (i2 != ((int[]) objArr2[1])[0]) {
                        return objArr2;
                    }
                    try {
                        Object[] objArr7 = new Object[1];
                        k("瓦写䙞币氩돛씗꠴댞崚ꪫ墺碙珆鷍ޚ첚堁놔\uedd0\uf02a䘇砚⑰첚堁䴋爐穔ヸ쳌隵\udec8㺇놔\uedd0\uf02a䘇씗꠴", 40 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr7);
                        File file3 = new File(((String) objArr7[0]).intern());
                        try {
                            if (file3.canRead()) {
                                FileReader fileReader3 = new FileReader(file3);
                                BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                                try {
                                    String line = bufferedReader3.readLine();
                                    Object[] objArr8 = new Object[1];
                                    k("㾼㟵僖ꂒ", View.resolveSizeAndState(0, 0, 0) + 3, objArr8);
                                    if (line.equals(((String) objArr8[0]).intern())) {
                                        fileReader3.close();
                                        bufferedReader3.close();
                                    } else {
                                        f = (n + 29) % 128;
                                        fileReader3.close();
                                        bufferedReader3.close();
                                        str = line;
                                    }
                                    Object[] objArr9 = new Object[1];
                                    k("冴臘萢吶\u19ceᲥ◀䓝劥빭낍ꌷ颸ᫎ፯捻飠륤놔\uedd0\uf02a䘇背좡쳌隵뜱䷱≮⦯ᜄ㖝", Drawable.resolveOpacity(0, 0) + 31, objArr9);
                                    file2 = new File(((String) objArr9[0]).intern());
                                    if (file2.canRead()) {
                                        fileReader2 = new FileReader(file2);
                                        bufferedReader2 = new BufferedReader(fileReader2);
                                        try {
                                            String line2 = bufferedReader2.readLine();
                                            Object[] objArr10 = new Object[1];
                                            k("\ueca1球", 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr10);
                                            zEquals = line2.equals(((String) objArr10[0]).intern());
                                            fileReader2.close();
                                            bufferedReader2.close();
                                        } catch (Throwable th2) {
                                            fileReader2.close();
                                            bufferedReader2.close();
                                            throw th2;
                                        }
                                    } else {
                                        n = (f + 59) % 128;
                                        zEquals = false;
                                    }
                                    if (zEquals) {
                                        try {
                                            Object[] objArr11 = new Object[1];
                                            k("瓦写䙞币氩돛씗꠴댞崚ꪫ墺碙珆鷍ޚ첚堁놔\uedd0\uf02a䘇砚⑰첚堁놔\uedd0\uf02a䘇砚⑰癯ܚ\ue37c躷", 36 - ExpandableListView.getPackedPositionType(0L), objArr11);
                                            file = new File(((String) objArr11[0]).intern());
                                            if (file.canRead()) {
                                                fileReader = new FileReader(file);
                                                bufferedReader = new BufferedReader(fileReader);
                                                try {
                                                    String line3 = bufferedReader.readLine();
                                                    Object[] objArr12 = new Object[1];
                                                    k("\ueca1球", 1 - View.MeasureSpec.getSize(0), objArr12);
                                                    zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                    fileReader.close();
                                                    bufferedReader.close();
                                                } catch (Throwable th3) {
                                                    fileReader.close();
                                                    bufferedReader.close();
                                                    throw th3;
                                                }
                                            } else {
                                                n = (f + 27) % 128;
                                                zEquals2 = false;
                                            }
                                        } catch (Exception unused2) {
                                        }
                                        if (zEquals2) {
                                            i4 = n + 35;
                                            f = i4 % 128;
                                            if (i4 % 2 == 0) {
                                                throw null;
                                            }
                                            if (str != null) {
                                                Object[] objArr13 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                                                int iMyTid = Process.myTid();
                                                int i31 = ~iMyTid;
                                                int i32 = i3 + (-1389482180) + (((~(361688832 | i31)) | 5312676) * (-108)) + (((~(i31 | 366024612)) | (~((-366024613) | iMyTid)) | 976896) * 54) + ((iMyTid | 976896) * 54) + 16;
                                                int i33 = i32 ^ (i32 << 13);
                                                int i34 = i33 ^ (i33 >>> 17);
                                                ((int[]) objArr13[3])[0] = i34 ^ (i34 << 5);
                                                return objArr13;
                                            }
                                        }
                                    }
                                    Object[] objArr14 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                                    int i35 = ~i2;
                                    int i36 = i3 + (-1638222140) + ((1064703871 | i35) * 184) + (((~(i35 | 896931615)) | 1063257957) * 184);
                                    int i37 = i36 ^ (i36 << 13);
                                    int i38 = i37 ^ (i37 >>> 17);
                                    return objArr14;
                                } catch (Throwable th4) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    throw th4;
                                }
                            }
                            int i39 = f + 29;
                            n = i39 % 128;
                            if (i39 % 2 == 0) {
                                throw null;
                            }
                            Object[] objArr15 = new Object[1];
                            k("冴臘萢吶\u19ceᲥ◀䓝劥빭낍ꌷ颸ᫎ፯捻飠륤놔\uedd0\uf02a䘇背좡쳌隵뜱䷱≮⦯ᜄ㖝", Drawable.resolveOpacity(0, 0) + 31, objArr15);
                            file2 = new File(((String) objArr15[0]).intern());
                            if (file2.canRead()) {
                                n = (f + 59) % 128;
                                zEquals = false;
                            } else {
                                fileReader2 = new FileReader(file2);
                                bufferedReader2 = new BufferedReader(fileReader2);
                                String line4 = bufferedReader2.readLine();
                                Object[] objArr16 = new Object[1];
                                k("\ueca1球", 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr16);
                                zEquals = line4.equals(((String) objArr16[0]).intern());
                                fileReader2.close();
                                bufferedReader2.close();
                            }
                        } catch (Exception unused3) {
                            zEquals = false;
                        }
                    } catch (Exception unused4) {
                    }
                    str = null;
                    if (zEquals) {
                        Object[] objArr17 = new Object[1];
                        k("瓦写䙞币氩돛씗꠴댞崚ꪫ墺碙珆鷍ޚ첚堁놔\uedd0\uf02a䘇砚⑰첚堁놔\uedd0\uf02a䘇砚⑰癯ܚ\ue37c躷", 36 - ExpandableListView.getPackedPositionType(0L), objArr17);
                        file = new File(((String) objArr17[0]).intern());
                        if (file.canRead()) {
                            n = (f + 27) % 128;
                            zEquals2 = false;
                        } else {
                            fileReader = new FileReader(file);
                            bufferedReader = new BufferedReader(fileReader);
                            String line5 = bufferedReader.readLine();
                            Object[] objArr18 = new Object[1];
                            k("\ueca1球", 1 - View.MeasureSpec.getSize(0), objArr18);
                            zEquals2 = line5.equals(((String) objArr18[0]).intern());
                            fileReader.close();
                            bufferedReader.close();
                        }
                        if (zEquals2) {
                            i4 = n + 35;
                            f = i4 % 128;
                            if (i4 % 2 == 0) {
                                throw null;
                            }
                            if (str != null) {
                                Object[] objArr19 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                                int iMyTid2 = Process.myTid();
                                int i310 = ~iMyTid2;
                                int i311 = i3 + (-1389482180) + (((~(361688832 | i310)) | 5312676) * (-108)) + (((~(i310 | 366024612)) | (~((-366024613) | iMyTid2)) | 976896) * 54) + ((iMyTid2 | 976896) * 54) + 16;
                                int i312 = i311 ^ (i311 << 13);
                                int i313 = i312 ^ (i312 >>> 17);
                                ((int[]) objArr19[3])[0] = i313 ^ (i313 << 5);
                                return objArr19;
                            }
                        }
                    }
                    Object[] objArr110 = {new int[]{i2}, new int[]{i2}, null, new int[]{i38 ^ (i38 << 5)}};
                    int i314 = ~i2;
                    int i315 = i3 + (-1638222140) + ((1064703871 | i314) * 184) + (((~(i314 | 896931615)) | 1063257957) * 184);
                    int i316 = i315 ^ (i315 << 13);
                    int i317 = i316 ^ (i316 >>> 17);
                    return objArr110;
                } catch (Throwable th5) {
                    Throwable cause = th5.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th5;
                }
            }

            static void init$0() {
                $$a = new byte[]{29, -127, -46, 6};
                $$b = 234;
            }

            static void init$1() {
                $$c = new byte[]{44, -27, 107, SeosApduFactory.INS_CORE_ADMINISTRATION};
                $$d = 118;
            }

            private static void k(String str, int i2, Object[] objArr) throws Throwable {
                char[] charArray;
                int i3 = ($10 + 79) % 128;
                $11 = i3;
                if (str != null) {
                    $10 = (i3 + 91) % 128;
                    charArray = str.toCharArray();
                } else {
                    charArray = str;
                }
                char[] cArr = charArray;
                com.e.b.k kVar = new com.e.b.k();
                char[] cArr2 = new char[cArr.length];
                int i4 = 0;
                kVar.c = 0;
                int i5 = 2;
                char[] cArr3 = new char[2];
                while (true) {
                    int i10 = kVar.c;
                    if (i10 >= cArr.length) {
                        String str2 = new String(cArr2, 0, i2);
                        $10 = ($11 + 45) % 128;
                        objArr[0] = str2;
                        return;
                    }
                    $10 = ($11 + 41) % 128;
                    cArr3[i4] = cArr[i10];
                    char c = 1;
                    cArr3[1] = cArr[i10 + 1];
                    int i11 = 58224;
                    int i12 = i4;
                    while (i12 < 16) {
                        char c2 = cArr3[c];
                        char c3 = cArr3[i4];
                        char c4 = c;
                        int i13 = (c3 + i11) ^ ((c3 << 4) + ((char) (((long) h) ^ (-6802317001536085062L))));
                        int i14 = c3 >>> 5;
                        try {
                            Object[] objArr2 = new Object[4];
                            objArr2[3] = Integer.valueOf(j);
                            objArr2[i5] = Integer.valueOf(i14);
                            objArr2[c4] = Integer.valueOf(i13);
                            objArr2[i4] = Integer.valueOf(c2);
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                            Class cls = Integer.TYPE;
                            if (objE == null) {
                                byte b = (byte) i4;
                                byte b2 = b;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - ((Process.getThreadPriority(i4) + 20) >> 6), 19 - Color.argb(i4, i4, i4, i4), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 36921), -1173732311, false, $$e(b, b2, b2), new Class[]{cls, cls, cls, cls});
                            }
                            char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                            cArr3[c4] = cCharValue;
                            char c5 = cArr3[i4];
                            int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) i) ^ (-6802317001536085062L))));
                            int i16 = cCharValue >>> 5;
                            Object[] objArr3 = new Object[4];
                            objArr3[3] = Integer.valueOf(g);
                            objArr3[i5] = Integer.valueOf(i16);
                            objArr3[c4] = Integer.valueOf(i15);
                            objArr3[i4] = Integer.valueOf(c5);
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                            if (objE2 == null) {
                                byte b3 = (byte) i4;
                                byte b4 = b3;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2000 - ((byte) KeyEvent.getModifierMetaStateMask()), 19 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 36921), -1173732311, false, $$e(b3, b4, b4), new Class[]{cls, cls, cls, cls});
                            }
                            cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                            i11 -= 40503;
                            i12++;
                            c = c4;
                            i5 = i5;
                            i4 = 0;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    }
                    int i17 = i5;
                    char c10 = c;
                    int i18 = kVar.c;
                    cArr2[i18] = cArr3[0];
                    cArr2[i18 + 1] = cArr3[c10];
                    Object[] objArr4 = new Object[i17];
                    objArr4[c10] = kVar;
                    objArr4[0] = kVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 873, Gravity.getAbsoluteGravity(0, 0) + 16, (char) (52121 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    i5 = i17;
                    i4 = 0;
                }
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0028  */
            /* JADX WARN: Code duplicated, block: B:8:0x0020  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            private static void l(short r5, short r6, short r7, java.lang.Object[] r8) {
                /*
                    int r7 = r7 * 2
                    int r0 = 1 - r7
                    int r5 = r5 * 4
                    int r5 = r5 + 99
                    int r6 = r6 + 4
                    byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.i.c.b.$$a
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    int r7 = 0 - r7
                    if (r1 != 0) goto L16
                    r3 = r7
                    r4 = r2
                    goto L2a
                L16:
                    r3 = r2
                L17:
                    byte r4 = (byte) r5
                    r0[r3] = r4
                    int r6 = r6 + 1
                    int r4 = r3 + 1
                    if (r3 != r7) goto L28
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r0, r2)
                    r8[r2] = r5
                    return
                L28:
                    r3 = r1[r6]
                L2a:
                    int r5 = r5 + r3
                    r3 = r4
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.c.b.l(short, short, short, java.lang.Object[]):void");
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                int i2 = n + 85;
                f = i2 % 128;
                int i3 = i2 % 2;
                this.c = obj;
                this.d |= Integer.MIN_VALUE;
                c cVar = c.this;
                if (i3 == 0) {
                    return cVar.e(this);
                }
                cVar.e(this);
                throw null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, byte r7, short r8) {
            /*
                int r6 = r6 * 2
                int r0 = r6 + 1
                int r7 = r7 + 69
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.i.c.$$c
                int r8 = r8 * 3
                int r8 = 3 - r8
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r3 = r1
                r4 = r2
                r1 = r8
                goto L2c
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r6) goto L21
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L21:
                int r8 = r8 + 1
                int r3 = r3 + 1
                r4 = r1[r8]
                r5 = r1
                r1 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2c:
                int r8 = -r8
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.c.$$e(int, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            a = 1;
            b = new char[]{62944, 62965, 62970, 62975, 62900, 62968, 62899, 62966, 62946, 62963, 62974, 62962, 62969, 62950, 62972, 62971, 62964, 62949, 62947, 62961, 62973, 62960, 62948, 62951, 62945};
            e = (char) 49164;
        }

        c() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002c  */
        /* JADX WARN: Code duplicated, block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(int r5, int r6, short r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 * 2
                int r0 = r5 + 54
                int r7 = r7 * 4
                int r7 = 3 - r7
                int r6 = r6 * 2
                int r6 = 99 - r6
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.i.c.$$a
                byte[] r0 = new byte[r0]
                int r5 = r5 + 53
                r2 = 0
                if (r1 != 0) goto L19
                r3 = r5
                r6 = r7
                r4 = r2
                goto L30
            L19:
                r3 = r7
                r7 = r6
                r6 = r3
                r3 = r2
            L1d:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L2c
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L2c:
                int r6 = r6 + 1
                r3 = r1[r6]
            L30:
                int r3 = -r3
                int r7 = r7 + r3
                int r7 = r7 + (-3)
                r3 = r4
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.c.f(int, int, short, java.lang.Object[]):void");
        }

        private static void g(byte b2, int i, String str, Object[] objArr) throws Throwable {
            int i2;
            char c;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr = b;
            Class cls = Integer.TYPE;
            int i3 = -725354824;
            long j = 0;
            if (cArr != null) {
                int i4 = $11;
                $10 = (i4 + 67) % 128;
                int length = cArr.length;
                char[] cArr2 = new char[length];
                $10 = (i4 + 49) % 128;
                int i5 = 0;
                while (i5 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                        if (objE == null) {
                            byte b3 = (byte) 0;
                            byte b4 = (byte) (b3 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2119 - (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21, (char) (15338 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 1923600289, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                        }
                        cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i5++;
                        i3 = i3;
                        j = j;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            }
            int i10 = i3;
            long j2 = j;
            Object[] objArr3 = {Integer.valueOf(e)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
            char c2 = '\b';
            if (objE2 == null) {
                byte b5 = (byte) 0;
                byte b10 = (byte) (b5 + 1);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTouchSlop() >> 8) + 2118, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20, (char) ((SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)) + 15337), 1923600289, false, $$e(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr3[i2] = (char) (charArray[i2] - b2);
            } else {
                i2 = i;
            }
            char c3 = 1;
            if (i2 > 1) {
                fVar.a = 0;
                while (true) {
                    int i11 = fVar.a;
                    if (i11 >= i2) {
                        break;
                    }
                    int i12 = ($11 + 105) % 128;
                    $10 = i12;
                    char c4 = charArray[i11];
                    fVar.c = c4;
                    char c5 = charArray[i11 + 1];
                    fVar.d = c5;
                    if (c4 == c5) {
                        int i13 = i12 + 109;
                        c = c2;
                        $11 = i13 % 128;
                        if (i13 % 2 == 0) {
                            cArr3[i11] = (char) (c4 + b2);
                            cArr3[i11 >> 1] = (char) (c5 + b2);
                        } else {
                            cArr3[i11] = (char) (c4 - b2);
                            cArr3[i11 + 1] = (char) (c5 - b2);
                        }
                        c3 = c3;
                    } else {
                        c = c2;
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[9] = fVar;
                        objArr4[c] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[2] = Integer.valueOf(cCharValue);
                        objArr4[c3] = fVar;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int iRgb = (-16774830) - Color.rgb(0, 0, 0);
                            int i14 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 17;
                            char c10 = (char) ((Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)) + 4678);
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, i14, c10, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i15 = fVar.j;
                        if (iIntValue == i15) {
                            $11 = ($10 + 17) % 128;
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[c] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[2] = Integer.valueOf(cCharValue);
                            objArr5[c3] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int size = View.MeasureSpec.getSize(0) + 1199;
                                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(j2) + 18;
                                char c11 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                                byte b11 = (byte) 0;
                                byte b12 = b11;
                                String str$$e = $$e(b11, b12, b12);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(size, packedPositionGroup, c11, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i16 = (fVar.e * cCharValue) + fVar.j;
                            int i17 = fVar.a;
                            cArr3[i17] = cArr[iIntValue2];
                            cArr3[i17 + 1] = cArr[i16];
                        } else {
                            int i18 = fVar.b;
                            int i19 = fVar.e;
                            if (i18 == i19) {
                                int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i20;
                                int i21 = ((i15 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i19 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr3[i23] = cArr[(i18 * cCharValue) + i20];
                                cArr3[i23 + 1] = cArr[i22];
                                $10 = ($11 + 25) % 128;
                            } else {
                                int i24 = (i18 * cCharValue) + i15;
                                int i25 = (i19 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr3[i26] = cArr[i24];
                                cArr3[i26 + 1] = cArr[i25];
                            }
                        }
                    }
                    fVar.a += 2;
                    c2 = c;
                    c3 = c3;
                }
            }
            for (int i27 = 0; i27 < i; i27++) {
                cArr3[i27] = (char) (cArr3[i27] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{57, -58, 124, 45, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, -62, -8, -9, 12, -16, 1, 10, -14, 59, -72, -4, 16, -22, 8, -13, -4, 8, 3, SeosApduFactory.INS_REMOVE, 66, -62, 66, -66, 60, -65};
            $$b = 60;
        }

        static void init$1() {
            $$c = new byte[]{41, 93, 5, -111};
            $$d = 112;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002e  */
        @Override // com.assaabloy.mobilekeys.api.analytics.a
        @Nullable
        public final Object e(@NotNull Continuation<? super AuthorizationResponse> continuation) throws Throwable {
            b bVar;
            c cVar;
            i iVar;
            byte b2 = (byte) ($$a[37] - 1);
            byte b3 = b2;
            Object[] objArr = new Object[1];
            f(b2, b3, b3, objArr);
            if (Class.forName((String) objArr[0]).isInstance(continuation)) {
                bVar = (b) continuation;
                int i = bVar.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.d = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            } else {
                bVar = new b(continuation);
            }
            Object obj = bVar.c;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bVar.d;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (((com.assaabloy.mobilekeys.api.internal.b.a) i.b((int) Process.getStartUptimeMillis(), new Object[]{i.this}, Thread.activeCount(), -1110170906, new Random().nextInt(), 1110170907, Thread.currentThread().getPriority())).s() == Region.CN || i.c(i.this) == d.e.a) {
                    return null;
                }
                if (i.a(i.this) != null && !i.b(i.a(i.this))) {
                    return i.a(i.this);
                }
                i iVar2 = i.this;
                bVar.e = this;
                bVar.a = iVar2;
                bVar.d = 1;
                Object objC = iVar2.c((Continuation<? super AuthorizationResponse>) bVar);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cVar = this;
                iVar = iVar2;
                obj = objC;
            } else {
                if (i2 != 1) {
                    Object[] objArr2 = new Object[1];
                    g((byte) (Drawable.resolveOpacity(0, 0) + 99), (ViewConfiguration.getTouchSlop() >> 8) + 47, "\u0001\u0010㙙㙙\b\u0015\u000b\t\t\u0004\u0005\u0002\u000e\u000b\t\u0002\t\u0010\u0006\u0002\u0013\u0004\b\u0007\u0000\u0003\u0016\u000f\n\t\t\u0002\u0007\u0015\u0003\u0016\u0010\u0005\u0018\u000b\u0004\u0013\u0012\u0003\u0000\u0016㙢", objArr2);
                    throw new IllegalStateException(((String) objArr2[0]).intern());
                }
                iVar = (i) bVar.a;
                cVar = (c) bVar.e;
                ResultKt.throwOnFailure(obj);
                a = (d + 9) % 128;
            }
            i.b(iVar, (AuthorizationResponse) obj);
            AuthorizationResponse authorizationResponseA = i.a(i.this);
            a = (d + 65) % 128;
            return authorizationResponseA;
        }
    }

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static long c;
        private static char d;
        private static char e;
        private static int f;
        private static int h;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class e {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static int $10;
            private static int $11;
            public static final e a;

            @NotNull
            public static final C0106d d;
            private static e f;
            private static e h;
            private static e i;
            private static e j;
            private static int k;
            private static final /* synthetic */ e[] l;
            private static e m;
            private static int n;
            private static int o;
            private static byte[] p;
            private static int q;
            private static short[] r;
            private static int s;
            private static int t;
            private static int v;
            private static int w;

            @NotNull
            private final String b;

            @NotNull
            private final String c;

            @NotNull
            private final String e;

            @NotNull
            private final Region g;

            /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.statistics.i$d$e$d, reason: collision with other inner class name */
            public static final class C0106d {
                private static final byte[] $$a = null;
                private static final int $$b = 0;
                private static int $10;
                private static int $11;
                private static int[] a;
                private static int c;
                private static int e;

                /* JADX WARN: Code duplicated, block: B:10:0x0023  */
                /* JADX WARN: Code duplicated, block: B:8:0x001d  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002d). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                private static java.lang.String $$c(short r6, byte r7, short r8) {
                    /*
                        int r6 = 68 - r6
                        int r7 = r7 * 3
                        int r0 = r7 + 1
                        byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.C0106d.$$a
                        int r8 = r8 * 2
                        int r8 = 3 - r8
                        byte[] r0 = new byte[r0]
                        r2 = 0
                        if (r1 != 0) goto L15
                        r3 = r1
                        r4 = r2
                        r1 = r8
                        goto L2d
                    L15:
                        r3 = r2
                    L16:
                        byte r4 = (byte) r6
                        r0[r3] = r4
                        int r8 = r8 + 1
                        if (r3 != r7) goto L23
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r0, r2)
                        return r6
                    L23:
                        int r3 = r3 + 1
                        r4 = r1[r8]
                        r5 = r8
                        r8 = r6
                        r6 = r4
                        r4 = r3
                        r3 = r1
                        r1 = r5
                    L2d:
                        int r6 = r6 + r8
                        r8 = r1
                        r1 = r3
                        r3 = r4
                        goto L16
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.C0106d.$$c(short, byte, short):java.lang.String");
                }

                static {
                    init$0();
                    $10 = 0;
                    $11 = 1;
                    c = 0;
                    e = 1;
                    a = new int[]{993502230, 98401313, -1593441627, -33685364, 793719358, -1821636381, -1684464757, 734600574, 268521568, 2138281398, 1336635159, 1593120276, -1384136654, 944564474, -1419127806, 902282932, 1267736631, -949386210};
                }

                private C0106d() {
                }

                @NotNull
                public static e a(@NotNull String str, @Nullable Region region) throws Throwable {
                    e = (c + 3) % 128;
                    Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
                    try {
                        for (e eVar : e.values()) {
                            if (Intrinsics.areEqual(eVar.a(), str) && eVar.b() == region) {
                                e = (c + 107) % 128;
                                return eVar;
                            }
                            e = (c + 115) % 128;
                        }
                        Object[] objArr = new Object[1];
                        b(new int[]{-1891721229, 1745626467, 430861293, -2081597330, -275780533, 211811579, -851082764, 578526515, -2080403836, -80930000, -765860852, 662432251, 1317692596, -957020637, -1555955314, -1367893016, -300722267, 1956901917, 417938216, 691759921, 2064525965, 106589044, -1936715470, -1380403800, 2132860708, 419181543}, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 49, objArr);
                        throw new NoSuchElementException(((String) objArr[0]).intern());
                    } catch (NoSuchElementException unused) {
                        return i.c();
                    }
                }

                private static void b(int[] iArr, int i, Object[] objArr) throws Throwable {
                    int i2;
                    com.e.b.n nVar = new com.e.b.n();
                    char[] cArr = new char[4];
                    int i3 = 2;
                    char[] cArr2 = new char[iArr.length * 2];
                    int[] iArr2 = a;
                    Class cls = Integer.TYPE;
                    int i4 = 0;
                    if (iArr2 != null) {
                        int length = iArr2.length;
                        int[] iArr3 = new int[length];
                        int i5 = 0;
                        i2 = 451735595;
                        while (i5 < length) {
                            int i10 = $10 + 33;
                            $11 = i10 % 128;
                            if (i10 % i3 == 0) {
                                try {
                                    Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                                    if (objE == null) {
                                        byte b = (byte) i4;
                                        byte b2 = b;
                                        objE = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 2216, 20 - (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1)), (char) ExpandableListView.getPackedPositionGroup(0L), -1131886286, false, $$c(b, b2, b2), new Class[]{cls});
                                    }
                                    iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                                    i5 <<= 1;
                                    i3 = i3;
                                    i4 = i4;
                                } catch (Throwable th2) {
                                    Throwable cause = th2.getCause();
                                    if (cause == null) {
                                        throw th2;
                                    }
                                    throw cause;
                                }
                            } else {
                                int i11 = i3;
                                int i12 = i4;
                                Object[] objArr3 = {Integer.valueOf(iArr2[i5])};
                                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                                if (objE2 == null) {
                                    byte b3 = (byte) i12;
                                    byte b4 = b3;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 2217, 19 - ExpandableListView.getPackedPositionChild(0L), (char) ((Process.getThreadPriority(i12) + 20) >> 6), -1131886286, false, $$c(b3, b4, b4), new Class[]{cls});
                                }
                                iArr3[i5] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                                i5++;
                                i3 = i11;
                                i4 = 0;
                            }
                        }
                        iArr2 = iArr3;
                    } else {
                        i2 = 451735595;
                    }
                    int i13 = i3;
                    int i14 = 16;
                    int length2 = iArr2.length;
                    int[] iArr4 = new int[length2];
                    int[] iArr5 = a;
                    if (iArr5 != null) {
                        int length3 = iArr5.length;
                        int[] iArr6 = new int[length3];
                        int i15 = 0;
                        while (i15 < length3) {
                            Object[] objArr4 = {Integer.valueOf(iArr5[i15])};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                            if (objE3 == null) {
                                byte b5 = (byte) 0;
                                byte b10 = b5;
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2218 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0) + 20, (char) (ViewConfiguration.getScrollBarSize() >> 8), -1131886286, false, $$c(b5, b10, b10), new Class[]{cls});
                            }
                            iArr6[i15] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                            i15++;
                            cArr = cArr;
                        }
                        iArr5 = iArr6;
                    }
                    char[] cArr3 = cArr;
                    System.arraycopy(iArr5, 0, iArr4, 0, length2);
                    nVar.d = 0;
                    while (true) {
                        int i16 = nVar.d;
                        if (i16 >= iArr.length) {
                            objArr[0] = new String(cArr2, 0, i);
                            return;
                        }
                        $11 = ($10 + 107) % 128;
                        int i17 = iArr[i16];
                        char c2 = (char) (i17 >> 16);
                        cArr3[0] = c2;
                        char c3 = (char) i17;
                        cArr3[1] = c3;
                        char c4 = (char) (iArr[i16 + 1] >> 16);
                        cArr3[i13] = c4;
                        char c5 = (char) iArr[i16 + 1];
                        cArr3[3] = c5;
                        nVar.e = (c2 << 16) + c3;
                        nVar.b = (c4 << 16) + c5;
                        com.e.b.n.a(iArr4);
                        int i18 = 0;
                        while (i18 < i14) {
                            int i19 = $10 + 121;
                            $11 = i19 % 128;
                            if (i19 % 2 == 0) {
                                int i20 = nVar.e ^ iArr4[i18];
                                nVar.e = i20;
                                int iD = com.e.b.n.d(i20);
                                Object[] objArr5 = new Object[4];
                                objArr5[3] = nVar;
                                objArr5[i13] = nVar;
                                objArr5[1] = Integer.valueOf(iD);
                                objArr5[0] = nVar;
                                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                                if (objE4 == null) {
                                    int i21 = 1200 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 18;
                                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                                    byte b11 = (byte) ($$b & 11);
                                    byte b12 = (byte) (b11 - 2);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i21, iMakeMeasureSpec, deadChar, -1545368315, false, $$c(b11, b12, b12), new Class[]{Object.class, cls, Object.class, Object.class});
                                }
                                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                                nVar.e = nVar.b;
                                nVar.b = iIntValue;
                                i18 += 123;
                            } else {
                                int i22 = nVar.e ^ iArr4[i18];
                                nVar.e = i22;
                                int iD2 = com.e.b.n.d(i22);
                                Object[] objArr6 = new Object[4];
                                objArr6[3] = nVar;
                                objArr6[i13] = nVar;
                                objArr6[1] = Integer.valueOf(iD2);
                                objArr6[0] = nVar;
                                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                                if (objE5 == null) {
                                    int iIndexOf = 1199 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                    int longPressTimeout = 18 - (ViewConfiguration.getLongPressTimeout() >> 16);
                                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                                    byte b13 = (byte) ($$b & 11);
                                    byte b14 = (byte) (b13 - 2);
                                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, longPressTimeout, cIndexOf, -1545368315, false, $$c(b13, b14, b14), new Class[]{Object.class, cls, Object.class, Object.class});
                                }
                                int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                                nVar.e = nVar.b;
                                nVar.b = iIntValue2;
                                i18++;
                            }
                            i14 = 16;
                        }
                        int i23 = nVar.e;
                        int i24 = nVar.b;
                        nVar.e = i24;
                        nVar.b = i23;
                        i14 = 16;
                        int i25 = i23 ^ iArr4[16];
                        nVar.b = i25;
                        int i26 = i24 ^ iArr4[17];
                        nVar.e = i26;
                        cArr3[0] = (char) (i26 >>> 16);
                        cArr3[1] = (char) i26;
                        cArr3[i13] = (char) (i25 >>> 16);
                        cArr3[3] = (char) i25;
                        com.e.b.n.a(iArr4);
                        int i27 = nVar.d;
                        cArr2[i27 * 2] = cArr3[0];
                        cArr2[(i27 * 2) + 1] = cArr3[1];
                        cArr2[(i27 * 2) + 2] = cArr3[i13];
                        cArr2[(i27 * 2) + 3] = cArr3[3];
                        int i28 = i13;
                        Object[] objArr7 = new Object[i28];
                        objArr7[1] = nVar;
                        objArr7[0] = nVar;
                        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                        if (objE6 == null) {
                            byte b15 = (byte) 1;
                            byte b16 = (byte) (b15 - 1);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), -898472669, false, $$c(b15, b16, b16), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE6).invoke(null, objArr7);
                        i13 = i28;
                    }
                }

                @NotNull
                public static e d(@Nullable String str, @Nullable String str2) throws Throwable {
                    e eVarC;
                    try {
                        e[] eVarArrValues = e.values();
                        int length = eVarArrValues.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                Object[] objArr = new Object[1];
                                b(new int[]{-1891721229, 1745626467, 430861293, -2081597330, -275780533, 211811579, -851082764, 578526515, -2080403836, -80930000, -765860852, 662432251, 1317692596, -957020637, -1555955314, -1367893016, -300722267, 1956901917, 417938216, 691759921, 2064525965, 106589044, -1936715470, -1380403800, 2132860708, 419181543}, 49 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr);
                                throw new NoSuchElementException(((String) objArr[0]).intern());
                            }
                            eVarC = eVarArrValues[i];
                            if (Intrinsics.areEqual(eVarC.e(), str) && Intrinsics.areEqual(eVarC.a(), str2)) {
                                c = (e + 37) % 128;
                                break;
                            }
                            e = (c + 121) % 128;
                            i++;
                        }
                    } catch (NoSuchElementException unused) {
                        eVarC = i.c();
                    }
                    int i2 = c + 117;
                    e = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 44 / 0;
                    }
                    return eVarC;
                }

                static void init$0() {
                    $$a = new byte[]{101, -123, 127, -3};
                    $$b = 70;
                }

                public /* synthetic */ C0106d(byte b) {
                    this();
                }
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0022  */
            /* JADX WARN: Code duplicated, block: B:8:0x001c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            private static java.lang.String $$c(byte r6, short r7, short r8) {
                /*
                    int r6 = r6 + 98
                    int r8 = r8 * 3
                    int r8 = r8 + 4
                    byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.$$a
                    int r7 = r7 * 4
                    int r1 = r7 + 1
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    if (r0 != 0) goto L16
                    r3 = r0
                    r4 = r2
                    r0 = r8
                    r8 = r7
                    goto L2c
                L16:
                    r3 = r2
                L17:
                    byte r4 = (byte) r6
                    r1[r3] = r4
                    if (r3 != r7) goto L22
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L22:
                    int r3 = r3 + 1
                    r4 = r0[r8]
                    r5 = r8
                    r8 = r6
                    r6 = r4
                    r4 = r3
                    r3 = r0
                    r0 = r5
                L2c:
                    int r6 = -r6
                    int r6 = r6 + r8
                    int r8 = r0 + 1
                    r0 = r3
                    r3 = r4
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.$$c(byte, short, short):java.lang.String");
            }

            static {
                init$0();
                $10 = 0;
                $11 = 1;
                v = 0;
                w = 1;
                t = 0;
                s = 1;
                c();
                Region region = Region.US;
                Object[] objArr = new Object[1];
                u((byte) ((Process.getThreadPriority(0) + 20) >> 6), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 552015253, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) - 58094580, (short) (View.MeasureSpec.makeMeasureSpec(0, 0) + 123), ExpandableListView.getPackedPositionGroup(0L) - 33, objArr);
                String strIntern = ((String) objArr[0]).intern();
                Object[] objArr2 = new Object[1];
                u((byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 552015251, (ViewConfiguration.getPressedStateDuration() >> 16) - 58094578, (short) ((-127) - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) - 33, objArr2);
                String strIntern2 = ((String) objArr2[0]).intern();
                Object[] objArr3 = new Object[1];
                x((ViewConfiguration.getJumpTapTimeout() >> 16) + 24, false, "\uffd1\u0006\u0007\u0018\uffd1\u0018ￓ\uffd1\u0007\u0018\u0007\u0010\u0016\u0015\uffd1\u0003\u0010\u0003\u000e\u001b\u0016\u000b\u0005\u0015\n\u0016\u0016\u0012\u0015ￜ\uffd1\uffd1\u000e\u0006\u0004\u001c\u0015\bￓ\n\u0018\uffd9\uffd0\u0007\u001a\u0007\u0005\u0017\u0016\u0007ￏ\u0003\u0012\u000b\uffd0\u0017\u0015ￏ\u0007\u0003\u0015\u0016ￏￓ\uffd0\u0003\u000f\u0003\u001c\u0011\u0010\u0003\u0019\u0015\uffd0\u0005\u0011\u000f", Drawable.resolveOpacity(0, 0) + 78, 185 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr3);
                String strIntern3 = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                x(5 - Color.green(0), false, "\u0015\b\u0002\u0004ￎ\u0007\u0013\u0013\u000f\u0012\uffd9ￎￎ\u0000\u0002\u0002\u0004\u000f\u0013\u0000\r\u0002\u0004ￍ\f\u000e\u0001\b\u000b\u0004\n\u0004\u0018\u0012ￍ\u0000\u0012\u0012\u0000\u0000\u0001\u000b\u000e\u0018ￍ\r\u0004\u0013ￎ￠\u0014\u0013\u0007\ufff3\u000e\n\u0004\r\ufff2\u0004\u0011", 61 - (Process.myPid() >> 22), (ViewConfiguration.getTapTimeout() >> 16) + 188, objArr4);
                i = new e(strIntern, 0, strIntern2, strIntern3, ((String) objArr4[0]).intern(), region);
                Object[] objArr5 = new Object[1];
                x(4 - (ViewConfiguration.getTapTimeout() >> 16), false, "\u0003\u0005\u0002\ufff7", 4 - View.combineMeasuredStates(0, 0), (-16777048) - Color.rgb(0, 0, 0), objArr5);
                String strIntern4 = ((String) objArr5[0]).intern();
                Object[] objArr6 = new Object[1];
                u((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), 552015264 - (ViewConfiguration.getJumpTapTimeout() >> 16), 35904 - AndroidCharacter.getMirror('0'), (short) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 96), (-32) - View.resolveSizeAndState(0, 0, 0), objArr6);
                String strIntern5 = ((String) objArr6[0]).intern();
                Object[] objArr7 = new Object[1];
                u((byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16), Color.green(0) + 552015288, Color.red(0) - 58094573, (short) (View.combineMeasuredStates(0, 0) + 71), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17, objArr7);
                String strIntern6 = ((String) objArr7[0]).intern();
                Object[] objArr8 = new Object[1];
                x((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, false, "\u0011ￌ\uffde\u0012\u0011\u0005\ufff1\f\b\u0002\u000b\ufff0\u0002\u000f\u0013\u0006\u0000\u0002ￌ\u0005\u0011\u0011\r\u0010ￗￌￌ\u0011\u000f\ufffe\u000b\u0010\r\f\u000f\u0011ￋ\n\f\uffff\u0006\t\u0002\b\u0002\u0016\u0010ￋ\ufffe\u0010\u0010\ufffe\ufffe\uffff\t\f\u0016ￋ\u000b\u0002", AndroidCharacter.getMirror('0') + '\f', 190 - View.MeasureSpec.getMode(0), objArr8);
                j = new e(strIntern4, 1, strIntern5, strIntern6, ((String) objArr8[0]).intern(), region);
                Object[] objArr9 = new Object[1];
                u((byte) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), ExpandableListView.getPackedPositionChild(0L) + 552015265, Color.red(0) - 58094520, (short) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 89), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 28, objArr9);
                String strIntern7 = ((String) objArr9[0]).intern();
                Object[] objArr10 = new Object[1];
                x(View.resolveSize(0, 0) + 3, true, "\ufffb\u000e￭\u0001\b\u0003\u0001", 7 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 194 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr10);
                String strIntern8 = ((String) objArr10[0]).intern();
                Object[] objArr11 = new Object[1];
                x(4 - (ViewConfiguration.getWindowTouchSlop() >> 8), false, "\u0014\t\u0003\u0013\b\u0014\u0014\u0010\u0013ￚￏￏ\u0001\u0010\tￎ\u0010\u0012\u0005\u0010\u0012\u000f\u0004ￎ\u0004\u0013\u0014ￎ\u0004\u0003\u0002\u0013ￎ\b\t\u0004\u0003\f\u000f\u0015\u0004ￎ\u0003\u000f\rￏ\u0016\uffd1ￏ\u0005\u0016\u0005\u000e\u0014\u0013ￏ\u0001\u000e\u0001\f\u0019", 61 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 187 - Drawable.resolveOpacity(0, 0), objArr11);
                String strIntern9 = ((String) objArr11[0]).intern();
                Object[] objArr12 = new Object[1];
                x(59 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), true, "\u0002\b\f\ufff1\u0005\u0011\u0012\uffdeￌ\u0011\u0002\u000bￋ\u0016\f\t\uffff\ufffe\ufffe\u0010\u0010\ufffeￋ\u0010\u0016\u0002\b\u0002\t\u0006\uffff\f\nￋ\u0011\u000f\f\r\u0010\u000b\ufffe\u000f\u0011ￊ\u0004\u000b\u0006\u0004\ufffe\u0011\u0010ￌￌￗ\u0010\r\u0011\u0011\u0005ￌ\u0002\u0000\u0006\u0013\u000f\u0002\ufff0\u000b", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 68, TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 190, objArr12);
                h = new e(strIntern7, 2, strIntern8, strIntern9, ((String) objArr12[0]).intern(), region);
                Object[] objArr13 = new Object[1];
                x(2 - (Process.myTid() >> 22), false, "\b\ufff8", Color.blue(0) + 2, 163 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr13);
                String strIntern10 = ((String) objArr13[0]).intern();
                Object[] objArr14 = new Object[1];
                x(4 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), true, "\f\u000b�￬", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 3, 195 - Color.argb(0, 0, 0, 0), objArr14);
                String strIntern11 = ((String) objArr14[0]).intern();
                Object[] objArr15 = new Object[1];
                x(42 - (ViewConfiguration.getFadingEdgeLength() >> 16), true, "\u0018\u0007\uffd1ￓ\u0018\uffd1\u000f\u0011\u0005\uffd0\u0006\u0017\u0011\u000e\u0005\u0006\u000b\n\uffd0\u0015\u0004\u0005\u0006\uffd0\u0016\u0015\u0006\uffd0\u0003\u0013\uffd0\u000b\u0012\u0003\uffd1\uffd1ￜ\u0015\u0012\u0016\u0016\n\u0015\u0005\u000b\u0016\u001b\u000e\u0003\u0010\u0003\uffd1\u0015\u0016\u0010\u0007", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 56, 185 - View.getDefaultSize(0, 0), objArr15);
                String strIntern12 = ((String) objArr15[0]).intern();
                Object[] objArr16 = new Object[1];
                u((byte) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), Color.alpha(0) + 552015288, (-58094513) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (short) ((-28) - ExpandableListView.getPackedPositionGroup(0L)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 29, objArr16);
                f = new e(strIntern10, 3, strIntern11, strIntern12, ((String) objArr16[0]).intern(), region);
                Object[] objArr17 = new Object[1];
                u((byte) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), Color.red(0) + 552015249, View.MeasureSpec.makeMeasureSpec(0, 0) - 58094449, (short) ((-72) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') - 25, objArr17);
                String strIntern13 = ((String) objArr17[0]).intern();
                Object[] objArr18 = new Object[1];
                x((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 4, true, "\r\u0002\u0000\u0000\uffde\u0002\u0000\u000b\ufffe\u0011", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 11, 190 - View.getDefaultSize(0, 0), objArr18);
                String strIntern14 = ((String) objArr18[0]).intern();
                Object[] objArr19 = new Object[1];
                x(24 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), false, "\uffd1\u0006\u0007\u0018\uffd1\u0018ￓ\uffd1\u0007\u0018\u0007\u0010\u0016\u0015\uffd1\u0003\u0010\u0003\u000e\u001b\u0016\u000b\u0005\u0015\n\u0016\u0016\u0012\u0015ￜ\uffd1\uffd1\u000e\u0006\u0004\u001c\u0015\bￓ\n\u0018\uffd9\uffd0\u0007\u001a\u0007\u0005\u0017\u0016\u0007ￏ\u0003\u0012\u000b\uffd0\u0017\u0015ￏ\u0007\u0003\u0015\u0016ￏￓ\uffd0\u0003\u000f\u0003\u001c\u0011\u0010\u0003\u0019\u0015\uffd0\u0005\u0011\u000f", 78 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 185, objArr19);
                String strIntern15 = ((String) objArr19[0]).intern();
                Object[] objArr20 = new Object[1];
                x(5 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), false, "\u0015\b\u0002\u0004ￎ\u0007\u0013\u0013\u000f\u0012\uffd9ￎￎ\u0000\u0002\u0002\u0004\u000f\u0013\u0000\r\u0002\u0004ￍ\f\u000e\u0001\b\u000b\u0004\n\u0004\u0018\u0012ￍ\u0000\u0012\u0012\u0000\u0000\u0001\u000b\u000e\u0018ￍ\r\u0004\u0013ￎ￠\u0014\u0013\u0007\ufff3\u000e\n\u0004\r\ufff2\u0004\u0011", 61 - Color.blue(0), 188 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr20);
                m = new e(strIntern13, 4, strIntern14, strIntern15, ((String) objArr20[0]).intern(), region);
                Object[] objArr21 = new Object[1];
                x(KeyEvent.normalizeMetaState(0) + 2, true, "\u0003\u0002\ufff9\u0002", 4 - (ViewConfiguration.getTapTimeout() >> 16), 167 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr21);
                a = new e(((String) objArr21[0]).intern(), 5, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, region);
                l = i();
                d = new C0106d((byte) 0);
                w = (v + 99) % 128;
            }

            private e(String str, int i2, String str2, String str3, String str4, Region region) {
                super(str, i2);
                this.c = str2;
                this.b = str3;
                this.e = str4;
                this.g = region;
            }

            static void c() {
                o = 1329273816;
                n = 1280141320;
                k = -1823112548;
                p = new byte[]{-70, -86, -68, -116, -71, -79, -18, -27, -97, -126, -104, -22, -24, -128, -22, -57, 89, -108, -109, -18, -124, SeosApduFactory.INS_FS_OPS, -61, -101, 88, 44, 87, -101, -23, -62, 87, -24, -108, -128, -112, -110, -112, -104, -106, -33, 88, SeosApduFactory.INS_FS_OPS, -108, -108, -61, 95, -106, -28, -61, 82, -98, -28, -57, -107, -126, -84, -112, -103, -107, -23, -73, -113, -124, -69, -20, -75, -124, -54, 50, 58, 35, 12, 5, 2, 45, 9, 58, 52, 27, 36, 60, 55, 124, 2, -5, 7, 63, 112, -3, 10, 51, 10, 49, 48, 38, 48, 2, 99, -5, 58, 28, 58, 14, 57, 51, 15, 35, 50, 119, -6, 50, 51, 55, 53, 13, 5, 39, 54, 79, -7, 49, 6, 33, 77, 48, 61, -49, 51, 52, 48, 4, 102, 17, 121, 25, 96, 127, 102, 100, 102, 44, 44, 44, 44, 44, 44, 44};
                q = -2108220173;
            }

            private static final /* synthetic */ e[] i() {
                int i2 = (t + 19) % 128;
                s = i2;
                e[] eVarArr = {i, j, h, f, m, a};
                t = (i2 + 27) % 128;
                return eVarArr;
            }

            static void init$0() {
                $$a = new byte[]{47, 108, 6, -120};
                $$b = 69;
            }

            private static void u(byte b, int i2, int i3, short s2, int i4, Object[] objArr) throws Throwable {
                boolean z;
                int i5;
                int i10;
                long j2;
                int i11;
                int i12;
                int i13;
                char c;
                com.e.b.l lVar = new com.e.b.l();
                StringBuilder sb = new StringBuilder();
                try {
                    int i14 = 1;
                    Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(n)};
                    int i15 = 0;
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) 2;
                        byte b3 = (byte) (b2 - 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(View.combineMeasuredStates(0, 0) + 1142, 19 - Gravity.getAbsoluteGravity(0, 0), (char) (Color.rgb(0, 0, 0) + 16777216), -1683136635, false, $$c(b2, b3, b3), new Class[]{cls, cls});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    if (iIntValue == -1) {
                        $11 = ($10 + 89) % 128;
                        z = true;
                    } else {
                        z = false;
                    }
                    int i16 = 3;
                    if (z) {
                        byte[] bArr = p;
                        char c2 = '0';
                        if (bArr != null) {
                            $10 = ($11 + 63) % 128;
                            int length = bArr.length;
                            j2 = -4629929882874451924L;
                            byte[] bArr2 = new byte[length];
                            int i17 = 0;
                            while (i17 < length) {
                                int i18 = i14;
                                Object[] objArr3 = {Integer.valueOf(bArr[i17])};
                                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                                if (objE2 == null) {
                                    int mirror = AndroidCharacter.getMirror(c2) + 1300;
                                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i15) + 19;
                                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i15) + 40575);
                                    byte b4 = (byte) i16;
                                    byte b5 = (byte) (b4 - 3);
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, offsetAfter, cLastIndexOf, 174696306, false, $$c(b4, b5, b5), new Class[]{cls});
                                }
                                bArr2[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                                i17++;
                                i14 = i18;
                                i15 = i15;
                                i16 = i16;
                                c2 = '0';
                            }
                            bArr = bArr2;
                        } else {
                            j2 = -4629929882874451924L;
                        }
                        i5 = i14;
                        int i19 = i15;
                        i10 = i16;
                        if (bArr != null) {
                            byte[] bArr3 = p;
                            Object[] objArr4 = new Object[2];
                            objArr4[i5] = Integer.valueOf(o);
                            objArr4[i19] = Integer.valueOf(i3);
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                            if (objE3 == null) {
                                byte b10 = (byte) 2;
                                byte b11 = (byte) (b10 - 2);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (TypedValue.complexToFloat(i19) > 0.0f ? 1 : (TypedValue.complexToFloat(i19) == 0.0f ? 0 : -1)), 19 - View.MeasureSpec.getMode(i19), (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i19)), -1683136635, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                            }
                            iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) n) ^ j2)));
                        } else {
                            iIntValue = (short) (((short) (((long) r[i3 + ((int) (((long) o) ^ j2))]) ^ j2)) + ((int) (((long) n) ^ j2)));
                        }
                    } else {
                        i5 = 1;
                        i10 = 3;
                        j2 = -4629929882874451924L;
                    }
                    if (iIntValue > 0) {
                        int i20 = ((i3 + iIntValue) - 2) + ((int) (((long) o) ^ j2));
                        if (z) {
                            int i21 = ($11 + 85) % 128;
                            $10 = i21;
                            $11 = (i21 + 117) % 128;
                            i11 = i5;
                        } else {
                            i11 = 0;
                        }
                        lVar.c = i20 + i11;
                        int i22 = k;
                        Object[] objArr5 = new Object[4];
                        objArr5[i10] = sb;
                        objArr5[2] = Integer.valueOf(i22);
                        objArr5[i5] = Integer.valueOf(i2);
                        objArr5[0] = lVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                        if (objE4 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - (ViewConfiguration.getJumpTapTimeout() >> 16), 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (9700 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 936435359, false, $$c(b12, b13, b13), new Class[]{Object.class, cls, cls, Object.class});
                        }
                        ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                        lVar.a = lVar.b;
                        byte[] bArr4 = p;
                        if (bArr4 != null) {
                            int length2 = bArr4.length;
                            byte[] bArr5 = new byte[length2];
                            for (int i23 = 0; i23 < length2; i23++) {
                                $11 = ($10 + 117) % 128;
                                bArr5[i23] = (byte) (((long) bArr4[i23]) ^ j2);
                            }
                            bArr4 = bArr5;
                        }
                        if (bArr4 != null) {
                            i12 = i5;
                            i13 = i12;
                        } else {
                            i12 = i5;
                            i13 = 0;
                        }
                        lVar.e = i12;
                        while (lVar.e < iIntValue) {
                            if (i13 != 0) {
                                int i24 = $10 + 55;
                                $11 = i24 % 128;
                                if (i24 % 2 == 0) {
                                    byte[] bArr6 = p;
                                    int i25 = lVar.c;
                                    lVar.c = i25;
                                    c = (char) (lVar.a << (((byte) (((byte) (((long) bArr6[i25]) + j2)) % s2)) ^ b));
                                } else {
                                    byte[] bArr7 = p;
                                    int i26 = lVar.c;
                                    lVar.c = i26 - 1;
                                    c = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i26]) ^ j2)) + s2)) ^ b));
                                }
                                lVar.b = c;
                            } else {
                                short[] sArr = r;
                                int i27 = lVar.c;
                                lVar.c = i27 - 1;
                                lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i27]) ^ j2)) + s2)) ^ b));
                            }
                            sb.append(lVar.b);
                            lVar.a = lVar.b;
                            lVar.e++;
                            $10 = ($11 + 37) % 128;
                        }
                    }
                    String string = sb.toString();
                    $10 = ($11 + 75) % 128;
                    objArr[0] = string;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }

            public static e valueOf(String str) {
                t = (s + 5) % 128;
                e eVar = (e) Enum.valueOf(e.class, str);
                t = (s + 81) % 128;
                return eVar;
            }

            public static e[] values() {
                t = (s + 43) % 128;
                e[] eVarArr = (e[]) l.clone();
                int i2 = s + 41;
                t = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 22 / 0;
                }
                return eVarArr;
            }

            /* JADX WARN: Code duplicated, block: B:46:0x01bc  */
            /* JADX WARN: Code duplicated, block: B:47:0x01bd  */
            private static void x(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
                int i5;
                Throwable cause;
                char[] charArray = str != null ? str.toCharArray() : str;
                com.e.b.m mVar = new com.e.b.m();
                char[] cArr = new char[i3];
                int i10 = 0;
                mVar.d = 0;
                while (true) {
                    int i11 = mVar.d;
                    if (i11 >= i3) {
                        break;
                    }
                    $10 = ($11 + 31) % 128;
                    char c = charArray[i11];
                    mVar.e = c;
                    char c2 = (char) (i4 + c);
                    cArr[i11] = c2;
                    try {
                        Object[] objArr2 = new Object[2];
                        objArr2[1] = Integer.valueOf(q);
                        objArr2[i10] = Integer.valueOf(c2);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                        if (objE == null) {
                            int packedPositionGroup = 1274 - ExpandableListView.getPackedPositionGroup(0L);
                            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                            byte length = (byte) $$a.length;
                            byte b = (byte) (length - 4);
                            String str$$c = $$c(length, b, b);
                            Class cls = Integer.TYPE;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, keyRepeatTimeout, pressedStateDuration, 852698796, false, str$$c, new Class[]{cls, cls});
                        }
                        cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = mVar;
                        objArr3[i10] = mVar;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE2 == null) {
                            int i12 = i10;
                            byte b2 = (byte) i12;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - Color.blue(i10), (TypedValue.complexToFraction(i12, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i12, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (View.MeasureSpec.getMode(i12) + 4786), -1425669691, false, $$c($$a[2], b2, b2), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE2).invoke(null, objArr3);
                        i10 = 0;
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
                    $11 = ($10 + 11) % 128;
                    mVar.c = i2;
                    char[] cArr2 = new char[i3];
                    i5 = 0;
                    System.arraycopy(cArr, 0, cArr2, 0, i3);
                    int i13 = mVar.c;
                    System.arraycopy(cArr2, 0, cArr, i3 - i13, i13);
                    int i14 = mVar.c;
                    System.arraycopy(cArr2, i14, cArr, 0, i3 - i14);
                } else {
                    i5 = 0;
                }
                if (z) {
                    char[] cArr3 = new char[i3];
                    mVar.d = i5;
                    while (true) {
                        int i15 = mVar.d;
                        if (i15 >= i3) {
                            break;
                        }
                        int i16 = $10 + 35;
                        $11 = i16 % 128;
                        if (i16 % 2 == 0) {
                            cArr3[i15] = cArr[(i3 / i15) % 0];
                            Object[] objArr4 = {mVar, mVar};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                            if (objE3 == null) {
                                byte b3 = (byte) 0;
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 1162, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19, (char) (4786 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), -1425669691, false, $$c($$a[2], b3, b3), new Class[]{Object.class, Object.class});
                            }
                            ((Method) objE3).invoke(null, objArr4);
                        } else {
                            cArr3[i15] = cArr[(i3 - i15) - 1];
                            Object[] objArr5 = {mVar, mVar};
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                            if (objE4 == null) {
                                byte b4 = (byte) 0;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 19 - Color.green(0), (char) (4786 - View.MeasureSpec.getMode(0)), -1425669691, false, $$c($$a[2], b4, b4), new Class[]{Object.class, Object.class});
                            }
                            ((Method) objE4).invoke(null, objArr5);
                        }
                    }
                    $11 = ($10 + 63) % 128;
                    cArr = cArr3;
                }
                objArr[0] = new String(cArr);
            }

            @NotNull
            public final String a() {
                int i2 = s + 17;
                t = i2 % 128;
                if (i2 % 2 == 0) {
                    return this.c;
                }
                throw null;
            }

            @NotNull
            public final Region b() {
                int i2 = t;
                Region region = this.g;
                int i3 = i2 + 21;
                s = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 37 / 0;
                }
                return region;
            }

            @NotNull
            public final String d() {
                int i2 = s + 21;
                int i3 = i2 % 128;
                t = i3;
                int i4 = i2 % 2;
                String str = this.e;
                if (i4 != 0) {
                    int i5 = 11 / 0;
                }
                s = (i3 + 43) % 128;
                return str;
            }

            @NotNull
            public final String e() {
                int i2 = s;
                int i3 = i2 + 13;
                t = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                String str = this.b;
                t = (i2 + 63) % 128;
                return str;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, short r7, byte r8) {
            /*
                int r7 = r7 * 3
                int r7 = 3 - r7
                int r6 = r6 * 3
                int r6 = 1 - r6
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.d.$$a
                int r8 = r8 + 65
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r6
                r5 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r7 = r7 + 1
                byte r4 = (byte) r8
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r6) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r3 = r0[r7]
            L26:
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r5
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.d.$$c(short, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            h = 0;
            f = 1;
            b = (char) 9708;
            e = (char) 30283;
            a = (char) 180;
            d = (char) 48900;
            c = 3072245233269825465L;
        }

        private d() {
        }

        public static final /* synthetic */ boolean b() {
            f = (h + 35) % 128;
            return false;
        }

        public static Object[] c(Context context, int i, int i2) {
            char c2;
            int i3 = 0;
            if (context == null) {
                Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i4 = i2 + (-1269060860) + (((~((-638541964) | i)) | 67117065) * 336) + (((~(i | 89171481)) | (-660596380)) * (-168)) + (((~((~i) | 89171481)) | (-638541964)) * 168);
                int i5 = i4 ^ (i4 << 13);
                int i10 = i5 ^ (i5 >>> 17);
                return objArr;
            }
            try {
                Object[] objArr2 = new Object[1];
                g("ꮱ쎰ꇭ썼鸈ꂅ턐賻怩\u1bf8\u0be1쐸橦㜪ឭ씝ⲵ죘㽶퉋㷒緇赺榜Ὂ婤嵶伉√\uda44\u0be1쐸雀䣟늇뫿\ue878㛛", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 39, objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                c2 = 3;
                try {
                    Object[] objArr4 = new Object[1];
                    g("\uee81نꑮ椖䫚쩿㈃\ud914鿕롯\udb7c枣獣욧\uf4bb邙\ued1eⷚꑮ椖䫚쩿㈃\ud914鿕롯랯鶦뤌횡닯옹", 31 - View.getDefaultSize(0, 0), objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        Object[] objArr6 = new Object[1];
                        g("ꮱ쎰ꇭ썼鸈ꂅ턐賻怩\u1bf8\u0be1쐸橦㜪ឭ씝ⲵ죘㽶퉋㷒緇赺榜Ὂ婤嵶伉√\uda44\u0be1쐸雀䣟늇뫿\ue878㛛", 38 - (ViewConfiguration.getTouchSlop() >> 8), objArr6);
                        objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                        Object[] objArr7 = new Object[1];
                        i("⠯⚨㗋ӔᎤ拾熇䃢忊껉붤貰鮩\ueaad吏좸잲훘▯㑹ͼታ慥灚佐帝굢뱊謲騬\ue925", 3834 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr7);
                        try {
                            Object[] objArr8 = {((String) objArr7[0]).intern()};
                            Object[] objArr9 = new Object[1];
                            g("ꮱ쎰ꇭ썼鸈ꂅ턐賻怩\u1bf8\u0be1쐸橦㜪ឭ씝ⲵ죘㽶퉋㷒緇赺榜Ὂ婤嵶伉√\uda44\u0be1쐸雀䣟늇뫿\ue878㛛", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 37, objArr9);
                            objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                            try {
                                Object[] objArr10 = new Object[1];
                                g("兪鈾훶貝꧶\ud975⃢齰佖헏ꏙ\uf6b7\u1ad7㧐焅ឩᅨ텩ꏙ\uf6b7풌䡑ꐛ\uf4c3", 22 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr10);
                                Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                Object[] objArr11 = new Object[1];
                                i("⠋Ễ䖂豛\uf339㨎惉垖鹣씼ణ狂릞\ue064휽Ḋ䓎", 14029 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr11);
                                Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                try {
                                    Object[] objArr12 = new Object[1];
                                    g("兪鈾훶貝꧶\ud975⃢齰佖헏ꏙ\uf6b7\u1ad7㧐焅ឩᅨ텩ꏙ\uf6b7풌䡑ꐛ\uf4c3", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 24, objArr12);
                                    Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                    Object[] objArr13 = new Object[1];
                                    g("\u0382\ua4ce㎷ꩵघຫ㱇橪\u0382\ua4ceꖑ阋뚇繩", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 14, objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                        Object[] objArr15 = new Object[1];
                                        g("兪鈾훶貝꧶\ud975⃢齰佖헏ꏙ\uf6b7\u1ad7㧐焅ឩ쐔쾼ꉵ\ud9f0घຫ㱇橪\u0382\ua4ce߾퇽䒻\uf158\u0382\ua4ceˉ誉", 33 - ExpandableListView.getPackedPositionGroup(0L), objArr15);
                                        Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                        Object[] objArr16 = new Object[1];
                                        i("⠋맸௺鷯濉\uf1ba䎡햚ꞃ॰魏浙ｆ䄾", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 37361, objArr16);
                                        Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        Object[] objArr17 = new Object[1];
                                        i("⠍᜵噦閻퓟ᐖ卂鋃톷წ値齅\ude9d᷉崚鱻\udb6c᪦妜餩\ud841ތ䚽藼씣і䎳苏숎ĸ", 16184 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr17);
                                        Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                        Object[] objArr18 = new Object[1];
                                        g("䉓᧡將ᒑ誌熎\ue4e6\ud9e7ණ淨", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 10, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i11 = 0;
                                        while (i11 < length) {
                                            Object obj = objArr19[i11];
                                            Object[] objArr20 = new Object[1];
                                            i("⠴輧暓\ude73뗁", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 42852, objArr20);
                                            try {
                                                Object[] objArr21 = {((String) objArr20[i3]).intern()};
                                                Object[] objArr22 = new Object[1];
                                                i("⠆᪔䴨뿆\ue226퓢ޟ䨠병\uef7f퇿ҋ眹릇\uec51\udefeƎ琱Ꚁ\ue974\udbfdຓ焾ꎺ陒\ud8f4அ縮ꂤ鍜엄ࢊ笯궡遑싵㖑", 13001 - AndroidCharacter.getMirror('0'), objArr22);
                                                Class<?> cls5 = Class.forName(((String) objArr22[i3]).intern());
                                                Object[] objArr23 = new Object[1];
                                                g("\u0382\ua4ce\uf3b3⠆䄸稚牤≎雀䣟棷\ud981", 11 - View.combineMeasuredStates(i3, i3), objArr23);
                                                Object objInvoke3 = cls5.getMethod(((String) objArr23[i3]).intern(), String.class).invoke(null, objArr21);
                                                try {
                                                    Object[] objArr24 = new Object[1];
                                                    i("⠍罏蚒ⷹ男鲄⏆䭙鉧㦶䄀\ue857㾕䛫\uee2e㗁峌\ue41cନ劈度Śꢜ￦ܠ꺜\uf5ccᴖ", 22350 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr24);
                                                    Class<?> cls6 = Class.forName(((String) objArr24[i3]).intern());
                                                    int i12 = i3;
                                                    Object[] objArr25 = new Object[1];
                                                    i("⠘뎎ἴ者䘬⇈赣棅\uf476忸㮗", (Process.myPid() >> 22) + 39821, objArr25);
                                                    try {
                                                        Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i12]).intern(), null).invoke(obj, null))};
                                                        Object[] objArr27 = new Object[1];
                                                        i("⠆᪔䴨뿆\ue226퓢ޟ䨠병\uef7f퇿ҋ眹릇\uec51\udefeƎ琱Ꚁ\ue974\udbfdຓ焾ꎺ陒\ud8f4அ縮ꂤ鍜엄ࢊ笯궡遑싵㖑", 12953 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr27);
                                                        Class<?> cls7 = Class.forName(((String) objArr27[i12]).intern());
                                                        Object[] objArr28 = new Object[1];
                                                        g("\u0382\ua4ceᐳ\u0bdf⺠\u2455돃潢֞⛅ᙟ\udfc5\uaafb嘨\uf676鬻誌熎棷\ud981", View.MeasureSpec.makeMeasureSpec(i12, i12) + 19, objArr28);
                                                        Object objInvoke4 = cls7.getMethod(((String) objArr28[i12]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                        for (int i13 = 0; i13 < 2; i13++) {
                                                            Object obj2 = objArr3[i13];
                                                            try {
                                                                Object[] objArr29 = new Object[1];
                                                                g("ꮱ쎰ꇭ썼訊\uf174\ue3a5웓\ue4e6\ud9e7짚㯼㸟楝ᱳ翮ᙟ\udfc5Ὂ婤嵶伉㚖ⳤ䗶먓⣠៊䄊浢\uef97鵖돃潢", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 34, objArr29);
                                                                Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                                Object[] objArr30 = new Object[1];
                                                                g("\u0382\ua4ce霴쯶죇壙沔䝚\uf0d8個\uf263\ud91c赺榜킁濮\uf379꼎혈泌裟䦈\ud9c7⢱", 23 - View.resolveSizeAndState(0, 0, 0), objArr30);
                                                                if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr31 = {new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                                                                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                                                    int i14 = ~(753738940 | startElapsedRealtime);
                                                                    int i15 = i2 + (-637902668) + (((-770522816) | i14) * (-814)) + ((i14 | (~((~startElapsedRealtime) | 26025495)) | 9241620) * 407) + (((~(startElapsedRealtime | (-26025496))) | (~((-753738941) | startElapsedRealtime)) | 9241620) * 407) + 16;
                                                                    int i16 = (i15 << 13) ^ i15;
                                                                    int i17 = i16 ^ (i16 >>> 17);
                                                                    ((int[]) objArr31[3])[0] = i17 ^ (i17 << 5);
                                                                    return objArr31;
                                                                }
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i11++;
                                                        i3 = 0;
                                                    } catch (Throwable th3) {
                                                        Throwable cause2 = th3.getCause();
                                                        if (cause2 != null) {
                                                            throw cause2;
                                                        }
                                                        throw th3;
                                                    }
                                                } catch (Throwable th4) {
                                                    Throwable cause3 = th4.getCause();
                                                    if (cause3 != null) {
                                                        throw cause3;
                                                    }
                                                    throw th4;
                                                }
                                            } catch (Throwable th5) {
                                                Throwable cause4 = th5.getCause();
                                                if (cause4 != null) {
                                                    throw cause4;
                                                }
                                                throw th5;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        Throwable cause5 = th6.getCause();
                                        if (cause5 != null) {
                                            throw cause5;
                                        }
                                        throw th6;
                                    }
                                } catch (Throwable th7) {
                                    Throwable cause6 = th7.getCause();
                                    if (cause6 != null) {
                                        throw cause6;
                                    }
                                    throw th7;
                                }
                            } catch (Throwable th8) {
                                Throwable cause7 = th8.getCause();
                                if (cause7 != null) {
                                    throw cause7;
                                }
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            Throwable cause8 = th9.getCause();
                            if (cause8 != null) {
                                throw cause8;
                            }
                            throw th9;
                        }
                    } catch (Throwable th10) {
                        Throwable cause9 = th10.getCause();
                        if (cause9 != null) {
                            throw cause9;
                        }
                        throw th10;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                c2 = 3;
            }
            Object[] objArr32 = new Object[4];
            objArr32[0] = new int[]{i};
            objArr32[1] = new int[]{i};
            objArr32[c2] = new int[1];
            objArr32[2] = null;
            int i18 = ~(((int) Process.getStartElapsedRealtime()) | (-52771624));
            int i19 = i2 + ((((-799374320) | i18) * (-196)) - 1636070972) + ((i18 | 746602696) * 196);
            int i20 = i19 ^ (i19 << 13);
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr32[c2])[0] = i21 ^ (i21 << 5);
            return objArr32;
        }

        private static void g(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2 = 2;
            if (str != null) {
                int i3 = $10 + 13;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr2 = new char[cArr.length];
            int i4 = 0;
            kVar.c = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i5 = kVar.c;
                if (i5 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                int i10 = $11 + 37;
                $10 = i10 % 128;
                char c2 = 1;
                if (i10 % i2 != 0) {
                    cArr3[1] = cArr[i5];
                    cArr3[1] = cArr[i5];
                } else {
                    cArr3[i4] = cArr[i5];
                    cArr3[1] = cArr[i5 + 1];
                }
                int i11 = 58224;
                int i12 = i4;
                while (i12 < 16) {
                    $10 = ($11 + 25) % 128;
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i4];
                    char c5 = c2;
                    int i13 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                    int i14 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(d);
                        objArr2[i2] = Integer.valueOf(i14);
                        objArr2[c5] = Integer.valueOf(i13);
                        objArr2[i4] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i4;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 2000, 20 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (KeyEvent.getDeadChar(i4, i4) + 36921), -1173732311, false, $$c(b2, b3, (byte) (b3 | 49)), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c5] = cCharValue;
                        char c10 = cArr3[i4];
                        int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                        int i16 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(e);
                        objArr3[i2] = Integer.valueOf(i16);
                        objArr3[c5] = Integer.valueOf(i15);
                        objArr3[i4] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) i4;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getDoubleTapTimeout() >> 16), ((byte) KeyEvent.getModifierMetaStateMask()) + 20, (char) (36921 - View.MeasureSpec.getMode(i4)), -1173732311, false, $$c(b4, b5, (byte) (b5 | 49)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i11 -= 40503;
                        i12++;
                        c2 = c5;
                        i2 = i2;
                        i4 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i17 = i2;
                char c11 = c2;
                int i18 = kVar.c;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[c11];
                i2 = i17;
                Object[] objArr4 = new Object[i2];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 873, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 16, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = 0;
            }
        }

        /* JADX WARN: Code duplicated, block: B:41:0x019c  */
        /* JADX WARN: Code duplicated, block: B:42:0x019d  */
        private static void i(String str, int i, Object[] objArr) throws Throwable {
            Throwable cause;
            int i2;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.j jVar = new com.e.b.j();
            jVar.c = i;
            int length = charArray.length;
            long[] jArr = new long[length];
            int i3 = 0;
            jVar.d = 0;
            $11 = ($10 + 107) % 128;
            while (true) {
                int i4 = jVar.d;
                if (i4 >= charArray.length) {
                    break;
                }
                char c2 = charArray[i4];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i3] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        i2 = -1500649909;
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == 0.0d ? 0 : -1)), 19 - (ViewConfiguration.getTouchSlop() >> 8), (char) KeyEvent.getDeadChar(i3, i3), 699471353, false, $$c(b2, b3, (byte) (b3 | 57)), new Class[]{Integer.TYPE, Object.class, Object.class});
                    } else {
                        i2 = -1500649909;
                    }
                    jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (c ^ (-7096014240360990763L));
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i3] = jVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE2 == null) {
                        int i5 = i3;
                        int iIndexOf = 975 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5);
                        int iMyPid = (Process.myPid() >> 22) + 19;
                        char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 8784);
                        byte b4 = (byte) i5;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iMyPid, capsMode, 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $10 = ($11 + 33) % 128;
                    i3 = 0;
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
            char[] cArr = new char[length];
            jVar.d = 0;
            $11 = ($10 + 109) % 128;
            while (true) {
                int i10 = jVar.d;
                if (i10 >= charArray.length) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i11 = $10 + 91;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    cArr[i10] = (char) jArr[i10];
                    Object[] objArr4 = {jVar, jVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - Drawable.resolveOpacity(0, 0), (-16777197) - Color.rgb(0, 0, 0), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 8784), 15327058, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    throw null;
                }
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (8784 - View.MeasureSpec.getMode(0)), 15327058, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        }

        static void init$0() {
            $$a = new byte[]{60, 109, -67, SeosApduFactory.INS_GET_DATA};
            $$b = 223;
        }

        public /* synthetic */ d(byte b2) {
            this();
        }
    }

    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super AuthorizationResponse>, Object> {
        private static int a = 0;
        private static int c = 1;
        private int e;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Nullable
        private Object b(@NotNull p0 p0Var, @Nullable Continuation<? super AuthorizationResponse> continuation) throws Throwable {
            int i = a + 49;
            c = i % 128;
            int i2 = i % 2;
            e eVarCreate = create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            if (i2 != 0) {
                return eVarCreate.invokeSuspend(unit);
            }
            eVarCreate.invokeSuspend(unit);
            throw null;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            e eVar = i.this.new e(continuation);
            int i = a + 97;
            c = i % 128;
            if (i % 2 != 0) {
                return eVar;
            }
            throw null;
        }

        public final /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
            int i = a + 91;
            c = i % 128;
            p0 p0Var = (p0) obj;
            Continuation<? super AuthorizationResponse> continuation = (Continuation) obj2;
            if (i % 2 == 0) {
                b(p0Var, continuation);
                throw null;
            }
            Object objB = b(p0Var, continuation);
            c = (a + 27) % 128;
            return objB;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
        
            r10 = com.assaabloy.mobilekeys.api.internal.statistics.i.g(r9.d);
            r3 = new java.lang.Object[]{r9.d};
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x006b, code lost:
        
            if (((com.assaabloy.mobilekeys.api.internal.b.a) com.assaabloy.mobilekeys.api.internal.statistics.i.b((int) android.os.Process.getStartUptimeMillis(), r3, java.lang.Thread.activeCount(), -1110170906, new java.util.Random().nextInt(), 1110170907, java.lang.Thread.currentThread().getPriority())).s() != com.assaabloy.mobilekeys.api.Region.CN) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x006d, code lost:
        
            com.assaabloy.mobilekeys.api.internal.statistics.i.e.c = (com.assaabloy.mobilekeys.api.internal.statistics.i.e.a + 53) % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x007c, code lost:
        
            return com.assaabloy.mobilekeys.api.internal.statistics.i.a(r9.d, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x001f, code lost:
        
            if (com.assaabloy.mobilekeys.api.internal.statistics.i.c(r9.d) == com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.a) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
        
            if (com.assaabloy.mobilekeys.api.internal.statistics.i.c(r9.d) == com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.a) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        
            return null;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                int r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.e.c
                int r0 = r0 + 109
                int r1 = r0 % 128
                com.assaabloy.mobilekeys.api.internal.statistics.i.e.a = r1
                int r0 = r0 % 2
                r1 = 0
                if (r0 == 0) goto L22
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                kotlin.ResultKt.throwOnFailure(r10)
                com.assaabloy.mobilekeys.api.internal.statistics.i r10 = com.assaabloy.mobilekeys.api.internal.statistics.i.this
                com.assaabloy.mobilekeys.api.internal.statistics.i$d$e r10 = com.assaabloy.mobilekeys.api.internal.statistics.i.c(r10)
                com.assaabloy.mobilekeys.api.internal.statistics.i$d$e r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.a
                r2 = 91
                int r2 = r2 / 0
                if (r10 != r0) goto L33
                goto L32
            L22:
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                kotlin.ResultKt.throwOnFailure(r10)
                com.assaabloy.mobilekeys.api.internal.statistics.i r10 = com.assaabloy.mobilekeys.api.internal.statistics.i.this
                com.assaabloy.mobilekeys.api.internal.statistics.i$d$e r10 = com.assaabloy.mobilekeys.api.internal.statistics.i.c(r10)
                com.assaabloy.mobilekeys.api.internal.statistics.i$d$e r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.d.e.a
                if (r10 != r0) goto L33
            L32:
                return r1
            L33:
                com.assaabloy.mobilekeys.api.internal.statistics.i r10 = com.assaabloy.mobilekeys.api.internal.statistics.i.this
                com.assaabloy.mobilekeys.api.internal.f.a r10 = com.assaabloy.mobilekeys.api.internal.statistics.i.g(r10)
                com.assaabloy.mobilekeys.api.internal.statistics.i r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.this
                java.lang.Object[] r3 = new java.lang.Object[]{r0}
                long r4 = android.os.Process.getStartUptimeMillis()
                int r2 = (int) r4
                java.util.Random r0 = new java.util.Random
                r0.<init>()
                int r6 = r0.nextInt()
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                int r8 = r0.getPriority()
                int r4 = java.lang.Thread.activeCount()
                r5 = -1110170906(0xffffffffbdd422e6, float:-0.10358219)
                r7 = 1110170907(0x422bdd1b, float:42.965923)
                java.lang.Object r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.b(r2, r3, r4, r5, r6, r7, r8)
                com.assaabloy.mobilekeys.api.internal.b.a r0 = (com.assaabloy.mobilekeys.api.internal.b.a) r0
                com.assaabloy.mobilekeys.api.Region r0 = r0.s()
                com.assaabloy.mobilekeys.api.Region r2 = com.assaabloy.mobilekeys.api.Region.CN
                if (r0 != r2) goto L76
                int r9 = com.assaabloy.mobilekeys.api.internal.statistics.i.e.a
                int r9 = r9 + 53
                int r9 = r9 % 128
                com.assaabloy.mobilekeys.api.internal.statistics.i.e.c = r9
                return r1
            L76:
                com.assaabloy.mobilekeys.api.internal.statistics.i r9 = com.assaabloy.mobilekeys.api.internal.statistics.i.this
                com.assaabloy.mobilekeys.api.analytics.AuthorizationResponse r9 = com.assaabloy.mobilekeys.api.internal.statistics.i.a(r9, r10)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class h extends AbstractCoroutineContextElement implements m0 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long c;
        private static int d;
        private /* synthetic */ i e;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, short r7, byte r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.h.$$a
                int r8 = r8 * 4
                int r8 = 3 - r8
                int r7 = r7 + 107
                int r6 = r6 * 2
                int r6 = 1 - r6
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r6
                r5 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r6) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r3 = r0[r8]
            L26:
                int r3 = -r3
                int r7 = r7 + r3
                r3 = r5
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.h.$$c(short, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            a = 1;
            c = 1151430710109537255L;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(m0.b bVar, i iVar) {
            super(bVar);
            this.e = iVar;
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.q qVar = new com.e.b.q();
            char[] cArrA = com.e.b.q.a(c ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            $10 = ($11 + 71) % 128;
            while (true) {
                int i2 = qVar.b;
                if (i2 >= cArrA.length) {
                    String str2 = new String(cArrA, 4, cArrA.length - 4);
                    $10 = ($11 + 49) % 128;
                    objArr[0] = str2;
                    return;
                }
                int i3 = i2 - 4;
                qVar.e = i3;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(c)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int i4 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1982;
                        int keyRepeatDelay = 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                        byte b = (byte) 0;
                        byte b2 = (byte) (b + 1);
                        String str$$c = $$c(b, b2, (byte) (b2 - 1));
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i4, keyRepeatDelay, cResolveOpacity, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 2079, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 19, (char) (56877 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1600006126, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{31, 35, 35, -21};
            $$b = 15;
        }

        public final void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) throws Throwable {
            Log4KeysLogger log4KeysLoggerE;
            Object obj;
            int i = d + 65;
            a = i % 128;
            if (i % 2 == 0) {
                log4KeysLoggerE = i.e(this.e);
                Object[] objArr = new Object[1];
                f("࿓爟䏢ྰ啨纮චஉ鏆넓ꤛ潨㝶ⷧ앺탇\uda9d蹃惞㒣縡\ueaa7ﰷ頞ɐ䚂ᾂﷲꗺꌨ민愆䤚Έ휒씧\uecbd硦犾⚟烇퐎踑詵ᐳギ⩿\uefd6랟", ViewConfiguration.getTouchSlop() % 58, objArr);
                obj = objArr[0];
            } else {
                log4KeysLoggerE = i.e(this.e);
                Object[] objArr2 = new Object[1];
                f("࿓爟䏢ྰ啨纮චஉ鏆넓ꤛ潨㝶ⷧ앺탇\uda9d蹃惞㒣縡\ueaa7ﰷ頞ɐ䚂ᾂﷲꗺꌨ민愆䤚Έ휒씧\uecbd硦犾⚟烇퐎踑詵ᐳギ⩿\uefd6랟", ViewConfiguration.getTouchSlop() >> 8, objArr2);
                obj = objArr2[0];
            }
            log4KeysLoggerE.error(((String) obj).intern(), th2);
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.statistics.i$i, reason: collision with other inner class name */
    public static final class C0107i extends Lambda implements Function1<z, Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static char b;
        private static int c;
        private static int f;
        private static int h;
        private static char[] i;
        private /* synthetic */ z e;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r7, byte r8, short r9) {
            /*
                int r8 = 121 - r8
                int r9 = r9 * 4
                int r9 = 4 - r9
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.C0107i.$$a
                int r7 = r7 * 2
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r7
                r8 = r9
                r4 = r2
                goto L28
            L15:
                r3 = r2
            L16:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L23
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L23:
                r3 = r0[r9]
                r6 = r9
                r9 = r8
                r8 = r6
            L28:
                int r3 = -r3
                int r9 = r9 + r3
                int r8 = r8 + 1
                r3 = r9
                r9 = r8
                r8 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.C0107i.$$c(short, byte, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            h = 0;
            f = 1;
            a = -5063132714524906105L;
            c = 1553941403;
            b = (char) 28039;
            i = new char[]{31604, 31459, 31446, 31455, 31453, 31450, 31448, 31503, 31498, 31445, 31445, 31471, 31444, 31440, 31467, 31441, 31442, 31706, 31676, 31673, 31670, 31664, 31656, 31642, 31644, 31617, 31645, 31639, 31667, 31683, 31653, 31636, 31644, 31647, 31674, 31694, 31671, 31664, 31656, 31642, 31644, 31617, 31645, 31639, 31673, 31688, 31665, 31674, 31680, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31672, 31641, 31646, 31617, 31644, 31641, 31617, 31649, 31688, 31657, 31646, 31617, 31644, 31646, 31622, 31680, 31639, 31639, 31655, 31657, 31638, 31636, 31638, 31639, 31634, 31656, 31695, 31677, 31646, 31679, 31649, 31617, 31641, 31644, 31617, 31646, 31641, 31672, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31641, 31643, 31638, 31683, 31638, 31655, 31659, 31642, 31642, 31643, 31638, 31644, 31634, 31656, 31634, 31639, 31638, 31651, 31569, 31595, 31597, 31594, 31597, 31575, 31574, 31598, 31599, 31687, 31646, 31617, 31644, 31641, 31617, 31649, 31679, 31646, 31677, 31664, 31662, 31640, 31642, 31639, 31642, 31620, 31619, 31643, 31635, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31672};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0107i(z zVar) {
            super(1);
            this.e = zVar;
        }

        public static Object[] d(Context context, int i2, int i3) {
            char c2;
            Object obj = null;
            if (context == null) {
                Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                int i4 = ~i2;
                int i5 = i3 + 1752089220 + (((~((-768997409) | i4)) | 763365376 | (~(41283963 | i4))) * (-1136)) + (((~((-768997409) | i2)) | (~(41283963 | i2)) | (~((-35651932) | i4))) * (-568)) + (((~(i2 | (-763365377))) | (~(i4 | (-41283964))) | (~(768997408 | i4))) * 568);
                int i10 = i5 ^ (i5 << 13);
                int i11 = i10 ^ (i10 >>> 17);
                return objArr;
            }
            try {
                c2 = 3;
                try {
                    Object[] objArr2 = new Object[1];
                    g((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, "\u0000\u0000\u0000\u0000", "遧샡欣\uefbb┬圊텞\ua462e̞⣷ꧺĲ鼆乀\uf527墏忮쀉Ფ呧뀫庎煈ꖍ寅\uf2d0鲝\ud93a┸̠褔ఴ雂أ塢㒜樃", (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), "ꥩѭ嵦鎝", objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                    Object[] objArr4 = new Object[1];
                    j(false, "\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{17, 31, 1, 1}, objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        Object[] objArr6 = new Object[1];
                        g((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0000\u0000\u0000\u0000", "遧샡欣\uefbb┬圊텞\ua462e̞⣷ꧺĲ鼆乀\uf527墏忮쀉Ფ呧뀫庎煈ꖍ寅\uf2d0鲝\ud93a┸̠褔ఴ雂أ塢㒜樃", (char) ExpandableListView.getPackedPositionGroup(0L), "ꥩѭ嵦鎝", objArr6);
                        objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                        char c3 = '0';
                        Object[] objArr7 = new Object[1];
                        g(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) - 916420151, "\u0000\u0000\u0000\u0000", "\ue6feᠣ鬌쪦엢良禝\uef6b磺储ℶ布\uf551ᷔ꾡虗ᐄ\uf1e5뉂흰K䍭某秦왟撯\ue936\uef72湃춓缎", (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 28346), "졵悉뫉셮", objArr7);
                        try {
                            Object[] objArr8 = {((String) objArr7[0]).intern()};
                            Object[] objArr9 = new Object[1];
                            g(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), "\u0000\u0000\u0000\u0000", "遧샡欣\uefbb┬圊텞\ua462e̞⣷ꧺĲ鼆乀\uf527墏忮쀉Ფ呧뀫庎煈ꖍ寅\uf2d0鲝\ud93a┸̠褔ఴ雂أ塢㒜樃", (char) Color.blue(0), "ꥩѭ嵦鎝", objArr9);
                            objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                            try {
                                Object[] objArr10 = new Object[1];
                                j(false, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", new int[]{48, 23, 0, 0}, objArr10);
                                Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                Object[] objArr11 = new Object[1];
                                g(1444423407 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "\u0000\u0000\u0000\u0000", "晞褆殼뚔ᴎ贇\uebca鹨鸁猄\ueb3b沂\uea58\u058b鐫娳輶", (char) (Color.red(0) + 64301), "\uef29ᠦⵖꗻ", objArr11);
                                Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                try {
                                    Object[] objArr12 = new Object[1];
                                    j(false, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", new int[]{48, 23, 0, 0}, objArr12);
                                    Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                    Object[] objArr13 = new Object[1];
                                    g(1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "馲\uf19c≉틉괏괢㖨디뤇玅髻\ued2f༻\uf2a9", (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 61597), "≴ఒ鴈櫰", objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                        Object[] objArr15 = new Object[1];
                                        j(true, "\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000", new int[]{71, 33, 0, 30}, objArr15);
                                        Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                        Object[] objArr16 = new Object[1];
                                        j(false, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000", new int[]{104, 14, 0, 6}, objArr16);
                                        Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        Object[] objArr17 = new Object[1];
                                        g(ViewConfiguration.getTapTimeout() >> 16, "\u0000\u0000\u0000\u0000", "牕蜜樯ᦡ蝰套⑽\uddda㳍쨕㾝䧹憦㿩씀㥴扔赧Ꚏ雯곀鯧㎴勣ᅜ\u2e72汑皷鉯症", (char) (47064 - Color.blue(0)), "ꠙፂ\ud826얷", objArr17);
                                        Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                        Object[] objArr18 = new Object[1];
                                        j(false, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000", new int[]{118, 10, 51, 0}, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i12 = 0;
                                        while (i12 < length) {
                                            Object obj2 = objArr19[i12];
                                            Object[] objArr20 = new Object[1];
                                            g((ViewConfiguration.getLongPressTimeout() >> 16) - 731134637, "\u0000\u0000\u0000\u0000", "䵎싸뛅Ⅷ䂲", (char) (8815 - View.combineMeasuredStates(0, 0)), "卂毅濔蜢", objArr20);
                                            try {
                                                Object[] objArr21 = {((String) objArr20[0]).intern()};
                                                Object[] objArr22 = new Object[1];
                                                g(49850 - AndroidCharacter.getMirror(c3), "\u0000\u0000\u0000\u0000", "䲑웼\u0e6b\uf609\uea3d꽇뜂袒峒ᨒ埲댉̷ឧ֫圱艙덱蜉杂牡㊟蔬ꮲ▛㹆鸡꜁躁엧峛钢鬗舥ﴭଅꈣ", (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), "諻\uf0c2犈\uecc1", objArr22);
                                                Class<?> cls5 = Class.forName(((String) objArr22[0]).intern());
                                                Object[] objArr23 = new Object[1];
                                                g(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) - 22802282, "\u0000\u0000\u0000\u0000", "䇪롛佬ᄜ\u05c9嬵ꀢᗃ䃨박茴", (char) (ViewConfiguration.getTapTimeout() >> 16), "隥ꐐ曾黳", objArr23);
                                                Object objInvoke3 = cls5.getMethod(((String) objArr23[0]).intern(), String.class).invoke(obj, objArr21);
                                                try {
                                                    Object[] objArr24 = new Object[1];
                                                    j(false, "\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001", new int[]{128, 28, 0, 19}, objArr24);
                                                    Class<?> cls6 = Class.forName(((String) objArr24[0]).intern());
                                                    Object[] objArr25 = new Object[1];
                                                    g(803337824 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "⡝뮓Ʊ鏫ዽဠ跤콼︎\udba4랜", (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), "彛\ue1f6漯蹰", objArr25);
                                                    try {
                                                        Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[0]).intern(), null).invoke(obj2, null))};
                                                        c3 = '0';
                                                        Object[] objArr27 = new Object[1];
                                                        g(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) - 1997487477, "\u0000\u0000\u0000\u0000", "䲑웼\u0e6b\uf609\uea3d꽇뜂袒峒ᨒ埲댉̷ឧ֫圱艙덱蜉杂牡㊟蔬ꮲ▛㹆鸡꜁躁엧峛钢鬗舥ﴭଅꈣ", (char) Color.red(0), "諻\uf0c2犈\uecc1", objArr27);
                                                        Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                        Object[] objArr28 = new Object[1];
                                                        g(2036553132 - View.resolveSize(0, 0), "\u0000\u0000\u0000\u0000", "쏍旝䖒ᓁ랏뒵\ue54b\udac2Ǚ\uab1f咀᪐肮糧⫮쎛轸\udd39܃", (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 20341), "걥捕瑹ŏ", objArr28);
                                                        Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                        for (int i13 = 0; i13 < 2; i13++) {
                                                            Object obj3 = objArr3[i13];
                                                            try {
                                                                Object[] objArr29 = new Object[1];
                                                                g(1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "⺵熘\ue721囤䲪멖灋穸㵺퐕ꓠ킾ᒟ鎨᠄\uf3b4ﮣ㫷핫涢\udfd1绻읡鶇⸽玔依䤺Κꅚ魰米ⶉ먤", (char) Color.red(0), "婽㲴\udb3a㦕", objArr29);
                                                                Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                                Object[] objArr30 = new Object[1];
                                                                g((-2135114844) - View.MeasureSpec.makeMeasureSpec(0, 0), "\u0000\u0000\u0000\u0000", "召窛졽묡줵漉欈頞\u0c74ⷿ痥⎣ݱ\uf767䷔联곢ﳜ鉝弘둁츇퓴", (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "ꐩ벻ꊀꚝ", objArr30);
                                                                if (obj3.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr31 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                                                                    int i14 = ~i2;
                                                                    int i15 = ~((-393168647) | i14);
                                                                    int i16 = ~((-334544799) | i2);
                                                                    int i17 = i3 + (-1095689144) + ((i15 | i16) * 1150) + (((~(334544798 | i14)) | i16) * (-575)) + (((~(i14 | 393168646)) | (~((-393168647) | i2))) * 575) + 16;
                                                                    int i18 = (i17 << 13) ^ i17;
                                                                    int i19 = i18 ^ (i18 >>> 17);
                                                                    return objArr31;
                                                                }
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i12++;
                                                        obj = null;
                                                    } catch (Throwable th3) {
                                                        Throwable cause2 = th3.getCause();
                                                        if (cause2 != null) {
                                                            throw cause2;
                                                        }
                                                        throw th3;
                                                    }
                                                } catch (Throwable th4) {
                                                    Throwable cause3 = th4.getCause();
                                                    if (cause3 != null) {
                                                        throw cause3;
                                                    }
                                                    throw th4;
                                                }
                                            } catch (Throwable th5) {
                                                Throwable cause4 = th5.getCause();
                                                if (cause4 != null) {
                                                    throw cause4;
                                                }
                                                throw th5;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        Throwable cause5 = th6.getCause();
                                        if (cause5 != null) {
                                            throw cause5;
                                        }
                                        throw th6;
                                    }
                                } catch (Throwable th7) {
                                    Throwable cause6 = th7.getCause();
                                    if (cause6 != null) {
                                        throw cause6;
                                    }
                                    throw th7;
                                }
                            } catch (Throwable th8) {
                                Throwable cause7 = th8.getCause();
                                if (cause7 != null) {
                                    throw cause7;
                                }
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            Throwable cause8 = th9.getCause();
                            if (cause8 != null) {
                                throw cause8;
                            }
                            throw th9;
                        }
                    } catch (Throwable th10) {
                        Throwable cause9 = th10.getCause();
                        if (cause9 != null) {
                            throw cause9;
                        }
                        throw th10;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                c2 = 3;
            }
            Object[] objArr32 = new Object[4];
            objArr32[0] = new int[]{i2};
            objArr32[1] = new int[]{i2};
            objArr32[c2] = new int[1];
            objArr32[2] = null;
            int iMyPid = Process.myPid();
            int i20 = i3 + (-657984918) + (((~(iMyPid | 337500957)) | (-392166304)) * 305) + (((~((~iMyPid) | 337500957)) | (-390212488)) * 305);
            int i21 = i20 ^ (i20 << 13);
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr32[c2])[0] = i22 ^ (i22 << 5);
            return objArr32;
        }

        private void e(@NotNull z zVar) throws Throwable {
            Intrinsics.checkNotNullParameter(zVar, ResidentOffersDataFactory.EMPTY_STRING);
            Map<String, ? extends Object> mutableMap = MapsKt.toMutableMap(zVar.h());
            Object[] objArr = new Object[1];
            g(View.combineMeasuredStates(0, 0), "\u0000\u0000\u0000\u0000", "▥埱䋂ᜅꊮ⾤蹝埳\uefa6悯\udd3a\uf800펥ﯥ", (char) (51487 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), "ퟕ\u0edaΆ뇉", objArr);
            String strIntern = ((String) objArr[0]).intern();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Object[] objArr2 = {i.this};
            mutableMap.put(strIntern, Long.valueOf(timeUnit.toHours(((com.assaabloy.mobilekeys.api.internal.b.a) i.b((int) Process.getStartUptimeMillis(), objArr2, Thread.activeCount(), -1110170906, new Random().nextInt(), 1110170907, Thread.currentThread().getPriority())).u())));
            Object[] objArr3 = new Object[1];
            j(false, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{0, 17, 186, 0}, objArr3);
            mutableMap.put(((String) objArr3[0]).intern(), Boolean.valueOf(i.d(i.this).d()));
            Log4KeysLogger log4KeysLoggerE = i.e(i.this);
            StringBuilder sb = new StringBuilder();
            Object[] objArr4 = new Object[1];
            g(ViewConfiguration.getKeyRepeatTimeout() >> 16, "\u0000\u0000\u0000\u0000", "\uf177럶쟨⮍︌涎讲謮", (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "ⲟ弍ͽ\uf5aa", objArr4);
            sb.append(((String) objArr4[0]).intern());
            sb.append(zVar.i());
            Object[] objArr5 = new Object[1];
            g((-1217255241) - ExpandableListView.getPackedPositionType(0L), "\u0000\u0000\u0000\u0000", "\ue60eᙡ寉굕䁣િ郙尳辑\ue3ba寨㾉嗻⁋䋪瘫\ue6fb醐塻", (char) (3725 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), "뜆爨趷阎", objArr5);
            sb.append(((String) objArr5[0]).intern());
            log4KeysLoggerE.debug(sb.toString());
            z zVar2 = this.e;
            if ((zVar2 instanceof ah) || (zVar2 instanceof ag)) {
                Object[] objArr6 = new Object[1];
                g(1924027723 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u0000\u0000\u0000\u0000", "塣\ud8be聚嗻꜎걇㟔漰볏\ue3d8ງ᳡\uf5a7", (char) (56964 - ExpandableListView.getPackedPositionGroup(0L)), "䯔깕葲壞", objArr6);
                mutableMap.put(((String) objArr6[0]).intern(), Boolean.valueOf(ContextUtilKtKt.isInForeground(i.f(i.this))));
            }
            Object[] objArr7 = {i.this};
            com.assaabloy.mobilekeys.api.analytics.e eVar = (com.assaabloy.mobilekeys.api.analytics.e) i.b(new Random().nextInt(), objArr7, (int) Runtime.getRuntime().freeMemory(), 1241017655, Process.myUid(), -1241017655, (int) Runtime.getRuntime().freeMemory());
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                h = (f + 95) % 128;
                eVar = null;
            }
            eVar.b(zVar.i().a(), mutableMap);
            f = (h + 13) % 128;
        }

        private static void g(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            char[] charArray3;
            if (str3 != null) {
                charArray = str3.toCharArray();
                $10 = ($11 + 39) % 128;
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            int i3 = 2;
            int i4 = 0;
            if (str2 != null) {
                int i5 = $10 + 107;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    charArray2 = str2.toCharArray();
                    int i10 = 62 / 0;
                } else {
                    charArray2 = str2.toCharArray();
                }
            } else {
                charArray2 = str2;
            }
            char[] cArr2 = charArray2;
            boolean z = true;
            if (str != null) {
                int i11 = $11 + 1;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
                    charArray3 = str.toCharArray();
                    int i12 = 47 / 0;
                } else {
                    charArray3 = str.toCharArray();
                }
            } else {
                charArray3 = str;
            }
            char[] cArr3 = charArray3;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr4 = new char[length];
            int length2 = cArr3.length;
            char[] cArr5 = new char[length2];
            System.arraycopy(cArr, 0, cArr4, 0, length);
            System.arraycopy(cArr3, 0, cArr5, 0, length2);
            cArr4[0] = (char) (cArr4[0] ^ c2);
            cArr5[2] = (char) (cArr5[2] + ((char) i2));
            int length3 = cArr2.length;
            char[] cArr6 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $11 = ($10 + 119) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(839 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i4), (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1)) + 16, (char) (59308 - (ViewConfiguration.getPressedStateDuration() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1200 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 18, (char) ((-1) - (ExpandableListView.getPackedPositionForChild(i4, i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i4, i4) == 0L ? 0 : -1))), 1884845281, false, $$c(b2, (byte) $$b, b2), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i13 = cArr4[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr5[iIntValue]);
                    objArr4[z] = Integer.valueOf(i13);
                    objArr4[i4] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) i4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(i4) + 2138, 20 - (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), -668933860, false, $$c(b3, (byte) (b3 | 9), b3), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i14 = cArr4[iIntValue2] * 32718;
                    char c3 = cArr5[iIntValue];
                    int i15 = i3;
                    Object[] objArr5 = new Object[i15];
                    objArr5[z] = Integer.valueOf(c3);
                    objArr5[i4] = Integer.valueOf(i14);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        int i16 = i4;
                        byte b4 = (byte) i16;
                        byte b5 = b4;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - KeyEvent.getDeadChar(i16, i16), Color.red(i16) + 20, (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                    }
                    cArr5[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c4 = hVar.e;
                    cArr4[iIntValue2] = c4;
                    int i17 = hVar.d;
                    cArr6[i17] = (char) (((((long) (c4 ^ cArr2[i17])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i17 + 1;
                    z = z;
                    i3 = i15;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr6);
        }

        static void init$0() {
            $$a = new byte[]{17, -32, 61, -42};
            $$b = 8;
        }

        private static void j(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i2;
            char[] cArr;
            int length;
            char[] cArr2;
            int i3;
            String str2 = str;
            int i4 = $11 + 27;
            $10 = i4 % 128;
            Object bytes = str2;
            if (i4 % 2 != 0) {
                throw null;
            }
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i5 = 0;
            int i10 = iArr[0];
            int i11 = iArr[1];
            int i12 = iArr[2];
            int i13 = iArr[3];
            char[] cArr3 = i;
            Class cls = Integer.TYPE;
            if (cArr3 != null) {
                int i14 = $11 + 51;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    length = cArr3.length;
                    cArr2 = new char[length];
                    i3 = 1;
                } else {
                    length = cArr3.length;
                    cArr2 = new char[length];
                    i3 = 0;
                }
                while (i3 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b2 = (byte) i5;
                            byte b3 = (byte) (b2 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1934 - Color.red(i5), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1365535612, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                        }
                        cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i3++;
                        $11 = ($10 + 15) % 128;
                        bArr = bArr;
                        i5 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr2;
            }
            byte[] bArr2 = bArr;
            char[] cArr4 = new char[i11];
            System.arraycopy(cArr3, i10, cArr4, 0, i11);
            if (bArr2 != null) {
                $11 = ($10 + 83) % 128;
                char[] cArr5 = new char[i11];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i15 = sVar.e;
                    if (i15 >= i11) {
                        break;
                    }
                    if (bArr2[i15] == 1) {
                        $11 = ($10 + 81) % 128;
                        Object[] objArr3 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 + 3);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - (Process.myTid() >> 22), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19, (char) Color.blue(0), 1956421081, false, $$c(b4, b5, (byte) (b5 - 3)), new Class[]{cls, cls});
                        }
                        cArr5[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1621;
                            int size = 18 - View.MeasureSpec.getSize(0);
                            char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            byte length2 = (byte) $$a.length;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, size, offsetAfter, -1206098790, false, $$c((byte) 0, length2, (byte) (length2 - 4)), new Class[]{cls, cls});
                        }
                        cArr5[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                        $11 = ($10 + 33) % 128;
                    }
                    c2 = cArr5[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 422, 55 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                cArr4 = cArr5;
            }
            if (i13 > 0) {
                char[] cArr6 = new char[i11];
                System.arraycopy(cArr4, 0, cArr6, 0, i11);
                int i16 = i11 - i13;
                System.arraycopy(cArr6, 0, cArr4, i16, i13);
                System.arraycopy(cArr6, i13, cArr4, 0, i16);
            }
            if (z) {
                int i17 = $10 + 25;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    cArr = new char[i11];
                    i2 = 0;
                } else {
                    i2 = 0;
                    cArr = new char[i11];
                }
                sVar.e = i2;
                while (true) {
                    int i18 = sVar.e;
                    if (i18 >= i11) {
                        break;
                    }
                    $11 = ($10 + 65) % 128;
                    cArr[i18] = cArr4[(i11 - i18) - 1];
                    sVar.e = i18 + 1;
                }
                cArr4 = cArr;
            }
            if (i12 > 0) {
                int i19 = $10 + 31;
                $11 = i19 % 128;
                int i20 = i19 % 2;
                sVar.e = 0;
                while (true) {
                    int i21 = sVar.e;
                    if (i21 >= i11) {
                        break;
                    }
                    cArr4[i21] = (char) (cArr4[i21] - iArr[2]);
                    sVar.e = i21 + 1;
                    $11 = ($10 + 61) % 128;
                }
            }
            objArr[0] = new String(cArr4);
        }

        public final /* synthetic */ Object invoke(Object obj) throws Throwable {
            h = (f + 99) % 128;
            e((z) obj);
            Unit unit = Unit.INSTANCE;
            int i2 = h + 125;
            f = i2 % 128;
            if (i2 % 2 != 0) {
                return unit;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, int r7, byte r8) {
        /*
            int r7 = 104 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.$$c
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L18
            r3 = r0
            r4 = r2
            r0 = r7
            r7 = r6
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r6 = r6 + r0
            int r7 = r7 + 1
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.$$e(byte, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        E = 0;
        H = 1;
        C = 0;
        A = 1;
        a();
        KeyEvent.getMaxKeyCode();
        AudioTrack.getMinVolume();
        ViewConfiguration.getScrollBarFadeDuration();
        TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
        SystemClock.elapsedRealtime();
        ExpandableListView.getPackedPositionForChild(0, 0);
        ViewConfiguration.getLongPressTimeout();
        KeyEvent.normalizeMetaState(0);
        ViewConfiguration.getPressedStateDuration();
        Color.argb(0, 0, 0, 0);
        ViewConfiguration.getMaximumDrawingCacheSize();
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
        Process.getElapsedCpuTime();
        CdmaCellLocation.convertQuartSecToDecDegrees(0);
        Color.alpha(0);
        ViewConfiguration.getMaximumFlingVelocity();
        View.MeasureSpec.getMode(0);
        ExpandableListView.getPackedPositionGroup(0L);
        View.resolveSize(0, 0);
        ViewConfiguration.getDoubleTapTimeout();
        ImageFormat.getBitsPerPixel(0);
        TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
        View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewConfiguration.getDoubleTapTimeout();
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
        ViewConfiguration.getScrollDefaultDelay();
        View.getDefaultSize(0, 0);
        View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewConfiguration.getFadingEdgeLength();
        ExpandableListView.getPackedPositionGroup(0L);
        ViewConfiguration.getTapTimeout();
        SystemClock.uptimeMillis();
        TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
        Color.green(0);
        TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
        ViewConfiguration.getJumpTapTimeout();
        SystemClock.elapsedRealtime();
        Process.getElapsedCpuTime();
        ViewConfiguration.getFadingEdgeLength();
        Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
        Gravity.getAbsoluteGravity(0, 0);
        TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
        View.combineMeasuredStates(0, 0);
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
        TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
        Color.green(0);
        ViewConfiguration.getDoubleTapTimeout();
        ViewConfiguration.getEdgeSlop();
        Color.argb(0, 0, 0, 0);
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        ExpandableListView.getPackedPositionChild(0L);
        View.MeasureSpec.getMode(0);
        SystemClock.uptimeMillis();
        TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
        View.MeasureSpec.makeMeasureSpec(0, 0);
        SystemClock.currentThreadTimeMillis();
        TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
        KeyEvent.normalizeMetaState(0);
        Color.red(0);
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
        KeyEvent.getModifierMetaStateMask();
        ViewConfiguration.getKeyRepeatDelay();
        ViewConfiguration.getKeyRepeatDelay();
        ViewConfiguration.getLongPressTimeout();
        TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
        TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
        ViewConfiguration.getTouchSlop();
        PointF.length(0.0f, 0.0f);
        ViewConfiguration.getKeyRepeatTimeout();
        KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
        SystemClock.currentThreadTimeMillis();
        Color.rgb(0, 0, 0);
        ViewConfiguration.getEdgeSlop();
        TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        ViewConfiguration.getDoubleTapTimeout();
        TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
        Drawable.resolveOpacity(0, 0);
        AudioTrack.getMaxVolume();
        ExpandableListView.getPackedPositionForGroup(0);
        AndroidCharacter.getMirror('0');
        new d((byte) 0);
        w = d.e.a;
        int i = E + 19;
        H = i % 128;
        if (i % 2 == 0) {
            int i2 = 58 / 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    private i(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.b.a aVar, @NotNull com.assaabloy.mobilekeys.api.internal.c.c cVar, @NotNull String str, @NotNull ApiConfiguration apiConfiguration, @NotNull com.assaabloy.mobilekeys.api.internal.f.c cVar2, @NotNull List<? extends k> list, @NotNull com.assaabloy.mobilekeys.api.internal.b.e eVar, @NotNull l0 l0Var) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(apiConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(l0Var, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = context;
        this.d = aVar;
        this.a = cVar;
        this.b = str;
        this.c = apiConfiguration;
        this.g = cVar2;
        this.i = list;
        this.j = eVar;
        this.f = new ab(c(aVar), com.assaabloy.mobilekeys.api.internal.b.d.e(context));
        this.h = w;
        boolean zE = e(context);
        this.k = zE;
        try {
            Object[] objArr = {i.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            Log4KeysLogger log4KeysLogger = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 704, (ViewConfiguration.getTouchSlop() >> 8) + 42, (char) (4770 - Color.argb(0, 0, 0, 0)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.n = log4KeysLogger;
            this.m = apiConfiguration.eventParameters();
            this.s = ResidentOffersDataFactory.EMPTY_STRING;
            this.t = ResidentOffersDataFactory.EMPTY_STRING;
            this.p = ResidentOffersDataFactory.EMPTY_STRING;
            h hVar = new h(m0.e0, this);
            this.q = hVar;
            this.y = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)).plus(hVar));
            Object[] objArr2 = new Object[1];
            F((byte) (6 - Color.red(0)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1994763788, (-412760659) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (short) Color.blue(0), (ViewConfiguration.getJumpTapTimeout() >> 16) - 19, objArr2);
            log4KeysLogger.debug(((String) objArr2[0]).intern(), Boolean.valueOf(zE), Boolean.FALSE);
            this.r = aVar.s();
            d.e.C0106d c0106d = d.e.d;
            String strDisplayName = com.assaabloy.mobilekeys.api.internal.r.a.d(aVar.q()).displayName();
            Intrinsics.checkNotNullExpressionValue(strDisplayName, ResidentOffersDataFactory.EMPTY_STRING);
            this.h = d.e.C0106d.a(strDisplayName, this.r);
            String strX = aVar.x();
            if (strX != null) {
                try {
                    Gson gson = new Gson();
                    byte[] bArr = $$a;
                    byte b2 = bArr[24];
                    Object[] objArr3 = new Object[1];
                    G(b2, bArr[37], b2, objArr3);
                    this.o = (AuthorizationResponse) GsonInstrumentation.fromJson(gson, strX, Class.forName((String) objArr3[0]));
                } catch (JsonParseException unused) {
                }
            }
            a(this.e);
            b();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static void F(byte b2, int i, int i2, short s, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int i5;
        int i10;
        int i11;
        int length;
        byte[] bArr;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        char c2 = 2;
        try {
            int i12 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(x)};
            int i13 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1142;
                int i14 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                byte[] bArr2 = $$c;
                byte b3 = (byte) (bArr2[2] - 1);
                byte length2 = (byte) bArr2.length;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, i14, cIndexOf, -1683136635, false, $$e(b3, length2, (byte) (length2 - 4)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            boolean z2 = iIntValue == -1;
            if (z2) {
                $10 = ($11 + 103) % 128;
                byte[] bArr3 = z;
                if (bArr3 != null) {
                    int length3 = bArr3.length;
                    byte[] bArr4 = new byte[length3];
                    int i15 = 0;
                    while (i15 < length3) {
                        Object[] objArr3 = {Integer.valueOf(bArr3[i15])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1348;
                            int bitsPerPixel = ImageFormat.getBitsPerPixel(i13) + 20;
                            char keyRepeatDelay = (char) (40574 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                            byte b4 = (byte) ($$c[c2] - 1);
                            byte b5 = (byte) (b4 + 3);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, bitsPerPixel, keyRepeatDelay, 174696306, false, $$e(b4, b5, (byte) (b5 - 3)), new Class[]{cls});
                        }
                        bArr4[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i12 = i12;
                        i13 = i13;
                        c2 = 2;
                    }
                    bArr3 = bArr4;
                }
                i4 = i12;
                int i16 = i13;
                j = -4629929882874451924L;
                if (bArr3 != null) {
                    byte[] bArr5 = z;
                    Object[] objArr4 = new Object[2];
                    objArr4[i4] = Integer.valueOf(u);
                    objArr4[i16] = Integer.valueOf(i2);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        int i17 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1141;
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i16, i16));
                        byte[] bArr6 = $$c;
                        byte b10 = (byte) (bArr6[2] - 1);
                        byte length4 = (byte) bArr6.length;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i17, scrollBarSize, cLastIndexOf, -1683136635, false, $$e(b10, length4, (byte) (length4 - 4)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr5[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) x) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) B[i2 + ((int) (((long) u) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) x) ^ (-4629929882874451924L))));
                }
            } else {
                i4 = 1;
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i18 = ($10 + 41) % 128;
                $11 = i18;
                int i19 = ((i2 + iIntValue) - 2) + ((int) (((long) u) ^ j));
                if (z2) {
                    i5 = i4;
                } else {
                    $10 = (i18 + 125) % 128;
                    i5 = 0;
                }
                lVar.c = i19 + i5;
                int i20 = v;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i20);
                objArr5[i4] = Integer.valueOf(i);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    int scrollDefaultDelay = 2158 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 20;
                    char cBlue = (char) (9700 - Color.blue(0));
                    byte b11 = $$c[2];
                    byte b12 = (byte) (b11 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, iResolveSizeAndState, cBlue, 936435359, false, $$e(b12, (byte) (b12 | 6), (byte) (b11 - 1)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr7 = z;
                if (bArr7 != null) {
                    int i21 = $11 + 101;
                    $10 = i21 % 128;
                    if (i21 % 2 != 0) {
                        length = bArr7.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr7.length;
                        bArr = new byte[length];
                    }
                    for (int i22 = 0; i22 < length; i22++) {
                        bArr[i22] = (byte) (((long) bArr7[i22]) ^ j);
                    }
                    bArr7 = bArr;
                }
                if (bArr7 != null) {
                    i10 = i4;
                    i11 = i10;
                } else {
                    i10 = i4;
                    i11 = 0;
                }
                lVar.e = i10;
                while (lVar.e < iIntValue) {
                    if (i11 != 0) {
                        byte[] bArr8 = z;
                        int i23 = lVar.c;
                        lVar.c = i23 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr8[i23]) ^ j)) + s)) ^ b2));
                        $10 = ($11 + 13) % 128;
                    } else {
                        short[] sArr = B;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i24]) ^ j)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
                    $10 = ($11 + 15) % 128;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void G(int r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.i.$$a
            int r6 = r6 * 4
            int r6 = 99 - r6
            int r8 = r8 * 4
            int r1 = r8 + 60
            byte[] r1 = new byte[r1]
            int r8 = r8 + 59
            r2 = 0
            if (r0 != 0) goto L18
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L30
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L28:
            int r7 = r7 + 1
            r3 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r3
            r3 = r5
        L30:
            int r7 = -r7
            int r6 = r6 + r7
            int r6 = r6 + (-6)
            r7 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.G(int, byte, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x017b  */
    /* JADX WARN: Code duplicated, block: B:42:0x017c  */
    private static void I(int i, boolean z2, String str, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        char[] cArr;
        Throwable cause;
        int i5;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i2];
        int i10 = 0;
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            char c2 = charArray[i11];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr2[i11] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(D);
                objArr2[i10] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1274;
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10) + 20;
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    i5 = 224540892;
                    byte b2 = (byte) ($$c[2] - 1);
                    byte b3 = (byte) (b2 + 2);
                    String str$$e = $$e(b2, b3, (byte) (b3 - 2));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, iLastIndexOf, jumpTapTimeout, 852698796, false, str$$e, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    int i12 = i10;
                    int iRgb = (-16776055) - Color.rgb(i12, i12, i12);
                    int defaultSize = 19 - View.getDefaultSize(i12, i12);
                    char offsetAfter = (char) (4786 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i12));
                    byte b4 = (byte) ($$c[2] - 1);
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, defaultSize, offsetAfter, -1425669691, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i10 = 0;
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
            $11 = ($10 + 95) % 128;
            mVar.c = i;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i13 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr3, i14, cArr2, 0, i2 - i14);
        }
        if (z2) {
            int i15 = $11 + 83;
            $10 = i15 % 128;
            if (i15 % 2 != 0) {
                cArr = new char[i2];
                i4 = 0;
            } else {
                i4 = 0;
                cArr = new char[i2];
            }
            mVar.d = i4;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i2) {
                    break;
                }
                cArr[i16] = cArr2[(i2 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    int i17 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1160;
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19;
                    char offsetAfter2 = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 4786);
                    byte b10 = (byte) ($$c[2] - 1);
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i17, keyRepeatDelay, offsetAfter2, -1425669691, false, $$e(b10, b11, b11), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            $11 = ($10 + 105) % 128;
            cArr2 = cArr;
        }
        objArr[0] = new String(cArr2);
    }

    public static final /* synthetic */ AuthorizationResponse a(i iVar) {
        int i = A;
        int i2 = i + 125;
        C = i2 % 128;
        int i3 = i2 % 2;
        AuthorizationResponse authorizationResponse = iVar.o;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        int i5 = i + 39;
        C = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 47 / 0;
        }
        return authorizationResponse;
    }

    public static /* synthetic */ Object b(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) throws Throwable {
        Object obj;
        int i11 = ~i3;
        int i12 = ~i5;
        int i13 = ~(i11 | i12);
        int i14 = (~((~i) | i11)) | i13;
        int i15 = (~(i | i11)) | i13;
        int i16 = ~(i12 | i3);
        int i17 = i3 + i5 + i4 + (104229478 * i10) + ((-1414784667) * i2);
        int i18 = i17 * i17;
        int i19 = ((i3 * (-393484327)) - 513802240) + ((-393484327) * i5) + (i14 * 23337000) + (i15 * 23337000) + (23337000 * i16) + ((-370147328) * i4) + ((-1784676352) * i10) + ((-1146093568) * i2) + ((-1043988480) * i18);
        int i20 = ((i3 * 256725217) - 1927268364) + (i5 * 256725217) + (i14 * 872) + (i15 * 872) + (i16 * 872) + (i4 * 256726089) + (i10 * (-1692676330)) + (i2 * (-87465523)) + (i18 * 964034560);
        switch (i19 + (i20 * i20 * (-1055260672))) {
            case 1:
                return e(objArr);
            case 2:
                return d(objArr);
            case 3:
                return a(objArr);
            case 4:
                String str = (String) objArr[0];
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (str != null) {
                    if (str.length() == 0) {
                        C = (A + 41) % 128;
                    } else {
                        int i21 = (C + 111) % 128;
                        A = i21;
                        int i22 = i21 + 115;
                        C = i22 % 128;
                        if (i22 % 2 != 0) {
                            Object[] objArr2 = new Object[1];
                            I(3 >> (Process.getElapsedCpuTime() > 1L ? 1 : (Process.getElapsedCpuTime() == 1L ? 0 : -1)), true, "\u0005\b\uffff\f\u0004ￛ\n\u0004\ufffb\u0003\u0004", 4 >>> ImageFormat.getBitsPerPixel(0), 21847 >>> (ViewConfiguration.getFadingEdgeLength() % 90), objArr2);
                            obj = objArr2[0];
                        } else {
                            Object[] objArr3 = new Object[1];
                            I((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 5, true, "\u0005\b\uffff\f\u0004ￛ\n\u0004\ufffb\u0003\u0004", 10 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 159, objArr3);
                            obj = objArr3[0];
                        }
                        linkedHashMap.put(((String) obj).intern(), str);
                    }
                }
                Object[] objArr4 = new Object[1];
                F((byte) ((ViewConfiguration.getTouchSlop() >> 8) + 61), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1994763775, (-412760391) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) (Process.myTid() >> 22), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 20, objArr4);
                linkedHashMap.put(((String) objArr4[0]).intern(), ResidentOffersDataFactory.EMPTY_STRING);
                return linkedHashMap;
            case 5:
                return b(objArr);
            case 6:
                return g(objArr);
            case 7:
                i iVar = (i) objArr[0];
                kotlinx.coroutines.i.d(iVar.y, (CoroutineContext) null, (r0) null, iVar.new b(null), 3, (Object) null);
                C = (A + 53) % 128;
                return null;
            default:
                return c(objArr);
        }
    }

    public static final /* synthetic */ d.e c() {
        int i = C;
        int i2 = i + 55;
        A = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        d.e eVar = w;
        int i3 = i + 5;
        A = i3 % 128;
        if (i3 % 2 != 0) {
            return eVar;
        }
        throw null;
    }

    public static final /* synthetic */ Log4KeysLogger e(i iVar) {
        int i = C + 99;
        int i2 = i % 128;
        A = i2;
        int i3 = i % 2;
        Log4KeysLogger log4KeysLogger = iVar.n;
        if (i3 == 0) {
            throw null;
        }
        C = (i2 + 101) % 128;
        return log4KeysLogger;
    }

    public static final /* synthetic */ Context f(i iVar) {
        int i = C + 93;
        A = i % 128;
        int i2 = i % 2;
        Context context = iVar.e;
        if (i2 == 0) {
            int i3 = 35 / 0;
        }
        return context;
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.f.a g(i iVar) throws Throwable {
        C = (A + 125) % 128;
        com.assaabloy.mobilekeys.api.internal.f.a aVarG = iVar.g();
        A = (C + 29) % 128;
        return aVarG;
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.analytics.e h(i iVar) {
        Object[] objArr = {iVar};
        return (com.assaabloy.mobilekeys.api.analytics.e) b(new Random().nextInt(), objArr, (int) Runtime.getRuntime().freeMemory(), 1241017655, Process.myUid(), -1241017655, (int) Runtime.getRuntime().freeMemory());
    }

    public static final /* synthetic */ Region i(i iVar) {
        int i = C + 121;
        A = i % 128;
        int i2 = i % 2;
        Region region = iVar.r;
        if (i2 != 0) {
            return region;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{37, 18, -90, 120, -18, -4, 57, -57, -24, -6, 12, -6, -7, -16, -9, -16, 69, -69, -8, 7, -13, -9, 1, -12, 0, SeosApduFactory.INS_FS_OPS, 0, 63, -57, -21, 1, 53, -57, SeosApduFactory.INS_REMOVE, 7, -17, SeosApduFactory.INS_REMOVE, -1, 5, 0, -22, 63, -25, -58, -5, 6, -13, -9, 3, -23, 19, -25, 5, -12, -5, 22, -25, -20, -3, -5, -5, -11, 8};
        $$b = 98;
    }

    static void init$1() {
        $$c = new byte[]{31, -41, 1, -40};
        $$d = 229;
    }

    private final void j() throws JSONException {
        int i = C + 39;
        A = i % 128;
        if (i % 2 == 0) {
            this.s = ResidentOffersDataFactory.EMPTY_STRING;
            this.t = ResidentOffersDataFactory.EMPTY_STRING;
            this.o = null;
            this.d.b(null);
            b(ResidentOffersDataFactory.EMPTY_STRING, (Region) null);
            throw null;
        }
        this.s = ResidentOffersDataFactory.EMPTY_STRING;
        this.t = ResidentOffersDataFactory.EMPTY_STRING;
        this.o = null;
        this.d.b(null);
        b(ResidentOffersDataFactory.EMPTY_STRING, (Region) null);
        A = (C + 115) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void d(@NotNull z.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.analytics.e eVar = this.l;
        if (eVar == null) {
            C = (A + 59) % 128;
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            eVar = null;
        }
        eVar.a(bVar.a());
        C = (A + 57) % 128;
    }

    public static final /* synthetic */ AuthorizationResponse a(i iVar, com.assaabloy.mobilekeys.api.internal.f.a aVar) throws Throwable {
        int i = A + 73;
        C = i % 128;
        if (i % 2 == 0) {
            return iVar.a(aVar);
        }
        iVar.a(aVar);
        throw null;
    }

    public static final /* synthetic */ d.e c(i iVar) {
        int i = C + 39;
        int i2 = i % 128;
        A = i2;
        int i3 = i % 2;
        d.e eVar = iVar.h;
        if (i3 == 0) {
            throw null;
        }
        int i4 = i2 + 83;
        C = i4 % 128;
        if (i4 % 2 == 0) {
            return eVar;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        i iVar = (i) objArr[0];
        int i = C;
        int i2 = i + 73;
        A = i2 % 128;
        int i3 = i2 % 2;
        com.assaabloy.mobilekeys.api.internal.b.a aVar = iVar.d;
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        A = (i + 15) % 128;
        return aVar;
    }

    private static /* synthetic */ Object g(Object[] objArr) throws JSONException {
        i iVar = (i) objArr[0];
        int i = C + 19;
        A = i % 128;
        int i2 = i % 2;
        iVar.j();
        if (i2 != 0) {
            return null;
        }
        int i3 = 46 / 0;
        return null;
    }

    private final void a(Context context) throws Throwable {
        com.assaabloy.mobilekeys.api.analytics.e.C0088e c0088e = com.assaabloy.mobilekeys.api.analytics.e.c;
        Object[] objArr = new Object[1];
        I(AndroidCharacter.getMirror('0') - '-', true, "�\ufffe\uffff\u0006\uffff\u000e￪\u000e", (Process.myTid() >> 22) + 8, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 122, objArr);
        this.l = com.assaabloy.mobilekeys.api.analytics.e.C0088e.a(context, new com.assaabloy.mobilekeys.api.analytics.c.a(((String) objArr[0]).intern()).e(new c()).c());
        int i = A + 9;
        C = i % 128;
        if (i % 2 != 0) {
            int i2 = 79 / 0;
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        i iVar = (i) objArr[0];
        int i = (A + 57) % 128;
        C = i;
        com.assaabloy.mobilekeys.api.analytics.e eVar = iVar.l;
        int i2 = i + 19;
        A = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return eVar;
    }

    private static boolean e(Context context) {
        C = (A + 67) % 128;
        boolean zA = a(context.getApplicationInfo().flags);
        C = (A + 115) % 128;
        return zA;
    }

    private final com.assaabloy.mobilekeys.api.internal.f.a g() throws Throwable {
        this.j.d();
        try {
            if (this.a.d()) {
                if (this.s.length() > 0) {
                    int i = (C + 93) % 128;
                    A = i;
                    C = (i + 35) % 128;
                    if (this.t.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.h.d());
                        Object[] objArr = new Object[1];
                        I(13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), true, "\u000f\u0010￼ￊ\u000f\t\u0004\n\u000b\uffff\t\u0000\t\u0000\u0006\n\u000f\uffc8\u0003", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 155, objArr);
                        sb.append(((String) objArr[0]).intern());
                        String string = sb.toString();
                        String str = this.t;
                        Object[] objArr2 = new Object[1];
                        I(5 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), true, "\t�\u0007\ufffe�￢\r\u0007\u0002\b", 10 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 156 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr2);
                        return c(string, str, MapsKt.mapOf(TuplesKt.to(((String) objArr2[0]).intern(), this.s)));
                    }
                }
                if (this.p.length() <= 0) {
                    return null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.h.d());
                Object[] objArr3 = new Object[1];
                I(ExpandableListView.getPackedPositionType(0L) + 8, true, "\u0010\n\u0005\u000b\f\u0000\n\u0001\n\u0001\u0007\u000b\u0010\uffc9\u0004\u0010\u0011�\uffc9\u0010\b\u0011�\u0002\u0001\u0000ￋ", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 26, 154 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr3);
                sb2.append(((String) objArr3[0]).intern());
                String string2 = sb2.toString();
                Object[] objArr4 = new Object[1];
                F((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) - 76), 1994763810 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (-412760542) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (-19) - View.combineMeasuredStates(0, 0), objArr4);
                return c(string2, null, MapsKt.mapOf(TuplesKt.to(((String) objArr4[0]).intern(), this.p)));
            }
            Log4KeysLogger log4KeysLogger = this.n;
            Object[] objArr5 = new Object[1];
            F((byte) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 11), 1994763784 + (ViewConfiguration.getKeyRepeatDelay() >> 16), 50784 - AndroidCharacter.getMirror('0'), (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), View.getDefaultSize(0, 0) - 19, objArr5);
            log4KeysLogger.error(((String) objArr5[0]).intern());
            return null;
        } catch (com.assaabloy.mobilekeys.api.internal.f.f e2) {
            Log4KeysLogger log4KeysLogger2 = this.n;
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            F((byte) (KeyEvent.getDeadChar(0, 0) + 84), 1994763789 + (ViewConfiguration.getKeyRepeatDelay() >> 16), (-412760465) - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (short) (ViewConfiguration.getJumpTapTimeout() >> 16), (-18) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr6);
            sb3.append(((String) objArr6[0]).intern());
            sb3.append(e2.getMessage());
            log4KeysLogger2.error(sb3.toString());
            return null;
        }
    }

    private static String c(com.assaabloy.mobilekeys.api.internal.b.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.f());
        sb.append('|');
        sb.append(aVar.h());
        sb.append('|');
        sb.append(aVar.e());
        sb.append('|');
        sb.append(aVar.b());
        String string = sb.toString();
        int i = A + 1;
        C = i % 128;
        if (i % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void c(@NotNull z zVar) throws Throwable {
        C = (A + 17) % 128;
        Intrinsics.checkNotNullParameter(zVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (this.r == Region.CN) {
            A = (C + 121) % 128;
            Log4KeysLogger log4KeysLogger = this.n;
            Object[] objArr = new Object[1];
            F((byte) (View.getDefaultSize(0, 0) + 54), 1994763782 - View.combineMeasuredStates(0, 0), (ViewConfiguration.getTouchSlop() >> 8) - 412760554, (short) Color.alpha(0), ExpandableListView.getPackedPositionGroup(0L) - 19, objArr);
            log4KeysLogger.info(((String) objArr[0]).intern(), zVar.i().a());
            return;
        }
        if (this.c.analyticsConfiguration().isEnabled()) {
            b(Process.myUid(), new Object[]{this, zVar, new C0107i(zVar)}, (int) Runtime.getRuntime().maxMemory(), -162427701, (int) Runtime.getRuntime().maxMemory(), 162427703, (int) Process.getStartElapsedRealtime());
            int i = A + 123;
            C = i % 128;
            if (i % 2 != 0) {
                int i2 = 98 / 0;
                return;
            }
            return;
        }
        Log4KeysLogger log4KeysLogger2 = this.n;
        Object[] objArr2 = new Object[1];
        F((byte) (53 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1994763781, (-412760554) - View.resolveSizeAndState(0, 0, 0), (short) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (-19) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr2);
        log4KeysLogger2.info(((String) objArr2[0]).intern(), zVar.i().a());
        int i3 = C + 27;
        A = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.c.c d(i iVar) {
        int i = (A + 45) % 128;
        C = i;
        com.assaabloy.mobilekeys.api.internal.c.c cVar = iVar.a;
        A = (i + 97) % 128;
        return cVar;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void e(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        kotlinx.coroutines.i.d(this.y, (CoroutineContext) null, (r0) null, new a(str, str2, str3, null), 3, (Object) null);
        int i = A + 9;
        C = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void d(i iVar, d.e eVar) {
        int i = (C + 1) % 128;
        A = i;
        iVar.h = eVar;
        C = (i + 55) % 128;
    }

    private static boolean a(int i) {
        int i2 = A;
        int i3 = i2 + 105;
        C = i3 % 128;
        if (i3 % 2 != 0) {
            if ((i & 4) == 0) {
                return false;
            }
        } else if ((i & 2) == 0) {
            return false;
        }
        int i4 = (i2 + 25) % 128;
        C = i4;
        A = (i4 + 111) % 128;
        return true;
    }

    public static final /* synthetic */ void d(i iVar, String str) {
        int i = C + 63;
        A = i % 128;
        int i2 = i % 2;
        iVar.s = str;
        if (i2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void e() throws Throwable {
        int id = (int) Thread.currentThread().getId();
        b(id, new Object[]{this}, new Random().nextInt(), 1142557982, new Random().nextInt(762087491), -1142557975, (int) Runtime.getRuntime().freeMemory());
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        Iterable<z> iterableD;
        Iterator it;
        i iVar = (i) objArr[0];
        z zVar = (z) objArr[1];
        Function1 function1 = (Function1) objArr[2];
        int i = C + 59;
        A = i % 128;
        if (i % 2 == 0) {
            List<k> list = iVar.i;
            iterableD = com.assaabloy.mobilekeys.common.c.e.h.d(zVar);
            it = list.iterator();
            int i2 = 98 / 0;
        } else {
            List<k> list2 = iVar.i;
            iterableD = com.assaabloy.mobilekeys.common.c.e.h.d(zVar);
            it = list2.iterator();
        }
        while (it.hasNext()) {
            iterableD = ((k) it.next()).e(iterableD);
        }
        Iterator<z> it2 = iterableD.iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
            A = (C + 53) % 128;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0082 A[PHI: r11
  0x0082: PHI (r11v6 java.util.Map<java.lang.String, ? extends java.lang.Object>) = 
  (r11v5 java.util.Map<java.lang.String, ? extends java.lang.Object>)
  (r11v15 java.util.Map<java.lang.String, ? extends java.lang.Object>)
 binds: [B:8:0x0080, B:5:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void a(@NotNull String str, int i) throws Throwable {
        Map<String, ? extends Object> map;
        com.assaabloy.mobilekeys.api.analytics.e eVar;
        int i2 = C + 21;
        A = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            int i3 = (int) Runtime.getRuntime().totalMemory();
            map = (Map) b(i3, new Object[]{str}, (int) Process.getStartUptimeMillis(), -467208652, Thread.currentThread().getPriority(), 467208656, new Random().nextInt(1522756587));
            eVar = this.l;
            int i4 = 33 / 0;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                C = (A + 51) % 128;
                eVar = null;
            }
        } else {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            int i5 = (int) Runtime.getRuntime().totalMemory();
            map = (Map) b(i5, new Object[]{str}, (int) Process.getStartUptimeMillis(), -467208652, Thread.currentThread().getPriority(), 467208656, new Random().nextInt(1522756587));
            eVar = this.l;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                C = (A + 51) % 128;
                eVar = null;
            }
        }
        eVar.e(map);
        if (this.f.a(i)) {
            c(new ac(i));
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        i iVar = (i) objArr[0];
        String str = (String) objArr[1];
        int i = C + 111;
        A = i % 128;
        int i2 = i % 2;
        iVar.t = str;
        if (i2 != 0) {
            return null;
        }
        int i3 = 91 / 0;
        return null;
    }

    public static final /* synthetic */ void b(i iVar, AuthorizationResponse authorizationResponse) {
        int i = (A + 89) % 128;
        C = i;
        iVar.o = authorizationResponse;
        A = (i + 47) % 128;
    }

    public static final /* synthetic */ void b(i iVar, String str) {
        int i = (A + 57) % 128;
        C = i;
        iVar.p = str;
        A = (i + 107) % 128;
    }

    public static final /* synthetic */ void j(i iVar) throws Throwable {
        int id = (int) Thread.currentThread().getId();
        b(id, new Object[]{iVar}, new Random().nextInt(1279747364), 1144040465, (int) SystemClock.uptimeMillis(), -1144040459, (int) Process.getStartUptimeMillis());
    }

    public static final /* synthetic */ boolean b(AuthorizationResponse authorizationResponse) {
        A = (C + 1) % 128;
        boolean zC = c(authorizationResponse);
        int i = A + 57;
        C = i % 128;
        if (i % 2 == 0) {
            return zC;
        }
        throw null;
    }

    @Nullable
    public final Object c(@NotNull Continuation<? super AuthorizationResponse> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new e(null), continuation);
        C = (A + 81) % 128;
        return objG;
    }

    private final com.assaabloy.mobilekeys.api.internal.f.a c(String str, String str2, Map<String, String> map) throws com.assaabloy.mobilekeys.api.internal.f.f {
        int i = C + 71;
        A = i % 128;
        int i2 = i % 2;
        com.assaabloy.mobilekeys.api.internal.f.c cVar = this.g;
        if (i2 != 0) {
            return cVar.c(str, com.assaabloy.mobilekeys.api.internal.f.c.e.e, str2, map);
        }
        cVar.c(str, com.assaabloy.mobilekeys.api.internal.f.c.e.e, str2, map);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void b() throws Throwable {
        Unit unit;
        Object[] objArr = new Object[1];
        I(4 - Drawable.resolveOpacity(0, 0), true, "ￄ\u0014\u0014￥\t\u0011\u0005\u0012", (ViewConfiguration.getLongPressTimeout() >> 16) + 8, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 144, objArr);
        Pair pair = TuplesKt.to(((String) objArr[0]).intern(), this.b);
        Object[] objArr2 = new Object[1];
        I(Color.blue(0) + 1, true, "\ufff6\u0011\u0012\f\u0016\u0015\b\u0019ￃ￮\uffe7", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 11, 146 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr2);
        Pair pair2 = TuplesKt.to(((String) objArr2[0]).intern(), this.d.b());
        Object[] objArr3 = new Object[1];
        I(View.resolveSizeAndState(0, 0, 0) + 1, true, "\ufff0\n\u000f\t\f\u0001ﾺ\b\t\u0003\r\f\uffff", 14 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 155 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr3);
        Pair pair3 = TuplesKt.to(((String) objArr3[0]).intern(), c(this.d));
        Object[] objArr4 = new Object[1];
        I(5 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), true, "ﾾ\u0012\r\r\ufff0\u0002\u0003\u0012\u0001\u0003\u0012\u0003\u0002", 13 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 151, objArr4);
        Pair pair4 = TuplesKt.to(((String) objArr4[0]).intern(), Boolean.valueOf(this.d.k()));
        Object[] objArr5 = new Object[1];
        F((byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 7), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1994763775, (-412760595) - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (short) Color.argb(0, 0, 0, 0), (-19) - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr5);
        Pair pair5 = TuplesKt.to(((String) objArr5[0]).intern(), Boolean.valueOf(d.b()));
        Object[] objArr6 = new Object[1];
        F((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) - 13), 1994763774 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), KeyEvent.normalizeMetaState(0) - 412760586, (short) ExpandableListView.getPackedPositionGroup(0L), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) - 19, objArr6);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to(((String) objArr6[0]).intern(), Boolean.valueOf(this.k))});
        Short shCustomEventValue = this.m.customEventValue();
        com.assaabloy.mobilekeys.api.analytics.e eVar = null;
        if (shCustomEventValue != null) {
            short sShortValue = shCustomEventValue.shortValue();
            Object[] objArr7 = new Object[1];
            F((byte) ((-12) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1994763774, (-412760573) + (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (short) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) - 18, objArr7);
            mapMutableMapOf.put(((String) objArr7[0]).intern(), String.valueOf((int) sShortValue));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            com.assaabloy.mobilekeys.api.analytics.e eVar2 = this.l;
            if (eVar2 == null) {
                C = (A + 123) % 128;
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                C = (A + 123) % 128;
                eVar2 = null;
            }
            Object[] objArr8 = new Object[1];
            F((byte) ((-12) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1994763773, (-412760572) - (ViewConfiguration.getTouchSlop() >> 8), (short) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), (-19) - KeyEvent.getDeadChar(0, 0), objArr8);
            eVar2.e(((String) objArr8[0]).intern());
        }
        if (mapMutableMapOf != null) {
            com.assaabloy.mobilekeys.api.analytics.e eVar3 = this.l;
            if (eVar3 == null) {
                int i = A + 87;
                C = i % 128;
                if (i % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    int i2 = 86 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                }
            } else {
                eVar = eVar3;
            }
            eVar.e(mapMutableMapOf);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    private final AuthorizationResponse a(com.assaabloy.mobilekeys.api.internal.f.a aVar) throws Throwable {
        int i;
        String str;
        int i2 = (C + 31) % 128;
        A = i2;
        if (aVar == null) {
            return null;
        }
        int i3 = aVar.b;
        if (i3 != 200) {
            int i4 = i2 + 107;
            C = i4 % 128;
            if (i4 % 2 == 0 ? i3 == 201 : i3 == 26268) {
                i = C + 27;
                A = i % 128;
                if (i % 2 != 0) {
                    str = aVar.a;
                    if (str != null && !str.isEmpty()) {
                        String str2 = aVar.a;
                        Intrinsics.checkNotNullExpressionValue(str2, ResidentOffersDataFactory.EMPTY_STRING);
                        return c(str2);
                    }
                } else {
                    throw null;
                }
            } else if (i3 != 202) {
                int i5 = i2 + 107;
                C = i5 % 128;
                if (i5 % 2 == 0 ? i3 == 204 : i3 == 162) {
                    i = C + 27;
                    A = i % 128;
                    if (i % 2 != 0) {
                        str = aVar.a;
                        if (str != null) {
                            String str3 = aVar.a;
                            Intrinsics.checkNotNullExpressionValue(str3, ResidentOffersDataFactory.EMPTY_STRING);
                            return c(str3);
                        }
                    } else {
                        throw null;
                    }
                }
            } else {
                i = C + 27;
                A = i % 128;
                if (i % 2 != 0) {
                    str = aVar.a;
                    if (str != null) {
                        String str4 = aVar.a;
                        Intrinsics.checkNotNullExpressionValue(str4, ResidentOffersDataFactory.EMPTY_STRING);
                        return c(str4);
                    }
                } else {
                    throw null;
                }
            }
        } else {
            i = C + 27;
            A = i % 128;
            if (i % 2 != 0) {
                str = aVar.a;
                if (str != null) {
                    String str5 = aVar.a;
                    Intrinsics.checkNotNullExpressionValue(str5, ResidentOffersDataFactory.EMPTY_STRING);
                    return c(str5);
                }
            } else {
                throw null;
            }
        }
        c(aVar);
        return null;
    }

    private final AuthorizationResponse c(String str) throws Throwable {
        AuthorizationResponse authorizationResponse;
        try {
            Gson gson = new Gson();
            byte[] bArr = $$a;
            byte b2 = bArr[24];
            Object[] objArr = new Object[1];
            G(b2, bArr[37], b2, objArr);
            Object objFromJson = GsonInstrumentation.fromJson(gson, str, Class.forName((String) objArr[0]));
            AuthorizationResponse authorizationResponse2 = (AuthorizationResponse) objFromJson;
            authorizationResponse2.setUrl(this.h.e());
            authorizationResponse2.setDisplayName(this.h.a());
            authorizationResponse2.setCapturedTime(System.currentTimeMillis());
            if (this.s.length() > 0) {
                C = (A + 117) % 128;
                if (this.t.length() > 0) {
                    A = (C + 77) % 128;
                    authorizationResponse2.setBufferTime(5L);
                }
            }
            Object[] objArr2 = new Object[1];
            F((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 63), 1994763773 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (-412760425) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (short) (ViewConfiguration.getTouchSlop() >> 8), (-19) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
            authorizationResponse2.setTokenType(((String) objArr2[0]).intern());
            authorizationResponse = (AuthorizationResponse) objFromJson;
            this.d.b(GsonInstrumentation.toJson(new Gson(), authorizationResponse));
        } catch (Exception e2) {
            e2.printStackTrace();
            authorizationResponse = null;
        }
        int i = A + 43;
        C = i % 128;
        if (i % 2 == 0) {
            return authorizationResponse;
        }
        throw null;
    }

    private static Map<String, Object> d(String str) {
        Object[] objArr = {str};
        return (Map) b((int) Runtime.getRuntime().totalMemory(), objArr, (int) Process.getStartUptimeMillis(), -467208652, Thread.currentThread().getPriority(), 467208656, new Random().nextInt(1522756587));
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void d() throws Throwable {
        int i = (int) Runtime.getRuntime().totalMemory();
        b(i, new Object[]{this}, (int) SystemClock.uptimeMillis(), 931666364, (int) Process.getStartElapsedRealtime(), -931666361, Thread.currentThread().getPriority());
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        i iVar = (i) objArr[0];
        iVar.r = iVar.d.s();
        Iterator<T> it = iVar.i.iterator();
        C = (A + 95) % 128;
        while (it.hasNext()) {
            ((k) it.next()).c();
        }
        int i = A + 117;
        C = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        throw null;
    }

    private /* synthetic */ i(Context context, com.assaabloy.mobilekeys.api.internal.b.a aVar, com.assaabloy.mobilekeys.api.internal.c.c cVar, String str, ApiConfiguration apiConfiguration, com.assaabloy.mobilekeys.api.internal.f.c cVar2, List list, com.assaabloy.mobilekeys.api.internal.b.e eVar, byte b2) {
        this(context, aVar, cVar, str, apiConfiguration, cVar2, (List<? extends k>) list, eVar, g1.b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r11 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11.isEmpty() != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r11 = com.assaabloy.mobilekeys.api.internal.statistics.i.A + 107;
        com.assaabloy.mobilekeys.api.internal.statistics.i.C = r11 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if ((r11 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        com.assaabloy.mobilekeys.api.internal.statistics.i.C = (com.assaabloy.mobilekeys.api.internal.statistics.i.A + 61) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r11 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r9 = new java.lang.Object[1];
        I(23 - (android.os.Process.myTid() >> 22), false, "￨\r\u0015\u0000\u000b\b\u0003\uffbf￨\r\u0015\b\u0013\u0000\u0013\b\u000e\r\uffbf\u0002\u000e\u0003\u0004", 24 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 150 - (android.view.ViewConfiguration.getFadingEdgeLength() >> 16), r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, ((java.lang.String) r9[0]).intern()) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        r10.d.a((java.lang.String) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        r10 = r10.n;
        r8 = new java.lang.Object[1];
        F((byte) (android.view.KeyEvent.normalizeMetaState(0) + 72), (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1994763790, (android.view.ViewConfiguration.getTapTimeout() >> 16) - 412760419, (short) ((android.os.Process.getThreadPriority(0) + 20) >> 6), (-20) - android.text.TextUtils.indexOf((java.lang.CharSequence) com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, '0', 0), r8);
        r10.debug(((java.lang.String) r8[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bd, code lost:
    
        r10 = r10.n;
        r11 = new java.lang.StringBuilder();
        r9 = new java.lang.Object[1];
        I(12 - android.view.View.combineMeasuredStates(0, 0), false, "\u0013\uffc1\u0010\u0004\u0004\u0016\u0013\u0013\u0006\u0005ￛ\uffc1\ufff6\u000f\t\u0002\u000f\u0005\r\u0006\u0005\uffc1\u0006\u0013\u0013\u0010", 26 - (android.os.Process.myPid() >> 22), android.graphics.ImageFormat.getBitsPerPixel(0) + 149, r9);
        r11.append(((java.lang.String) r9[0]).intern());
        r11.append(r0);
        r10.debug(r11.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r0 == 29135) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r0 == 401) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r11 = r11.a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void c(com.assaabloy.mobilekeys.api.internal.f.a r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.i.c(com.assaabloy.mobilekeys.api.internal.f.a):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public i(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.b.a aVar, @NotNull com.assaabloy.mobilekeys.api.internal.c.c cVar, @NotNull String str, @NotNull ApiConfiguration apiConfiguration, @NotNull com.assaabloy.mobilekeys.api.internal.f.c cVar2, @NotNull List<? extends k> list, @NotNull com.assaabloy.mobilekeys.api.internal.b.e eVar) {
        this(context, aVar, cVar, str, apiConfiguration, cVar2, (List) list, eVar, (byte) 0);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(apiConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
    }

    static void a() {
        u = 1423397503;
        x = 1280141374;
        v = -984139158;
        z = new byte[]{2, 40, 113, -52, -27, 45, SeosApduFactory.INS_PUT_DATA, 121, -109, -40, 57, -41, 43, 110, -34, -123, 40, 113, -52, -32, 42, 37, 107, -111, -45, 32, 43, -48, 42, -40, 57, -41, 43, 110, -52, SeosApduFactory.INS_FS_OPS, -43, 44, -33, 57, -59, -41, 36, -44, 41, -46, -43, 38, 105, -122, 44, 35, -46, -43, -43, -41, 35, -39, 34, 35, 111, -1, 45, SeosApduFactory.INS_PUT_DATA, SeosApduFactory.INS_PUT_DATA, 35, -43, 23, -99, -42, 55, -39, 5, -48, -34, -47, -97, 101, 39, -44, -33, 36, -34, 44, -51, 35, -1, 44, 41, -48, -46, 50, -113, 117, -33, -48, 54, -56, -100, 106, 39, 34, -40, 39, -21, -42, 24, SeosApduFactory.INS_AMR, -74, 28, 19, -11, 11, 95, -93, -30, 57, -48, -103, 109, -76, 77, 103, -98, 109, -117, 117, -109, 107, -112, -99, 1, -102, 33, 46, -48, 36, 44, -45, 114, -110, -33, 38, -43, 51, -34, -38, -43, 38, 41, -35, -44, -33, 52, 97, -109, SeosApduFactory.INS_PUT_DATA, 35, 41, -44, 45, -43, 112, -111, SeosApduFactory.INS_PUT_DATA, 116, -101, -39, 42, 33, -45, 57, SeosApduFactory.INS_CORE_ADMINISTRATION, -46, -23, -39, 42, 33, -43, 35, 40, SeosApduFactory.INS_GET_DATA, 53, 97, -107, -39, 35, -40, 35, 47, -41, 110, -111, 1, 58, -98, -82, SeosApduFactory.INS_AUTHENTICATE, -117, 120, -123, 106, 120, -116, 55, -54, SeosApduFactory.INS_AUTHENTICATE, 126, -115, 124, 115, 122, -109, 75, -81, SeosApduFactory.INS_AUTHENTICATE, 126, -115, 107, -122, -126, -125, -127, 112, 120, -122, 84, -82, -126, 103, -103, 124, 114, 106, -40, 97, -97, 125, -112, 79, 37, -101, -105, 100, -103, 118, 100, -112, 43, -54, 103, -103, 100, 105, 33, -40, -101, -113, 117, -109, 103, 99, -112, -101, 112, -105, 125, -38, 23, 20, -21, -18, 29, -25, 56, -36, 22, -48, 111, -100, -33, 35, -46, 115, -98, -34, 34, -36, 39, -34, 4, -41, -114, -127, 126, -123, 115, 122, -117, 123, 113, 62, -54, 93};
        D = -2108220259;
    }

    public static final /* synthetic */ void a(i iVar, String str) throws Throwable {
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        b(startUptimeMillis, new Object[]{iVar, str}, (int) SystemClock.uptimeMillis(), 1185573455, (int) Process.getStartUptimeMillis(), -1185573450, Process.myUid());
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void b(@NotNull String str, @Nullable Region region) throws JSONException {
        C = (A + 25) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.r = region;
        d.e.C0106d c0106d = d.e.d;
        this.h = d.e.C0106d.a(str, region);
        com.assaabloy.mobilekeys.api.analytics.e eVar = this.l;
        if (eVar == null) {
            A = (C + 69) % 128;
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            C = (A + 55) % 128;
            eVar = null;
        }
        int i = (int) Runtime.getRuntime().totalMemory();
        eVar.e((Map<String, ? extends Object>) b(i, new Object[]{str}, (int) Process.getStartUptimeMillis(), -467208652, Thread.currentThread().getPriority(), 467208656, new Random().nextInt(1522756587)));
    }

    private final void a(z zVar, Function1<? super z, Unit> function1) throws Throwable {
        int iMyUid = Process.myUid();
        b(iMyUid, new Object[]{this, zVar, function1}, (int) Runtime.getRuntime().maxMemory(), -162427701, (int) Runtime.getRuntime().maxMemory(), 162427703, (int) Process.getStartElapsedRealtime());
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.b.a b(i iVar) {
        Object[] objArr = {iVar};
        return (com.assaabloy.mobilekeys.api.internal.b.a) b((int) Process.getStartUptimeMillis(), objArr, Thread.activeCount(), -1110170906, new Random().nextInt(), 1110170907, Thread.currentThread().getPriority());
    }

    private static boolean c(AuthorizationResponse authorizationResponse) {
        if (authorizationResponse != null) {
            int i = C + 73;
            A = i % 128;
            if (i % 2 == 0) {
                if (System.currentTimeMillis() > (authorizationResponse.getCapturedTime() - TimeUnit.SECONDS.toMillis(authorizationResponse.getExpiresIn())) / TimeUnit.MINUTES.toMillis(authorizationResponse.getBufferTime())) {
                    return true;
                }
            } else if (System.currentTimeMillis() > (authorizationResponse.getCapturedTime() + TimeUnit.SECONDS.toMillis(authorizationResponse.getExpiresIn())) - TimeUnit.MINUTES.toMillis(authorizationResponse.getBufferTime())) {
                return true;
            }
            C = (A + 79) % 128;
        }
        return false;
    }
}
