package com.adobe.marketing.mobile.services.ui;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: PresentationError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Deprecated(message = "Use SuppressedByAppDeveloper instead", replaceWith = @ReplaceWith(expression = "SuppressedByAppDeveloper", imports = {}))
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/DelegateGateNotMet;", "Lcom/adobe/marketing/mobile/services/ui/ShowFailed;", "()V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DelegateGateNotMet extends ShowFailed {
    public static final int $stable = 0;
    public static final DelegateGateNotMet INSTANCE = new DelegateGateNotMet();

    private DelegateGateNotMet() {
        super("PresentationDelegate suppressed the presentation from being shown.", null);
    }
}
