package expo.modules.brightness;

import android.app.Activity;
import android.provider.Settings;
import android.view.WindowManager;
import androidx.tracing.Trace;
import expo.modules.core.errors.InvalidArgumentException;
import expo.modules.interfaces.permissions.Permissions;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.Queues;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.TypeConverterProvider;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lexpo/modules/brightness/BrightnessModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "currentActivity", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "getSystemBrightness", "", "brightnessModeNativeToJS", "", "nativeValue", "brightnessModeJSToNative", "jsValue", "expo-brightness_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrightnessModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightnessModule.kt\nexpo/modules/brightness/BrightnessModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 6 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 7 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n+ 8 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 9 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n*L\n1#1,146:1\n61#2:147\n14#3:148\n25#3:149\n27#4,3:150\n31#4:572\n243#5,8:153\n251#5,2:205\n243#5,8:207\n251#5,2:260\n243#5,8:262\n251#5,2:315\n233#5:317\n234#5,2:344\n233#5:346\n234#5,2:373\n243#5,8:375\n251#5,2:428\n233#5:430\n234#5,2:457\n233#5:459\n234#5,2:486\n233#5:488\n234#5,2:515\n243#5,8:517\n251#5,2:570\n171#6,7:161\n168#6:168\n158#6,8:171\n171#6,7:215\n168#6:222\n158#6,8:225\n176#6:233\n171#6,7:270\n168#6:277\n158#6,8:280\n176#6:288\n171#6,7:383\n168#6:390\n158#6,8:393\n176#6:401\n171#6,7:525\n168#6:532\n158#6,8:535\n176#6:543\n143#7,2:169\n143#7,2:223\n143#7,2:278\n143#7,2:391\n143#7,2:533\n13#8,6:179\n19#8,19:186\n13#8,6:234\n19#8,19:241\n13#8,6:289\n19#8,19:296\n13#8,6:318\n19#8,19:325\n13#8,6:347\n19#8,19:354\n13#8,6:402\n19#8,19:409\n13#8,6:431\n19#8,19:438\n13#8,6:460\n19#8,19:467\n13#8,6:489\n19#8,19:496\n13#8,6:544\n19#8,19:551\n11#9:185\n11#9:240\n11#9:295\n11#9:324\n11#9:353\n11#9:408\n11#9:437\n11#9:466\n11#9:495\n11#9:550\n*S KotlinDebug\n*F\n+ 1 BrightnessModule.kt\nexpo/modules/brightness/BrightnessModule\n*L\n20#1:147\n20#1:148\n20#1:149\n20#1:150,3\n20#1:572\n26#1:153,8\n26#1:205,2\n30#1:207,8\n30#1:260,2\n34#1:262,8\n34#1:315,2\n40#1:317\n40#1:344,2\n52#1:346\n52#1:373,2\n56#1:375,8\n56#1:428,2\n75#1:430\n75#1:457,2\n81#1:459\n81#1:486,2\n86#1:488\n86#1:515,2\n94#1:517,8\n94#1:570,2\n26#1:161,7\n26#1:168\n26#1:171,8\n30#1:215,7\n30#1:222\n30#1:225,8\n30#1:233\n34#1:270,7\n34#1:277\n34#1:280,8\n34#1:288\n56#1:383,7\n56#1:390\n56#1:393,8\n56#1:401\n94#1:525,7\n94#1:532\n94#1:535,8\n94#1:543\n26#1:169,2\n30#1:223,2\n34#1:278,2\n56#1:391,2\n94#1:533,2\n26#1:179,6\n26#1:186,19\n30#1:234,6\n30#1:241,19\n34#1:289,6\n34#1:296,19\n40#1:318,6\n40#1:325,19\n52#1:347,6\n52#1:354,19\n56#1:402,6\n56#1:409,19\n75#1:431,6\n75#1:438,19\n81#1:460,6\n81#1:467,19\n86#1:489,6\n86#1:496,19\n94#1:544,6\n94#1:551,19\n26#1:185\n30#1:240\n34#1:295\n40#1:324\n52#1:353\n56#1:408\n75#1:437\n81#1:466\n86#1:495\n94#1:550\n*E\n"})
public final class BrightnessModule extends Module {
    /* JADX INFO: Access modifiers changed from: private */
    public final int brightnessModeNativeToJS(int nativeValue) {
        if (nativeValue != 0) {
            return nativeValue != 1 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity getCurrentActivity() {
        return getAppContext().getThrowingActivity();
    }

    @Override // expo.modules.kotlin.modules.Module
    @NotNull
    public ModuleDefinitionData definition() {
        AsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent;
        AsyncFunctionComponent stringAsyncFunctionComponent2;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent2;
        AsyncFunctionComponent stringAsyncFunctionComponent3;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent3;
        AsyncFunctionComponent stringAsyncFunctionComponent4;
        AsyncFunctionComponent stringAsyncFunctionComponent5;
        AsyncFunctionComponent stringAsyncFunctionComponent6;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent4;
        AsyncFunctionComponent stringAsyncFunctionComponent7;
        AsyncFunctionComponent stringAsyncFunctionComponent8;
        AsyncFunctionComponent stringAsyncFunctionComponent9;
        AsyncFunctionComponent stringAsyncFunctionComponent10;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent5;
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoBrightness");
            moduleDefinitionBuilder.Events(BrightnessModuleKt.brightnessChangeEvent);
            if (Intrinsics.areEqual(Promise.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("requestPermissionsAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        Permissions.askForPermissionsWithPermissionsManager(this.this$0.getAppContext().getPermissions(), promise, "android.permission.WRITE_SETTINGS");
                    }
                });
            } else {
                TypeConverterProvider converters = moduleDefinitionBuilder.getConverters();
                AnyType anyType = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Promise.class), Boolean.FALSE));
                if (anyType == null) {
                    anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Promise.class), false, new Function0<KType>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Promise.class);
                        }
                    }), converters);
                }
                AnyType[] anyTypeArr = {anyType};
                Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        Permissions.askForPermissionsWithPermissionsManager(this.this$0.getAppContext().getPermissions(), (Promise) objArr[0], "android.permission.WRITE_SETTINGS");
                        return Unit.INSTANCE;
                    }
                };
                if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    stringAsyncFunctionComponent = new IntAsyncFunctionComponent("requestPermissionsAsync", anyTypeArr, function1);
                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("requestPermissionsAsync", anyTypeArr, function1);
                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                    stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("requestPermissionsAsync", anyTypeArr, function1);
                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                    stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("requestPermissionsAsync", anyTypeArr, function1);
                } else {
                    stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("requestPermissionsAsync", anyTypeArr, function1) : new UntypedAsyncFunctionComponent("requestPermissionsAsync", anyTypeArr, function1);
                }
                asyncFunctionWithPromiseComponent = stringAsyncFunctionComponent;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("requestPermissionsAsync", asyncFunctionWithPromiseComponent);
            if (Intrinsics.areEqual(Promise.class, Promise.class)) {
                asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent("getPermissionsAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        Permissions.getPermissionsWithPermissionsManager(this.this$0.getAppContext().getPermissions(), promise, "android.permission.WRITE_SETTINGS");
                    }
                });
            } else {
                TypeConverterProvider converters2 = moduleDefinitionBuilder.getConverters();
                AnyType anyType2 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Promise.class), Boolean.FALSE));
                if (anyType2 == null) {
                    anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Promise.class), false, new Function0<KType>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$5
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Promise.class);
                        }
                    }), converters2);
                }
                AnyType[] anyTypeArr2 = {anyType2};
                Function1<Object[], Unit> function2 = new Function1<Object[], Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$6
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        Permissions.getPermissionsWithPermissionsManager(this.this$0.getAppContext().getPermissions(), (Promise) objArr[0], "android.permission.WRITE_SETTINGS");
                        return Unit.INSTANCE;
                    }
                };
                if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    stringAsyncFunctionComponent2 = new IntAsyncFunctionComponent("getPermissionsAsync", anyTypeArr2, function2);
                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("getPermissionsAsync", anyTypeArr2, function2);
                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                    stringAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("getPermissionsAsync", anyTypeArr2, function2);
                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                    stringAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("getPermissionsAsync", anyTypeArr2, function2);
                } else {
                    stringAsyncFunctionComponent2 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("getPermissionsAsync", anyTypeArr2, function2) : new UntypedAsyncFunctionComponent("getPermissionsAsync", anyTypeArr2, function2);
                }
                asyncFunctionWithPromiseComponent2 = stringAsyncFunctionComponent2;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getPermissionsAsync", asyncFunctionWithPromiseComponent2);
            if (Intrinsics.areEqual(Float.class, Promise.class)) {
                asyncFunctionWithPromiseComponent3 = new AsyncFunctionWithPromiseComponent("setBrightnessAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$7
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        float fFloatValue = ((Float) promise).floatValue();
                        WindowManager.LayoutParams attributes = this.this$0.getCurrentActivity().getWindow().getAttributes();
                        attributes.screenBrightness = fFloatValue;
                        this.this$0.getCurrentActivity().getWindow().setAttributes(attributes);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters3 = moduleDefinitionBuilder.getConverters();
                AnyType anyType3 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Float.class), Boolean.FALSE));
                if (anyType3 == null) {
                    anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Float.class), false, new Function0<KType>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Float.TYPE);
                        }
                    }), converters3);
                }
                AnyType[] anyTypeArr3 = {anyType3};
                Function1<Object[], Unit> function3 = new Function1<Object[], Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$9
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        float fFloatValue = ((Number) objArr[0]).floatValue();
                        WindowManager.LayoutParams attributes = this.this$0.getCurrentActivity().getWindow().getAttributes();
                        attributes.screenBrightness = fFloatValue;
                        this.this$0.getCurrentActivity().getWindow().setAttributes(attributes);
                        return Unit.INSTANCE;
                    }
                };
                if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    stringAsyncFunctionComponent3 = new IntAsyncFunctionComponent("setBrightnessAsync", anyTypeArr3, function3);
                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent3 = new BoolAsyncFunctionComponent("setBrightnessAsync", anyTypeArr3, function3);
                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                    stringAsyncFunctionComponent3 = new DoubleAsyncFunctionComponent("setBrightnessAsync", anyTypeArr3, function3);
                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                    stringAsyncFunctionComponent3 = new FloatAsyncFunctionComponent("setBrightnessAsync", anyTypeArr3, function3);
                } else {
                    stringAsyncFunctionComponent3 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("setBrightnessAsync", anyTypeArr3, function3) : new UntypedAsyncFunctionComponent("setBrightnessAsync", anyTypeArr3, function3);
                }
                asyncFunctionWithPromiseComponent3 = stringAsyncFunctionComponent3;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("setBrightnessAsync", asyncFunctionWithPromiseComponent3);
            Queues queues = Queues.MAIN;
            asyncFunctionWithPromiseComponent3.runOnQueue(queues);
            AnyType[] anyTypeArr4 = new AnyType[0];
            Function1<Object[], Float> function4 = new Function1<Object[], Float>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$10
                @Override // kotlin.jvm.functions.Function1
                public final Float invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    float systemBrightness = this.this$0.getCurrentActivity().getWindow().getAttributes().screenBrightness;
                    if (systemBrightness == -1.0f) {
                        systemBrightness = this.this$0.getSystemBrightness();
                    }
                    return Float.valueOf(systemBrightness);
                }
            };
            Class cls = Integer.TYPE;
            if (Intrinsics.areEqual(Float.class, cls)) {
                stringAsyncFunctionComponent4 = new IntAsyncFunctionComponent("getBrightnessAsync", anyTypeArr4, function4);
            } else if (Intrinsics.areEqual(Float.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent4 = new BoolAsyncFunctionComponent("getBrightnessAsync", anyTypeArr4, function4);
            } else if (Intrinsics.areEqual(Float.class, Double.TYPE)) {
                stringAsyncFunctionComponent4 = new DoubleAsyncFunctionComponent("getBrightnessAsync", anyTypeArr4, function4);
            } else if (Intrinsics.areEqual(Float.class, Float.TYPE)) {
                stringAsyncFunctionComponent4 = new FloatAsyncFunctionComponent("getBrightnessAsync", anyTypeArr4, function4);
            } else {
                stringAsyncFunctionComponent4 = Intrinsics.areEqual(Float.class, String.class) ? new StringAsyncFunctionComponent("getBrightnessAsync", anyTypeArr4, function4) : new UntypedAsyncFunctionComponent("getBrightnessAsync", anyTypeArr4, function4);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getBrightnessAsync", stringAsyncFunctionComponent4);
            stringAsyncFunctionComponent4.runOnQueue(queues);
            AnyType[] anyTypeArr5 = new AnyType[0];
            Function1<Object[], Float> function5 = new Function1<Object[], Float>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$11
                @Override // kotlin.jvm.functions.Function1
                public final Float invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Float.valueOf(this.this$0.getSystemBrightness());
                }
            };
            if (Intrinsics.areEqual(Float.class, cls)) {
                stringAsyncFunctionComponent5 = new IntAsyncFunctionComponent("getSystemBrightnessAsync", anyTypeArr5, function5);
            } else if (Intrinsics.areEqual(Float.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent5 = new BoolAsyncFunctionComponent("getSystemBrightnessAsync", anyTypeArr5, function5);
            } else if (Intrinsics.areEqual(Float.class, Double.TYPE)) {
                stringAsyncFunctionComponent5 = new DoubleAsyncFunctionComponent("getSystemBrightnessAsync", anyTypeArr5, function5);
            } else if (Intrinsics.areEqual(Float.class, Float.TYPE)) {
                stringAsyncFunctionComponent5 = new FloatAsyncFunctionComponent("getSystemBrightnessAsync", anyTypeArr5, function5);
            } else {
                stringAsyncFunctionComponent5 = Intrinsics.areEqual(Float.class, String.class) ? new StringAsyncFunctionComponent("getSystemBrightnessAsync", anyTypeArr5, function5) : new UntypedAsyncFunctionComponent("getSystemBrightnessAsync", anyTypeArr5, function5);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getSystemBrightnessAsync", stringAsyncFunctionComponent5);
            if (Intrinsics.areEqual(Float.class, Promise.class)) {
                asyncFunctionWithPromiseComponent4 = new AsyncFunctionWithPromiseComponent("setSystemBrightnessAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$12
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws BrightnessPermissionsException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        float fFloatValue = ((Float) promise).floatValue();
                        if (!Settings.System.canWrite(this.this$0.getCurrentActivity())) {
                            throw new BrightnessPermissionsException();
                        }
                        Settings.System.putInt(this.this$0.getCurrentActivity().getContentResolver(), "screen_brightness_mode", 0);
                        Settings.System.putInt(this.this$0.getCurrentActivity().getContentResolver(), "screen_brightness", MathKt.roundToInt(fFloatValue * KotlinVersion.MAX_COMPONENT_VALUE));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws BrightnessPermissionsException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters4 = moduleDefinitionBuilder.getConverters();
                AnyType anyType4 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Float.class), Boolean.FALSE));
                if (anyType4 == null) {
                    anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Float.class), false, new Function0<KType>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$13
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Float.TYPE);
                        }
                    }), converters4);
                }
                AnyType[] anyTypeArr6 = {anyType4};
                Function1<Object[], Boolean> function6 = new Function1<Object[], Boolean>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$14
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object[] objArr) throws BrightnessPermissionsException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        float fFloatValue = ((Number) objArr[0]).floatValue();
                        if (!Settings.System.canWrite(this.this$0.getCurrentActivity())) {
                            throw new BrightnessPermissionsException();
                        }
                        Settings.System.putInt(this.this$0.getCurrentActivity().getContentResolver(), "screen_brightness_mode", 0);
                        return Boolean.valueOf(Settings.System.putInt(this.this$0.getCurrentActivity().getContentResolver(), "screen_brightness", MathKt.roundToInt(fFloatValue * KotlinVersion.MAX_COMPONENT_VALUE)));
                    }
                };
                if (Intrinsics.areEqual(Boolean.class, cls)) {
                    stringAsyncFunctionComponent6 = new IntAsyncFunctionComponent("setSystemBrightnessAsync", anyTypeArr6, function6);
                } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent6 = new BoolAsyncFunctionComponent("setSystemBrightnessAsync", anyTypeArr6, function6);
                } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                    stringAsyncFunctionComponent6 = new DoubleAsyncFunctionComponent("setSystemBrightnessAsync", anyTypeArr6, function6);
                } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                    stringAsyncFunctionComponent6 = new FloatAsyncFunctionComponent("setSystemBrightnessAsync", anyTypeArr6, function6);
                } else {
                    stringAsyncFunctionComponent6 = Intrinsics.areEqual(Boolean.class, String.class) ? new StringAsyncFunctionComponent("setSystemBrightnessAsync", anyTypeArr6, function6) : new UntypedAsyncFunctionComponent("setSystemBrightnessAsync", anyTypeArr6, function6);
                }
                asyncFunctionWithPromiseComponent4 = stringAsyncFunctionComponent6;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("setSystemBrightnessAsync", asyncFunctionWithPromiseComponent4);
            AnyType[] anyTypeArr7 = new AnyType[0];
            Function1<Object[], Unit> function7 = new Function1<Object[], Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$15
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    WindowManager.LayoutParams attributes = this.this$0.getCurrentActivity().getWindow().getAttributes();
                    attributes.screenBrightness = -1.0f;
                    this.this$0.getCurrentActivity().getWindow().setAttributes(attributes);
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Unit.class, cls)) {
                stringAsyncFunctionComponent7 = new IntAsyncFunctionComponent("restoreSystemBrightnessAsync", anyTypeArr7, function7);
            } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent7 = new BoolAsyncFunctionComponent("restoreSystemBrightnessAsync", anyTypeArr7, function7);
            } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                stringAsyncFunctionComponent7 = new DoubleAsyncFunctionComponent("restoreSystemBrightnessAsync", anyTypeArr7, function7);
            } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                stringAsyncFunctionComponent7 = new FloatAsyncFunctionComponent("restoreSystemBrightnessAsync", anyTypeArr7, function7);
            } else {
                stringAsyncFunctionComponent7 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("restoreSystemBrightnessAsync", anyTypeArr7, function7) : new UntypedAsyncFunctionComponent("restoreSystemBrightnessAsync", anyTypeArr7, function7);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("restoreSystemBrightnessAsync", stringAsyncFunctionComponent7);
            stringAsyncFunctionComponent7.runOnQueue(queues);
            AnyType[] anyTypeArr8 = new AnyType[0];
            Function1<Object[], Boolean> function8 = new Function1<Object[], Boolean>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$16
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(this.this$0.getCurrentActivity().getWindow().getAttributes().screenBrightness == -1.0f);
                }
            };
            if (Intrinsics.areEqual(Boolean.class, cls)) {
                stringAsyncFunctionComponent8 = new IntAsyncFunctionComponent("isUsingSystemBrightnessAsync", anyTypeArr8, function8);
            } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent8 = new BoolAsyncFunctionComponent("isUsingSystemBrightnessAsync", anyTypeArr8, function8);
            } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                stringAsyncFunctionComponent8 = new DoubleAsyncFunctionComponent("isUsingSystemBrightnessAsync", anyTypeArr8, function8);
            } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                stringAsyncFunctionComponent8 = new FloatAsyncFunctionComponent("isUsingSystemBrightnessAsync", anyTypeArr8, function8);
            } else {
                stringAsyncFunctionComponent8 = Intrinsics.areEqual(Boolean.class, String.class) ? new StringAsyncFunctionComponent("isUsingSystemBrightnessAsync", anyTypeArr8, function8) : new UntypedAsyncFunctionComponent("isUsingSystemBrightnessAsync", anyTypeArr8, function8);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("isUsingSystemBrightnessAsync", stringAsyncFunctionComponent8);
            stringAsyncFunctionComponent8.runOnQueue(queues);
            AnyType[] anyTypeArr9 = new AnyType[0];
            Function1<Object[], Integer> function9 = new Function1<Object[], Integer>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$17
                @Override // kotlin.jvm.functions.Function1
                public final Integer invoke(Object[] it) throws Settings.SettingNotFoundException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Integer.valueOf(this.this$0.brightnessModeNativeToJS(Settings.System.getInt(this.this$0.getCurrentActivity().getContentResolver(), "screen_brightness_mode")));
                }
            };
            if (Intrinsics.areEqual(Integer.class, cls)) {
                stringAsyncFunctionComponent9 = new IntAsyncFunctionComponent("getSystemBrightnessModeAsync", anyTypeArr9, function9);
            } else if (Intrinsics.areEqual(Integer.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent9 = new BoolAsyncFunctionComponent("getSystemBrightnessModeAsync", anyTypeArr9, function9);
            } else if (Intrinsics.areEqual(Integer.class, Double.TYPE)) {
                stringAsyncFunctionComponent9 = new DoubleAsyncFunctionComponent("getSystemBrightnessModeAsync", anyTypeArr9, function9);
            } else if (Intrinsics.areEqual(Integer.class, Float.TYPE)) {
                stringAsyncFunctionComponent9 = new FloatAsyncFunctionComponent("getSystemBrightnessModeAsync", anyTypeArr9, function9);
            } else {
                stringAsyncFunctionComponent9 = Intrinsics.areEqual(Integer.class, String.class) ? new StringAsyncFunctionComponent("getSystemBrightnessModeAsync", anyTypeArr9, function9) : new UntypedAsyncFunctionComponent("getSystemBrightnessModeAsync", anyTypeArr9, function9);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getSystemBrightnessModeAsync", stringAsyncFunctionComponent9);
            if (Intrinsics.areEqual(Integer.class, Promise.class)) {
                asyncFunctionWithPromiseComponent5 = new AsyncFunctionWithPromiseComponent("setSystemBrightnessModeAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$18
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws BrightnessPermissionsException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        int iIntValue = ((Integer) promise).intValue();
                        if (!Settings.System.canWrite(this.this$0.getCurrentActivity())) {
                            throw new BrightnessPermissionsException();
                        }
                        Settings.System.putInt(this.this$0.getCurrentActivity().getContentResolver(), "screen_brightness_mode", this.this$0.brightnessModeJSToNative(iIntValue));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws BrightnessPermissionsException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters5 = moduleDefinitionBuilder.getConverters();
                AnyType anyType5 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Integer.class), Boolean.FALSE));
                if (anyType5 == null) {
                    anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Integer.class), false, new Function0<KType>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$19
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Integer.TYPE);
                        }
                    }), converters5);
                }
                AnyType[] anyTypeArr10 = {anyType5};
                Function1<Object[], Boolean> function10 = new Function1<Object[], Boolean>() { // from class: expo.modules.brightness.BrightnessModule$definition$lambda$10$$inlined$AsyncFunction$20
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object[] objArr) throws BrightnessPermissionsException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        int iIntValue = ((Number) objArr[0]).intValue();
                        if (!Settings.System.canWrite(this.this$0.getCurrentActivity())) {
                            throw new BrightnessPermissionsException();
                        }
                        return Boolean.valueOf(Settings.System.putInt(this.this$0.getCurrentActivity().getContentResolver(), "screen_brightness_mode", this.this$0.brightnessModeJSToNative(iIntValue)));
                    }
                };
                if (Intrinsics.areEqual(Boolean.class, cls)) {
                    stringAsyncFunctionComponent10 = new IntAsyncFunctionComponent("setSystemBrightnessModeAsync", anyTypeArr10, function10);
                } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent10 = new BoolAsyncFunctionComponent("setSystemBrightnessModeAsync", anyTypeArr10, function10);
                } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                    stringAsyncFunctionComponent10 = new DoubleAsyncFunctionComponent("setSystemBrightnessModeAsync", anyTypeArr10, function10);
                } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                    stringAsyncFunctionComponent10 = new FloatAsyncFunctionComponent("setSystemBrightnessModeAsync", anyTypeArr10, function10);
                } else {
                    stringAsyncFunctionComponent10 = Intrinsics.areEqual(Boolean.class, String.class) ? new StringAsyncFunctionComponent("setSystemBrightnessModeAsync", anyTypeArr10, function10) : new UntypedAsyncFunctionComponent("setSystemBrightnessModeAsync", anyTypeArr10, function10);
                }
                asyncFunctionWithPromiseComponent5 = stringAsyncFunctionComponent10;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("setSystemBrightnessModeAsync", asyncFunctionWithPromiseComponent5);
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getSystemBrightness() {
        float f;
        float f2;
        if (Settings.System.getInt(getCurrentActivity().getContentResolver(), "screen_brightness_mode") == 1) {
            f = Settings.System.getFloat(getCurrentActivity().getContentResolver(), "screen_auto_brightness_adj") + 1.0f;
            f2 = 2;
        } else {
            String string = Settings.System.getString(getCurrentActivity().getContentResolver(), "screen_brightness");
            Intrinsics.checkNotNull(string);
            f = Integer.parseInt(string);
            f2 = 255.0f;
        }
        return f / f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int brightnessModeJSToNative(int jsValue) {
        if (jsValue == 1) {
            return 1;
        }
        if (jsValue == 2) {
            return 0;
        }
        throw new InvalidArgumentException("Unsupported brightness mode " + jsValue);
    }
}
