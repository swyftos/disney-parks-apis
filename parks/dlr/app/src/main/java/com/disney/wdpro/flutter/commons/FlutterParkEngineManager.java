package com.disney.wdpro.flutter.commons;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.channels.FlutterChannelRegistrar;
import gn.e;
import io.flutter.FlutterInjector;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.FlutterEngineGroup;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.loader.FlutterLoader;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yo.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJQ\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001f2\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010!JA\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\"2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001f¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar;", "channelRegistrar", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar;)V", "Lio/flutter/embedding/engine/FlutterEngineGroup;", "initEngineGroup", "()Lio/flutter/embedding/engine/FlutterEngineGroup;", "getOrRetryEngineGroup", "", "getBundlePath", "()Ljava/lang/String;", "operation", "", "throwable", "engineId", "entrypoint", "", "recordEngineError", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "initialRoute", "Lkotlin/Function1;", "Lio/flutter/embedding/engine/FlutterEngine;", "callback", "createEngine", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "dartEntrypointArgs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Result;", "createEngineSync-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "createEngineSync", "flutterEngine", "cacheEngineId", "cacheActiveEngine", "(Lio/flutter/embedding/engine/FlutterEngine;Ljava/lang/String;)V", "", "hasCachedEngine", "(Ljava/lang/String;)Z", "destroyEngine", "(Ljava/lang/String;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar;", "Landroid/os/Handler;", "mainThreadHandler", "Landroid/os/Handler;", "flutterEngineGroup", "Lio/flutter/embedding/engine/FlutterEngineGroup;", "Lio/flutter/embedding/engine/FlutterEngineCache;", "cache", "Lio/flutter/embedding/engine/FlutterEngineCache;", "Companion", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlutterParkEngineManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterParkEngineManager.kt\ncom/disney/wdpro/flutter/commons/FlutterParkEngineManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1#2:276\n*E\n"})
public final class FlutterParkEngineManager {

    @NotNull
    private static final String TAG = "FlutterParkEngineManager";

    @NotNull
    private final FlutterEngineCache cache;

    @NotNull
    private final FlutterChannelRegistrar channelRegistrar;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @Nullable
    private volatile FlutterEngineGroup flutterEngineGroup;

    @NotNull
    private final Handler mainThreadHandler;

    @Inject
    public FlutterParkEngineManager(@NotNull Context context, @NotNull o oVar, @NotNull FlutterChannelRegistrar flutterChannelRegistrar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(flutterChannelRegistrar, "channelRegistrar");
        this.context = context;
        this.crashHelper = oVar;
        this.channelRegistrar = flutterChannelRegistrar;
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
        this.flutterEngineGroup = initEngineGroup();
        FlutterEngineCache flutterEngineCache = FlutterEngineCache.getInstance();
        Intrinsics.checkNotNullExpressionValue(flutterEngineCache, "getInstance(...)");
        this.cache = flutterEngineCache;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createEngine$default(FlutterParkEngineManager flutterParkEngineManager, String str, String str2, String str3, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        flutterParkEngineManager.createEngine(str, str2, str3, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createEngine$lambda$0$0(FlutterParkEngineManager flutterParkEngineManager, String str, String str2, Function1 function1, String str3, List list, FlutterEngineGroup flutterEngineGroup) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            FlutterEngine flutterEngine = flutterParkEngineManager.cache.get(str);
            if (flutterEngine != null) {
                a.INSTANCE.c("Engine already cached (race guard). Id: " + str + ". DartEntryPoint: " + str2);
                if (function1 != null) {
                    function1.invoke(flutterEngine);
                    return;
                }
                return;
            }
            FlutterEngineGroup.Options dartEntrypoint = new FlutterEngineGroup.Options(flutterParkEngineManager.context).setDartEntrypoint(new DartExecutor.DartEntrypoint(flutterParkEngineManager.getBundlePath(), str2));
            a aVar = a.INSTANCE;
            FlutterEngineGroup.Options initialRoute = dartEntrypoint.setInitialRoute(aVar.a(str3));
            if (list != null) {
                initialRoute.setDartEntrypointArgs(list);
            }
            FlutterEngine flutterEngineCreateAndRunEngine = flutterEngineGroup.createAndRunEngine(initialRoute);
            aVar.c("Creating Flutter Engine. Id: " + str + ". DartEntryPoint: " + str2);
            flutterParkEngineManager.cache.put(str, flutterEngineCreateAndRunEngine);
            if (function1 != null) {
                Intrinsics.checkNotNull(flutterEngineCreateAndRunEngine);
                function1.invoke(flutterEngineCreateAndRunEngine);
            }
            FlutterChannelRegistrar flutterChannelRegistrar = flutterParkEngineManager.channelRegistrar;
            Intrinsics.checkNotNull(flutterEngineCreateAndRunEngine);
            flutterChannelRegistrar.registerGlobalChannels$flutter_ref_commons_lib_release(flutterEngineCreateAndRunEngine);
            obj = Result.constructor-impl(Unit.INSTANCE);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                flutterParkEngineManager.recordEngineError("createAndRunEngine", th, str, str2);
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: createEngineSync-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m144createEngineSyncBWLJW6A$default(FlutterParkEngineManager flutterParkEngineManager, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        return flutterParkEngineManager.m145createEngineSyncBWLJW6A(str, str2, str3, list);
    }

    private final String getBundlePath() {
        String strFindAppBundlePath = FlutterInjector.instance().flutterLoader().findAppBundlePath();
        Intrinsics.checkNotNullExpressionValue(strFindAppBundlePath, "findAppBundlePath(...)");
        return strFindAppBundlePath;
    }

    private final FlutterEngineGroup getOrRetryEngineGroup() {
        FlutterEngineGroup flutterEngineGroup = this.flutterEngineGroup;
        if (flutterEngineGroup != null) {
            return flutterEngineGroup;
        }
        FlutterEngineGroup flutterEngineGroupInitEngineGroup = initEngineGroup();
        this.flutterEngineGroup = flutterEngineGroupInitEngineGroup;
        return flutterEngineGroupInitEngineGroup;
    }

    private final FlutterEngineGroup initEngineGroup() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(new FlutterEngineGroup(this.context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            recordEngineError("initEngineGroup", th2, null, null);
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (FlutterEngineGroup) obj;
    }

    private final void recordEngineError(String operation, Throwable throwable, String engineId, String entrypoint) {
        StringBuilder sb = new StringBuilder();
        sb.append("FlutterEngine error in " + operation);
        if (engineId != null) {
            sb.append(" | engineId=" + engineId);
        }
        if (entrypoint != null) {
            sb.append(" | entrypoint=" + entrypoint);
        }
        String string = sb.toString();
        a.INSTANCE.c(string);
        this.crashHelper.recordHandledException(new Exception(string, throwable));
    }

    public final void cacheActiveEngine(@Nullable FlutterEngine flutterEngine, @Nullable String cacheEngineId) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (flutterEngine != null && cacheEngineId != null && cacheEngineId.length() != 0) {
                this.cache.put(cacheEngineId, flutterEngine);
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            recordEngineError("cacheActiveEngine", th2, cacheEngineId, null);
        }
    }

    public final void createEngine(@NotNull String engineId, @NotNull String entrypoint, @Nullable String initialRoute, @Nullable Function1<? super FlutterEngine, Unit> callback) {
        Intrinsics.checkNotNullParameter(engineId, "engineId");
        Intrinsics.checkNotNullParameter(entrypoint, "entrypoint");
        createEngine(engineId, entrypoint, initialRoute, null, callback);
    }

    @NotNull
    /* JADX INFO: renamed from: createEngineSync-BWLJW6A, reason: not valid java name */
    public final Object m145createEngineSyncBWLJW6A(@NotNull String engineId, @NotNull String entrypoint, @Nullable String initialRoute, @Nullable List<String> dartEntrypointArgs) {
        Object obj;
        Intrinsics.checkNotNullParameter(engineId, "engineId");
        Intrinsics.checkNotNullParameter(entrypoint, "entrypoint");
        try {
            Result.Companion companion = Result.Companion;
            FlutterEngine flutterEngineCreateAndRunEngine = this.cache.get(engineId);
            if (flutterEngineCreateAndRunEngine != null) {
                a.INSTANCE.c("Retrieving Cached engine (sync). Id: " + engineId + ". DartEntryPoint: " + entrypoint);
            } else {
                FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
                Intrinsics.checkNotNullExpressionValue(flutterLoader, "flutterLoader(...)");
                if (!flutterLoader.initialized()) {
                    flutterLoader.startInitialization(this.context.getApplicationContext());
                    flutterLoader.ensureInitializationComplete(this.context.getApplicationContext(), (String[]) null);
                }
                FlutterEngineGroup orRetryEngineGroup = getOrRetryEngineGroup();
                if (orRetryEngineGroup == null) {
                    a.INSTANCE.c("Cannot create engine (sync) — FlutterEngineGroup failed to initialize. Id: " + engineId);
                    throw new IllegalStateException("FlutterEngineGroup is null, cannot create engine");
                }
                FlutterEngineGroup.Options dartEntrypoint = new FlutterEngineGroup.Options(this.context).setDartEntrypoint(new DartExecutor.DartEntrypoint(getBundlePath(), entrypoint));
                a aVar = a.INSTANCE;
                FlutterEngineGroup.Options initialRoute2 = dartEntrypoint.setInitialRoute(aVar.a(initialRoute));
                if (dartEntrypointArgs != null) {
                    initialRoute2.setDartEntrypointArgs(dartEntrypointArgs);
                }
                flutterEngineCreateAndRunEngine = orRetryEngineGroup.createAndRunEngine(initialRoute2);
                aVar.c("Created engine synchronously. Id: " + engineId + ". DartEntryPoint: " + entrypoint);
                this.cache.put(engineId, flutterEngineCreateAndRunEngine);
                FlutterChannelRegistrar flutterChannelRegistrar = this.channelRegistrar;
                Intrinsics.checkNotNull(flutterEngineCreateAndRunEngine);
                flutterChannelRegistrar.registerGlobalChannels$flutter_ref_commons_lib_release(flutterEngineCreateAndRunEngine);
            }
            obj = Result.constructor-impl(flutterEngineCreateAndRunEngine);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            recordEngineError("createEngineSync", th2, engineId, entrypoint);
        }
        return obj;
    }

    public final void destroyEngine(@NotNull String engineId) {
        Object obj;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(engineId, "engineId");
        try {
            Result.Companion companion = Result.Companion;
            FlutterEngine flutterEngine = this.cache.get(engineId);
            if (flutterEngine != null) {
                this.channelRegistrar.unregisterChannels$flutter_ref_commons_lib_release(flutterEngine);
                flutterEngine.getLifecycleChannel().appIsDetached();
                flutterEngine.destroy();
                this.cache.remove(engineId);
                numValueOf = Integer.valueOf(e.a(a.INSTANCE.c("Destroyed Flutter Engine. Id: " + engineId), new Object[0]));
            } else {
                numValueOf = null;
            }
            obj = Result.constructor-impl(numValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            try {
                this.cache.remove(engineId);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            recordEngineError("destroyEngine", th2, engineId, null);
        }
    }

    public final boolean hasCachedEngine(@Nullable String engineId) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Boolean.valueOf(engineId != null ? this.cache.contains(engineId) : false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            recordEngineError("hasCachedEngine", th2, engineId, null);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createEngine$default(FlutterParkEngineManager flutterParkEngineManager, String str, String str2, String str3, List list, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        flutterParkEngineManager.createEngine(str, str2, str3, list, function1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public final void createEngine(@NotNull String engineId, @NotNull String entrypoint, @Nullable final String initialRoute, @Nullable final List<String> dartEntrypointArgs, @Nullable final Function1<? super FlutterEngine, Unit> callback) {
        final FlutterParkEngineManager flutterParkEngineManager;
        final String str;
        final String str2;
        Throwable th;
        Object obj;
        Throwable th2;
        Intrinsics.checkNotNullParameter(engineId, "engineId");
        Intrinsics.checkNotNullParameter(entrypoint, "entrypoint");
        try {
            Result.Companion companion = Result.Companion;
            FlutterEngine flutterEngine = this.cache.get(engineId);
            try {
                if (flutterEngine != null) {
                    a.INSTANCE.c("Retrieving Cached engine. Id: " + engineId + ". DartEntryPoint: " + entrypoint);
                    if (callback != null) {
                        callback.invoke(flutterEngine);
                        return;
                    }
                    return;
                }
                final FlutterEngineGroup orRetryEngineGroup = getOrRetryEngineGroup();
                if (orRetryEngineGroup == null) {
                    a.INSTANCE.c("Cannot create engine — FlutterEngineGroup failed to initialize. Id: " + engineId);
                    recordEngineError("createEngine", new IllegalStateException("FlutterEngineGroup is null, cannot create engine"), engineId, entrypoint);
                    return;
                }
                flutterParkEngineManager = this;
                str = engineId;
                str2 = entrypoint;
                try {
                    obj = Result.constructor-impl(Boolean.valueOf(this.mainThreadHandler.post(new Runnable() { // from class: zo.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlutterParkEngineManager.createEngine$lambda$0$0(this.a, str, str2, callback, initialRoute, dartEntrypointArgs, orRetryEngineGroup);
                        }
                    })));
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    flutterParkEngineManager.recordEngineError("createEngine", th2, str, str2);
                }
            } catch (Throwable th4) {
                th = th4;
                flutterParkEngineManager = this;
                str = engineId;
                str2 = entrypoint;
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th5) {
            th = th5;
            flutterParkEngineManager = this;
            str = engineId;
            str2 = entrypoint;
        }
        th = th;
        Result.Companion companion4 = Result.Companion;
        obj = Result.constructor-impl(ResultKt.createFailure(th));
        th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            flutterParkEngineManager.recordEngineError("createEngine", th2, str, str2);
        }
    }
}
