package com.adobe.marketing.mobile.aepcomposeui.state;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LargeImageCardUIState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/LargeImageCardUIState;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "dismissed", "", "displayed", "read", "(ZZLjava/lang/Boolean;)V", "getDismissed", "()Z", "getDisplayed", "getRead", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(ZZLjava/lang/Boolean;)Lcom/adobe/marketing/mobile/aepcomposeui/state/LargeImageCardUIState;", "equals", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class LargeImageCardUIState extends AepCardUIState {
    public static final int $stable = 0;
    private final boolean dismissed;
    private final boolean displayed;
    private final Boolean read;

    public LargeImageCardUIState() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ LargeImageCardUIState copy$default(LargeImageCardUIState largeImageCardUIState, boolean z, boolean z2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = largeImageCardUIState.dismissed;
        }
        if ((i & 2) != 0) {
            z2 = largeImageCardUIState.displayed;
        }
        if ((i & 4) != 0) {
            bool = largeImageCardUIState.read;
        }
        return largeImageCardUIState.copy(z, z2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDismissed() {
        return this.dismissed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDisplayed() {
        return this.displayed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getRead() {
        return this.read;
    }

    public final LargeImageCardUIState copy(boolean dismissed, boolean displayed, Boolean read) {
        return new LargeImageCardUIState(dismissed, displayed, read);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LargeImageCardUIState)) {
            return false;
        }
        LargeImageCardUIState largeImageCardUIState = (LargeImageCardUIState) other;
        return this.dismissed == largeImageCardUIState.dismissed && this.displayed == largeImageCardUIState.displayed && Intrinsics.areEqual(this.read, largeImageCardUIState.read);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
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
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        Boolean bool = this.read;
        return i2 + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "LargeImageCardUIState(dismissed=" + this.dismissed + ", displayed=" + this.displayed + ", read=" + this.read + ')';
    }

    public /* synthetic */ LargeImageCardUIState(boolean z, boolean z2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : bool);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState
    public boolean getDismissed() {
        return this.dismissed;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState
    public boolean getDisplayed() {
        return this.displayed;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState
    public Boolean getRead() {
        return this.read;
    }

    public LargeImageCardUIState(boolean z, boolean z2, Boolean bool) {
        super(z, z2, bool);
        this.dismissed = z;
        this.displayed = z2;
        this.read = bool;
    }
}
