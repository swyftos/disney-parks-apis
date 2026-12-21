package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TipSelectorActionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/model/CustomTipActionData;", "Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "otherAmountText", "", "isOtherAmountFocused", "", "<init>", "(Ljava/lang/String;Z)V", "getOtherAmountText", "()Ljava/lang/String;", "setOtherAmountText", "(Ljava/lang/String;)V", "()Z", "setOtherAmountFocused", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class CustomTipActionData extends TipSelectorActionModel {
    private boolean isOtherAmountFocused;
    private String otherAmountText;

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomTipActionData() {
        String str = null;
        this(str, false, 3, str);
    }

    public /* synthetic */ CustomTipActionData(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
    }

    public final String getOtherAmountText() {
        return this.otherAmountText;
    }

    public final void setOtherAmountText(String str) {
        this.otherAmountText = str;
    }

    /* JADX INFO: renamed from: isOtherAmountFocused, reason: from getter */
    public final boolean getIsOtherAmountFocused() {
        return this.isOtherAmountFocused;
    }

    public final void setOtherAmountFocused(boolean z) {
        this.isOtherAmountFocused = z;
    }

    public CustomTipActionData(String str, boolean z) {
        super(null, false, null, 7, null);
        this.otherAmountText = str;
        this.isOtherAmountFocused = z;
    }
}
