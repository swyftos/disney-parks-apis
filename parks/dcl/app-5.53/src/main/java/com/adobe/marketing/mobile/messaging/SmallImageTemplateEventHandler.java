package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.UIAction;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.state.SmallImageCardUIState;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmallImageTemplateEventHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/SmallImageTemplateEventHandler;", "Lcom/adobe/marketing/mobile/messaging/MessagingEventHandler;", "callback", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "handleEvent", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "propositionId", "", "onInteractEvent", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Interact;", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SmallImageTemplateEventHandler extends MessagingEventHandler {
    private static final String SELF_TAG = "SmallImageTemplateEventHandler";
    private final ContentCardUIEventListener callback;

    public SmallImageTemplateEventHandler(ContentCardUIEventListener contentCardUIEventListener) {
        super(contentCardUIEventListener);
        this.callback = contentCardUIEventListener;
    }

    @Override // com.adobe.marketing.mobile.messaging.MessagingEventHandler
    public void handleEvent(UIEvent<?, ?> event, String propositionId) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(propositionId, "propositionId");
        Object aepUi = event.getAepUi();
        Intrinsics.checkNotNull(aepUi, "null cannot be cast to non-null type com.adobe.marketing.mobile.aepcomposeui.SmallImageUI");
        SmallImageUI smallImageUI = (SmallImageUI) aepUi;
        AepCardUIState state = event.getAepUi().getState();
        Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.adobe.marketing.mobile.aepcomposeui.state.SmallImageCardUIState");
        SmallImageCardUIState smallImageCardUIState = (SmallImageCardUIState) state;
        if (event instanceof UIEvent.Dismiss) {
            smallImageUI.updateState(SmallImageCardUIState.copy$default(smallImageCardUIState, true, false, 2, null));
        } else if (event instanceof UIEvent.Display) {
            smallImageUI.updateState(SmallImageCardUIState.copy$default(smallImageCardUIState, false, true, 1, null));
        } else if (event instanceof UIEvent.Interact) {
            onInteractEvent((UIEvent.Interact) event, propositionId);
        }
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
    private final void onInteractEvent(UIEvent.Interact<?, ?> event, String propositionId) {
        String actionUrl;
        if (event.getAction() instanceof UIAction.Click) {
            ContentCardUIEventListener contentCardUIEventListener = this.callback;
            if (!Intrinsics.areEqual(contentCardUIEventListener != null ? Boolean.valueOf(contentCardUIEventListener.onInteract(event.getAepUi(), ((UIAction.Click) event.getAction()).getId(), ((UIAction.Click) event.getAction()).getActionUrl())) : null, Boolean.TRUE) && (actionUrl = ((UIAction.Click) event.getAction()).getActionUrl()) != null && actionUrl.length() != 0) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "SmallImageUI opening URL: " + ((UIAction.Click) event.getAction()).getActionUrl(), new Object[0]);
                ServiceProvider.getInstance().getUriService().openUri(((UIAction.Click) event.getAction()).getActionUrl());
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "SmallImageUI " + ((UIAction.Click) event.getAction()).getId() + " clicked", new Object[0]);
            track$messaging_phoneRelease(propositionId, ((UIAction.Click) event.getAction()).getId(), MessagingEdgeEventType.INTERACT);
        }
    }
}
