package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.state.LargeImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.LargeImageTemplate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LargeImageTemplateEventHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J!\u0010\u0007\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\tH\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/LargeImageTemplateEventHandler;", "Lcom/adobe/marketing/mobile/messaging/MessagingEventHandler;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/LargeImageCardUIState;", "callback", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "getNewState", "event", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "getNewState$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LargeImageTemplateEventHandler extends MessagingEventHandler<LargeImageTemplate, LargeImageCardUIState> {
    @Override // com.adobe.marketing.mobile.messaging.MessagingEventHandler
    public /* bridge */ /* synthetic */ AepCardUIState getNewState$messaging_phoneRelease(UIEvent uIEvent) {
        return getNewState$messaging_phoneRelease((UIEvent<LargeImageTemplate, LargeImageCardUIState>) uIEvent);
    }

    public LargeImageTemplateEventHandler(ContentCardUIEventListener contentCardUIEventListener) {
        super(contentCardUIEventListener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.adobe.marketing.mobile.messaging.MessagingEventHandler
    public LargeImageCardUIState getNewState$messaging_phoneRelease(UIEvent<LargeImageTemplate, LargeImageCardUIState> event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        LargeImageCardUIState largeImageCardUIState = (LargeImageCardUIState) event.getAepUi().getState();
        if (event instanceof UIEvent.Dismiss) {
            return LargeImageCardUIState.copy$default(largeImageCardUIState, true, false, null, 6, null);
        }
        if (event instanceof UIEvent.Display) {
            return LargeImageCardUIState.copy$default(largeImageCardUIState, false, true, null, 5, null);
        }
        if (event instanceof UIEvent.Interact) {
            if (largeImageCardUIState.getRead() == null) {
                return largeImageCardUIState;
            }
            ContentCardSchemaDataUtils.INSTANCE.setReadStatus$messaging_phoneRelease(((LargeImageTemplate) event.getAepUi().getTemplate()).getId(), true);
            return LargeImageCardUIState.copy$default(largeImageCardUIState, false, false, true, 3, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
