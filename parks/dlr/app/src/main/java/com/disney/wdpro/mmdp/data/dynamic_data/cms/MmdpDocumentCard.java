package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003Jh\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\b\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCard;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "themeId", "", "name", "nameAccessibility", "barHexColor", "analyticsId", "isActive", "", "media", "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentMediaAsset;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getThemeId", "()Ljava/lang/String;", "getName", "getNameAccessibility", "getBarHexColor", "getAnalyticsId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMedia", "()Ljava/util/List;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCard;", "equals", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentCard implements MmdpDocumentValidation {

    @Nullable
    private final String analyticsId;

    @Nullable
    private final String barHexColor;

    @Nullable
    private final Boolean isActive;

    @Nullable
    private final List<MmdpDocumentMediaAsset> media;

    @Nullable
    private final String name;

    @Nullable
    private final String nameAccessibility;

    @Nullable
    private final String themeId;

    public MmdpDocumentCard(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable List<MmdpDocumentMediaAsset> list) {
        this.themeId = str;
        this.name = str2;
        this.nameAccessibility = str3;
        this.barHexColor = str4;
        this.analyticsId = str5;
        this.isActive = bool;
        this.media = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpDocumentCard copy$default(MmdpDocumentCard mmdpDocumentCard, String str, String str2, String str3, String str4, String str5, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpDocumentCard.themeId;
        }
        if ((i & 2) != 0) {
            str2 = mmdpDocumentCard.name;
        }
        if ((i & 4) != 0) {
            str3 = mmdpDocumentCard.nameAccessibility;
        }
        if ((i & 8) != 0) {
            str4 = mmdpDocumentCard.barHexColor;
        }
        if ((i & 16) != 0) {
            str5 = mmdpDocumentCard.analyticsId;
        }
        if ((i & 32) != 0) {
            bool = mmdpDocumentCard.isActive;
        }
        if ((i & 64) != 0) {
            list = mmdpDocumentCard.media;
        }
        Boolean bool2 = bool;
        List list2 = list;
        String str6 = str5;
        String str7 = str3;
        return mmdpDocumentCard.copy(str, str2, str7, str4, str6, bool2, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameAccessibility() {
        return this.nameAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBarHexColor() {
        return this.barHexColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnalyticsId() {
        return this.analyticsId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsActive() {
        return this.isActive;
    }

    @Nullable
    public final List<MmdpDocumentMediaAsset> component7() {
        return this.media;
    }

    @NotNull
    public final MmdpDocumentCard copy(@Nullable String themeId, @Nullable String name, @Nullable String nameAccessibility, @Nullable String barHexColor, @Nullable String analyticsId, @Nullable Boolean isActive, @Nullable List<MmdpDocumentMediaAsset> media) {
        return new MmdpDocumentCard(themeId, name, nameAccessibility, barHexColor, analyticsId, isActive, media);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDocumentCard)) {
            return false;
        }
        MmdpDocumentCard mmdpDocumentCard = (MmdpDocumentCard) other;
        return Intrinsics.areEqual(this.themeId, mmdpDocumentCard.themeId) && Intrinsics.areEqual(this.name, mmdpDocumentCard.name) && Intrinsics.areEqual(this.nameAccessibility, mmdpDocumentCard.nameAccessibility) && Intrinsics.areEqual(this.barHexColor, mmdpDocumentCard.barHexColor) && Intrinsics.areEqual(this.analyticsId, mmdpDocumentCard.analyticsId) && Intrinsics.areEqual(this.isActive, mmdpDocumentCard.isActive) && Intrinsics.areEqual(this.media, mmdpDocumentCard.media);
    }

    @Nullable
    public final String getAnalyticsId() {
        return this.analyticsId;
    }

    @Nullable
    public final String getBarHexColor() {
        return this.barHexColor;
    }

    @Nullable
    public final List<MmdpDocumentMediaAsset> getMedia() {
        return this.media;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getNameAccessibility() {
        return this.nameAccessibility;
    }

    @Nullable
    public final String getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        String str = this.themeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nameAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.barHexColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.analyticsId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isActive;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<MmdpDocumentMediaAsset> list = this.media;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    @Nullable
    public final Boolean isActive() {
        return this.isActive;
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        String str = this.themeId;
        if (str == null || str.length() == 0) {
            return new MmdpDocumentValidation.ValidationResult.Failed("themeId");
        }
        String str2 = this.name;
        if (str2 == null || str2.length() == 0) {
            return new MmdpDocumentValidation.ValidationResult.Failed("name");
        }
        String str3 = this.nameAccessibility;
        if (str3 == null || str3.length() == 0) {
            return new MmdpDocumentValidation.ValidationResult.Failed("nameAccessibility");
        }
        String str4 = this.barHexColor;
        return (str4 == null || str4.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("barHexColor") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentCard(themeId=" + this.themeId + ", name=" + this.name + ", nameAccessibility=" + this.nameAccessibility + ", barHexColor=" + this.barHexColor + ", analyticsId=" + this.analyticsId + ", isActive=" + this.isActive + ", media=" + this.media + ")";
    }
}
