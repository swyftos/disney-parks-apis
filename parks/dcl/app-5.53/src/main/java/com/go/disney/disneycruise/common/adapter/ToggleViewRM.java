package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToggleViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u001fR\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001a¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ToggleViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "text", "", "state", "enable", "toggleOnEventAccessibilityText", "toggleOffEventAccessibilityText", "showToggleFadeInAnimation", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Z)V", "", "getViewType", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Z", "getState", "()Z", "setState", "(Z)V", "getEnable", "setEnable", "getToggleOnEventAccessibilityText", "setToggleOnEventAccessibilityText", "(Ljava/lang/String;)V", "getToggleOffEventAccessibilityText", "setToggleOffEventAccessibilityText", "getShowToggleFadeInAnimation", "setShowToggleFadeInAnimation", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ToggleViewRM implements RecyclerViewType {
    private boolean enable;
    private boolean showToggleFadeInAnimation;
    private boolean state;
    private final String text;
    private String toggleOffEventAccessibilityText;
    private String toggleOnEventAccessibilityText;

    public int getViewType() {
        return 107;
    }

    public ToggleViewRM(String str, boolean z, boolean z2, String str2, String str3, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.state = z;
        this.enable = z2;
        this.toggleOnEventAccessibilityText = str2;
        this.toggleOffEventAccessibilityText = str3;
        this.showToggleFadeInAnimation = z3;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getState() {
        return this.state;
    }

    public final void setState(boolean z) {
        this.state = z;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final String getToggleOnEventAccessibilityText() {
        return this.toggleOnEventAccessibilityText;
    }

    public final String getToggleOffEventAccessibilityText() {
        return this.toggleOffEventAccessibilityText;
    }

    public final boolean getShowToggleFadeInAnimation() {
        return this.showToggleFadeInAnimation;
    }

    public final void setShowToggleFadeInAnimation(boolean z) {
        this.showToggleFadeInAnimation = z;
    }

    public boolean equals(Object other) {
        if (!Intrinsics.areEqual(ToggleViewRM.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.ToggleViewRM");
        ToggleViewRM toggleViewRM = (ToggleViewRM) other;
        return Intrinsics.areEqual(this.text, toggleViewRM.text) && this.state == toggleViewRM.state && this.enable == toggleViewRM.enable && this.showToggleFadeInAnimation == toggleViewRM.showToggleFadeInAnimation;
    }
}
