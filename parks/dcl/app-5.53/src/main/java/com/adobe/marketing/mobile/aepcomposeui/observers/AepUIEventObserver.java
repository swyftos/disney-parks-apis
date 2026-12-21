package com.adobe.marketing.mobile.aepcomposeui.observers;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: AepUIEventObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "", "onEvent", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AepUIEventObserver {
    void onEvent(UIEvent<?, ?> event);
}
