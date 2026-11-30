package com.adobe.marketing.mobile;

import android.app.Application;
import android.os.UserManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.adobe.marketing.mobile.internal.eventhub.EventHub;
import com.adobe.marketing.mobile.internal.migration.V4Migrator;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.internal.context.App;
import com.go.disney.disneycruise.onboard.model.TransactionalPin;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jivesoftware.smackx.workgroup.packet.UserID;

/* JADX INFO: compiled from: MobileCoreInitializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\u0010\u000eJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001eJ.\u0010\u001f\u001a\u00020\u00182\u0018\u0010 \u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020#\u0018\u00010\"\u0018\u00010!2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001eJ\b\u0010$\u001a\u00020\u0018H\u0007J\u000e\u0010%\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\b\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/adobe/marketing/mobile/MobileCoreInitializer;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "mainDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "extensionDiscovery", "Lcom/adobe/marketing/mobile/ExtensionDiscovery;", "isUserUnlocked", "Lkotlin/Function1;", "Landroid/app/Application;", "", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Landroidx/lifecycle/LifecycleOwner;Lcom/adobe/marketing/mobile/ExtensionDiscovery;Lkotlin/jvm/functions/Function1;)V", "initializeCalled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isUserUnlocked$1", "lifecycleObserver", "Landroidx/lifecycle/DefaultLifecycleObserver;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "setApplicationCalled", "handleAndroid8BugWorkaround", "", "initialize", "application", "initOptions", "Lcom/adobe/marketing/mobile/InitOptions;", "completionCallback", "Lcom/adobe/marketing/mobile/AdobeCallback;", "registerExtensions", "extensions", "", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", TransactionalPin.RESET, "setApplication", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileCoreInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,240:1\n49#2,4:241\n*S KotlinDebug\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer\n*L\n52#1:241,4\n*E\n"})
public final class MobileCoreInitializer {

    @JvmField
    public static MobileCoreInitializer INSTANCE = null;
    public static final String LOG_TAG = "MobileCoreInitializer";
    private static final CoroutineExceptionHandler exceptionHandler;
    private static final Function1<Application, Boolean> isUserUnlocked;
    private final ExtensionDiscovery extensionDiscovery;
    private final AtomicBoolean initializeCalled;

    /* JADX INFO: renamed from: isUserUnlocked$1, reason: from kotlin metadata */
    private final Function1<Application, Boolean> isUserUnlocked;
    private DefaultLifecycleObserver lifecycleObserver;
    private final LifecycleOwner lifecycleOwner;
    private final CoroutineDispatcher mainDispatcher;
    private final Mutex mutex;
    private final CoroutineScope scope;
    private final AtomicBoolean setApplicationCalled;

    private final void handleAndroid8BugWorkaround() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileCoreInitializer(CoroutineScope scope, CoroutineDispatcher mainDispatcher, LifecycleOwner lifecycleOwner, ExtensionDiscovery extensionDiscovery, Function1<? super Application, Boolean> isUserUnlocked2) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(extensionDiscovery, "extensionDiscovery");
        Intrinsics.checkNotNullParameter(isUserUnlocked2, "isUserUnlocked");
        this.scope = scope;
        this.mainDispatcher = mainDispatcher;
        this.lifecycleOwner = lifecycleOwner;
        this.extensionDiscovery = extensionDiscovery;
        this.isUserUnlocked = isUserUnlocked2;
        this.setApplicationCalled = new AtomicBoolean(false);
        this.initializeCalled = new AtomicBoolean(false);
        this.mutex = MutexKt.Mutex$default(false, 1, null);
    }

    public final void initialize(Application application, InitOptions initOptions, AdobeCallback<?> completionCallback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(initOptions, "initOptions");
        if (this.initializeCalled.getAndSet(true)) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "initialize failed - ignoring as it was already called.", new Object[0]);
            return;
        }
        setApplication(application);
        ConfigType config = initOptions.getConfig();
        if (config instanceof ConfigType.AppID) {
            MobileCore.configureWithAppID(((ConfigType.AppID) config).getAppID());
        } else if (config instanceof ConfigType.FileInPath) {
            MobileCore.configureWithFileInPath(((ConfigType.FileInPath) config).getFilePath());
        } else if (config instanceof ConfigType.FileInAssets) {
            MobileCore.configureWithFileInAssets(((ConfigType.FileInAssets) config).getFilePath());
        }
        if (initOptions.getLifecycleAutomaticTrackingEnabled()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, this.mainDispatcher, null, new AnonymousClass1(initOptions, null), 2, null);
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(application, completionCallback, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: MobileCoreInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$initialize$1", f = "MobileCoreInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InitOptions $initOptions;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InitOptions initOptions, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$initOptions = initOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new AnonymousClass1(this.$initOptions, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileCoreInitializer mobileCoreInitializer = MobileCoreInitializer.this;
            LifecycleTracker lifecycleTracker = new LifecycleTracker(this.$initOptions.getLifecycleAdditionalContextData());
            MobileCoreInitializer.this.lifecycleOwner.getLifecycle().addObserver(lifecycleTracker);
            mobileCoreInitializer.lifecycleObserver = lifecycleTracker;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$initialize$2, reason: invalid class name */
    /* JADX INFO: compiled from: MobileCoreInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$initialize$2", f = "MobileCoreInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Application $application;
        final /* synthetic */ AdobeCallback<?> $completionCallback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Application application, AdobeCallback<?> adobeCallback, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$application = application;
            this.$completionCallback = adobeCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new AnonymousClass2(this.$application, this.$completionCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MobileCoreInitializer.this.registerExtensions(MobileCoreInitializer.this.extensionDiscovery.getExtensions(this.$application), this.$completionCallback);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void setApplication(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (!this.isUserUnlocked.invoke(application).booleanValue()) {
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, "setApplication failed - device is in direct boot mode, SDK will not be initialized.", new Object[0]);
            return;
        }
        handleAndroid8BugWorkaround();
        if (this.setApplicationCalled.getAndSet(true)) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "setApplication failed - ignoring as setApplication was already called.", new Object[0]);
            return;
        }
        ServiceProvider.getInstance().getAppContextService().setApplication(application);
        App.INSTANCE.registerActivityLifecycleCallbacks(new LaunchInfoCollector());
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09141(null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$setApplication$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MobileCoreInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$setApplication$1", f = "MobileCoreInitializer.kt", i = {0}, l = {246}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMobileCoreInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$setApplication$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,240:1\n107#2,10:241\n*S KotlinDebug\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$setApplication$1\n*L\n163#1:241,10\n*E\n"})
    static final class C09141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C09141(Continuation<? super C09141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new C09141(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = MobileCoreInitializer.this.mutex;
                this.L$0 = mutex2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                try {
                    new V4Migrator().migrate();
                } catch (Exception e) {
                    Log.error(CoreConstants.LOG_TAG, MobileCoreInitializer.LOG_TAG, "Migration from V4 SDK failed with error - " + e.getLocalizedMessage(), new Object[0]);
                }
                EventHub.INSTANCE.getShared().initializeEventHistory();
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    public final void registerExtensions(List<? extends Class<? extends Extension>> extensions, AdobeCallback<?> completionCallback) {
        List listFilterNotNull;
        if (!this.setApplicationCalled.get()) {
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, "Failed to registerExtensions - setApplication not called", new Object[0]);
            return;
        }
        Set setMutableSetOf = SetsKt.mutableSetOf(ConfigurationExtension.class);
        if (extensions != null && (listFilterNotNull = CollectionsKt.filterNotNull(extensions)) != null) {
            setMutableSetOf.addAll(listFilterNotNull);
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09132(setMutableSetOf, completionCallback, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MobileCoreInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2", f = "MobileCoreInitializer.kt", i = {0}, l = {246}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMobileCoreInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$registerExtensions$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,240:1\n107#2,10:241\n*S KotlinDebug\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$registerExtensions$2\n*L\n192#1:241,10\n*E\n"})
    static final class C09132 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdobeCallback<?> $completionCallback;
        final /* synthetic */ Set<Class<? extends Extension>> $extensionsToRegister;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09132(Set<Class<? extends Extension>> set, AdobeCallback<?> adobeCallback, Continuation<? super C09132> continuation) {
            super(2, continuation);
            this.$extensionsToRegister = set;
            this.$completionCallback = adobeCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new C09132(this.$extensionsToRegister, this.$completionCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set<Class<? extends Extension>> set;
            Mutex mutex;
            final AdobeCallback<?> adobeCallback;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = MobileCoreInitializer.this.mutex;
                set = this.$extensionsToRegister;
                AdobeCallback<?> adobeCallback2 = this.$completionCallback;
                this.L$0 = mutex2;
                this.L$1 = set;
                this.L$2 = adobeCallback2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                adobeCallback = adobeCallback2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adobeCallback = (AdobeCallback) this.L$2;
                set = (Set) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                EventHub.INSTANCE.getShared().registerExtensions(set, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        AdobeCallback<?> adobeCallback3 = adobeCallback;
                        if (adobeCallback3 != null) {
                            adobeCallback3.call(null);
                        }
                    }
                });
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    public final void reset() {
        DefaultLifecycleObserver defaultLifecycleObserver = this.lifecycleObserver;
        if (defaultLifecycleObserver != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, this.mainDispatcher, null, new MobileCoreInitializer$reset$1$1(this, defaultLifecycleObserver, null), 2, null);
        }
        this.setApplicationCalled.set(false);
        this.initializeCalled.set(false);
    }

    static {
        MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1 mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1 = new MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE);
        exceptionHandler = mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1;
        MobileCoreInitializer$Companion$isUserUnlocked$1 mobileCoreInitializer$Companion$isUserUnlocked$1 = new Function1<Application, Boolean>() { // from class: com.adobe.marketing.mobile.MobileCoreInitializer$Companion$isUserUnlocked$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                Object systemService = application.getSystemService(UserID.ELEMENT_NAME);
                UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                return Boolean.valueOf(userManager != null ? userManager.isUserUnlocked() : true);
            }
        };
        isUserUnlocked = mobileCoreInitializer$Companion$isUserUnlocked$1;
        INSTANCE = new MobileCoreInitializer(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)).plus(mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1)), Dispatchers.getMain().getImmediate(), ProcessLifecycleOwner.INSTANCE.get(), new ExtensionDiscovery(), mobileCoreInitializer$Companion$isUserUnlocked$1);
    }
}
