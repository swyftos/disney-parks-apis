package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.ImageOnlyTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.LargeImageTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardEventObserver.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0014H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardEventObserver;", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "callback", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "provider", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIProvider;", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;Lcom/adobe/marketing/mobile/messaging/ContentCardUIProvider;)V", "callbackObserver", "getCallbackObserver", "()Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "callbackObserver$delegate", "Lkotlin/Lazy;", "observers", "", "getObservers", "()Ljava/util/List;", "observers$delegate", "onEvent", "", "event", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ContentCardEventObserver implements AepUIEventObserver {
    public static final int $stable = 8;
    private final ContentCardUIEventListener callback;

    /* JADX INFO: renamed from: callbackObserver$delegate, reason: from kotlin metadata */
    private final Lazy callbackObserver;

    /* JADX INFO: renamed from: observers$delegate, reason: from kotlin metadata */
    private final Lazy observers;
    private final ContentCardUIProvider provider;

    /* JADX WARN: Multi-variable type inference failed */
    public ContentCardEventObserver() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentCardEventObserver(ContentCardUIEventListener contentCardUIEventListener) {
        ContentCardUIProvider contentCardUIProvider = null;
        this(contentCardUIEventListener, contentCardUIProvider, 2, contentCardUIProvider);
    }

    public ContentCardEventObserver(ContentCardUIEventListener contentCardUIEventListener, ContentCardUIProvider contentCardUIProvider) {
        this.callback = contentCardUIEventListener;
        this.provider = contentCardUIProvider;
        this.callbackObserver = LazyKt.lazy(new Function0<ContentCardEventObserver$callbackObserver$2.AnonymousClass1>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$callbackObserver$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.adobe.marketing.mobile.messaging.ContentCardEventObserver$callbackObserver$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m126invoke() {
                return new AepUIEventObserver(this.this$0) { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$callbackObserver$2.1

                    /* JADX INFO: renamed from: imageOnlyEventHandler$delegate, reason: from kotlin metadata */
                    private final Lazy imageOnlyEventHandler;

                    /* JADX INFO: renamed from: largeImageEventHandler$delegate, reason: from kotlin metadata */
                    private final Lazy largeImageEventHandler;

                    /* JADX INFO: renamed from: smallImageEventHandler$delegate, reason: from kotlin metadata */
                    private final Lazy smallImageEventHandler;

                    {
                        this.smallImageEventHandler = LazyKt.lazy(new Function0<SmallImageTemplateEventHandler>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$callbackObserver$2$1$smallImageEventHandler$2
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                            public final SmallImageTemplateEventHandler m129invoke() {
                                return new SmallImageTemplateEventHandler(contentCardEventObserver.callback);
                            }
                        });
                        this.largeImageEventHandler = LazyKt.lazy(new Function0<LargeImageTemplateEventHandler>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$callbackObserver$2$1$largeImageEventHandler$2
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                            public final LargeImageTemplateEventHandler m128invoke() {
                                return new LargeImageTemplateEventHandler(contentCardEventObserver.callback);
                            }
                        });
                        this.imageOnlyEventHandler = LazyKt.lazy(new Function0<ImageOnlyTemplateEventHandler>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$callbackObserver$2$1$imageOnlyEventHandler$2
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                            public final ImageOnlyTemplateEventHandler m127invoke() {
                                return new ImageOnlyTemplateEventHandler(contentCardEventObserver.callback);
                            }
                        });
                    }

                    private final SmallImageTemplateEventHandler getSmallImageEventHandler() {
                        return (SmallImageTemplateEventHandler) this.smallImageEventHandler.getValue();
                    }

                    private final LargeImageTemplateEventHandler getLargeImageEventHandler() {
                        return (LargeImageTemplateEventHandler) this.largeImageEventHandler.getValue();
                    }

                    private final ImageOnlyTemplateEventHandler getImageOnlyEventHandler() {
                        return (ImageOnlyTemplateEventHandler) this.imageOnlyEventHandler.getValue();
                    }

                    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
                    public void onEvent(UIEvent<?, ?> event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        AepUITemplate template = event.getAepUi().getTemplate();
                        if (template instanceof SmallImageTemplate) {
                            getSmallImageEventHandler().onEvent$messaging_phoneRelease(event);
                        } else if (template instanceof LargeImageTemplate) {
                            getLargeImageEventHandler().onEvent$messaging_phoneRelease(event);
                        } else if (template instanceof ImageOnlyTemplate) {
                            getImageOnlyEventHandler().onEvent$messaging_phoneRelease(event);
                        }
                    }
                };
            }
        });
        this.observers = LazyKt.lazy(new Function0<List<? extends AepUIEventObserver>>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$observers$2
            {
                super(0);
            }

            public final List<AepUIEventObserver> invoke() {
                AepUIEventObserver[] aepUIEventObserverArr = new AepUIEventObserver[2];
                aepUIEventObserverArr[0] = this.this$0.getCallbackObserver();
                ContentCardUIProvider contentCardUIProvider2 = this.this$0.provider;
                aepUIEventObserverArr[1] = contentCardUIProvider2 != null ? contentCardUIProvider2.getUiEventObserver() : null;
                return CollectionsKt.listOfNotNull(aepUIEventObserverArr);
            }
        });
    }

    public /* synthetic */ ContentCardEventObserver(ContentCardUIEventListener contentCardUIEventListener, ContentCardUIProvider contentCardUIProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentCardUIEventListener, (i & 2) != 0 ? null : contentCardUIProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AepUIEventObserver getCallbackObserver() {
        return (AepUIEventObserver) this.callbackObserver.getValue();
    }

    private final List<AepUIEventObserver> getObservers() {
        return (List) this.observers.getValue();
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
    public void onEvent(UIEvent<?, ?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = getObservers().iterator();
        while (it.hasNext()) {
            ((AepUIEventObserver) it.next()).onEvent(event);
        }
    }
}
