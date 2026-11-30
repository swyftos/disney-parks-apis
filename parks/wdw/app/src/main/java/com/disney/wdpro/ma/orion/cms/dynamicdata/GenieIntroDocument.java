package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003IJKB\u00ad\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010/\u001a\u000200H\u0016J\u0012\u0010/\u001a\u000200*\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0017HÆ\u0003JÏ\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006L"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "contentVersion", "", "pageTitle", "pageTitleAccessibility", "heroImg", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "topParagraph", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;", "bottomParagraph", "bulletItems", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionAssetAndParagraphDocument;", "primaryCTA", "primaryCTAAccessibility", "primaryCTAStyle", "secondaryCTA", "secondaryCTAAccessibility", "secondaryCTAStyle", "secondaryCTADescription", "secondaryCTADescriptionAccessibility", "seeEligibleExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionEligibleExperiencesDocument;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionEligibleExperiencesDocument;)V", "getContentVersion", "()Ljava/lang/String;", "getPageTitle", "getPageTitleAccessibility", "getHeroImg", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "getTopParagraph", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;", "getBottomParagraph", "getBulletItems", "()Ljava/util/List;", "getPrimaryCTA", "getPrimaryCTAAccessibility", "getPrimaryCTAStyle", "getSecondaryCTA", "getSecondaryCTAAccessibility", "getSecondaryCTAStyle", "getSecondaryCTADescription", "getSecondaryCTADescriptionAccessibility", "getSeeEligibleExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionEligibleExperiencesDocument;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "", "hashCode", "", "toString", "OrionAssetAndParagraphDocument", "OrionParagraphWithHeaderAndLinkDocument", "GenieIntroLinkTypeDocument", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCMSDynamicData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCMSDynamicData.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1145:1\n1#2:1146\n1869#3,2:1147\n*S KotlinDebug\n*F\n+ 1 OrionCMSDynamicData.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument\n*L\n477#1:1147,2\n*E\n"})
public final /* data */ class GenieIntroDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final OrionParagraphWithHeaderAndLinkDocument bottomParagraph;

    @Nullable
    private final List<OrionAssetAndParagraphDocument> bulletItems;

    @Nullable
    private final String contentVersion;

    @Nullable
    private final OrionLandingIntro.HeroImage heroImg;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String primaryCTA;

    @Nullable
    private final String primaryCTAAccessibility;

    @Nullable
    private final String primaryCTAStyle;

    @Nullable
    private final String secondaryCTA;

    @Nullable
    private final String secondaryCTAAccessibility;

    @Nullable
    private final String secondaryCTADescription;

    @Nullable
    private final String secondaryCTADescriptionAccessibility;

    @Nullable
    private final String secondaryCTAStyle;

    @Nullable
    private final OrionEligibleExperiencesDocument seeEligibleExperiences;

    @Nullable
    private final OrionParagraphWithHeaderAndLinkDocument topParagraph;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$GenieIntroLinkTypeDocument;", "", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SEE_ELIGIBLE_EXPERIENCES", "TERMS_AND_CONDITIONS", "DEEP_LINK", "NONE", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GenieIntroLinkTypeDocument {
        SEE_ELIGIBLE_EXPERIENCES("SEE_ELIGIBLE_EXPERIENCES"),
        TERMS_AND_CONDITIONS("TERMS_AND_CONDITIONS"),
        DEEP_LINK("DEEP_LINK"),
        NONE("NONE");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        GenieIntroLinkTypeDocument(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<GenieIntroLinkTypeDocument> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionAssetAndParagraphDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "assetId", "", "paragraph", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;)V", "getAssetId", "()Ljava/lang/String;", "getParagraph", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionCMSDynamicData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCMSDynamicData.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionAssetAndParagraphDocument\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1145:1\n1#2:1146\n*E\n"})
    public static final /* data */ class OrionAssetAndParagraphDocument implements MagicAccessDocumentValidation {

        @Nullable
        private final String assetId;

        @Nullable
        private final OrionParagraphWithHeaderAndLinkDocument paragraph;

        public OrionAssetAndParagraphDocument(@Nullable String str, @Nullable OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument) {
            this.assetId = str;
            this.paragraph = orionParagraphWithHeaderAndLinkDocument;
        }

        public static /* synthetic */ OrionAssetAndParagraphDocument copy$default(OrionAssetAndParagraphDocument orionAssetAndParagraphDocument, String str, OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionAssetAndParagraphDocument.assetId;
            }
            if ((i & 2) != 0) {
                orionParagraphWithHeaderAndLinkDocument = orionAssetAndParagraphDocument.paragraph;
            }
            return orionAssetAndParagraphDocument.copy(str, orionParagraphWithHeaderAndLinkDocument);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionParagraphWithHeaderAndLinkDocument getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final OrionAssetAndParagraphDocument copy(@Nullable String assetId, @Nullable OrionParagraphWithHeaderAndLinkDocument paragraph) {
            return new OrionAssetAndParagraphDocument(assetId, paragraph);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionAssetAndParagraphDocument)) {
                return false;
            }
            OrionAssetAndParagraphDocument orionAssetAndParagraphDocument = (OrionAssetAndParagraphDocument) other;
            return Intrinsics.areEqual(this.assetId, orionAssetAndParagraphDocument.assetId) && Intrinsics.areEqual(this.paragraph, orionAssetAndParagraphDocument.paragraph);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final OrionParagraphWithHeaderAndLinkDocument getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument = this.paragraph;
            return iHashCode + (orionParagraphWithHeaderAndLinkDocument != null ? orionParagraphWithHeaderAndLinkDocument.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            MagicAccessDocumentValidation.ValidationResult failed;
            String str = this.assetId;
            MagicAccessDocumentValidation.ValidationResult.Successful failed2 = (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("assetId") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
            OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument = this.paragraph;
            if (orionParagraphWithHeaderAndLinkDocument == null || (failed = orionParagraphWithHeaderAndLinkDocument.isValid()) == null) {
                failed = new MagicAccessDocumentValidation.ValidationResult.Failed("paragraph");
            }
            return failed2.plus(failed);
        }

        @NotNull
        public String toString() {
            return "OrionAssetAndParagraphDocument(assetId=" + this.assetId + ", paragraph=" + this.paragraph + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$OrionParagraphWithHeaderAndLinkDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "headerText", "", "headerAccessibility", "bodyText", "bodyAccessibility", "linkText", "linkTextAccessibility", "linkType", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$GenieIntroLinkTypeDocument;", "deeplinkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$GenieIntroLinkTypeDocument;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getHeaderAccessibility", "getBodyText", "getBodyAccessibility", "getLinkText", "getLinkTextAccessibility", "getLinkType", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$GenieIntroLinkTypeDocument;", "getDeeplinkId", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionParagraphWithHeaderAndLinkDocument implements MagicAccessDocumentValidation {

        @Nullable
        private final String bodyAccessibility;

        @Nullable
        private final String bodyText;

        @Nullable
        private final String deeplinkId;

        @Nullable
        private final String headerAccessibility;

        @Nullable
        private final String headerText;

        @Nullable
        private final String linkText;

        @Nullable
        private final String linkTextAccessibility;

        @Nullable
        private final GenieIntroLinkTypeDocument linkType;

        public OrionParagraphWithHeaderAndLinkDocument(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable GenieIntroLinkTypeDocument genieIntroLinkTypeDocument, @Nullable String str7) {
            this.headerText = str;
            this.headerAccessibility = str2;
            this.bodyText = str3;
            this.bodyAccessibility = str4;
            this.linkText = str5;
            this.linkTextAccessibility = str6;
            this.linkType = genieIntroLinkTypeDocument;
            this.deeplinkId = str7;
        }

        public static /* synthetic */ OrionParagraphWithHeaderAndLinkDocument copy$default(OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument, String str, String str2, String str3, String str4, String str5, String str6, GenieIntroLinkTypeDocument genieIntroLinkTypeDocument, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionParagraphWithHeaderAndLinkDocument.headerText;
            }
            if ((i & 2) != 0) {
                str2 = orionParagraphWithHeaderAndLinkDocument.headerAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionParagraphWithHeaderAndLinkDocument.bodyText;
            }
            if ((i & 8) != 0) {
                str4 = orionParagraphWithHeaderAndLinkDocument.bodyAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orionParagraphWithHeaderAndLinkDocument.linkText;
            }
            if ((i & 32) != 0) {
                str6 = orionParagraphWithHeaderAndLinkDocument.linkTextAccessibility;
            }
            if ((i & 64) != 0) {
                genieIntroLinkTypeDocument = orionParagraphWithHeaderAndLinkDocument.linkType;
            }
            if ((i & 128) != 0) {
                str7 = orionParagraphWithHeaderAndLinkDocument.deeplinkId;
            }
            GenieIntroLinkTypeDocument genieIntroLinkTypeDocument2 = genieIntroLinkTypeDocument;
            String str8 = str7;
            String str9 = str5;
            String str10 = str6;
            return orionParagraphWithHeaderAndLinkDocument.copy(str, str2, str3, str4, str9, str10, genieIntroLinkTypeDocument2, str8);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeaderAccessibility() {
            return this.headerAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBodyText() {
            return this.bodyText;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBodyAccessibility() {
            return this.bodyAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLinkTextAccessibility() {
            return this.linkTextAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final GenieIntroLinkTypeDocument getLinkType() {
            return this.linkType;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @NotNull
        public final OrionParagraphWithHeaderAndLinkDocument copy(@Nullable String headerText, @Nullable String headerAccessibility, @Nullable String bodyText, @Nullable String bodyAccessibility, @Nullable String linkText, @Nullable String linkTextAccessibility, @Nullable GenieIntroLinkTypeDocument linkType, @Nullable String deeplinkId) {
            return new OrionParagraphWithHeaderAndLinkDocument(headerText, headerAccessibility, bodyText, bodyAccessibility, linkText, linkTextAccessibility, linkType, deeplinkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionParagraphWithHeaderAndLinkDocument)) {
                return false;
            }
            OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument = (OrionParagraphWithHeaderAndLinkDocument) other;
            return Intrinsics.areEqual(this.headerText, orionParagraphWithHeaderAndLinkDocument.headerText) && Intrinsics.areEqual(this.headerAccessibility, orionParagraphWithHeaderAndLinkDocument.headerAccessibility) && Intrinsics.areEqual(this.bodyText, orionParagraphWithHeaderAndLinkDocument.bodyText) && Intrinsics.areEqual(this.bodyAccessibility, orionParagraphWithHeaderAndLinkDocument.bodyAccessibility) && Intrinsics.areEqual(this.linkText, orionParagraphWithHeaderAndLinkDocument.linkText) && Intrinsics.areEqual(this.linkTextAccessibility, orionParagraphWithHeaderAndLinkDocument.linkTextAccessibility) && this.linkType == orionParagraphWithHeaderAndLinkDocument.linkType && Intrinsics.areEqual(this.deeplinkId, orionParagraphWithHeaderAndLinkDocument.deeplinkId);
        }

        @Nullable
        public final String getBodyAccessibility() {
            return this.bodyAccessibility;
        }

        @Nullable
        public final String getBodyText() {
            return this.bodyText;
        }

        @Nullable
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @Nullable
        public final String getHeaderAccessibility() {
            return this.headerAccessibility;
        }

        @Nullable
        public final String getHeaderText() {
            return this.headerText;
        }

        @Nullable
        public final String getLinkText() {
            return this.linkText;
        }

        @Nullable
        public final String getLinkTextAccessibility() {
            return this.linkTextAccessibility;
        }

        @Nullable
        public final GenieIntroLinkTypeDocument getLinkType() {
            return this.linkType;
        }

        public int hashCode() {
            String str = this.headerText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.headerAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.bodyText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.bodyAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.linkText;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.linkTextAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            GenieIntroLinkTypeDocument genieIntroLinkTypeDocument = this.linkType;
            int iHashCode7 = (iHashCode6 + (genieIntroLinkTypeDocument == null ? 0 : genieIntroLinkTypeDocument.hashCode())) * 31;
            String str7 = this.deeplinkId;
            return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            String str = this.bodyText;
            return ((str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("bodyText") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE).plus(this.linkText == null ? new MagicAccessDocumentValidation.ValidationResult.Failed("linkText") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE);
        }

        @NotNull
        public String toString() {
            return "OrionParagraphWithHeaderAndLinkDocument(headerText=" + this.headerText + ", headerAccessibility=" + this.headerAccessibility + ", bodyText=" + this.bodyText + ", bodyAccessibility=" + this.bodyAccessibility + ", linkText=" + this.linkText + ", linkTextAccessibility=" + this.linkTextAccessibility + ", linkType=" + this.linkType + ", deeplinkId=" + this.deeplinkId + ")";
        }
    }

    public GenieIntroDocument(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable OrionLandingIntro.HeroImage heroImage, @Nullable OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument, @Nullable OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument2, @Nullable List<OrionAssetAndParagraphDocument> list, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable OrionEligibleExperiencesDocument orionEligibleExperiencesDocument) {
        this.contentVersion = str;
        this.pageTitle = str2;
        this.pageTitleAccessibility = str3;
        this.heroImg = heroImage;
        this.topParagraph = orionParagraphWithHeaderAndLinkDocument;
        this.bottomParagraph = orionParagraphWithHeaderAndLinkDocument2;
        this.bulletItems = list;
        this.primaryCTA = str4;
        this.primaryCTAAccessibility = str5;
        this.primaryCTAStyle = str6;
        this.secondaryCTA = str7;
        this.secondaryCTAAccessibility = str8;
        this.secondaryCTAStyle = str9;
        this.secondaryCTADescription = str10;
        this.secondaryCTADescriptionAccessibility = str11;
        this.seeEligibleExperiences = orionEligibleExperiencesDocument;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrimaryCTAStyle() {
        return this.primaryCTAStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSecondaryCTAStyle() {
        return this.secondaryCTAStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSecondaryCTADescription() {
        return this.secondaryCTADescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSecondaryCTADescriptionAccessibility() {
        return this.secondaryCTADescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final OrionEligibleExperiencesDocument getSeeEligibleExperiences() {
        return this.seeEligibleExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionLandingIntro.HeroImage getHeroImg() {
        return this.heroImg;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionParagraphWithHeaderAndLinkDocument getTopParagraph() {
        return this.topParagraph;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionParagraphWithHeaderAndLinkDocument getBottomParagraph() {
        return this.bottomParagraph;
    }

    @Nullable
    public final List<OrionAssetAndParagraphDocument> component7() {
        return this.bulletItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPrimaryCTAAccessibility() {
        return this.primaryCTAAccessibility;
    }

    @NotNull
    public final GenieIntroDocument copy(@Nullable String contentVersion, @Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable OrionLandingIntro.HeroImage heroImg, @Nullable OrionParagraphWithHeaderAndLinkDocument topParagraph, @Nullable OrionParagraphWithHeaderAndLinkDocument bottomParagraph, @Nullable List<OrionAssetAndParagraphDocument> bulletItems, @Nullable String primaryCTA, @Nullable String primaryCTAAccessibility, @Nullable String primaryCTAStyle, @Nullable String secondaryCTA, @Nullable String secondaryCTAAccessibility, @Nullable String secondaryCTAStyle, @Nullable String secondaryCTADescription, @Nullable String secondaryCTADescriptionAccessibility, @Nullable OrionEligibleExperiencesDocument seeEligibleExperiences) {
        return new GenieIntroDocument(contentVersion, pageTitle, pageTitleAccessibility, heroImg, topParagraph, bottomParagraph, bulletItems, primaryCTA, primaryCTAAccessibility, primaryCTAStyle, secondaryCTA, secondaryCTAAccessibility, secondaryCTAStyle, secondaryCTADescription, secondaryCTADescriptionAccessibility, seeEligibleExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenieIntroDocument)) {
            return false;
        }
        GenieIntroDocument genieIntroDocument = (GenieIntroDocument) other;
        return Intrinsics.areEqual(this.contentVersion, genieIntroDocument.contentVersion) && Intrinsics.areEqual(this.pageTitle, genieIntroDocument.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, genieIntroDocument.pageTitleAccessibility) && Intrinsics.areEqual(this.heroImg, genieIntroDocument.heroImg) && Intrinsics.areEqual(this.topParagraph, genieIntroDocument.topParagraph) && Intrinsics.areEqual(this.bottomParagraph, genieIntroDocument.bottomParagraph) && Intrinsics.areEqual(this.bulletItems, genieIntroDocument.bulletItems) && Intrinsics.areEqual(this.primaryCTA, genieIntroDocument.primaryCTA) && Intrinsics.areEqual(this.primaryCTAAccessibility, genieIntroDocument.primaryCTAAccessibility) && Intrinsics.areEqual(this.primaryCTAStyle, genieIntroDocument.primaryCTAStyle) && Intrinsics.areEqual(this.secondaryCTA, genieIntroDocument.secondaryCTA) && Intrinsics.areEqual(this.secondaryCTAAccessibility, genieIntroDocument.secondaryCTAAccessibility) && Intrinsics.areEqual(this.secondaryCTAStyle, genieIntroDocument.secondaryCTAStyle) && Intrinsics.areEqual(this.secondaryCTADescription, genieIntroDocument.secondaryCTADescription) && Intrinsics.areEqual(this.secondaryCTADescriptionAccessibility, genieIntroDocument.secondaryCTADescriptionAccessibility) && Intrinsics.areEqual(this.seeEligibleExperiences, genieIntroDocument.seeEligibleExperiences);
    }

    @Nullable
    public final OrionParagraphWithHeaderAndLinkDocument getBottomParagraph() {
        return this.bottomParagraph;
    }

    @Nullable
    public final List<OrionAssetAndParagraphDocument> getBulletItems() {
        return this.bulletItems;
    }

    @Nullable
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    public final OrionLandingIntro.HeroImage getHeroImg() {
        return this.heroImg;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final String getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final String getPrimaryCTAAccessibility() {
        return this.primaryCTAAccessibility;
    }

    @Nullable
    public final String getPrimaryCTAStyle() {
        return this.primaryCTAStyle;
    }

    @Nullable
    public final String getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    public final String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    @Nullable
    public final String getSecondaryCTADescription() {
        return this.secondaryCTADescription;
    }

    @Nullable
    public final String getSecondaryCTADescriptionAccessibility() {
        return this.secondaryCTADescriptionAccessibility;
    }

    @Nullable
    public final String getSecondaryCTAStyle() {
        return this.secondaryCTAStyle;
    }

    @Nullable
    public final OrionEligibleExperiencesDocument getSeeEligibleExperiences() {
        return this.seeEligibleExperiences;
    }

    @Nullable
    public final OrionParagraphWithHeaderAndLinkDocument getTopParagraph() {
        return this.topParagraph;
    }

    public int hashCode() {
        String str = this.contentVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageTitleAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        OrionLandingIntro.HeroImage heroImage = this.heroImg;
        int iHashCode4 = (iHashCode3 + (heroImage == null ? 0 : heroImage.hashCode())) * 31;
        OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument = this.topParagraph;
        int iHashCode5 = (iHashCode4 + (orionParagraphWithHeaderAndLinkDocument == null ? 0 : orionParagraphWithHeaderAndLinkDocument.hashCode())) * 31;
        OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument2 = this.bottomParagraph;
        int iHashCode6 = (iHashCode5 + (orionParagraphWithHeaderAndLinkDocument2 == null ? 0 : orionParagraphWithHeaderAndLinkDocument2.hashCode())) * 31;
        List<OrionAssetAndParagraphDocument> list = this.bulletItems;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.primaryCTA;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.primaryCTAAccessibility;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.primaryCTAStyle;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secondaryCTA;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.secondaryCTAAccessibility;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.secondaryCTAStyle;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.secondaryCTADescription;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.secondaryCTADescriptionAccessibility;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        OrionEligibleExperiencesDocument orionEligibleExperiencesDocument = this.seeEligibleExperiences;
        return iHashCode15 + (orionEligibleExperiencesDocument != null ? orionEligibleExperiencesDocument.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        MagicAccessDocumentValidation.ValidationResult failed;
        MagicAccessDocumentValidation.ValidationResult failed2;
        MagicAccessDocumentValidation.ValidationResult failed3;
        OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument = this.topParagraph;
        if (orionParagraphWithHeaderAndLinkDocument == null || (failed = orionParagraphWithHeaderAndLinkDocument.isValid()) == null) {
            failed = new MagicAccessDocumentValidation.ValidationResult.Failed("topParagraph");
        }
        OrionParagraphWithHeaderAndLinkDocument orionParagraphWithHeaderAndLinkDocument2 = this.bottomParagraph;
        if (orionParagraphWithHeaderAndLinkDocument2 == null || (failed2 = orionParagraphWithHeaderAndLinkDocument2.isValid()) == null) {
            failed2 = new MagicAccessDocumentValidation.ValidationResult.Failed("bottomParagraph");
        }
        List<OrionAssetAndParagraphDocument> list = this.bulletItems;
        if (list == null || (failed3 = isValid(list)) == null) {
            failed3 = new MagicAccessDocumentValidation.ValidationResult.Failed("bulletItems");
        }
        String str = this.primaryCTA;
        MagicAccessDocumentValidation.ValidationResult.Successful failed4 = (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("primaryCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
        String str2 = this.secondaryCTA;
        return failed.plus(failed2).plus(failed3).plus(failed4).plus((str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("secondaryCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE);
    }

    @NotNull
    public String toString() {
        return "GenieIntroDocument(contentVersion=" + this.contentVersion + ", pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", heroImg=" + this.heroImg + ", topParagraph=" + this.topParagraph + ", bottomParagraph=" + this.bottomParagraph + ", bulletItems=" + this.bulletItems + ", primaryCTA=" + this.primaryCTA + ", primaryCTAAccessibility=" + this.primaryCTAAccessibility + ", primaryCTAStyle=" + this.primaryCTAStyle + ", secondaryCTA=" + this.secondaryCTA + ", secondaryCTAAccessibility=" + this.secondaryCTAAccessibility + ", secondaryCTAStyle=" + this.secondaryCTAStyle + ", secondaryCTADescription=" + this.secondaryCTADescription + ", secondaryCTADescriptionAccessibility=" + this.secondaryCTADescriptionAccessibility + ", seeEligibleExperiences=" + this.seeEligibleExperiences + ")";
    }

    private final MagicAccessDocumentValidation.ValidationResult isValid(List<OrionAssetAndParagraphDocument> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((OrionAssetAndParagraphDocument) it.next()).isValid() instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
                String name = OrionAssetAndParagraphDocument.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return new MagicAccessDocumentValidation.ValidationResult.Failed(name);
            }
        }
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
