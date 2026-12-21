package com.segment.analytics.kotlin.core;

import com.segment.analytics.kotlin.core.platform.DestinationPlugin;
import com.segment.analytics.kotlin.core.platform.Plugin;
import com.segment.analytics.kotlin.core.platform.plugins.logger.LoggerKt;
import com.segment.analytics.kotlin.core.utilities.JsonUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sovran.kotlin.Store;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001a\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000\u001a\u0012\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b\u001a\u001d\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0005H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"checkSettings", "", "Lcom/segment/analytics/kotlin/core/Analytics;", "(Lcom/segment/analytics/kotlin/core/Analytics;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchSettings", "Lcom/segment/analytics/kotlin/core/Settings;", "writeKey", "", "cdnHost", "manuallyEnableDestination", "plugin", "Lcom/segment/analytics/kotlin/core/platform/DestinationPlugin;", "update", "settings", "(Lcom/segment/analytics/kotlin/core/Analytics;Lcom/segment/analytics/kotlin/core/Settings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Settings.kt\ncom/segment/analytics/kotlin/core/SettingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,130:1\n1#2:131\n96#3:132\n*S KotlinDebug\n*F\n+ 1 Settings.kt\ncom/segment/analytics/kotlin/core/SettingsKt\n*L\n115#1:132\n*E\n"})
public final class SettingsKt {

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.SettingsKt$checkSettings$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsKt.checkSettings(null, this);
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.SettingsKt$update$1, reason: invalid class name and case insensitive filesystem */
    static final class C00621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00621(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsKt.update(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object update(@NotNull Analytics analytics, @NotNull final Settings settings, @NotNull Continuation<? super Unit> continuation) {
        C00621 c00621;
        if (continuation instanceof C00621) {
            c00621 = (C00621) continuation;
            int i = c00621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00621.label = i - Integer.MIN_VALUE;
            } else {
                c00621 = new C00621(continuation);
            }
        } else {
            c00621 = new C00621(continuation);
        }
        Object objCurrentState = c00621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00621.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCurrentState);
            Store store = analytics.getStore();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
            c00621.L$0 = analytics;
            c00621.L$1 = settings;
            c00621.label = 1;
            objCurrentState = store.currentState(orCreateKotlinClass, c00621);
            if (objCurrentState == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                settings = (Settings) c00621.L$1;
                analytics = (Analytics) c00621.L$0;
                ResultKt.throwOnFailure(objCurrentState);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCurrentState);
            }
            return Unit.INSTANCE;
        }
        final System system = (System) objCurrentState;
        if (system == null) {
            return Unit.INSTANCE;
        }
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        analytics.getTimeline$core().applyClosure(new Function1() { // from class: com.segment.analytics.kotlin.core.SettingsKt.update.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Plugin) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Plugin plugin) {
                Plugin.UpdateType updateType;
                Intrinsics.checkNotNullParameter(plugin, "plugin");
                if (system.getInitializedPlugins().contains(Integer.valueOf(plugin.hashCode()))) {
                    updateType = Plugin.UpdateType.Refresh;
                } else {
                    linkedHashSet.add(Integer.valueOf(plugin.hashCode()));
                    updateType = Plugin.UpdateType.Initial;
                }
                plugin.update(settings, updateType);
            }
        });
        Store store2 = analytics.getStore();
        System.AddInitializedPlugins addInitializedPlugins = new System.AddInitializedPlugins(linkedHashSet);
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(System.class);
        c00621.L$0 = null;
        c00621.L$1 = null;
        c00621.label = 2;
        if (store2.dispatch(addInitializedPlugins, orCreateKotlinClass2, c00621) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.SettingsKt$manuallyEnableDestination$1, reason: invalid class name and case insensitive filesystem */
    static final class C00611 extends SuspendLambda implements Function2 {
        final /* synthetic */ DestinationPlugin $plugin;
        final /* synthetic */ Analytics $this_manuallyEnableDestination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00611(Analytics analytics, DestinationPlugin destinationPlugin, Continuation continuation) {
            super(2, continuation);
            this.$this_manuallyEnableDestination = analytics;
            this.$plugin = destinationPlugin;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new C00611(this.$this_manuallyEnableDestination, this.$plugin, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Store store = this.$this_manuallyEnableDestination.getStore();
                System.AddDestinationToSettingsAction addDestinationToSettingsAction = new System.AddDestinationToSettingsAction(this.$plugin.getKey());
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
                this.label = 1;
                if (store.dispatch(addDestinationToSettingsAction, orCreateKotlinClass, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DestinationPlugin destinationPlugin = (DestinationPlugin) this.$this_manuallyEnableDestination.find(Reflection.getOrCreateKotlinClass(this.$plugin.getClass()));
            if (destinationPlugin != null) {
                destinationPlugin.setEnabled$core(true);
            }
            return Unit.INSTANCE;
        }
    }

    public static final void manuallyEnableDestination(@NotNull Analytics analytics, @NotNull DestinationPlugin destinationPlugin) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        Intrinsics.checkNotNullParameter(destinationPlugin, "plugin");
        BuildersKt.launch$default(analytics.getAnalyticsScope(), analytics.getAnalyticsDispatcher(), (CoroutineStart) null, new C00611(analytics, destinationPlugin, null), 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object checkSettings(@NotNull Analytics analytics, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String cdnHost;
        String str;
        Analytics analytics2;
        String str2;
        String str3;
        CoroutineDispatcher networkIODispatcher;
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String writeKey = analytics.getConfiguration().getWriteKey();
            cdnHost = analytics.getConfiguration().getCdnHost();
            Store store = analytics.getStore();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
            anonymousClass1.L$0 = analytics;
            anonymousClass1.L$1 = writeKey;
            anonymousClass1.L$2 = cdnHost;
            anonymousClass1.label = 1;
            Object objCurrentState = store.currentState(orCreateKotlinClass, anonymousClass1);
            if (objCurrentState == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = writeKey;
            obj = objCurrentState;
        } else {
            if (i2 == 1) {
                String str4 = (String) anonymousClass1.L$2;
                String str5 = (String) anonymousClass1.L$1;
                Analytics analytics3 = (Analytics) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                cdnHost = str4;
                analytics = analytics3;
                str = str5;
            } else if (i2 == 2) {
                str2 = (String) anonymousClass1.L$2;
                str3 = (String) anonymousClass1.L$1;
                analytics2 = (Analytics) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                networkIODispatcher = analytics2.getNetworkIODispatcher();
                anonymousClass2 = new AnonymousClass2(analytics2, str3, str2, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                if (BuildersKt.withContext(networkIODispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        if (((System) obj) == null) {
            return Unit.INSTANCE;
        }
        Store store2 = analytics.getStore();
        System.ToggleRunningAction toggleRunningAction = new System.ToggleRunningAction(false);
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(System.class);
        anonymousClass1.L$0 = analytics;
        anonymousClass1.L$1 = str;
        anonymousClass1.L$2 = cdnHost;
        anonymousClass1.label = 2;
        if (store2.dispatch(toggleRunningAction, orCreateKotlinClass2, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        analytics2 = analytics;
        str2 = cdnHost;
        str3 = str;
        networkIODispatcher = analytics2.getNetworkIODispatcher();
        anonymousClass2 = new AnonymousClass2(analytics2, str3, str2, null);
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 3;
        if (BuildersKt.withContext(networkIODispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.SettingsKt$checkSettings$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $cdnHost;
        final /* synthetic */ Analytics $this_checkSettings;
        final /* synthetic */ String $writeKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Analytics analytics, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$this_checkSettings = analytics;
            this.$writeKey = str;
            this.$cdnHost = str2;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$this_checkSettings, this.$writeKey, this.$cdnHost, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoggerKt.log$default(this.$this_checkSettings, "Fetching settings on " + Thread.currentThread().getName(), null, 2, null);
                Settings settingsFetchSettings = SettingsKt.fetchSettings(this.$this_checkSettings, this.$writeKey, this.$cdnHost);
                CoroutineDispatcher analyticsDispatcher = this.$this_checkSettings.getAnalyticsDispatcher();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(settingsFetchSettings, this.$this_checkSettings, null);
                this.label = 1;
                if (BuildersKt.withContext(analyticsDispatcher, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.SettingsKt$checkSettings$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Settings $settingsObj;
            final /* synthetic */ Analytics $this_checkSettings;
            Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Settings settings, Analytics analytics, Continuation continuation) {
                super(2, continuation);
                this.$settingsObj = settings;
                this.$this_checkSettings = analytics;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$settingsObj, this.$this_checkSettings, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x007c A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:22:0x0094 A[RETURN] */
            public final Object invokeSuspend(Object obj) {
                Settings settings;
                Analytics analytics;
                Store store;
                System.ToggleRunningAction toggleRunningAction;
                KClass orCreateKotlinClass;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    settings = this.$settingsObj;
                    if (settings != null) {
                        analytics = this.$this_checkSettings;
                        LoggerKt.log$default(analytics, "Dispatching update settings on " + Thread.currentThread().getName(), null, 2, null);
                        Store store2 = analytics.getStore();
                        System.UpdateSettingsAction updateSettingsAction = new System.UpdateSettingsAction(settings);
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(System.class);
                        this.L$0 = analytics;
                        this.L$1 = settings;
                        this.label = 1;
                        if (store2.dispatch(updateSettingsAction, orCreateKotlinClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        if (SettingsKt.update(analytics, settings, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    store = this.$this_checkSettings.getStore();
                    toggleRunningAction = new System.ToggleRunningAction(true);
                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
                    this.label = 3;
                    if (store.dispatch(toggleRunningAction, orCreateKotlinClass, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    settings = (Settings) this.L$1;
                    analytics = (Analytics) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (SettingsKt.update(analytics, settings, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    store = this.$this_checkSettings.getStore();
                    toggleRunningAction = new System.ToggleRunningAction(true);
                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
                    this.label = 3;
                    if (store.dispatch(toggleRunningAction, orCreateKotlinClass, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    store = this.$this_checkSettings.getStore();
                    toggleRunningAction = new System.ToggleRunningAction(true);
                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
                    this.label = 3;
                    if (store.dispatch(toggleRunningAction, orCreateKotlinClass, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    @Nullable
    public static final Settings fetchSettings(@NotNull Analytics analytics, @NotNull final String str, @NotNull String str2) {
        String text;
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        Intrinsics.checkNotNullParameter(str, "writeKey");
        Intrinsics.checkNotNullParameter(str2, "cdnHost");
        try {
            InputStream inputStream = new HTTPClient(str, analytics.getConfiguration().getRequestFactory()).settings(str2).getInputStream();
            if (inputStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                try {
                    text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    if (text == null) {
                        text = "";
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } else {
                text = "";
            }
            LoggerKt.log$default(analytics, "Fetched Settings: " + text, null, 2, null);
            Json lenientJson = JsonUtils.getLenientJson();
            lenientJson.getSerializersModule();
            return (Settings) lenientJson.decodeFromString(BuiltinSerializersKt.getNullable(Settings.INSTANCE.serializer()), text);
        } catch (Exception e) {
            ErrorsKt.reportErrorWithMetrics(analytics, new AnalyticsError.SettingsFail(new AnalyticsError.NetworkUnknown(new URL("https://" + str2 + "/projects/" + str + "/settings"), e)), "Failed to fetch settings", Telemetry.INVOKE_ERROR_METRIC, ExceptionsKt.stackTraceToString(e), new Function1() { // from class: com.segment.analytics.kotlin.core.SettingsKt.fetchSettings.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Map map) {
                    Intrinsics.checkNotNullParameter(map, "it");
                    map.put(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, e.toString());
                    map.put("writekey", str);
                    map.put("message", "Error retrieving settings");
                    String string = e.getStackTrace()[0].toString();
                    Intrinsics.checkNotNullExpressionValue(string, "ex.stackTrace[0].toString()");
                    map.put("caller", string);
                }
            });
            return analytics.getConfiguration().getDefaultSettings();
        }
    }
}
