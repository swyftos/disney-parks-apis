package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardEventObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000eH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardEventObserver;", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "callback", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "smallImageEventHandler", "Lcom/adobe/marketing/mobile/messaging/SmallImageTemplateEventHandler;", "getSmallImageEventHandler", "()Lcom/adobe/marketing/mobile/messaging/SmallImageTemplateEventHandler;", "smallImageEventHandler$delegate", "Lkotlin/Lazy;", "onEvent", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContentCardEventObserver implements AepUIEventObserver {
    public static final int $stable = 8;
    private final ContentCardUIEventListener callback;

    /* JADX INFO: renamed from: smallImageEventHandler$delegate, reason: from kotlin metadata */
    private final Lazy smallImageEventHandler = LazyKt.lazy(new Function0<SmallImageTemplateEventHandler>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$smallImageEventHandler$2
        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SmallImageTemplateEventHandler m381invoke() {
            return new SmallImageTemplateEventHandler(this.this$0.callback);
        }
    });

    public ContentCardEventObserver(ContentCardUIEventListener contentCardUIEventListener) {
        this.callback = contentCardUIEventListener;
    }

    private final SmallImageTemplateEventHandler getSmallImageEventHandler() {
        return (SmallImageTemplateEventHandler) this.smallImageEventHandler.getValue();
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
    public void onEvent(UIEvent<?, ?> event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        AepUITemplate template = event.getAepUi().getTemplate();
        if (template instanceof SmallImageTemplate) {
            getSmallImageEventHandler().onEvent$messaging_phoneRelease(event, ((SmallImageTemplate) template).getId());
        }
    }
}
