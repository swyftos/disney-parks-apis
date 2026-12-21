package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectorPagerItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/SelectorPagerItem;", "", "", AnalyticsConstants.EVENT_ID, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class SelectorPagerItem {
    private final String id;
    private final TextWithAccessibility text;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectorPagerItem)) {
            return false;
        }
        SelectorPagerItem selectorPagerItem = (SelectorPagerItem) other;
        return Intrinsics.areEqual(this.id, selectorPagerItem.id) && Intrinsics.areEqual(this.text, selectorPagerItem.text);
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.text.hashCode();
    }

    public String toString() {
        return "SelectorPagerItem(id=" + this.id + ", text=" + this.text + ")";
    }

    public SelectorPagerItem(String str, TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
        this.id = str;
        this.text = textWithAccessibility;
    }

    public final String getId() {
        return this.id;
    }

    public final TextWithAccessibility getText() {
        return this.text;
    }
}
