package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004?@ABB¡\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010'\u001a\u00020(H\u0016J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¿\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", "", "pageTitleAccessibility", "conflictTypes", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamConflictTypeDetailsDocument;", "removeButtonCTA", "removeButtonCTAAccessibility", "removeButtonStyle", "conflictsResolvedPageTitle", "conflictsResolvedPageTitleAccessibility", "conflictsResolvedSectionTitle", "conflictsResolvedSectionTitleAccessibility", "conflictsResolvedDescriptionConfig", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamConflictsResolvedDescriptions;", "conflictsResolvedAssetId", "continueCTA", "continueCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamConflictsResolvedDescriptions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getConflictTypes", "()Ljava/util/Map;", "getRemoveButtonCTA", "getRemoveButtonCTAAccessibility", "getRemoveButtonStyle", "getConflictsResolvedPageTitle", "getConflictsResolvedPageTitleAccessibility", "getConflictsResolvedSectionTitle", "getConflictsResolvedSectionTitleAccessibility", "getConflictsResolvedDescriptionConfig", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamConflictsResolvedDescriptions;", "getConflictsResolvedAssetId", "getContinueCTA", "getContinueCTAAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "", "hashCode", "", "toString", "OrionJamConflictsResolvedDescriptions", "OrionJamConflictTypeDetailsDocument", "OrionConflictResolutionDocument", "OrionJamResolutionTypeDocument", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionJamDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final Map<String, OrionJamConflictTypeDetailsDocument> conflictTypes;

    @Nullable
    private final String conflictsResolvedAssetId;

    @Nullable
    private final OrionJamConflictsResolvedDescriptions conflictsResolvedDescriptionConfig;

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
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String removeButtonCTA;

    @Nullable
    private final String removeButtonCTAAccessibility;

    @Nullable
    private final String removeButtonStyle;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionConflictResolutionDocument;", "", "type", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamResolutionTypeDocument;", "ctaCopy", "", "ctaCopyAccessibility", "ctaStyle", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamResolutionTypeDocument;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamResolutionTypeDocument;", "getCtaCopy", "()Ljava/lang/String;", "getCtaCopyAccessibility", "getCtaStyle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionConflictResolutionDocument {

        @Nullable
        private final String ctaCopy;

        @Nullable
        private final String ctaCopyAccessibility;

        @Nullable
        private final String ctaStyle;

        @Nullable
        private final OrionJamResolutionTypeDocument type;

        public OrionConflictResolutionDocument(@Nullable OrionJamResolutionTypeDocument orionJamResolutionTypeDocument, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.type = orionJamResolutionTypeDocument;
            this.ctaCopy = str;
            this.ctaCopyAccessibility = str2;
            this.ctaStyle = str3;
        }

        public static /* synthetic */ OrionConflictResolutionDocument copy$default(OrionConflictResolutionDocument orionConflictResolutionDocument, OrionJamResolutionTypeDocument orionJamResolutionTypeDocument, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                orionJamResolutionTypeDocument = orionConflictResolutionDocument.type;
            }
            if ((i & 2) != 0) {
                str = orionConflictResolutionDocument.ctaCopy;
            }
            if ((i & 4) != 0) {
                str2 = orionConflictResolutionDocument.ctaCopyAccessibility;
            }
            if ((i & 8) != 0) {
                str3 = orionConflictResolutionDocument.ctaStyle;
            }
            return orionConflictResolutionDocument.copy(orionJamResolutionTypeDocument, str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionJamResolutionTypeDocument getType() {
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
        public final OrionConflictResolutionDocument copy(@Nullable OrionJamResolutionTypeDocument type, @Nullable String ctaCopy, @Nullable String ctaCopyAccessibility, @Nullable String ctaStyle) {
            return new OrionConflictResolutionDocument(type, ctaCopy, ctaCopyAccessibility, ctaStyle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionConflictResolutionDocument)) {
                return false;
            }
            OrionConflictResolutionDocument orionConflictResolutionDocument = (OrionConflictResolutionDocument) other;
            return this.type == orionConflictResolutionDocument.type && Intrinsics.areEqual(this.ctaCopy, orionConflictResolutionDocument.ctaCopy) && Intrinsics.areEqual(this.ctaCopyAccessibility, orionConflictResolutionDocument.ctaCopyAccessibility) && Intrinsics.areEqual(this.ctaStyle, orionConflictResolutionDocument.ctaStyle);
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
        public final OrionJamResolutionTypeDocument getType() {
            return this.type;
        }

        public int hashCode() {
            OrionJamResolutionTypeDocument orionJamResolutionTypeDocument = this.type;
            int iHashCode = (orionJamResolutionTypeDocument == null ? 0 : orionJamResolutionTypeDocument.hashCode()) * 31;
            String str = this.ctaCopy;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.ctaCopyAccessibility;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaStyle;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionConflictResolutionDocument(type=" + this.type + ", ctaCopy=" + this.ctaCopy + ", ctaCopyAccessibility=" + this.ctaCopyAccessibility + ", ctaStyle=" + this.ctaStyle + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamConflictTypeDetailsDocument;", "", MessageBundle.TITLE_ENTRY, "", "titleAccessibility", "description", "descriptionAccessibility", "resolutions", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionConflictResolutionDocument;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getResolutions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionJamConflictTypeDetailsDocument {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final List<OrionConflictResolutionDocument> resolutions;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public OrionJamConflictTypeDetailsDocument(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<OrionConflictResolutionDocument> list) {
            this.title = str;
            this.titleAccessibility = str2;
            this.description = str3;
            this.descriptionAccessibility = str4;
            this.resolutions = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionJamConflictTypeDetailsDocument copy$default(OrionJamConflictTypeDetailsDocument orionJamConflictTypeDetailsDocument, String str, String str2, String str3, String str4, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionJamConflictTypeDetailsDocument.title;
            }
            if ((i & 2) != 0) {
                str2 = orionJamConflictTypeDetailsDocument.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionJamConflictTypeDetailsDocument.description;
            }
            if ((i & 8) != 0) {
                str4 = orionJamConflictTypeDetailsDocument.descriptionAccessibility;
            }
            if ((i & 16) != 0) {
                list = orionJamConflictTypeDetailsDocument.resolutions;
            }
            List list2 = list;
            String str5 = str3;
            return orionJamConflictTypeDetailsDocument.copy(str, str2, str5, str4, list2);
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
        public final List<OrionConflictResolutionDocument> component5() {
            return this.resolutions;
        }

        @NotNull
        public final OrionJamConflictTypeDetailsDocument copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable List<OrionConflictResolutionDocument> resolutions) {
            return new OrionJamConflictTypeDetailsDocument(title, titleAccessibility, description, descriptionAccessibility, resolutions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionJamConflictTypeDetailsDocument)) {
                return false;
            }
            OrionJamConflictTypeDetailsDocument orionJamConflictTypeDetailsDocument = (OrionJamConflictTypeDetailsDocument) other;
            return Intrinsics.areEqual(this.title, orionJamConflictTypeDetailsDocument.title) && Intrinsics.areEqual(this.titleAccessibility, orionJamConflictTypeDetailsDocument.titleAccessibility) && Intrinsics.areEqual(this.description, orionJamConflictTypeDetailsDocument.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionJamConflictTypeDetailsDocument.descriptionAccessibility) && Intrinsics.areEqual(this.resolutions, orionJamConflictTypeDetailsDocument.resolutions);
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
        public final List<OrionConflictResolutionDocument> getResolutions() {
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
            List<OrionConflictResolutionDocument> list = this.resolutions;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionJamConflictTypeDetailsDocument(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", resolutions=" + this.resolutions + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamConflictsResolvedDescriptions;", "", "FLEX", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", OrionLegalDetailsScreenContent.INDIVIDUAL, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getFLEX", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getINDIVIDUAL", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionJamConflictsResolvedDescriptions {

        @Nullable
        private final TextWithAccessibility FLEX;

        @Nullable
        private final TextWithAccessibility INDIVIDUAL;

        public OrionJamConflictsResolvedDescriptions(@Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2) {
            this.FLEX = textWithAccessibility;
            this.INDIVIDUAL = textWithAccessibility2;
        }

        public static /* synthetic */ OrionJamConflictsResolvedDescriptions copy$default(OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionJamConflictsResolvedDescriptions.FLEX;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionJamConflictsResolvedDescriptions.INDIVIDUAL;
            }
            return orionJamConflictsResolvedDescriptions.copy(textWithAccessibility, textWithAccessibility2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getFLEX() {
            return this.FLEX;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getINDIVIDUAL() {
            return this.INDIVIDUAL;
        }

        @NotNull
        public final OrionJamConflictsResolvedDescriptions copy(@Nullable TextWithAccessibility FLEX, @Nullable TextWithAccessibility INDIVIDUAL) {
            return new OrionJamConflictsResolvedDescriptions(FLEX, INDIVIDUAL);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionJamConflictsResolvedDescriptions)) {
                return false;
            }
            OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions = (OrionJamConflictsResolvedDescriptions) other;
            return Intrinsics.areEqual(this.FLEX, orionJamConflictsResolvedDescriptions.FLEX) && Intrinsics.areEqual(this.INDIVIDUAL, orionJamConflictsResolvedDescriptions.INDIVIDUAL);
        }

        @Nullable
        public final TextWithAccessibility getFLEX() {
            return this.FLEX;
        }

        @Nullable
        public final TextWithAccessibility getINDIVIDUAL() {
            return this.INDIVIDUAL;
        }

        public int hashCode() {
            TextWithAccessibility textWithAccessibility = this.FLEX;
            int iHashCode = (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility2 = this.INDIVIDUAL;
            return iHashCode + (textWithAccessibility2 != null ? textWithAccessibility2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionJamConflictsResolvedDescriptions(FLEX=" + this.FLEX + ", INDIVIDUAL=" + this.INDIVIDUAL + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument$OrionJamResolutionTypeDocument;", "", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "PURCHASE_GENIE_PLUS", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionJamResolutionTypeDocument {
        PURCHASE_GENIE_PLUS("PURCHASE_GENIE_PLUS");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        OrionJamResolutionTypeDocument(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<OrionJamResolutionTypeDocument> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    public OrionJamDocument(@Nullable String str, @Nullable String str2, @Nullable Map<String, OrionJamConflictTypeDetailsDocument> map, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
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
        this.conflictsResolvedDescriptionConfig = orionJamConflictsResolvedDescriptions;
        this.conflictsResolvedAssetId = str10;
        this.continueCTA = str11;
        this.continueCTAAccessibility = str12;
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
    public final OrionJamConflictsResolvedDescriptions getConflictsResolvedDescriptionConfig() {
        return this.conflictsResolvedDescriptionConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getConflictsResolvedAssetId() {
        return this.conflictsResolvedAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final Map<String, OrionJamConflictTypeDetailsDocument> component3() {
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
    public final OrionJamDocument copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable Map<String, OrionJamConflictTypeDetailsDocument> conflictTypes, @Nullable String removeButtonCTA, @Nullable String removeButtonCTAAccessibility, @Nullable String removeButtonStyle, @Nullable String conflictsResolvedPageTitle, @Nullable String conflictsResolvedPageTitleAccessibility, @Nullable String conflictsResolvedSectionTitle, @Nullable String conflictsResolvedSectionTitleAccessibility, @Nullable OrionJamConflictsResolvedDescriptions conflictsResolvedDescriptionConfig, @Nullable String conflictsResolvedAssetId, @Nullable String continueCTA, @Nullable String continueCTAAccessibility) {
        return new OrionJamDocument(pageTitle, pageTitleAccessibility, conflictTypes, removeButtonCTA, removeButtonCTAAccessibility, removeButtonStyle, conflictsResolvedPageTitle, conflictsResolvedPageTitleAccessibility, conflictsResolvedSectionTitle, conflictsResolvedSectionTitleAccessibility, conflictsResolvedDescriptionConfig, conflictsResolvedAssetId, continueCTA, continueCTAAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionJamDocument)) {
            return false;
        }
        OrionJamDocument orionJamDocument = (OrionJamDocument) other;
        return Intrinsics.areEqual(this.pageTitle, orionJamDocument.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, orionJamDocument.pageTitleAccessibility) && Intrinsics.areEqual(this.conflictTypes, orionJamDocument.conflictTypes) && Intrinsics.areEqual(this.removeButtonCTA, orionJamDocument.removeButtonCTA) && Intrinsics.areEqual(this.removeButtonCTAAccessibility, orionJamDocument.removeButtonCTAAccessibility) && Intrinsics.areEqual(this.removeButtonStyle, orionJamDocument.removeButtonStyle) && Intrinsics.areEqual(this.conflictsResolvedPageTitle, orionJamDocument.conflictsResolvedPageTitle) && Intrinsics.areEqual(this.conflictsResolvedPageTitleAccessibility, orionJamDocument.conflictsResolvedPageTitleAccessibility) && Intrinsics.areEqual(this.conflictsResolvedSectionTitle, orionJamDocument.conflictsResolvedSectionTitle) && Intrinsics.areEqual(this.conflictsResolvedSectionTitleAccessibility, orionJamDocument.conflictsResolvedSectionTitleAccessibility) && Intrinsics.areEqual(this.conflictsResolvedDescriptionConfig, orionJamDocument.conflictsResolvedDescriptionConfig) && Intrinsics.areEqual(this.conflictsResolvedAssetId, orionJamDocument.conflictsResolvedAssetId) && Intrinsics.areEqual(this.continueCTA, orionJamDocument.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, orionJamDocument.continueCTAAccessibility);
    }

    @Nullable
    public final Map<String, OrionJamConflictTypeDetailsDocument> getConflictTypes() {
        return this.conflictTypes;
    }

    @Nullable
    public final String getConflictsResolvedAssetId() {
        return this.conflictsResolvedAssetId;
    }

    @Nullable
    public final OrionJamConflictsResolvedDescriptions getConflictsResolvedDescriptionConfig() {
        return this.conflictsResolvedDescriptionConfig;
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
        Map<String, OrionJamConflictTypeDetailsDocument> map = this.conflictTypes;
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
        OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions = this.conflictsResolvedDescriptionConfig;
        int iHashCode11 = (iHashCode10 + (orionJamConflictsResolvedDescriptions == null ? 0 : orionJamConflictsResolvedDescriptions.hashCode())) * 31;
        String str10 = this.conflictsResolvedAssetId;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.continueCTA;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.continueCTAAccessibility;
        return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        Map<String, OrionJamConflictTypeDetailsDocument> map = this.conflictTypes;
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
        return "OrionJamDocument(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", conflictTypes=" + this.conflictTypes + ", removeButtonCTA=" + this.removeButtonCTA + ", removeButtonCTAAccessibility=" + this.removeButtonCTAAccessibility + ", removeButtonStyle=" + this.removeButtonStyle + ", conflictsResolvedPageTitle=" + this.conflictsResolvedPageTitle + ", conflictsResolvedPageTitleAccessibility=" + this.conflictsResolvedPageTitleAccessibility + ", conflictsResolvedSectionTitle=" + this.conflictsResolvedSectionTitle + ", conflictsResolvedSectionTitleAccessibility=" + this.conflictsResolvedSectionTitleAccessibility + ", conflictsResolvedDescriptionConfig=" + this.conflictsResolvedDescriptionConfig + ", conflictsResolvedAssetId=" + this.conflictsResolvedAssetId + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ")";
    }
}
