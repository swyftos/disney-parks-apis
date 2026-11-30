package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.EventHistoryResultHandler;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.eventhub.history.EventHistory;
import com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExtensionContainer.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 X2\u00020\u0001:\u0001XB)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\tJ\u0014\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010\fH\u0016J\u0014\u00100\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010\fH\u0016J(\u00101\u001a\u00020\b2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u000104032\b\u0010/\u001a\u0004\u0018\u00010\fH\u0016J(\u00105\u001a\u00020\b2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u000104032\b\u0010/\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u00106\u001a\u00020\b2\u0006\u0010/\u001a\u00020\fH\u0016J9\u00107\u001a\u00020\b2\u000e\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020:092\u0006\u0010;\u001a\u00020<2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>090=H\u0016¢\u0006\u0002\u0010?J3\u00107\u001a\u00020\b2\u000e\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020:092\u0006\u0010;\u001a\u00020<2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AH\u0017¢\u0006\u0002\u0010CJ,\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020\u00182\b\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010G\u001a\u00020<2\u0006\u0010H\u001a\u00020IH\u0016J\u0010\u0010J\u001a\u0004\u0018\u00010'2\u0006\u0010K\u001a\u00020&J\b\u0010L\u001a\u00020\u0018H\u0002J,\u0010M\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020\u00182\b\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010G\u001a\u00020<2\u0006\u0010H\u001a\u00020IH\u0016J\u001e\u0010N\u001a\u00020\b2\u0006\u0010/\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020<0=H\u0016J \u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020\u00182\u0006\u0010R\u001a\u00020SH\u0016J\u0006\u0010T\u001a\u00020\bJ\b\u0010U\u001a\u00020\bH\u0016J\b\u0010V\u001a\u00020\bH\u0016J\b\u0010W\u001a\u00020\bH\u0016R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R:\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010!2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010(\u001a\u0004\u0018\u00010\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u000e\u0010*\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010+\u001a\u0004\u0018\u00010\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001b¨\u0006Y"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionClass", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "callback", "Lkotlin/Function1;", "Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", "", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V", "dispatchJob", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "Lcom/adobe/marketing/mobile/Event;", "eventListeners", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionListenerContainer;", "eventProcessor", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "getEventProcessor", "()Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "<set-?>", "extension", "getExtension", "()Lcom/adobe/marketing/mobile/Extension;", "", "friendlyName", "getFriendlyName", "()Ljava/lang/String;", "initJob", "Ljava/lang/Runnable;", "lastProcessedEvent", "getLastProcessedEvent", "()Lcom/adobe/marketing/mobile/Event;", "", "metadata", "getMetadata", "()Ljava/util/Map;", "sharedStateManagers", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;", "sharedStateName", "getSharedStateName", "teardownJob", "version", "getVersion", "createPendingSharedState", "Lcom/adobe/marketing/mobile/SharedStateResolver;", "event", "createPendingXDMSharedState", "createSharedState", "state", "", "", "createXDMSharedState", "dispatch", "getHistoricalEvents", "eventHistoryRequests", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "enforceOrder", "", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "handler", "Lcom/adobe/marketing/mobile/EventHistoryResultHandler;", "", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/EventHistoryResultHandler;)V", "getSharedState", "Lcom/adobe/marketing/mobile/SharedStateResult;", "extensionName", "barrier", AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_RESOLUTION, "Lcom/adobe/marketing/mobile/SharedStateResolution;", "getSharedStateManager", "type", "getTag", "getXDMSharedState", "recordHistoricalEvent", "registerEventListener", "eventType", "eventSource", "eventListener", "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "shutdown", "startEvents", "stopEvents", "unregisterExtension", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ExtensionContainer extends ExtensionApi {
    public static final String LOG_TAG = "ExtensionContainer";
    private final SerialWorkDispatcher.WorkHandler<Event> dispatchJob;
    private final ConcurrentLinkedQueue<ExtensionListenerContainer> eventListeners;
    private final SerialWorkDispatcher<Event> eventProcessor;
    private Extension extension;
    private final Class<? extends Extension> extensionClass;
    private String friendlyName;
    private final Runnable initJob;
    private Event lastProcessedEvent;
    private Map<String, String> metadata;
    private Map<SharedStateType, SharedStateManager> sharedStateManagers;
    private String sharedStateName;
    private final Runnable teardownJob;
    private String version;

    public ExtensionContainer(Class<? extends Extension> cls, final Function1<? super EventHubError, Unit> function1) {
        Intrinsics.checkNotNullParameter(cls, "extensionClass");
        Intrinsics.checkNotNullParameter(function1, "callback");
        this.extensionClass = cls;
        this.eventListeners = new ConcurrentLinkedQueue<>();
        SerialWorkDispatcher.WorkHandler<Event> workHandler = new SerialWorkDispatcher.WorkHandler<Event>() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer$dispatchJob$1
            @Override // com.adobe.marketing.mobile.util.SerialWorkDispatcher.WorkHandler
            public final boolean doWork(Event event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Extension extension = this.this$0.getExtension();
                if (extension == null || !extension.readyForEvent(event)) {
                    return false;
                }
                for (ExtensionListenerContainer extensionListenerContainer : this.this$0.eventListeners) {
                    if (extensionListenerContainer.shouldNotify(event)) {
                        extensionListenerContainer.notify(event);
                    }
                }
                this.this$0.lastProcessedEvent = event;
                return true;
            }
        };
        this.dispatchJob = workHandler;
        Runnable runnable = new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ExtensionContainer.initJob$lambda$0(this.f$0, function1);
            }
        };
        this.initJob = runnable;
        Runnable runnable2 = new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ExtensionContainer.teardownJob$lambda$1(this.f$0);
            }
        };
        this.teardownJob = runnable2;
        String extensionTypeName = ExtensionExtKt.getExtensionTypeName(cls);
        Intrinsics.checkNotNullExpressionValue(extensionTypeName, "extensionClass.extensionTypeName");
        SerialWorkDispatcher<Event> serialWorkDispatcher = new SerialWorkDispatcher<>(extensionTypeName, workHandler);
        this.eventProcessor = serialWorkDispatcher;
        serialWorkDispatcher.setInitialJob(runnable);
        serialWorkDispatcher.setFinalJob(runnable2);
        serialWorkDispatcher.start();
    }

    public final String getSharedStateName() {
        return this.sharedStateName;
    }

    public final String getFriendlyName() {
        return this.friendlyName;
    }

    public final String getVersion() {
        return this.version;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public final Event getLastProcessedEvent() {
        return this.lastProcessedEvent;
    }

    public final Extension getExtension() {
        return this.extension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initJob$lambda$0(ExtensionContainer extensionContainer, Function1 function1) {
        Intrinsics.checkNotNullParameter(extensionContainer, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        Extension extensionInitWith = ExtensionExtKt.initWith(extensionContainer.extensionClass, extensionContainer);
        if (extensionInitWith == null) {
            function1.invoke(EventHubError.ExtensionInitializationFailure);
            return;
        }
        String extensionName = ExtensionExtKt.getExtensionName(extensionInitWith);
        String str = extensionName;
        if (str == null || StringsKt.isBlank(str)) {
            function1.invoke(EventHubError.InvalidExtensionName);
            return;
        }
        extensionContainer.extension = extensionInitWith;
        extensionContainer.sharedStateName = extensionName;
        extensionContainer.friendlyName = ExtensionExtKt.getExtensionFriendlyName(extensionInitWith);
        extensionContainer.version = ExtensionExtKt.getExtensionVersion(extensionInitWith);
        extensionContainer.metadata = ExtensionExtKt.getExtensionMetadata(extensionInitWith);
        extensionContainer.sharedStateManagers = MapsKt.mapOf(new Pair[]{TuplesKt.to(SharedStateType.XDM, new SharedStateManager(extensionName)), TuplesKt.to(SharedStateType.STANDARD, new SharedStateManager(extensionName))});
        Log.debug(CoreConstants.LOG_TAG, extensionContainer.getTag(), "Extension registered", new Object[0]);
        function1.invoke(EventHubError.None);
        ExtensionExtKt.onExtensionRegistered(extensionInitWith);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void teardownJob$lambda$1(ExtensionContainer extensionContainer) {
        Intrinsics.checkNotNullParameter(extensionContainer, "this$0");
        Extension extension = extensionContainer.extension;
        if (extension != null) {
            ExtensionExtKt.onExtensionUnregistered(extension);
        }
        Log.debug(CoreConstants.LOG_TAG, extensionContainer.getTag(), "Extension unregistered", new Object[0]);
    }

    public final SerialWorkDispatcher<Event> getEventProcessor() {
        return this.eventProcessor;
    }

    public final void shutdown() {
        this.eventProcessor.shutdown();
    }

    public final SharedStateManager getSharedStateManager(SharedStateType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Map<SharedStateType, SharedStateManager> map = this.sharedStateManagers;
        if (map != null) {
            return map.get(type);
        }
        return null;
    }

    private final String getTag() {
        if (this.extension == null) {
            return LOG_TAG;
        }
        return "ExtensionContainer[" + this.sharedStateName + '(' + this.version + ")]";
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void registerEventListener(String eventType, String eventSource, ExtensionEventListener eventListener) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.eventListeners.add(new ExtensionListenerContainer(eventType, eventSource, eventListener));
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void dispatch(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventHub.INSTANCE.getShared().dispatch(event);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void startEvents() {
        this.eventProcessor.resume();
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void stopEvents() {
        this.eventProcessor.pause();
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void createSharedState(Map<String, Object> state, Event event) throws ExecutionException, CloneFailedException, InterruptedException {
        Intrinsics.checkNotNullParameter(state, "state");
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createSharedState should not be called from Extension constructor", new Object[0]);
        } else {
            EventHub.INSTANCE.getShared().createSharedState(SharedStateType.STANDARD, str, state, event);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResolver createPendingSharedState(Event event) {
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createPendingSharedState should not be called from 'Extension' constructor", new Object[0]);
            return null;
        }
        return EventHub.INSTANCE.getShared().createPendingSharedState(SharedStateType.STANDARD, str, event);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResult getSharedState(String extensionName, Event event, boolean barrier, SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Intrinsics.checkNotNullParameter(resolution, AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_RESOLUTION);
        return EventHub.INSTANCE.getShared().getSharedState(SharedStateType.STANDARD, extensionName, event, barrier, resolution);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void createXDMSharedState(Map<String, Object> state, Event event) throws ExecutionException, CloneFailedException, InterruptedException {
        Intrinsics.checkNotNullParameter(state, "state");
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createXDMSharedState should not be called from Extension constructor", new Object[0]);
        } else {
            EventHub.INSTANCE.getShared().createSharedState(SharedStateType.XDM, str, state, event);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResolver createPendingXDMSharedState(Event event) {
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createPendingXDMSharedState should not be called from 'Extension' constructor", new Object[0]);
            return null;
        }
        return EventHub.INSTANCE.getShared().createPendingSharedState(SharedStateType.XDM, str, event);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResult getXDMSharedState(String extensionName, Event event, boolean barrier, SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Intrinsics.checkNotNullParameter(resolution, AnalyticsConstants.EventDataKeys.Lifecycle.DEVICE_RESOLUTION);
        return EventHub.INSTANCE.getShared().getSharedState(SharedStateType.XDM, extensionName, event, barrier, resolution);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void unregisterExtension() {
        EventHub.INSTANCE.getShared().unregisterExtension(this.extensionClass, new Function1<EventHubError, Unit>() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer.unregisterExtension.1
            public final void invoke(EventHubError eventHubError) {
                Intrinsics.checkNotNullParameter(eventHubError, "it");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((EventHubError) obj);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    @Deprecated(message = "Use getHistoricalEvents with AdobeCallback instead", replaceWith = @ReplaceWith(expression = "getHistoricalEvents(eventHistoryRequests, enforceOrder, adobeCallback)", imports = {}))
    public void getHistoricalEvents(EventHistoryRequest[] eventHistoryRequests, final boolean enforceOrder, final EventHistoryResultHandler<Integer> handler) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        Intrinsics.checkNotNullParameter(handler, "handler");
        EventHistory eventHistory = EventHub.INSTANCE.getShared().getEventHistory();
        if (eventHistory != null) {
            eventHistory.getEvents(eventHistoryRequests, enforceOrder, new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer.getHistoricalEvents.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(EventHistoryResult[] results) {
                    Intrinsics.checkNotNullParameter(results, "results");
                    handler.call(Integer.valueOf(HistoricalEventsQueryingKt.convertEventHistoryResultToInt(enforceOrder, results)));
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    handler.call(-1);
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            handler.call(-1);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void getHistoricalEvents(EventHistoryRequest[] eventHistoryRequests, boolean enforceOrder, AdobeCallbackWithError<EventHistoryResult[]> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EventHistory eventHistory = EventHub.INSTANCE.getShared().getEventHistory();
        if (eventHistory != null) {
            eventHistory.getEvents(eventHistoryRequests, enforceOrder, callback);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            callback.fail(AdobeError.UNEXPECTED_ERROR);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void recordHistoricalEvent(Event event, AdobeCallbackWithError<Boolean> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EventHistory eventHistory = EventHub.INSTANCE.getShared().getEventHistory();
        if (eventHistory != null) {
            eventHistory.recordEvent(event, callback);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            callback.fail(AdobeError.UNEXPECTED_ERROR);
        }
    }
}
