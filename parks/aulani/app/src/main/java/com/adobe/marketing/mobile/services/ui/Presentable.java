package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ui.Presentation;
import kotlin.Metadata;

/* JADX INFO: compiled from: Presentable.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003:\u0001\fJ\b\u0010\u0004\u001a\u00020\u0005H&J\r\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0005H&¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentable;", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "", "dismiss", "", "getPresentation", "()Lcom/adobe/marketing/mobile/services/ui/Presentation;", "getState", "Lcom/adobe/marketing/mobile/services/ui/Presentable$State;", "hide", "show", "State", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface Presentable<T extends Presentation<?>> {

    /* JADX INFO: compiled from: Presentable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentable$State;", "", "(Ljava/lang/String;I)V", "VISIBLE", "HIDDEN", "DETACHED", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum State {
        VISIBLE,
        HIDDEN,
        DETACHED
    }

    void dismiss();

    T getPresentation();

    State getState();

    void hide();

    void show();
}
