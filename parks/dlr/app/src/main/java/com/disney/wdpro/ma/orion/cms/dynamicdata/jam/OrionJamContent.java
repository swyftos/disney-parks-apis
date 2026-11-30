package com.disney.wdpro.ma.orion.cms.dynamicdata.jam;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005#$%&'B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;", "", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "conflictTypes", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictTypeDetailsContent;", "removeButtonCTA", "removeButtonStyle", "conflictsResolvedState", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedStateContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedStateContent;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getConflictTypes", "()Ljava/util/Map;", "getRemoveButtonCTA", "getRemoveButtonStyle", "()Ljava/lang/String;", "getConflictsResolvedState", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedStateContent;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionJamConflictsResolvedStateContent", "OrionJamConflictTypeDetailsContent", "OrionJamConflictResolutionContent", "OrionJamConflictsResolvedDescriptions", "OrionJamConflictResolutionTypeContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionJamContent {

    @NotNull
    private final Map<String, OrionJamConflictTypeDetailsContent> conflictTypes;

    @NotNull
    private final OrionJamConflictsResolvedStateContent conflictsResolvedState;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final TextWithAccessibility removeButtonCTA;

    @NotNull
    private final String removeButtonStyle;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictResolutionContent;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictResolutionTypeContent;", "ctaCopy", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaStyle", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictResolutionTypeContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictResolutionTypeContent;", "getCtaCopy", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaStyle", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionJamConflictResolutionContent {

        @NotNull
        private final TextWithAccessibility ctaCopy;

        @NotNull
        private final String ctaStyle;

        @NotNull
        private final OrionJamConflictResolutionTypeContent type;

        public OrionJamConflictResolutionContent(@NotNull OrionJamConflictResolutionTypeContent orionJamConflictResolutionTypeContent, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(orionJamConflictResolutionTypeContent, AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaCopy");
            Intrinsics.checkNotNullParameter(str, "ctaStyle");
            this.type = orionJamConflictResolutionTypeContent;
            this.ctaCopy = textWithAccessibility;
            this.ctaStyle = str;
        }

        public static /* synthetic */ OrionJamConflictResolutionContent copy$default(OrionJamConflictResolutionContent orionJamConflictResolutionContent, OrionJamConflictResolutionTypeContent orionJamConflictResolutionTypeContent, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                orionJamConflictResolutionTypeContent = orionJamConflictResolutionContent.type;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionJamConflictResolutionContent.ctaCopy;
            }
            if ((i & 4) != 0) {
                str = orionJamConflictResolutionContent.ctaStyle;
            }
            return orionJamConflictResolutionContent.copy(orionJamConflictResolutionTypeContent, textWithAccessibility, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionJamConflictResolutionTypeContent getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getCtaCopy() {
            return this.ctaCopy;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCtaStyle() {
            return this.ctaStyle;
        }

        @NotNull
        public final OrionJamConflictResolutionContent copy(@NotNull OrionJamConflictResolutionTypeContent type, @NotNull TextWithAccessibility ctaCopy, @NotNull String ctaStyle) {
            Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(ctaCopy, "ctaCopy");
            Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
            return new OrionJamConflictResolutionContent(type, ctaCopy, ctaStyle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionJamConflictResolutionContent)) {
                return false;
            }
            OrionJamConflictResolutionContent orionJamConflictResolutionContent = (OrionJamConflictResolutionContent) other;
            return this.type == orionJamConflictResolutionContent.type && Intrinsics.areEqual(this.ctaCopy, orionJamConflictResolutionContent.ctaCopy) && Intrinsics.areEqual(this.ctaStyle, orionJamConflictResolutionContent.ctaStyle);
        }

        @NotNull
        public final TextWithAccessibility getCtaCopy() {
            return this.ctaCopy;
        }

        @NotNull
        public final String getCtaStyle() {
            return this.ctaStyle;
        }

        @NotNull
        public final OrionJamConflictResolutionTypeContent getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.type.hashCode() * 31) + this.ctaCopy.hashCode()) * 31) + this.ctaStyle.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionJamConflictResolutionContent(type=" + this.type + ", ctaCopy=" + this.ctaCopy + ", ctaStyle=" + this.ctaStyle + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictResolutionTypeContent;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "PURCHASE_GENIE_PLUS", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionJamConflictResolutionTypeContent {
        PURCHASE_GENIE_PLUS("PURCHASE_GENIE_PLUS");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        OrionJamConflictResolutionTypeContent(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<OrionJamConflictResolutionTypeContent> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictTypeDetailsContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "resolutions", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictResolutionContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getResolutions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionJamConflictTypeDetailsContent {

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final List<OrionJamConflictResolutionContent> resolutions;

        @NotNull
        private final TextWithAccessibility title;

        public OrionJamConflictTypeDetailsContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<OrionJamConflictResolutionContent> list) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(list, "resolutions");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.resolutions = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionJamConflictTypeDetailsContent copy$default(OrionJamConflictTypeDetailsContent orionJamConflictTypeDetailsContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionJamConflictTypeDetailsContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionJamConflictTypeDetailsContent.description;
            }
            if ((i & 4) != 0) {
                list = orionJamConflictTypeDetailsContent.resolutions;
            }
            return orionJamConflictTypeDetailsContent.copy(textWithAccessibility, textWithAccessibility2, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final List<OrionJamConflictResolutionContent> component3() {
            return this.resolutions;
        }

        @NotNull
        public final OrionJamConflictTypeDetailsContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull List<OrionJamConflictResolutionContent> resolutions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(resolutions, "resolutions");
            return new OrionJamConflictTypeDetailsContent(title, description, resolutions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionJamConflictTypeDetailsContent)) {
                return false;
            }
            OrionJamConflictTypeDetailsContent orionJamConflictTypeDetailsContent = (OrionJamConflictTypeDetailsContent) other;
            return Intrinsics.areEqual(this.title, orionJamConflictTypeDetailsContent.title) && Intrinsics.areEqual(this.description, orionJamConflictTypeDetailsContent.description) && Intrinsics.areEqual(this.resolutions, orionJamConflictTypeDetailsContent.resolutions);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final List<OrionJamConflictResolutionContent> getResolutions() {
            return this.resolutions;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.resolutions.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionJamConflictTypeDetailsContent(title=" + this.title + ", description=" + this.description + ", resolutions=" + this.resolutions + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedDescriptions;", "", "flexDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "individualDescription", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getFlexDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getIndividualDescription", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionJamConflictsResolvedDescriptions {

        @NotNull
        private final TextWithAccessibility flexDescription;

        @NotNull
        private final TextWithAccessibility individualDescription;

        public OrionJamConflictsResolvedDescriptions(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "flexDescription");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "individualDescription");
            this.flexDescription = textWithAccessibility;
            this.individualDescription = textWithAccessibility2;
        }

        public static /* synthetic */ OrionJamConflictsResolvedDescriptions copy$default(OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionJamConflictsResolvedDescriptions.flexDescription;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionJamConflictsResolvedDescriptions.individualDescription;
            }
            return orionJamConflictsResolvedDescriptions.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getFlexDescription() {
            return this.flexDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getIndividualDescription() {
            return this.individualDescription;
        }

        @NotNull
        public final OrionJamConflictsResolvedDescriptions copy(@NotNull TextWithAccessibility flexDescription, @NotNull TextWithAccessibility individualDescription) {
            Intrinsics.checkNotNullParameter(flexDescription, "flexDescription");
            Intrinsics.checkNotNullParameter(individualDescription, "individualDescription");
            return new OrionJamConflictsResolvedDescriptions(flexDescription, individualDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionJamConflictsResolvedDescriptions)) {
                return false;
            }
            OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions = (OrionJamConflictsResolvedDescriptions) other;
            return Intrinsics.areEqual(this.flexDescription, orionJamConflictsResolvedDescriptions.flexDescription) && Intrinsics.areEqual(this.individualDescription, orionJamConflictsResolvedDescriptions.individualDescription);
        }

        @NotNull
        public final TextWithAccessibility getFlexDescription() {
            return this.flexDescription;
        }

        @NotNull
        public final TextWithAccessibility getIndividualDescription() {
            return this.individualDescription;
        }

        public int hashCode() {
            return (this.flexDescription.hashCode() * 31) + this.individualDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionJamConflictsResolvedDescriptions(flexDescription=" + this.flexDescription + ", individualDescription=" + this.individualDescription + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedStateContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "sectionTitle", "sectionDescription", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedDescriptions;", "guestSetIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "continueCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedDescriptions;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSectionTitle", "getSectionDescription", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent$OrionJamConflictsResolvedDescriptions;", "getGuestSetIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getContinueCta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionJamConflictsResolvedStateContent {

        @NotNull
        private final TextWithAccessibility continueCta;

        @NotNull
        private final MAAssetType guestSetIcon;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @NotNull
        private final OrionJamConflictsResolvedDescriptions sectionDescription;

        @NotNull
        private final TextWithAccessibility sectionTitle;

        public OrionJamConflictsResolvedStateContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "sectionTitle");
            Intrinsics.checkNotNullParameter(orionJamConflictsResolvedDescriptions, "sectionDescription");
            Intrinsics.checkNotNullParameter(mAAssetType, "guestSetIcon");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "continueCta");
            this.screenTitle = textWithAccessibility;
            this.sectionTitle = textWithAccessibility2;
            this.sectionDescription = orionJamConflictsResolvedDescriptions;
            this.guestSetIcon = mAAssetType;
            this.continueCta = textWithAccessibility3;
        }

        public static /* synthetic */ OrionJamConflictsResolvedStateContent copy$default(OrionJamConflictsResolvedStateContent orionJamConflictsResolvedStateContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionJamConflictsResolvedStateContent.screenTitle;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionJamConflictsResolvedStateContent.sectionTitle;
            }
            if ((i & 4) != 0) {
                orionJamConflictsResolvedDescriptions = orionJamConflictsResolvedStateContent.sectionDescription;
            }
            if ((i & 8) != 0) {
                mAAssetType = orionJamConflictsResolvedStateContent.guestSetIcon;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = orionJamConflictsResolvedStateContent.continueCta;
            }
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            OrionJamConflictsResolvedDescriptions orionJamConflictsResolvedDescriptions2 = orionJamConflictsResolvedDescriptions;
            return orionJamConflictsResolvedStateContent.copy(textWithAccessibility, textWithAccessibility2, orionJamConflictsResolvedDescriptions2, mAAssetType, textWithAccessibility4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSectionTitle() {
            return this.sectionTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionJamConflictsResolvedDescriptions getSectionDescription() {
            return this.sectionDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getGuestSetIcon() {
            return this.guestSetIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getContinueCta() {
            return this.continueCta;
        }

        @NotNull
        public final OrionJamConflictsResolvedStateContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility sectionTitle, @NotNull OrionJamConflictsResolvedDescriptions sectionDescription, @NotNull MAAssetType guestSetIcon, @NotNull TextWithAccessibility continueCta) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(sectionDescription, "sectionDescription");
            Intrinsics.checkNotNullParameter(guestSetIcon, "guestSetIcon");
            Intrinsics.checkNotNullParameter(continueCta, "continueCta");
            return new OrionJamConflictsResolvedStateContent(screenTitle, sectionTitle, sectionDescription, guestSetIcon, continueCta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionJamConflictsResolvedStateContent)) {
                return false;
            }
            OrionJamConflictsResolvedStateContent orionJamConflictsResolvedStateContent = (OrionJamConflictsResolvedStateContent) other;
            return Intrinsics.areEqual(this.screenTitle, orionJamConflictsResolvedStateContent.screenTitle) && Intrinsics.areEqual(this.sectionTitle, orionJamConflictsResolvedStateContent.sectionTitle) && Intrinsics.areEqual(this.sectionDescription, orionJamConflictsResolvedStateContent.sectionDescription) && Intrinsics.areEqual(this.guestSetIcon, orionJamConflictsResolvedStateContent.guestSetIcon) && Intrinsics.areEqual(this.continueCta, orionJamConflictsResolvedStateContent.continueCta);
        }

        @NotNull
        public final TextWithAccessibility getContinueCta() {
            return this.continueCta;
        }

        @NotNull
        public final MAAssetType getGuestSetIcon() {
            return this.guestSetIcon;
        }

        @NotNull
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final OrionJamConflictsResolvedDescriptions getSectionDescription() {
            return this.sectionDescription;
        }

        @NotNull
        public final TextWithAccessibility getSectionTitle() {
            return this.sectionTitle;
        }

        public int hashCode() {
            return (((((((this.screenTitle.hashCode() * 31) + this.sectionTitle.hashCode()) * 31) + this.sectionDescription.hashCode()) * 31) + this.guestSetIcon.hashCode()) * 31) + this.continueCta.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionJamConflictsResolvedStateContent(screenTitle=" + this.screenTitle + ", sectionTitle=" + this.sectionTitle + ", sectionDescription=" + this.sectionDescription + ", guestSetIcon=" + this.guestSetIcon + ", continueCta=" + this.continueCta + ")";
        }
    }

    public OrionJamContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, OrionJamConflictTypeDetailsContent> map, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull OrionJamConflictsResolvedStateContent orionJamConflictsResolvedStateContent) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(map, "conflictTypes");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "removeButtonCTA");
        Intrinsics.checkNotNullParameter(str, "removeButtonStyle");
        Intrinsics.checkNotNullParameter(orionJamConflictsResolvedStateContent, "conflictsResolvedState");
        this.pageTitle = textWithAccessibility;
        this.conflictTypes = map;
        this.removeButtonCTA = textWithAccessibility2;
        this.removeButtonStyle = str;
        this.conflictsResolvedState = orionJamConflictsResolvedStateContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionJamContent copy$default(OrionJamContent orionJamContent, TextWithAccessibility textWithAccessibility, Map map, TextWithAccessibility textWithAccessibility2, String str, OrionJamConflictsResolvedStateContent orionJamConflictsResolvedStateContent, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionJamContent.pageTitle;
        }
        if ((i & 2) != 0) {
            map = orionJamContent.conflictTypes;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = orionJamContent.removeButtonCTA;
        }
        if ((i & 8) != 0) {
            str = orionJamContent.removeButtonStyle;
        }
        if ((i & 16) != 0) {
            orionJamConflictsResolvedStateContent = orionJamContent.conflictsResolvedState;
        }
        OrionJamConflictsResolvedStateContent orionJamConflictsResolvedStateContent2 = orionJamConflictsResolvedStateContent;
        TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
        return orionJamContent.copy(textWithAccessibility, map, textWithAccessibility3, str, orionJamConflictsResolvedStateContent2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final Map<String, OrionJamConflictTypeDetailsContent> component2() {
        return this.conflictTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getRemoveButtonCTA() {
        return this.removeButtonCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemoveButtonStyle() {
        return this.removeButtonStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionJamConflictsResolvedStateContent getConflictsResolvedState() {
        return this.conflictsResolvedState;
    }

    @NotNull
    public final OrionJamContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull Map<String, OrionJamConflictTypeDetailsContent> conflictTypes, @NotNull TextWithAccessibility removeButtonCTA, @NotNull String removeButtonStyle, @NotNull OrionJamConflictsResolvedStateContent conflictsResolvedState) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(conflictTypes, "conflictTypes");
        Intrinsics.checkNotNullParameter(removeButtonCTA, "removeButtonCTA");
        Intrinsics.checkNotNullParameter(removeButtonStyle, "removeButtonStyle");
        Intrinsics.checkNotNullParameter(conflictsResolvedState, "conflictsResolvedState");
        return new OrionJamContent(pageTitle, conflictTypes, removeButtonCTA, removeButtonStyle, conflictsResolvedState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionJamContent)) {
            return false;
        }
        OrionJamContent orionJamContent = (OrionJamContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionJamContent.pageTitle) && Intrinsics.areEqual(this.conflictTypes, orionJamContent.conflictTypes) && Intrinsics.areEqual(this.removeButtonCTA, orionJamContent.removeButtonCTA) && Intrinsics.areEqual(this.removeButtonStyle, orionJamContent.removeButtonStyle) && Intrinsics.areEqual(this.conflictsResolvedState, orionJamContent.conflictsResolvedState);
    }

    @NotNull
    public final Map<String, OrionJamConflictTypeDetailsContent> getConflictTypes() {
        return this.conflictTypes;
    }

    @NotNull
    public final OrionJamConflictsResolvedStateContent getConflictsResolvedState() {
        return this.conflictsResolvedState;
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final TextWithAccessibility getRemoveButtonCTA() {
        return this.removeButtonCTA;
    }

    @NotNull
    public final String getRemoveButtonStyle() {
        return this.removeButtonStyle;
    }

    public int hashCode() {
        return (((((((this.pageTitle.hashCode() * 31) + this.conflictTypes.hashCode()) * 31) + this.removeButtonCTA.hashCode()) * 31) + this.removeButtonStyle.hashCode()) * 31) + this.conflictsResolvedState.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionJamContent(pageTitle=" + this.pageTitle + ", conflictTypes=" + this.conflictTypes + ", removeButtonCTA=" + this.removeButtonCTA + ", removeButtonStyle=" + this.removeButtonStyle + ", conflictsResolvedState=" + this.conflictsResolvedState + ")";
    }
}
