package expo.modules.device;

import android.app.ActivityManager;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.FeatureInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.tracing.Trace;
import androidx.window.layout.ActivityCompatHelperApi30$;
import com.facebook.device.yearclass.YearClass;
import expo.modules.core.utilities.EmulatorUtilities;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lexpo/modules/device/DeviceModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "deviceYearClass", "", "getDeviceYearClass", "()I", "systemName", "", "getSystemName", "()Ljava/lang/String;", "DeviceType", "Companion", "expo-device_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceModule.kt\nexpo/modules/device/DeviceModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 6 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 7 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n+ 8 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 9 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n61#2:208\n14#3:209\n25#3:210\n27#4,3:211\n31#4:442\n233#5:214\n234#5,2:241\n233#5:243\n234#5,2:270\n233#5:272\n234#5,2:299\n233#5:301\n234#5,2:328\n233#5:330\n234#5,2:357\n233#5:359\n234#5,2:386\n243#5,8:388\n251#5,2:440\n13#6,6:215\n19#6,19:222\n13#6,6:244\n19#6,19:251\n13#6,6:273\n19#6,19:280\n13#6,6:302\n19#6,19:309\n13#6,6:331\n19#6,19:338\n13#6,6:360\n19#6,19:367\n13#6,6:414\n19#6,19:421\n11#7:221\n11#7:250\n11#7:279\n11#7:308\n11#7:337\n11#7:366\n11#7:420\n171#8,7:396\n168#8:403\n158#8,8:406\n143#9,2:404\n1#10:443\n*S KotlinDebug\n*F\n+ 1 DeviceModule.kt\nexpo/modules/device/DeviceModule\n*L\n34#1:208\n34#1:209\n34#1:210\n34#1:211,3\n34#1:442\n69#1:214\n69#1:241,2\n73#1:243\n73#1:270,2\n77#1:272\n77#1:299,2\n82#1:301\n82#1:328,2\n100#1:330\n100#1:357,2\n113#1:359\n113#1:386,2\n118#1:388,8\n118#1:440,2\n69#1:215,6\n69#1:222,19\n73#1:244,6\n73#1:251,19\n77#1:273,6\n77#1:280,19\n82#1:302,6\n82#1:309,19\n100#1:331,6\n100#1:338,19\n113#1:360,6\n113#1:367,19\n118#1:414,6\n118#1:421,19\n69#1:221\n73#1:250\n77#1:279\n82#1:308\n100#1:337\n113#1:366\n118#1:420\n118#1:396,7\n118#1:403\n118#1:406,8\n118#1:404,2\n*E\n"})
public final class DeviceModule extends Module {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lexpo/modules/device/DeviceModule$DeviceType;", "", "JSValue", "", "<init>", "(Ljava/lang/String;II)V", "getJSValue", "()I", "UNKNOWN", "PHONE", "TABLET", "DESKTOP", "TV", "expo-device_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum DeviceType {
        UNKNOWN(0),
        PHONE(1),
        TABLET(2),
        DESKTOP(3),
        TV(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int JSValue;

        @NotNull
        public static EnumEntries<DeviceType> getEntries() {
            return $ENTRIES;
        }

        DeviceType(int i) {
            this.JSValue = i;
        }

        public final int getJSValue() {
            return this.JSValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.ReactContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.ReactContextLost();
    }

    @Override // expo.modules.kotlin.modules.Module
    @NotNull
    public ModuleDefinitionData definition() {
        AsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionComponent stringAsyncFunctionComponent2;
        AsyncFunctionComponent stringAsyncFunctionComponent3;
        AsyncFunctionComponent stringAsyncFunctionComponent4;
        AsyncFunctionComponent stringAsyncFunctionComponent5;
        AsyncFunctionComponent stringAsyncFunctionComponent6;
        AsyncFunctionComponent stringAsyncFunctionComponent7;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent;
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            final ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoDevice");
            moduleDefinitionBuilder.Constants(new Function0() { // from class: expo.modules.device.DeviceModule$definition$1$1
                /* JADX WARN: Code duplicated, block: B:10:0x0098  */
                @Override // kotlin.jvm.functions.Function0
                public final Map invoke() {
                    DeviceModule.Companion companion = DeviceModule.INSTANCE;
                    Pair pair = TuplesKt.to("isDevice", Boolean.valueOf(!companion.isRunningOnEmulator()));
                    Pair pair2 = TuplesKt.to("brand", Build.BRAND);
                    Pair pair3 = TuplesKt.to("manufacturer", Build.MANUFACTURER);
                    Pair pair4 = TuplesKt.to("modelName", Build.MODEL);
                    Pair pair5 = TuplesKt.to("designName", Build.DEVICE);
                    Pair pair6 = TuplesKt.to("productName", Build.PRODUCT);
                    Pair pair7 = TuplesKt.to("deviceYearClass", Integer.valueOf(this.this$0.getDeviceYearClass()));
                    DeviceModule deviceModule = this.this$0;
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    Object systemService = deviceModule.getContext().getSystemService("activity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    Pair pair8 = TuplesKt.to("totalMemory", Long.valueOf(memoryInfo.totalMem));
                    Pair pair9 = TuplesKt.to("deviceType", Integer.valueOf(companion.getDeviceType(this.this$0.getContext()).getJSValue()));
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr == null) {
                        strArr = null;
                    } else {
                        if (strArr.length == 0) {
                            strArr = null;
                        }
                    }
                    Pair pair10 = TuplesKt.to("supportedCpuArchitectures", strArr);
                    Pair pair11 = TuplesKt.to("osName", this.this$0.getSystemName());
                    Pair pair12 = TuplesKt.to("osVersion", Build.VERSION.RELEASE);
                    Pair pair13 = TuplesKt.to("osBuildId", Build.DISPLAY);
                    Pair pair14 = TuplesKt.to("osInternalBuildId", Build.ID);
                    Pair pair15 = TuplesKt.to("osBuildFingerprint", Build.FINGERPRINT);
                    int i = Build.VERSION.SDK_INT;
                    return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, TuplesKt.to("platformApiLevel", Integer.valueOf(i)), TuplesKt.to("deviceName", i <= 31 ? Settings.Secure.getString(this.this$0.getContext().getContentResolver(), "bluetooth_name") : Settings.Global.getString(this.this$0.getContext().getContentResolver(), "device_name"))});
                }
            });
            AnyType[] anyTypeArr = new AnyType[0];
            Function1<Object[], Integer> function1 = new Function1<Object[], Integer>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$1
                @Override // kotlin.jvm.functions.Function1
                public final Integer invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Integer.valueOf(DeviceModule.INSTANCE.getDeviceType(this.this$0.getContext()).getJSValue());
                }
            };
            Class cls = Integer.TYPE;
            if (Intrinsics.areEqual(Integer.class, cls)) {
                stringAsyncFunctionComponent = new IntAsyncFunctionComponent("getDeviceTypeAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Integer.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("getDeviceTypeAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Integer.class, Double.TYPE)) {
                stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("getDeviceTypeAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Integer.class, Float.TYPE)) {
                stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("getDeviceTypeAsync", anyTypeArr, function1);
            } else {
                stringAsyncFunctionComponent = Intrinsics.areEqual(Integer.class, String.class) ? new StringAsyncFunctionComponent("getDeviceTypeAsync", anyTypeArr, function1) : new UntypedAsyncFunctionComponent("getDeviceTypeAsync", anyTypeArr, function1);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getDeviceTypeAsync", stringAsyncFunctionComponent);
            AnyType[] anyTypeArr2 = new AnyType[0];
            Function1<Object[], Double> function2 = new Function1<Object[], Double>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$2
                @Override // kotlin.jvm.functions.Function1
                public final Double invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Double.valueOf(SystemClock.uptimeMillis());
                }
            };
            if (Intrinsics.areEqual(Double.class, cls)) {
                stringAsyncFunctionComponent2 = new IntAsyncFunctionComponent("getUptimeAsync", anyTypeArr2, function2);
            } else if (Intrinsics.areEqual(Double.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("getUptimeAsync", anyTypeArr2, function2);
            } else if (Intrinsics.areEqual(Double.class, Double.TYPE)) {
                stringAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("getUptimeAsync", anyTypeArr2, function2);
            } else if (Intrinsics.areEqual(Double.class, Float.TYPE)) {
                stringAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("getUptimeAsync", anyTypeArr2, function2);
            } else {
                stringAsyncFunctionComponent2 = Intrinsics.areEqual(Double.class, String.class) ? new StringAsyncFunctionComponent("getUptimeAsync", anyTypeArr2, function2) : new UntypedAsyncFunctionComponent("getUptimeAsync", anyTypeArr2, function2);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getUptimeAsync", stringAsyncFunctionComponent2);
            AnyType[] anyTypeArr3 = new AnyType[0];
            Function1<Object[], Double> function3 = new Function1<Object[], Double>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$3
                @Override // kotlin.jvm.functions.Function1
                public final Double invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    long jMaxMemory = Runtime.getRuntime().maxMemory();
                    return Double.valueOf(jMaxMemory != LongCompanionObject.MAX_VALUE ? jMaxMemory : -1.0d);
                }
            };
            if (Intrinsics.areEqual(Double.class, cls)) {
                stringAsyncFunctionComponent3 = new IntAsyncFunctionComponent("getMaxMemoryAsync", anyTypeArr3, function3);
            } else if (Intrinsics.areEqual(Double.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent3 = new BoolAsyncFunctionComponent("getMaxMemoryAsync", anyTypeArr3, function3);
            } else if (Intrinsics.areEqual(Double.class, Double.TYPE)) {
                stringAsyncFunctionComponent3 = new DoubleAsyncFunctionComponent("getMaxMemoryAsync", anyTypeArr3, function3);
            } else if (Intrinsics.areEqual(Double.class, Float.TYPE)) {
                stringAsyncFunctionComponent3 = new FloatAsyncFunctionComponent("getMaxMemoryAsync", anyTypeArr3, function3);
            } else {
                stringAsyncFunctionComponent3 = Intrinsics.areEqual(Double.class, String.class) ? new StringAsyncFunctionComponent("getMaxMemoryAsync", anyTypeArr3, function3) : new UntypedAsyncFunctionComponent("getMaxMemoryAsync", anyTypeArr3, function3);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getMaxMemoryAsync", stringAsyncFunctionComponent3);
            AnyType[] anyTypeArr4 = new AnyType[0];
            Function1<Object[], Boolean> function4 = new Function1<Object[], Boolean>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$4
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    boolean zIsRunningOnEmulator = DeviceModule.INSTANCE.isRunningOnEmulator();
                    String str = Build.TAGS;
                    boolean z = false;
                    if ((!zIsRunningOnEmulator && str != null && StringsKt.contains$default(str, "test-keys", false, 2, (Object) null)) || new File("/system/app/Superuser.apk").exists() || (!zIsRunningOnEmulator && new File("/system/xbin/su").exists())) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            };
            if (Intrinsics.areEqual(Boolean.class, cls)) {
                stringAsyncFunctionComponent4 = new IntAsyncFunctionComponent("isRootedExperimentalAsync", anyTypeArr4, function4);
            } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent4 = new BoolAsyncFunctionComponent("isRootedExperimentalAsync", anyTypeArr4, function4);
            } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                stringAsyncFunctionComponent4 = new DoubleAsyncFunctionComponent("isRootedExperimentalAsync", anyTypeArr4, function4);
            } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                stringAsyncFunctionComponent4 = new FloatAsyncFunctionComponent("isRootedExperimentalAsync", anyTypeArr4, function4);
            } else {
                stringAsyncFunctionComponent4 = Intrinsics.areEqual(Boolean.class, String.class) ? new StringAsyncFunctionComponent("isRootedExperimentalAsync", anyTypeArr4, function4) : new UntypedAsyncFunctionComponent("isRootedExperimentalAsync", anyTypeArr4, function4);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("isRootedExperimentalAsync", stringAsyncFunctionComponent4);
            AnyType[] anyTypeArr5 = new AnyType[0];
            Function1<Object[], Boolean> function5 = new Function1<Object[], Boolean>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$5
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(this.this$0.getContext().getApplicationContext().getPackageManager().canRequestPackageInstalls());
                }
            };
            if (Intrinsics.areEqual(Boolean.class, cls)) {
                stringAsyncFunctionComponent5 = new IntAsyncFunctionComponent("isSideLoadingEnabledAsync", anyTypeArr5, function5);
            } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent5 = new BoolAsyncFunctionComponent("isSideLoadingEnabledAsync", anyTypeArr5, function5);
            } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                stringAsyncFunctionComponent5 = new DoubleAsyncFunctionComponent("isSideLoadingEnabledAsync", anyTypeArr5, function5);
            } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                stringAsyncFunctionComponent5 = new FloatAsyncFunctionComponent("isSideLoadingEnabledAsync", anyTypeArr5, function5);
            } else {
                stringAsyncFunctionComponent5 = Intrinsics.areEqual(Boolean.class, String.class) ? new StringAsyncFunctionComponent("isSideLoadingEnabledAsync", anyTypeArr5, function5) : new UntypedAsyncFunctionComponent("isSideLoadingEnabledAsync", anyTypeArr5, function5);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("isSideLoadingEnabledAsync", stringAsyncFunctionComponent5);
            AnyType[] anyTypeArr6 = new AnyType[0];
            Function1<Object[], List<? extends String>> function6 = new Function1<Object[], List<? extends String>>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$6
                @Override // kotlin.jvm.functions.Function1
                public final List<? extends String> invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    FeatureInfo[] systemAvailableFeatures = this.this$0.getContext().getApplicationContext().getPackageManager().getSystemAvailableFeatures();
                    Intrinsics.checkNotNullExpressionValue(systemAvailableFeatures, "getSystemAvailableFeatures(...)");
                    List listFilterNotNull = ArraysKt.filterNotNull(systemAvailableFeatures);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
                    Iterator it2 = listFilterNotNull.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((FeatureInfo) it2.next()).name);
                    }
                    return arrayList;
                }
            };
            if (Intrinsics.areEqual(List.class, cls)) {
                stringAsyncFunctionComponent6 = new IntAsyncFunctionComponent("getPlatformFeaturesAsync", anyTypeArr6, function6);
            } else if (Intrinsics.areEqual(List.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent6 = new BoolAsyncFunctionComponent("getPlatformFeaturesAsync", anyTypeArr6, function6);
            } else if (Intrinsics.areEqual(List.class, Double.TYPE)) {
                stringAsyncFunctionComponent6 = new DoubleAsyncFunctionComponent("getPlatformFeaturesAsync", anyTypeArr6, function6);
            } else if (Intrinsics.areEqual(List.class, Float.TYPE)) {
                stringAsyncFunctionComponent6 = new FloatAsyncFunctionComponent("getPlatformFeaturesAsync", anyTypeArr6, function6);
            } else {
                stringAsyncFunctionComponent6 = Intrinsics.areEqual(List.class, String.class) ? new StringAsyncFunctionComponent("getPlatformFeaturesAsync", anyTypeArr6, function6) : new UntypedAsyncFunctionComponent("getPlatformFeaturesAsync", anyTypeArr6, function6);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getPlatformFeaturesAsync", stringAsyncFunctionComponent6);
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("hasPlatformFeatureAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$7
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        this.this$0.getContext().getApplicationContext().getPackageManager().hasSystemFeature((String) promise);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters = moduleDefinitionBuilder.getConverters();
                AnyType anyType = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), Boolean.FALSE));
                if (anyType == null) {
                    anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters);
                }
                AnyType[] anyTypeArr7 = {anyType};
                Function1<Object[], Boolean> function7 = new Function1<Object[], Boolean>() { // from class: expo.modules.device.DeviceModule$definition$lambda$8$$inlined$AsyncFunction$9
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return Boolean.valueOf(this.this$0.getContext().getApplicationContext().getPackageManager().hasSystemFeature((String) objArr[0]));
                    }
                };
                if (Intrinsics.areEqual(Boolean.class, cls)) {
                    stringAsyncFunctionComponent7 = new IntAsyncFunctionComponent("hasPlatformFeatureAsync", anyTypeArr7, function7);
                } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent7 = new BoolAsyncFunctionComponent("hasPlatformFeatureAsync", anyTypeArr7, function7);
                } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                    stringAsyncFunctionComponent7 = new DoubleAsyncFunctionComponent("hasPlatformFeatureAsync", anyTypeArr7, function7);
                } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                    stringAsyncFunctionComponent7 = new FloatAsyncFunctionComponent("hasPlatformFeatureAsync", anyTypeArr7, function7);
                } else {
                    stringAsyncFunctionComponent7 = Intrinsics.areEqual(Boolean.class, String.class) ? new StringAsyncFunctionComponent("hasPlatformFeatureAsync", anyTypeArr7, function7) : new UntypedAsyncFunctionComponent("hasPlatformFeatureAsync", anyTypeArr7, function7);
                }
                asyncFunctionWithPromiseComponent = stringAsyncFunctionComponent7;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("hasPlatformFeatureAsync", asyncFunctionWithPromiseComponent);
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDeviceYearClass() {
        return YearClass.get(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSystemName() {
        String str = Build.VERSION.BASE_OS;
        Intrinsics.checkNotNull(str);
        if (str.length() <= 0) {
            str = null;
        }
        return str == null ? "Android" : str;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006¨\u0006\r"}, d2 = {"Lexpo/modules/device/DeviceModule$Companion;", "", "<init>", "()V", "isRunningOnEmulator", "", "()Z", "getDeviceType", "Lexpo/modules/device/DeviceModule$DeviceType;", "context", "Landroid/content/Context;", "getDeviceTypeFromResourceConfiguration", "getDeviceTypeFromPhysicalSize", "expo-device_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isRunningOnEmulator() {
            return EmulatorUtilities.INSTANCE.isRunningOnEmulator();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DeviceType getDeviceType(Context context) {
            if (context.getApplicationContext().getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
                return DeviceType.TV;
            }
            UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
            if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
                return DeviceType.TV;
            }
            DeviceType deviceTypeFromResourceConfiguration = getDeviceTypeFromResourceConfiguration(context);
            return deviceTypeFromResourceConfiguration != DeviceType.UNKNOWN ? deviceTypeFromResourceConfiguration : getDeviceTypeFromPhysicalSize(context);
        }

        private final DeviceType getDeviceTypeFromResourceConfiguration(Context context) {
            int i = context.getResources().getConfiguration().smallestScreenWidthDp;
            if (i == 0) {
                return DeviceType.UNKNOWN;
            }
            if (i >= 600) {
                return DeviceType.TABLET;
            }
            return DeviceType.PHONE;
        }

        private final DeviceType getDeviceTypeFromPhysicalSize(Context context) {
            double dWidth;
            double dHeight;
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return DeviceType.UNKNOWN;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                Rect rectM = ActivityCompatHelperApi30$.ExternalSyntheticApiModelOutline1.m(ActivityCompatHelperApi30$.ExternalSyntheticApiModelOutline2.m(windowManager));
                Intrinsics.checkNotNullExpressionValue(rectM, "getBounds(...)");
                double d = context.getResources().getConfiguration().densityDpi;
                dWidth = ((double) rectM.width()) / d;
                dHeight = ((double) rectM.height()) / d;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                dWidth = ((double) displayMetrics.widthPixels) / ((double) displayMetrics.xdpi);
                dHeight = ((double) displayMetrics.heightPixels) / ((double) displayMetrics.ydpi);
            }
            double dSqrt = Math.sqrt(Math.pow(dWidth, 2.0d) + Math.pow(dHeight, 2.0d));
            if (3.0d <= dSqrt && dSqrt <= 6.9d) {
                return DeviceType.PHONE;
            }
            if (dSqrt > 6.9d && dSqrt <= 18.0d) {
                return DeviceType.TABLET;
            }
            return DeviceType.UNKNOWN;
        }
    }
}
