package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002@AB«\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010'\u001a\u00020(H\u0016J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003JË\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", "", "pageTitleAccessibility", "conflictTypes", "", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictTypeDetailsDocument;", "removeButtonCTA", "removeButtonCTAAccessibility", "removeButtonStyle", "conflictsResolvedPageTitle", "conflictsResolvedPageTitleAccessibility", "conflictsResolvedSectionTitle", "conflictsResolvedSectionTitleAccessibility", "conflictsResolvedAssetId", "deadEndCTA", "deadEndCTAAccessibility", "continueCTA", "continueCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getConflictTypes", "()Ljava/util/Map;", "getRemoveButtonCTA", "getRemoveButtonCTAAccessibility", "getRemoveButtonStyle", "getConflictsResolvedPageTitle", "getConflictsResolvedPageTitleAccessibility", "getConflictsResolvedSectionTitle", "getConflictsResolvedSectionTitleAccessibility", "getConflictsResolvedAssetId", "getDeadEndCTA", "getDeadEndCTAAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JamConflictTypeDetailsDocument", "JamConflictResolutionDocument", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JamDocument implements MagicAccessDocumentValidation {
    private final Map<String, JamConflictTypeDetailsDocument> conflictTypes;
    private final String conflictsResolvedAssetId;
    private final String conflictsResolvedPageTitle;
    private final String conflictsResolvedPageTitleAccessibility;
    private final String conflictsResolvedSectionTitle;
    private final String conflictsResolvedSectionTitleAccessibility;
    private final String continueCTA;
    private final String continueCTAAccessibility;
    private final String deadEndCTA;
    private final String deadEndCTAAccessibility;
    private final String pageTitle;
    private final String pageTitleAccessibility;
    private final String removeButtonCTA;
    private final String removeButtonCTAAccessibility;
    private final String removeButtonStyle;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictResolutionDocument;", "", "type", "", "ctaCopy", "", "ctaCopyAccessibility", "ctaStyle", "<init>", "(Lkotlin/Unit;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lkotlin/Unit;", "Lkotlin/Unit;", "getCtaCopy", "()Ljava/lang/String;", "getCtaCopyAccessibility", "getCtaStyle", "component1", "component2", "component3", "component4", "copy", "(Lkotlin/Unit;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictResolutionDocument;", "equals", "", "other", "hashCode", "", "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamConflictResolutionDocument {
        private final String ctaCopy;
        private final String ctaCopyAccessibility;
        private final String ctaStyle;
        private final Unit type;

        public JamConflictResolutionDocument(Unit unit, String str, String str2, String str3) {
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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Unit getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCtaCopy() {
            return this.ctaCopy;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCtaCopyAccessibility() {
            return this.ctaCopyAccessibility;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCtaStyle() {
            return this.ctaStyle;
        }

        public final JamConflictResolutionDocument copy(Unit type, String ctaCopy, String ctaCopyAccessibility, String ctaStyle) {
            return new JamConflictResolutionDocument(type, ctaCopy, ctaCopyAccessibility, ctaStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamConflictResolutionDocument)) {
                return false;
            }
            JamConflictResolutionDocument jamConflictResolutionDocument = (JamConflictResolutionDocument) other;
            return Intrinsics.areEqual(this.type, jamConflictResolutionDocument.type) && Intrinsics.areEqual(this.ctaCopy, jamConflictResolutionDocument.ctaCopy) && Intrinsics.areEqual(this.ctaCopyAccessibility, jamConflictResolutionDocument.ctaCopyAccessibility) && Intrinsics.areEqual(this.ctaStyle, jamConflictResolutionDocument.ctaStyle);
        }

        public final String getCtaCopy() {
            return this.ctaCopy;
        }

        public final String getCtaCopyAccessibility() {
            return this.ctaCopyAccessibility;
        }

        public final String getCtaStyle() {
            return this.ctaStyle;
        }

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

        public String toString() {
            return "JamConflictResolutionDocument(type=" + this.type + ", ctaCopy=" + this.ctaCopy + ", ctaCopyAccessibility=" + this.ctaCopyAccessibility + ", ctaStyle=" + this.ctaStyle + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictTypeDetailsDocument;", "", "title", "", "titleAccessibility", "description", "descriptionAccessibility", "resolutions", "", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument$JamConflictResolutionDocument;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getResolutions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamConflictTypeDetailsDocument {
        private final String description;
        private final String descriptionAccessibility;
        private final List<JamConflictResolutionDocument> resolutions;
        private final String title;
        private final String titleAccessibility;

        public JamConflictTypeDetailsDocument(String str, String str2, String str3, String str4, List<JamConflictResolutionDocument> list) {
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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        public final List<JamConflictResolutionDocument> component5() {
            return this.resolutions;
        }

        public final JamConflictTypeDetailsDocument copy(String title, String titleAccessibility, String description, String descriptionAccessibility, List<JamConflictResolutionDocument> resolutions) {
            return new JamConflictTypeDetailsDocument(title, titleAccessibility, description, descriptionAccessibility, resolutions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamConflictTypeDetailsDocument)) {
                return false;
            }
            JamConflictTypeDetailsDocument jamConflictTypeDetailsDocument = (JamConflictTypeDetailsDocument) other;
            return Intrinsics.areEqual(this.title, jamConflictTypeDetailsDocument.title) && Intrinsics.areEqual(this.titleAccessibility, jamConflictTypeDetailsDocument.titleAccessibility) && Intrinsics.areEqual(this.description, jamConflictTypeDetailsDocument.description) && Intrinsics.areEqual(this.descriptionAccessibility, jamConflictTypeDetailsDocument.descriptionAccessibility) && Intrinsics.areEqual(this.resolutions, jamConflictTypeDetailsDocument.resolutions);
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        public final List<JamConflictResolutionDocument> getResolutions() {
            return this.resolutions;
        }

        public final String getTitle() {
            return this.title;
        }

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

        public String toString() {
            return "JamConflictTypeDetailsDocument(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", resolutions=" + this.resolutions + ")";
        }
    }

    public JamDocument(String str, String str2, Map<String, JamConflictTypeDetailsDocument> map, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getConflictsResolvedSectionTitleAccessibility() {
        return this.conflictsResolvedSectionTitleAccessibility;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getConflictsResolvedAssetId() {
        return this.conflictsResolvedAssetId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDeadEndCTA() {
        return this.deadEndCTA;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDeadEndCTAAccessibility() {
        return this.deadEndCTAAccessibility;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    public final Map<String, JamConflictTypeDetailsDocument> component3() {
        return this.conflictTypes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemoveButtonCTA() {
        return this.removeButtonCTA;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRemoveButtonCTAAccessibility() {
        return this.removeButtonCTAAccessibility;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRemoveButtonStyle() {
        return this.removeButtonStyle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConflictsResolvedPageTitle() {
        return this.conflictsResolvedPageTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConflictsResolvedPageTitleAccessibility() {
        return this.conflictsResolvedPageTitleAccessibility;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getConflictsResolvedSectionTitle() {
        return this.conflictsResolvedSectionTitle;
    }

    public final JamDocument copy(String pageTitle, String pageTitleAccessibility, Map<String, JamConflictTypeDetailsDocument> conflictTypes, String removeButtonCTA, String removeButtonCTAAccessibility, String removeButtonStyle, String conflictsResolvedPageTitle, String conflictsResolvedPageTitleAccessibility, String conflictsResolvedSectionTitle, String conflictsResolvedSectionTitleAccessibility, String conflictsResolvedAssetId, String deadEndCTA, String deadEndCTAAccessibility, String continueCTA, String continueCTAAccessibility) {
        return new JamDocument(pageTitle, pageTitleAccessibility, conflictTypes, removeButtonCTA, removeButtonCTAAccessibility, removeButtonStyle, conflictsResolvedPageTitle, conflictsResolvedPageTitleAccessibility, conflictsResolvedSectionTitle, conflictsResolvedSectionTitleAccessibility, conflictsResolvedAssetId, deadEndCTA, deadEndCTAAccessibility, continueCTA, continueCTAAccessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JamDocument)) {
            return false;
        }
        JamDocument jamDocument = (JamDocument) other;
        return Intrinsics.areEqual(this.pageTitle, jamDocument.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, jamDocument.pageTitleAccessibility) && Intrinsics.areEqual(this.conflictTypes, jamDocument.conflictTypes) && Intrinsics.areEqual(this.removeButtonCTA, jamDocument.removeButtonCTA) && Intrinsics.areEqual(this.removeButtonCTAAccessibility, jamDocument.removeButtonCTAAccessibility) && Intrinsics.areEqual(this.removeButtonStyle, jamDocument.removeButtonStyle) && Intrinsics.areEqual(this.conflictsResolvedPageTitle, jamDocument.conflictsResolvedPageTitle) && Intrinsics.areEqual(this.conflictsResolvedPageTitleAccessibility, jamDocument.conflictsResolvedPageTitleAccessibility) && Intrinsics.areEqual(this.conflictsResolvedSectionTitle, jamDocument.conflictsResolvedSectionTitle) && Intrinsics.areEqual(this.conflictsResolvedSectionTitleAccessibility, jamDocument.conflictsResolvedSectionTitleAccessibility) && Intrinsics.areEqual(this.conflictsResolvedAssetId, jamDocument.conflictsResolvedAssetId) && Intrinsics.areEqual(this.deadEndCTA, jamDocument.deadEndCTA) && Intrinsics.areEqual(this.deadEndCTAAccessibility, jamDocument.deadEndCTAAccessibility) && Intrinsics.areEqual(this.continueCTA, jamDocument.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, jamDocument.continueCTAAccessibility);
    }

    public final Map<String, JamConflictTypeDetailsDocument> getConflictTypes() {
        return this.conflictTypes;
    }

    public final String getConflictsResolvedAssetId() {
        return this.conflictsResolvedAssetId;
    }

    public final String getConflictsResolvedPageTitle() {
        return this.conflictsResolvedPageTitle;
    }

    public final String getConflictsResolvedPageTitleAccessibility() {
        return this.conflictsResolvedPageTitleAccessibility;
    }

    public final String getConflictsResolvedSectionTitle() {
        return this.conflictsResolvedSectionTitle;
    }

    public final String getConflictsResolvedSectionTitleAccessibility() {
        return this.conflictsResolvedSectionTitleAccessibility;
    }

    public final String getContinueCTA() {
        return this.continueCTA;
    }

    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    public final String getDeadEndCTA() {
        return this.deadEndCTA;
    }

    public final String getDeadEndCTAAccessibility() {
        return this.deadEndCTAAccessibility;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    public final String getRemoveButtonCTA() {
        return this.removeButtonCTA;
    }

    public final String getRemoveButtonCTAAccessibility() {
        return this.removeButtonCTAAccessibility;
    }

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

    public String toString() {
        return "JamDocument(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", conflictTypes=" + this.conflictTypes + ", removeButtonCTA=" + this.removeButtonCTA + ", removeButtonCTAAccessibility=" + this.removeButtonCTAAccessibility + ", removeButtonStyle=" + this.removeButtonStyle + ", conflictsResolvedPageTitle=" + this.conflictsResolvedPageTitle + ", conflictsResolvedPageTitleAccessibility=" + this.conflictsResolvedPageTitleAccessibility + ", conflictsResolvedSectionTitle=" + this.conflictsResolvedSectionTitle + ", conflictsResolvedSectionTitleAccessibility=" + this.conflictsResolvedSectionTitleAccessibility + ", conflictsResolvedAssetId=" + this.conflictsResolvedAssetId + ", deadEndCTA=" + this.deadEndCTA + ", deadEndCTAAccessibility=" + this.deadEndCTAAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ")";
    }
}
