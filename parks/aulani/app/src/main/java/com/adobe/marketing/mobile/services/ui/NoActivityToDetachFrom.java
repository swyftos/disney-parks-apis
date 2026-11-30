package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PresentationError.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/NoActivityToDetachFrom;", "Lcom/adobe/marketing/mobile/services/ui/DismissFailed;", "()V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NoActivityToDetachFrom extends DismissFailed {
    public static final int $stable = 0;
    public static final NoActivityToDetachFrom INSTANCE = new NoActivityToDetachFrom();

    private NoActivityToDetachFrom() {
        super("No activity available to detach from.", null);
    }
}
