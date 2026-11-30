package com.adobe.marketing.mobile.aepcomposeui;

import com.adobe.marketing.mobile.aepcomposeui.state.LargeImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.LargeImageTemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LargeImageUI.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u000e\u0010\u0004\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/LargeImageUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/BaseAepUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/LargeImageCardUIState;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "state", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;Lcom/adobe/marketing/mobile/aepcomposeui/state/LargeImageCardUIState;)V", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LargeImageUI extends BaseAepUI<LargeImageTemplate, LargeImageCardUIState> {
    public static final int $stable = 8;
    private final LargeImageTemplate template;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LargeImageUI(LargeImageTemplate largeImageTemplate, LargeImageCardUIState largeImageCardUIState) {
        super(largeImageTemplate, largeImageCardUIState, null);
        Intrinsics.checkNotNullParameter(largeImageTemplate, MessagingConstants.ContentCard.UIKeys.TEMPLATE);
        Intrinsics.checkNotNullParameter(largeImageCardUIState, "state");
        this.template = largeImageTemplate;
    }
}
