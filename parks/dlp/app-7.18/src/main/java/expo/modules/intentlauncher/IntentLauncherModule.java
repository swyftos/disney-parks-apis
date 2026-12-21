package expo.modules.intentlauncher;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import androidx.tracing.Trace;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.messagecenter.Message;
import expo.modules.intentlauncher.exceptions.ActivityAlreadyStartedException;
import expo.modules.intentlauncher.exceptions.PackageNotFoundException;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.events.EventListener;
import expo.modules.kotlin.events.EventListenerWithSenderAndPayload;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.events.OnActivityResultPayload;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.exception.UnexpectedException;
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
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lexpo/modules/intentlauncher/IntentLauncherModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "pendingPromise", "Lexpo/modules/kotlin/Promise;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-intent-launcher_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntentLauncherModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentLauncherModule.kt\nexpo/modules/intentlauncher/IntentLauncherModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 6 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 7 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n+ 8 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeKt\n+ 9 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeProvider\n+ 10 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 11 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n+ 12 ModuleDefinitionBuilder.kt\nexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder\n*L\n1#1,142:1\n61#2:143\n14#3:144\n25#3:145\n27#4,3:146\n31#4:267\n297#5:149\n300#5,3:179\n127#5:182\n130#5,3:206\n243#5,8:209\n251#5,2:262\n181#6,8:150\n168#6:158\n158#6,8:161\n189#6:169\n168#6:170\n158#6,8:171\n171#6,7:183\n168#6:190\n158#6,8:193\n176#6:201\n171#6,7:217\n168#6:224\n158#6,8:227\n176#6:235\n143#7,2:159\n143#7,2:191\n143#7,2:225\n20#8:202\n13#9,3:203\n13#10,6:236\n19#10,19:243\n11#11:242\n166#12,3:264\n*S KotlinDebug\n*F\n+ 1 IntentLauncherModule.kt\nexpo/modules/intentlauncher/IntentLauncherModule\n*L\n33#1:143\n33#1:144\n33#1:145\n33#1:146,3\n33#1:267\n36#1:149\n36#1:179,3\n81#1:182\n81#1:206,3\n87#1:209,8\n87#1:262,2\n36#1:150,8\n36#1:158\n36#1:161,8\n36#1:169\n36#1:170\n36#1:171,8\n81#1:183,7\n81#1:190\n81#1:193,8\n81#1:201\n87#1:217,7\n87#1:224\n87#1:227,8\n87#1:235\n36#1:159,2\n81#1:191,2\n87#1:225,2\n81#1:202\n81#1:203,3\n87#1:236,6\n87#1:243,19\n87#1:242\n122#1:264,3\n*E\n"})
public final class IntentLauncherModule extends Module {
    private Promise pendingPromise;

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
        AsyncFunctionComponent asyncFunctionWithPromiseComponent;
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoIntentLauncher");
            TypeConverterProvider converters = moduleDefinitionBuilder.getConverters();
            AnyTypeProvider anyTypeProvider = AnyTypeProvider.INSTANCE;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            Boolean bool = Boolean.FALSE;
            AnyType anyType = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass, bool));
            if (anyType == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$AsyncFunctionWithPromise$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters);
            }
            AnyType anyType2 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(IntentLauncherParams.class), bool));
            if (anyType2 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(IntentLauncherParams.class), false, new Function0<KType>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$AsyncFunctionWithPromise$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(IntentLauncherParams.class);
                    }
                }), converters);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("startActivity", new AsyncFunctionWithPromiseComponent("startActivity", new AnyType[]{anyType, anyType2}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$AsyncFunctionWithPromise$3
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, Promise promise) throws ActivityAlreadyStartedException {
                    CodedException unexpectedException;
                    CodedException codedException;
                    ComponentName componentName;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Object obj = objArr[0];
                    IntentLauncherParams intentLauncherParams = (IntentLauncherParams) objArr[1];
                    String str = (String) obj;
                    if (this.this$0.pendingPromise != null) {
                        throw new ActivityAlreadyStartedException();
                    }
                    Intent intent = new Intent(str);
                    if (intentLauncherParams.getClassName() != null) {
                        if (intentLauncherParams.getPackageName() != null) {
                            componentName = new ComponentName(intentLauncherParams.getPackageName(), intentLauncherParams.getClassName());
                        } else {
                            componentName = new ComponentName(this.this$0.getContext(), intentLauncherParams.getClassName());
                        }
                        intent.setComponent(componentName);
                    }
                    if (intentLauncherParams.getData() != null && intentLauncherParams.getType() != null) {
                        intent.setDataAndType(Uri.parse(intentLauncherParams.getData()), intentLauncherParams.getType());
                    } else if (intentLauncherParams.getData() != null) {
                        intent.setData(Uri.parse(intentLauncherParams.getData()));
                    } else if (intentLauncherParams.getType() != null) {
                        intent.setType(intentLauncherParams.getType());
                    }
                    Map<String, Object> extra = intentLauncherParams.getExtra();
                    if (extra != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(extra.size()));
                        Iterator<T> it = extra.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if (value instanceof Double) {
                                value = Integer.valueOf((int) ((Number) value).doubleValue());
                            }
                            linkedHashMap.put(key, value);
                        }
                        intent.putExtras(IntentLauncherModuleKt.toBundle(linkedHashMap));
                    }
                    Integer flags = intentLauncherParams.getFlags();
                    if (flags != null) {
                        intent.addFlags(flags.intValue());
                    }
                    String category = intentLauncherParams.getCategory();
                    if (category != null) {
                        intent.addCategory(category);
                    }
                    try {
                        this.this$0.getAppContext().getThrowingActivity().startActivityForResult(intent, 12);
                        this.this$0.pendingPromise = promise;
                    } catch (Throwable th) {
                        if (th instanceof CodedException) {
                            codedException = (CodedException) th;
                        } else {
                            if (th instanceof expo.modules.core.errors.CodedException) {
                                expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                                String code = codedException2.getCode();
                                Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
                                unexpectedException = new CodedException(code, codedException2.getMessage(), codedException2.getCause());
                            } else {
                                unexpectedException = new UnexpectedException(th);
                            }
                            codedException = unexpectedException;
                        }
                        promise.reject(codedException);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws ActivityAlreadyStartedException {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters2 = moduleDefinitionBuilder.getConverters();
            AnyType anyType3 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters2);
            }
            AnyType[] anyTypeArr = {anyType3};
            ReturnTypeProvider returnTypeProvider = ReturnTypeProvider.INSTANCE;
            ReturnType returnType = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType == null) {
                returnType = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType);
            }
            moduleDefinitionBuilder.getSyncFunctions().put("openApplication", new SyncFunctionComponent("openApplication", anyTypeArr, returnType, new Function1<Object[], Object>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$Function$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws PackageNotFoundException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    String str = (String) objArr[0];
                    Intent launchIntentForPackage = this.this$0.getContext().getPackageManager().getLaunchIntentForPackage(str);
                    if (launchIntentForPackage == null) {
                        throw new PackageNotFoundException(str);
                    }
                    this.this$0.getAppContext().getThrowingActivity().startActivity(launchIntentForPackage);
                    return Unit.INSTANCE;
                }
            }));
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("getApplicationIcon", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws PackageNotFoundException {
                        Bitmap bitmap;
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        String str = (String) promise;
                        PackageManager packageManager = this.this$0.getContext().getPackageManager();
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                            Intrinsics.checkNotNull(applicationInfo);
                            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
                            Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                            if (applicationIcon instanceof BitmapDrawable) {
                                bitmap = ((BitmapDrawable) applicationIcon).getBitmap();
                            } else if (applicationIcon instanceof AdaptiveIconDrawable) {
                                AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) applicationIcon;
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(adaptiveIconDrawable.getIntrinsicWidth(), adaptiveIconDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                                adaptiveIconDrawable.draw(canvas);
                                bitmap = bitmapCreateBitmap;
                            } else {
                                bitmap = null;
                            }
                            if (bitmap != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                                StringBuilder sb = new StringBuilder();
                                sb.append("data:image/png;base64,");
                                sb.append(strEncodeToString);
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                            throw new PackageNotFoundException(str);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws PackageNotFoundException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters3 = moduleDefinitionBuilder.getConverters();
                AnyType anyType4 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
                if (anyType4 == null) {
                    anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$AsyncFunction$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters3);
                }
                AnyType[] anyTypeArr2 = {anyType4};
                Function1<Object[], String> function1 = new Function1<Object[], String>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(Object[] objArr) throws PackageNotFoundException {
                        Bitmap bitmap;
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        String str = (String) objArr[0];
                        PackageManager packageManager = this.this$0.getContext().getPackageManager();
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                            Intrinsics.checkNotNull(applicationInfo);
                            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
                            Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                            if (applicationIcon instanceof BitmapDrawable) {
                                bitmap = ((BitmapDrawable) applicationIcon).getBitmap();
                            } else if (applicationIcon instanceof AdaptiveIconDrawable) {
                                AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) applicationIcon;
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(adaptiveIconDrawable.getIntrinsicWidth(), adaptiveIconDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                                adaptiveIconDrawable.draw(canvas);
                                bitmap = bitmapCreateBitmap;
                            } else {
                                bitmap = null;
                            }
                            if (bitmap != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                String str2 = "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                                if (str2 != null) {
                                    return str2;
                                }
                            }
                            return "";
                        } catch (PackageManager.NameNotFoundException unused) {
                            throw new PackageNotFoundException(str);
                        }
                    }
                };
                if (Intrinsics.areEqual(String.class, Integer.TYPE)) {
                    stringAsyncFunctionComponent = new IntAsyncFunctionComponent("getApplicationIcon", anyTypeArr2, function1);
                } else if (Intrinsics.areEqual(String.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("getApplicationIcon", anyTypeArr2, function1);
                } else if (Intrinsics.areEqual(String.class, Double.TYPE)) {
                    stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("getApplicationIcon", anyTypeArr2, function1);
                } else if (Intrinsics.areEqual(String.class, Float.TYPE)) {
                    stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("getApplicationIcon", anyTypeArr2, function1);
                } else {
                    stringAsyncFunctionComponent = Intrinsics.areEqual(String.class, String.class) ? new StringAsyncFunctionComponent("getApplicationIcon", anyTypeArr2, function1) : new UntypedAsyncFunctionComponent("getApplicationIcon", anyTypeArr2, function1);
                }
                asyncFunctionWithPromiseComponent = stringAsyncFunctionComponent;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getApplicationIcon", asyncFunctionWithPromiseComponent);
            Map<EventName, EventListener> eventListeners = moduleDefinitionBuilder.getEventListeners();
            EventName eventName = EventName.ON_ACTIVITY_RESULT;
            eventListeners.put(eventName, new EventListenerWithSenderAndPayload(eventName, new Function2<Activity, OnActivityResultPayload, Unit>() { // from class: expo.modules.intentlauncher.IntentLauncherModule$definition$lambda$14$$inlined$OnActivityResult$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Activity activity, OnActivityResultPayload onActivityResultPayload) {
                    invoke2(activity, onActivityResultPayload);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Activity sender, OnActivityResultPayload payload) {
                    Bundle extras;
                    Intrinsics.checkNotNullParameter(sender, "sender");
                    Intrinsics.checkNotNullParameter(payload, "payload");
                    if (payload.getRequestCode() != 12) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("resultCode", payload.getResultCode());
                    if (payload.getData() != null) {
                        Intent data = payload.getData();
                        if (data != null) {
                            bundle.putString(ThomasState.DATA, data.toString());
                        }
                        Intent data2 = payload.getData();
                        if (data2 != null && (extras = data2.getExtras()) != null) {
                            bundle.putBundle(Message.KEY_EXTRAS, extras);
                        }
                    }
                    Promise promise = this.this$0.pendingPromise;
                    if (promise != null) {
                        promise.resolve(bundle);
                    }
                    this.this$0.pendingPromise = null;
                }
            }));
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }
}
