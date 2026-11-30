package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", MessageBundle.TITLE_ENTRY, "", "titleAccessibility", "legalCopy", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent$LegalParagraph;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getLegalCopy", "()Ljava/util/List;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LegalParagraph", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGenieLegalDetailsV2RawContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGenieLegalDetailsV2RawContent.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n1761#2,3:33\n*S KotlinDebug\n*F\n+ 1 OrionGenieLegalDetailsV2RawContent.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent\n*L\n25#1:33,3\n*E\n"})
public final /* data */ class OrionGenieLegalDetailsV2RawContent implements MagicAccessDocumentValidation {

    @SerializedName("copy")
    @Nullable
    private final List<LegalParagraph> legalCopy;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent$LegalParagraph;", "", "heading", "", "headingAccessibility", "paragraph", "paragraphAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getHeadingAccessibility", "getParagraph", "getParagraphAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalParagraph {

        @Nullable
        private final String heading;

        @Nullable
        private final String headingAccessibility;

        @Nullable
        private final String paragraph;

        @Nullable
        private final String paragraphAccessibility;

        public LegalParagraph(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.heading = str;
            this.headingAccessibility = str2;
            this.paragraph = str3;
            this.paragraphAccessibility = str4;
        }

        public static /* synthetic */ LegalParagraph copy$default(LegalParagraph legalParagraph, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = legalParagraph.heading;
            }
            if ((i & 2) != 0) {
                str2 = legalParagraph.headingAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = legalParagraph.paragraph;
            }
            if ((i & 8) != 0) {
                str4 = legalParagraph.paragraphAccessibility;
            }
            return legalParagraph.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeadingAccessibility() {
            return this.headingAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getParagraph() {
            return this.paragraph;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParagraphAccessibility() {
            return this.paragraphAccessibility;
        }

        @NotNull
        public final LegalParagraph copy(@Nullable String heading, @Nullable String headingAccessibility, @Nullable String paragraph, @Nullable String paragraphAccessibility) {
            return new LegalParagraph(heading, headingAccessibility, paragraph, paragraphAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalParagraph)) {
                return false;
            }
            LegalParagraph legalParagraph = (LegalParagraph) other;
            return Intrinsics.areEqual(this.heading, legalParagraph.heading) && Intrinsics.areEqual(this.headingAccessibility, legalParagraph.headingAccessibility) && Intrinsics.areEqual(this.paragraph, legalParagraph.paragraph) && Intrinsics.areEqual(this.paragraphAccessibility, legalParagraph.paragraphAccessibility);
        }

        @Nullable
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final String getHeadingAccessibility() {
            return this.headingAccessibility;
        }

        @Nullable
        public final String getParagraph() {
            return this.paragraph;
        }

        @Nullable
        public final String getParagraphAccessibility() {
            return this.paragraphAccessibility;
        }

        public int hashCode() {
            String str = this.heading;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.headingAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.paragraph;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.paragraphAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LegalParagraph(heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", paragraph=" + this.paragraph + ", paragraphAccessibility=" + this.paragraphAccessibility + ")";
        }
    }

    public OrionGenieLegalDetailsV2RawContent(@Nullable String str, @Nullable String str2, @Nullable List<LegalParagraph> list) {
        this.title = str;
        this.titleAccessibility = str2;
        this.legalCopy = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGenieLegalDetailsV2RawContent copy$default(OrionGenieLegalDetailsV2RawContent orionGenieLegalDetailsV2RawContent, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieLegalDetailsV2RawContent.title;
        }
        if ((i & 2) != 0) {
            str2 = orionGenieLegalDetailsV2RawContent.titleAccessibility;
        }
        if ((i & 4) != 0) {
            list = orionGenieLegalDetailsV2RawContent.legalCopy;
        }
        return orionGenieLegalDetailsV2RawContent.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    public final List<LegalParagraph> component3() {
        return this.legalCopy;
    }

    @NotNull
    public final OrionGenieLegalDetailsV2RawContent copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable List<LegalParagraph> legalCopy) {
        return new OrionGenieLegalDetailsV2RawContent(title, titleAccessibility, legalCopy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieLegalDetailsV2RawContent)) {
            return false;
        }
        OrionGenieLegalDetailsV2RawContent orionGenieLegalDetailsV2RawContent = (OrionGenieLegalDetailsV2RawContent) other;
        return Intrinsics.areEqual(this.title, orionGenieLegalDetailsV2RawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionGenieLegalDetailsV2RawContent.titleAccessibility) && Intrinsics.areEqual(this.legalCopy, orionGenieLegalDetailsV2RawContent.legalCopy);
    }

    @Nullable
    public final List<LegalParagraph> getLegalCopy() {
        return this.legalCopy;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<LegalParagraph> list = this.legalCopy;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        List<LegalParagraph> list = this.legalCopy;
        if (list != null) {
            List<LegalParagraph> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    String paragraph = ((LegalParagraph) it.next()).getParagraph();
                    if (!(paragraph == null || paragraph.length() == 0)) {
                        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
                    }
                }
            }
        }
        return new MagicAccessDocumentValidation.ValidationResult.Failed("legalCopy");
    }

    @NotNull
    public String toString() {
        return "OrionGenieLegalDetailsV2RawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", legalCopy=" + this.legalCopy + ")";
    }
}
