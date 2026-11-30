package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import com.disney.wdpro.commons.deeplink.DeepLinkDvic;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: InboundEventQueueWorker.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0003\u000f\u0010\u0011B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\b\u0011\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/InboundEventQueueWorker;", "", "listener", "Lcom/adobe/marketing/mobile/assurance/internal/InboundEventQueueWorker$InboundQueueEventListener;", "(Lcom/adobe/marketing/mobile/assurance/internal/InboundEventQueueWorker$InboundQueueEventListener;)V", "workDispatcher", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceEvent;", "(Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;)V", DeepLinkDvic.OFFER, "", "event", "start", "", "stop", "Companion", "InboundQueueEventListener", "WorkHandlerImpl", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class InboundEventQueueWorker {
    private static final String LOG_TAG = "InboundEventQueueWorker";
    private final SerialWorkDispatcher<AssuranceEvent> workDispatcher;

    /* JADX INFO: compiled from: InboundEventQueueWorker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/InboundEventQueueWorker$InboundQueueEventListener;", "", "onInboundEvent", "", "event", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceEvent;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface InboundQueueEventListener {
        void onInboundEvent(AssuranceEvent event);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InboundEventQueueWorker(final InboundQueueEventListener inboundQueueEventListener) {
        this((SerialWorkDispatcher<AssuranceEvent>) new SerialWorkDispatcher(LOG_TAG, new WorkHandlerImpl(new EventStitcher(new AdobeCallback() { // from class: com.adobe.marketing.mobile.assurance.internal.InboundEventQueueWorker$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                inboundQueueEventListener.onInboundEvent((AssuranceEvent) obj);
            }
        }))));
        Intrinsics.checkNotNullParameter(inboundQueueEventListener, "listener");
    }

    public InboundEventQueueWorker(SerialWorkDispatcher<AssuranceEvent> serialWorkDispatcher) {
        Intrinsics.checkNotNullParameter(serialWorkDispatcher, "workDispatcher");
        this.workDispatcher = serialWorkDispatcher;
    }

    public final void start() {
        SerialWorkDispatcher.State state = this.workDispatcher.getState();
        if (state != SerialWorkDispatcher.State.NOT_STARTED) {
            Log.trace("Assurance", LOG_TAG, "Work dispatcher was already started and is in " + state + " state.", new Object[0]);
        } else {
            this.workDispatcher.start();
        }
    }

    public final boolean offer(AssuranceEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.workDispatcher.getState() == SerialWorkDispatcher.State.SHUTDOWN) {
            Log.trace("Assurance", LOG_TAG, "Cannot queue event. Work dispatcher was shutdown.", new Object[0]);
            return false;
        }
        return this.workDispatcher.offer(event);
    }

    public final void stop() {
        this.workDispatcher.shutdown();
    }

    /* JADX INFO: compiled from: InboundEventQueueWorker.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/InboundEventQueueWorker$WorkHandlerImpl;", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceEvent;", "eventStitcher", "Lcom/adobe/marketing/mobile/assurance/internal/EventStitcher;", "(Lcom/adobe/marketing/mobile/assurance/internal/EventStitcher;)V", "doWork", "", "item", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class WorkHandlerImpl implements SerialWorkDispatcher.WorkHandler<AssuranceEvent> {
        private final EventStitcher eventStitcher;

        public WorkHandlerImpl(EventStitcher eventStitcher) {
            Intrinsics.checkNotNullParameter(eventStitcher, "eventStitcher");
            this.eventStitcher = eventStitcher;
        }

        @Override // com.adobe.marketing.mobile.util.SerialWorkDispatcher.WorkHandler
        public boolean doWork(AssuranceEvent item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!EventStitcher.INSTANCE.isChunked(item) && item.getControlType() == null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("Received a nonControl Assurance event.Ignoring processing of the inbound event - %s", Arrays.copyOf(new Object[]{item.toString()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                Log.warning("Assurance", InboundEventQueueWorker.LOG_TAG, str, new Object[0]);
                return true;
            }
            try {
                this.eventStitcher.onEvent(item);
            } catch (Exception e) {
                Log.debug("Assurance", InboundEventQueueWorker.LOG_TAG, "Error while processing inbound event", e.getLocalizedMessage());
            }
            return true;
        }
    }
}
