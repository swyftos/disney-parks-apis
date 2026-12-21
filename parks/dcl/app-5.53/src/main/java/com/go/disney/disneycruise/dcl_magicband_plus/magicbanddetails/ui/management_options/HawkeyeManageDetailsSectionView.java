package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$color;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.R$style;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HawkeyeManageDetailsSectionView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setUpView", "", "model", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "ManageDetailsSectionUIModel", "ManageDetailsSectionCtaConfiguration", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeManageDetailsSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageDetailsSectionView.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,166:1\n327#2,4:167\n327#2,4:171\n339#2:175\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageDetailsSectionView.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView\n*L\n74#1:167,4\n109#1:171,4\n157#1:175\n*E\n"})
public final class HawkeyeManageDetailsSectionView extends ConstraintLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HawkeyeManageDetailsSectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HawkeyeManageDetailsSectionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HawkeyeManageDetailsSectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.hawkeye_manage_details_section, (ViewGroup) this, true);
    }

    /* JADX INFO: compiled from: HawkeyeManageDetailsSectionView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "SectionWithTitleDescCta", "SectionWithTitleDescWithoutCta", "SectionWithTitleAndStatus", "SectionWithTitleAndCta", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleAndCta;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleAndStatus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleDescCta;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleDescWithoutCta;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static abstract class ManageDetailsSectionUIModel {
        private final TextWithAccessibility title;

        public /* synthetic */ ManageDetailsSectionUIModel(TextWithAccessibility textWithAccessibility, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility);
        }

        public abstract TextWithAccessibility getTitle();

        private ManageDetailsSectionUIModel(TextWithAccessibility textWithAccessibility) {
            this.title = textWithAccessibility;
        }

        /* JADX INFO: compiled from: HawkeyeManageDetailsSectionView.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleDescCta;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subTitle", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;", "ctaConfiguration", "title", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;", "getCtaConfiguration", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;", "getTitle", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class SectionWithTitleDescCta extends ManageDetailsSectionUIModel {
            private final ManageDetailsSectionCtaConfiguration ctaConfiguration;
            private final TextWithAccessibility subTitle;
            private final TextWithAccessibility title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionWithTitleDescCta)) {
                    return false;
                }
                SectionWithTitleDescCta sectionWithTitleDescCta = (SectionWithTitleDescCta) other;
                return Intrinsics.areEqual(this.subTitle, sectionWithTitleDescCta.subTitle) && Intrinsics.areEqual(this.ctaConfiguration, sectionWithTitleDescCta.ctaConfiguration) && Intrinsics.areEqual(this.title, sectionWithTitleDescCta.title);
            }

            public int hashCode() {
                return (((this.subTitle.hashCode() * 31) + this.ctaConfiguration.hashCode()) * 31) + this.title.hashCode();
            }

            public String toString() {
                return "SectionWithTitleDescCta(subTitle=" + this.subTitle + ", ctaConfiguration=" + this.ctaConfiguration + ", title=" + this.title + ")";
            }

            public final TextWithAccessibility getSubTitle() {
                return this.subTitle;
            }

            public final ManageDetailsSectionCtaConfiguration getCtaConfiguration() {
                return this.ctaConfiguration;
            }

            @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SectionWithTitleDescCta(TextWithAccessibility textWithAccessibility, ManageDetailsSectionCtaConfiguration manageDetailsSectionCtaConfiguration, TextWithAccessibility textWithAccessibility2) {
                super(textWithAccessibility2, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "subTitle");
                Intrinsics.checkNotNullParameter(manageDetailsSectionCtaConfiguration, "ctaConfiguration");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "title");
                this.subTitle = textWithAccessibility;
                this.ctaConfiguration = manageDetailsSectionCtaConfiguration;
                this.title = textWithAccessibility2;
            }
        }

        /* JADX INFO: compiled from: HawkeyeManageDetailsSectionView.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleDescWithoutCta;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subTitle", "title", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class SectionWithTitleDescWithoutCta extends ManageDetailsSectionUIModel {
            private final TextWithAccessibility subTitle;
            private final TextWithAccessibility title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionWithTitleDescWithoutCta)) {
                    return false;
                }
                SectionWithTitleDescWithoutCta sectionWithTitleDescWithoutCta = (SectionWithTitleDescWithoutCta) other;
                return Intrinsics.areEqual(this.subTitle, sectionWithTitleDescWithoutCta.subTitle) && Intrinsics.areEqual(this.title, sectionWithTitleDescWithoutCta.title);
            }

            public int hashCode() {
                return (this.subTitle.hashCode() * 31) + this.title.hashCode();
            }

            public String toString() {
                return "SectionWithTitleDescWithoutCta(subTitle=" + this.subTitle + ", title=" + this.title + ")";
            }

            public final TextWithAccessibility getSubTitle() {
                return this.subTitle;
            }

            @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SectionWithTitleDescWithoutCta(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2) {
                super(textWithAccessibility2, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "subTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "title");
                this.subTitle = textWithAccessibility;
                this.title = textWithAccessibility2;
            }
        }

        /* JADX INFO: compiled from: HawkeyeManageDetailsSectionView.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleAndStatus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "statusConfiguration", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subTitle", "<init>", "(Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "getStatusConfiguration", "()Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubTitle", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class SectionWithTitleAndStatus extends ManageDetailsSectionUIModel {
            private final MAIconWithTextCompoundView.Config statusConfiguration;
            private final TextWithAccessibility subTitle;
            private final TextWithAccessibility title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionWithTitleAndStatus)) {
                    return false;
                }
                SectionWithTitleAndStatus sectionWithTitleAndStatus = (SectionWithTitleAndStatus) other;
                return Intrinsics.areEqual(this.statusConfiguration, sectionWithTitleAndStatus.statusConfiguration) && Intrinsics.areEqual(this.title, sectionWithTitleAndStatus.title) && Intrinsics.areEqual(this.subTitle, sectionWithTitleAndStatus.subTitle);
            }

            public int hashCode() {
                int iHashCode = ((this.statusConfiguration.hashCode() * 31) + this.title.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.subTitle;
                return iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode());
            }

            public String toString() {
                return "SectionWithTitleAndStatus(statusConfiguration=" + this.statusConfiguration + ", title=" + this.title + ", subTitle=" + this.subTitle + ")";
            }

            public /* synthetic */ SectionWithTitleAndStatus(MAIconWithTextCompoundView.Config config, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(config, textWithAccessibility, (i & 4) != 0 ? null : textWithAccessibility2);
            }

            public final MAIconWithTextCompoundView.Config getStatusConfiguration() {
                return this.statusConfiguration;
            }

            @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            public final TextWithAccessibility getSubTitle() {
                return this.subTitle;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SectionWithTitleAndStatus(MAIconWithTextCompoundView.Config config, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(config, "statusConfiguration");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                this.statusConfiguration = config;
                this.title = textWithAccessibility;
                this.subTitle = textWithAccessibility2;
            }
        }

        /* JADX INFO: compiled from: HawkeyeManageDetailsSectionView.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel$SectionWithTitleAndCta;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;", "ctaConfiguration", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;", "getCtaConfiguration", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class SectionWithTitleAndCta extends ManageDetailsSectionUIModel {
            private final ManageDetailsSectionCtaConfiguration ctaConfiguration;
            private final TextWithAccessibility title;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionWithTitleAndCta)) {
                    return false;
                }
                SectionWithTitleAndCta sectionWithTitleAndCta = (SectionWithTitleAndCta) other;
                return Intrinsics.areEqual(this.ctaConfiguration, sectionWithTitleAndCta.ctaConfiguration) && Intrinsics.areEqual(this.title, sectionWithTitleAndCta.title);
            }

            public int hashCode() {
                return (this.ctaConfiguration.hashCode() * 31) + this.title.hashCode();
            }

            public String toString() {
                return "SectionWithTitleAndCta(ctaConfiguration=" + this.ctaConfiguration + ", title=" + this.title + ")";
            }

            public final ManageDetailsSectionCtaConfiguration getCtaConfiguration() {
                return this.ctaConfiguration;
            }

            @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel
            public TextWithAccessibility getTitle() {
                return this.title;
            }
        }
    }

    /* JADX INFO: compiled from: HawkeyeManageDetailsSectionView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration;", "", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "configuration", "", "isEnabled", "Lkotlin/Function0;", "", "clickListener", "<init>", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;ZLkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "getConfiguration", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "Z", "()Z", "Lkotlin/jvm/functions/Function0;", "getClickListener", "()Lkotlin/jvm/functions/Function0;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class ManageDetailsSectionCtaConfiguration {
        private final Function0<Unit> clickListener;
        private final MAHyperionButton.Config configuration;
        private final boolean isEnabled;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageDetailsSectionCtaConfiguration)) {
                return false;
            }
            ManageDetailsSectionCtaConfiguration manageDetailsSectionCtaConfiguration = (ManageDetailsSectionCtaConfiguration) other;
            return Intrinsics.areEqual(this.configuration, manageDetailsSectionCtaConfiguration.configuration) && this.isEnabled == manageDetailsSectionCtaConfiguration.isEnabled && Intrinsics.areEqual(this.clickListener, manageDetailsSectionCtaConfiguration.clickListener);
        }

        public int hashCode() {
            return (((this.configuration.hashCode() * 31) + Boolean.hashCode(this.isEnabled)) * 31) + this.clickListener.hashCode();
        }

        public String toString() {
            return "ManageDetailsSectionCtaConfiguration(configuration=" + this.configuration + ", isEnabled=" + this.isEnabled + ", clickListener=" + this.clickListener + ")";
        }

        public ManageDetailsSectionCtaConfiguration(MAHyperionButton.Config config, boolean z, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(config, "configuration");
            Intrinsics.checkNotNullParameter(function0, "clickListener");
            this.configuration = config;
            this.isEnabled = z;
            this.clickListener = function0;
        }

        public final MAHyperionButton.Config getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: isEnabled, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        public /* synthetic */ ManageDetailsSectionCtaConfiguration(MAHyperionButton.Config config, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(config, (i & 2) != 0 ? true : z, (i & 4) != 0 ? new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView$ManageDetailsSectionCtaConfiguration$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            } : function0);
        }

        public final Function0<Unit> getClickListener() {
            return this.clickListener;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setUpView(final ManageDetailsSectionUIModel model) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(model, "model");
        ((TextView) findViewById(R$id.sectionTitle)).setText(model.getTitle().getText());
        if (model instanceof ManageDetailsSectionUIModel.SectionWithTitleDescCta) {
            TextView textView = (TextView) findViewById(R$id.sectionDescription);
            if (textView != null) {
                textView.setVisibility(0);
            }
            MAHyperionButton mAHyperionButtonFindViewById = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById != null) {
                mAHyperionButtonFindViewById.setVisibility(0);
            }
            MAIconWithTextCompoundView mAIconWithTextCompoundViewFindViewById = findViewById(R$id.statusView);
            if (mAIconWithTextCompoundViewFindViewById != null) {
                mAIconWithTextCompoundViewFindViewById.setVisibility(8);
            }
            TextView textView2 = (TextView) findViewById(R$id.sectionDescription);
            if (textView2 != null) {
                textView2.setText(((ManageDetailsSectionUIModel.SectionWithTitleDescCta) model).getSubTitle().getText());
            }
            View viewFindViewById = findViewById(R$id.accessibilityView);
            if (viewFindViewById != null) {
                ManageDetailsSectionUIModel.SectionWithTitleDescCta sectionWithTitleDescCta = (ManageDetailsSectionUIModel.SectionWithTitleDescCta) model;
                viewFindViewById.setContentDescription(sectionWithTitleDescCta.getTitle().getAccessibilityText() + " " + sectionWithTitleDescCta.getSubTitle().getAccessibilityText());
            }
            MAHyperionButton mAHyperionButtonFindViewById2 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById2 != null) {
                ConstraintLayout.LayoutParams layoutParams = mAHyperionButtonFindViewById2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
                layoutParams2.topToBottom = findViewById(R$id.sectionTitle).getId();
                layoutParams2.bottomToBottom = findViewById(R$id.sectionTitle).getId();
                layoutParams2.topToTop = -1;
                mAHyperionButtonFindViewById2.setLayoutParams(layoutParams2);
            }
            MAHyperionButton mAHyperionButtonFindViewById3 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById3 != null) {
                mAHyperionButtonFindViewById3.configure(((ManageDetailsSectionUIModel.SectionWithTitleDescCta) model).getCtaConfiguration().getConfiguration());
            }
            MAHyperionButton mAHyperionButtonFindViewById4 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById4 != null) {
                mAHyperionButtonFindViewById4.setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
            MAHyperionButton mAHyperionButtonFindViewById5 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById5 != null) {
                mAHyperionButtonFindViewById5.setEnabled(((ManageDetailsSectionUIModel.SectionWithTitleDescCta) model).getCtaConfiguration().getIsEnabled());
            }
            MAHyperionButton mAHyperionButtonFindViewById6 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById6 != null) {
                mAHyperionButtonFindViewById6.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HawkeyeManageDetailsSectionView.setUpView$lambda$1(model, view);
                    }
                });
            }
            ManageDetailsSectionUIModel.SectionWithTitleDescCta sectionWithTitleDescCta2 = (ManageDetailsSectionUIModel.SectionWithTitleDescCta) model;
            if (sectionWithTitleDescCta2.getCtaConfiguration().getIsEnabled()) {
                int color = ContextCompat.getColor(getContext(), R$color.magicband_button_color);
                int color2 = ContextCompat.getColor(getContext(), R$color.magicband_button_pressed_color);
                int[][] iArr = {new int[]{-16842919}, new int[]{R.attr.state_pressed}};
                int[] iArr2 = {color, color2};
                MAHyperionButton mAHyperionButtonFindViewById7 = findViewById(R$id.sectionCta);
                if (mAHyperionButtonFindViewById7 != null) {
                    mAHyperionButtonFindViewById7.setButtonStrokeColor(new ColorStateList(iArr, iArr2));
                }
                MAHyperionButton mAHyperionButtonFindViewById8 = findViewById(R$id.sectionCta);
                if (mAHyperionButtonFindViewById8 != null) {
                    mAHyperionButtonFindViewById8.setTextStyle(new MATextStyleConfig(sectionWithTitleDescCta2.getCtaConfiguration().getConfiguration().getTextStyle().getTextWithAccessibility(), Integer.valueOf(R$style.HawkeyeHyperionMagicBandButtons), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null));
                    return;
                }
                return;
            }
            return;
        }
        if (model instanceof ManageDetailsSectionUIModel.SectionWithTitleAndCta) {
            TextView textView3 = (TextView) findViewById(R$id.sectionDescription);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            MAIconWithTextCompoundView mAIconWithTextCompoundViewFindViewById2 = findViewById(R$id.statusView);
            if (mAIconWithTextCompoundViewFindViewById2 != null) {
                mAIconWithTextCompoundViewFindViewById2.setVisibility(8);
            }
            MAHyperionButton mAHyperionButtonFindViewById9 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById9 != null) {
                mAHyperionButtonFindViewById9.setVisibility(0);
            }
            MAHyperionButton mAHyperionButtonFindViewById10 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById10 != null) {
                ConstraintLayout.LayoutParams layoutParams3 = mAHyperionButtonFindViewById10.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams4 = layoutParams3;
                layoutParams4.topToBottom = -1;
                layoutParams4.topToTop = ((TextView) findViewById(R$id.sectionTitle)).getId();
                layoutParams4.bottomToBottom = ((TextView) findViewById(R$id.sectionTitle)).getId();
                mAHyperionButtonFindViewById10.setLayoutParams(layoutParams4);
            }
            View viewFindViewById2 = findViewById(R$id.accessibilityView);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setContentDescription(((ManageDetailsSectionUIModel.SectionWithTitleAndCta) model).getTitle().getAccessibilityText());
            }
            MAHyperionButton mAHyperionButtonFindViewById11 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById11 != null) {
                mAHyperionButtonFindViewById11.configure(((ManageDetailsSectionUIModel.SectionWithTitleAndCta) model).getCtaConfiguration().getConfiguration());
            }
            MAHyperionButton mAHyperionButtonFindViewById12 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById12 != null) {
                mAHyperionButtonFindViewById12.setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
            MAHyperionButton mAHyperionButtonFindViewById13 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById13 != null) {
                mAHyperionButtonFindViewById13.setEnabled(((ManageDetailsSectionUIModel.SectionWithTitleAndCta) model).getCtaConfiguration().getIsEnabled());
            }
            MAHyperionButton mAHyperionButtonFindViewById14 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById14 != null) {
                mAHyperionButtonFindViewById14.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HawkeyeManageDetailsSectionView.setUpView$lambda$3(model, view);
                    }
                });
            }
            ManageDetailsSectionUIModel.SectionWithTitleAndCta sectionWithTitleAndCta = (ManageDetailsSectionUIModel.SectionWithTitleAndCta) model;
            if (sectionWithTitleAndCta.getCtaConfiguration().getIsEnabled()) {
                int color3 = ContextCompat.getColor(getContext(), R$color.magicband_button_color);
                int color4 = ContextCompat.getColor(getContext(), R$color.magicband_button_pressed_color);
                int[][] iArr3 = {new int[]{-16842919}, new int[]{R.attr.state_pressed}};
                int[] iArr4 = {color3, color4};
                MAHyperionButton mAHyperionButtonFindViewById15 = findViewById(R$id.sectionCta);
                if (mAHyperionButtonFindViewById15 != null) {
                    mAHyperionButtonFindViewById15.setButtonStrokeColor(new ColorStateList(iArr3, iArr4));
                }
                MAHyperionButton mAHyperionButtonFindViewById16 = findViewById(R$id.sectionCta);
                if (mAHyperionButtonFindViewById16 != null) {
                    mAHyperionButtonFindViewById16.setTextStyle(new MATextStyleConfig(sectionWithTitleAndCta.getCtaConfiguration().getConfiguration().getTextStyle().getTextWithAccessibility(), Integer.valueOf(R$style.HawkeyeHyperionMagicBandButtons), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null));
                    return;
                }
                return;
            }
            return;
        }
        if (!(model instanceof ManageDetailsSectionUIModel.SectionWithTitleAndStatus)) {
            if (!(model instanceof ManageDetailsSectionUIModel.SectionWithTitleDescWithoutCta)) {
                throw new NoWhenBranchMatchedException();
            }
            TextView textView4 = (TextView) findViewById(R$id.sectionDescription);
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            MAHyperionButton mAHyperionButtonFindViewById17 = findViewById(R$id.sectionCta);
            if (mAHyperionButtonFindViewById17 != null) {
                mAHyperionButtonFindViewById17.setVisibility(8);
            }
            MAIconWithTextCompoundView mAIconWithTextCompoundViewFindViewById3 = findViewById(R$id.statusView);
            if (mAIconWithTextCompoundViewFindViewById3 != null) {
                mAIconWithTextCompoundViewFindViewById3.setVisibility(8);
            }
            View viewFindViewById3 = findViewById(R$id.sectionDescription);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            ViewGroup.LayoutParams layoutParams5 = viewFindViewById3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            int i = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
            TextView textView5 = (TextView) findViewById(R$id.sectionDescription);
            if (textView5 != null) {
                textView5.setPadding(0, ((TextView) findViewById(R$id.sectionDescription)).getPaddingTop(), i, 0);
            }
            TextView textView6 = (TextView) findViewById(R$id.sectionDescription);
            if (textView6 != null) {
                textView6.setText(((ManageDetailsSectionUIModel.SectionWithTitleDescWithoutCta) model).getSubTitle().getText());
            }
            View viewFindViewById4 = findViewById(R$id.accessibilityView);
            if (viewFindViewById4 != null) {
                ManageDetailsSectionUIModel.SectionWithTitleDescWithoutCta sectionWithTitleDescWithoutCta = (ManageDetailsSectionUIModel.SectionWithTitleDescWithoutCta) model;
                viewFindViewById4.setContentDescription(sectionWithTitleDescWithoutCta.getTitle().getAccessibilityText() + " " + sectionWithTitleDescWithoutCta.getSubTitle().getAccessibilityText());
                return;
            }
            return;
        }
        ManageDetailsSectionUIModel.SectionWithTitleAndStatus sectionWithTitleAndStatus = (ManageDetailsSectionUIModel.SectionWithTitleAndStatus) model;
        TextWithAccessibility subTitle = sectionWithTitleAndStatus.getSubTitle();
        if (subTitle != null) {
            TextView textView7 = (TextView) findViewById(R$id.sectionDescription);
            if (textView7 != null) {
                textView7.setText(subTitle.getText());
            }
            TextView textView8 = (TextView) findViewById(R$id.sectionDescription);
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            View viewFindViewById5 = findViewById(R$id.accessibilityView);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setContentDescription(sectionWithTitleAndStatus.getTitle().getAccessibilityText() + " " + sectionWithTitleAndStatus.getSubTitle().getAccessibilityText());
            }
        } else {
            TextView textView9 = (TextView) findViewById(R$id.sectionDescription);
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            View viewFindViewById6 = findViewById(R$id.accessibilityView);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setContentDescription(sectionWithTitleAndStatus.getTitle().getAccessibilityText());
            }
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundViewFindViewById4 = findViewById(R$id.statusView);
        if (mAIconWithTextCompoundViewFindViewById4 != null) {
            mAIconWithTextCompoundViewFindViewById4.setVisibility(0);
        }
        MAHyperionButton mAHyperionButtonFindViewById18 = findViewById(R$id.sectionCta);
        if (mAHyperionButtonFindViewById18 != null) {
            mAHyperionButtonFindViewById18.setVisibility(8);
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundViewFindViewById5 = findViewById(R$id.statusView);
        if (mAIconWithTextCompoundViewFindViewById5 != null) {
            mAIconWithTextCompoundViewFindViewById5.configure(sectionWithTitleAndStatus.getStatusConfiguration());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$1(ManageDetailsSectionUIModel manageDetailsSectionUIModel, View view) {
        ((ManageDetailsSectionUIModel.SectionWithTitleDescCta) manageDetailsSectionUIModel).getCtaConfiguration().getClickListener().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$3(ManageDetailsSectionUIModel manageDetailsSectionUIModel, View view) {
        ((ManageDetailsSectionUIModel.SectionWithTitleAndCta) manageDetailsSectionUIModel).getCtaConfiguration().getClickListener().invoke();
    }
}
