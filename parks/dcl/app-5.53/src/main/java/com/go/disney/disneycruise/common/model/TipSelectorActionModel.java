package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TipSelectorActionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "Ljava/io/Serializable;", "tip", "Lcom/go/disney/disneycruise/common/model/TipValue;", "isUserInteracted", "", "fixedTipText", "", "<init>", "(Lcom/go/disney/disneycruise/common/model/TipValue;ZLjava/lang/String;)V", "getTip", "()Lcom/go/disney/disneycruise/common/model/TipValue;", "setTip", "(Lcom/go/disney/disneycruise/common/model/TipValue;)V", "()Z", "setUserInteracted", "(Z)V", "getFixedTipText", "()Ljava/lang/String;", "setFixedTipText", "(Ljava/lang/String;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class TipSelectorActionModel implements Serializable {
    private String fixedTipText;
    private boolean isUserInteracted;
    private TipValue tip;

    public TipSelectorActionModel() {
        this(null, false, null, 7, null);
    }

    public TipSelectorActionModel(TipValue tipValue, boolean z, String str) {
        Intrinsics.checkNotNullParameter(tipValue, "tip");
        this.tip = tipValue;
        this.isUserInteracted = z;
        this.fixedTipText = str;
    }

    public /* synthetic */ TipSelectorActionModel(TipValue tipValue, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? EmptyTip.INSTANCE : tipValue, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str);
    }

    public final TipValue getTip() {
        return this.tip;
    }

    public final void setTip(TipValue tipValue) {
        Intrinsics.checkNotNullParameter(tipValue, "<set-?>");
        this.tip = tipValue;
    }

    /* JADX INFO: renamed from: isUserInteracted, reason: from getter */
    public final boolean getIsUserInteracted() {
        return this.isUserInteracted;
    }

    public final void setUserInteracted(boolean z) {
        this.isUserInteracted = z;
    }

    public final String getFixedTipText() {
        return this.fixedTipText;
    }

    public final void setFixedTipText(String str) {
        this.fixedTipText = str;
    }
}
