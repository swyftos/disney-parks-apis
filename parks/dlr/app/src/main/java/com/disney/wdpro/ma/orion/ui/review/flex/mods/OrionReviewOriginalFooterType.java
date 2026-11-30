package com.disney.wdpro.ma.orion.ui.review.flex.mods;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0012\u0010\f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0012\u0010\u000e\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "", "<init>", "()V", "originalTitle", "", "getOriginalTitle", "()Ljava/lang/String;", "experienceName", "getExperienceName", "redeemBetween", "getRedeemBetween", "partySize", "getPartySize", "description", "getDescription", "OrionReviewOriginalExperienceFooter", "OrionReviewOriginalTimeFooter", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType$OrionReviewOriginalExperienceFooter;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType$OrionReviewOriginalTimeFooter;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionReviewOriginalFooterType {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType$OrionReviewOriginalExperienceFooter;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "originalTitle", "", "experienceName", "redeemBetween", "partySize", "description", "thumbnail", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getOriginalTitle", "()Ljava/lang/String;", "getExperienceName", "getRedeemBetween", "getPartySize", "getDescription", "getThumbnail", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewOriginalExperienceFooter extends OrionReviewOriginalFooterType {
        public static final int $stable = 8;

        @NotNull
        private final String description;

        @NotNull
        private final String experienceName;

        @NotNull
        private final String originalTitle;

        @NotNull
        private final String partySize;

        @NotNull
        private final String redeemBetween;

        @NotNull
        private final MAAssetType thumbnail;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionReviewOriginalExperienceFooter(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull MAAssetType mAAssetType) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "originalTitle");
            Intrinsics.checkNotNullParameter(str2, "experienceName");
            Intrinsics.checkNotNullParameter(str3, "redeemBetween");
            Intrinsics.checkNotNullParameter(str4, "partySize");
            Intrinsics.checkNotNullParameter(str5, "description");
            Intrinsics.checkNotNullParameter(mAAssetType, "thumbnail");
            this.originalTitle = str;
            this.experienceName = str2;
            this.redeemBetween = str3;
            this.partySize = str4;
            this.description = str5;
            this.thumbnail = mAAssetType;
        }

        public static /* synthetic */ OrionReviewOriginalExperienceFooter copy$default(OrionReviewOriginalExperienceFooter orionReviewOriginalExperienceFooter, String str, String str2, String str3, String str4, String str5, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionReviewOriginalExperienceFooter.originalTitle;
            }
            if ((i & 2) != 0) {
                str2 = orionReviewOriginalExperienceFooter.experienceName;
            }
            if ((i & 4) != 0) {
                str3 = orionReviewOriginalExperienceFooter.redeemBetween;
            }
            if ((i & 8) != 0) {
                str4 = orionReviewOriginalExperienceFooter.partySize;
            }
            if ((i & 16) != 0) {
                str5 = orionReviewOriginalExperienceFooter.description;
            }
            if ((i & 32) != 0) {
                mAAssetType = orionReviewOriginalExperienceFooter.thumbnail;
            }
            String str6 = str5;
            MAAssetType mAAssetType2 = mAAssetType;
            return orionReviewOriginalExperienceFooter.copy(str, str2, str3, str4, str6, mAAssetType2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOriginalTitle() {
            return this.originalTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getExperienceName() {
            return this.experienceName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRedeemBetween() {
            return this.redeemBetween;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPartySize() {
            return this.partySize;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MAAssetType getThumbnail() {
            return this.thumbnail;
        }

        @NotNull
        public final OrionReviewOriginalExperienceFooter copy(@NotNull String originalTitle, @NotNull String experienceName, @NotNull String redeemBetween, @NotNull String partySize, @NotNull String description, @NotNull MAAssetType thumbnail) {
            Intrinsics.checkNotNullParameter(originalTitle, "originalTitle");
            Intrinsics.checkNotNullParameter(experienceName, "experienceName");
            Intrinsics.checkNotNullParameter(redeemBetween, "redeemBetween");
            Intrinsics.checkNotNullParameter(partySize, "partySize");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
            return new OrionReviewOriginalExperienceFooter(originalTitle, experienceName, redeemBetween, partySize, description, thumbnail);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewOriginalExperienceFooter)) {
                return false;
            }
            OrionReviewOriginalExperienceFooter orionReviewOriginalExperienceFooter = (OrionReviewOriginalExperienceFooter) other;
            return Intrinsics.areEqual(this.originalTitle, orionReviewOriginalExperienceFooter.originalTitle) && Intrinsics.areEqual(this.experienceName, orionReviewOriginalExperienceFooter.experienceName) && Intrinsics.areEqual(this.redeemBetween, orionReviewOriginalExperienceFooter.redeemBetween) && Intrinsics.areEqual(this.partySize, orionReviewOriginalExperienceFooter.partySize) && Intrinsics.areEqual(this.description, orionReviewOriginalExperienceFooter.description) && Intrinsics.areEqual(this.thumbnail, orionReviewOriginalExperienceFooter.thumbnail);
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getDescription() {
            return this.description;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getExperienceName() {
            return this.experienceName;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getOriginalTitle() {
            return this.originalTitle;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getPartySize() {
            return this.partySize;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getRedeemBetween() {
            return this.redeemBetween;
        }

        @NotNull
        public final MAAssetType getThumbnail() {
            return this.thumbnail;
        }

        public int hashCode() {
            return (((((((((this.originalTitle.hashCode() * 31) + this.experienceName.hashCode()) * 31) + this.redeemBetween.hashCode()) * 31) + this.partySize.hashCode()) * 31) + this.description.hashCode()) * 31) + this.thumbnail.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionReviewOriginalExperienceFooter(originalTitle=" + this.originalTitle + ", experienceName=" + this.experienceName + ", redeemBetween=" + this.redeemBetween + ", partySize=" + this.partySize + ", description=" + this.description + ", thumbnail=" + this.thumbnail + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType$OrionReviewOriginalTimeFooter;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "originalTitle", "", "experienceName", "redeemBetween", "partySize", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOriginalTitle", "()Ljava/lang/String;", "getExperienceName", "getRedeemBetween", "getPartySize", "getDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewOriginalTimeFooter extends OrionReviewOriginalFooterType {
        public static final int $stable = 0;

        @NotNull
        private final String description;

        @NotNull
        private final String experienceName;

        @NotNull
        private final String originalTitle;

        @NotNull
        private final String partySize;

        @NotNull
        private final String redeemBetween;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionReviewOriginalTimeFooter(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "originalTitle");
            Intrinsics.checkNotNullParameter(str2, "experienceName");
            Intrinsics.checkNotNullParameter(str3, "redeemBetween");
            Intrinsics.checkNotNullParameter(str4, "partySize");
            Intrinsics.checkNotNullParameter(str5, "description");
            this.originalTitle = str;
            this.experienceName = str2;
            this.redeemBetween = str3;
            this.partySize = str4;
            this.description = str5;
        }

        public static /* synthetic */ OrionReviewOriginalTimeFooter copy$default(OrionReviewOriginalTimeFooter orionReviewOriginalTimeFooter, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionReviewOriginalTimeFooter.originalTitle;
            }
            if ((i & 2) != 0) {
                str2 = orionReviewOriginalTimeFooter.experienceName;
            }
            if ((i & 4) != 0) {
                str3 = orionReviewOriginalTimeFooter.redeemBetween;
            }
            if ((i & 8) != 0) {
                str4 = orionReviewOriginalTimeFooter.partySize;
            }
            if ((i & 16) != 0) {
                str5 = orionReviewOriginalTimeFooter.description;
            }
            String str6 = str5;
            String str7 = str3;
            return orionReviewOriginalTimeFooter.copy(str, str2, str7, str4, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOriginalTitle() {
            return this.originalTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getExperienceName() {
            return this.experienceName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRedeemBetween() {
            return this.redeemBetween;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPartySize() {
            return this.partySize;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final OrionReviewOriginalTimeFooter copy(@NotNull String originalTitle, @NotNull String experienceName, @NotNull String redeemBetween, @NotNull String partySize, @NotNull String description) {
            Intrinsics.checkNotNullParameter(originalTitle, "originalTitle");
            Intrinsics.checkNotNullParameter(experienceName, "experienceName");
            Intrinsics.checkNotNullParameter(redeemBetween, "redeemBetween");
            Intrinsics.checkNotNullParameter(partySize, "partySize");
            Intrinsics.checkNotNullParameter(description, "description");
            return new OrionReviewOriginalTimeFooter(originalTitle, experienceName, redeemBetween, partySize, description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewOriginalTimeFooter)) {
                return false;
            }
            OrionReviewOriginalTimeFooter orionReviewOriginalTimeFooter = (OrionReviewOriginalTimeFooter) other;
            return Intrinsics.areEqual(this.originalTitle, orionReviewOriginalTimeFooter.originalTitle) && Intrinsics.areEqual(this.experienceName, orionReviewOriginalTimeFooter.experienceName) && Intrinsics.areEqual(this.redeemBetween, orionReviewOriginalTimeFooter.redeemBetween) && Intrinsics.areEqual(this.partySize, orionReviewOriginalTimeFooter.partySize) && Intrinsics.areEqual(this.description, orionReviewOriginalTimeFooter.description);
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getDescription() {
            return this.description;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getExperienceName() {
            return this.experienceName;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getOriginalTitle() {
            return this.originalTitle;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getPartySize() {
            return this.partySize;
        }

        @Override // com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType
        @NotNull
        public String getRedeemBetween() {
            return this.redeemBetween;
        }

        public int hashCode() {
            return (((((((this.originalTitle.hashCode() * 31) + this.experienceName.hashCode()) * 31) + this.redeemBetween.hashCode()) * 31) + this.partySize.hashCode()) * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionReviewOriginalTimeFooter(originalTitle=" + this.originalTitle + ", experienceName=" + this.experienceName + ", redeemBetween=" + this.redeemBetween + ", partySize=" + this.partySize + ", description=" + this.description + ")";
        }
    }

    public /* synthetic */ OrionReviewOriginalFooterType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getDescription();

    @NotNull
    public abstract String getExperienceName();

    @NotNull
    public abstract String getOriginalTitle();

    @NotNull
    public abstract String getPartySize();

    @NotNull
    public abstract String getRedeemBetween();

    private OrionReviewOriginalFooterType() {
    }
}
