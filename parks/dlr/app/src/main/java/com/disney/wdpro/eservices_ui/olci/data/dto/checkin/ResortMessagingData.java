package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingDetailCopies;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;", "", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "", "mdxEmail", "profileEmail", OlciAnalyticsUtils.MOBILE_KEY, "copies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingDetailCopies;", "isOlciEdition", "", "resortMessagingTermsAndConditions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingDetailCopies;ZLjava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getMdxEmail", "getProfileEmail", "getMobile", "getCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingDetailCopies;", "()Z", "getResortMessagingTermsAndConditions", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResortMessagingData {
    public static final int $stable = 0;

    @Nullable
    private final ResortMessagingDetailCopies copies;

    @Nullable
    private final String email;
    private final boolean isOlciEdition;

    @NotNull
    private final String mdxEmail;

    @Nullable
    private final String mobile;

    @NotNull
    private final String profileEmail;

    @Nullable
    private final String resortMessagingTermsAndConditions;

    public ResortMessagingData() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    public static /* synthetic */ ResortMessagingData copy$default(ResortMessagingData resortMessagingData, String str, String str2, String str3, String str4, ResortMessagingDetailCopies resortMessagingDetailCopies, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resortMessagingData.email;
        }
        if ((i & 2) != 0) {
            str2 = resortMessagingData.mdxEmail;
        }
        if ((i & 4) != 0) {
            str3 = resortMessagingData.profileEmail;
        }
        if ((i & 8) != 0) {
            str4 = resortMessagingData.mobile;
        }
        if ((i & 16) != 0) {
            resortMessagingDetailCopies = resortMessagingData.copies;
        }
        if ((i & 32) != 0) {
            z = resortMessagingData.isOlciEdition;
        }
        if ((i & 64) != 0) {
            str5 = resortMessagingData.resortMessagingTermsAndConditions;
        }
        boolean z2 = z;
        String str6 = str5;
        ResortMessagingDetailCopies resortMessagingDetailCopies2 = resortMessagingDetailCopies;
        String str7 = str3;
        return resortMessagingData.copy(str, str2, str7, str4, resortMessagingDetailCopies2, z2, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMdxEmail() {
        return this.mdxEmail;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProfileEmail() {
        return this.profileEmail;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ResortMessagingDetailCopies getCopies() {
        return this.copies;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOlciEdition() {
        return this.isOlciEdition;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResortMessagingTermsAndConditions() {
        return this.resortMessagingTermsAndConditions;
    }

    @NotNull
    public final ResortMessagingData copy(@Nullable String email, @NotNull String mdxEmail, @NotNull String profileEmail, @Nullable String mobile, @Nullable ResortMessagingDetailCopies copies, boolean isOlciEdition, @Nullable String resortMessagingTermsAndConditions) {
        Intrinsics.checkNotNullParameter(mdxEmail, "mdxEmail");
        Intrinsics.checkNotNullParameter(profileEmail, "profileEmail");
        return new ResortMessagingData(email, mdxEmail, profileEmail, mobile, copies, isOlciEdition, resortMessagingTermsAndConditions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortMessagingData)) {
            return false;
        }
        ResortMessagingData resortMessagingData = (ResortMessagingData) other;
        return Intrinsics.areEqual(this.email, resortMessagingData.email) && Intrinsics.areEqual(this.mdxEmail, resortMessagingData.mdxEmail) && Intrinsics.areEqual(this.profileEmail, resortMessagingData.profileEmail) && Intrinsics.areEqual(this.mobile, resortMessagingData.mobile) && Intrinsics.areEqual(this.copies, resortMessagingData.copies) && this.isOlciEdition == resortMessagingData.isOlciEdition && Intrinsics.areEqual(this.resortMessagingTermsAndConditions, resortMessagingData.resortMessagingTermsAndConditions);
    }

    @Nullable
    public final ResortMessagingDetailCopies getCopies() {
        return this.copies;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getMdxEmail() {
        return this.mdxEmail;
    }

    @Nullable
    public final String getMobile() {
        return this.mobile;
    }

    @NotNull
    public final String getProfileEmail() {
        return this.profileEmail;
    }

    @Nullable
    public final String getResortMessagingTermsAndConditions() {
        return this.resortMessagingTermsAndConditions;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.mdxEmail.hashCode()) * 31) + this.profileEmail.hashCode()) * 31;
        String str2 = this.mobile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ResortMessagingDetailCopies resortMessagingDetailCopies = this.copies;
        int iHashCode3 = (((iHashCode2 + (resortMessagingDetailCopies == null ? 0 : resortMessagingDetailCopies.hashCode())) * 31) + Boolean.hashCode(this.isOlciEdition)) * 31;
        String str3 = this.resortMessagingTermsAndConditions;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isOlciEdition() {
        return this.isOlciEdition;
    }

    @NotNull
    public String toString() {
        return "ResortMessagingData(email=" + this.email + ", mdxEmail=" + this.mdxEmail + ", profileEmail=" + this.profileEmail + ", mobile=" + this.mobile + ", copies=" + this.copies + ", isOlciEdition=" + this.isOlciEdition + ", resortMessagingTermsAndConditions=" + this.resortMessagingTermsAndConditions + ")";
    }

    public ResortMessagingData(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable ResortMessagingDetailCopies resortMessagingDetailCopies, boolean z, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str2, "mdxEmail");
        Intrinsics.checkNotNullParameter(str3, "profileEmail");
        this.email = str;
        this.mdxEmail = str2;
        this.profileEmail = str3;
        this.mobile = str4;
        this.copies = resortMessagingDetailCopies;
        this.isOlciEdition = z;
        this.resortMessagingTermsAndConditions = str5;
    }

    public /* synthetic */ ResortMessagingData(String str, String str2, String str3, String str4, ResortMessagingDetailCopies resortMessagingDetailCopies, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : resortMessagingDetailCopies, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str5);
    }
}
