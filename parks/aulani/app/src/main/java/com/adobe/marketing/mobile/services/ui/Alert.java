package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ui.alert.AlertEventListener;
import com.adobe.marketing.mobile.services.ui.alert.AlertSettings;
import com.disney.wdpro.commons.settings.SecretConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Presentation.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Alert;", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", SecretConfig.PREFS_NAME, "Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;", "eventListener", "Lcom/adobe/marketing/mobile/services/ui/alert/AlertEventListener;", "(Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;Lcom/adobe/marketing/mobile/services/ui/alert/AlertEventListener;)V", "getEventListener", "()Lcom/adobe/marketing/mobile/services/ui/alert/AlertEventListener;", "getSettings", "()Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Alert extends Presentation<Alert> {
    public static final int $stable = 8;
    private final AlertEventListener eventListener;
    private final AlertSettings settings;

    public final AlertSettings getSettings() {
        return this.settings;
    }

    public final AlertEventListener getEventListener() {
        return this.eventListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Alert(AlertSettings alertSettings, AlertEventListener alertEventListener) {
        super(alertEventListener, null);
        Intrinsics.checkNotNullParameter(alertSettings, SecretConfig.PREFS_NAME);
        Intrinsics.checkNotNullParameter(alertEventListener, "eventListener");
        this.settings = alertSettings;
        this.eventListener = alertEventListener;
    }
}
