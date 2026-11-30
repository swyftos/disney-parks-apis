package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventHandler;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventListener;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import com.disney.wdpro.commons.settings.SecretConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Presentation.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", SecretConfig.PREFS_NAME, "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "eventListener", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;)V", "<set-?>", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventHandler;", "eventHandler", "getEventHandler", "()Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventHandler;", "setEventHandler$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventHandler;)V", "getEventListener", "()Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;", "getSettings", "()Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FloatingButton extends Presentation<FloatingButton> {
    public static final int $stable = 8;
    public FloatingButtonEventHandler eventHandler;
    private final FloatingButtonEventListener eventListener;
    private final FloatingButtonSettings settings;

    public final FloatingButtonSettings getSettings() {
        return this.settings;
    }

    public final FloatingButtonEventListener getEventListener() {
        return this.eventListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingButton(FloatingButtonSettings floatingButtonSettings, FloatingButtonEventListener floatingButtonEventListener) {
        super(floatingButtonEventListener, null);
        Intrinsics.checkNotNullParameter(floatingButtonSettings, SecretConfig.PREFS_NAME);
        Intrinsics.checkNotNullParameter(floatingButtonEventListener, "eventListener");
        this.settings = floatingButtonSettings;
        this.eventListener = floatingButtonEventListener;
    }

    public final FloatingButtonEventHandler getEventHandler() {
        FloatingButtonEventHandler floatingButtonEventHandler = this.eventHandler;
        if (floatingButtonEventHandler != null) {
            return floatingButtonEventHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventHandler");
        return null;
    }

    public final void setEventHandler$core_phoneRelease(FloatingButtonEventHandler floatingButtonEventHandler) {
        Intrinsics.checkNotNullParameter(floatingButtonEventHandler, "<set-?>");
        this.eventHandler = floatingButtonEventHandler;
    }
}
