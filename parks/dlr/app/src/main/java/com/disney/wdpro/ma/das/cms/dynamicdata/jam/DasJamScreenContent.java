package com.disney.wdpro.ma.das.cms.dynamicdata.jam;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003&'(BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "conflictTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictTypeDetailsContent;", "removeButtonCTA", "removeButtonStyle", "conflictsResolvedState", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictsResolvedStateContent;", "deadEndCTA", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictsResolvedStateContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getConflictTypes", "()Ljava/util/Map;", "getRemoveButtonCTA", "getRemoveButtonStyle", "()Ljava/lang/String;", "getConflictsResolvedState", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictsResolvedStateContent;", "getDeadEndCTA", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "JamConflictsResolvedStateContent", "JamConflictTypeDetailsContent", "JamConflictResolutionContent", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamScreenContent {

    @NotNull
    private final Map<String, JamConflictTypeDetailsContent> conflictTypes;

    @NotNull
    private final JamConflictsResolvedStateContent conflictsResolvedState;

    @NotNull
    private final TextWithAccessibility deadEndCTA;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final TextWithAccessibility removeButtonCTA;

    @NotNull
    private final String removeButtonStyle;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J,\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictResolutionContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ctaCopy", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "<init>", "(Lkotlin/Unit;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;)V", "getType", "()Lkotlin/Unit;", "Lkotlin/Unit;", "getCtaCopy", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaStyle", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "component1", "component2", "component3", "copy", "(Lkotlin/Unit;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictResolutionContent;", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamConflictResolutionContent {

        @NotNull
        private final TextWithAccessibility ctaCopy;

        @NotNull
        private final MAHyperionButton.Style ctaStyle;

        @NotNull
        private final Unit type;

        public JamConflictResolutionContent(@NotNull Unit unit, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAHyperionButton.Style style) {
            Intrinsics.checkNotNullParameter(unit, "type");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaCopy");
            Intrinsics.checkNotNullParameter(style, "ctaStyle");
            this.type = unit;
            this.ctaCopy = textWithAccessibility;
            this.ctaStyle = style;
        }

        public static /* synthetic */ JamConflictResolutionContent copy$default(JamConflictResolutionContent jamConflictResolutionContent, Unit unit, TextWithAccessibility textWithAccessibility, MAHyperionButton.Style style, int i, Object obj) {
            if ((i & 1) != 0) {
                unit = jamConflictResolutionContent.type;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = jamConflictResolutionContent.ctaCopy;
            }
            if ((i & 4) != 0) {
                style = jamConflictResolutionContent.ctaStyle;
            }
            return jamConflictResolutionContent.copy(unit, textWithAccessibility, style);
        }

        public final void component1() {
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getCtaCopy() {
            return this.ctaCopy;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAHyperionButton.Style getCtaStyle() {
            return this.ctaStyle;
        }

        @NotNull
        public final JamConflictResolutionContent copy(@NotNull Unit type, @NotNull TextWithAccessibility ctaCopy, @NotNull MAHyperionButton.Style ctaStyle) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(ctaCopy, "ctaCopy");
            Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
            return new JamConflictResolutionContent(type, ctaCopy, ctaStyle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamConflictResolutionContent)) {
                return false;
            }
            JamConflictResolutionContent jamConflictResolutionContent = (JamConflictResolutionContent) other;
            return Intrinsics.areEqual(this.type, jamConflictResolutionContent.type) && Intrinsics.areEqual(this.ctaCopy, jamConflictResolutionContent.ctaCopy) && this.ctaStyle == jamConflictResolutionContent.ctaStyle;
        }

        @NotNull
        public final TextWithAccessibility getCtaCopy() {
            return this.ctaCopy;
        }

        @NotNull
        public final MAHyperionButton.Style getCtaStyle() {
            return this.ctaStyle;
        }

        @NotNull
        public final Unit getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.type.hashCode() * 31) + this.ctaCopy.hashCode()) * 31) + this.ctaStyle.hashCode();
        }

        @NotNull
        public String toString() {
            return "JamConflictResolutionContent(type=" + this.type + ", ctaCopy=" + this.ctaCopy + ", ctaStyle=" + this.ctaStyle + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictTypeDetailsContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "resolutions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictResolutionContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getResolutions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamConflictTypeDetailsContent {

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final List<JamConflictResolutionContent> resolutions;

        @NotNull
        private final TextWithAccessibility title;

        public JamConflictTypeDetailsContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<JamConflictResolutionContent> list) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
            Intrinsics.checkNotNullParameter(list, "resolutions");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.resolutions = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JamConflictTypeDetailsContent copy$default(JamConflictTypeDetailsContent jamConflictTypeDetailsContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = jamConflictTypeDetailsContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = jamConflictTypeDetailsContent.description;
            }
            if ((i & 4) != 0) {
                list = jamConflictTypeDetailsContent.resolutions;
            }
            return jamConflictTypeDetailsContent.copy(textWithAccessibility, textWithAccessibility2, list);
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
        public final List<JamConflictResolutionContent> component3() {
            return this.resolutions;
        }

        @NotNull
        public final JamConflictTypeDetailsContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull List<JamConflictResolutionContent> resolutions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(resolutions, "resolutions");
            return new JamConflictTypeDetailsContent(title, description, resolutions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamConflictTypeDetailsContent)) {
                return false;
            }
            JamConflictTypeDetailsContent jamConflictTypeDetailsContent = (JamConflictTypeDetailsContent) other;
            return Intrinsics.areEqual(this.title, jamConflictTypeDetailsContent.title) && Intrinsics.areEqual(this.description, jamConflictTypeDetailsContent.description) && Intrinsics.areEqual(this.resolutions, jamConflictTypeDetailsContent.resolutions);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final List<JamConflictResolutionContent> getResolutions() {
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
            return "JamConflictTypeDetailsContent(title=" + this.title + ", description=" + this.description + ", resolutions=" + this.resolutions + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictsResolvedStateContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "sectionTitle", "guestSetIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "continueCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSectionTitle", "getGuestSetIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getContinueCta", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamConflictsResolvedStateContent {

        @NotNull
        private final TextWithAccessibility continueCta;

        @NotNull
        private final MAAssetType guestSetIcon;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @NotNull
        private final TextWithAccessibility sectionTitle;

        public JamConflictsResolvedStateContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "sectionTitle");
            Intrinsics.checkNotNullParameter(mAAssetType, "guestSetIcon");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "continueCta");
            this.screenTitle = textWithAccessibility;
            this.sectionTitle = textWithAccessibility2;
            this.guestSetIcon = mAAssetType;
            this.continueCta = textWithAccessibility3;
        }

        public static /* synthetic */ JamConflictsResolvedStateContent copy$default(JamConflictsResolvedStateContent jamConflictsResolvedStateContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = jamConflictsResolvedStateContent.screenTitle;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = jamConflictsResolvedStateContent.sectionTitle;
            }
            if ((i & 4) != 0) {
                mAAssetType = jamConflictsResolvedStateContent.guestSetIcon;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = jamConflictsResolvedStateContent.continueCta;
            }
            return jamConflictsResolvedStateContent.copy(textWithAccessibility, textWithAccessibility2, mAAssetType, textWithAccessibility3);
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
        public final MAAssetType getGuestSetIcon() {
            return this.guestSetIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getContinueCta() {
            return this.continueCta;
        }

        @NotNull
        public final JamConflictsResolvedStateContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility sectionTitle, @NotNull MAAssetType guestSetIcon, @NotNull TextWithAccessibility continueCta) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(guestSetIcon, "guestSetIcon");
            Intrinsics.checkNotNullParameter(continueCta, "continueCta");
            return new JamConflictsResolvedStateContent(screenTitle, sectionTitle, guestSetIcon, continueCta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JamConflictsResolvedStateContent)) {
                return false;
            }
            JamConflictsResolvedStateContent jamConflictsResolvedStateContent = (JamConflictsResolvedStateContent) other;
            return Intrinsics.areEqual(this.screenTitle, jamConflictsResolvedStateContent.screenTitle) && Intrinsics.areEqual(this.sectionTitle, jamConflictsResolvedStateContent.sectionTitle) && Intrinsics.areEqual(this.guestSetIcon, jamConflictsResolvedStateContent.guestSetIcon) && Intrinsics.areEqual(this.continueCta, jamConflictsResolvedStateContent.continueCta);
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
        public final TextWithAccessibility getSectionTitle() {
            return this.sectionTitle;
        }

        public int hashCode() {
            return (((((this.screenTitle.hashCode() * 31) + this.sectionTitle.hashCode()) * 31) + this.guestSetIcon.hashCode()) * 31) + this.continueCta.hashCode();
        }

        @NotNull
        public String toString() {
            return "JamConflictsResolvedStateContent(screenTitle=" + this.screenTitle + ", sectionTitle=" + this.sectionTitle + ", guestSetIcon=" + this.guestSetIcon + ", continueCta=" + this.continueCta + ")";
        }
    }

    public DasJamScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, JamConflictTypeDetailsContent> map, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull JamConflictsResolvedStateContent jamConflictsResolvedStateContent, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(map, "conflictTypes");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "removeButtonCTA");
        Intrinsics.checkNotNullParameter(str, "removeButtonStyle");
        Intrinsics.checkNotNullParameter(jamConflictsResolvedStateContent, "conflictsResolvedState");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "deadEndCTA");
        this.pageTitle = textWithAccessibility;
        this.conflictTypes = map;
        this.removeButtonCTA = textWithAccessibility2;
        this.removeButtonStyle = str;
        this.conflictsResolvedState = jamConflictsResolvedStateContent;
        this.deadEndCTA = textWithAccessibility3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasJamScreenContent copy$default(DasJamScreenContent dasJamScreenContent, TextWithAccessibility textWithAccessibility, Map map, TextWithAccessibility textWithAccessibility2, String str, JamConflictsResolvedStateContent jamConflictsResolvedStateContent, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = dasJamScreenContent.pageTitle;
        }
        if ((i & 2) != 0) {
            map = dasJamScreenContent.conflictTypes;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = dasJamScreenContent.removeButtonCTA;
        }
        if ((i & 8) != 0) {
            str = dasJamScreenContent.removeButtonStyle;
        }
        if ((i & 16) != 0) {
            jamConflictsResolvedStateContent = dasJamScreenContent.conflictsResolvedState;
        }
        if ((i & 32) != 0) {
            textWithAccessibility3 = dasJamScreenContent.deadEndCTA;
        }
        JamConflictsResolvedStateContent jamConflictsResolvedStateContent2 = jamConflictsResolvedStateContent;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        return dasJamScreenContent.copy(textWithAccessibility, map, textWithAccessibility2, str, jamConflictsResolvedStateContent2, textWithAccessibility4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final Map<String, JamConflictTypeDetailsContent> component2() {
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
    public final JamConflictsResolvedStateContent getConflictsResolvedState() {
        return this.conflictsResolvedState;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getDeadEndCTA() {
        return this.deadEndCTA;
    }

    @NotNull
    public final DasJamScreenContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull Map<String, JamConflictTypeDetailsContent> conflictTypes, @NotNull TextWithAccessibility removeButtonCTA, @NotNull String removeButtonStyle, @NotNull JamConflictsResolvedStateContent conflictsResolvedState, @NotNull TextWithAccessibility deadEndCTA) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(conflictTypes, "conflictTypes");
        Intrinsics.checkNotNullParameter(removeButtonCTA, "removeButtonCTA");
        Intrinsics.checkNotNullParameter(removeButtonStyle, "removeButtonStyle");
        Intrinsics.checkNotNullParameter(conflictsResolvedState, "conflictsResolvedState");
        Intrinsics.checkNotNullParameter(deadEndCTA, "deadEndCTA");
        return new DasJamScreenContent(pageTitle, conflictTypes, removeButtonCTA, removeButtonStyle, conflictsResolvedState, deadEndCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasJamScreenContent)) {
            return false;
        }
        DasJamScreenContent dasJamScreenContent = (DasJamScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, dasJamScreenContent.pageTitle) && Intrinsics.areEqual(this.conflictTypes, dasJamScreenContent.conflictTypes) && Intrinsics.areEqual(this.removeButtonCTA, dasJamScreenContent.removeButtonCTA) && Intrinsics.areEqual(this.removeButtonStyle, dasJamScreenContent.removeButtonStyle) && Intrinsics.areEqual(this.conflictsResolvedState, dasJamScreenContent.conflictsResolvedState) && Intrinsics.areEqual(this.deadEndCTA, dasJamScreenContent.deadEndCTA);
    }

    @NotNull
    public final Map<String, JamConflictTypeDetailsContent> getConflictTypes() {
        return this.conflictTypes;
    }

    @NotNull
    public final JamConflictsResolvedStateContent getConflictsResolvedState() {
        return this.conflictsResolvedState;
    }

    @NotNull
    public final TextWithAccessibility getDeadEndCTA() {
        return this.deadEndCTA;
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
        return (((((((((this.pageTitle.hashCode() * 31) + this.conflictTypes.hashCode()) * 31) + this.removeButtonCTA.hashCode()) * 31) + this.removeButtonStyle.hashCode()) * 31) + this.conflictsResolvedState.hashCode()) * 31) + this.deadEndCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasJamScreenContent(pageTitle=" + this.pageTitle + ", conflictTypes=" + this.conflictTypes + ", removeButtonCTA=" + this.removeButtonCTA + ", removeButtonStyle=" + this.removeButtonStyle + ", conflictsResolvedState=" + this.conflictsResolvedState + ", deadEndCTA=" + this.deadEndCTA + ")";
    }
}
