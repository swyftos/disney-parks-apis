package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002@AB«\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010'\u001a\u00020(H\u0016J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003JË\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageTitleAccessibility", "conflictTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictTypeDetailsDocument;", "removeButtonCTA", "removeButtonCTAAccessibility", "removeButtonStyle", "conflictsResolvedPageTitle", "conflictsResolvedPageTitleAccessibility", "conflictsResolvedSectionTitle", "conflictsResolvedSectionTitleAccessibility", "conflictsResolvedAssetId", "deadEndCTA", "deadEndCTAAccessibility", "continueCTA", "continueCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getConflictTypes", "()Ljava/util/Map;", "getRemoveButtonCTA", "getRemoveButtonCTAAccessibility", "getRemoveButtonStyle", "getConflictsResolvedPageTitle", "getConflictsResolvedPageTitleAccessibility", "getConflictsResolvedSectionTitle", "getConflictsResolvedSectionTitleAccessibility", "getConflictsResolvedAssetId", "getDeadEndCTA", "getDeadEndCTAAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "JamConflictTypeDetailsDocument", "JamConflictResolutionDocument", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JamDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final Map<String, JamConflictTypeDetailsDocument> conflictTypes;

    @Nullable
    private final String conflictsResolvedAssetId;

    @Nullable
    private final String conflictsResolvedPageTitle;

    @Nullable
    private final String conflictsResolvedPageTitleAccessibility;

    @Nullable
    private final String conflictsResolvedSectionTitle;

    @Nullable
    private final String conflictsResolvedSectionTitleAccessibility;

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final String deadEndCTA;

    @Nullable
    private final String deadEndCTAAccessibility;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String removeButtonCTA;

    @Nullable
    private final String removeButtonCTAAccessibility;

    @Nullable
    private final String removeButtonStyle;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictResolutionDocument;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ctaCopy", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ctaCopyAccessibility", "ctaStyle", "<init>", "(Lkotlin/Unit;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lkotlin/Unit;", "Lkotlin/Unit;", "getCtaCopy", "()Ljava/lang/String;", "getCtaCopyAccessibility", "getCtaStyle", "component1", "component2", "component3", "component4", "copy", "(Lkotlin/Unit;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictResolutionDocument;", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamConflictResolutionDocument {

        @Nullable
        private final String ctaCopy;

        @Nullable
        private final String ctaCopyAccessibility;

        @Nullable
        private final String ctaStyle;

        @Nullable
        private final Unit type;

        public JamConflictResolutionDocument(@Nullable Unit unit, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.type = unit;
            this.ctaCopy = str;
            this.ctaCopyAccessibility = str2;
            this.ctaStyle = str3;
        }

        public static /* synthetic */ JamConflictResolutionDocument copy$default(JamConflictResolutionDocument jamConflictResolutionDocument, Unit unit, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                unit = jamConflictResolutionDocument.type;
            }
            if ((i & 2) != 0) {
                str = jamConflictResolutionDocument.ctaCopy;
            }
            if ((i & 4) != 0) {
                str2 = jamConflictResolutionDocument.ctaCopyAccessibility;
            }
            if ((i & 8) != 0) {
                str3 = jamConflictResolutionDocument.ctaStyle;
            }
            return jamConflictResolutionDocument.copy(unit, str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Unit getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCtaCopy() {
            return this.ctaCopy;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCtaCopyAccessibility() {
            return this.ctaCopyAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCtaStyle() {
            return this.ctaStyle;
        }

        @NotNull
        public final JamConflictResolutionDocument copy(@Nullable Unit type, @Nullable String ctaCopy, @Nullable String ctaCopyAccessibility, @Nullable String ctaStyle) {
            return new JamConflictResolutionDocument(type, ctaCopy, ctaCopyAccessibility, ctaStyle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamConflictResolutionDocument)) {
                return false;
            }
            JamConflictResolutionDocument jamConflictResolutionDocument = (JamConflictResolutionDocument) other;
            return Intrinsics.areEqual(this.type, jamConflictResolutionDocument.type) && Intrinsics.areEqual(this.ctaCopy, jamConflictResolutionDocument.ctaCopy) && Intrinsics.areEqual(this.ctaCopyAccessibility, jamConflictResolutionDocument.ctaCopyAccessibility) && Intrinsics.areEqual(this.ctaStyle, jamConflictResolutionDocument.ctaStyle);
        }

        @Nullable
        public final String getCtaCopy() {
            return this.ctaCopy;
        }

        @Nullable
        public final String getCtaCopyAccessibility() {
            return this.ctaCopyAccessibility;
        }

        @Nullable
        public final String getCtaStyle() {
            return this.ctaStyle;
        }

        @Nullable
        public final Unit getType() {
            return this.type;
        }

        public int hashCode() {
            Unit unit = this.type;
            int iHashCode = (unit == null ? 0 : unit.hashCode()) * 31;
            String str = this.ctaCopy;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.ctaCopyAccessibility;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaStyle;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "JamConflictResolutionDocument(type=" + this.type + ", ctaCopy=" + this.ctaCopy + ", ctaCopyAccessibility=" + this.ctaCopyAccessibility + ", ctaStyle=" + this.ctaStyle + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictTypeDetailsDocument;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "titleAccessibility", "description", "descriptionAccessibility", "resolutions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictResolutionDocument;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getResolutions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamConflictTypeDetailsDocument {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final List<JamConflictResolutionDocument> resolutions;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public JamConflictTypeDetailsDocument(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<JamConflictResolutionDocument> list) {
            this.title = str;
            this.titleAccessibility = str2;
            this.description = str3;
            this.descriptionAccessibility = str4;
            this.resolutions = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JamConflictTypeDetailsDocument copy$default(JamConflictTypeDetailsDocument jamConflictTypeDetailsDocument, String str, String str2, String str3, String str4, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jamConflictTypeDetailsDocument.title;
            }
            if ((i & 2) != 0) {
                str2 = jamConflictTypeDetailsDocument.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = jamConflictTypeDetailsDocument.description;
            }
            if ((i & 8) != 0) {
                str4 = jamConflictTypeDetailsDocument.descriptionAccessibility;
            }
            if ((i & 16) != 0) {
                list = jamConflictTypeDetailsDocument.resolutions;
            }
            List list2 = list;
            String str5 = str3;
            return jamConflictTypeDetailsDocument.copy(str, str2, str5, str4, list2);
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
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        public final List<JamConflictResolutionDocument> component5() {
            return this.resolutions;
        }

        @NotNull
        public final JamConflictTypeDetailsDocument copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable List<JamConflictResolutionDocument> resolutions) {
            return new JamConflictTypeDetailsDocument(title, titleAccessibility, description, descriptionAccessibility, resolutions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamConflictTypeDetailsDocument)) {
                return false;
            }
            JamConflictTypeDetailsDocument jamConflictTypeDetailsDocument = (JamConflictTypeDetailsDocument) other;
            return Intrinsics.areEqual(this.title, jamConflictTypeDetailsDocument.title) && Intrinsics.areEqual(this.titleAccessibility, jamConflictTypeDetailsDocument.titleAccessibility) && Intrinsics.areEqual(this.description, jamConflictTypeDetailsDocument.description) && Intrinsics.areEqual(this.descriptionAccessibility, jamConflictTypeDetailsDocument.descriptionAccessibility) && Intrinsics.areEqual(this.resolutions, jamConflictTypeDetailsDocument.resolutions);
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        public final List<JamConflictResolutionDocument> getResolutions() {
            return this.resolutions;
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
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<JamConflictResolutionDocument> list = this.resolutions;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "JamConflictTypeDetailsDocument(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", resolutions=" + this.resolutions + ")";
        }
    }

    public JamDocument(@Nullable String str, @Nullable String str2, @Nullable Map<String, JamConflictTypeDetailsDocument> map, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.conflictTypes = map;
        this.removeButtonCTA = str3;
        this.removeButtonCTAAccessibility = str4;
        this.removeButtonStyle = str5;
        this.conflictsResolvedPageTitle = str6;
        this.conflictsResolvedPageTitleAccessibility = str7;
        this.conflictsResolvedSectionTitle = str8;
        this.conflictsResolvedSectionTitleAccessibility = str9;
        this.conflictsResolvedAssetId = str10;
        this.deadEndCTA = str11;
        this.deadEndCTAAccessibility = str12;
        this.continueCTA = str13;
        this.continueCTAAccessibility = str14;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getConflictsResolvedSectionTitleAccessibility() {
        return this.conflictsResolvedSectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getConflictsResolvedAssetId() {
        return this.conflictsResolvedAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDeadEndCTA() {
        return this.deadEndCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDeadEndCTAAccessibility() {
        return this.deadEndCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final Map<String, JamConflictTypeDetailsDocument> component3() {
        return this.conflictTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemoveButtonCTA() {
        return this.removeButtonCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRemoveButtonCTAAccessibility() {
        return this.removeButtonCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRemoveButtonStyle() {
        return this.removeButtonStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConflictsResolvedPageTitle() {
        return this.conflictsResolvedPageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConflictsResolvedPageTitleAccessibility() {
        return this.conflictsResolvedPageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getConflictsResolvedSectionTitle() {
        return this.conflictsResolvedSectionTitle;
    }

    @NotNull
    public final JamDocument copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable Map<String, JamConflictTypeDetailsDocument> conflictTypes, @Nullable String removeButtonCTA, @Nullable String removeButtonCTAAccessibility, @Nullable String removeButtonStyle, @Nullable String conflictsResolvedPageTitle, @Nullable String conflictsResolvedPageTitleAccessibility, @Nullable String conflictsResolvedSectionTitle, @Nullable String conflictsResolvedSectionTitleAccessibility, @Nullable String conflictsResolvedAssetId, @Nullable String deadEndCTA, @Nullable String deadEndCTAAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility) {
        return new JamDocument(pageTitle, pageTitleAccessibility, conflictTypes, removeButtonCTA, removeButtonCTAAccessibility, removeButtonStyle, conflictsResolvedPageTitle, conflictsResolvedPageTitleAccessibility, conflictsResolvedSectionTitle, conflictsResolvedSectionTitleAccessibility, conflictsResolvedAssetId, deadEndCTA, deadEndCTAAccessibility, continueCTA, continueCTAAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JamDocument)) {
            return false;
        }
        JamDocument jamDocument = (JamDocument) other;
        return Intrinsics.areEqual(this.pageTitle, jamDocument.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, jamDocument.pageTitleAccessibility) && Intrinsics.areEqual(this.conflictTypes, jamDocument.conflictTypes) && Intrinsics.areEqual(this.removeButtonCTA, jamDocument.removeButtonCTA) && Intrinsics.areEqual(this.removeButtonCTAAccessibility, jamDocument.removeButtonCTAAccessibility) && Intrinsics.areEqual(this.removeButtonStyle, jamDocument.removeButtonStyle) && Intrinsics.areEqual(this.conflictsResolvedPageTitle, jamDocument.conflictsResolvedPageTitle) && Intrinsics.areEqual(this.conflictsResolvedPageTitleAccessibility, jamDocument.conflictsResolvedPageTitleAccessibility) && Intrinsics.areEqual(this.conflictsResolvedSectionTitle, jamDocument.conflictsResolvedSectionTitle) && Intrinsics.areEqual(this.conflictsResolvedSectionTitleAccessibility, jamDocument.conflictsResolvedSectionTitleAccessibility) && Intrinsics.areEqual(this.conflictsResolvedAssetId, jamDocument.conflictsResolvedAssetId) && Intrinsics.areEqual(this.deadEndCTA, jamDocument.deadEndCTA) && Intrinsics.areEqual(this.deadEndCTAAccessibility, jamDocument.deadEndCTAAccessibility) && Intrinsics.areEqual(this.continueCTA, jamDocument.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, jamDocument.continueCTAAccessibility);
    }

    @Nullable
    public final Map<String, JamConflictTypeDetailsDocument> getConflictTypes() {
        return this.conflictTypes;
    }

    @Nullable
    public final String getConflictsResolvedAssetId() {
        return this.conflictsResolvedAssetId;
    }

    @Nullable
    public final String getConflictsResolvedPageTitle() {
        return this.conflictsResolvedPageTitle;
    }

    @Nullable
    public final String getConflictsResolvedPageTitleAccessibility() {
        return this.conflictsResolvedPageTitleAccessibility;
    }

    @Nullable
    public final String getConflictsResolvedSectionTitle() {
        return this.conflictsResolvedSectionTitle;
    }

    @Nullable
    public final String getConflictsResolvedSectionTitleAccessibility() {
        return this.conflictsResolvedSectionTitleAccessibility;
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    public final String getDeadEndCTA() {
        return this.deadEndCTA;
    }

    @Nullable
    public final String getDeadEndCTAAccessibility() {
        return this.deadEndCTAAccessibility;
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
    public final String getRemoveButtonCTA() {
        return this.removeButtonCTA;
    }

    @Nullable
    public final String getRemoveButtonCTAAccessibility() {
        return this.removeButtonCTAAccessibility;
    }

    @Nullable
    public final String getRemoveButtonStyle() {
        return this.removeButtonStyle;
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, JamConflictTypeDetailsDocument> map = this.conflictTypes;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.removeButtonCTA;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.removeButtonCTAAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.removeButtonStyle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.conflictsResolvedPageTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.conflictsResolvedPageTitleAccessibility;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.conflictsResolvedSectionTitle;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.conflictsResolvedSectionTitleAccessibility;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.conflictsResolvedAssetId;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.deadEndCTA;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.deadEndCTAAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.continueCTA;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.continueCTAAccessibility;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        Map<String, JamConflictTypeDetailsDocument> map = this.conflictTypes;
        if (map == null || map.isEmpty()) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("conflictTypes");
        }
        String str = this.removeButtonCTA;
        if (str == null || str.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("removeButtonCTA");
        }
        String str2 = this.continueCTA;
        return (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("continueCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "JamDocument(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", conflictTypes=" + this.conflictTypes + ", removeButtonCTA=" + this.removeButtonCTA + ", removeButtonCTAAccessibility=" + this.removeButtonCTAAccessibility + ", removeButtonStyle=" + this.removeButtonStyle + ", conflictsResolvedPageTitle=" + this.conflictsResolvedPageTitle + ", conflictsResolvedPageTitleAccessibility=" + this.conflictsResolvedPageTitleAccessibility + ", conflictsResolvedSectionTitle=" + this.conflictsResolvedSectionTitle + ", conflictsResolvedSectionTitleAccessibility=" + this.conflictsResolvedSectionTitleAccessibility + ", conflictsResolvedAssetId=" + this.conflictsResolvedAssetId + ", deadEndCTA=" + this.deadEndCTA + ", deadEndCTAAccessibility=" + this.deadEndCTAAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ")";
    }
}
