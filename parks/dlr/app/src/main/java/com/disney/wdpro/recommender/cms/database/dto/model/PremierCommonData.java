package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData;", "", "<init>", "()V", "productTitle", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$ProductTitle;", "getProductTitle", "()Ljava/util/Map;", "homeScreenTitle", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$HomeScreenTitle;", "getHomeScreenTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$HomeScreenTitle;", "ProductTitle", "HomeScreenTitle", "TextWithAccessibility", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class PremierCommonData {

    @Nullable
    private final HomeScreenTitle homeScreenTitle;

    @NotNull
    private final Map<String, ProductTitle> productTitle = MapsKt.emptyMap();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$HomeScreenTitle;", "", "gradientColor", "", "title", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$TextWithAccessibility;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$TextWithAccessibility;)V", "getGradientColor", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HomeScreenTitle {

        @Nullable
        private final String gradientColor;

        @Nullable
        private final TextWithAccessibility title;

        /* JADX WARN: Multi-variable type inference failed */
        public HomeScreenTitle() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ HomeScreenTitle copy$default(HomeScreenTitle homeScreenTitle, String str, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                str = homeScreenTitle.gradientColor;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = homeScreenTitle.title;
            }
            return homeScreenTitle.copy(str, textWithAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGradientColor() {
            return this.gradientColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final HomeScreenTitle copy(@Nullable String gradientColor, @Nullable TextWithAccessibility title) {
            return new HomeScreenTitle(gradientColor, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HomeScreenTitle)) {
                return false;
            }
            HomeScreenTitle homeScreenTitle = (HomeScreenTitle) other;
            return Intrinsics.areEqual(this.gradientColor, homeScreenTitle.gradientColor) && Intrinsics.areEqual(this.title, homeScreenTitle.title);
        }

        @Nullable
        public final String getGradientColor() {
            return this.gradientColor;
        }

        @Nullable
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.gradientColor;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.title;
            return iHashCode + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HomeScreenTitle(gradientColor=" + this.gradientColor + ", title=" + this.title + ")";
        }

        public HomeScreenTitle(@Nullable String str, @Nullable TextWithAccessibility textWithAccessibility) {
            this.gradientColor = str;
            this.title = textWithAccessibility;
        }

        public /* synthetic */ HomeScreenTitle(String str, TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : textWithAccessibility);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$ProductTitle;", "", "title", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProductTitle {

        @Nullable
        private final TextWithAccessibility title;

        /* JADX WARN: Illegal instructions before constructor call */
        public ProductTitle() {
            TextWithAccessibility textWithAccessibility = null;
            this(textWithAccessibility, 1, textWithAccessibility);
        }

        public static /* synthetic */ ProductTitle copy$default(ProductTitle productTitle, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = productTitle.title;
            }
            return productTitle.copy(textWithAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final ProductTitle copy(@Nullable TextWithAccessibility title) {
            return new ProductTitle(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductTitle) && Intrinsics.areEqual(this.title, ((ProductTitle) other).title);
        }

        @Nullable
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            TextWithAccessibility textWithAccessibility = this.title;
            if (textWithAccessibility == null) {
                return 0;
            }
            return textWithAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductTitle(title=" + this.title + ")";
        }

        public ProductTitle(@Nullable TextWithAccessibility textWithAccessibility) {
            this.title = textWithAccessibility;
        }

        public /* synthetic */ ProductTitle(TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : textWithAccessibility);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$TextWithAccessibility;", "", "accessibility", "", RecommenderThemerConstants.TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextWithAccessibility {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String text;

        /* JADX WARN: Illegal instructions before constructor call */
        public TextWithAccessibility() {
            String str = null;
            this(str, str, 3, str);
        }

        public static /* synthetic */ TextWithAccessibility copy$default(TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = textWithAccessibility.accessibility;
            }
            if ((i & 2) != 0) {
                str2 = textWithAccessibility.text;
            }
            return textWithAccessibility.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final TextWithAccessibility copy(@Nullable String accessibility, @Nullable String text) {
            return new TextWithAccessibility(accessibility, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextWithAccessibility)) {
                return false;
            }
            TextWithAccessibility textWithAccessibility = (TextWithAccessibility) other;
            return Intrinsics.areEqual(this.accessibility, textWithAccessibility.accessibility) && Intrinsics.areEqual(this.text, textWithAccessibility.text);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TextWithAccessibility(accessibility=" + this.accessibility + ", text=" + this.text + ")";
        }

        public TextWithAccessibility(@Nullable String str, @Nullable String str2) {
            this.accessibility = str;
            this.text = str2;
        }

        public /* synthetic */ TextWithAccessibility(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    @Nullable
    public final HomeScreenTitle getHomeScreenTitle() {
        return this.homeScreenTitle;
    }

    @NotNull
    public final Map<String, ProductTitle> getProductTitle() {
        return this.productTitle;
    }
}
