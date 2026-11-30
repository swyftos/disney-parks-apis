package com.adobe.marketing.mobile.aepcomposeui.observers;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.InboxEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: AepInboxEventObserver.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepInboxEventObserver;", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "onInboxEvent", "", "event", "Lcom/adobe/marketing/mobile/aepcomposeui/InboxEvent;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface AepInboxEventObserver extends AepUIEventObserver {
    void onInboxEvent(InboxEvent event);
}
