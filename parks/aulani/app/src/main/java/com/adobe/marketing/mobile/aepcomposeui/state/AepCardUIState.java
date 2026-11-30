package com.adobe.marketing.mobile.aepcomposeui.state;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: AepCardUIState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "", "dismissed", "", "displayed", "read", "(ZZLjava/lang/Boolean;)V", "getDismissed", "()Z", "getDisplayed", "getRead", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class AepCardUIState {
    public static final int $stable = 0;
    private final boolean dismissed;
    private final boolean displayed;
    private final Boolean read;

    public AepCardUIState(boolean z, boolean z2, Boolean bool) {
        this.dismissed = z;
        this.displayed = z2;
        this.read = bool;
    }

    public boolean getDismissed() {
        return this.dismissed;
    }

    public boolean getDisplayed() {
        return this.displayed;
    }

    public Boolean getRead() {
        return this.read;
    }
}
