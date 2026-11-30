package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PresentationError.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/DismissFailed;", "Lcom/adobe/marketing/mobile/services/ui/PresentationError;", "reason", "", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "Lcom/adobe/marketing/mobile/services/ui/AlreadyDismissed;", "Lcom/adobe/marketing/mobile/services/ui/NoActivityToDetachFrom;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class DismissFailed implements PresentationError {
    public static final int $stable = 0;
    private final String reason;

    public /* synthetic */ DismissFailed(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private DismissFailed(String str) {
        this.reason = str;
    }

    public final String getReason() {
        return this.reason;
    }
}
