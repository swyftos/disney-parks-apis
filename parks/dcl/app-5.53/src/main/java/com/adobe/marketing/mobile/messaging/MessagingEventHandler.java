package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessagingEventHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\nH&J%\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\fJ)\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u0011R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/MessagingEventHandler;", "", "callback", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "handleEvent", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "propositionId", "", "onEvent", "onEvent$messaging_phoneRelease", "track", TextModalViewModel.CODE_POINT_INTERACTION, "eventType", "Lcom/adobe/marketing/mobile/MessagingEdgeEventType;", "track$messaging_phoneRelease", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class MessagingEventHandler {
    private static final String SELF_TAG = "MessagingEventHandler";
    private final ContentCardUIEventListener callback;

    public abstract void handleEvent(UIEvent<?, ?> event, String propositionId);

    public MessagingEventHandler(ContentCardUIEventListener contentCardUIEventListener) {
        this.callback = contentCardUIEventListener;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onEvent$messaging_phoneRelease(UIEvent<?, ?> event, String propositionId) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(propositionId, "propositionId");
        if (event instanceof UIEvent.Display) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, event.getAepUi().getTemplate().getType() + " with id " + propositionId + " is displayed", new Object[0]);
            if (event.getAepUi().getState().getDisplayed()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "UI already displayed, skipping handling display event", new Object[0]);
                return;
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "UI displayed for the first time, sending display tracking event", new Object[0]);
            handleEvent(event, propositionId);
            track$messaging_phoneRelease(propositionId, null, MessagingEdgeEventType.DISPLAY);
            ContentCardUIEventListener contentCardUIEventListener = this.callback;
            if (contentCardUIEventListener != null) {
                contentCardUIEventListener.onDisplay(event.getAepUi());
                return;
            }
            return;
        }
        if (event instanceof UIEvent.Dismiss) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, event.getAepUi().getTemplate().getType() + " with id " + propositionId + " is dismissed", new Object[0]);
            if (event.getAepUi().getState().getDismissed()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "UI already dismissed, skipping handling dismiss tracking event", new Object[0]);
                return;
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "UI dismissed for the first time, sending dismiss tracking event", new Object[0]);
            handleEvent(event, propositionId);
            track$messaging_phoneRelease(propositionId, null, MessagingEdgeEventType.DISMISS);
            ContentCardUIEventListener contentCardUIEventListener2 = this.callback;
            if (contentCardUIEventListener2 != null) {
                contentCardUIEventListener2.onDismiss(event.getAepUi());
                return;
            }
            return;
        }
        if (event instanceof UIEvent.Interact) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, event.getAepUi().getTemplate().getType() + " with id " + propositionId + " is interacted", new Object[0]);
            handleEvent(event, propositionId);
        }
    }

    public final void track$messaging_phoneRelease(String propositionId, String interaction, MessagingEdgeEventType eventType) {
        Intrinsics.checkNotNullParameter(propositionId, "propositionId");
        ContentCardSchemaData contentCardSchemaData = ContentCardMapper.INSTANCE.getInstance().getContentCardSchemaData(propositionId);
        if (contentCardSchemaData != null) {
            contentCardSchemaData.track(interaction, eventType);
        }
    }
}
