package rrdmyaixwdidvtq;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.inmobile.sse.models.AccelerometerData;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\f0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "", "sensorTypes", "Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$AccelerometerSensorData;", "collectData", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", OrionDeepLinkConstants.ID_KEY, "", "provide", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "AccelerometerSensorData", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccelerometerDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccelerometerDataProvider.kt\ncom/inmobile/sse/datacollection/core/AccelerometerDataProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n31#2:163\n1#3:164\n1855#4,2:165\n*S KotlinDebug\n*F\n+ 1 AccelerometerDataProvider.kt\ncom/inmobile/sse/datacollection/core/AccelerometerDataProvider\n*L\n60#1:163\n87#1:165,2\n*E\n"})
public final class y implements jq0.e {

    @NotNull
    public static final c c = new c(null);

    @NotNull
    private static final s0.a d;
    public static int e = 91;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;

    @NotNull
    private final Context a;

    @NotNull
    private final List<jq0.o<?>> b;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/inmobile/sse/datacollection/core/AccelerometerDataProvider$collectData$listener$1", "Landroid/hardware/SensorEventListener;", "Landroid/hardware/SensorEvent;", "event", "", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements SensorEventListener {
        public static int b = 68;
        public static int c = 1;
        public static int d = 2;
        public static int e;
        public final /* synthetic */ b a;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.y$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0021a extends Lambda implements Function0<String> {
            public static final C0021a l;

            static {
                C0021a c0021a = new C0021a();
                int iG = g();
                int i = (iG * (i() + iG)) % h();
                l = c0021a;
            }

            public C0021a() {
                super(0);
            }

            public static int g() {
                return 13;
            }

            public static int h() {
                return 2;
            }

            public static int i() {
                return 1;
            }

            @NotNull
            public final String f() {
                int iG = g();
                int i = (iG * (i() + iG)) % h();
                return "Failed to process Sensor event";
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                int iG = g();
                int i = (iG * (i() + iG)) % h();
                String strF = f();
                int iG2 = g();
                int i2 = (iG2 * (i() + iG2)) % h();
                return strF;
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class b extends Lambda implements Function0<String> {
            public final /* synthetic */ SensorEvent l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SensorEvent sensorEvent) {
                super(0);
                this.l = sensorEvent;
            }

            public static int g() {
                return 31;
            }

            public static int h() {
                return 2;
            }

            public static int i() {
                return 0;
            }

            public static int j() {
                return 1;
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String stringType = this.l.sensor.getStringType();
                int iG = g();
                int iJ = (iG * (j() + iG)) % h();
                String string = Arrays.toString(this.l.values);
                Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
                String str = "Event type " + stringType + ": " + string;
                int iG2 = ((g() + j()) * g()) % h();
                i();
                return str;
            }
        }

        public a(b bVar) {
            this.a = bVar;
        }

        public static int a() {
            return 6;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(@NotNull SensorEvent event) {
            Object obj;
            Intrinsics.checkNotNullParameter(event, "event");
            w0.d(y.e(), null, new b(event), 1, null);
            b bVar = this.a;
            try {
                Result.Companion companion = Result.Companion;
                int type = event.sensor.getType();
                if (type == 1) {
                    float[] fArr = event.values;
                    float f = fArr[0];
                    float f2 = fArr[1];
                    float f3 = fArr[2];
                    int i = b;
                    if (((c + i) * i) % d != e) {
                        b = a();
                        e = a();
                    }
                    bVar.b(f, f2, f3);
                } else if (type == 4) {
                    float[] fArr2 = event.values;
                    bVar.c(fArr2[0], fArr2[1], fArr2[2]);
                    int i2 = b;
                    if ((i2 * (c + i2)) % d != 0) {
                        b = a();
                        c = 19;
                    }
                }
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                w0.h(y.e(), th2, C0021a.l);
            }
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0016\u0010&\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0016\u0010'\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001e¨\u0006)"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$AccelerometerSensorData;", "", "<init>", "()V", "Lcom/inmobile/sse/models/AccelerometerData;", "getData", "()Lcom/inmobile/sse/models/AccelerometerData;", "", "getTotalAcceleration", "()D", ServicesConstants.VALUE, "mean", "(D)D", "", "x", "y", "z", "", "setAccelerometerData", "(FFF)V", "setGyroscopeData", "aCurrentX", "D", "aCurrentY", "aCurrentZ", "aPreviousX", "aPreviousY", "aPreviousZ", "", "aSamples", "I", "data", "Lcom/inmobile/sse/models/AccelerometerData;", "gCurrentX", "gCurrentY", "gCurrentZ", "gPreviousX", "gPreviousY", "gPreviousZ", "gSamples", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class b {

        @NotNull
        private static final a p;
        public static int q = 18;
        public static int r = 1;
        public static int s = 2;
        public static int t;
        private int a;
        private double b;
        private double c;
        private double d;
        private double e;
        private double f;
        private double g;
        private int h;
        private double i;
        private double j;
        private double k;
        private double l;
        private double m;
        private double n;

        @NotNull
        private final AccelerometerData o = new AccelerometerData(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 63, (DefaultConstructorMarker) null);

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$AccelerometerSensorData$Companion;", "", "<init>", "()V", "", "PRECISION", "I", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public private static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int iG = g();
            if ((iG * (r + iG)) % s != 0) {
                q = 85;
                t = g();
                int i = q;
                if ((i * (r + i)) % s != 0) {
                    q = g();
                    t = g();
                }
            }
            p = new a(null);
        }

        private final double e(double d) {
            if (this.a == 0) {
                return d;
            }
            BigDecimal bigDecimalRound = new BigDecimal(d).round(new MathContext(3, RoundingMode.HALF_UP));
            int i = q;
            if (((r + i) * i) % f() != t) {
                q = 21;
                t = 10;
            }
            double dDoubleValue = bigDecimalRound.doubleValue();
            if (((g() + r) * g()) % s != t) {
                q = 26;
                t = g();
            }
            return dDoubleValue;
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 37;
        }

        public static int h() {
            return 1;
        }

        public final double a() {
            double dE = e(this.c);
            double dE2 = e(this.e);
            double dE3 = e(this.g);
            double d = (dE * dE) + (dE2 * dE2);
            int i = q;
            int i2 = r;
            int i3 = s;
            int i4 = ((i + i2) * i) % i3;
            int i5 = t;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    q = 61;
                    t = 30;
                }
                q = g();
                t = g();
            }
            return Math.sqrt(d + (dE3 * dE3));
        }

        public final void b(float f, float f2, float f3) {
            int i = this.a + 1;
            this.a = i;
            int i2 = q;
            int i3 = i2 * (r + i2);
            int i4 = s;
            if (i3 % i4 != 0) {
                q = 98;
                r = 63;
            }
            double d = this.b;
            double d2 = (((double) f) - d) / ((double) i);
            int i5 = q;
            if ((i5 * (r + i5)) % i4 != 0) {
                q = 15;
                r = g();
            }
            double d3 = d + d2;
            this.c = d3;
            this.b = d3;
            double d4 = this.d;
            int i6 = this.a;
            double d5 = d4 + ((((double) f2) - d4) / ((double) i6));
            this.e = d5;
            this.d = d5;
            double d6 = this.f;
            double d7 = d6 + ((((double) f3) - d6) / ((double) i6));
            this.g = d7;
            this.f = d7;
        }

        public final void c(float f, float f2, float f3) {
            int i = this.h + 1;
            this.h = i;
            double d = this.i;
            double d2 = d + ((((double) f) - d) / ((double) i));
            this.j = d2;
            this.i = d2;
            double d3 = this.k;
            double d4 = d3 + ((((double) f2) - d3) / ((double) i));
            int i2 = q;
            if (((r + i2) * i2) % s != t) {
                int iG = g();
                q = iG;
                t = 61;
                if (((iG + h()) * q) % s != t) {
                    q = g();
                    t = g();
                }
            }
            this.l = d4;
            this.k = d4;
            double d5 = this.m;
            double d6 = d5 + ((((double) f3) - d5) / ((double) this.h));
            this.n = d6;
            this.m = d6;
        }

        @NotNull
        public final AccelerometerData d() {
            this.o.setAccelerometerX(this.c);
            this.o.setAccelerometerY(this.e);
            this.o.setAccelerometerZ(this.g);
            this.o.setGyroscopeX(this.j);
            this.o.setGyroscopeY(this.l);
            int iG = g();
            if ((iG * (h() + iG)) % f() != 0) {
                q = g();
                t = g();
            }
            this.o.setGyroscopeZ(this.n);
            return this.o;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$Companion;", "", "<init>", "()V", "", "IS_MOVING_MAX", "D", "IS_MOVING_MIN", "", "SENSOR_CAPTURE_DURATION", "J", "Lcom/inmobile/sse/logging/Bio$Companion;", "logger", "Lcom/inmobile/sse/logging/Bio$Companion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.AccelerometerDataProvider", f = "AccelerometerDataProvider.kt", i = {}, l = {44, 52}, m = "provide", n = {}, s = {})
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object o;
        public int q;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public static int k() {
            return 89;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return y.this.d(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.AccelerometerDataProvider", f = "AccelerometerDataProvider.kt", i = {0, 0, 0}, l = {91}, m = "collectData", n = {"sensorManager", "sensorData", "listener"}, s = {"L$0", "L$1", "L$2"})
    public static final class e extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public /* synthetic */ Object r;
        public int t;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 43;
        }

        public static int n() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            Object objA = y.a(y.this, null, this);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            return objA;
        }
    }

    static {
        int i = e;
        if (((g + i) * i) % g() != f) {
            e = 11;
            f = h();
            if (((e + f()) * e) % h != f) {
                e = 9;
                f = 62;
            }
        }
        d = s0.a;
    }

    public y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.a = context;
        rrdmyaixwdidvtq.a aVar = rrdmyaixwdidvtq.a.a;
        this.b = CollectionsKt.listOf(new jq0.o[]{aVar.o(), aVar.I()});
    }

    public static final /* synthetic */ Object a(y yVar, List list, Continuation continuation) {
        int i = e;
        if ((i * (g + i)) % h != 0) {
            e = h();
            f = h();
            int i2 = e;
            if ((i2 * (g + i2)) % h != 0) {
                e = 60;
                f = 75;
            }
        }
        return yVar.b(list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    private final Object b(List<Integer> list, Continuation<? super b> continuation) throws Throwable {
        e eVar;
        SensorManager sensorManager;
        a aVar;
        b bVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.t = i - Integer.MIN_VALUE;
                int i2 = e;
                if (((g + i2) * i2) % h != f) {
                    e = 64;
                    f = h();
                }
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.t;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) eVar.q;
            bVar = (b) eVar.p;
            sensorManager = (SensorManager) eVar.o;
            try {
                ResultKt.throwOnFailure(obj);
                sensorManager.unregisterListener(aVar);
                return bVar;
            } catch (Throwable th) {
                th = th;
                sensorManager.unregisterListener(aVar);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        SensorManager sensorManager2 = (SensorManager) androidx.core.content.a.getSystemService(this.a, SensorManager.class);
        if (sensorManager2 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("SensorManager unavailable");
            int i4 = e;
            if (((g + i4) * i4) % h == f) {
                throw illegalStateException;
            }
            e = 2;
            f = h();
            throw illegalStateException;
        }
        b bVar2 = new b();
        a aVar2 = new a(bVar2);
        try {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                sensorManager2.registerListener(aVar2, sensorManager2.getDefaultSensor(((Number) it.next()).intValue()), 1);
            }
            eVar.o = sensorManager2;
            eVar.p = bVar2;
            eVar.q = aVar2;
            eVar.t = 1;
            if (z0.b(100L, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            sensorManager = sensorManager2;
            bVar = bVar2;
            aVar = aVar2;
            sensorManager.unregisterListener(aVar);
            return bVar;
        } catch (Throwable th2) {
            th = th2;
            sensorManager = sensorManager2;
            aVar = aVar2;
            sensorManager.unregisterListener(aVar);
            throw th;
        }
    }

    public static final /* synthetic */ s0.a e() {
        s0.a aVar = d;
        if (((h() + g) * h()) % h != f) {
            e = 56;
            f = h();
        }
        return aVar;
    }

    public static int f() {
        return 1;
    }

    public static int g() {
        return 2;
    }

    public static int h() {
        return 64;
    }

    @Override // jq0.e
    @NotNull
    public List<jq0.o<?>> c() {
        List<jq0.o<?>> list = this.b;
        int i = e;
        if (((g + i) * i) % h != f) {
            if (((h() + f()) * h()) % h != f) {
                e = h();
                f = 99;
            }
            e = h();
            f = h();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r7 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ce, code lost:
    
        if (r7 == r1) goto L37;
     */
    @Override // jq0.e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(@NotNull jq0.o<?> oVar, @NotNull Continuation<Object> continuation) throws Throwable {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.q = i - Integer.MIN_VALUE;
                int i2 = e;
                if ((i2 * (g + i2)) % h != 0) {
                    e = 56;
                    f = h();
                }
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objB = dVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.q;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
                return ((b) objB).d();
            }
            ResultKt.throwOnFailure(objB);
            double dA = ((b) objB).a();
            if (dA > 9.4d && dA < 10.2d) {
                z = false;
            }
            return new jq0.m(String.valueOf(dA), String.valueOf(z));
        }
        ResultKt.throwOnFailure(objB);
        rrdmyaixwdidvtq.a aVar = rrdmyaixwdidvtq.a.a;
        if (Intrinsics.areEqual(oVar, aVar.o())) {
            List<Integer> listListOf = CollectionsKt.listOf(Boxing.boxInt(1));
            dVar.q = 1;
            objB = b(listListOf, dVar);
        } else {
            if (!Intrinsics.areEqual(oVar, aVar.I())) {
                return null;
            }
            List<Integer> listListOf2 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(4)});
            dVar.q = 2;
            objB = b(listListOf2, dVar);
            int i4 = e;
            if ((i4 * (g + i4)) % h != 0) {
                e = h();
                f = h();
            }
        }
        return coroutine_suspended;
    }
}
