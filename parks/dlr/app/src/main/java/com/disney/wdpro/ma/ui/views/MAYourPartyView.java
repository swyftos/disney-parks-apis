package com.disney.wdpro.ma.ui.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.ui.R;
import com.disney.wdpro.ma.ui.databinding.MaYourPartyViewBinding;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ.\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAYourPartyView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaYourPartyViewBinding;", "setupView", "", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "usesAdmissionTypeIcons", "", "model", "Lcom/disney/wdpro/ma/ui/views/MAYourPartyView$YourPartySectionViewDataModel;", "ctaListener", "Lkotlin/Function0;", "YourPartySectionViewDataModel", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAYourPartyView extends ConstraintLayout implements MAViewAccessibilityExtensions {

    @NotNull
    private MaYourPartyViewBinding binding;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003Jy\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAYourPartyView$YourPartySectionViewDataModel;", "", "eligiblePartyHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "changePartyCta", "eligiblePartyMembers", "", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "eligiblePartyWarningConfig", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "ineligiblePartyHeader", "ineligiblePartyMembers", "ineligiblePartyWarningConfig", "horizontalLineColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "eligiblePartyHeaderAccessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "ineligiblePartyHeaderAccessibilityRole", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Set;Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Set;Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getEligiblePartyHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getChangePartyCta", "getEligiblePartyMembers", "()Ljava/util/Set;", "getEligiblePartyWarningConfig", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "getIneligiblePartyHeader", "getIneligiblePartyMembers", "getIneligiblePartyWarningConfig", "getHorizontalLineColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getEligiblePartyHeaderAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "getIneligiblePartyHeaderAccessibilityRole", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class YourPartySectionViewDataModel {

        @NotNull
        private final TextWithAccessibility changePartyCta;

        @NotNull
        private final TextWithAccessibility eligiblePartyHeader;

        @NotNull
        private final MAAccessibleViewType eligiblePartyHeaderAccessibilityRole;

        @NotNull
        private final Set<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers;

        @NotNull
        private final MAWarningView.Config eligiblePartyWarningConfig;

        @NotNull
        private final MAColorType horizontalLineColor;

        @NotNull
        private final TextWithAccessibility ineligiblePartyHeader;

        @NotNull
        private final MAAccessibleViewType ineligiblePartyHeaderAccessibilityRole;

        @NotNull
        private final Set<MAPartyMemberAdapter.MAPartyGuestModel> ineligiblePartyMembers;

        @NotNull
        private final MAWarningView.Config ineligiblePartyWarningConfig;

        public YourPartySectionViewDataModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> set, @NotNull MAWarningView.Config config, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> set2, @NotNull MAWarningView.Config config2, @NotNull MAColorType mAColorType, @NotNull MAAccessibleViewType mAAccessibleViewType, @NotNull MAAccessibleViewType mAAccessibleViewType2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "eligiblePartyHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "changePartyCta");
            Intrinsics.checkNotNullParameter(set, "eligiblePartyMembers");
            Intrinsics.checkNotNullParameter(config, "eligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "ineligiblePartyHeader");
            Intrinsics.checkNotNullParameter(set2, "ineligiblePartyMembers");
            Intrinsics.checkNotNullParameter(config2, "ineligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(mAColorType, "horizontalLineColor");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType, "eligiblePartyHeaderAccessibilityRole");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType2, "ineligiblePartyHeaderAccessibilityRole");
            this.eligiblePartyHeader = textWithAccessibility;
            this.changePartyCta = textWithAccessibility2;
            this.eligiblePartyMembers = set;
            this.eligiblePartyWarningConfig = config;
            this.ineligiblePartyHeader = textWithAccessibility3;
            this.ineligiblePartyMembers = set2;
            this.ineligiblePartyWarningConfig = config2;
            this.horizontalLineColor = mAColorType;
            this.eligiblePartyHeaderAccessibilityRole = mAAccessibleViewType;
            this.ineligiblePartyHeaderAccessibilityRole = mAAccessibleViewType2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ YourPartySectionViewDataModel copy$default(YourPartySectionViewDataModel yourPartySectionViewDataModel, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Set set, MAWarningView.Config config, TextWithAccessibility textWithAccessibility3, Set set2, MAWarningView.Config config2, MAColorType mAColorType, MAAccessibleViewType mAAccessibleViewType, MAAccessibleViewType mAAccessibleViewType2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = yourPartySectionViewDataModel.eligiblePartyHeader;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = yourPartySectionViewDataModel.changePartyCta;
            }
            if ((i & 4) != 0) {
                set = yourPartySectionViewDataModel.eligiblePartyMembers;
            }
            if ((i & 8) != 0) {
                config = yourPartySectionViewDataModel.eligiblePartyWarningConfig;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = yourPartySectionViewDataModel.ineligiblePartyHeader;
            }
            if ((i & 32) != 0) {
                set2 = yourPartySectionViewDataModel.ineligiblePartyMembers;
            }
            if ((i & 64) != 0) {
                config2 = yourPartySectionViewDataModel.ineligiblePartyWarningConfig;
            }
            if ((i & 128) != 0) {
                mAColorType = yourPartySectionViewDataModel.horizontalLineColor;
            }
            if ((i & 256) != 0) {
                mAAccessibleViewType = yourPartySectionViewDataModel.eligiblePartyHeaderAccessibilityRole;
            }
            if ((i & 512) != 0) {
                mAAccessibleViewType2 = yourPartySectionViewDataModel.ineligiblePartyHeaderAccessibilityRole;
            }
            MAAccessibleViewType mAAccessibleViewType3 = mAAccessibleViewType;
            MAAccessibleViewType mAAccessibleViewType4 = mAAccessibleViewType2;
            MAWarningView.Config config3 = config2;
            MAColorType mAColorType2 = mAColorType;
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            Set set3 = set2;
            return yourPartySectionViewDataModel.copy(textWithAccessibility, textWithAccessibility2, set, config, textWithAccessibility4, set3, config3, mAColorType2, mAAccessibleViewType3, mAAccessibleViewType4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getEligiblePartyHeader() {
            return this.eligiblePartyHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final MAAccessibleViewType getIneligiblePartyHeaderAccessibilityRole() {
            return this.ineligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getChangePartyCta() {
            return this.changePartyCta;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> component3() {
            return this.eligiblePartyMembers;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAWarningView.Config getEligiblePartyWarningConfig() {
            return this.eligiblePartyWarningConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getIneligiblePartyHeader() {
            return this.ineligiblePartyHeader;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> component6() {
            return this.ineligiblePartyMembers;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MAWarningView.Config getIneligiblePartyWarningConfig() {
            return this.ineligiblePartyWarningConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MAColorType getHorizontalLineColor() {
            return this.horizontalLineColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final MAAccessibleViewType getEligiblePartyHeaderAccessibilityRole() {
            return this.eligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        public final YourPartySectionViewDataModel copy(@NotNull TextWithAccessibility eligiblePartyHeader, @NotNull TextWithAccessibility changePartyCta, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers, @NotNull MAWarningView.Config eligiblePartyWarningConfig, @NotNull TextWithAccessibility ineligiblePartyHeader, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> ineligiblePartyMembers, @NotNull MAWarningView.Config ineligiblePartyWarningConfig, @NotNull MAColorType horizontalLineColor, @NotNull MAAccessibleViewType eligiblePartyHeaderAccessibilityRole, @NotNull MAAccessibleViewType ineligiblePartyHeaderAccessibilityRole) {
            Intrinsics.checkNotNullParameter(eligiblePartyHeader, "eligiblePartyHeader");
            Intrinsics.checkNotNullParameter(changePartyCta, "changePartyCta");
            Intrinsics.checkNotNullParameter(eligiblePartyMembers, "eligiblePartyMembers");
            Intrinsics.checkNotNullParameter(eligiblePartyWarningConfig, "eligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(ineligiblePartyHeader, "ineligiblePartyHeader");
            Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
            Intrinsics.checkNotNullParameter(ineligiblePartyWarningConfig, "ineligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(horizontalLineColor, "horizontalLineColor");
            Intrinsics.checkNotNullParameter(eligiblePartyHeaderAccessibilityRole, "eligiblePartyHeaderAccessibilityRole");
            Intrinsics.checkNotNullParameter(ineligiblePartyHeaderAccessibilityRole, "ineligiblePartyHeaderAccessibilityRole");
            return new YourPartySectionViewDataModel(eligiblePartyHeader, changePartyCta, eligiblePartyMembers, eligiblePartyWarningConfig, ineligiblePartyHeader, ineligiblePartyMembers, ineligiblePartyWarningConfig, horizontalLineColor, eligiblePartyHeaderAccessibilityRole, ineligiblePartyHeaderAccessibilityRole);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof YourPartySectionViewDataModel)) {
                return false;
            }
            YourPartySectionViewDataModel yourPartySectionViewDataModel = (YourPartySectionViewDataModel) other;
            return Intrinsics.areEqual(this.eligiblePartyHeader, yourPartySectionViewDataModel.eligiblePartyHeader) && Intrinsics.areEqual(this.changePartyCta, yourPartySectionViewDataModel.changePartyCta) && Intrinsics.areEqual(this.eligiblePartyMembers, yourPartySectionViewDataModel.eligiblePartyMembers) && Intrinsics.areEqual(this.eligiblePartyWarningConfig, yourPartySectionViewDataModel.eligiblePartyWarningConfig) && Intrinsics.areEqual(this.ineligiblePartyHeader, yourPartySectionViewDataModel.ineligiblePartyHeader) && Intrinsics.areEqual(this.ineligiblePartyMembers, yourPartySectionViewDataModel.ineligiblePartyMembers) && Intrinsics.areEqual(this.ineligiblePartyWarningConfig, yourPartySectionViewDataModel.ineligiblePartyWarningConfig) && Intrinsics.areEqual(this.horizontalLineColor, yourPartySectionViewDataModel.horizontalLineColor) && Intrinsics.areEqual(this.eligiblePartyHeaderAccessibilityRole, yourPartySectionViewDataModel.eligiblePartyHeaderAccessibilityRole) && Intrinsics.areEqual(this.ineligiblePartyHeaderAccessibilityRole, yourPartySectionViewDataModel.ineligiblePartyHeaderAccessibilityRole);
        }

        @NotNull
        public final TextWithAccessibility getChangePartyCta() {
            return this.changePartyCta;
        }

        @NotNull
        public final TextWithAccessibility getEligiblePartyHeader() {
            return this.eligiblePartyHeader;
        }

        @NotNull
        public final MAAccessibleViewType getEligiblePartyHeaderAccessibilityRole() {
            return this.eligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> getEligiblePartyMembers() {
            return this.eligiblePartyMembers;
        }

        @NotNull
        public final MAWarningView.Config getEligiblePartyWarningConfig() {
            return this.eligiblePartyWarningConfig;
        }

        @NotNull
        public final MAColorType getHorizontalLineColor() {
            return this.horizontalLineColor;
        }

        @NotNull
        public final TextWithAccessibility getIneligiblePartyHeader() {
            return this.ineligiblePartyHeader;
        }

        @NotNull
        public final MAAccessibleViewType getIneligiblePartyHeaderAccessibilityRole() {
            return this.ineligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> getIneligiblePartyMembers() {
            return this.ineligiblePartyMembers;
        }

        @NotNull
        public final MAWarningView.Config getIneligiblePartyWarningConfig() {
            return this.ineligiblePartyWarningConfig;
        }

        public int hashCode() {
            return (((((((((((((((((this.eligiblePartyHeader.hashCode() * 31) + this.changePartyCta.hashCode()) * 31) + this.eligiblePartyMembers.hashCode()) * 31) + this.eligiblePartyWarningConfig.hashCode()) * 31) + this.ineligiblePartyHeader.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode()) * 31) + this.ineligiblePartyWarningConfig.hashCode()) * 31) + this.horizontalLineColor.hashCode()) * 31) + this.eligiblePartyHeaderAccessibilityRole.hashCode()) * 31) + this.ineligiblePartyHeaderAccessibilityRole.hashCode();
        }

        @NotNull
        public String toString() {
            return "YourPartySectionViewDataModel(eligiblePartyHeader=" + this.eligiblePartyHeader + ", changePartyCta=" + this.changePartyCta + ", eligiblePartyMembers=" + this.eligiblePartyMembers + ", eligiblePartyWarningConfig=" + this.eligiblePartyWarningConfig + ", ineligiblePartyHeader=" + this.ineligiblePartyHeader + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ", ineligiblePartyWarningConfig=" + this.ineligiblePartyWarningConfig + ", horizontalLineColor=" + this.horizontalLineColor + ", eligiblePartyHeaderAccessibilityRole=" + this.eligiblePartyHeaderAccessibilityRole + ", ineligiblePartyHeaderAccessibilityRole=" + this.ineligiblePartyHeaderAccessibilityRole + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAYourPartyView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupView$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetTextI18n"})
    public final void setupView(@NotNull MAAssetTypeRendererFactory rendererFactory, boolean usesAdmissionTypeIcons, @NotNull YourPartySectionViewDataModel model, @NotNull final Function0<Unit> ctaListener) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
        MAAccessibleViewType eligiblePartyHeaderAccessibilityRole = model.getEligiblePartyHeaderAccessibilityRole();
        TextView textView = this.binding.eligiblePartyHeaderTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "eligiblePartyHeaderTextView");
        MAAccessibleViewTypeKt.updateAccessibilityConfiguration(eligiblePartyHeaderAccessibilityRole, textView);
        this.binding.eligiblePartyHeaderTextView.setText(model.getEligiblePartyHeader().getText());
        this.binding.eligiblePartyHeaderTextView.setContentDescription(model.getEligiblePartyHeader().getAccessibilityText());
        MAHyperionButton mAHyperionButton = this.binding.changePartyButton;
        Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "changePartyButton");
        setAccessibilityClassName(mAHyperionButton, Button.class);
        this.binding.changePartyButton.setTextStyle(new MATextStyleConfig(model.getChangePartyCta(), Integer.valueOf(R.style.ChangePartyCta), null, 4, null));
        this.binding.changePartyButton.setPadding(DpPxHelperExtensionsKt.getDp(16), DpPxHelperExtensionsKt.getDp(7), DpPxHelperExtensionsKt.getDp(16), DpPxHelperExtensionsKt.getDp(7));
        MAHyperionButton mAHyperionButton2 = this.binding.changePartyButton;
        Intrinsics.checkNotNullExpressionValue(mAHyperionButton2, "changePartyButton");
        ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton2, 0, new Function0() { // from class: com.disney.wdpro.ma.ui.views.a
            public final Object invoke() {
                return MAYourPartyView.setupView$lambda$0$0(ctaListener);
            }
        }, 1, null);
        if (model.getEligiblePartyMembers().isEmpty()) {
            this.binding.eligiblePartyWarningViewContainer.setVisibility(0);
            this.binding.eligiblePartyWarningViewContainer.setContentDescription(model.getEligiblePartyWarningConfig().getMessage().getAccessibilityText());
            this.binding.eligiblePartyWarningView.setConfig(model.getEligiblePartyWarningConfig());
        } else {
            this.binding.eligiblePartyListView.setupView(rendererFactory, usesAdmissionTypeIcons, model.getEligiblePartyMembers());
            this.binding.eligiblePartyWarningViewContainer.setVisibility(8);
        }
        View view = this.binding.horizontalSeparatorView;
        Integer num = (Integer) ResultKt.getData(model.getHorizontalLineColor().toColorInt(getContext()));
        view.setBackgroundColor(num != null ? num.intValue() : getResources().getColor(R.color.panel_gray, getContext().getTheme()));
        if (model.getIneligiblePartyMembers().isEmpty()) {
            this.binding.ineligiblePartyGroup.setVisibility(8);
            return;
        }
        this.binding.ineligiblePartyGroup.setVisibility(0);
        MAAccessibleViewType ineligiblePartyHeaderAccessibilityRole = model.getIneligiblePartyHeaderAccessibilityRole();
        TextView textView2 = this.binding.ineligiblePartyHeaderTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "ineligiblePartyHeaderTextView");
        MAAccessibleViewTypeKt.updateAccessibilityConfiguration(ineligiblePartyHeaderAccessibilityRole, textView2);
        this.binding.ineligiblePartyHeaderTextView.setText(model.getIneligiblePartyHeader().getText());
        this.binding.ineligiblePartyListView.setupView(rendererFactory, usesAdmissionTypeIcons, model.getIneligiblePartyMembers());
        this.binding.ineligiblePartyWarningViewContainer.setContentDescription(model.getIneligiblePartyWarningConfig().getMessage().getAccessibilityText());
        this.binding.ineligiblePartyWarningView.setConfig(model.getIneligiblePartyWarningConfig());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAYourPartyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAYourPartyView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaYourPartyViewBinding maYourPartyViewBindingInflate = MaYourPartyViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maYourPartyViewBindingInflate, "inflate(...)");
        this.binding = maYourPartyViewBindingInflate;
    }

    public /* synthetic */ MAYourPartyView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
