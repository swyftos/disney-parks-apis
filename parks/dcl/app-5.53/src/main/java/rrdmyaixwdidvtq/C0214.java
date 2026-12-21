package rrdmyaixwdidvtq;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.content.ContextCompat;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.tagmanager.DataLayer;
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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\f0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "", "sensorTypes", "Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$AccelerometerSensorData;", "collectData", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", AnalyticsConstants.EVENT_ID, "", "provide", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "AccelerometerSensorData", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAccelerometerDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccelerometerDataProvider.kt\ncom/inmobile/sse/datacollection/core/AccelerometerDataProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n31#2:163\n1#3:164\n1855#4,2:165\n*S KotlinDebug\n*F\n+ 1 AccelerometerDataProvider.kt\ncom/inmobile/sse/datacollection/core/AccelerometerDataProvider\n*L\n60#1:163\n87#1:165,2\n*E\n"})
public final class C0214 implements InterfaceC0074 {

    /* JADX INFO: renamed from: ћћ045B045B045B045B045B, reason: contains not printable characters */
    public static int f788045B045B045B045B045B = 91;

    /* JADX INFO: renamed from: ѱѱ04710471ѱѱ0471, reason: contains not printable characters */
    private static final C0456.C0457 f789047104710471;

    /* JADX INFO: renamed from: ѱѱѱѱѱѱ0471, reason: contains not printable characters */
    public static final C0220 f7900471 = new C0220(null);

    /* JADX INFO: renamed from: Ѽ047C047CѼѼѼѼ, reason: contains not printable characters */
    public static int f791047C047C = 2;

    /* JADX INFO: renamed from: Ѽ047CѼѼѼѼѼ, reason: contains not printable characters */
    public static int f792047C = 0;

    /* JADX INFO: renamed from: ѼѼ047CѼѼѼѼ, reason: contains not printable characters */
    public static int f793047C = 1;

    /* JADX INFO: renamed from: ѱ0471ѱѱѱѱ0471, reason: contains not printable characters */
    private final Context f79404710471;

    /* JADX INFO: renamed from: ѱѱ0471ѱѱѱ0471, reason: contains not printable characters */
    private final List<C0114<?>> f79504710471;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μμμμϑϑμ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/inmobile/sse/datacollection/core/AccelerometerDataProvider$collectData$listener$1", "Landroid/hardware/SensorEventListener;", "onAccuracyChanged", "", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "onSensorChanged", DataLayer.EVENT_KEY, "Landroid/hardware/SensorEvent;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0215 implements SensorEventListener {

        /* JADX INFO: renamed from: Ѽ047C047CѼѼ047CѼ, reason: contains not printable characters */
        public static int f796047C047C047C = 1;

        /* JADX INFO: renamed from: ѼѼ047C047CѼ047CѼ, reason: contains not printable characters */
        public static int f797047C047C047C = 0;

        /* JADX INFO: renamed from: ѼѼ047CѼѼ047CѼ, reason: contains not printable characters */
        public static int f798047C047C = 68;

        /* JADX INFO: renamed from: ѼѼѼ047CѼ047CѼ, reason: contains not printable characters */
        public static int f799047C047C = 2;

        /* JADX INFO: renamed from: ѱѱ04710471047104710471, reason: contains not printable characters */
        public final /* synthetic */ C0218 f80004710471047104710471;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μμμμϑϑμ$μμϑμϑϑμ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0216 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: йй0439йййй, reason: contains not printable characters */
            public static final C0216 f8010439;

            static {
                C0216 c0216 = new C0216();
                int iM2690047C047C047C047C = m2690047C047C047C047C();
                int iM2692047C047C047C = (iM2690047C047C047C047C * (m2692047C047C047C() + iM2690047C047C047C047C)) % m2691047C047C047C047C();
                f8010439 = c0216;
            }

            public C0216() {
                super(0);
            }

            /* JADX INFO: renamed from: Ѽ047C047CѼ047C047CѼ, reason: contains not printable characters */
            public static int m2690047C047C047C047C() {
                return 13;
            }

            /* JADX INFO: renamed from: Ѽ047CѼ047C047C047CѼ, reason: contains not printable characters */
            public static int m2691047C047C047C047C() {
                return 2;
            }

            /* JADX INFO: renamed from: ѼѼѼ047C047C047CѼ, reason: contains not printable characters */
            public static int m2692047C047C047C() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                int iM2690047C047C047C047C = m2690047C047C047C047C();
                int iM2692047C047C047C = (iM2690047C047C047C047C * (m2692047C047C047C() + iM2690047C047C047C047C)) % m2691047C047C047C047C();
                String strM26930425 = m26930425();
                int iM2690047C047C047C047C2 = m2690047C047C047C047C();
                int iM2692047C047C047C2 = (iM2690047C047C047C047C2 * (m2692047C047C047C() + iM2690047C047C047C047C2)) % m2691047C047C047C047C();
                return strM26930425;
            }

            /* JADX INFO: renamed from: ХХ0425ХХХХ, reason: contains not printable characters */
            public final String m26930425() {
                int iM2690047C047C047C047C = m2690047C047C047C047C();
                int iM2692047C047C047C = (iM2690047C047C047C047C * (m2692047C047C047C() + iM2690047C047C047C047C)) % m2691047C047C047C047C();
                return "Failed to process Sensor event";
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μμμμϑϑμ$μϑμμϑϑμ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0217 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: й0439ййййй, reason: contains not printable characters */
            public final /* synthetic */ SensorEvent f8020439;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0217(SensorEvent sensorEvent) {
                super(0);
                this.f8020439 = sensorEvent;
            }

            /* JADX INFO: renamed from: Ѽ047C047C047CѼ047CѼ, reason: contains not printable characters */
            public static int m2694047C047C047C047C() {
                return 31;
            }

            /* JADX INFO: renamed from: Ѽ047CѼѼ047C047CѼ, reason: contains not printable characters */
            public static int m2695047C047C047C() {
                return 2;
            }

            /* JADX INFO: renamed from: ѼѼ047CѼ047C047CѼ, reason: contains not printable characters */
            public static int m2696047C047C047C() {
                return 0;
            }

            /* JADX INFO: renamed from: ѼѼѼѼ047C047CѼ, reason: contains not printable characters */
            public static int m2697047C047C() {
                return 1;
            }

            /* JADX INFO: renamed from: Х0425ХХХХХ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final String invoke() {
                String stringType = this.f8020439.sensor.getStringType();
                int iM2694047C047C047C047C = m2694047C047C047C047C();
                int iM2697047C047C = (iM2694047C047C047C047C * (m2697047C047C() + iM2694047C047C047C047C)) % m2695047C047C047C();
                String string = Arrays.toString(this.f8020439.values);
                Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
                String str = "Event type " + stringType + ": " + string;
                int iM2694047C047C047C047C2 = ((m2694047C047C047C047C() + m2697047C047C()) * m2694047C047C047C047C()) % m2695047C047C047C();
                m2696047C047C047C();
                return str;
            }
        }

        public C0215(C0218 c0218) {
            this.f80004710471047104710471 = c0218;
        }

        /* JADX INFO: renamed from: Ѽ047CѼ047CѼ047CѼ, reason: contains not printable characters */
        public static int m2689047C047C047C() {
            return 6;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            Object obj;
            Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
            C0491.m4009047F047F047F047F047F(C0214.m26850425(), null, new C0217(event), 1, null);
            C0218 c0218 = this.f80004710471047104710471;
            try {
                Result.Companion companion = Result.Companion;
                int type = event.sensor.getType();
                if (type == 1) {
                    float[] fArr = event.values;
                    float f = fArr[0];
                    float f2 = fArr[1];
                    float f3 = fArr[2];
                    int i = f798047C047C;
                    if (((f796047C047C047C + i) * i) % f799047C047C != f797047C047C047C) {
                        f798047C047C = m2689047C047C047C();
                        f797047C047C047C = m2689047C047C047C();
                    }
                    c0218.m270404220422042204220422(f, f2, f3);
                } else if (type == 4) {
                    float[] fArr2 = event.values;
                    c0218.m270504220422042204220422(fArr2[0], fArr2[1], fArr2[2]);
                    int i2 = f798047C047C;
                    if ((i2 * (f796047C047C047C + i2)) % f799047C047C != 0) {
                        f798047C047C = m2689047C047C047C();
                        f796047C047C047C = 19;
                    }
                }
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                C0491.m4013047F047F047F(C0214.m26850425(), th2, C0216.f8010439);
            }
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μμμϑμϑμ, reason: contains not printable characters */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0016\u0010&\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0016\u0010'\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001e¨\u0006)"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$AccelerometerSensorData;", "", "<init>", "()V", "Lcom/inmobile/sse/models/AccelerometerData;", "getData", "()Lcom/inmobile/sse/models/AccelerometerData;", "", "getTotalAcceleration", "()D", "value", "mean", "(D)D", "", "x", "y", "z", "", "setAccelerometerData", "(FFF)V", "setGyroscopeData", "aCurrentX", "D", "aCurrentY", "aCurrentZ", "aPreviousX", "aPreviousY", "aPreviousZ", "", "aSamples", "I", "data", "Lcom/inmobile/sse/models/AccelerometerData;", "gCurrentX", "gCurrentY", "gCurrentZ", "gPreviousX", "gPreviousY", "gPreviousZ", "gSamples", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public private static final class C0218 {

        /* JADX INFO: renamed from: ѱ047104710471ѱѱ0471, reason: contains not printable characters */
        private static final C0219 f8030471047104710471;

        /* JADX INFO: renamed from: Ѽ047C047C047CѼѼѼ, reason: contains not printable characters */
        public static int f804047C047C047C = 18;

        /* JADX INFO: renamed from: Ѽ047C047CѼ047CѼѼ, reason: contains not printable characters */
        public static int f805047C047C047C = 0;

        /* JADX INFO: renamed from: Ѽ047CѼѼ047CѼѼ, reason: contains not printable characters */
        public static int f806047C047C = 2;

        /* JADX INFO: renamed from: ѼѼѼѼ047CѼѼ, reason: contains not printable characters */
        public static int f807047C = 1;

        /* JADX INFO: renamed from: ѱ0471047104710471ѱ0471, reason: contains not printable characters */
        private int f80804710471047104710471;

        /* JADX INFO: renamed from: ѱ04710471ѱ0471ѱ0471, reason: contains not printable characters */
        private double f8090471047104710471;

        /* JADX INFO: renamed from: ѱ04710471ѱѱ04710471, reason: contains not printable characters */
        private double f8100471047104710471;

        /* JADX INFO: renamed from: ѱ0471ѱ04710471ѱ0471, reason: contains not printable characters */
        private double f8110471047104710471;

        /* JADX INFO: renamed from: ѱ0471ѱ0471ѱ04710471, reason: contains not printable characters */
        private double f8120471047104710471;

        /* JADX INFO: renamed from: ѱ0471ѱѱ0471ѱ0471, reason: contains not printable characters */
        private double f813047104710471;

        /* JADX INFO: renamed from: ѱ0471ѱѱѱ04710471, reason: contains not printable characters */
        private double f814047104710471;

        /* JADX INFO: renamed from: ѱѱ047104710471ѱ0471, reason: contains not printable characters */
        private double f8150471047104710471;

        /* JADX INFO: renamed from: ѱѱ04710471ѱ04710471, reason: contains not printable characters */
        private final AccelerometerData f8160471047104710471 = new AccelerometerData(FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, 63, (DefaultConstructorMarker) null);

        /* JADX INFO: renamed from: ѱѱ0471ѱ0471ѱ0471, reason: contains not printable characters */
        private double f817047104710471;

        /* JADX INFO: renamed from: ѱѱ0471ѱѱ04710471, reason: contains not printable characters */
        private double f818047104710471;

        /* JADX INFO: renamed from: ѱѱѱ04710471ѱ0471, reason: contains not printable characters */
        private double f819047104710471;

        /* JADX INFO: renamed from: ѱѱѱ0471ѱ04710471, reason: contains not printable characters */
        private double f820047104710471;

        /* JADX INFO: renamed from: ѱѱѱѱ0471ѱ0471, reason: contains not printable characters */
        private int f82104710471;

        /* JADX INFO: renamed from: ѱѱѱѱѱ04710471, reason: contains not printable characters */
        private double f82204710471;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μμμϑμϑμ$μϑμϑμϑμ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$AccelerometerSensorData$Companion;", "", "()V", "PRECISION", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public private static final class C0219 {
            private C0219() {
            }

            public /* synthetic */ C0219(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int iM2701047C047C = m2701047C047C();
            if ((iM2701047C047C * (f807047C + iM2701047C047C)) % f806047C047C != 0) {
                f804047C047C047C = 85;
                f805047C047C047C = m2701047C047C();
                int i = f804047C047C047C;
                if ((i * (f807047C + i)) % f806047C047C != 0) {
                    f804047C047C047C = m2701047C047C();
                    f805047C047C047C = m2701047C047C();
                }
            }
            f8030471047104710471 = new C0219(null);
        }

        /* JADX INFO: renamed from: ТТТ0422042204220422, reason: contains not printable characters */
        private final double m26990422042204220422(double d) {
            if (this.f82104710471 == 0) {
                return d;
            }
            BigDecimal bigDecimalRound = new BigDecimal(d).round(new MathContext(3, RoundingMode.HALF_UP));
            int i = f804047C047C047C;
            if (((f807047C + i) * i) % m2700047C047C047C() != f805047C047C047C) {
                f804047C047C047C = 21;
                f805047C047C047C = 10;
            }
            double dDoubleValue = bigDecimalRound.doubleValue();
            if (((m2701047C047C() + f807047C) * m2701047C047C()) % f806047C047C != f805047C047C047C) {
                f804047C047C047C = 26;
                f805047C047C047C = m2701047C047C();
            }
            return dDoubleValue;
        }

        /* JADX INFO: renamed from: Ѽ047CѼ047C047CѼѼ, reason: contains not printable characters */
        public static int m2700047C047C047C() {
            return 2;
        }

        /* JADX INFO: renamed from: ѼѼ047CѼ047CѼѼ, reason: contains not printable characters */
        public static int m2701047C047C() {
            return 37;
        }

        /* JADX INFO: renamed from: ѼѼѼ047C047CѼѼ, reason: contains not printable characters */
        public static int m2702047C047C() {
            return 1;
        }

        /* JADX INFO: renamed from: Т04220422Т042204220422, reason: contains not printable characters */
        public final double m270304220422042204220422() {
            double dM26990422042204220422 = m26990422042204220422(this.f817047104710471);
            double dM26990422042204220423 = m26990422042204220422(this.f819047104710471);
            double dM26990422042204220424 = m26990422042204220422(this.f8150471047104710471);
            double d = (dM26990422042204220422 * dM26990422042204220422) + (dM26990422042204220423 * dM26990422042204220423);
            int i = f804047C047C047C;
            int i2 = f807047C;
            int i3 = f806047C047C;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f805047C047C047C;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f804047C047C047C = 61;
                    f805047C047C047C = 30;
                }
                f804047C047C047C = m2701047C047C();
                f805047C047C047C = m2701047C047C();
            }
            return Math.sqrt(d + (dM26990422042204220424 * dM26990422042204220424));
        }

        /* JADX INFO: renamed from: Т0422Т0422042204220422, reason: contains not printable characters */
        public final void m270404220422042204220422(float f, float f2, float f3) {
            int i = this.f82104710471 + 1;
            this.f82104710471 = i;
            int i2 = f804047C047C047C;
            int i3 = i2 * (f807047C + i2);
            int i4 = f806047C047C;
            if (i3 % i4 != 0) {
                f804047C047C047C = 98;
                f807047C = 63;
            }
            double d = this.f813047104710471;
            double d2 = (((double) f) - d) / ((double) i);
            int i5 = f804047C047C047C;
            if ((i5 * (f807047C + i5)) % i4 != 0) {
                f804047C047C047C = 15;
                f807047C = m2701047C047C();
            }
            double d3 = d + d2;
            this.f817047104710471 = d3;
            this.f813047104710471 = d3;
            double d4 = this.f8090471047104710471;
            int i6 = this.f82104710471;
            double d5 = d4 + ((((double) f2) - d4) / ((double) i6));
            this.f819047104710471 = d5;
            this.f8090471047104710471 = d5;
            double d6 = this.f8110471047104710471;
            double d7 = d6 + ((((double) f3) - d6) / ((double) i6));
            this.f8150471047104710471 = d7;
            this.f8110471047104710471 = d7;
        }

        /* JADX INFO: renamed from: ТТ04220422042204220422, reason: contains not printable characters */
        public final void m270504220422042204220422(float f, float f2, float f3) {
            int i = this.f80804710471047104710471 + 1;
            this.f80804710471047104710471 = i;
            double d = this.f82204710471;
            double d2 = d + ((((double) f) - d) / ((double) i));
            this.f814047104710471 = d2;
            this.f82204710471 = d2;
            double d3 = this.f818047104710471;
            double d4 = d3 + ((((double) f2) - d3) / ((double) i));
            int i2 = f804047C047C047C;
            if (((f807047C + i2) * i2) % f806047C047C != f805047C047C047C) {
                int iM2701047C047C = m2701047C047C();
                f804047C047C047C = iM2701047C047C;
                f805047C047C047C = 61;
                if (((iM2701047C047C + m2702047C047C()) * f804047C047C047C) % f806047C047C != f805047C047C047C) {
                    f804047C047C047C = m2701047C047C();
                    f805047C047C047C = m2701047C047C();
                }
            }
            this.f8100471047104710471 = d4;
            this.f818047104710471 = d4;
            double d5 = this.f820047104710471;
            double d6 = d5 + ((((double) f3) - d5) / ((double) this.f80804710471047104710471));
            this.f8120471047104710471 = d6;
            this.f820047104710471 = d6;
        }

        /* JADX INFO: renamed from: ТТ0422Т042204220422, reason: contains not printable characters */
        public final AccelerometerData m27060422042204220422() {
            this.f8160471047104710471.setAccelerometerX(this.f817047104710471);
            this.f8160471047104710471.setAccelerometerY(this.f819047104710471);
            this.f8160471047104710471.setAccelerometerZ(this.f8150471047104710471);
            this.f8160471047104710471.setGyroscopeX(this.f814047104710471);
            this.f8160471047104710471.setGyroscopeY(this.f8100471047104710471);
            int iM2701047C047C = m2701047C047C();
            if ((iM2701047C047C * (m2702047C047C() + iM2701047C047C)) % m2700047C047C047C() != 0) {
                f804047C047C047C = m2701047C047C();
                f805047C047C047C = m2701047C047C();
            }
            this.f8160471047104710471.setGyroscopeZ(this.f8120471047104710471);
            return this.f8160471047104710471;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μμϑϑμϑμ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerDataProvider$Companion;", "", "()V", "IS_MOVING_MAX", "", "IS_MOVING_MIN", "SENSOR_CAPTURE_DURATION", "", "logger", "Lcom/inmobile/sse/logging/Bio$Companion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0220 {
        private C0220() {
        }

        public /* synthetic */ C0220(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μϑϑμϑϑμ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.AccelerometerDataProvider", f = "AccelerometerDataProvider.kt", i = {}, l = {DelegateType.PROHIBITED_ITEMS_CARD, DelegateType.PORT_ARRIVAL_CARD}, m = "provide", n = {}, s = {})
    public static final class C0221 extends ContinuationImpl {

        /* JADX INFO: renamed from: й04390439йййй, reason: contains not printable characters */
        public /* synthetic */ Object f82304390439;

        /* JADX INFO: renamed from: й0439й0439ййй, reason: contains not printable characters */
        public int f82404390439;

        public C0221(Continuation<? super C0221> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѽ047C047C047C047C047CѼ, reason: contains not printable characters */
        public static int m2707047C047C047C047C047C() {
            return 89;
        }

        /* JADX INFO: renamed from: Ѽ047CѼѼѼѼ047C, reason: contains not printable characters */
        public static int m2708047C047C() {
            return 1;
        }

        /* JADX INFO: renamed from: ѼѼ047CѼѼѼ047C, reason: contains not printable characters */
        public static int m2709047C047C() {
            return 2;
        }

        /* JADX INFO: renamed from: ѼѼѼѼѼѼ047C, reason: contains not printable characters */
        public static int m2710047C() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f82304390439 = obj;
            this.f82404390439 |= Integer.MIN_VALUE;
            if (((m2707047C047C047C047C047C() + m2708047C047C()) * m2707047C047C047C047C047C()) % m2709047C047C() != m2710047C()) {
                int iM2707047C047C047C047C047C = ((m2707047C047C047C047C047C() + m2708047C047C()) * m2707047C047C047C047C047C()) % m2709047C047C();
                m2710047C();
            }
            return C0214.this.mo2021042504250425(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμϑμ$μϑϑϑμϑμ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.AccelerometerDataProvider", f = "AccelerometerDataProvider.kt", i = {0, 0, 0}, l = {91}, m = "collectData", n = {"sensorManager", "sensorData", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1", "L$2"})
    public static final class C0222 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѱ04710471ѱ047104710471, reason: contains not printable characters */
        public /* synthetic */ Object f82604710471047104710471;

        /* JADX INFO: renamed from: ѱ0471ѱ0471047104710471, reason: contains not printable characters */
        public int f82704710471047104710471;

        /* JADX INFO: renamed from: ѱ0471ѱѱ047104710471, reason: contains not printable characters */
        public Object f8280471047104710471;

        /* JADX INFO: renamed from: ѱѱ0471ѱ047104710471, reason: contains not printable characters */
        public Object f8290471047104710471;

        /* JADX INFO: renamed from: ѱѱѱѱ047104710471, reason: contains not printable characters */
        public Object f831047104710471;

        public C0222(Continuation<? super C0222> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѽ047C047C047C047CѼѼ, reason: contains not printable characters */
        public static int m2711047C047C047C047C() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѽ047CѼѼѼ047CѼ, reason: contains not printable characters */
        public static int m2712047C047C() {
            return 2;
        }

        /* JADX INFO: renamed from: ѼѼ047C047C047CѼѼ, reason: contains not printable characters */
        public static int m2713047C047C047C() {
            return 43;
        }

        /* JADX INFO: renamed from: ѼѼѼѼѼ047CѼ, reason: contains not printable characters */
        public static int m2714047C() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f82604710471047104710471 = obj;
            this.f82704710471047104710471 |= Integer.MIN_VALUE;
            Object objM268304250425 = C0214.m268304250425(C0214.this, null, this);
            if (((m2713047C047C047C() + m2714047C()) * m2713047C047C047C()) % m2712047C047C() != m2711047C047C047C047C()) {
                int iM2713047C047C047C = m2713047C047C047C();
                int iM2714047C = (iM2713047C047C047C * (m2714047C() + iM2713047C047C047C)) % m2712047C047C();
            }
            return objM268304250425;
        }
    }

    static {
        int i = f788045B045B045B045B045B;
        if (((f793047C + i) * i) % m2687047C047C() != f792047C) {
            f788045B045B045B045B045B = 11;
            f792047C = m2688047C();
            if (((f788045B045B045B045B045B + m2686047C047C()) * f788045B045B045B045B045B) % f791047C047C != f792047C) {
                f788045B045B045B045B045B = 9;
                f792047C = 62;
            }
        }
        f789047104710471 = C0456.f1863043E043E;
    }

    public C0214(Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f79404710471 = context;
        C0058 c0058 = C0058.f80453045304530453;
        this.f79504710471 = CollectionsKt.listOf(new C0114[]{c0058.m19070423(), c0058.m192304540454045404540454()});
    }

    /* JADX INFO: renamed from: Х04250425ХХХХ, reason: contains not printable characters */
    public static final /* synthetic */ Object m268304250425(C0214 c0214, List list, Continuation continuation) {
        int i = f788045B045B045B045B045B;
        if ((i * (f793047C + i)) % f791047C047C != 0) {
            f788045B045B045B045B045B = m2688047C();
            f792047C = m2688047C();
            int i2 = f788045B045B045B045B045B;
            if ((i2 * (f793047C + i2)) % f791047C047C != 0) {
                f788045B045B045B045B045B = 60;
                f792047C = 75;
            }
        }
        return c0214.m268404250425(list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    /* JADX INFO: renamed from: Х0425Х0425ХХХ, reason: contains not printable characters */
    private final Object m268404250425(List<Integer> list, Continuation<? super C0218> continuation) throws Throwable {
        C0222 c0222;
        SensorManager sensorManager;
        C0215 c0215;
        C0218 c0218;
        if (continuation instanceof C0222) {
            c0222 = (C0222) continuation;
            int i = c0222.f82704710471047104710471;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0222.f82704710471047104710471 = i - Integer.MIN_VALUE;
                int i2 = f788045B045B045B045B045B;
                if (((f793047C + i2) * i2) % f791047C047C != f792047C) {
                    f788045B045B045B045B045B = 64;
                    f792047C = m2688047C();
                }
            } else {
                c0222 = new C0222(continuation);
            }
        } else {
            c0222 = new C0222(continuation);
        }
        Object obj = c0222.f82604710471047104710471;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0222.f82704710471047104710471;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0215 = (C0215) c0222.f8290471047104710471;
            c0218 = (C0218) c0222.f8280471047104710471;
            sensorManager = (SensorManager) c0222.f831047104710471;
            try {
                ResultKt.throwOnFailure(obj);
                sensorManager.unregisterListener(c0215);
                return c0218;
            } catch (Throwable th) {
                th = th;
                sensorManager.unregisterListener(c0215);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        SensorManager sensorManager2 = (SensorManager) ContextCompat.getSystemService(this.f79404710471, SensorManager.class);
        if (sensorManager2 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("SensorManager unavailable");
            int i4 = f788045B045B045B045B045B;
            if (((f793047C + i4) * i4) % f791047C047C == f792047C) {
                throw illegalStateException;
            }
            f788045B045B045B045B045B = 2;
            f792047C = m2688047C();
            throw illegalStateException;
        }
        C0218 c0219 = new C0218();
        C0215 c0216 = new C0215(c0219);
        try {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                sensorManager2.registerListener(c0216, sensorManager2.getDefaultSensor(((Number) it.next()).intValue()), 1);
            }
            c0222.f831047104710471 = sensorManager2;
            c0222.f8280471047104710471 = c0219;
            c0222.f8290471047104710471 = c0216;
            c0222.f82704710471047104710471 = 1;
            if (DelayKt.delay(100L, c0222) == coroutine_suspended) {
                return coroutine_suspended;
            }
            sensorManager = sensorManager2;
            c0218 = c0219;
            c0215 = c0216;
            sensorManager.unregisterListener(c0215);
            return c0218;
        } catch (Throwable th2) {
            th = th2;
            sensorManager = sensorManager2;
            c0215 = c0216;
            sensorManager.unregisterListener(c0215);
            throw th;
        }
    }

    /* JADX INFO: renamed from: ХХХ0425ХХХ, reason: contains not printable characters */
    public static final /* synthetic */ C0456.C0457 m26850425() {
        C0456.C0457 c0457 = f789047104710471;
        if (((m2688047C() + f793047C) * m2688047C()) % f791047C047C != f792047C) {
            f788045B045B045B045B045B = 56;
            f792047C = m2688047C();
        }
        return c0457;
    }

    /* JADX INFO: renamed from: Ѽ047CѼ047CѼѼѼ, reason: contains not printable characters */
    public static int m2686047C047C() {
        return 1;
    }

    /* JADX INFO: renamed from: ѼѼ047C047CѼѼѼ, reason: contains not printable characters */
    public static int m2687047C047C() {
        return 2;
    }

    /* JADX INFO: renamed from: ѼѼѼ047CѼѼѼ, reason: contains not printable characters */
    public static int m2688047C() {
        return 64;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r7 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ce, code lost:
    
        if (r7 == r1) goto L37;
     */
    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: Х042504250425ХХХ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo2021042504250425(C0114<?> c0114, Continuation<Object> continuation) throws Throwable {
        C0221 c0221;
        if (continuation instanceof C0221) {
            c0221 = (C0221) continuation;
            int i = c0221.f82404390439;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0221.f82404390439 = i - Integer.MIN_VALUE;
                int i2 = f788045B045B045B045B045B;
                if ((i2 * (f793047C + i2)) % f791047C047C != 0) {
                    f788045B045B045B045B045B = 56;
                    f792047C = m2688047C();
                }
            } else {
                c0221 = new C0221(continuation);
            }
        } else {
            c0221 = new C0221(continuation);
        }
        Object objM268404250425 = c0221.f82304390439;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0221.f82404390439;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM268404250425);
                return ((C0218) objM268404250425).m27060422042204220422();
            }
            ResultKt.throwOnFailure(objM268404250425);
            double dM270304220422042204220422 = ((C0218) objM268404250425).m270304220422042204220422();
            if (dM270304220422042204220422 > 9.4d && dM270304220422042204220422 < 10.2d) {
                z = false;
            }
            return new C0099(String.valueOf(dM270304220422042204220422), String.valueOf(z));
        }
        ResultKt.throwOnFailure(objM268404250425);
        C0058 c0058 = C0058.f80453045304530453;
        if (Intrinsics.areEqual(c0114, c0058.m19070423())) {
            List<Integer> listListOf = CollectionsKt.listOf(Boxing.boxInt(1));
            c0221.f82404390439 = 1;
            objM268404250425 = m268404250425(listListOf, c0221);
        } else {
            if (!Intrinsics.areEqual(c0114, c0058.m192304540454045404540454())) {
                return null;
            }
            List<Integer> listListOf2 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(4)});
            c0221.f82404390439 = 2;
            objM268404250425 = m268404250425(listListOf2, c0221);
            int i4 = f788045B045B045B045B045B;
            if ((i4 * (f793047C + i4)) % f791047C047C != 0) {
                f788045B045B045B045B045B = m2688047C();
                f792047C = m2688047C();
            }
        }
        return coroutine_suspended;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: ХХ04250425ХХХ */
    public List<C0114<?>> mo202204250425() {
        List<C0114<?>> list = this.f79504710471;
        int i = f788045B045B045B045B045B;
        if (((f793047C + i) * i) % f791047C047C != f792047C) {
            if (((m2688047C() + m2686047C047C()) * m2688047C()) % f791047C047C != f792047C) {
                f788045B045B045B045B045B = m2688047C();
                f792047C = 99;
            }
            f788045B045B045B045B045B = m2688047C();
            f792047C = m2688047C();
        }
        return list;
    }
}
