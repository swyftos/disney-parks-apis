package com.amplitude.android;

import android.app.Application;
import android.content.Context;
import com.amplitude.android.migration.MigrationManager;
import com.amplitude.android.plugins.AnalyticsConnectorIdentityPlugin;
import com.amplitude.android.plugins.AnalyticsConnectorPlugin;
import com.amplitude.android.plugins.AndroidContextPlugin;
import com.amplitude.android.plugins.AndroidLifecyclePlugin;
import com.amplitude.android.plugins.AndroidNetworkConnectivityCheckerPlugin;
import com.amplitude.android.storage.AndroidStorageContextV3;
import com.amplitude.android.utilities.ActivityLifecycleObserver;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.platform.plugins.AmplitudeDestination;
import com.amplitude.core.platform.plugins.GetAmpliExtrasPlugin;
import com.amplitude.id.IdentityConfiguration;
import com.amplitude.id.IdentityStorageProvider;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nJ\b\u0010\u0018\u001a\u00020\u000eH\u0002J\b\u0010\u0019\u001a\u00020\u0001H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/amplitude/android/Amplitude;", "Lcom/amplitude/core/Amplitude;", "configuration", "Lcom/amplitude/android/Configuration;", "(Lcom/amplitude/android/Configuration;)V", "activityLifecycleCallbacks", "Lcom/amplitude/android/utilities/ActivityLifecycleObserver;", "androidContextPlugin", "Lcom/amplitude/android/plugins/AndroidContextPlugin;", "sessionId", "", "getSessionId", "()J", "buildInternal", "", "identityConfiguration", "Lcom/amplitude/id/IdentityConfiguration;", "(Lcom/amplitude/id/IdentityConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createIdentityConfiguration", "createTimeline", "Lcom/amplitude/android/Timeline;", "onEnterForeground", LiveUpdateRequest.TIMESTAMP, "onExitForeground", "registerShutdownHook", "reset", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAmplitude.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Amplitude.kt\ncom/amplitude/android/Amplitude\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public class Amplitude extends com.amplitude.core.Amplitude {

    @NotNull
    public static final String DUMMY_ENTER_FOREGROUND_EVENT = "dummy_enter_foreground";

    @NotNull
    public static final String DUMMY_EXIT_FOREGROUND_EVENT = "dummy_exit_foreground";

    @NotNull
    public static final String END_SESSION_EVENT = "session_end";

    @NotNull
    public static final String START_SESSION_EVENT = "session_start";
    private final ActivityLifecycleObserver activityLifecycleCallbacks;
    private AndroidContextPlugin androidContextPlugin;

    /* JADX INFO: renamed from: com.amplitude.android.Amplitude$buildInternal$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Amplitude.buildInternal$suspendImpl(Amplitude.this, (IdentityConfiguration) null, (Continuation) this);
        }
    }

    @Override // com.amplitude.core.Amplitude
    @Nullable
    protected Object buildInternal(@NotNull IdentityConfiguration identityConfiguration, @NotNull Continuation<? super Unit> continuation) {
        return buildInternal$suspendImpl(this, identityConfiguration, (Continuation) continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Amplitude(@NotNull Configuration configuration) {
        super(configuration);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        ActivityLifecycleObserver activityLifecycleObserver = new ActivityLifecycleObserver();
        this.activityLifecycleCallbacks = activityLifecycleObserver;
        registerShutdownHook();
        if (configuration.getAutocapture().contains(AutocaptureOption.APP_LIFECYCLES)) {
            Context context = configuration.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
            ((Application) context).registerActivityLifecycleCallbacks(activityLifecycleObserver);
        }
    }

    public final long getSessionId() {
        com.amplitude.core.platform.Timeline timeline = getTimeline();
        Intrinsics.checkNotNull(timeline, "null cannot be cast to non-null type com.amplitude.android.Timeline");
        return ((Timeline) timeline).getSessionId();
    }

    @Override // com.amplitude.core.Amplitude
    @NotNull
    public Timeline createTimeline() {
        Timeline timeline = new Timeline(getConfiguration().getSessionId());
        timeline.setAmplitude(this);
        return timeline;
    }

    @Override // com.amplitude.core.Amplitude
    @NotNull
    protected IdentityConfiguration createIdentityConfiguration() {
        com.amplitude.core.Configuration configuration = getConfiguration();
        Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
        Configuration configuration2 = (Configuration) configuration;
        String instanceName = configuration2.getInstanceName();
        String apiKey = configuration2.getApiKey();
        IdentityStorageProvider identityStorageProvider = configuration2.getIdentityStorageProvider();
        AndroidStorageContextV3 androidStorageContextV3 = AndroidStorageContextV3.INSTANCE;
        return new IdentityConfiguration(instanceName, apiKey, null, identityStorageProvider, androidStorageContextV3.getIdentityStorageDirectory(configuration2), androidStorageContextV3.getIdentityStorageFileName(), configuration2.getLoggerProvider().getLogger(this), 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object buildInternal$suspendImpl(Amplitude amplitude, IdentityConfiguration identityConfiguration, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = amplitude.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = amplitude.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MigrationManager migrationManager = new MigrationManager(amplitude);
            anonymousClass1.L$0 = amplitude;
            anonymousClass1.L$1 = identityConfiguration;
            anonymousClass1.label = 1;
            if (migrationManager.migrateOldStorage(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            identityConfiguration = (IdentityConfiguration) anonymousClass1.L$1;
            amplitude = (Amplitude) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        amplitude.createIdentityContainer(identityConfiguration);
        if (!Intrinsics.areEqual(amplitude.getConfiguration().getOffline(), AndroidNetworkConnectivityCheckerPlugin.INSTANCE.getDisabled())) {
            amplitude.add(new AndroidNetworkConnectivityCheckerPlugin());
        }
        AndroidContextPlugin androidContextPlugin = new AndroidContextPlugin() { // from class: com.amplitude.android.Amplitude.buildInternal.2
            @Override // com.amplitude.android.plugins.AndroidContextPlugin
            protected void setDeviceId(@NotNull String deviceId) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                Amplitude.this.setDeviceIdInternal(deviceId);
            }
        };
        amplitude.androidContextPlugin = androidContextPlugin;
        amplitude.add(androidContextPlugin);
        amplitude.add(new GetAmpliExtrasPlugin());
        amplitude.add(new AndroidLifecyclePlugin(amplitude.activityLifecycleCallbacks));
        amplitude.add(new AnalyticsConnectorIdentityPlugin());
        amplitude.add(new AnalyticsConnectorPlugin());
        amplitude.add(new AmplitudeDestination());
        com.amplitude.core.platform.Timeline timeline = amplitude.getTimeline();
        Intrinsics.checkNotNull(timeline, "null cannot be cast to non-null type com.amplitude.android.Timeline");
        ((Timeline) timeline).start$android_release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.amplitude.android.Amplitude$reset$1, reason: invalid class name and case insensitive filesystem */
    static final class C00901 extends SuspendLambda implements Function2 {
        int label;

        C00901(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Amplitude.this.new C00901(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred<Boolean> deferredIsBuilt = Amplitude.this.isBuilt();
                this.label = 1;
                if (deferredIsBuilt.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AndroidContextPlugin androidContextPlugin = null;
            Amplitude.this.getIdContainer().getIdentityManager().editIdentity().setDeviceId(null).commit();
            AndroidContextPlugin androidContextPlugin2 = Amplitude.this.androidContextPlugin;
            if (androidContextPlugin2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("androidContextPlugin");
            } else {
                androidContextPlugin = androidContextPlugin2;
            }
            com.amplitude.core.Configuration configuration = Amplitude.this.getConfiguration();
            Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
            androidContextPlugin.initializeDeviceId((Configuration) configuration);
            return Unit.INSTANCE;
        }
    }

    @Override // com.amplitude.core.Amplitude
    @NotNull
    public com.amplitude.core.Amplitude reset() {
        setUserId(null);
        BuildersKt.launch$default(getAmplitudeScope(), getAmplitudeDispatcher(), (CoroutineStart) null, new C00901(null), 2, (Object) null);
        return this;
    }

    public final void onEnterForeground(long timestamp) {
        BaseEvent baseEvent = new BaseEvent();
        baseEvent.setEventType(DUMMY_ENTER_FOREGROUND_EVENT);
        baseEvent.setTimestamp(Long.valueOf(timestamp));
        getTimeline().process(baseEvent);
    }

    public final void onExitForeground(long timestamp) {
        BaseEvent baseEvent = new BaseEvent();
        baseEvent.setEventType(DUMMY_EXIT_FOREGROUND_EVENT);
        baseEvent.setTimestamp(Long.valueOf(timestamp));
        getTimeline().process(baseEvent);
        BuildersKt.launch$default(getAmplitudeScope(), getAmplitudeDispatcher(), (CoroutineStart) null, new C00881(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.amplitude.android.Amplitude$onExitForeground$1, reason: invalid class name and case insensitive filesystem */
    static final class C00881 extends SuspendLambda implements Function2 {
        int label;

        C00881(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Amplitude.this.new C00881(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred<Boolean> deferredIsBuilt = Amplitude.this.isBuilt();
                this.label = 1;
                if (deferredIsBuilt.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.amplitude.core.Configuration configuration = Amplitude.this.getConfiguration();
            Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
            if (((Configuration) configuration).getFlushEventsOnClose()) {
                Amplitude.this.flush();
            }
            return Unit.INSTANCE;
        }
    }

    private final void registerShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread() { // from class: com.amplitude.android.Amplitude.registerShutdownHook.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                com.amplitude.core.platform.Timeline timeline = Amplitude.this.getTimeline();
                Intrinsics.checkNotNull(timeline, "null cannot be cast to non-null type com.amplitude.android.Timeline");
                ((Timeline) timeline).stop$android_release();
            }
        });
    }
}
