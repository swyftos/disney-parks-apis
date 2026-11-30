package com.disney.wdpro.ma.detail.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLabelInfo;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "experienceTypeTitle", "", "experienceTitle", "experienceSubtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExperienceTypeTitle", "()Ljava/lang/String;", "getExperienceTitle", "getExperienceSubtitle", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "Companion", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MADetailCMSLabelInfo implements MagicAccessDocumentValidation {

    @NotNull
    public static final String DAS = "das";

    @NotNull
    public static final String FDS = "fds";

    @NotNull
    public static final String FLEX = "flex";

    @NotNull
    public static final String INDIVIDUAL = "individual";

    @NotNull
    public static final String LRT = "lrt";

    @NotNull
    public static final String OTHER = "other";

    @NotNull
    public static final String RDS = "rds";

    @NotNull
    public static final String RHB = "rhb";

    @Nullable
    private final String experienceSubtitle;

    @Nullable
    private final String experienceTitle;

    @Nullable
    private final String experienceTypeTitle;

    public MADetailCMSLabelInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.experienceTypeTitle = str;
        this.experienceTitle = str2;
        this.experienceSubtitle = str3;
    }

    public static /* synthetic */ MADetailCMSLabelInfo copy$default(MADetailCMSLabelInfo mADetailCMSLabelInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mADetailCMSLabelInfo.experienceTypeTitle;
        }
        if ((i & 2) != 0) {
            str2 = mADetailCMSLabelInfo.experienceTitle;
        }
        if ((i & 4) != 0) {
            str3 = mADetailCMSLabelInfo.experienceSubtitle;
        }
        return mADetailCMSLabelInfo.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceTypeTitle() {
        return this.experienceTypeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceTitle() {
        return this.experienceTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExperienceSubtitle() {
        return this.experienceSubtitle;
    }

    @NotNull
    public final MADetailCMSLabelInfo copy(@Nullable String experienceTypeTitle, @Nullable String experienceTitle, @Nullable String experienceSubtitle) {
        return new MADetailCMSLabelInfo(experienceTypeTitle, experienceTitle, experienceSubtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MADetailCMSLabelInfo)) {
            return false;
        }
        MADetailCMSLabelInfo mADetailCMSLabelInfo = (MADetailCMSLabelInfo) other;
        return Intrinsics.areEqual(this.experienceTypeTitle, mADetailCMSLabelInfo.experienceTypeTitle) && Intrinsics.areEqual(this.experienceTitle, mADetailCMSLabelInfo.experienceTitle) && Intrinsics.areEqual(this.experienceSubtitle, mADetailCMSLabelInfo.experienceSubtitle);
    }

    @Nullable
    public final String getExperienceSubtitle() {
        return this.experienceSubtitle;
    }

    @Nullable
    public final String getExperienceTitle() {
        return this.experienceTitle;
    }

    @Nullable
    public final String getExperienceTypeTitle() {
        return this.experienceTypeTitle;
    }

    public int hashCode() {
        String str = this.experienceTypeTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.experienceTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.experienceSubtitle;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.experienceTypeTitle;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("experienceTypeTitle") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "MADetailCMSLabelInfo(experienceTypeTitle=" + this.experienceTypeTitle + ", experienceTitle=" + this.experienceTitle + ", experienceSubtitle=" + this.experienceSubtitle + ")";
    }
}
