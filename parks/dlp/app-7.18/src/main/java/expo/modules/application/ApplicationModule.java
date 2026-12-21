package expo.modules.application;

import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import androidx.tracing.Trace;
import com.android.installreferrer.api.InstallReferrerClient;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.PropertyComponentBuilder;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\n \u000f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\n \u000f*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lexpo/modules/application/ApplicationModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "applicationName", "", "getApplicationName", "()Ljava/lang/String;", "packageName", "kotlin.jvm.PlatformType", "getPackageName", "packageManager", "Landroid/content/pm/PackageManager;", "getPackageManager", "()Landroid/content/pm/PackageManager;", "versionName", "getVersionName", "versionCode", "", "getVersionCode", "()I", "expo-application_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApplicationModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplicationModule.kt\nexpo/modules/application/ApplicationModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 6 PropertyComponentBuilder.kt\nexpo/modules/kotlin/objects/PropertyComponentBuilder\n+ 7 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeKt\n+ 8 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeProvider\n+ 9 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 10 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n+ 11 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 12 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n*L\n1#1,128:1\n61#2:129\n14#3:130\n25#3:131\n27#4,3:132\n31#4:258\n550#5,2:135\n552#5,2:144\n233#5:146\n234#5,2:173\n233#5:175\n234#5,2:202\n243#5,8:204\n251#5,2:256\n18#6,2:137\n20#6:143\n20#7:139\n13#8,3:140\n13#9,6:147\n19#9,19:154\n13#9,6:176\n19#9,19:183\n13#9,6:230\n19#9,19:237\n11#10:153\n11#10:182\n11#10:236\n171#11,7:212\n168#11:219\n158#11,8:222\n143#12,2:220\n*S KotlinDebug\n*F\n+ 1 ApplicationModule.kt\nexpo/modules/application/ApplicationModule\n*L\n24#1:129\n24#1:130\n24#1:131\n24#1:132,3\n24#1:258\n36#1:135,2\n36#1:144,2\n40#1:146\n40#1:173,2\n49#1:175\n49#1:202,2\n58#1:204,8\n58#1:256,2\n36#1:137,2\n36#1:143\n36#1:139\n36#1:140,3\n40#1:147,6\n40#1:154,19\n49#1:176,6\n49#1:183,19\n58#1:230,6\n58#1:237,19\n40#1:153\n49#1:182\n58#1:236\n58#1:212,7\n58#1:219\n58#1:222,8\n58#1:220,2\n*E\n"})
public final class ApplicationModule extends Module {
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
        AsyncFunctionComponent asyncFunctionWithPromiseComponent;
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoApplication");
            moduleDefinitionBuilder.Constants(new Function0() { // from class: expo.modules.application.ApplicationModule$definition$1$1
                @Override // kotlin.jvm.functions.Function0
                public final Map invoke() {
                    return MapsKt.mapOf(new Pair[]{TuplesKt.to("applicationName", this.this$0.getApplicationName()), TuplesKt.to("applicationId", this.this$0.getPackageName()), TuplesKt.to("nativeApplicationVersion", this.this$0.getVersionName()), TuplesKt.to("nativeBuildVersion", String.valueOf(this.this$0.getVersionCode()))});
                }
            });
            PropertyComponentBuilder propertyComponentBuilder = new PropertyComponentBuilder("androidId");
            AnyType[] anyTypeArr = new AnyType[0];
            ReturnTypeProvider returnTypeProvider = ReturnTypeProvider.INSTANCE;
            ReturnType returnType = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType == null) {
                returnType = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType);
            }
            propertyComponentBuilder.setGetter(new SyncFunctionComponent("get", anyTypeArr, returnType, new Function1<Object[], Object>() { // from class: expo.modules.application.ApplicationModule$definition$lambda$4$$inlined$Property$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Settings.Secure.getString(this.this$0.getContext().getContentResolver(), "android_id");
                }
            }));
            moduleDefinitionBuilder.getProperties().put("androidId", propertyComponentBuilder);
            AnyType[] anyTypeArr2 = new AnyType[0];
            Function1<Object[], Double> function1 = new Function1<Object[], Double>() { // from class: expo.modules.application.ApplicationModule$definition$lambda$4$$inlined$AsyncFunction$1
                @Override // kotlin.jvm.functions.Function1
                public final Double invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PackageManager packageManager = this.this$0.getContext().getPackageManager();
                    String packageName = this.this$0.getContext().getPackageName();
                    Intrinsics.checkNotNull(packageManager);
                    Intrinsics.checkNotNull(packageName);
                    return Double.valueOf(ApplicationModuleKt.getPackageInfoCompat(packageManager, packageName, 0).firstInstallTime);
                }
            };
            Class cls = Integer.TYPE;
            if (Intrinsics.areEqual(Double.class, cls)) {
                stringAsyncFunctionComponent = new IntAsyncFunctionComponent("getInstallationTimeAsync", anyTypeArr2, function1);
            } else if (Intrinsics.areEqual(Double.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("getInstallationTimeAsync", anyTypeArr2, function1);
            } else if (Intrinsics.areEqual(Double.class, Double.TYPE)) {
                stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("getInstallationTimeAsync", anyTypeArr2, function1);
            } else if (Intrinsics.areEqual(Double.class, Float.TYPE)) {
                stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("getInstallationTimeAsync", anyTypeArr2, function1);
            } else {
                stringAsyncFunctionComponent = Intrinsics.areEqual(Double.class, String.class) ? new StringAsyncFunctionComponent("getInstallationTimeAsync", anyTypeArr2, function1) : new UntypedAsyncFunctionComponent("getInstallationTimeAsync", anyTypeArr2, function1);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getInstallationTimeAsync", stringAsyncFunctionComponent);
            AnyType[] anyTypeArr3 = new AnyType[0];
            Function1<Object[], Double> function2 = new Function1<Object[], Double>() { // from class: expo.modules.application.ApplicationModule$definition$lambda$4$$inlined$AsyncFunction$2
                @Override // kotlin.jvm.functions.Function1
                public final Double invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PackageManager packageManager = this.this$0.getContext().getPackageManager();
                    String packageName = this.this$0.getContext().getPackageName();
                    Intrinsics.checkNotNull(packageManager);
                    Intrinsics.checkNotNull(packageName);
                    return Double.valueOf(ApplicationModuleKt.getPackageInfoCompat(packageManager, packageName, 0).lastUpdateTime);
                }
            };
            if (Intrinsics.areEqual(Double.class, cls)) {
                stringAsyncFunctionComponent2 = new IntAsyncFunctionComponent("getLastUpdateTimeAsync", anyTypeArr3, function2);
            } else if (Intrinsics.areEqual(Double.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("getLastUpdateTimeAsync", anyTypeArr3, function2);
            } else if (Intrinsics.areEqual(Double.class, Double.TYPE)) {
                stringAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("getLastUpdateTimeAsync", anyTypeArr3, function2);
            } else if (Intrinsics.areEqual(Double.class, Float.TYPE)) {
                stringAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("getLastUpdateTimeAsync", anyTypeArr3, function2);
            } else {
                stringAsyncFunctionComponent2 = Intrinsics.areEqual(Double.class, String.class) ? new StringAsyncFunctionComponent("getLastUpdateTimeAsync", anyTypeArr3, function2) : new UntypedAsyncFunctionComponent("getLastUpdateTimeAsync", anyTypeArr3, function2);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getLastUpdateTimeAsync", stringAsyncFunctionComponent2);
            if (Intrinsics.areEqual(Promise.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("getInstallReferrerAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.application.ApplicationModule$definition$lambda$4$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        StringBuilder sb = new StringBuilder();
                        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.this$0.getContext()).build();
                        installReferrerClientBuild.startConnection(new ApplicationModule$definition$1$5$1(installReferrerClientBuild, sb, promise));
                    }
                });
            } else {
                TypeConverterProvider converters = moduleDefinitionBuilder.getConverters();
                AnyType anyType = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Promise.class), Boolean.FALSE));
                if (anyType == null) {
                    anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Promise.class), false, new Function0<KType>() { // from class: expo.modules.application.ApplicationModule$definition$lambda$4$$inlined$AsyncFunction$4
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Promise.class);
                        }
                    }), converters);
                }
                AnyType[] anyTypeArr4 = {anyType};
                Function1<Object[], Unit> function3 = new Function1<Object[], Unit>() { // from class: expo.modules.application.ApplicationModule$definition$lambda$4$$inlined$AsyncFunction$5
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        Promise promise = (Promise) objArr[0];
                        StringBuilder sb = new StringBuilder();
                        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.this$0.getContext()).build();
                        installReferrerClientBuild.startConnection(new ApplicationModule$definition$1$5$1(installReferrerClientBuild, sb, promise));
                        return Unit.INSTANCE;
                    }
                };
                if (Intrinsics.areEqual(Unit.class, cls)) {
                    stringAsyncFunctionComponent3 = new IntAsyncFunctionComponent("getInstallReferrerAsync", anyTypeArr4, function3);
                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent3 = new BoolAsyncFunctionComponent("getInstallReferrerAsync", anyTypeArr4, function3);
                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                    stringAsyncFunctionComponent3 = new DoubleAsyncFunctionComponent("getInstallReferrerAsync", anyTypeArr4, function3);
                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                    stringAsyncFunctionComponent3 = new FloatAsyncFunctionComponent("getInstallReferrerAsync", anyTypeArr4, function3);
                } else {
                    stringAsyncFunctionComponent3 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("getInstallReferrerAsync", anyTypeArr4, function3) : new UntypedAsyncFunctionComponent("getInstallReferrerAsync", anyTypeArr4, function3);
                }
                asyncFunctionWithPromiseComponent = stringAsyncFunctionComponent3;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getInstallReferrerAsync", asyncFunctionWithPromiseComponent);
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getApplicationName() {
        return getContext().getApplicationInfo().loadLabel(getContext().getPackageManager()).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPackageName() {
        return getContext().getPackageName();
    }

    private final PackageManager getPackageManager() {
        return getContext().getPackageManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getVersionName() {
        PackageManager packageManager = getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "<get-packageManager>(...)");
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "<get-packageName>(...)");
        return ApplicationModuleKt.getPackageInfoCompat(packageManager, packageName, 0).versionName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getVersionCode() {
        PackageManager packageManager = getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "<get-packageManager>(...)");
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "<get-packageName>(...)");
        return (int) ApplicationModuleKt.getLongVersionCode(ApplicationModuleKt.getPackageInfoCompat(packageManager, packageName, 0));
    }
}
