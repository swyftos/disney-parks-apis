package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonDescriptionViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0016\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonDescriptionViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "description", "", "textAppearance", "", "withoutTopAndBottomMargins", "", "accessibilityContentDescription", "marginBottom", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)V", "getDescription", "()Ljava/lang/String;", "getTextAppearance", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWithoutTopAndBottomMargins", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAccessibilityContentDescription", "getMarginBottom", "getViewType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonDescriptionViewRM implements RecyclerViewType {
    private final String accessibilityContentDescription;
    private final String description;
    private final Integer marginBottom;
    private final Integer textAppearance;
    private final Boolean withoutTopAndBottomMargins;

    public int getViewType() {
        return 109;
    }

    public CommonDescriptionViewRM(String str, Integer num, Boolean bool, String str2, Integer num2) {
        Intrinsics.checkNotNullParameter(str, "description");
        this.description = str;
        this.textAppearance = num;
        this.withoutTopAndBottomMargins = bool;
        this.accessibilityContentDescription = str2;
        this.marginBottom = num2;
    }

    public /* synthetic */ CommonDescriptionViewRM(String str, Integer num, Boolean bool, String str2, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : num2);
    }

    public final String getAccessibilityContentDescription() {
        return this.accessibilityContentDescription;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final Integer getTextAppearance() {
        return this.textAppearance;
    }

    public final Boolean getWithoutTopAndBottomMargins() {
        return this.withoutTopAndBottomMargins;
    }
}
