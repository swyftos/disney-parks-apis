package rrdmyaixwdidvtq;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/datacollection/core/CameraInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Landroid/hardware/camera2/params/StreamConfigurationMap;", "streamConfigMap", "Lkotlin/Pair;", "", "getMaxResolution", "(Landroid/hardware/camera2/params/StreamConfigurationMap;)Lkotlin/Pair;", "Landroid/hardware/camera2/CameraCharacteristics;", "characteristics", "getMinMaxFps", "(Landroid/hardware/camera2/CameraCharacteristics;Landroid/hardware/camera2/params/StreamConfigurationMap;)Lkotlin/Pair;", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n50#2,3:130\n53#2:135\n13579#3,2:133\n1#4:136\n*S KotlinDebug\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider\n*L\n32#1:130,3\n32#1:135\n34#1:133,2\n*E\n"})
public final class x extends wr0.d<JsonArray> {
    public static int i = 41;
    public static int j = 0;
    public static int k = 2;
    public static int l = 1;

    @NotNull
    private final Context h;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCameraInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider$provide$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,129:1\n1#2:130\n12774#3,2:131\n*S KotlinDebug\n*F\n+ 1 CameraInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/CameraInfoLogsProvider$provide$2$1$1\n*L\n72#1:131,2\n*E\n"})
    public static final class a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
        public final /* synthetic */ CameraManager l;
        public final /* synthetic */ String p;
        public final /* synthetic */ x q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CameraManager cameraManager, String str, x xVar) {
            super(1);
            this.l = cameraManager;
            this.p = str;
            this.q = xVar;
        }

        public static int f() {
            return 35;
        }

        public static int g() {
            return 1;
        }

        public static int h() {
            return 2;
        }

        public static int i() {
            return 0;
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
        public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) throws CameraAccessException {
            String str;
            StreamConfigurationMap streamConfigurationMap;
            String str2;
            Pair pairJ;
            int iIntValue;
            int iIntValue2;
            Pair pairK;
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
            CameraCharacteristics cameraCharacteristics = this.l.getCameraCharacteristics(this.p);
            Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "camManager.getCameraCharacteristics(camId)");
            String str3 = this.p;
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
                    pairJ = x.j(this.q, streamConfigurationMap);
                } else {
                    pairJ = null;
                }
                if (pairJ != null) {
                    iIntValue = ((Number) pairJ.getFirst()).intValue();
                } else {
                    iIntValue = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_width", Integer.valueOf(iIntValue));
                if (pairJ != null) {
                    iIntValue2 = ((Number) pairJ.getSecond()).intValue();
                } else {
                    iIntValue2 = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_height", Integer.valueOf(iIntValue2));
                if (streamConfigurationMap != null) {
                    x xVar = this.q;
                    int iF = f();
                    int iG = (iF * (g() + iF)) % h();
                    pairK = x.k(xVar, cameraCharacteristics, streamConfigurationMap);
                } else {
                    pairK = null;
                }
                if (pairK != null) {
                    num = (Integer) pairK.getFirst();
                } else {
                    num = null;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "min_frame_rate", num);
                if (pairK != null) {
                    num2 = (Integer) pairK.getSecond();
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
                    str2 = range.getLower() + MyPlansAnalytics.COMMA_SEPARATOR + range.getUpper();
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
                int iF2 = f();
                int iG2 = (iF2 * (g() + iF2)) % h();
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
            int iF3 = ((f() + g()) * f()) % h();
            i();
            if (num7 != null) {
                if (num7.intValue() == 1) {
                    str = MyPlansAnalytics.ACTION_BACK;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "lens_facing", str);
                streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                str2 = null;
                if (streamConfigurationMap != null) {
                    pairJ = x.j(this.q, streamConfigurationMap);
                } else {
                    pairJ = null;
                }
                if (pairJ != null) {
                    iIntValue = ((Number) pairJ.getFirst()).intValue();
                } else {
                    iIntValue = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_width", Integer.valueOf(iIntValue));
                if (pairJ != null) {
                    iIntValue2 = ((Number) pairJ.getSecond()).intValue();
                } else {
                    iIntValue2 = 0;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_height", Integer.valueOf(iIntValue2));
                if (streamConfigurationMap != null) {
                    x xVar2 = this.q;
                    int iF4 = f();
                    int iG3 = (iF4 * (g() + iF4)) % h();
                    pairK = x.k(xVar2, cameraCharacteristics, streamConfigurationMap);
                } else {
                    pairK = null;
                }
                if (pairK != null) {
                    num = (Integer) pairK.getFirst();
                } else {
                    num = null;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "min_frame_rate", num);
                if (pairK != null) {
                    num2 = (Integer) pairK.getSecond();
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
                    str2 = range.getLower() + MyPlansAnalytics.COMMA_SEPARATOR + range.getUpper();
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
                int iF5 = f();
                int iG4 = (iF5 * (g() + iF5)) % h();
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
            int iF6 = ((f() + g()) * f()) % h();
            i();
            str = "Unspecified";
            JsonElementBuildersKt.put(jsonObjectBuilder, "lens_facing", str);
            streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            str2 = null;
            if (streamConfigurationMap != null) {
                pairJ = x.j(this.q, streamConfigurationMap);
            } else {
                pairJ = null;
            }
            if (pairJ != null) {
                iIntValue = ((Number) pairJ.getFirst()).intValue();
            } else {
                iIntValue = 0;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_width", Integer.valueOf(iIntValue));
            if (pairJ != null) {
                iIntValue2 = ((Number) pairJ.getSecond()).intValue();
            } else {
                iIntValue2 = 0;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "max_resolution_height", Integer.valueOf(iIntValue2));
            if (streamConfigurationMap != null) {
                x xVar3 = this.q;
                int iF7 = f();
                int iG5 = (iF7 * (g() + iF7)) % h();
                pairK = x.k(xVar3, cameraCharacteristics, streamConfigurationMap);
            } else {
                pairK = null;
            }
            if (pairK != null) {
                num = (Integer) pairK.getFirst();
            } else {
                num = null;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "min_frame_rate", num);
            if (pairK != null) {
                num2 = (Integer) pairK.getSecond();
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
                str2 = range.getLower() + MyPlansAnalytics.COMMA_SEPARATOR + range.getUpper();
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
            int iF8 = f();
            int iG6 = (iF8 * (g() + iF8)) % h();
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

        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws CameraAccessException {
            a((JsonObjectBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(@NotNull Context context) {
        super(rrdmyaixwdidvtq.a.C0035a.a.l(), new k(context, 21, null, null, 12, null));
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
    }

    private final Pair<Integer, Integer> i(StreamConfigurationMap streamConfigurationMap) {
        int i2 = i;
        if (((l + i2) * i2) % k != j) {
            i = 99;
            j = 73;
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
        int i3 = i;
        if ((i3 * (l + i3)) % k != 0) {
            i = 23;
            j = 2;
        }
        return pair;
    }

    public static final /* synthetic */ Pair j(x xVar, StreamConfigurationMap streamConfigurationMap) {
        int i2 = i;
        if (((l + i2) * i2) % k != j) {
            i = n();
            int iN = n();
            j = iN;
            int i3 = i;
            if (((l + i3) * i3) % k != iN) {
                i = n();
                j = n();
            }
        }
        return xVar.i(streamConfigurationMap);
    }

    public static final /* synthetic */ Pair k(x xVar, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap) {
        int i2 = i;
        if (((l + i2) * i2) % k != j) {
            i = n();
            j = n();
        }
        Pair<Integer, Integer> pairL = xVar.l(cameraCharacteristics, streamConfigurationMap);
        int i3 = i;
        if ((i3 * (l + i3)) % k != 0) {
            i = n();
            j = 52;
        }
        return pairL;
    }

    private final Pair<Integer, Integer> l(CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap) {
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
            int i2 = i;
            if (((l + i2) * i2) % k != j) {
                i = n();
                j = n();
            }
            if (num3.compareTo(num4) < 0) {
                num3 = num4;
            }
        }
        Pair<Integer, Integer> pair = new Pair<>(num, num3);
        if (((n() + l) * n()) % k != j) {
            i = 35;
            j = 32;
        }
        return pair;
    }

    public static int m() {
        return 1;
    }

    public static int n() {
        return 67;
    }

    @Override // wr0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
        String[] cameraIdList;
        Object systemService = this.h.getSystemService("camera");
        CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        if (cameraManager != null && (cameraIdList = cameraManager.getCameraIdList()) != null) {
            for (String str : cameraIdList) {
                if (((i + m()) * i) % k != j) {
                    i = 86;
                    j = n();
                }
                a aVar = new a(cameraManager, str, this);
                int i2 = i;
                if ((i2 * (l + i2)) % k != 0) {
                    i = 79;
                    j = n();
                }
                JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, aVar);
            }
        }
        return jsonArrayBuilder.build();
    }
}
