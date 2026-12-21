package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TitleSectionBarRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TitleSectionBarRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "sectionTitle", "", "sectionStation", "sectionAccessibilityDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSectionTitle", "()Ljava/lang/String;", "getSectionStation", "getSectionAccessibilityDescription", "getViewType", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TitleSectionBarRM implements RecyclerViewType {
    private final String sectionAccessibilityDescription;
    private final String sectionStation;
    private final String sectionTitle;

    public int getViewType() {
        return Constants.DEFAULT_CARD_HEIGHT;
    }

    public TitleSectionBarRM(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "sectionTitle");
        Intrinsics.checkNotNullParameter(str2, "sectionStation");
        Intrinsics.checkNotNullParameter(str3, "sectionAccessibilityDescription");
        this.sectionTitle = str;
        this.sectionStation = str2;
        this.sectionAccessibilityDescription = str3;
    }

    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    public final String getSectionStation() {
        return this.sectionStation;
    }

    public final String getSectionAccessibilityDescription() {
        return this.sectionAccessibilityDescription;
    }
}
