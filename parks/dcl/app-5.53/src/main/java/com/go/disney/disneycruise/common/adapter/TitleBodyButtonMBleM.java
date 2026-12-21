package com.go.disney.disneycruise.common.adapter;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TitleBodyButtonRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TitleBodyButtonMBleM;", "Lcom/go/disney/disneycruise/common/adapter/TitleBodyButtonModel;", "", "title", "accessibilityTitle", "body", "accessibilityBody", "Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getAccessibilityTitle", "getBody", "getAccessibilityBody", "Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "getCta", "()Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class TitleBodyButtonMBleM implements TitleBodyButtonModel {
    private final String accessibilityBody;
    private final String accessibilityTitle;
    private final String body;
    private final RoundedButtonModel cta;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleBodyButtonMBleM)) {
            return false;
        }
        TitleBodyButtonMBleM titleBodyButtonMBleM = (TitleBodyButtonMBleM) other;
        return Intrinsics.areEqual(this.title, titleBodyButtonMBleM.title) && Intrinsics.areEqual(this.accessibilityTitle, titleBodyButtonMBleM.accessibilityTitle) && Intrinsics.areEqual(this.body, titleBodyButtonMBleM.body) && Intrinsics.areEqual(this.accessibilityBody, titleBodyButtonMBleM.accessibilityBody) && Intrinsics.areEqual(this.cta, titleBodyButtonMBleM.cta);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.accessibilityTitle.hashCode()) * 31) + this.body.hashCode()) * 31) + this.accessibilityBody.hashCode()) * 31) + this.cta.hashCode();
    }

    public String toString() {
        return "TitleBodyButtonMBleM(title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", body=" + this.body + ", accessibilityBody=" + this.accessibilityBody + ", cta=" + this.cta + ')';
    }

    public TitleBodyButtonMBleM(String str, String str2, String str3, String str4, RoundedButtonModel roundedButtonModel) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "accessibilityTitle");
        Intrinsics.checkNotNullParameter(str3, "body");
        Intrinsics.checkNotNullParameter(str4, "accessibilityBody");
        Intrinsics.checkNotNullParameter(roundedButtonModel, "cta");
        this.title = str;
        this.accessibilityTitle = str2;
        this.body = str3;
        this.accessibilityBody = str4;
        this.cta = roundedButtonModel;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getBody() {
        return this.body;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getAccessibilityBody() {
        return this.accessibilityBody;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public RoundedButtonModel getCta() {
        return this.cta;
    }
}
