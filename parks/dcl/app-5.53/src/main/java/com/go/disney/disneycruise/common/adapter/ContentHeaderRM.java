package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentHeaderRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ContentHeaderRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "categoryTag", "accessibilityCategoryTag", "title", "accessibilityTitle", "subtitle", "accessibilitySubtitle", "body", "accessibilityBody", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategoryTag", "getAccessibilityCategoryTag", "getTitle", "getAccessibilityTitle", "getSubtitle", "getAccessibilitySubtitle", "getBody", "getAccessibilityBody", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ContentHeaderRM implements RecyclerViewType {
    private final String accessibilityBody;
    private final String accessibilityCategoryTag;
    private final String accessibilitySubtitle;
    private final String accessibilityTitle;
    private final String body;
    private final String categoryTag;
    private final String subtitle;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentHeaderRM)) {
            return false;
        }
        ContentHeaderRM contentHeaderRM = (ContentHeaderRM) other;
        return Intrinsics.areEqual(this.categoryTag, contentHeaderRM.categoryTag) && Intrinsics.areEqual(this.accessibilityCategoryTag, contentHeaderRM.accessibilityCategoryTag) && Intrinsics.areEqual(this.title, contentHeaderRM.title) && Intrinsics.areEqual(this.accessibilityTitle, contentHeaderRM.accessibilityTitle) && Intrinsics.areEqual(this.subtitle, contentHeaderRM.subtitle) && Intrinsics.areEqual(this.accessibilitySubtitle, contentHeaderRM.accessibilitySubtitle) && Intrinsics.areEqual(this.body, contentHeaderRM.body) && Intrinsics.areEqual(this.accessibilityBody, contentHeaderRM.accessibilityBody);
    }

    public int getViewType() {
        return 169;
    }

    public int hashCode() {
        String str = this.categoryTag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibilityCategoryTag;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subtitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accessibilitySubtitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.body;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.accessibilityBody;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "ContentHeaderRM(categoryTag=" + this.categoryTag + ", accessibilityCategoryTag=" + this.accessibilityCategoryTag + ", title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", subtitle=" + this.subtitle + ", accessibilitySubtitle=" + this.accessibilitySubtitle + ", body=" + this.body + ", accessibilityBody=" + this.accessibilityBody + ')';
    }

    public ContentHeaderRM(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.categoryTag = str;
        this.accessibilityCategoryTag = str2;
        this.title = str3;
        this.accessibilityTitle = str4;
        this.subtitle = str5;
        this.accessibilitySubtitle = str6;
        this.body = str7;
        this.accessibilityBody = str8;
    }

    public final String getCategoryTag() {
        return this.categoryTag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getAccessibilitySubtitle() {
        return this.accessibilitySubtitle;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getAccessibilityBody() {
        return this.accessibilityBody;
    }
}
