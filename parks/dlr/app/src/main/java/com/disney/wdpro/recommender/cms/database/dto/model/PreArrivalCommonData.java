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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData;", "", "<init>", "()V", "productTitle", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$ProductTitle;", "getProductTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$ProductTitle;", "ProductTitle", "Title", "TextWithAccessibility", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class PreArrivalCommonData {

    @Nullable
    private final ProductTitle productTitle;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$ProductTitle;", "", "multiPass", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$Title;", "<init>", "(Ljava/util/Map;)V", "getMultiPass", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProductTitle {

        @NotNull
        private final Map<String, Title> multiPass;

        /* JADX WARN: Illegal instructions before constructor call */
        public ProductTitle() {
            Map map = null;
            this(map, 1, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductTitle copy$default(ProductTitle productTitle, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = productTitle.multiPass;
            }
            return productTitle.copy(map);
        }

        @NotNull
        public final Map<String, Title> component1() {
            return this.multiPass;
        }

        @NotNull
        public final ProductTitle copy(@NotNull Map<String, Title> multiPass) {
            Intrinsics.checkNotNullParameter(multiPass, "multiPass");
            return new ProductTitle(multiPass);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductTitle) && Intrinsics.areEqual(this.multiPass, ((ProductTitle) other).multiPass);
        }

        @NotNull
        public final Map<String, Title> getMultiPass() {
            return this.multiPass;
        }

        public int hashCode() {
            return this.multiPass.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductTitle(multiPass=" + this.multiPass + ")";
        }

        public ProductTitle(@NotNull Map<String, Title> map) {
            Intrinsics.checkNotNullParameter(map, "multiPass");
            this.multiPass = map;
        }

        public /* synthetic */ ProductTitle(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? MapsKt.emptyMap() : map);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$TextWithAccessibility;", "", "accessibility", "", RecommenderThemerConstants.TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$Title;", "", "title", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData$TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Title {

        @Nullable
        private final TextWithAccessibility title;

        /* JADX WARN: Illegal instructions before constructor call */
        public Title() {
            TextWithAccessibility textWithAccessibility = null;
            this(textWithAccessibility, 1, textWithAccessibility);
        }

        public static /* synthetic */ Title copy$default(Title title, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = title.title;
            }
            return title.copy(textWithAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final Title copy(@Nullable TextWithAccessibility title) {
            return new Title(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Title) && Intrinsics.areEqual(this.title, ((Title) other).title);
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
            return "Title(title=" + this.title + ")";
        }

        public Title(@Nullable TextWithAccessibility textWithAccessibility) {
            this.title = textWithAccessibility;
        }

        public /* synthetic */ Title(TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : textWithAccessibility);
        }
    }

    @Nullable
    public final ProductTitle getProductTitle() {
        return this.productTitle;
    }
}
