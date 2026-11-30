package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jt\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/disney/id/android/model/LegalDisclosure;", C4Constants.LogDomain.DEFAULT, "disclosureCode", C4Constants.LogDomain.DEFAULT, "requiresActiveConsent", C4Constants.LogDomain.DEFAULT, "requiresActiveReview", "canBeDeferred", "sortingTag", "ruleType", "documents", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/LegalDocument;", UXProxyConstants.FlowControl.CONTENT_KEY, "Lcom/disney/id/android/model/LegalContent;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/model/LegalContent;)V", "getDisclosureCode", "()Ljava/lang/String;", "getRequiresActiveConsent", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRequiresActiveReview", "getCanBeDeferred", "getSortingTag", "getRuleType", "getDocuments", "()Ljava/util/List;", "getContent", "()Lcom/disney/id/android/model/LegalContent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/model/LegalContent;)Lcom/disney/id/android/model/LegalDisclosure;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LegalDisclosure {
    public static final int $stable = 8;

    @SerializedName("canBeDeferred")
    @Nullable
    private final Boolean canBeDeferred;

    @SerializedName(UXProxyConstants.FlowControl.CONTENT_KEY)
    @Nullable
    private final LegalContent content;

    @SerializedName("disclosureCode")
    @Nullable
    private final String disclosureCode;

    @SerializedName("documents")
    @Nullable
    private final List<LegalDocument> documents;

    @SerializedName("requiresActiveConsent")
    @Nullable
    private final Boolean requiresActiveConsent;

    @SerializedName("requiresActiveReview")
    @Nullable
    private final Boolean requiresActiveReview;

    @SerializedName("ruleType")
    @Nullable
    private final String ruleType;

    @SerializedName("sortingTag")
    @Nullable
    private final String sortingTag;

    public LegalDisclosure(@Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str2, @Nullable String str3, @Nullable List<LegalDocument> list, @Nullable LegalContent legalContent) {
        this.disclosureCode = str;
        this.requiresActiveConsent = bool;
        this.requiresActiveReview = bool2;
        this.canBeDeferred = bool3;
        this.sortingTag = str2;
        this.ruleType = str3;
        this.documents = list;
        this.content = legalContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegalDisclosure copy$default(LegalDisclosure legalDisclosure, String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, List list, LegalContent legalContent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = legalDisclosure.disclosureCode;
        }
        if ((i & 2) != 0) {
            bool = legalDisclosure.requiresActiveConsent;
        }
        if ((i & 4) != 0) {
            bool2 = legalDisclosure.requiresActiveReview;
        }
        if ((i & 8) != 0) {
            bool3 = legalDisclosure.canBeDeferred;
        }
        if ((i & 16) != 0) {
            str2 = legalDisclosure.sortingTag;
        }
        if ((i & 32) != 0) {
            str3 = legalDisclosure.ruleType;
        }
        if ((i & 64) != 0) {
            list = legalDisclosure.documents;
        }
        if ((i & 128) != 0) {
            legalContent = legalDisclosure.content;
        }
        List list2 = list;
        LegalContent legalContent2 = legalContent;
        String str4 = str2;
        String str5 = str3;
        return legalDisclosure.copy(str, bool, bool2, bool3, str4, str5, list2, legalContent2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisclosureCode() {
        return this.disclosureCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getRequiresActiveConsent() {
        return this.requiresActiveConsent;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getRequiresActiveReview() {
        return this.requiresActiveReview;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getCanBeDeferred() {
        return this.canBeDeferred;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSortingTag() {
        return this.sortingTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRuleType() {
        return this.ruleType;
    }

    @Nullable
    public final List<LegalDocument> component7() {
        return this.documents;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LegalContent getContent() {
        return this.content;
    }

    @NotNull
    public final LegalDisclosure copy(@Nullable String disclosureCode, @Nullable Boolean requiresActiveConsent, @Nullable Boolean requiresActiveReview, @Nullable Boolean canBeDeferred, @Nullable String sortingTag, @Nullable String ruleType, @Nullable List<LegalDocument> documents, @Nullable LegalContent content) {
        return new LegalDisclosure(disclosureCode, requiresActiveConsent, requiresActiveReview, canBeDeferred, sortingTag, ruleType, documents, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalDisclosure)) {
            return false;
        }
        LegalDisclosure legalDisclosure = (LegalDisclosure) other;
        return Intrinsics.areEqual(this.disclosureCode, legalDisclosure.disclosureCode) && Intrinsics.areEqual(this.requiresActiveConsent, legalDisclosure.requiresActiveConsent) && Intrinsics.areEqual(this.requiresActiveReview, legalDisclosure.requiresActiveReview) && Intrinsics.areEqual(this.canBeDeferred, legalDisclosure.canBeDeferred) && Intrinsics.areEqual(this.sortingTag, legalDisclosure.sortingTag) && Intrinsics.areEqual(this.ruleType, legalDisclosure.ruleType) && Intrinsics.areEqual(this.documents, legalDisclosure.documents) && Intrinsics.areEqual(this.content, legalDisclosure.content);
    }

    @Nullable
    public final Boolean getCanBeDeferred() {
        return this.canBeDeferred;
    }

    @Nullable
    public final LegalContent getContent() {
        return this.content;
    }

    @Nullable
    public final String getDisclosureCode() {
        return this.disclosureCode;
    }

    @Nullable
    public final List<LegalDocument> getDocuments() {
        return this.documents;
    }

    @Nullable
    public final Boolean getRequiresActiveConsent() {
        return this.requiresActiveConsent;
    }

    @Nullable
    public final Boolean getRequiresActiveReview() {
        return this.requiresActiveReview;
    }

    @Nullable
    public final String getRuleType() {
        return this.ruleType;
    }

    @Nullable
    public final String getSortingTag() {
        return this.sortingTag;
    }

    public int hashCode() {
        String str = this.disclosureCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.requiresActiveConsent;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.requiresActiveReview;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.canBeDeferred;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.sortingTag;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ruleType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<LegalDocument> list = this.documents;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        LegalContent legalContent = this.content;
        return iHashCode7 + (legalContent != null ? legalContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LegalDisclosure(disclosureCode=" + this.disclosureCode + ", requiresActiveConsent=" + this.requiresActiveConsent + ", requiresActiveReview=" + this.requiresActiveReview + ", canBeDeferred=" + this.canBeDeferred + ", sortingTag=" + this.sortingTag + ", ruleType=" + this.ruleType + ", documents=" + this.documents + ", content=" + this.content + ")";
    }
}
