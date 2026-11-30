package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.InboxEvent;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepInboxEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InboxEventObserver.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u001bH\u0016R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/InboxEventObserver;", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepInboxEventObserver;", "provider", "Lcom/adobe/marketing/mobile/messaging/MessagingInboxProvider;", "itemEventObserver", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "(Lcom/adobe/marketing/mobile/messaging/MessagingInboxProvider;Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;)V", "inboxObservers", "", "getInboxObservers", "()Ljava/util/List;", "inboxObservers$delegate", "Lkotlin/Lazy;", "itemObserver", "getItemObserver", "()Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "itemObserver$delegate", "trackingObserver", "com/adobe/marketing/mobile/messaging/InboxEventObserver$trackingObserver$2$1", "getTrackingObserver", "()Lcom/adobe/marketing/mobile/messaging/InboxEventObserver$trackingObserver$2$1;", "trackingObserver$delegate", "onEvent", "", "event", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "onInboxEvent", "Lcom/adobe/marketing/mobile/aepcomposeui/InboxEvent;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class InboxEventObserver implements AepInboxEventObserver {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: inboxObservers$delegate, reason: from kotlin metadata */
    private final Lazy inboxObservers;
    private final AepUIEventObserver itemEventObserver;

    /* JADX INFO: renamed from: itemObserver$delegate, reason: from kotlin metadata */
    private final Lazy itemObserver;
    private final MessagingInboxProvider provider;

    /* JADX INFO: renamed from: trackingObserver$delegate, reason: from kotlin metadata */
    private final Lazy trackingObserver;

    public InboxEventObserver(MessagingInboxProvider messagingInboxProvider, AepUIEventObserver aepUIEventObserver) {
        Intrinsics.checkNotNullParameter(messagingInboxProvider, "provider");
        this.provider = messagingInboxProvider;
        this.itemEventObserver = aepUIEventObserver;
        this.trackingObserver = LazyKt.lazy(new Function0<InboxEventObserver$trackingObserver$2.AnonymousClass1>() { // from class: com.adobe.marketing.mobile.messaging.InboxEventObserver$trackingObserver$2
            /* JADX WARN: Type inference failed for: r0v1, types: [com.adobe.marketing.mobile.messaging.InboxEventObserver$trackingObserver$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m140invoke() {
                return new AepInboxEventObserver() { // from class: com.adobe.marketing.mobile.messaging.InboxEventObserver$trackingObserver$2.1
                    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
                    public void onEvent(UIEvent<?, ?> event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                    }

                    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepInboxEventObserver
                    public void onInboxEvent(InboxEvent event) {
                        PropositionItem inboxPropositionItem$messaging_phoneRelease;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event instanceof InboxEvent.Display) {
                            InboxEvent.Display display = (InboxEvent.Display) event;
                            if (display.getInboxUIState().getDisplayed$messaging_phoneRelease() || (inboxPropositionItem$messaging_phoneRelease = ContentCardMapper.INSTANCE.getInstance().getInboxPropositionItem$messaging_phoneRelease(display.getInboxUIState().getTemplate().getId())) == null) {
                                return;
                            }
                            inboxPropositionItem$messaging_phoneRelease.track(MessagingEdgeEventType.DISPLAY);
                        }
                    }
                };
            }
        });
        this.inboxObservers = LazyKt.lazy(new Function0<List<? extends AepInboxEventObserver>>() { // from class: com.adobe.marketing.mobile.messaging.InboxEventObserver$inboxObservers$2
            {
                super(0);
            }

            public final List<AepInboxEventObserver> invoke() {
                return CollectionsKt.listOf(new AepInboxEventObserver[]{this.this$0.provider.getInboxEventObserver(), this.this$0.getTrackingObserver()});
            }
        });
        this.itemObserver = LazyKt.lazy(new Function0<AepUIEventObserver>() { // from class: com.adobe.marketing.mobile.messaging.InboxEventObserver$itemObserver$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AepUIEventObserver m139invoke() {
                AepUIEventObserver aepUIEventObserver2 = this.this$0.itemEventObserver;
                return aepUIEventObserver2 == null ? new ContentCardEventObserver(null, null, 2, null) : aepUIEventObserver2;
            }
        });
    }

    public /* synthetic */ InboxEventObserver(MessagingInboxProvider messagingInboxProvider, AepUIEventObserver aepUIEventObserver, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(messagingInboxProvider, (i & 2) != 0 ? null : aepUIEventObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InboxEventObserver$trackingObserver$2.AnonymousClass1 getTrackingObserver() {
        return (InboxEventObserver$trackingObserver$2.AnonymousClass1) this.trackingObserver.getValue();
    }

    private final List<AepInboxEventObserver> getInboxObservers() {
        return (List) this.inboxObservers.getValue();
    }

    private final AepUIEventObserver getItemObserver() {
        return (AepUIEventObserver) this.itemObserver.getValue();
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepInboxEventObserver
    public void onInboxEvent(InboxEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = getInboxObservers().iterator();
        while (it.hasNext()) {
            ((AepInboxEventObserver) it.next()).onInboxEvent(event);
        }
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
    public void onEvent(UIEvent<?, ?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getItemObserver().onEvent(event);
        this.provider.getInboxEventObserver().onEvent(event);
    }
}
