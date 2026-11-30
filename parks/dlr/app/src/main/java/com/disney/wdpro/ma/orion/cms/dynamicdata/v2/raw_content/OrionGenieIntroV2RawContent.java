package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionHeroImageRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.TextWithAccessibilityRawContent;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005?@ABCB\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010)\u001a\u00020*H\u0016J\u0012\u0010)\u001a\u00020**\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u009f\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", "", "pageTitleAccessibility", "heroImg", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionHeroImageRawContent;", "topParagraph", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;", "contentVersion", "bulletItems", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionAssetAndParagraphV2RawContent;", "bottomParagraph", "primaryCTA", "primaryCTAAccessibility", "primaryCTAStyle", "dayPrior", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent;", "primaryCTAStateColors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionHeroImageRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getHeroImg", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionHeroImageRawContent;", "getTopParagraph", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;", "getContentVersion", "getBulletItems", "()Ljava/util/List;", "getBottomParagraph", "getPrimaryCTA", "getPrimaryCTAAccessibility", "getPrimaryCTAStyle", "getDayPrior", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent;", "getPrimaryCTAStateColors", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "OrionGenieIntroV2DayPriorRawContent", "OrionParagraphWithHeaderAndLinkV2RawContent", "GenieIntroLinkTypeV2RawContent", "OrionMultiPassIntroCtaColorRaw", "OrionAssetAndParagraphV2RawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGenieIntroV2RawContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGenieIntroV2RawContent.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1#2:143\n1869#3,2:144\n*S KotlinDebug\n*F\n+ 1 OrionGenieIntroV2RawContent.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent\n*L\n133#1:144,2\n*E\n"})
public final /* data */ class OrionGenieIntroV2RawContent implements MagicAccessDocumentValidation {

    @Nullable
    private final OrionParagraphWithHeaderAndLinkV2RawContent bottomParagraph;

    @Nullable
    private final List<OrionAssetAndParagraphV2RawContent> bulletItems;

    @Nullable
    private final String contentVersion;

    @Nullable
    private final OrionGenieIntroV2DayPriorRawContent dayPrior;

    @Nullable
    private final OrionHeroImageRawContent heroImg;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String primaryCTA;

    @Nullable
    private final String primaryCTAAccessibility;

    @Nullable
    private final OrionMultiPassIntroCtaColorRaw primaryCTAStateColors;

    @Nullable
    private final String primaryCTAStyle;

    @Nullable
    private final OrionParagraphWithHeaderAndLinkV2RawContent topParagraph;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$GenieIntroLinkTypeV2RawContent;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SEE_ELIGIBLE_EXPERIENCES", "TERMS_AND_CONDITIONS", "DEEP_LINK", "NONE", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GenieIntroLinkTypeV2RawContent {
        SEE_ELIGIBLE_EXPERIENCES("SEE_ELIGIBLE_EXPERIENCES"),
        TERMS_AND_CONDITIONS("TERMS_AND_CONDITIONS"),
        DEEP_LINK("DEEP_LINK"),
        NONE("NONE");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        GenieIntroLinkTypeV2RawContent(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<GenieIntroLinkTypeV2RawContent> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionAssetAndParagraphV2RawContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "assetId", "", "paragraph", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;)V", "getAssetId", "()Ljava/lang/String;", "getParagraph", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionGenieIntroV2RawContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGenieIntroV2RawContent.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionAssetAndParagraphV2RawContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
    public static final /* data */ class OrionAssetAndParagraphV2RawContent implements MagicAccessDocumentValidation {

        @Nullable
        private final String assetId;

        @Nullable
        private final OrionParagraphWithHeaderAndLinkV2RawContent paragraph;

        public OrionAssetAndParagraphV2RawContent(@Nullable String str, @Nullable OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent) {
            this.assetId = str;
            this.paragraph = orionParagraphWithHeaderAndLinkV2RawContent;
        }

        public static /* synthetic */ OrionAssetAndParagraphV2RawContent copy$default(OrionAssetAndParagraphV2RawContent orionAssetAndParagraphV2RawContent, String str, OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionAssetAndParagraphV2RawContent.assetId;
            }
            if ((i & 2) != 0) {
                orionParagraphWithHeaderAndLinkV2RawContent = orionAssetAndParagraphV2RawContent.paragraph;
            }
            return orionAssetAndParagraphV2RawContent.copy(str, orionParagraphWithHeaderAndLinkV2RawContent);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionParagraphWithHeaderAndLinkV2RawContent getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final OrionAssetAndParagraphV2RawContent copy(@Nullable String assetId, @Nullable OrionParagraphWithHeaderAndLinkV2RawContent paragraph) {
            return new OrionAssetAndParagraphV2RawContent(assetId, paragraph);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionAssetAndParagraphV2RawContent)) {
                return false;
            }
            OrionAssetAndParagraphV2RawContent orionAssetAndParagraphV2RawContent = (OrionAssetAndParagraphV2RawContent) other;
            return Intrinsics.areEqual(this.assetId, orionAssetAndParagraphV2RawContent.assetId) && Intrinsics.areEqual(this.paragraph, orionAssetAndParagraphV2RawContent.paragraph);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final OrionParagraphWithHeaderAndLinkV2RawContent getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent = this.paragraph;
            return iHashCode + (orionParagraphWithHeaderAndLinkV2RawContent != null ? orionParagraphWithHeaderAndLinkV2RawContent.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            MagicAccessDocumentValidation.ValidationResult failed;
            String str = this.assetId;
            MagicAccessDocumentValidation.ValidationResult.Successful failed2 = (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("assetId") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
            OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent = this.paragraph;
            if (orionParagraphWithHeaderAndLinkV2RawContent == null || (failed = orionParagraphWithHeaderAndLinkV2RawContent.isValid()) == null) {
                failed = new MagicAccessDocumentValidation.ValidationResult.Failed("paragraph");
            }
            return failed2.plus(failed);
        }

        @NotNull
        public String toString() {
            return "OrionAssetAndParagraphV2RawContent(assetId=" + this.assetId + ", paragraph=" + this.paragraph + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001b\u001c\u001d\u001e\u001fB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent;", "", "dateSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSectionRawContent;", "learnMoreGeniePlus", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroLearnMoreRawContent;", "pullToRefresh", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroPullToRefreshRawContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSectionRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroLearnMoreRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroPullToRefreshRawContent;)V", "getDateSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSectionRawContent;", "getLearnMoreGeniePlus", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroLearnMoreRawContent;", "getPullToRefresh", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroPullToRefreshRawContent;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "OrionGenieIntroPullToRefreshRawContent", "OrionGenieIntroDateSectionRawContent", "OrionGenieIntroUnavailableReasonRawContent", "OrionGenieIntroLearnMoreRawContent", "OrionGenieIntroDateSelectorRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieIntroV2DayPriorRawContent {

        @Nullable
        private final OrionGenieIntroDateSectionRawContent dateSection;

        @Nullable
        private final OrionGenieIntroLearnMoreRawContent learnMoreGeniePlus;

        @Nullable
        private final OrionGenieIntroPullToRefreshRawContent pullToRefresh;

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jw\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSectionRawContent;", "", "headerText", "", "headerTextAccessibility", "selector", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSelectorRawContent;", "cta", "ctaAccessibility", "unavailableReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroUnavailableReasonRawContent;", "priceDisclaimerText", "priceDisclaimerAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSelectorRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getHeaderTextAccessibility", "getSelector", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSelectorRawContent;", "getCta", "getCtaAccessibility", "getUnavailableReasons", "()Ljava/util/Map;", "getPriceDisclaimerText", "getPriceDisclaimerAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionGenieIntroDateSectionRawContent {

            @Nullable
            private final String cta;

            @Nullable
            private final String ctaAccessibility;

            @Nullable
            private final String headerText;

            @Nullable
            private final String headerTextAccessibility;

            @Nullable
            private final String priceDisclaimerAccessibility;

            @Nullable
            private final String priceDisclaimerText;

            @Nullable
            private final OrionGenieIntroDateSelectorRawContent selector;

            @Nullable
            private final Map<String, OrionGenieIntroUnavailableReasonRawContent> unavailableReasons;

            public OrionGenieIntroDateSectionRawContent(@Nullable String str, @Nullable String str2, @Nullable OrionGenieIntroDateSelectorRawContent orionGenieIntroDateSelectorRawContent, @Nullable String str3, @Nullable String str4, @Nullable Map<String, OrionGenieIntroUnavailableReasonRawContent> map, @Nullable String str5, @Nullable String str6) {
                this.headerText = str;
                this.headerTextAccessibility = str2;
                this.selector = orionGenieIntroDateSelectorRawContent;
                this.cta = str3;
                this.ctaAccessibility = str4;
                this.unavailableReasons = map;
                this.priceDisclaimerText = str5;
                this.priceDisclaimerAccessibility = str6;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrionGenieIntroDateSectionRawContent copy$default(OrionGenieIntroDateSectionRawContent orionGenieIntroDateSectionRawContent, String str, String str2, OrionGenieIntroDateSelectorRawContent orionGenieIntroDateSelectorRawContent, String str3, String str4, Map map, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionGenieIntroDateSectionRawContent.headerText;
                }
                if ((i & 2) != 0) {
                    str2 = orionGenieIntroDateSectionRawContent.headerTextAccessibility;
                }
                if ((i & 4) != 0) {
                    orionGenieIntroDateSelectorRawContent = orionGenieIntroDateSectionRawContent.selector;
                }
                if ((i & 8) != 0) {
                    str3 = orionGenieIntroDateSectionRawContent.cta;
                }
                if ((i & 16) != 0) {
                    str4 = orionGenieIntroDateSectionRawContent.ctaAccessibility;
                }
                if ((i & 32) != 0) {
                    map = orionGenieIntroDateSectionRawContent.unavailableReasons;
                }
                if ((i & 64) != 0) {
                    str5 = orionGenieIntroDateSectionRawContent.priceDisclaimerText;
                }
                if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                    str6 = orionGenieIntroDateSectionRawContent.priceDisclaimerAccessibility;
                }
                String str7 = str5;
                String str8 = str6;
                String str9 = str4;
                Map map2 = map;
                return orionGenieIntroDateSectionRawContent.copy(str, str2, orionGenieIntroDateSelectorRawContent, str3, str9, map2, str7, str8);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getHeaderText() {
                return this.headerText;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHeaderTextAccessibility() {
                return this.headerTextAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionGenieIntroDateSelectorRawContent getSelector() {
                return this.selector;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getCtaAccessibility() {
                return this.ctaAccessibility;
            }

            @Nullable
            public final Map<String, OrionGenieIntroUnavailableReasonRawContent> component6() {
                return this.unavailableReasons;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getPriceDisclaimerText() {
                return this.priceDisclaimerText;
            }

            @Nullable
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getPriceDisclaimerAccessibility() {
                return this.priceDisclaimerAccessibility;
            }

            @NotNull
            public final OrionGenieIntroDateSectionRawContent copy(@Nullable String headerText, @Nullable String headerTextAccessibility, @Nullable OrionGenieIntroDateSelectorRawContent selector, @Nullable String cta, @Nullable String ctaAccessibility, @Nullable Map<String, OrionGenieIntroUnavailableReasonRawContent> unavailableReasons, @Nullable String priceDisclaimerText, @Nullable String priceDisclaimerAccessibility) {
                return new OrionGenieIntroDateSectionRawContent(headerText, headerTextAccessibility, selector, cta, ctaAccessibility, unavailableReasons, priceDisclaimerText, priceDisclaimerAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionGenieIntroDateSectionRawContent)) {
                    return false;
                }
                OrionGenieIntroDateSectionRawContent orionGenieIntroDateSectionRawContent = (OrionGenieIntroDateSectionRawContent) other;
                return Intrinsics.areEqual(this.headerText, orionGenieIntroDateSectionRawContent.headerText) && Intrinsics.areEqual(this.headerTextAccessibility, orionGenieIntroDateSectionRawContent.headerTextAccessibility) && Intrinsics.areEqual(this.selector, orionGenieIntroDateSectionRawContent.selector) && Intrinsics.areEqual(this.cta, orionGenieIntroDateSectionRawContent.cta) && Intrinsics.areEqual(this.ctaAccessibility, orionGenieIntroDateSectionRawContent.ctaAccessibility) && Intrinsics.areEqual(this.unavailableReasons, orionGenieIntroDateSectionRawContent.unavailableReasons) && Intrinsics.areEqual(this.priceDisclaimerText, orionGenieIntroDateSectionRawContent.priceDisclaimerText) && Intrinsics.areEqual(this.priceDisclaimerAccessibility, orionGenieIntroDateSectionRawContent.priceDisclaimerAccessibility);
            }

            @Nullable
            public final String getCta() {
                return this.cta;
            }

            @Nullable
            public final String getCtaAccessibility() {
                return this.ctaAccessibility;
            }

            @Nullable
            public final String getHeaderText() {
                return this.headerText;
            }

            @Nullable
            public final String getHeaderTextAccessibility() {
                return this.headerTextAccessibility;
            }

            @Nullable
            public final String getPriceDisclaimerAccessibility() {
                return this.priceDisclaimerAccessibility;
            }

            @Nullable
            public final String getPriceDisclaimerText() {
                return this.priceDisclaimerText;
            }

            @Nullable
            public final OrionGenieIntroDateSelectorRawContent getSelector() {
                return this.selector;
            }

            @Nullable
            public final Map<String, OrionGenieIntroUnavailableReasonRawContent> getUnavailableReasons() {
                return this.unavailableReasons;
            }

            public int hashCode() {
                String str = this.headerText;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.headerTextAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                OrionGenieIntroDateSelectorRawContent orionGenieIntroDateSelectorRawContent = this.selector;
                int iHashCode3 = (iHashCode2 + (orionGenieIntroDateSelectorRawContent == null ? 0 : orionGenieIntroDateSelectorRawContent.hashCode())) * 31;
                String str3 = this.cta;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.ctaAccessibility;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Map<String, OrionGenieIntroUnavailableReasonRawContent> map = this.unavailableReasons;
                int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
                String str5 = this.priceDisclaimerText;
                int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.priceDisclaimerAccessibility;
                return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionGenieIntroDateSectionRawContent(headerText=" + this.headerText + ", headerTextAccessibility=" + this.headerTextAccessibility + ", selector=" + this.selector + ", cta=" + this.cta + ", ctaAccessibility=" + this.ctaAccessibility + ", unavailableReasons=" + this.unavailableReasons + ", priceDisclaimerText=" + this.priceDisclaimerText + ", priceDisclaimerAccessibility=" + this.priceDisclaimerAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroDateSelectorRawContent;", "", "labelText", "", "labelTextAccessibility", "menuItemAccessibility", "trailingIconAssetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabelText", "()Ljava/lang/String;", "getLabelTextAccessibility", "getMenuItemAccessibility", "getTrailingIconAssetId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionGenieIntroDateSelectorRawContent {

            @Nullable
            private final String labelText;

            @Nullable
            private final String labelTextAccessibility;

            @Nullable
            private final String menuItemAccessibility;

            @Nullable
            private final String trailingIconAssetId;

            public OrionGenieIntroDateSelectorRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this.labelText = str;
                this.labelTextAccessibility = str2;
                this.menuItemAccessibility = str3;
                this.trailingIconAssetId = str4;
            }

            public static /* synthetic */ OrionGenieIntroDateSelectorRawContent copy$default(OrionGenieIntroDateSelectorRawContent orionGenieIntroDateSelectorRawContent, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionGenieIntroDateSelectorRawContent.labelText;
                }
                if ((i & 2) != 0) {
                    str2 = orionGenieIntroDateSelectorRawContent.labelTextAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = orionGenieIntroDateSelectorRawContent.menuItemAccessibility;
                }
                if ((i & 8) != 0) {
                    str4 = orionGenieIntroDateSelectorRawContent.trailingIconAssetId;
                }
                return orionGenieIntroDateSelectorRawContent.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLabelText() {
                return this.labelText;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLabelTextAccessibility() {
                return this.labelTextAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMenuItemAccessibility() {
                return this.menuItemAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getTrailingIconAssetId() {
                return this.trailingIconAssetId;
            }

            @NotNull
            public final OrionGenieIntroDateSelectorRawContent copy(@Nullable String labelText, @Nullable String labelTextAccessibility, @Nullable String menuItemAccessibility, @Nullable String trailingIconAssetId) {
                return new OrionGenieIntroDateSelectorRawContent(labelText, labelTextAccessibility, menuItemAccessibility, trailingIconAssetId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionGenieIntroDateSelectorRawContent)) {
                    return false;
                }
                OrionGenieIntroDateSelectorRawContent orionGenieIntroDateSelectorRawContent = (OrionGenieIntroDateSelectorRawContent) other;
                return Intrinsics.areEqual(this.labelText, orionGenieIntroDateSelectorRawContent.labelText) && Intrinsics.areEqual(this.labelTextAccessibility, orionGenieIntroDateSelectorRawContent.labelTextAccessibility) && Intrinsics.areEqual(this.menuItemAccessibility, orionGenieIntroDateSelectorRawContent.menuItemAccessibility) && Intrinsics.areEqual(this.trailingIconAssetId, orionGenieIntroDateSelectorRawContent.trailingIconAssetId);
            }

            @Nullable
            public final String getLabelText() {
                return this.labelText;
            }

            @Nullable
            public final String getLabelTextAccessibility() {
                return this.labelTextAccessibility;
            }

            @Nullable
            public final String getMenuItemAccessibility() {
                return this.menuItemAccessibility;
            }

            @Nullable
            public final String getTrailingIconAssetId() {
                return this.trailingIconAssetId;
            }

            public int hashCode() {
                String str = this.labelText;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.labelTextAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.menuItemAccessibility;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.trailingIconAssetId;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionGenieIntroDateSelectorRawContent(labelText=" + this.labelText + ", labelTextAccessibility=" + this.labelTextAccessibility + ", menuItemAccessibility=" + this.menuItemAccessibility + ", trailingIconAssetId=" + this.trailingIconAssetId + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroLearnMoreRawContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "collapsedStateAssetId", "expandedStateAssetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "getCollapsedStateAssetId", "getExpandedStateAssetId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionGenieIntroLearnMoreRawContent {

            @Nullable
            private final String collapsedStateAssetId;

            @Nullable
            private final String expandedStateAssetId;

            @Nullable
            private final String text;

            @Nullable
            private final String textAccessibility;

            public OrionGenieIntroLearnMoreRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this.text = str;
                this.textAccessibility = str2;
                this.collapsedStateAssetId = str3;
                this.expandedStateAssetId = str4;
            }

            public static /* synthetic */ OrionGenieIntroLearnMoreRawContent copy$default(OrionGenieIntroLearnMoreRawContent orionGenieIntroLearnMoreRawContent, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionGenieIntroLearnMoreRawContent.text;
                }
                if ((i & 2) != 0) {
                    str2 = orionGenieIntroLearnMoreRawContent.textAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = orionGenieIntroLearnMoreRawContent.collapsedStateAssetId;
                }
                if ((i & 8) != 0) {
                    str4 = orionGenieIntroLearnMoreRawContent.expandedStateAssetId;
                }
                return orionGenieIntroLearnMoreRawContent.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTextAccessibility() {
                return this.textAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCollapsedStateAssetId() {
                return this.collapsedStateAssetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getExpandedStateAssetId() {
                return this.expandedStateAssetId;
            }

            @NotNull
            public final OrionGenieIntroLearnMoreRawContent copy(@Nullable String text, @Nullable String textAccessibility, @Nullable String collapsedStateAssetId, @Nullable String expandedStateAssetId) {
                return new OrionGenieIntroLearnMoreRawContent(text, textAccessibility, collapsedStateAssetId, expandedStateAssetId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionGenieIntroLearnMoreRawContent)) {
                    return false;
                }
                OrionGenieIntroLearnMoreRawContent orionGenieIntroLearnMoreRawContent = (OrionGenieIntroLearnMoreRawContent) other;
                return Intrinsics.areEqual(this.text, orionGenieIntroLearnMoreRawContent.text) && Intrinsics.areEqual(this.textAccessibility, orionGenieIntroLearnMoreRawContent.textAccessibility) && Intrinsics.areEqual(this.collapsedStateAssetId, orionGenieIntroLearnMoreRawContent.collapsedStateAssetId) && Intrinsics.areEqual(this.expandedStateAssetId, orionGenieIntroLearnMoreRawContent.expandedStateAssetId);
            }

            @Nullable
            public final String getCollapsedStateAssetId() {
                return this.collapsedStateAssetId;
            }

            @Nullable
            public final String getExpandedStateAssetId() {
                return this.expandedStateAssetId;
            }

            @Nullable
            public final String getText() {
                return this.text;
            }

            @Nullable
            public final String getTextAccessibility() {
                return this.textAccessibility;
            }

            public int hashCode() {
                String str = this.text;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.textAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.collapsedStateAssetId;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.expandedStateAssetId;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionGenieIntroLearnMoreRawContent(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", collapsedStateAssetId=" + this.collapsedStateAssetId + ", expandedStateAssetId=" + this.expandedStateAssetId + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J/\u0010\u000f\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroPullToRefreshRawContent;", "", "states", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;", "textAccessibility", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getStates", "()Ljava/util/Map;", "getTextAccessibility", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionGenieIntroPullToRefreshRawContent {

            @Nullable
            private final Map<String, TextWithAccessibilityRawContent> states;

            @Nullable
            private final String textAccessibility;

            public OrionGenieIntroPullToRefreshRawContent(@Nullable Map<String, TextWithAccessibilityRawContent> map, @Nullable String str) {
                this.states = map;
                this.textAccessibility = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrionGenieIntroPullToRefreshRawContent copy$default(OrionGenieIntroPullToRefreshRawContent orionGenieIntroPullToRefreshRawContent, Map map, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = orionGenieIntroPullToRefreshRawContent.states;
                }
                if ((i & 2) != 0) {
                    str = orionGenieIntroPullToRefreshRawContent.textAccessibility;
                }
                return orionGenieIntroPullToRefreshRawContent.copy(map, str);
            }

            @Nullable
            public final Map<String, TextWithAccessibilityRawContent> component1() {
                return this.states;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTextAccessibility() {
                return this.textAccessibility;
            }

            @NotNull
            public final OrionGenieIntroPullToRefreshRawContent copy(@Nullable Map<String, TextWithAccessibilityRawContent> states, @Nullable String textAccessibility) {
                return new OrionGenieIntroPullToRefreshRawContent(states, textAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionGenieIntroPullToRefreshRawContent)) {
                    return false;
                }
                OrionGenieIntroPullToRefreshRawContent orionGenieIntroPullToRefreshRawContent = (OrionGenieIntroPullToRefreshRawContent) other;
                return Intrinsics.areEqual(this.states, orionGenieIntroPullToRefreshRawContent.states) && Intrinsics.areEqual(this.textAccessibility, orionGenieIntroPullToRefreshRawContent.textAccessibility);
            }

            @Nullable
            public final Map<String, TextWithAccessibilityRawContent> getStates() {
                return this.states;
            }

            @Nullable
            public final String getTextAccessibility() {
                return this.textAccessibility;
            }

            public int hashCode() {
                Map<String, TextWithAccessibilityRawContent> map = this.states;
                int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
                String str = this.textAccessibility;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionGenieIntroPullToRefreshRawContent(states=" + this.states + ", textAccessibility=" + this.textAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionGenieIntroV2DayPriorRawContent$OrionGenieIntroUnavailableReasonRawContent;", "", "assetId", "", "title", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;)V", "getAssetId", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionGenieIntroUnavailableReasonRawContent {

            @Nullable
            private final String assetId;

            @Nullable
            private final TextWithAccessibilityRawContent title;

            public OrionGenieIntroUnavailableReasonRawContent(@Nullable String str, @Nullable TextWithAccessibilityRawContent textWithAccessibilityRawContent) {
                this.assetId = str;
                this.title = textWithAccessibilityRawContent;
            }

            public static /* synthetic */ OrionGenieIntroUnavailableReasonRawContent copy$default(OrionGenieIntroUnavailableReasonRawContent orionGenieIntroUnavailableReasonRawContent, String str, TextWithAccessibilityRawContent textWithAccessibilityRawContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionGenieIntroUnavailableReasonRawContent.assetId;
                }
                if ((i & 2) != 0) {
                    textWithAccessibilityRawContent = orionGenieIntroUnavailableReasonRawContent.title;
                }
                return orionGenieIntroUnavailableReasonRawContent.copy(str, textWithAccessibilityRawContent);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibilityRawContent getTitle() {
                return this.title;
            }

            @NotNull
            public final OrionGenieIntroUnavailableReasonRawContent copy(@Nullable String assetId, @Nullable TextWithAccessibilityRawContent title) {
                return new OrionGenieIntroUnavailableReasonRawContent(assetId, title);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionGenieIntroUnavailableReasonRawContent)) {
                    return false;
                }
                OrionGenieIntroUnavailableReasonRawContent orionGenieIntroUnavailableReasonRawContent = (OrionGenieIntroUnavailableReasonRawContent) other;
                return Intrinsics.areEqual(this.assetId, orionGenieIntroUnavailableReasonRawContent.assetId) && Intrinsics.areEqual(this.title, orionGenieIntroUnavailableReasonRawContent.title);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final TextWithAccessibilityRawContent getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.assetId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                TextWithAccessibilityRawContent textWithAccessibilityRawContent = this.title;
                return iHashCode + (textWithAccessibilityRawContent != null ? textWithAccessibilityRawContent.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionGenieIntroUnavailableReasonRawContent(assetId=" + this.assetId + ", title=" + this.title + ")";
            }
        }

        public OrionGenieIntroV2DayPriorRawContent(@Nullable OrionGenieIntroDateSectionRawContent orionGenieIntroDateSectionRawContent, @Nullable OrionGenieIntroLearnMoreRawContent orionGenieIntroLearnMoreRawContent, @Nullable OrionGenieIntroPullToRefreshRawContent orionGenieIntroPullToRefreshRawContent) {
            this.dateSection = orionGenieIntroDateSectionRawContent;
            this.learnMoreGeniePlus = orionGenieIntroLearnMoreRawContent;
            this.pullToRefresh = orionGenieIntroPullToRefreshRawContent;
        }

        public static /* synthetic */ OrionGenieIntroV2DayPriorRawContent copy$default(OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent, OrionGenieIntroDateSectionRawContent orionGenieIntroDateSectionRawContent, OrionGenieIntroLearnMoreRawContent orionGenieIntroLearnMoreRawContent, OrionGenieIntroPullToRefreshRawContent orionGenieIntroPullToRefreshRawContent, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGenieIntroDateSectionRawContent = orionGenieIntroV2DayPriorRawContent.dateSection;
            }
            if ((i & 2) != 0) {
                orionGenieIntroLearnMoreRawContent = orionGenieIntroV2DayPriorRawContent.learnMoreGeniePlus;
            }
            if ((i & 4) != 0) {
                orionGenieIntroPullToRefreshRawContent = orionGenieIntroV2DayPriorRawContent.pullToRefresh;
            }
            return orionGenieIntroV2DayPriorRawContent.copy(orionGenieIntroDateSectionRawContent, orionGenieIntroLearnMoreRawContent, orionGenieIntroPullToRefreshRawContent);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGenieIntroDateSectionRawContent getDateSection() {
            return this.dateSection;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGenieIntroLearnMoreRawContent getLearnMoreGeniePlus() {
            return this.learnMoreGeniePlus;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionGenieIntroPullToRefreshRawContent getPullToRefresh() {
            return this.pullToRefresh;
        }

        @NotNull
        public final OrionGenieIntroV2DayPriorRawContent copy(@Nullable OrionGenieIntroDateSectionRawContent dateSection, @Nullable OrionGenieIntroLearnMoreRawContent learnMoreGeniePlus, @Nullable OrionGenieIntroPullToRefreshRawContent pullToRefresh) {
            return new OrionGenieIntroV2DayPriorRawContent(dateSection, learnMoreGeniePlus, pullToRefresh);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieIntroV2DayPriorRawContent)) {
                return false;
            }
            OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent = (OrionGenieIntroV2DayPriorRawContent) other;
            return Intrinsics.areEqual(this.dateSection, orionGenieIntroV2DayPriorRawContent.dateSection) && Intrinsics.areEqual(this.learnMoreGeniePlus, orionGenieIntroV2DayPriorRawContent.learnMoreGeniePlus) && Intrinsics.areEqual(this.pullToRefresh, orionGenieIntroV2DayPriorRawContent.pullToRefresh);
        }

        @Nullable
        public final OrionGenieIntroDateSectionRawContent getDateSection() {
            return this.dateSection;
        }

        @Nullable
        public final OrionGenieIntroLearnMoreRawContent getLearnMoreGeniePlus() {
            return this.learnMoreGeniePlus;
        }

        @Nullable
        public final OrionGenieIntroPullToRefreshRawContent getPullToRefresh() {
            return this.pullToRefresh;
        }

        public int hashCode() {
            OrionGenieIntroDateSectionRawContent orionGenieIntroDateSectionRawContent = this.dateSection;
            int iHashCode = (orionGenieIntroDateSectionRawContent == null ? 0 : orionGenieIntroDateSectionRawContent.hashCode()) * 31;
            OrionGenieIntroLearnMoreRawContent orionGenieIntroLearnMoreRawContent = this.learnMoreGeniePlus;
            int iHashCode2 = (iHashCode + (orionGenieIntroLearnMoreRawContent == null ? 0 : orionGenieIntroLearnMoreRawContent.hashCode())) * 31;
            OrionGenieIntroPullToRefreshRawContent orionGenieIntroPullToRefreshRawContent = this.pullToRefresh;
            return iHashCode2 + (orionGenieIntroPullToRefreshRawContent != null ? orionGenieIntroPullToRefreshRawContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionGenieIntroV2DayPriorRawContent(dateSection=" + this.dateSection + ", learnMoreGeniePlus=" + this.learnMoreGeniePlus + ", pullToRefresh=" + this.pullToRefresh + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw;", "", "normal", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color;", "pressed", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color;)V", "getNormal", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color;", "getPressed", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Color", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionMultiPassIntroCtaColorRaw {

        @Nullable
        private final Color normal;

        @Nullable
        private final Color pressed;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color;", "", "foreground", "", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color$GradientColor;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color$GradientColor;)V", "getForeground", "()Ljava/lang/String;", "getBackground", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color$GradientColor;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GradientColor", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Color {

            @Nullable
            private final GradientColor background;

            @Nullable
            private final String foreground;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionMultiPassIntroCtaColorRaw$Color$GradientColor;", "", "gradientColorStart", "", "gradientColorEnd", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGradientColorStart", "()Ljava/lang/String;", "getGradientColorEnd", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class GradientColor {

                @Nullable
                private final String gradientColorEnd;

                @Nullable
                private final String gradientColorStart;

                public GradientColor(@Nullable String str, @Nullable String str2) {
                    this.gradientColorStart = str;
                    this.gradientColorEnd = str2;
                }

                public static /* synthetic */ GradientColor copy$default(GradientColor gradientColor, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = gradientColor.gradientColorStart;
                    }
                    if ((i & 2) != 0) {
                        str2 = gradientColor.gradientColorEnd;
                    }
                    return gradientColor.copy(str, str2);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getGradientColorStart() {
                    return this.gradientColorStart;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getGradientColorEnd() {
                    return this.gradientColorEnd;
                }

                @NotNull
                public final GradientColor copy(@Nullable String gradientColorStart, @Nullable String gradientColorEnd) {
                    return new GradientColor(gradientColorStart, gradientColorEnd);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof GradientColor)) {
                        return false;
                    }
                    GradientColor gradientColor = (GradientColor) other;
                    return Intrinsics.areEqual(this.gradientColorStart, gradientColor.gradientColorStart) && Intrinsics.areEqual(this.gradientColorEnd, gradientColor.gradientColorEnd);
                }

                @Nullable
                public final String getGradientColorEnd() {
                    return this.gradientColorEnd;
                }

                @Nullable
                public final String getGradientColorStart() {
                    return this.gradientColorStart;
                }

                public int hashCode() {
                    String str = this.gradientColorStart;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.gradientColorEnd;
                    return iHashCode + (str2 != null ? str2.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "GradientColor(gradientColorStart=" + this.gradientColorStart + ", gradientColorEnd=" + this.gradientColorEnd + ")";
                }
            }

            public Color(@Nullable String str, @Nullable GradientColor gradientColor) {
                this.foreground = str;
                this.background = gradientColor;
            }

            public static /* synthetic */ Color copy$default(Color color, String str, GradientColor gradientColor, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = color.foreground;
                }
                if ((i & 2) != 0) {
                    gradientColor = color.background;
                }
                return color.copy(str, gradientColor);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getForeground() {
                return this.foreground;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final GradientColor getBackground() {
                return this.background;
            }

            @NotNull
            public final Color copy(@Nullable String foreground, @Nullable GradientColor background) {
                return new Color(foreground, background);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Color)) {
                    return false;
                }
                Color color = (Color) other;
                return Intrinsics.areEqual(this.foreground, color.foreground) && Intrinsics.areEqual(this.background, color.background);
            }

            @Nullable
            public final GradientColor getBackground() {
                return this.background;
            }

            @Nullable
            public final String getForeground() {
                return this.foreground;
            }

            public int hashCode() {
                String str = this.foreground;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                GradientColor gradientColor = this.background;
                return iHashCode + (gradientColor != null ? gradientColor.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Color(foreground=" + this.foreground + ", background=" + this.background + ")";
            }
        }

        public OrionMultiPassIntroCtaColorRaw(@Nullable Color color, @Nullable Color color2) {
            this.normal = color;
            this.pressed = color2;
        }

        public static /* synthetic */ OrionMultiPassIntroCtaColorRaw copy$default(OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw, Color color, Color color2, int i, Object obj) {
            if ((i & 1) != 0) {
                color = orionMultiPassIntroCtaColorRaw.normal;
            }
            if ((i & 2) != 0) {
                color2 = orionMultiPassIntroCtaColorRaw.pressed;
            }
            return orionMultiPassIntroCtaColorRaw.copy(color, color2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Color getNormal() {
            return this.normal;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Color getPressed() {
            return this.pressed;
        }

        @NotNull
        public final OrionMultiPassIntroCtaColorRaw copy(@Nullable Color normal, @Nullable Color pressed) {
            return new OrionMultiPassIntroCtaColorRaw(normal, pressed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionMultiPassIntroCtaColorRaw)) {
                return false;
            }
            OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw = (OrionMultiPassIntroCtaColorRaw) other;
            return Intrinsics.areEqual(this.normal, orionMultiPassIntroCtaColorRaw.normal) && Intrinsics.areEqual(this.pressed, orionMultiPassIntroCtaColorRaw.pressed);
        }

        @Nullable
        public final Color getNormal() {
            return this.normal;
        }

        @Nullable
        public final Color getPressed() {
            return this.pressed;
        }

        public int hashCode() {
            Color color = this.normal;
            int iHashCode = (color == null ? 0 : color.hashCode()) * 31;
            Color color2 = this.pressed;
            return iHashCode + (color2 != null ? color2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionMultiPassIntroCtaColorRaw(normal=" + this.normal + ", pressed=" + this.pressed + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "headerText", "", "headerAccessibility", "bodyText", "bodyAccessibility", "linkText", "linkTextAccessibility", "linkType", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$GenieIntroLinkTypeV2RawContent;", "deeplinkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$GenieIntroLinkTypeV2RawContent;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getHeaderAccessibility", "getBodyText", "getBodyAccessibility", "getLinkText", "getLinkTextAccessibility", "getLinkType", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$GenieIntroLinkTypeV2RawContent;", "getDeeplinkId", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionParagraphWithHeaderAndLinkV2RawContent implements MagicAccessDocumentValidation {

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
        private final GenieIntroLinkTypeV2RawContent linkType;

        public OrionParagraphWithHeaderAndLinkV2RawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable GenieIntroLinkTypeV2RawContent genieIntroLinkTypeV2RawContent, @Nullable String str7) {
            this.headerText = str;
            this.headerAccessibility = str2;
            this.bodyText = str3;
            this.bodyAccessibility = str4;
            this.linkText = str5;
            this.linkTextAccessibility = str6;
            this.linkType = genieIntroLinkTypeV2RawContent;
            this.deeplinkId = str7;
        }

        public static /* synthetic */ OrionParagraphWithHeaderAndLinkV2RawContent copy$default(OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent, String str, String str2, String str3, String str4, String str5, String str6, GenieIntroLinkTypeV2RawContent genieIntroLinkTypeV2RawContent, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionParagraphWithHeaderAndLinkV2RawContent.headerText;
            }
            if ((i & 2) != 0) {
                str2 = orionParagraphWithHeaderAndLinkV2RawContent.headerAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionParagraphWithHeaderAndLinkV2RawContent.bodyText;
            }
            if ((i & 8) != 0) {
                str4 = orionParagraphWithHeaderAndLinkV2RawContent.bodyAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orionParagraphWithHeaderAndLinkV2RawContent.linkText;
            }
            if ((i & 32) != 0) {
                str6 = orionParagraphWithHeaderAndLinkV2RawContent.linkTextAccessibility;
            }
            if ((i & 64) != 0) {
                genieIntroLinkTypeV2RawContent = orionParagraphWithHeaderAndLinkV2RawContent.linkType;
            }
            if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                str7 = orionParagraphWithHeaderAndLinkV2RawContent.deeplinkId;
            }
            GenieIntroLinkTypeV2RawContent genieIntroLinkTypeV2RawContent2 = genieIntroLinkTypeV2RawContent;
            String str8 = str7;
            String str9 = str5;
            String str10 = str6;
            return orionParagraphWithHeaderAndLinkV2RawContent.copy(str, str2, str3, str4, str9, str10, genieIntroLinkTypeV2RawContent2, str8);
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
        public final GenieIntroLinkTypeV2RawContent getLinkType() {
            return this.linkType;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @NotNull
        public final OrionParagraphWithHeaderAndLinkV2RawContent copy(@Nullable String headerText, @Nullable String headerAccessibility, @Nullable String bodyText, @Nullable String bodyAccessibility, @Nullable String linkText, @Nullable String linkTextAccessibility, @Nullable GenieIntroLinkTypeV2RawContent linkType, @Nullable String deeplinkId) {
            return new OrionParagraphWithHeaderAndLinkV2RawContent(headerText, headerAccessibility, bodyText, bodyAccessibility, linkText, linkTextAccessibility, linkType, deeplinkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionParagraphWithHeaderAndLinkV2RawContent)) {
                return false;
            }
            OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent = (OrionParagraphWithHeaderAndLinkV2RawContent) other;
            return Intrinsics.areEqual(this.headerText, orionParagraphWithHeaderAndLinkV2RawContent.headerText) && Intrinsics.areEqual(this.headerAccessibility, orionParagraphWithHeaderAndLinkV2RawContent.headerAccessibility) && Intrinsics.areEqual(this.bodyText, orionParagraphWithHeaderAndLinkV2RawContent.bodyText) && Intrinsics.areEqual(this.bodyAccessibility, orionParagraphWithHeaderAndLinkV2RawContent.bodyAccessibility) && Intrinsics.areEqual(this.linkText, orionParagraphWithHeaderAndLinkV2RawContent.linkText) && Intrinsics.areEqual(this.linkTextAccessibility, orionParagraphWithHeaderAndLinkV2RawContent.linkTextAccessibility) && this.linkType == orionParagraphWithHeaderAndLinkV2RawContent.linkType && Intrinsics.areEqual(this.deeplinkId, orionParagraphWithHeaderAndLinkV2RawContent.deeplinkId);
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
        public final GenieIntroLinkTypeV2RawContent getLinkType() {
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
            GenieIntroLinkTypeV2RawContent genieIntroLinkTypeV2RawContent = this.linkType;
            int iHashCode7 = (iHashCode6 + (genieIntroLinkTypeV2RawContent == null ? 0 : genieIntroLinkTypeV2RawContent.hashCode())) * 31;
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
            return "OrionParagraphWithHeaderAndLinkV2RawContent(headerText=" + this.headerText + ", headerAccessibility=" + this.headerAccessibility + ", bodyText=" + this.bodyText + ", bodyAccessibility=" + this.bodyAccessibility + ", linkText=" + this.linkText + ", linkTextAccessibility=" + this.linkTextAccessibility + ", linkType=" + this.linkType + ", deeplinkId=" + this.deeplinkId + ")";
        }
    }

    public OrionGenieIntroV2RawContent(@Nullable String str, @Nullable String str2, @Nullable OrionHeroImageRawContent orionHeroImageRawContent, @Nullable OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent, @Nullable String str3, @Nullable List<OrionAssetAndParagraphV2RawContent> list, @Nullable OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent2, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent, @Nullable OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw) {
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.heroImg = orionHeroImageRawContent;
        this.topParagraph = orionParagraphWithHeaderAndLinkV2RawContent;
        this.contentVersion = str3;
        this.bulletItems = list;
        this.bottomParagraph = orionParagraphWithHeaderAndLinkV2RawContent2;
        this.primaryCTA = str4;
        this.primaryCTAAccessibility = str5;
        this.primaryCTAStyle = str6;
        this.dayPrior = orionGenieIntroV2DayPriorRawContent;
        this.primaryCTAStateColors = orionMultiPassIntroCtaColorRaw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGenieIntroV2RawContent copy$default(OrionGenieIntroV2RawContent orionGenieIntroV2RawContent, String str, String str2, OrionHeroImageRawContent orionHeroImageRawContent, OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent, String str3, List list, OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent2, String str4, String str5, String str6, OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent, OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieIntroV2RawContent.pageTitle;
        }
        if ((i & 2) != 0) {
            str2 = orionGenieIntroV2RawContent.pageTitleAccessibility;
        }
        if ((i & 4) != 0) {
            orionHeroImageRawContent = orionGenieIntroV2RawContent.heroImg;
        }
        if ((i & 8) != 0) {
            orionParagraphWithHeaderAndLinkV2RawContent = orionGenieIntroV2RawContent.topParagraph;
        }
        if ((i & 16) != 0) {
            str3 = orionGenieIntroV2RawContent.contentVersion;
        }
        if ((i & 32) != 0) {
            list = orionGenieIntroV2RawContent.bulletItems;
        }
        if ((i & 64) != 0) {
            orionParagraphWithHeaderAndLinkV2RawContent2 = orionGenieIntroV2RawContent.bottomParagraph;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str4 = orionGenieIntroV2RawContent.primaryCTA;
        }
        if ((i & 256) != 0) {
            str5 = orionGenieIntroV2RawContent.primaryCTAAccessibility;
        }
        if ((i & 512) != 0) {
            str6 = orionGenieIntroV2RawContent.primaryCTAStyle;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            orionGenieIntroV2DayPriorRawContent = orionGenieIntroV2RawContent.dayPrior;
        }
        if ((i & 2048) != 0) {
            orionMultiPassIntroCtaColorRaw = orionGenieIntroV2RawContent.primaryCTAStateColors;
        }
        OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent2 = orionGenieIntroV2DayPriorRawContent;
        OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw2 = orionMultiPassIntroCtaColorRaw;
        String str7 = str5;
        String str8 = str6;
        OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent3 = orionParagraphWithHeaderAndLinkV2RawContent2;
        String str9 = str4;
        String str10 = str3;
        List list2 = list;
        return orionGenieIntroV2RawContent.copy(str, str2, orionHeroImageRawContent, orionParagraphWithHeaderAndLinkV2RawContent, str10, list2, orionParagraphWithHeaderAndLinkV2RawContent3, str9, str7, str8, orionGenieIntroV2DayPriorRawContent2, orionMultiPassIntroCtaColorRaw2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrimaryCTAStyle() {
        return this.primaryCTAStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrionGenieIntroV2DayPriorRawContent getDayPrior() {
        return this.dayPrior;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionMultiPassIntroCtaColorRaw getPrimaryCTAStateColors() {
        return this.primaryCTAStateColors;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionHeroImageRawContent getHeroImg() {
        return this.heroImg;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionParagraphWithHeaderAndLinkV2RawContent getTopParagraph() {
        return this.topParagraph;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    public final List<OrionAssetAndParagraphV2RawContent> component6() {
        return this.bulletItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionParagraphWithHeaderAndLinkV2RawContent getBottomParagraph() {
        return this.bottomParagraph;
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
    public final OrionGenieIntroV2RawContent copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable OrionHeroImageRawContent heroImg, @Nullable OrionParagraphWithHeaderAndLinkV2RawContent topParagraph, @Nullable String contentVersion, @Nullable List<OrionAssetAndParagraphV2RawContent> bulletItems, @Nullable OrionParagraphWithHeaderAndLinkV2RawContent bottomParagraph, @Nullable String primaryCTA, @Nullable String primaryCTAAccessibility, @Nullable String primaryCTAStyle, @Nullable OrionGenieIntroV2DayPriorRawContent dayPrior, @Nullable OrionMultiPassIntroCtaColorRaw primaryCTAStateColors) {
        return new OrionGenieIntroV2RawContent(pageTitle, pageTitleAccessibility, heroImg, topParagraph, contentVersion, bulletItems, bottomParagraph, primaryCTA, primaryCTAAccessibility, primaryCTAStyle, dayPrior, primaryCTAStateColors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieIntroV2RawContent)) {
            return false;
        }
        OrionGenieIntroV2RawContent orionGenieIntroV2RawContent = (OrionGenieIntroV2RawContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionGenieIntroV2RawContent.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, orionGenieIntroV2RawContent.pageTitleAccessibility) && Intrinsics.areEqual(this.heroImg, orionGenieIntroV2RawContent.heroImg) && Intrinsics.areEqual(this.topParagraph, orionGenieIntroV2RawContent.topParagraph) && Intrinsics.areEqual(this.contentVersion, orionGenieIntroV2RawContent.contentVersion) && Intrinsics.areEqual(this.bulletItems, orionGenieIntroV2RawContent.bulletItems) && Intrinsics.areEqual(this.bottomParagraph, orionGenieIntroV2RawContent.bottomParagraph) && Intrinsics.areEqual(this.primaryCTA, orionGenieIntroV2RawContent.primaryCTA) && Intrinsics.areEqual(this.primaryCTAAccessibility, orionGenieIntroV2RawContent.primaryCTAAccessibility) && Intrinsics.areEqual(this.primaryCTAStyle, orionGenieIntroV2RawContent.primaryCTAStyle) && Intrinsics.areEqual(this.dayPrior, orionGenieIntroV2RawContent.dayPrior) && Intrinsics.areEqual(this.primaryCTAStateColors, orionGenieIntroV2RawContent.primaryCTAStateColors);
    }

    @Nullable
    public final OrionParagraphWithHeaderAndLinkV2RawContent getBottomParagraph() {
        return this.bottomParagraph;
    }

    @Nullable
    public final List<OrionAssetAndParagraphV2RawContent> getBulletItems() {
        return this.bulletItems;
    }

    @Nullable
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    public final OrionGenieIntroV2DayPriorRawContent getDayPrior() {
        return this.dayPrior;
    }

    @Nullable
    public final OrionHeroImageRawContent getHeroImg() {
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
    public final OrionMultiPassIntroCtaColorRaw getPrimaryCTAStateColors() {
        return this.primaryCTAStateColors;
    }

    @Nullable
    public final String getPrimaryCTAStyle() {
        return this.primaryCTAStyle;
    }

    @Nullable
    public final OrionParagraphWithHeaderAndLinkV2RawContent getTopParagraph() {
        return this.topParagraph;
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrionHeroImageRawContent orionHeroImageRawContent = this.heroImg;
        int iHashCode3 = (iHashCode2 + (orionHeroImageRawContent == null ? 0 : orionHeroImageRawContent.hashCode())) * 31;
        OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent = this.topParagraph;
        int iHashCode4 = (iHashCode3 + (orionParagraphWithHeaderAndLinkV2RawContent == null ? 0 : orionParagraphWithHeaderAndLinkV2RawContent.hashCode())) * 31;
        String str3 = this.contentVersion;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<OrionAssetAndParagraphV2RawContent> list = this.bulletItems;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent2 = this.bottomParagraph;
        int iHashCode7 = (iHashCode6 + (orionParagraphWithHeaderAndLinkV2RawContent2 == null ? 0 : orionParagraphWithHeaderAndLinkV2RawContent2.hashCode())) * 31;
        String str4 = this.primaryCTA;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.primaryCTAAccessibility;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.primaryCTAStyle;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        OrionGenieIntroV2DayPriorRawContent orionGenieIntroV2DayPriorRawContent = this.dayPrior;
        int iHashCode11 = (iHashCode10 + (orionGenieIntroV2DayPriorRawContent == null ? 0 : orionGenieIntroV2DayPriorRawContent.hashCode())) * 31;
        OrionMultiPassIntroCtaColorRaw orionMultiPassIntroCtaColorRaw = this.primaryCTAStateColors;
        return iHashCode11 + (orionMultiPassIntroCtaColorRaw != null ? orionMultiPassIntroCtaColorRaw.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        MagicAccessDocumentValidation.ValidationResult failed;
        MagicAccessDocumentValidation.ValidationResult failed2;
        MagicAccessDocumentValidation.ValidationResult failed3;
        OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent = this.topParagraph;
        if (orionParagraphWithHeaderAndLinkV2RawContent == null || (failed = orionParagraphWithHeaderAndLinkV2RawContent.isValid()) == null) {
            failed = new MagicAccessDocumentValidation.ValidationResult.Failed("topParagraph");
        }
        OrionParagraphWithHeaderAndLinkV2RawContent orionParagraphWithHeaderAndLinkV2RawContent2 = this.bottomParagraph;
        if (orionParagraphWithHeaderAndLinkV2RawContent2 == null || (failed2 = orionParagraphWithHeaderAndLinkV2RawContent2.isValid()) == null) {
            failed2 = new MagicAccessDocumentValidation.ValidationResult.Failed("bottomParagraph");
        }
        List<OrionAssetAndParagraphV2RawContent> list = this.bulletItems;
        if (list == null || (failed3 = isValid(list)) == null) {
            failed3 = new MagicAccessDocumentValidation.ValidationResult.Failed("bulletItems");
        }
        String str = this.primaryCTA;
        return failed.plus(failed2).plus(failed3).plus((str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("primaryCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE);
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroV2RawContent(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", heroImg=" + this.heroImg + ", topParagraph=" + this.topParagraph + ", contentVersion=" + this.contentVersion + ", bulletItems=" + this.bulletItems + ", bottomParagraph=" + this.bottomParagraph + ", primaryCTA=" + this.primaryCTA + ", primaryCTAAccessibility=" + this.primaryCTAAccessibility + ", primaryCTAStyle=" + this.primaryCTAStyle + ", dayPrior=" + this.dayPrior + ", primaryCTAStateColors=" + this.primaryCTAStateColors + ")";
    }

    private final MagicAccessDocumentValidation.ValidationResult isValid(List<OrionAssetAndParagraphV2RawContent> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((OrionAssetAndParagraphV2RawContent) it.next()).isValid() instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
                String name = OrionAssetAndParagraphV2RawContent.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return new MagicAccessDocumentValidation.ValidationResult.Failed(name);
            }
        }
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
