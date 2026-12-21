package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaText", "", "isEnabled", "Lkotlin/Function0;", "", "ctaAction", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Z", "()Z", "Lkotlin/jvm/functions/Function0;", "getCtaAction", "()Lkotlin/jvm/functions/Function0;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMbpUpdateMainCta {
    private final Function0<Unit> ctaAction;
    private final TextWithAccessibility ctaText;
    private final boolean isEnabled;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpUpdateMainCta)) {
            return false;
        }
        HawkeyeMbpUpdateMainCta hawkeyeMbpUpdateMainCta = (HawkeyeMbpUpdateMainCta) other;
        return Intrinsics.areEqual(this.ctaText, hawkeyeMbpUpdateMainCta.ctaText) && this.isEnabled == hawkeyeMbpUpdateMainCta.isEnabled && Intrinsics.areEqual(this.ctaAction, hawkeyeMbpUpdateMainCta.ctaAction);
    }

    public int hashCode() {
        int iHashCode = ((this.ctaText.hashCode() * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        Function0<Unit> function0 = this.ctaAction;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public String toString() {
        return "HawkeyeMbpUpdateMainCta(ctaText=" + this.ctaText + ", isEnabled=" + this.isEnabled + ", ctaAction=" + this.ctaAction + ")";
    }

    public HawkeyeMbpUpdateMainCta(TextWithAccessibility textWithAccessibility, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaText");
        this.ctaText = textWithAccessibility;
        this.isEnabled = z;
        this.ctaAction = function0;
    }

    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final Function0<Unit> getCtaAction() {
        return this.ctaAction;
    }
}
