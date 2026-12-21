package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template437.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template437;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "theme", "Ljava/lang/String;", "getTheme", "topPadding", "Ljava/lang/Integer;", "getTopPadding", "()Ljava/lang/Integer;", "bottomPadding", "getBottomPadding", "rightPadding", "getRightPadding", "leftPadding", "getLeftPadding", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template437 extends Template {
    private final Integer bottomPadding;
    private final Integer leftPadding;
    private final Integer rightPadding;
    private final String theme;
    private final Integer topPadding;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template437)) {
            return false;
        }
        Template437 template437 = (Template437) other;
        return Intrinsics.areEqual(this.theme, template437.theme) && Intrinsics.areEqual(this.topPadding, template437.topPadding) && Intrinsics.areEqual(this.bottomPadding, template437.bottomPadding) && Intrinsics.areEqual(this.rightPadding, template437.rightPadding) && Intrinsics.areEqual(this.leftPadding, template437.leftPadding);
    }

    public int hashCode() {
        String str = this.theme;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.topPadding;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.bottomPadding;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rightPadding;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.leftPadding;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template437(theme=" + this.theme + ", topPadding=" + this.topPadding + ", bottomPadding=" + this.bottomPadding + ", rightPadding=" + this.rightPadding + ", leftPadding=" + this.leftPadding + ')';
    }

    public final String getTheme() {
        return this.theme;
    }

    public final Integer getTopPadding() {
        return this.topPadding;
    }

    public final Integer getBottomPadding() {
        return this.bottomPadding;
    }

    public final Integer getRightPadding() {
        return this.rightPadding;
    }

    public final Integer getLeftPadding() {
        return this.leftPadding;
    }
}
