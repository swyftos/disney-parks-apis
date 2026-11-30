package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: UIService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J3\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u000e\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/UIService;", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "presentation", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "(Lcom/adobe/marketing/mobile/services/ui/Presentation;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;)Lcom/adobe/marketing/mobile/services/ui/Presentable;", "setPresentationDelegate", "", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface UIService {
    <T extends Presentation<T>> Presentable<T> create(T presentation, PresentationUtilityProvider presentationUtilityProvider);

    void setPresentationDelegate(PresentationDelegate presentationDelegate);
}
