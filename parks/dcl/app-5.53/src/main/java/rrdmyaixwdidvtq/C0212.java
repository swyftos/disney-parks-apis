package rrdmyaixwdidvtq;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμμϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J&\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0011\u0010\u000e\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/datacollection/core/CameraInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getMaxResolution", "Lkotlin/Pair;", "", "streamConfigMap", "Landroid/hardware/camera2/params/StreamConfigurationMap;", "getMinMaxFps", "characteristics", "Landroid/hardware/camera2/CameraCharacteristics;", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCameraInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n50#2,3:130\n53#2:135\n13579#3,2:133\n1#4:136\n*S KotlinDebug\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider\n*L\n32#1:130,3\n32#1:135\n34#1:133,2\n*E\n"})
public final class C0212 extends AbstractC0073<JsonArray> {

    /* JADX INFO: renamed from: Ѻ047AѺѺ047AѺѺ, reason: contains not printable characters */
    public static int f780047A047A = 41;

    /* JADX INFO: renamed from: ѺѺ047A047A047AѺѺ, reason: contains not printable characters */
    public static int f781047A047A047A = 1;

    /* JADX INFO: renamed from: ѺѺ047AѺ047AѺѺ, reason: contains not printable characters */
    public static int f782047A047A = 0;

    /* JADX INFO: renamed from: ѺѺѺ047A047AѺѺ, reason: contains not printable characters */
    public static int f783047A047A = 2;

    /* JADX INFO: renamed from: йййй04390439й, reason: contains not printable characters */
    private final Context f78404390439;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μϑϑμμμϑ$μμμϑμμϑ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nCameraInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider$provide$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,129:1\n1#2:130\n12774#3,2:131\n*S KotlinDebug\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider$provide$2$1$1\n*L\n72#1:131,2\n*E\n"})
    public static final class C0213 extends Lambda implements Function1<JsonObjectBuilder, Unit> {

        /* JADX INFO: renamed from: й04390439й04390439й, reason: contains not printable characters */
        public final /* synthetic */ C0212 f7850439043904390439;

        /* JADX INFO: renamed from: й0439йй04390439й, reason: contains not printable characters */
        public final /* synthetic */ CameraManager f786043904390439;

        /* JADX INFO: renamed from: йй0439й04390439й, reason: contains not printable characters */
        public final /* synthetic */ String f787043904390439;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0213(CameraManager cameraManager, String str, C0212 c0212) {
            super(1);
            this.f786043904390439 = cameraManager;
            this.f787043904390439 = str;
            this.f7850439043904390439 = c0212;
        }

        /* JADX INFO: renamed from: Ѻ047A047A047A047AѺѺ, reason: contains not printable characters */
        public static int m2678047A047A047A047A() {
            return 35;
        }

        /* JADX INFO: renamed from: Ѻ047AѺѺѺ047AѺ, reason: contains not printable characters */
        public static int m2679047A047A() {
            return 1;
        }

        /* JADX INFO: renamed from: ѺѺ047AѺѺ047AѺ, reason: contains not printable characters */
        public static int m2680047A047A() {
            return 2;
        }

        /* JADX INFO: renamed from: ѺѺѺѺѺ047AѺ, reason: contains not printable characters */
        public static int m2681047A() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws CameraAccessException {
            m268204250425((JsonObjectBuilder) obj);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0085  */
        /* JADX WARN: Code duplicated, block: B:17:0x008c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0090  */
        /* JADX WARN: Code duplicated, block: B:21:0x009b  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:28:0x00be  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:32:0x00de  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:43:0x0116  */
        /* JADX WARN: Code duplicated, block: B:46:0x0141  */
        /* JADX WARN: Code duplicated, block: B:48:0x0145  */
        /* JADX WARN: Code duplicated, block: B:51:0x014b A[LOOP:0: B:47:0x0143->B:51:0x014b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:52:0x014e A[EDGE_INSN: B:52:0x014e->B:53:0x014f BREAK  A[LOOP:0: B:47:0x0143->B:51:0x014b]] */
        /* JADX WARN: Code duplicated, block: B:55:0x0162  */
        /* JADX WARN: Code duplicated, block: B:58:0x0173  */
        /* JADX WARN: Code duplicated, block: B:61:0x0193  */
        /* JADX WARN: Code duplicated, block: B:64:0x019d  */
        /* JADX WARN: Code duplicated, block: B:65:0x019f  */
        /* JADX WARN: Code duplicated, block: B:68:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:79:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:82:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:88:0x0149 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x014e A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:43:0x0116, please report this as an issue */
        /* JADX INFO: renamed from: ХХХ04250425ХХ, reason: contains not printable characters */
        public final void m268204250425(JsonObjectBuilder jsonObjectBuilder) throws CameraAccessException {
            String str;
            StreamConfigurationMap streamConfigurationMap;
            String str2;
            Pair pairM2673042504250425;
            int iIntValue;
            int iIntValue2;
            Pair pairM2674042504250425;
            Integer num;
            Integer num2;
            Float f;
            float fFloatValue;
            Range range;
            int[] iArr;
            boolean z;
            Boolean bool;
            Boolean bool2;
            Integer num3;
            boolean z2;
            Range range2;
            boolean z3;
            Integer num4;
            Integer num5;
            Integer num6;
            int length;
            int i;
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
            CameraCharacteristics cameraCharacteristics = this.f786043904390439.getCameraCharacteristics(this.f787043904390439);
            Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "camManager.getCameraCharacteristics(camId)");
            String str3 = this.f787043904390439;
            Intrinsics.checkNotNullExpressionValue(str3, "camId");
            JsonElementBuildersKt.put(jsonObjectBuilder, "camera_id", Integer.valueOf(Integer.parseInt(str3)));
            Integer num7 = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            boolean z4 = true;
            if (num7 != null) {
                if (num7.intValue() == 0) {
                    str = "Front";
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "lens_facing", str);
                streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                str2 = null;
                if (streamConfigurationMap != null) {
                    pairM2673042504250425 = C0212.m2673042504250425(this.f7850439043904390439, streamConfigurationMap);
                } else {
                    pairM2673042504250425 = null;
                }
                if (pairM2673042504250425 != null) {
                    iIntValue = ((Number) pairM2673042504250425.getFirst()).intValue();
                } else {
                    iIntValue = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_width", Integer.valueOf(iIntValue));
                if (pairM2673042504250425 != null) {
                    iIntValue2 = ((Number) pairM2673042504250425.getSecond()).intValue();
                } else {
                    iIntValue2 = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_height", Integer.valueOf(iIntValue2));
                if (streamConfigurationMap != null) {
                    C0212 c0212 = this.f7850439043904390439;
                    int iM2678047A047A047A047A = m2678047A047A047A047A();
                    int iM2679047A047A = (iM2678047A047A047A047A * (m2679047A047A() + iM2678047A047A047A047A)) % m2680047A047A();
                    pairM2674042504250425 = C0212.m2674042504250425(c0212, cameraCharacteristics, streamConfigurationMap);
                } else {
                    pairM2674042504250425 = null;
                }
                if (pairM2674042504250425 != null) {
                    num = (Integer) pairM2674042504250425.getFirst();
                } else {
                    num = null;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "min_frame_rate", num);
                if (pairM2674042504250425 != null) {
                    num2 = (Integer) pairM2674042504250425.getSecond();
                } else {
                    num2 = null;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_frame_rate", num2);
                f = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
                if (f == null) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = f.floatValue();
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_zoom_factor", Float.valueOf(fFloatValue));
                range = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
                if (range != null) {
                    str2 = range.getLower() + AnalyticsConstants.ANALYTICS_DELIMITER + range.getUpper();
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "iso_values", str2);
                iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
                if (iArr == null) {
                    z = false;
                    break;
                }
                length = iArr.length;
                i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    } else {
                        if (iArr[i] == 1) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "auto_focus_supported", Boolean.valueOf(z));
                bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "auto_exposure_lock_supported", bool);
                bool2 = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                if (bool2 == null) {
                    bool2 = Boolean.FALSE;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "flash_supported", bool2);
                int iM2678047A047A047A047A2 = m2678047A047A047A047A();
                int iM2679047A047A2 = (iM2678047A047A047A047A2 * (m2679047A047A() + iM2678047A047A047A047A2)) % m2680047A047A();
                num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
                if (num3 == null) {
                    num3 = 0;
                }
                if (num3.intValue() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "face_detection_supported", Boolean.valueOf(z2));
                range2 = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                if (range2 != null || (((num5 = (Integer) range2.getUpper()) != null && num5.intValue() == 0) || ((num6 = (Integer) range2.getLower()) != null && num6.intValue() == 0))) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "ev_compensation_supported", Boolean.valueOf(z3));
                num4 = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                if (num4 != null && num4.intValue() == 0) {
                    z4 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "ev_metering_supported", Boolean.valueOf(z4));
            }
            int iM2678047A047A047A047A3 = ((m2678047A047A047A047A() + m2679047A047A()) * m2678047A047A047A047A()) % m2680047A047A();
            m2681047A();
            if (num7 != null) {
                if (num7.intValue() == 1) {
                    str = "Back";
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "lens_facing", str);
                streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                str2 = null;
                if (streamConfigurationMap != null) {
                    pairM2673042504250425 = C0212.m2673042504250425(this.f7850439043904390439, streamConfigurationMap);
                } else {
                    pairM2673042504250425 = null;
                }
                if (pairM2673042504250425 != null) {
                    iIntValue = ((Number) pairM2673042504250425.getFirst()).intValue();
                } else {
                    iIntValue = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_width", Integer.valueOf(iIntValue));
                if (pairM2673042504250425 != null) {
                    iIntValue2 = ((Number) pairM2673042504250425.getSecond()).intValue();
                } else {
                    iIntValue2 = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_height", Integer.valueOf(iIntValue2));
                if (streamConfigurationMap != null) {
                    C0212 c0213 = this.f7850439043904390439;
                    int iM2678047A047A047A047A4 = m2678047A047A047A047A();
                    int iM2679047A047A3 = (iM2678047A047A047A047A4 * (m2679047A047A() + iM2678047A047A047A047A4)) % m2680047A047A();
                    pairM2674042504250425 = C0212.m2674042504250425(c0213, cameraCharacteristics, streamConfigurationMap);
                } else {
                    pairM2674042504250425 = null;
                }
                if (pairM2674042504250425 != null) {
                    num = (Integer) pairM2674042504250425.getFirst();
                } else {
                    num = null;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "min_frame_rate", num);
                if (pairM2674042504250425 != null) {
                    num2 = (Integer) pairM2674042504250425.getSecond();
                } else {
                    num2 = null;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_frame_rate", num2);
                f = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
                if (f == null) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = f.floatValue();
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_zoom_factor", Float.valueOf(fFloatValue));
                range = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
                if (range != null) {
                    str2 = range.getLower() + AnalyticsConstants.ANALYTICS_DELIMITER + range.getUpper();
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "iso_values", str2);
                iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
                if (iArr == null) {
                    z = false;
                    break;
                }
                length = iArr.length;
                i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    } else {
                        if (iArr[i] == 1) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "auto_focus_supported", Boolean.valueOf(z));
                bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "auto_exposure_lock_supported", bool);
                bool2 = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                if (bool2 == null) {
                    bool2 = Boolean.FALSE;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "flash_supported", bool2);
                int iM2678047A047A047A047A5 = m2678047A047A047A047A();
                int iM2679047A047A4 = (iM2678047A047A047A047A5 * (m2679047A047A() + iM2678047A047A047A047A5)) % m2680047A047A();
                num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
                if (num3 == null) {
                    num3 = 0;
                }
                if (num3.intValue() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "face_detection_supported", Boolean.valueOf(z2));
                range2 = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                if (range2 != null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "ev_compensation_supported", Boolean.valueOf(z3));
                num4 = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                if (num4 != null) {
                    z4 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "ev_metering_supported", Boolean.valueOf(z4));
            }
            int iM2678047A047A047A047A6 = ((m2678047A047A047A047A() + m2679047A047A()) * m2678047A047A047A047A()) % m2680047A047A();
            m2681047A();
            str = "Unspecified";
            JsonElementBuildersKt.put(jsonObjectBuilder, "lens_facing", str);
            streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            str2 = null;
            if (streamConfigurationMap != null) {
                pairM2673042504250425 = C0212.m2673042504250425(this.f7850439043904390439, streamConfigurationMap);
            } else {
                pairM2673042504250425 = null;
            }
            if (pairM2673042504250425 != null) {
                iIntValue = ((Number) pairM2673042504250425.getFirst()).intValue();
            } else {
                iIntValue = 0;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_width", Integer.valueOf(iIntValue));
            if (pairM2673042504250425 != null) {
                iIntValue2 = ((Number) pairM2673042504250425.getSecond()).intValue();
            } else {
                iIntValue2 = 0;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_height", Integer.valueOf(iIntValue2));
            if (streamConfigurationMap != null) {
                C0212 c0214 = this.f7850439043904390439;
                int iM2678047A047A047A047A7 = m2678047A047A047A047A();
                int iM2679047A047A5 = (iM2678047A047A047A047A7 * (m2679047A047A() + iM2678047A047A047A047A7)) % m2680047A047A();
                pairM2674042504250425 = C0212.m2674042504250425(c0214, cameraCharacteristics, streamConfigurationMap);
            } else {
                pairM2674042504250425 = null;
            }
            if (pairM2674042504250425 != null) {
                num = (Integer) pairM2674042504250425.getFirst();
            } else {
                num = null;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "min_frame_rate", num);
            if (pairM2674042504250425 != null) {
                num2 = (Integer) pairM2674042504250425.getSecond();
            } else {
                num2 = null;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "max_frame_rate", num2);
            f = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (f == null) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = f.floatValue();
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "max_zoom_factor", Float.valueOf(fFloatValue));
            range = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
            if (range != null) {
                str2 = range.getLower() + AnalyticsConstants.ANALYTICS_DELIMITER + range.getUpper();
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "iso_values", str2);
            iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            if (iArr == null) {
                z = false;
                break;
            }
            length = iArr.length;
            i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i] == 1) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "auto_focus_supported", Boolean.valueOf(z));
            bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "auto_exposure_lock_supported", bool);
            bool2 = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            if (bool2 == null) {
                bool2 = Boolean.FALSE;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "flash_supported", bool2);
            int iM2678047A047A047A047A8 = m2678047A047A047A047A();
            int iM2679047A047A6 = (iM2678047A047A047A047A8 * (m2679047A047A() + iM2678047A047A047A047A8)) % m2680047A047A();
            num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
            if (num3 == null) {
                num3 = 0;
            }
            if (num3.intValue() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "face_detection_supported", Boolean.valueOf(z2));
            range2 = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            if (range2 != null) {
                z3 = false;
            } else {
                z3 = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "ev_compensation_supported", Boolean.valueOf(z3));
            num4 = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
            if (num4 != null) {
                z4 = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "ev_metering_supported", Boolean.valueOf(z4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0212(Context context) {
        super(C0058.C0059.f6604630463.m1935045404540454(), new C0098(context, 21, null, null, 12, null));
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f78404390439 = context;
    }

    /* JADX INFO: renamed from: Х0425042504250425ХХ, reason: contains not printable characters */
    private final Pair<Integer, Integer> m26720425042504250425(StreamConfigurationMap streamConfigurationMap) {
        int i = f780047A047A;
        if (((f781047A047A047A + i) * i) % f783047A047A != f782047A047A) {
            f780047A047A = 99;
            f782047A047A = 73;
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(256);
        if (outputSizes == null || outputSizes.length == 0) {
            outputSizes = null;
        }
        if (outputSizes == null) {
            return null;
        }
        if (outputSizes.length == 0) {
            throw new NoSuchElementException();
        }
        Integer numValueOf = Integer.valueOf(outputSizes[0].getWidth());
        IntIterator it = new IntRange(1, ArraysKt.getLastIndex(outputSizes)).iterator();
        while (it.hasNext()) {
            Integer numValueOf2 = Integer.valueOf(outputSizes[it.nextInt()].getWidth());
            if (numValueOf.compareTo(numValueOf2) < 0) {
                numValueOf = numValueOf2;
            }
        }
        if (outputSizes.length == 0) {
            throw new NoSuchElementException();
        }
        Integer numValueOf3 = Integer.valueOf(outputSizes[0].getHeight());
        IntIterator it2 = new IntRange(1, ArraysKt.getLastIndex(outputSizes)).iterator();
        while (it2.hasNext()) {
            Integer numValueOf4 = Integer.valueOf(outputSizes[it2.nextInt()].getHeight());
            if (numValueOf3.compareTo(numValueOf4) < 0) {
                numValueOf3 = numValueOf4;
            }
        }
        Pair<Integer, Integer> pair = new Pair<>(numValueOf, numValueOf3);
        int i2 = f780047A047A;
        if ((i2 * (f781047A047A047A + i2)) % f783047A047A != 0) {
            f780047A047A = 23;
            f782047A047A = 2;
        }
        return pair;
    }

    /* JADX INFO: renamed from: Х0425Х04250425ХХ, reason: contains not printable characters */
    public static final /* synthetic */ Pair m2673042504250425(C0212 c0212, StreamConfigurationMap streamConfigurationMap) {
        int i = f780047A047A;
        if (((f781047A047A047A + i) * i) % f783047A047A != f782047A047A) {
            f780047A047A = m2677047A047A047A();
            int iM2677047A047A047A = m2677047A047A047A();
            f782047A047A = iM2677047A047A047A;
            int i2 = f780047A047A;
            if (((f781047A047A047A + i2) * i2) % f783047A047A != iM2677047A047A047A) {
                f780047A047A = m2677047A047A047A();
                f782047A047A = m2677047A047A047A();
            }
        }
        return c0212.m26720425042504250425(streamConfigurationMap);
    }

    /* JADX INFO: renamed from: ХХ042504250425ХХ, reason: contains not printable characters */
    public static final /* synthetic */ Pair m2674042504250425(C0212 c0212, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap) {
        int i = f780047A047A;
        if (((f781047A047A047A + i) * i) % f783047A047A != f782047A047A) {
            f780047A047A = m2677047A047A047A();
            f782047A047A = m2677047A047A047A();
        }
        Pair<Integer, Integer> pairM26750425 = c0212.m26750425(cameraCharacteristics, streamConfigurationMap);
        int i2 = f780047A047A;
        if ((i2 * (f781047A047A047A + i2)) % f783047A047A != 0) {
            f780047A047A = m2677047A047A047A();
            f782047A047A = 52;
        }
        return pairM26750425;
    }

    /* JADX INFO: renamed from: ХХХХХ0425Х, reason: contains not printable characters */
    private final Pair<Integer, Integer> m26750425(CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap) {
        Range<Integer>[] highSpeedVideoFpsRanges;
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null || !ArraysKt.contains(iArr, 9) || (highSpeedVideoFpsRanges = streamConfigurationMap.getHighSpeedVideoFpsRanges()) == null || highSpeedVideoFpsRanges.length == 0) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(highSpeedVideoFpsRanges, "ranges");
        if (highSpeedVideoFpsRanges.length == 0) {
            throw new NoSuchElementException();
        }
        Integer num = (Integer) highSpeedVideoFpsRanges[0].getLower();
        IntIterator it = new IntRange(1, ArraysKt.getLastIndex(highSpeedVideoFpsRanges)).iterator();
        while (it.hasNext()) {
            Integer num2 = (Integer) highSpeedVideoFpsRanges[it.nextInt()].getLower();
            if (num.compareTo(num2) > 0) {
                num = num2;
            }
        }
        if (highSpeedVideoFpsRanges.length == 0) {
            throw new NoSuchElementException();
        }
        Integer num3 = (Integer) highSpeedVideoFpsRanges[0].getUpper();
        IntIterator it2 = new IntRange(1, ArraysKt.getLastIndex(highSpeedVideoFpsRanges)).iterator();
        while (it2.hasNext()) {
            Integer num4 = (Integer) highSpeedVideoFpsRanges[it2.nextInt()].getUpper();
            int i = f780047A047A;
            if (((f781047A047A047A + i) * i) % f783047A047A != f782047A047A) {
                f780047A047A = m2677047A047A047A();
                f782047A047A = m2677047A047A047A();
            }
            if (num3.compareTo(num4) < 0) {
                num3 = num4;
            }
        }
        Pair<Integer, Integer> pair = new Pair<>(num, num3);
        if (((m2677047A047A047A() + f781047A047A047A) * m2677047A047A047A()) % f783047A047A != f782047A047A) {
            f780047A047A = 35;
            f782047A047A = 32;
        }
        return pair;
    }

    /* JADX INFO: renamed from: Ѻ047A047AѺ047AѺѺ, reason: contains not printable characters */
    public static int m2676047A047A047A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѻ047AѺ047A047AѺѺ, reason: contains not printable characters */
    public static int m2677047A047A047A() {
        return 67;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super JsonArray> continuation) {
        String[] cameraIdList;
        Object systemService = this.f78404390439.getSystemService("camera");
        CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        if (cameraManager != null && (cameraIdList = cameraManager.getCameraIdList()) != null) {
            for (String str : cameraIdList) {
                if (((f780047A047A + m2676047A047A047A()) * f780047A047A) % f783047A047A != f782047A047A) {
                    f780047A047A = 86;
                    f782047A047A = m2677047A047A047A();
                }
                C0213 c0213 = new C0213(cameraManager, str, this);
                int i = f780047A047A;
                if ((i * (f781047A047A047A + i)) % f783047A047A != 0) {
                    f780047A047A = 79;
                    f782047A047A = m2677047A047A047A();
                }
                JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, c0213);
            }
        }
        return jsonArrayBuilder.build();
    }
}
