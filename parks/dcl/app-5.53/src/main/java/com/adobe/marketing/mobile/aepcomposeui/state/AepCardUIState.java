package com.adobe.marketing.mobile.aepcomposeui.state;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AepCardUIState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "", "dismissed", "", "displayed", "(ZZ)V", "getDismissed", "()Z", "getDisplayed", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AepCardUIState {
    public static final int $stable = 0;
    private final boolean dismissed;
    private final boolean displayed;

    /* JADX WARN: Illegal instructions before constructor call */
    public AepCardUIState() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public AepCardUIState(boolean z, boolean z2) {
        this.dismissed = z;
        this.displayed = z2;
    }

    public /* synthetic */ AepCardUIState(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    public boolean getDismissed() {
        return this.dismissed;
    }

    public boolean getDisplayed() {
        return this.displayed;
    }
}
