package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.UIAction;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplateType;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessagingEventHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000 \u001b*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005:\u0001\u001bB\u000f\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ#\u0010\t\u001a\u00028\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH ¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0000¢\u0006\u0002\b\u0010J!\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012H\u0010¢\u0006\u0002\b\u0013J)\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0002\b\u001aR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/MessagingEventHandler;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "", "callback", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "getNewState", "event", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "getNewState$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;)Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "onEvent", "", "onEvent$messaging_phoneRelease", "onInteractEvent", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Interact;", "onInteractEvent$messaging_phoneRelease", "track", "activityId", "", "interaction", "eventType", "Lcom/adobe/marketing/mobile/MessagingEdgeEventType;", "track$messaging_phoneRelease", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class MessagingEventHandler<T extends AepUITemplate, S extends AepCardUIState> {
    private static final String SELF_TAG = "MessagingEventHandler";
    private final ContentCardUIEventListener callback;

    public abstract S getNewState$messaging_phoneRelease(UIEvent<T, S> event);

    public MessagingEventHandler(ContentCardUIEventListener contentCardUIEventListener) {
        this.callback = contentCardUIEventListener;
    }

    public final void onEvent$messaging_phoneRelease(UIEvent<T, S> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AepUI<T, S> aepUi = event.getAepUi();
        String id = event.getAepUi().getTemplate().getId();
        if (event instanceof UIEvent.Display) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, event.getAepUi().getTemplate().getType() + " with id " + id + " is displayed", new Object[0]);
            if (event.getAepUi().getState().getDisplayed()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "UI already displayed, skipping handling display event", new Object[0]);
                return;
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "UI displayed for the first time, sending display tracking event", new Object[0]);
            aepUi.updateState(getNewState$messaging_phoneRelease(event));
            track$messaging_phoneRelease(id, null, MessagingEdgeEventType.DISPLAY);
            ContentCardUIEventListener contentCardUIEventListener = this.callback;
            if (contentCardUIEventListener != null) {
                contentCardUIEventListener.onDisplay(event.getAepUi());
                return;
            }
            return;
        }
        if (event instanceof UIEvent.Dismiss) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, event.getAepUi().getTemplate().getType() + " with id " + id + " is dismissed", new Object[0]);
            if (event.getAepUi().getState().getDismissed()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "UI already dismissed, skipping handling dismiss tracking event", new Object[0]);
                return;
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "UI dismissed for the first time, sending dismiss tracking event", new Object[0]);
            aepUi.updateState(getNewState$messaging_phoneRelease(event));
            track$messaging_phoneRelease(id, null, MessagingEdgeEventType.DISMISS);
            ContentCardUIEventListener contentCardUIEventListener2 = this.callback;
            if (contentCardUIEventListener2 != null) {
                contentCardUIEventListener2.onDismiss(event.getAepUi());
                return;
            }
            return;
        }
        if (event instanceof UIEvent.Interact) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, event.getAepUi().getTemplate().getType() + " with id " + id + " is interacted", new Object[0]);
            onInteractEvent$messaging_phoneRelease((UIEvent.Interact) event);
        }
    }

    public void onInteractEvent$messaging_phoneRelease(UIEvent.Interact<T, S> event) {
        String actionUrl;
        Intrinsics.checkNotNullParameter(event, "event");
        String id = event.getAepUi().getTemplate().getId();
        AepUITemplateType type = event.getAepUi().getTemplate().getType();
        if (event.getAction() instanceof UIAction.Click) {
            AepUI<T, S> aepUi = event.getAepUi();
            aepUi.updateState(getNewState$messaging_phoneRelease(event));
            ContentCardUIEventListener contentCardUIEventListener = this.callback;
            if (!Intrinsics.areEqual(contentCardUIEventListener != null ? Boolean.valueOf(contentCardUIEventListener.onInteract(aepUi, ((UIAction.Click) event.getAction()).getId(), ((UIAction.Click) event.getAction()).getActionUrl())) : null, true) && (actionUrl = ((UIAction.Click) event.getAction()).getActionUrl()) != null && actionUrl.length() != 0) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, type + " opening URL: " + ((UIAction.Click) event.getAction()).getActionUrl(), new Object[0]);
                ServiceProvider.getInstance().getUriService().openUri(((UIAction.Click) event.getAction()).getActionUrl());
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, type + ' ' + ((UIAction.Click) event.getAction()).getId() + " clicked", new Object[0]);
            track$messaging_phoneRelease(id, ((UIAction.Click) event.getAction()).getId(), MessagingEdgeEventType.INTERACT);
        }
    }

    public final void track$messaging_phoneRelease(String activityId, String interaction, MessagingEdgeEventType eventType) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        ContentCardSchemaData contentCardSchemaData = ContentCardMapper.INSTANCE.getInstance().getContentCardSchemaData(activityId);
        if (contentCardSchemaData != null) {
            contentCardSchemaData.track(interaction, eventType);
        }
    }
}
