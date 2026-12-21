package com.adobe.marketing.mobile.internal.eventhub;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.WrapperType;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory;
import com.adobe.marketing.mobile.internal.eventhub.history.EventHistory;
import com.adobe.marketing.mobile.internal.util.MapExtensionsKt;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.EventDataUtils;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EventHub.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 v2\u00020\u0001:\u0001vB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0018J\"\u00107\u001a\u0004\u0018\u0001082\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00182\b\u00109\u001a\u0004\u0018\u00010\u0007J8\u0010:\u001a\u00020\u001e2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00182\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010<2\b\u00109\u001a\u0004\u0018\u00010\u0007J:\u0010=\u001a\u00020\u001e2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00182\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010<2\b\u00109\u001a\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010>\u001a\u00020?2\u0006\u00109\u001a\u00020\u0007J\u0010\u0010@\u001a\u00020?2\u0006\u00109\u001a\u00020\u0007H\u0002J\u0018\u0010A\u001a\u00020?2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0018H\u0002J\u0010\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020DH\u0002J \u0010E\u001a\u00020?2\u000e\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020H0G2\u0006\u0010I\u001a\u00020JH\u0002J\u0019\u0010K\u001a\u0004\u0018\u00010\u00192\b\u00109\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010LJ\u001f\u0010M\u001a\u0004\u0018\u00010\"2\u000e\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020H0GH\u0001¢\u0006\u0002\bNJ\u0012\u0010M\u001a\u0004\u0018\u00010\"2\u0006\u00106\u001a\u00020\u0018H\u0002J2\u0010O\u001a\u0004\u0018\u00010P2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00182\b\u00109\u001a\u0004\u0018\u00010\u00072\u0006\u0010Q\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020SJ\u001a\u0010T\u001a\u0004\u0018\u00010U2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0018H\u0002J\u0006\u0010V\u001a\u00020?J\u0015\u0010W\u001a\u00020?2\u0006\u0010X\u001a\u00020\u001cH\u0000¢\u0006\u0002\bYJ?\u0010Z\u001a\u00020?2\u000e\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020H0G2%\b\u0002\u0010[\u001a\u001f\u0012\u0013\u0012\u00110J¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020?\u0018\u00010\\H\u0007J0\u0010_\u001a\u00020?2\u0014\u0010`\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020H0G0a2\u0010\b\u0002\u0010[\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010bH\u0007J$\u0010c\u001a\u00020?2\u0006\u0010d\u001a\u00020\u00182\u0006\u0010e\u001a\u00020\u00182\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00070gJ$\u0010h\u001a\u00020?2\u0006\u0010i\u001a\u00020\u00072\u0006\u0010j\u001a\u00020k2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00070lJ8\u0010m\u001a\u00020?2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00182\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010<2\u0006\u0010n\u001a\u00020\u0019H\u0002J\u001a\u0010o\u001a\u00020\u00192\u0006\u0010p\u001a\u00020U2\b\u00109\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010q\u001a\u00020?H\u0002J\u0006\u0010r\u001a\u00020?J\u0006\u0010s\u001a\u00020?J9\u0010t\u001a\u00020?2\u000e\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020H0G2!\u0010[\u001a\u001d\u0012\u0013\u0012\u00110J¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020?0\\J?\u0010u\u001a\u00020?2\u000e\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020H0G2%\b\u0002\u0010[\u001a\u001f\u0012\u0013\u0012\u00110J¢\u0006\f\b]\u0012\b\b^\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020?\u0018\u00010\\H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\"0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0002\u001a\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0015\u001a\u0004\b*\u0010+R$\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006w"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;", "", "()V", "_wrapperType", "Lcom/adobe/marketing/mobile/WrapperType;", "dispatchJob", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "Lcom/adobe/marketing/mobile/Event;", "eventDispatcher", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "eventHistory", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "getEventHistory", "()Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "setEventHistory", "(Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;)V", "eventHubExecutor", "Ljava/util/concurrent/ExecutorService;", "getEventHubExecutor", "()Ljava/util/concurrent/ExecutorService;", "eventHubExecutor$delegate", "Lkotlin/Lazy;", "eventNumberMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "eventPreprocessors", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/adobe/marketing/mobile/internal/eventhub/EventPreprocessor;", "hubStarted", "", "lastEventNumber", "Ljava/util/concurrent/atomic/AtomicInteger;", "registeredExtensions", "Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer;", "responseEventListeners", "Lcom/adobe/marketing/mobile/internal/eventhub/ResponseListenerContainer;", "getResponseEventListeners$core_phoneRelease$annotations", "getResponseEventListeners$core_phoneRelease", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "scheduledExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "getScheduledExecutor", "()Ljava/util/concurrent/ScheduledExecutorService;", "scheduledExecutor$delegate", "value", "wrapperType", "getWrapperType", "()Lcom/adobe/marketing/mobile/WrapperType;", "setWrapperType", "(Lcom/adobe/marketing/mobile/WrapperType;)V", "clearSharedState", "sharedStateType", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;", "extensionName", "createPendingSharedState", "Lcom/adobe/marketing/mobile/SharedStateResolver;", TextModalViewModel.CODE_POINT_EVENT, "createSharedState", "state", "", "createSharedStateInternal", "dispatch", "", "dispatchInternal", "dispatchSharedStateEvent", "executeCompletionHandler", "runnable", "Ljava/lang/Runnable;", "extensionPostRegistration", "extensionClass", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", "getEventNumber", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/Integer;", "getExtensionContainer", "getExtensionContainer$core_phoneRelease", "getSharedState", "Lcom/adobe/marketing/mobile/SharedStateResult;", "barrier", AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_RESOLUTION, "Lcom/adobe/marketing/mobile/SharedStateResolution;", "getSharedStateManager", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;", "initializeEventHistory", "registerEventPreprocessor", "eventPreprocessor", "registerEventPreprocessor$core_phoneRelease", "registerExtension", "completion", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "registerExtensions", "extensions", "", "Lkotlin/Function0;", "registerListener", "eventType", "eventSource", "listener", "Lcom/adobe/marketing/mobile/AdobeCallback;", "registerResponseListener", "triggerEvent", "timeoutMS", "", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "resolvePendingSharedState", "version", "resolveSharedStateVersion", "sharedStateManager", "shareEventHubSharedState", "shutdown", "start", "unregisterExtension", "unregisterExtensionInternal", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,922:1\n1855#2,2:923\n288#2,2:926\n1855#2,2:928\n1#3:925\n215#4,2:930\n*S KotlinDebug\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub\n*L\n293#1:923,2\n786#1:926,2\n861#1:928,2\n741#1:930,2\n*E\n"})
public final class EventHub {
    public static final String LOG_TAG = "EventHub";
    private WrapperType _wrapperType;
    private final SerialWorkDispatcher.WorkHandler<Event> dispatchJob;
    private final SerialWorkDispatcher<Event> eventDispatcher;
    private EventHistory eventHistory;
    private boolean hubStarted;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static EventHub shared = new EventHub();

    /* JADX INFO: renamed from: scheduledExecutor$delegate, reason: from kotlin metadata */
    private final Lazy scheduledExecutor = LazyKt.lazy(new Function0<ScheduledExecutorService>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$scheduledExecutor$2
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor();
        }
    });

    /* JADX INFO: renamed from: eventHubExecutor$delegate, reason: from kotlin metadata */
    private final Lazy eventHubExecutor = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$eventHubExecutor$2
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });
    private final ConcurrentHashMap<String, ExtensionContainer> registeredExtensions = new ConcurrentHashMap<>();
    private final ConcurrentLinkedQueue<ResponseListenerContainer> responseEventListeners = new ConcurrentLinkedQueue<>();
    private final ConcurrentLinkedQueue<EventPreprocessor> eventPreprocessors = new ConcurrentLinkedQueue<>();
    private final AtomicInteger lastEventNumber = new AtomicInteger(0);
    private final ConcurrentHashMap<String, Integer> eventNumberMap = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: EventHub.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SharedStateResolution.values().length];
            try {
                iArr[SharedStateResolution.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SharedStateResolution.LAST_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getResponseEventListeners$core_phoneRelease$annotations() {
    }

    @JvmOverloads
    public final void registerExtension(Class<? extends Extension> cls) {
        Intrinsics.checkNotNullParameter(cls, "extensionClass");
        registerExtension$default(this, cls, null, 2, null);
    }

    @JvmOverloads
    public final void registerExtensions(Set<? extends Class<? extends Extension>> set) {
        Intrinsics.checkNotNullParameter(set, "extensions");
        registerExtensions$default(this, set, null, 2, null);
    }

    public EventHub() {
        EventHub$dispatchJob$1 eventHub$dispatchJob$1 = new EventHub$dispatchJob$1(this);
        this.dispatchJob = eventHub$dispatchJob$1;
        this.eventDispatcher = new SerialWorkDispatcher<>("EventHub", eventHub$dispatchJob$1);
        registerExtension$default(this, EventHubPlaceholderExtension.class, null, 2, null);
        this._wrapperType = WrapperType.NONE;
    }

    /* JADX INFO: compiled from: EventHub.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHub$Companion;", "", "()V", "LOG_TAG", "", "shared", "Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;", "getShared", "()Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;", "setShared", "(Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EventHub getShared() {
            return EventHub.shared;
        }

        public final void setShared(EventHub eventHub) {
            Intrinsics.checkNotNullParameter(eventHub, "<set-?>");
            EventHub.shared = eventHub;
        }
    }

    private final ScheduledExecutorService getScheduledExecutor() {
        Object value = this.scheduledExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-scheduledExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService getEventHubExecutor() {
        Object value = this.eventHubExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-eventHubExecutor>(...)");
        return (ExecutorService) value;
    }

    public final ConcurrentLinkedQueue<ResponseListenerContainer> getResponseEventListeners$core_phoneRelease() {
        return this.responseEventListeners;
    }

    public final EventHistory getEventHistory() {
        return this.eventHistory;
    }

    public final void setEventHistory(EventHistory eventHistory) {
        this.eventHistory = eventHistory;
    }

    public final WrapperType getWrapperType() {
        Object obj = getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub._get_wrapperType_$lambda$0(this.f$0);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "eventHubExecutor.submit(…    }\n            ).get()");
        return (WrapperType) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WrapperType _get_wrapperType_$lambda$0(EventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        return eventHub._wrapperType;
    }

    public final void setWrapperType(final WrapperType wrapperType) {
        Intrinsics.checkNotNullParameter(wrapperType, "value");
        getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub._set_wrapperType_$lambda$1(this.f$0, wrapperType);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _set_wrapperType_$lambda$1(EventHub eventHub, WrapperType wrapperType) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(wrapperType, "$value");
        if (eventHub.hubStarted) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Wrapper type can not be set after EventHub starts processing events", new Object[0]);
            return Unit.INSTANCE;
        }
        eventHub._wrapperType = wrapperType;
        Log.debug(CoreConstants.LOG_TAG, "EventHub", "Wrapper type set to " + wrapperType, new Object[0]);
        return Unit.INSTANCE;
    }

    public final void initializeEventHistory() {
        AndroidEventHistory androidEventHistory;
        if (this.eventHistory != null) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Event history is already initialized", new Object[0]);
            return;
        }
        try {
            androidEventHistory = new AndroidEventHistory();
        } catch (Exception e) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Event history initialization failed with exception " + e.getMessage(), new Object[0]);
            androidEventHistory = null;
        }
        this.eventHistory = androidEventHistory;
    }

    public final void start() {
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.start$lambda$2(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$2(EventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        eventHub.hubStarted = true;
        eventHub.eventDispatcher.start();
        eventHub.shareEventHubSharedState();
        Log.trace(CoreConstants.LOG_TAG, "EventHub", "EventHub started. Will begin processing events", new Object[0]);
    }

    public final void dispatch(final Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.dispatch$lambda$3(this.f$0, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatch$lambda$3(EventHub eventHub, Event event) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        eventHub.dispatchInternal(event);
    }

    private final void dispatchInternal(Event event) {
        int iIncrementAndGet = this.lastEventNumber.incrementAndGet();
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.eventNumberMap;
        String uniqueIdentifier = event.getUniqueIdentifier();
        Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "event.uniqueIdentifier");
        concurrentHashMap.put(uniqueIdentifier, Integer.valueOf(iIncrementAndGet));
        if (!this.eventDispatcher.offer(event)) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Failed to dispatch event #" + iIncrementAndGet + " - (" + event + ')', new Object[0]);
        }
        if (Log.getLogLevel().compareTo(LoggingMode.DEBUG) >= 0) {
            Log.debug(CoreConstants.LOG_TAG, "EventHub", "Dispatching Event #" + iIncrementAndGet + " - (" + event + ')', new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void registerExtensions$default(EventHub eventHub, Set set, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        eventHub.registerExtensions(set, function0);
    }

    @JvmOverloads
    public final void registerExtensions(Set<? extends Class<? extends Extension>> extensions, Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator<T> it = extensions.iterator();
        while (it.hasNext()) {
            registerExtension((Class) it.next(), new EventHub$registerExtensions$1$1(atomicInteger, extensions, this, completion));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void registerExtension$default(EventHub eventHub, Class cls, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        eventHub.registerExtension(cls, function1);
    }

    @JvmOverloads
    public final void registerExtension(final Class<? extends Extension> extensionClass, final Function1<? super EventHubError, Unit> completion) {
        Intrinsics.checkNotNullParameter(extensionClass, "extensionClass");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.registerExtension$lambda$7(extensionClass, this, completion);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerExtension$lambda$7(Class cls, EventHub eventHub, final Function1 function1) {
        Intrinsics.checkNotNullParameter(cls, "$extensionClass");
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        String extensionTypeName = ExtensionExtKt.getExtensionTypeName(cls);
        if (eventHub.registeredExtensions.containsKey(extensionTypeName)) {
            if (function1 != null) {
                eventHub.executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventHub.registerExtension$lambda$7$lambda$6$lambda$5(function1);
                    }
                });
            }
        } else {
            ExtensionContainer extensionContainer = new ExtensionContainer(cls, new EventHub$registerExtension$1$container$1(eventHub, function1, cls));
            ConcurrentHashMap<String, ExtensionContainer> concurrentHashMap = eventHub.registeredExtensions;
            Intrinsics.checkNotNullExpressionValue(extensionTypeName, "extensionTypeName");
            concurrentHashMap.put(extensionTypeName, extensionContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerExtension$lambda$7$lambda$6$lambda$5(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "$it");
        function1.invoke(EventHubError.DuplicateExtensionName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void extensionPostRegistration(Class<? extends Extension> extensionClass, EventHubError error) {
        if (error != EventHubError.None) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Extension " + extensionClass + " registration failed with error " + error, new Object[0]);
            unregisterExtensionInternal$default(this, extensionClass, null, 2, null);
            return;
        }
        Log.trace(CoreConstants.LOG_TAG, "EventHub", "Extension " + extensionClass + " registered successfully", new Object[0]);
        shareEventHubSharedState();
    }

    public final void unregisterExtension(final Class<? extends Extension> extensionClass, final Function1<? super EventHubError, Unit> completion) {
        Intrinsics.checkNotNullParameter(extensionClass, "extensionClass");
        Intrinsics.checkNotNullParameter(completion, "completion");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.unregisterExtension$lambda$8(this.f$0, extensionClass, completion);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterExtension$lambda$8(EventHub eventHub, Class cls, Function1 function1) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(cls, "$extensionClass");
        Intrinsics.checkNotNullParameter(function1, "$completion");
        eventHub.unregisterExtensionInternal(cls, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void unregisterExtensionInternal$default(EventHub eventHub, Class cls, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        eventHub.unregisterExtensionInternal(cls, function1);
    }

    private final void unregisterExtensionInternal(Class<? extends Extension> extensionClass, final Function1<? super EventHubError, Unit> completion) {
        final EventHubError eventHubError;
        ExtensionContainer extensionContainerRemove = this.registeredExtensions.remove(ExtensionExtKt.getExtensionTypeName(extensionClass));
        if (extensionContainerRemove != null) {
            extensionContainerRemove.shutdown();
            shareEventHubSharedState();
            Log.trace(CoreConstants.LOG_TAG, "EventHub", "Extension " + extensionClass + " unregistered successfully", new Object[0]);
            eventHubError = EventHubError.None;
        } else {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Extension " + extensionClass + " unregistration failed as extension was not registered", new Object[0]);
            eventHubError = EventHubError.ExtensionNotRegistered;
        }
        executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.unregisterExtensionInternal$lambda$10$lambda$9(completion, eventHubError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterExtensionInternal$lambda$10$lambda$9(Function1 function1, EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHubError, "$error");
        if (function1 != null) {
            function1.invoke(eventHubError);
        }
    }

    public final void registerResponseListener(final Event triggerEvent, final long timeoutMS, final AdobeCallbackWithError<Event> listener) {
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.registerResponseListener$lambda$12(triggerEvent, timeoutMS, this, listener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerResponseListener$lambda$12(Event event, long j, final EventHub eventHub, final AdobeCallbackWithError adobeCallbackWithError) {
        Intrinsics.checkNotNullParameter(event, "$triggerEvent");
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "$listener");
        final String uniqueIdentifier = event.getUniqueIdentifier();
        if (j == Long.MAX_VALUE) {
            ConcurrentLinkedQueue<ResponseListenerContainer> concurrentLinkedQueue = eventHub.responseEventListeners;
            Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "triggerEventId");
            concurrentLinkedQueue.add(new ResponseListenerContainer(uniqueIdentifier, null, adobeCallbackWithError));
        } else {
            ScheduledFuture scheduledFutureSchedule = eventHub.getScheduledExecutor().schedule(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda19
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return EventHub.registerResponseListener$lambda$12$lambda$11(this.f$0, adobeCallbackWithError, uniqueIdentifier);
                }
            }, j, TimeUnit.MILLISECONDS);
            ConcurrentLinkedQueue<ResponseListenerContainer> concurrentLinkedQueue2 = eventHub.responseEventListeners;
            Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "triggerEventId");
            concurrentLinkedQueue2.add(new ResponseListenerContainer(uniqueIdentifier, scheduledFutureSchedule, adobeCallbackWithError));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerResponseListener$lambda$12$lambda$11(EventHub eventHub, AdobeCallbackWithError adobeCallbackWithError, final String str) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "$listener");
        EventHubKt.filterRemove(eventHub.responseEventListeners, new Function1<ResponseListenerContainer, Boolean>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerResponseListener$1$timeoutCallable$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Boolean invoke(ResponseListenerContainer responseListenerContainer) {
                return Boolean.valueOf(Intrinsics.areEqual(responseListenerContainer.getTriggerEventId(), str));
            }
        });
        try {
            adobeCallbackWithError.fail(AdobeError.CALLBACK_TIMEOUT);
        } catch (Exception e) {
            Log.debug(CoreConstants.LOG_TAG, "EventHub", "Exception thrown from ResponseListener - " + e, new Object[0]);
        }
        return Unit.INSTANCE;
    }

    public final void registerListener(final String eventType, final String eventSource, final AdobeCallback<Event> listener) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.registerListener$lambda$14(this.f$0, eventType, eventSource, listener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerListener$lambda$14(EventHub eventHub, String str, String str2, final AdobeCallback adobeCallback) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(str, "$eventType");
        Intrinsics.checkNotNullParameter(str2, "$eventSource");
        Intrinsics.checkNotNullParameter(adobeCallback, "$listener");
        ExtensionContainer extensionContainer$core_phoneRelease = eventHub.getExtensionContainer$core_phoneRelease(EventHubPlaceholderExtension.class);
        if (extensionContainer$core_phoneRelease != null) {
            extensionContainer$core_phoneRelease.registerEventListener(str, str2, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda12
                @Override // com.adobe.marketing.mobile.ExtensionEventListener
                public final void hear(Event event) {
                    EventHub.registerListener$lambda$14$lambda$13(adobeCallback, event);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerListener$lambda$14$lambda$13(AdobeCallback adobeCallback, Event event) {
        Intrinsics.checkNotNullParameter(adobeCallback, "$listener");
        Intrinsics.checkNotNullParameter(event, "it");
        adobeCallback.call(event);
    }

    public final void registerEventPreprocessor$core_phoneRelease(EventPreprocessor eventPreprocessor) {
        Intrinsics.checkNotNullParameter(eventPreprocessor, "eventPreprocessor");
        if (this.eventPreprocessors.contains(eventPreprocessor)) {
            return;
        }
        this.eventPreprocessors.add(eventPreprocessor);
    }

    public final boolean createSharedState(final SharedStateType sharedStateType, final String extensionName, Map<String, Object> state, final Event event) throws ExecutionException, InterruptedException {
        final Map mapImmutableClone;
        Intrinsics.checkNotNullParameter(sharedStateType, "sharedStateType");
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        try {
            mapImmutableClone = EventDataUtils.immutableClone(state);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Creating ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension ");
            sb.append(extensionName);
            sb.append(" at event ");
            sb.append(event != null ? event.getUniqueIdentifier() : null);
            sb.append(" with null - Cloning state failed with exception ");
            sb.append(e);
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            mapImmutableClone = null;
        }
        Object obj = getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.createSharedState$lambda$15(this.f$0, sharedStateType, extensionName, mapImmutableClone, event);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "eventHubExecutor.submit(callable).get()");
        return ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean createSharedState$lambda$15(EventHub eventHub, SharedStateType sharedStateType, String str, Map map, Event event) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(sharedStateType, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        return Boolean.valueOf(eventHub.createSharedStateInternal(sharedStateType, str, map, event));
    }

    private final boolean createSharedStateInternal(SharedStateType sharedStateType, String extensionName, Map<String, Object> state, Event event) {
        SharedStateManager sharedStateManager = getSharedStateManager(sharedStateType, extensionName);
        if (sharedStateManager == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Create ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension \"");
            sb.append(extensionName);
            sb.append("\" for event ");
            sb.append(event != null ? event.getUniqueIdentifier() : null);
            sb.append(" failed - SharedStateManager is null");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            return false;
        }
        int iResolveSharedStateVersion = resolveSharedStateVersion(sharedStateManager, event);
        boolean state2 = sharedStateManager.setState(iResolveSharedStateVersion, state);
        if (!state2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Create ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for extension \"");
            sb2.append(extensionName);
            sb2.append("\" for event ");
            sb2.append(event != null ? event.getUniqueIdentifier() : null);
            sb2.append(" failed - SharedStateManager failed");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
            return state2;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Created ");
        sb3.append(sharedStateType);
        sb3.append(" shared state for extension \"");
        sb3.append(extensionName);
        sb3.append("\" with version ");
        sb3.append(iResolveSharedStateVersion);
        sb3.append(" and data ");
        sb3.append(state != null ? MapExtensionsKt.prettify(state) : null);
        Log.debug(CoreConstants.LOG_TAG, "EventHub", sb3.toString(), new Object[0]);
        dispatchSharedStateEvent(sharedStateType, extensionName);
        return state2;
    }

    public final SharedStateResolver createPendingSharedState(final SharedStateType sharedStateType, final String extensionName, final Event event) {
        Intrinsics.checkNotNullParameter(sharedStateType, "sharedStateType");
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        return (SharedStateResolver) getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda13
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.createPendingSharedState$lambda$19(this.f$0, sharedStateType, extensionName, event);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedStateResolver createPendingSharedState$lambda$19(final EventHub eventHub, final SharedStateType sharedStateType, final String str, Event event) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(sharedStateType, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Create pending ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension \"");
            sb.append(str);
            sb.append("\" for event ");
            sb.append(event != null ? event.getUniqueIdentifier() : null);
            sb.append(" failed - SharedStateManager is null");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            return null;
        }
        final int iResolveSharedStateVersion = eventHub.resolveSharedStateVersion(sharedStateManager, event);
        if (!sharedStateManager.setPendingState(iResolveSharedStateVersion)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Create pending ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for extension \"");
            sb2.append(str);
            sb2.append("\" for event ");
            sb2.append(event != null ? event.getUniqueIdentifier() : null);
            sb2.append(" failed - SharedStateManager failed");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
            return null;
        }
        Log.debug(CoreConstants.LOG_TAG, "EventHub", "Created pending " + sharedStateType + " shared state for extension \"" + str + "\" with version " + iResolveSharedStateVersion, new Object[0]);
        return new SharedStateResolver() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda14
            @Override // com.adobe.marketing.mobile.SharedStateResolver
            public final void resolve(Map map) throws ExecutionException, InterruptedException {
                EventHub.createPendingSharedState$lambda$19$lambda$18(this.f$0, sharedStateType, str, iResolveSharedStateVersion, map);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPendingSharedState$lambda$19$lambda$18(EventHub eventHub, SharedStateType sharedStateType, String str, int i, Map map) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(sharedStateType, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        eventHub.resolvePendingSharedState(sharedStateType, str, map, i);
    }

    private final void resolvePendingSharedState(final SharedStateType sharedStateType, final String extensionName, Map<String, Object> state, final int version) throws ExecutionException, InterruptedException {
        Map mapImmutableClone;
        try {
            mapImmutableClone = EventDataUtils.immutableClone(state);
        } catch (Exception e) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Resolving pending " + sharedStateType + " shared state for extension \"" + extensionName + "\" and version " + version + " with null - Clone failed with exception " + e, new Object[0]);
            mapImmutableClone = null;
        }
        final Map map = mapImmutableClone;
        getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.resolvePendingSharedState$lambda$21(this.f$0, sharedStateType, extensionName, version, map);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resolvePendingSharedState$lambda$21(EventHub eventHub, SharedStateType sharedStateType, String str, int i, Map map) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(sharedStateType, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Resolve pending " + sharedStateType + " shared state for extension \"" + str + "\" and version " + i + " failed - SharedStateManager is null", new Object[0]);
            return Unit.INSTANCE;
        }
        if (!sharedStateManager.updatePendingState(i, map)) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Resolve pending " + sharedStateType + " shared state for extension \"" + str + "\" and version " + i + " failed - SharedStateManager failed", new Object[0]);
            return Unit.INSTANCE;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Resolved pending ");
        sb.append(sharedStateType);
        sb.append(" shared state for \"");
        sb.append(str);
        sb.append("\" and version ");
        sb.append(i);
        sb.append(" with data ");
        sb.append(map != null ? MapExtensionsKt.prettify(map) : null);
        Log.debug(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
        eventHub.dispatchSharedStateEvent(sharedStateType, str);
        return Unit.INSTANCE;
    }

    public final SharedStateResult getSharedState(final SharedStateType sharedStateType, final String extensionName, final Event event, final boolean barrier, final SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(sharedStateType, "sharedStateType");
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Intrinsics.checkNotNullParameter(resolution, AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_RESOLUTION);
        return (SharedStateResult) getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda16
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.getSharedState$lambda$24(this.f$0, extensionName, sharedStateType, event, resolution, barrier);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final SharedStateResult getSharedState$lambda$24(EventHub eventHub, String str, SharedStateType sharedStateType, Event event, SharedStateResolution sharedStateResolution, boolean z) throws NoWhenBranchMatchedException {
        SharedStateResult sharedStateResultResolve;
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        Intrinsics.checkNotNullParameter(sharedStateType, "$sharedStateType");
        Intrinsics.checkNotNullParameter(sharedStateResolution, "$resolution");
        ExtensionContainer extensionContainer = eventHub.getExtensionContainer(str);
        if (extensionContainer == null) {
            Log.debug(CoreConstants.LOG_TAG, "EventHub", "Unable to retrieve " + sharedStateType + " shared state for \"" + str + "\". No such extension is registered.", new Object[0]);
            return null;
        }
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Unable to retrieve " + sharedStateType + " shared state for \"" + str + "\". SharedStateManager is null", new Object[0]);
            return null;
        }
        Integer eventNumber = eventHub.getEventNumber(event);
        int iIntValue = eventNumber != null ? eventNumber.intValue() : SharedStateManager.VERSION_LATEST;
        int i = WhenMappings.$EnumSwitchMapping$0[sharedStateResolution.ordinal()];
        if (i == 1) {
            sharedStateResultResolve = sharedStateManager.resolve(iIntValue);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sharedStateResultResolve = sharedStateManager.resolveLastSet(iIntValue);
        }
        Integer eventNumber2 = eventHub.getEventNumber(extensionContainer.getLastProcessedEvent());
        return (z && !(event == null || (eventNumber2 != null ? eventNumber2.intValue() : 0) > iIntValue - 1) && sharedStateResultResolve.getStatus() == SharedStateStatus.SET) ? new SharedStateResult(SharedStateStatus.PENDING, sharedStateResultResolve.getValue()) : sharedStateResultResolve;
    }

    public final boolean clearSharedState(final SharedStateType sharedStateType, final String extensionName) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(sharedStateType, "sharedStateType");
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Object obj = getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda11
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.clearSharedState$lambda$26(this.f$0, sharedStateType, extensionName);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "eventHubExecutor.submit(callable).get()");
        return ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean clearSharedState$lambda$26(EventHub eventHub, SharedStateType sharedStateType, String str) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(sharedStateType, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Clear " + sharedStateType + " shared state for extension \"" + str + "\" failed - SharedStateManager is null", new Object[0]);
            return Boolean.FALSE;
        }
        sharedStateManager.clear();
        Log.warning(CoreConstants.LOG_TAG, "EventHub", "Cleared " + sharedStateType + " shared state for extension \"" + str + '\"', new Object[0]);
        return Boolean.TRUE;
    }

    public final void shutdown() {
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.shutdown$lambda$28(this.f$0);
            }
        });
        getEventHubExecutor().shutdown();
        getScheduledExecutor().shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shutdown$lambda$28(EventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        eventHub.eventDispatcher.shutdown();
        Iterator<Map.Entry<String, ExtensionContainer>> it = eventHub.registeredExtensions.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().shutdown();
        }
        eventHub.registeredExtensions.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer getEventNumber(Event event) {
        if (event == null) {
            return null;
        }
        return this.eventNumberMap.get(event.getUniqueIdentifier());
    }

    public final ExtensionContainer getExtensionContainer$core_phoneRelease(Class<? extends Extension> extensionClass) {
        Intrinsics.checkNotNullParameter(extensionClass, "extensionClass");
        return this.registeredExtensions.get(ExtensionExtKt.getExtensionTypeName(extensionClass));
    }

    private final ExtensionContainer getExtensionContainer(String extensionName) {
        Object next;
        String sharedStateName;
        Set<Map.Entry<String, ExtensionContainer>> setEntrySet = this.registeredExtensions.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "registeredExtensions.entries");
        Iterator<T> it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            sharedStateName = ((ExtensionContainer) ((Map.Entry) next).getValue()).getSharedStateName();
        } while (!(sharedStateName != null ? StringsKt.equals(sharedStateName, extensionName, true) : false));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (ExtensionContainer) entry.getValue();
        }
        return null;
    }

    private final SharedStateManager getSharedStateManager(SharedStateType sharedStateType, String extensionName) {
        SharedStateManager sharedStateManager;
        ExtensionContainer extensionContainer = getExtensionContainer(extensionName);
        if (extensionContainer == null || (sharedStateManager = extensionContainer.getSharedStateManager(sharedStateType)) == null) {
            return null;
        }
        return sharedStateManager;
    }

    private final int resolveSharedStateVersion(SharedStateManager sharedStateManager, Event event) {
        if (event != null) {
            Integer eventNumber = getEventNumber(event);
            if (eventNumber != null) {
                return eventNumber.intValue();
            }
            return 0;
        }
        if (sharedStateManager.isEmpty()) {
            return 0;
        }
        return this.lastEventNumber.incrementAndGet();
    }

    private final void dispatchSharedStateEvent(SharedStateType sharedStateType, String extensionName) {
        Event eventBuild = new Event.Builder(sharedStateType == SharedStateType.STANDARD ? "Shared state change" : "Shared state change (XDM)", EventType.HUB, EventSource.SHARED_STATE).setEventData(MapsKt.mapOf(TuplesKt.to("stateowner", extensionName))).build();
        Intrinsics.checkNotNullExpressionValue(eventBuild, TextModalViewModel.CODE_POINT_EVENT);
        dispatchInternal(eventBuild);
    }

    private final void shareEventHubSharedState() {
        if (this.hubStarted) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Collection<ExtensionContainer> collectionValues = this.registeredExtensions.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "registeredExtensions.values");
            for (ExtensionContainer extensionContainer : collectionValues) {
                String sharedStateName = extensionContainer.getSharedStateName();
                if (sharedStateName != null && !Intrinsics.areEqual(sharedStateName, "com.adobe.module.eventhub")) {
                    Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("friendlyName", extensionContainer.getFriendlyName()), TuplesKt.to("version", extensionContainer.getVersion())});
                    Map<String, String> metadata = extensionContainer.getMetadata();
                    if (metadata != null) {
                        mapMutableMapOf.put("metadata", metadata);
                    }
                    linkedHashMap.put(sharedStateName, mapMutableMapOf);
                }
            }
            createSharedStateInternal(SharedStateType.STANDARD, "com.adobe.module.eventhub", EventDataUtils.immutableClone(MapsKt.mapOf(new Pair[]{TuplesKt.to("version", "3.3.1"), TuplesKt.to(EventHubConstants.EventDataKeys.WRAPPER, MapsKt.mapOf(new Pair[]{TuplesKt.to("type", this._wrapperType.getWrapperTag()), TuplesKt.to("friendlyName", this._wrapperType.getFriendlyName())})), TuplesKt.to("extensions", linkedHashMap)})), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeCompletionHandler(final Runnable runnable) {
        getScheduledExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.executeCompletionHandler$lambda$34(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeCompletionHandler$lambda$34(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        try {
            runnable.run();
        } catch (Exception e) {
            Log.debug(CoreConstants.LOG_TAG, "EventHub", "Exception thrown from callback - " + e, new Object[0]);
        }
    }
}
