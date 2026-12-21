package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.services.ui.message.InAppMessageEventHandler;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Presentation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/InAppMessage;", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "settings", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "eventListener", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventListener;", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventListener;)V", "<set-?>", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventHandler;", "eventHandler", "getEventHandler", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventHandler;", "setEventHandler$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventHandler;)V", "getEventListener", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventListener;", "getSettings", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InAppMessage extends Presentation<InAppMessage> {
    public static final int $stable = 8;
    public InAppMessageEventHandler eventHandler;
    private final InAppMessageEventListener eventListener;
    private final InAppMessageSettings settings;

    public final InAppMessageSettings getSettings() {
        return this.settings;
    }

    public final InAppMessageEventListener getEventListener() {
        return this.eventListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppMessage(InAppMessageSettings inAppMessageSettings, InAppMessageEventListener inAppMessageEventListener) {
        super(inAppMessageEventListener, null);
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "settings");
        Intrinsics.checkNotNullParameter(inAppMessageEventListener, "eventListener");
        this.settings = inAppMessageSettings;
        this.eventListener = inAppMessageEventListener;
    }

    public final InAppMessageEventHandler getEventHandler() {
        InAppMessageEventHandler inAppMessageEventHandler = this.eventHandler;
        if (inAppMessageEventHandler != null) {
            return inAppMessageEventHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventHandler");
        return null;
    }

    public final void setEventHandler$core_phoneRelease(InAppMessageEventHandler inAppMessageEventHandler) {
        Intrinsics.checkNotNullParameter(inAppMessageEventHandler, "<set-?>");
        this.eventHandler = inAppMessageEventHandler;
    }
}
