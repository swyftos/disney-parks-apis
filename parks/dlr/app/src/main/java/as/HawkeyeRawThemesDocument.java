package as;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: as.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0016J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Las/a;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", StringUtils.EMPTY, "Las/a$a;", "themeCategories", "Ljava/util/List;", "a", "()Ljava/util/List;", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawThemesDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final List<HawkeyeRawCategory> themeCategories;

    /* JADX INFO: renamed from: as.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Las/a$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "b", "text", "c", "accessibilityText", "a", StringUtils.EMPTY, "Las/a$b;", "themes", "Ljava/util/List;", "d", "()Ljava/util/List;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawCategory {

        @Nullable
        private final String accessibilityText;

        @Nullable
        private final String id;

        @Nullable
        private final String text;

        @Nullable
        private final List<HawkeyeRawColorTheme> themes;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final List<HawkeyeRawColorTheme> d() {
            return this.themes;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawCategory)) {
                return false;
            }
            HawkeyeRawCategory hawkeyeRawCategory = (HawkeyeRawCategory) other;
            return Intrinsics.areEqual(this.id, hawkeyeRawCategory.id) && Intrinsics.areEqual(this.text, hawkeyeRawCategory.text) && Intrinsics.areEqual(this.accessibilityText, hawkeyeRawCategory.accessibilityText) && Intrinsics.areEqual(this.themes, hawkeyeRawCategory.themes);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibilityText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<HawkeyeRawColorTheme> list = this.themes;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawCategory(id=" + this.id + ", text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", themes=" + this.themes + ")";
        }
    }

    /* JADX INFO: renamed from: as.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Las/a$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "mapIdentifier", "Ljava/lang/String;", "b", "title", "c", "titleAccessibility", "d", StringUtils.EMPTY, "colors", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawColorTheme {

        @Nullable
        private final List<String> colors;

        @Nullable
        private final String mapIdentifier;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        public final List<String> a() {
            return this.colors;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMapIdentifier() {
            return this.mapIdentifier;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawColorTheme)) {
                return false;
            }
            HawkeyeRawColorTheme hawkeyeRawColorTheme = (HawkeyeRawColorTheme) other;
            return Intrinsics.areEqual(this.mapIdentifier, hawkeyeRawColorTheme.mapIdentifier) && Intrinsics.areEqual(this.title, hawkeyeRawColorTheme.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawColorTheme.titleAccessibility) && Intrinsics.areEqual(this.colors, hawkeyeRawColorTheme.colors);
        }

        public int hashCode() {
            String str = this.mapIdentifier;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.titleAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<String> list = this.colors;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawColorTheme(mapIdentifier=" + this.mapIdentifier + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", colors=" + this.colors + ")";
        }
    }

    @Nullable
    public final List<HawkeyeRawCategory> a() {
        return this.themeCategories;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HawkeyeRawThemesDocument) && Intrinsics.areEqual(this.themeCategories, ((HawkeyeRawThemesDocument) other).themeCategories);
    }

    public int hashCode() {
        List<HawkeyeRawCategory> list = this.themeCategories;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        List<HawkeyeRawCategory> list = this.themeCategories;
        return (list == null || list.isEmpty()) ? new MagicAccessDocumentValidation.ValidationResult.Failed("themeCategories") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawThemesDocument(themeCategories=" + this.themeCategories + ")";
    }
}
