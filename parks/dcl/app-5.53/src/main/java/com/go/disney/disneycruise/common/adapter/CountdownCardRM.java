package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CountdownCardRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CountdownCardRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "countdownValue", "", "countdownTitleAccessibility", "title", "body", "accessibilityBody", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCountdownValue", "Ljava/lang/String;", "getCountdownTitleAccessibility", "getTitle", "getBody", "getAccessibilityBody", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CountdownCardRM implements RecyclerViewType {
    private final String accessibilityBody;
    private final String body;
    private final String countdownTitleAccessibility;
    private final int countdownValue;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountdownCardRM)) {
            return false;
        }
        CountdownCardRM countdownCardRM = (CountdownCardRM) other;
        return this.countdownValue == countdownCardRM.countdownValue && Intrinsics.areEqual(this.countdownTitleAccessibility, countdownCardRM.countdownTitleAccessibility) && Intrinsics.areEqual(this.title, countdownCardRM.title) && Intrinsics.areEqual(this.body, countdownCardRM.body) && Intrinsics.areEqual(this.accessibilityBody, countdownCardRM.accessibilityBody);
    }

    public int getViewType() {
        return 177;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.countdownValue) * 31;
        String str = this.countdownTitleAccessibility;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31;
        String str2 = this.accessibilityBody;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CountdownCardRM(countdownValue=" + this.countdownValue + ", countdownTitleAccessibility=" + this.countdownTitleAccessibility + ", title=" + this.title + ", body=" + this.body + ", accessibilityBody=" + this.accessibilityBody + ')';
    }

    public CountdownCardRM(int i, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "body");
        this.countdownValue = i;
        this.countdownTitleAccessibility = str;
        this.title = str2;
        this.body = str3;
        this.accessibilityBody = str4;
    }

    public final int getCountdownValue() {
        return this.countdownValue;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }
}
