package com.adobe.marketing.mobile.aepcomposeui.state;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SmallImageCardUIState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/SmallImageCardUIState;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "dismissed", "", "displayed", "(ZZ)V", "getDismissed", "()Z", "getDisplayed", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SmallImageCardUIState extends AepCardUIState {
    public static final int $stable = 0;
    private final boolean dismissed;
    private final boolean displayed;

    /* JADX WARN: Illegal instructions before constructor call */
    public SmallImageCardUIState() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ SmallImageCardUIState copy$default(SmallImageCardUIState smallImageCardUIState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = smallImageCardUIState.dismissed;
        }
        if ((i & 2) != 0) {
            z2 = smallImageCardUIState.displayed;
        }
        return smallImageCardUIState.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDismissed() {
        return this.dismissed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDisplayed() {
        return this.displayed;
    }

    public final SmallImageCardUIState copy(boolean dismissed, boolean displayed) {
        return new SmallImageCardUIState(dismissed, displayed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmallImageCardUIState)) {
            return false;
        }
        SmallImageCardUIState smallImageCardUIState = (SmallImageCardUIState) other;
        return this.dismissed == smallImageCardUIState.dismissed && this.displayed == smallImageCardUIState.displayed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z = this.dismissed;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.displayed;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "SmallImageCardUIState(dismissed=" + this.dismissed + ", displayed=" + this.displayed + ')';
    }

    public /* synthetic */ SmallImageCardUIState(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState
    public boolean getDismissed() {
        return this.dismissed;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState
    public boolean getDisplayed() {
        return this.displayed;
    }

    public SmallImageCardUIState(boolean z, boolean z2) {
        super(false, false, 3, null);
        this.dismissed = z;
        this.displayed = z2;
    }
}
