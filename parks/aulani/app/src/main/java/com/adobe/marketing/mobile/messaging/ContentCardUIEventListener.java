package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContentCardEventObserver.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H&J,\u0010\u0007\u001a\u00020\b2\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "", "onDismiss", "", "aepUI", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "onDisplay", "onInteract", "", "interactionId", "", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface ContentCardUIEventListener {
    void onDismiss(AepUI<?, ?> aepUI);

    void onDisplay(AepUI<?, ?> aepUI);

    boolean onInteract(AepUI<?, ?> aepUI, String interactionId, String actionUrl);
}
