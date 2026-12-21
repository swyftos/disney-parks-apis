package com.go.disney.disneycruise.common.model.alertmodel;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LeaveQueueAlertMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/model/alertmodel/Buttons;", "Ljava/io/Serializable;", "ctaNoButton", "Lcom/go/disney/disneycruise/common/model/alertmodel/CtaNoButton;", "ctaYesButton", "Lcom/go/disney/disneycruise/common/model/alertmodel/CtaYesButton;", "<init>", "(Lcom/go/disney/disneycruise/common/model/alertmodel/CtaNoButton;Lcom/go/disney/disneycruise/common/model/alertmodel/CtaYesButton;)V", "getCtaNoButton", "()Lcom/go/disney/disneycruise/common/model/alertmodel/CtaNoButton;", "getCtaYesButton", "()Lcom/go/disney/disneycruise/common/model/alertmodel/CtaYesButton;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Buttons implements Serializable {
    public static final int $stable = 0;
    private final CtaNoButton ctaNoButton;
    private final CtaYesButton ctaYesButton;

    /* JADX WARN: Multi-variable type inference failed */
    public Buttons() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Buttons copy$default(Buttons buttons, CtaNoButton ctaNoButton, CtaYesButton ctaYesButton, int i, Object obj) {
        if ((i & 1) != 0) {
            ctaNoButton = buttons.ctaNoButton;
        }
        if ((i & 2) != 0) {
            ctaYesButton = buttons.ctaYesButton;
        }
        return buttons.copy(ctaNoButton, ctaYesButton);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CtaNoButton getCtaNoButton() {
        return this.ctaNoButton;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CtaYesButton getCtaYesButton() {
        return this.ctaYesButton;
    }

    public final Buttons copy(CtaNoButton ctaNoButton, CtaYesButton ctaYesButton) {
        return new Buttons(ctaNoButton, ctaYesButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Buttons)) {
            return false;
        }
        Buttons buttons = (Buttons) other;
        return Intrinsics.areEqual(this.ctaNoButton, buttons.ctaNoButton) && Intrinsics.areEqual(this.ctaYesButton, buttons.ctaYesButton);
    }

    public int hashCode() {
        CtaNoButton ctaNoButton = this.ctaNoButton;
        int iHashCode = (ctaNoButton == null ? 0 : ctaNoButton.hashCode()) * 31;
        CtaYesButton ctaYesButton = this.ctaYesButton;
        return iHashCode + (ctaYesButton != null ? ctaYesButton.hashCode() : 0);
    }

    public String toString() {
        return "Buttons(ctaNoButton=" + this.ctaNoButton + ", ctaYesButton=" + this.ctaYesButton + ')';
    }

    public Buttons(CtaNoButton ctaNoButton, CtaYesButton ctaYesButton) {
        this.ctaNoButton = ctaNoButton;
        this.ctaYesButton = ctaYesButton;
    }

    public /* synthetic */ Buttons(CtaNoButton ctaNoButton, CtaYesButton ctaYesButton, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : ctaNoButton, (i & 2) != 0 ? null : ctaYesButton);
    }

    public final CtaNoButton getCtaNoButton() {
        return this.ctaNoButton;
    }

    public final CtaYesButton getCtaYesButton() {
        return this.ctaYesButton;
    }
}
