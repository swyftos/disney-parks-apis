package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TitleSectionBarRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TitleSectionBarRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "sectionTitle", "", "sectionStation", "sectionAccessibilityDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSectionTitle", "()Ljava/lang/String;", "getSectionStation", "getSectionAccessibilityDescription", "getViewType", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TitleSectionBarRM implements RecyclerViewType {
    private final String sectionAccessibilityDescription;
    private final String sectionStation;
    private final String sectionTitle;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return Constants.DEFAULT_CARD_HEIGHT;
    }

    public TitleSectionBarRM(String sectionTitle, String sectionStation, String sectionAccessibilityDescription) {
        Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
        Intrinsics.checkNotNullParameter(sectionStation, "sectionStation");
        Intrinsics.checkNotNullParameter(sectionAccessibilityDescription, "sectionAccessibilityDescription");
        this.sectionTitle = sectionTitle;
        this.sectionStation = sectionStation;
        this.sectionAccessibilityDescription = sectionAccessibilityDescription;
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
