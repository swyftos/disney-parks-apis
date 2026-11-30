package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\tB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "subTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class y0 {
    public static final int $stable = 8;

    @Nullable
    private final HawkeyeMediaDetailsRowSubtitle subTitle;

    @NotNull
    private final TextWithAccessibility title;

    public /* synthetic */ y0(TextWithAccessibility textWithAccessibility, HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, hawkeyeMediaDetailsRowSubtitle);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public HawkeyeMediaDetailsRowSubtitle getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public TextWithAccessibility getTitle() {
        return this.title;
    }

    private y0(TextWithAccessibility textWithAccessibility, HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle) {
        this.title = textWithAccessibility;
        this.subTitle = hawkeyeMediaDetailsRowSubtitle;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0$a, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b \u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b!\u0010\u001c¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", "cta", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "subTitle", "secondaryCta", "valuePropText", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", "c", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "d", "e", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SectionWithCta extends y0 {
        public static final int $stable = 8;

        @NotNull
        private final HawkeyeMediaDetailsSectionRowCtaConfiguration cta;

        @Nullable
        private final HawkeyeMediaDetailsSectionRowCtaConfiguration secondaryCta;

        @Nullable
        private final HawkeyeMediaDetailsRowSubtitle subTitle;

        @NotNull
        private final TextWithAccessibility title;

        @Nullable
        private final TextWithAccessibility valuePropText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionWithCta(@NotNull HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration, @NotNull TextWithAccessibility textWithAccessibility, @Nullable HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle, @Nullable HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration2, @Nullable TextWithAccessibility textWithAccessibility2) {
            super(textWithAccessibility, hawkeyeMediaDetailsRowSubtitle, null);
            Intrinsics.checkNotNullParameter(hawkeyeMediaDetailsSectionRowCtaConfiguration, "cta");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.cta = hawkeyeMediaDetailsSectionRowCtaConfiguration;
            this.title = textWithAccessibility;
            this.subTitle = hawkeyeMediaDetailsRowSubtitle;
            this.secondaryCta = hawkeyeMediaDetailsSectionRowCtaConfiguration2;
            this.valuePropText = textWithAccessibility2;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMediaDetailsRowSubtitle getSubTitle() {
            return this.subTitle;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeMediaDetailsSectionRowCtaConfiguration getCta() {
            return this.cta;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeMediaDetailsSectionRowCtaConfiguration getSecondaryCta() {
            return this.secondaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getValuePropText() {
            return this.valuePropText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionWithCta)) {
                return false;
            }
            SectionWithCta sectionWithCta = (SectionWithCta) other;
            return Intrinsics.areEqual(this.cta, sectionWithCta.cta) && Intrinsics.areEqual(this.title, sectionWithCta.title) && Intrinsics.areEqual(this.subTitle, sectionWithCta.subTitle) && Intrinsics.areEqual(this.secondaryCta, sectionWithCta.secondaryCta) && Intrinsics.areEqual(this.valuePropText, sectionWithCta.valuePropText);
        }

        public int hashCode() {
            int iHashCode = ((this.cta.hashCode() * 31) + this.title.hashCode()) * 31;
            HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle = this.subTitle;
            int iHashCode2 = (iHashCode + (hawkeyeMediaDetailsRowSubtitle == null ? 0 : hawkeyeMediaDetailsRowSubtitle.hashCode())) * 31;
            HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration = this.secondaryCta;
            int iHashCode3 = (iHashCode2 + (hawkeyeMediaDetailsSectionRowCtaConfiguration == null ? 0 : hawkeyeMediaDetailsSectionRowCtaConfiguration.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility = this.valuePropText;
            return iHashCode3 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SectionWithCta(cta=" + this.cta + ", title=" + this.title + ", subTitle=" + this.subTitle + ", secondaryCta=" + this.secondaryCta + ", valuePropText=" + this.valuePropText + ")";
        }

        public /* synthetic */ SectionWithCta(HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration, TextWithAccessibility textWithAccessibility, HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle, HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration2, TextWithAccessibility textWithAccessibility2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(hawkeyeMediaDetailsSectionRowCtaConfiguration, textWithAccessibility, (i & 4) != 0 ? null : hawkeyeMediaDetailsRowSubtitle, (i & 8) != 0 ? null : hawkeyeMediaDetailsSectionRowCtaConfiguration2, (i & 16) != 0 ? null : textWithAccessibility2);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0$b, reason: from toString */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b$\u0010\u001a¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/z0;", SelfEncodeViewModel.ENCODE_STATUS, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "subTitle", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", "secondaryCta", "secondaryStatus", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/z0;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/z0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/z0;", "e", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/z0;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", "c", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SectionWithStatus extends y0 {
        public static final int $stable = 8;

        @Nullable
        private final HawkeyeMediaDetailsSectionRowCtaConfiguration secondaryCta;

        @Nullable
        private final HawkeyeMediaDetailsStatusModel secondaryStatus;

        @NotNull
        private final HawkeyeMediaDetailsStatusModel status;

        @Nullable
        private final HawkeyeMediaDetailsRowSubtitle subTitle;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionWithStatus(@NotNull HawkeyeMediaDetailsStatusModel hawkeyeMediaDetailsStatusModel, @NotNull TextWithAccessibility textWithAccessibility, @Nullable HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle, @Nullable HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration, @Nullable HawkeyeMediaDetailsStatusModel hawkeyeMediaDetailsStatusModel2) {
            super(textWithAccessibility, hawkeyeMediaDetailsRowSubtitle, null);
            Intrinsics.checkNotNullParameter(hawkeyeMediaDetailsStatusModel, SelfEncodeViewModel.ENCODE_STATUS);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.status = hawkeyeMediaDetailsStatusModel;
            this.title = textWithAccessibility;
            this.subTitle = hawkeyeMediaDetailsRowSubtitle;
            this.secondaryCta = hawkeyeMediaDetailsSectionRowCtaConfiguration;
            this.secondaryStatus = hawkeyeMediaDetailsStatusModel2;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeMediaDetailsRowSubtitle getSubTitle() {
            return this.subTitle;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeMediaDetailsSectionRowCtaConfiguration getSecondaryCta() {
            return this.secondaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final HawkeyeMediaDetailsStatusModel getSecondaryStatus() {
            return this.secondaryStatus;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeMediaDetailsStatusModel getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionWithStatus)) {
                return false;
            }
            SectionWithStatus sectionWithStatus = (SectionWithStatus) other;
            return Intrinsics.areEqual(this.status, sectionWithStatus.status) && Intrinsics.areEqual(this.title, sectionWithStatus.title) && Intrinsics.areEqual(this.subTitle, sectionWithStatus.subTitle) && Intrinsics.areEqual(this.secondaryCta, sectionWithStatus.secondaryCta) && Intrinsics.areEqual(this.secondaryStatus, sectionWithStatus.secondaryStatus);
        }

        public int hashCode() {
            int iHashCode = ((this.status.hashCode() * 31) + this.title.hashCode()) * 31;
            HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle = this.subTitle;
            int iHashCode2 = (iHashCode + (hawkeyeMediaDetailsRowSubtitle == null ? 0 : hawkeyeMediaDetailsRowSubtitle.hashCode())) * 31;
            HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration = this.secondaryCta;
            int iHashCode3 = (iHashCode2 + (hawkeyeMediaDetailsSectionRowCtaConfiguration == null ? 0 : hawkeyeMediaDetailsSectionRowCtaConfiguration.hashCode())) * 31;
            HawkeyeMediaDetailsStatusModel hawkeyeMediaDetailsStatusModel = this.secondaryStatus;
            return iHashCode3 + (hawkeyeMediaDetailsStatusModel != null ? hawkeyeMediaDetailsStatusModel.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SectionWithStatus(status=" + this.status + ", title=" + this.title + ", subTitle=" + this.subTitle + ", secondaryCta=" + this.secondaryCta + ", secondaryStatus=" + this.secondaryStatus + ")";
        }

        public /* synthetic */ SectionWithStatus(HawkeyeMediaDetailsStatusModel hawkeyeMediaDetailsStatusModel, TextWithAccessibility textWithAccessibility, HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle, HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration, HawkeyeMediaDetailsStatusModel hawkeyeMediaDetailsStatusModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(hawkeyeMediaDetailsStatusModel, textWithAccessibility, (i & 4) != 0 ? null : hawkeyeMediaDetailsRowSubtitle, (i & 8) != 0 ? null : hawkeyeMediaDetailsSectionRowCtaConfiguration, (i & 16) != 0 ? null : hawkeyeMediaDetailsStatusModel2);
        }
    }
}
