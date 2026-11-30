package com.disney.commerce.hkdlcommercelib.features.productdetail;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/AdditionalInformationDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "content", "titleContentDescription", C4Constants.LogDomain.DEFAULT, "contentContentDescription", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/CharSequence;", "getContent", "getTitleContentDescription", "()Ljava/lang/String;", "getContentContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AdditionalInformationDisplayModel {
    public static final int $stable = 8;
    private final CharSequence content;
    private final String contentContentDescription;
    private final CharSequence title;
    private final String titleContentDescription;

    public AdditionalInformationDisplayModel(CharSequence charSequence, CharSequence charSequence2, String str, String str2) {
        Intrinsics.checkNotNullParameter(charSequence, "title");
        Intrinsics.checkNotNullParameter(charSequence2, "content");
        Intrinsics.checkNotNullParameter(str, "titleContentDescription");
        Intrinsics.checkNotNullParameter(str2, "contentContentDescription");
        this.title = charSequence;
        this.content = charSequence2;
        this.titleContentDescription = str;
        this.contentContentDescription = str2;
    }

    public static /* synthetic */ AdditionalInformationDisplayModel copy$default(AdditionalInformationDisplayModel additionalInformationDisplayModel, CharSequence charSequence, CharSequence charSequence2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = additionalInformationDisplayModel.title;
        }
        if ((i & 2) != 0) {
            charSequence2 = additionalInformationDisplayModel.content;
        }
        if ((i & 4) != 0) {
            str = additionalInformationDisplayModel.titleContentDescription;
        }
        if ((i & 8) != 0) {
            str2 = additionalInformationDisplayModel.contentContentDescription;
        }
        return additionalInformationDisplayModel.copy(charSequence, charSequence2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentContentDescription() {
        return this.contentContentDescription;
    }

    public final AdditionalInformationDisplayModel copy(CharSequence title, CharSequence content, String titleContentDescription, String contentContentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(titleContentDescription, "titleContentDescription");
        Intrinsics.checkNotNullParameter(contentContentDescription, "contentContentDescription");
        return new AdditionalInformationDisplayModel(title, content, titleContentDescription, contentContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalInformationDisplayModel)) {
            return false;
        }
        AdditionalInformationDisplayModel additionalInformationDisplayModel = (AdditionalInformationDisplayModel) other;
        return Intrinsics.areEqual(this.title, additionalInformationDisplayModel.title) && Intrinsics.areEqual(this.content, additionalInformationDisplayModel.content) && Intrinsics.areEqual(this.titleContentDescription, additionalInformationDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.contentContentDescription, additionalInformationDisplayModel.contentContentDescription);
    }

    public final CharSequence getContent() {
        return this.content;
    }

    public final String getContentContentDescription() {
        return this.contentContentDescription;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.content.hashCode()) * 31) + this.titleContentDescription.hashCode()) * 31) + this.contentContentDescription.hashCode();
    }

    public String toString() {
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.content;
        return "AdditionalInformationDisplayModel(title=" + ((Object) charSequence) + ", content=" + ((Object) charSequence2) + ", titleContentDescription=" + this.titleContentDescription + ", contentContentDescription=" + this.contentContentDescription + ")";
    }
}
