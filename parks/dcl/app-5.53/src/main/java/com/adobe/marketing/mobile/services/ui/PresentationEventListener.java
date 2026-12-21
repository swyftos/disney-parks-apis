package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.ui.Presentation;
import kotlin.Metadata;

/* JADX INFO: compiled from: PresentationEventListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&J\u001e\u0010\b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&J\u0016\u0010\f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/PresentationEventListener;", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "", "onDismiss", "", "presentable", "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "onError", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Lcom/adobe/marketing/mobile/services/ui/PresentationError;", "onHide", "onShow", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface PresentationEventListener<T extends Presentation<T>> {
    void onDismiss(Presentable<T> presentable);

    void onError(Presentable<T> presentable, PresentationError error);

    void onHide(Presentable<T> presentable);

    void onShow(Presentable<T> presentable);
}
