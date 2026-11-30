package com.disney.wdpro.hawkeye.ui.hub.manage.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dash.dao.p;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.hawkeye.ui.common.f;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import gu.l;
import gu.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0004*+,-B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0018\u0010(\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0018\u0010)\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001c¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", t.CONFIG_PROPERTY, "", "setSecondaryStatus", "(Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "setAccessibilityFocusOnCta", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "model", "setUpView", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;)V", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "sectionCta", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "Landroid/widget/TextView;", "sectionDescription", "Landroid/widget/TextView;", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "statusView", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "secondaryStatusView", "Landroid/view/View;", "accessibilityView", "Landroid/view/View;", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "sectionDescriptionWithIcon", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "sectionTitle", "sectionSecondaryCta", "sectionSupportingText", "d", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HawkeyeManageDetailsSectionView extends ConstraintLayout {
    public static final int $stable = 8;

    @Nullable
    private View accessibilityView;

    @Nullable
    private MAIconWithTextCompoundView secondaryStatusView;

    @Nullable
    private MAHyperionButton sectionCta;

    @Nullable
    private TextView sectionDescription;

    @Nullable
    private MAWarningView sectionDescriptionWithIcon;

    @Nullable
    private TextView sectionSecondaryCta;

    @Nullable
    private TextView sectionSupportingText;

    @Nullable
    private TextView sectionTitle;

    @Nullable
    private MAIconWithTextCompoundView statusView;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView$a, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;", "", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "configuration", "", "isEnabled", "Lkotlin/Function0;", "", "clickListener", "<init>", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;ZLkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "b", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "Z", "c", "()Z", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ManageDetailsSectionCtaConfiguration {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> clickListener;

        @NotNull
        private final MAHyperionButton.Config configuration;
        private final boolean isEnabled;

        public ManageDetailsSectionCtaConfiguration(@NotNull MAHyperionButton.Config config, boolean z, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(config, "configuration");
            Intrinsics.checkNotNullParameter(function0, "clickListener");
            this.configuration = config;
            this.isEnabled = z;
            this.clickListener = function0;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.clickListener;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAHyperionButton.Config getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "ManageDetailsSectionCtaConfiguration(configuration=" + this.configuration + ", isEnabled=" + this.isEnabled + ", clickListener=" + this.clickListener + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$b;", "", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "configuration", "<init>", "(Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "a", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ManageDetailsSectionIconAssetConfiguration {
        public static final int $stable = 8;

        @NotNull
        private final MAWarningView.Config configuration;

        public ManageDetailsSectionIconAssetConfiguration(@NotNull MAWarningView.Config config) {
            Intrinsics.checkNotNullParameter(config, "configuration");
            this.configuration = config;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAWarningView.Config getConfiguration() {
            return this.configuration;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ManageDetailsSectionIconAssetConfiguration) && Intrinsics.areEqual(this.configuration, ((ManageDetailsSectionIconAssetConfiguration) other).configuration);
        }

        public int hashCode() {
            return this.configuration.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageDetailsSectionIconAssetConfiguration(configuration=" + this.configuration + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView$c, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lkotlin/Function0;", "", "clickListener", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ManageDetailsSectionSecondaryCta {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> clickListener;

        @NotNull
        private final TextWithAccessibility text;

        public ManageDetailsSectionSecondaryCta(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
            Intrinsics.checkNotNullParameter(function0, "clickListener");
            this.text = textWithAccessibility;
            this.clickListener = function0;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.clickListener;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageDetailsSectionSecondaryCta)) {
                return false;
            }
            ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta = (ManageDetailsSectionSecondaryCta) other;
            return Intrinsics.areEqual(this.text, manageDetailsSectionSecondaryCta.text) && Intrinsics.areEqual(this.clickListener, manageDetailsSectionSecondaryCta.clickListener);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.clickListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageDetailsSectionSecondaryCta(text=" + this.text + ", clickListener=" + this.clickListener + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\t\n\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class d {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView$d$a, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;", "ctaConfiguration", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SectionWithTitleAndCta extends d {
            public static final int $stable = 8;

            @NotNull
            private final ManageDetailsSectionCtaConfiguration ctaConfiguration;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SectionWithTitleAndCta(@NotNull ManageDetailsSectionCtaConfiguration manageDetailsSectionCtaConfiguration, @NotNull TextWithAccessibility textWithAccessibility) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(manageDetailsSectionCtaConfiguration, "ctaConfiguration");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                this.ctaConfiguration = manageDetailsSectionCtaConfiguration;
                this.title = textWithAccessibility;
            }

            @Override // com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView.d
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ManageDetailsSectionCtaConfiguration getCtaConfiguration() {
                return this.ctaConfiguration;
            }

            public boolean equals(@Nullable Object other) {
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

            @NotNull
            public String toString() {
                return "SectionWithTitleAndCta(ctaConfiguration=" + this.ctaConfiguration + ", title=" + this.title + ")";
            }
        }

        public /* synthetic */ d(TextWithAccessibility textWithAccessibility, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public TextWithAccessibility getTitle() {
            return this.title;
        }

        private d(TextWithAccessibility textWithAccessibility) {
            this.title = textWithAccessibility;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView$d$b, reason: from toString */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "statusConfiguration", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "subTitle", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;", p.SECONDARY_CTA, "<init>", "(Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "c", "()Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SectionWithTitleAndStatus extends d {
            public static final int $stable = 8;

            @Nullable
            private final ManageDetailsSectionSecondaryCta secondaryCta;

            @NotNull
            private final MAIconWithTextCompoundView.Config statusConfiguration;

            @Nullable
            private final TextWithAccessibility subTitle;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SectionWithTitleAndStatus(@NotNull MAIconWithTextCompoundView.Config config, @NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(config, "statusConfiguration");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                this.statusConfiguration = config;
                this.title = textWithAccessibility;
                this.subTitle = textWithAccessibility2;
                this.secondaryCta = manageDetailsSectionSecondaryCta;
            }

            @Override // com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView.d
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ManageDetailsSectionSecondaryCta getSecondaryCta() {
                return this.secondaryCta;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final MAIconWithTextCompoundView.Config getStatusConfiguration() {
                return this.statusConfiguration;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final TextWithAccessibility getSubTitle() {
                return this.subTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionWithTitleAndStatus)) {
                    return false;
                }
                SectionWithTitleAndStatus sectionWithTitleAndStatus = (SectionWithTitleAndStatus) other;
                return Intrinsics.areEqual(this.statusConfiguration, sectionWithTitleAndStatus.statusConfiguration) && Intrinsics.areEqual(this.title, sectionWithTitleAndStatus.title) && Intrinsics.areEqual(this.subTitle, sectionWithTitleAndStatus.subTitle) && Intrinsics.areEqual(this.secondaryCta, sectionWithTitleAndStatus.secondaryCta);
            }

            public int hashCode() {
                int iHashCode = ((this.statusConfiguration.hashCode() * 31) + this.title.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.subTitle;
                int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
                ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta = this.secondaryCta;
                return iHashCode2 + (manageDetailsSectionSecondaryCta != null ? manageDetailsSectionSecondaryCta.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SectionWithTitleAndStatus(statusConfiguration=" + this.statusConfiguration + ", title=" + this.title + ", subTitle=" + this.subTitle + ", secondaryCta=" + this.secondaryCta + ")";
            }

            public /* synthetic */ SectionWithTitleAndStatus(MAIconWithTextCompoundView.Config config, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(config, textWithAccessibility, (i & 4) != 0 ? null : textWithAccessibility2, (i & 8) != 0 ? null : manageDetailsSectionSecondaryCta);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView$d$c, reason: from toString */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b&\u0010\u001b¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subTitle", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;", "ctaConfiguration", "title", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$b;", "iconConfiguration", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;", p.SECONDARY_CTA, "supportingText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$a;", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$b;", "c", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;", "d", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$c;", "f", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SectionWithTitleDescCta extends d {
            public static final int $stable = 8;

            @NotNull
            private final ManageDetailsSectionCtaConfiguration ctaConfiguration;

            @Nullable
            private final ManageDetailsSectionIconAssetConfiguration iconConfiguration;

            @Nullable
            private final ManageDetailsSectionSecondaryCta secondaryCta;

            @NotNull
            private final TextWithAccessibility subTitle;

            @Nullable
            private final TextWithAccessibility supportingText;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SectionWithTitleDescCta(@NotNull TextWithAccessibility textWithAccessibility, @NotNull ManageDetailsSectionCtaConfiguration manageDetailsSectionCtaConfiguration, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable ManageDetailsSectionIconAssetConfiguration manageDetailsSectionIconAssetConfiguration, @Nullable ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta, @Nullable TextWithAccessibility textWithAccessibility3) {
                super(textWithAccessibility2, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "subTitle");
                Intrinsics.checkNotNullParameter(manageDetailsSectionCtaConfiguration, "ctaConfiguration");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "title");
                this.subTitle = textWithAccessibility;
                this.ctaConfiguration = manageDetailsSectionCtaConfiguration;
                this.title = textWithAccessibility2;
                this.iconConfiguration = manageDetailsSectionIconAssetConfiguration;
                this.secondaryCta = manageDetailsSectionSecondaryCta;
                this.supportingText = textWithAccessibility3;
            }

            @Override // com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView.d
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ManageDetailsSectionCtaConfiguration getCtaConfiguration() {
                return this.ctaConfiguration;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final ManageDetailsSectionIconAssetConfiguration getIconConfiguration() {
                return this.iconConfiguration;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final ManageDetailsSectionSecondaryCta getSecondaryCta() {
                return this.secondaryCta;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final TextWithAccessibility getSubTitle() {
                return this.subTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionWithTitleDescCta)) {
                    return false;
                }
                SectionWithTitleDescCta sectionWithTitleDescCta = (SectionWithTitleDescCta) other;
                return Intrinsics.areEqual(this.subTitle, sectionWithTitleDescCta.subTitle) && Intrinsics.areEqual(this.ctaConfiguration, sectionWithTitleDescCta.ctaConfiguration) && Intrinsics.areEqual(this.title, sectionWithTitleDescCta.title) && Intrinsics.areEqual(this.iconConfiguration, sectionWithTitleDescCta.iconConfiguration) && Intrinsics.areEqual(this.secondaryCta, sectionWithTitleDescCta.secondaryCta) && Intrinsics.areEqual(this.supportingText, sectionWithTitleDescCta.supportingText);
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final TextWithAccessibility getSupportingText() {
                return this.supportingText;
            }

            public int hashCode() {
                int iHashCode = ((((this.subTitle.hashCode() * 31) + this.ctaConfiguration.hashCode()) * 31) + this.title.hashCode()) * 31;
                ManageDetailsSectionIconAssetConfiguration manageDetailsSectionIconAssetConfiguration = this.iconConfiguration;
                int iHashCode2 = (iHashCode + (manageDetailsSectionIconAssetConfiguration == null ? 0 : manageDetailsSectionIconAssetConfiguration.hashCode())) * 31;
                ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta = this.secondaryCta;
                int iHashCode3 = (iHashCode2 + (manageDetailsSectionSecondaryCta == null ? 0 : manageDetailsSectionSecondaryCta.hashCode())) * 31;
                TextWithAccessibility textWithAccessibility = this.supportingText;
                return iHashCode3 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SectionWithTitleDescCta(subTitle=" + this.subTitle + ", ctaConfiguration=" + this.ctaConfiguration + ", title=" + this.title + ", iconConfiguration=" + this.iconConfiguration + ", secondaryCta=" + this.secondaryCta + ", supportingText=" + this.supportingText + ")";
            }

            public /* synthetic */ SectionWithTitleDescCta(TextWithAccessibility textWithAccessibility, ManageDetailsSectionCtaConfiguration manageDetailsSectionCtaConfiguration, TextWithAccessibility textWithAccessibility2, ManageDetailsSectionIconAssetConfiguration manageDetailsSectionIconAssetConfiguration, ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta, TextWithAccessibility textWithAccessibility3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(textWithAccessibility, manageDetailsSectionCtaConfiguration, textWithAccessibility2, (i & 8) != 0 ? null : manageDetailsSectionIconAssetConfiguration, (i & 16) != 0 ? null : manageDetailsSectionSecondaryCta, (i & 32) != 0 ? null : textWithAccessibility3);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HawkeyeManageDetailsSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(d dVar, View view) {
        ((d.SectionWithTitleDescCta) dVar).getCtaConfiguration().a().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta, View view) {
        manageDetailsSectionSecondaryCta.a().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(d dVar, View view) {
        ((d.SectionWithTitleAndCta) dVar).getCtaConfiguration().a().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta, View view) {
        manageDetailsSectionSecondaryCta.a().invoke();
    }

    public final void setAccessibilityFocusOnCta(@NotNull MAAccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        MAHyperionButton mAHyperionButton = this.sectionCta;
        if (mAHyperionButton != null) {
            f.a(mAHyperionButton, accessibilityManager);
        }
    }

    public final void setSecondaryStatus(@Nullable MAIconWithTextCompoundView.Config config) {
        if (config == null) {
            MAIconWithTextCompoundView mAIconWithTextCompoundView = this.secondaryStatusView;
            if (mAIconWithTextCompoundView != null) {
                mAIconWithTextCompoundView.setVisibility(8);
                return;
            }
            return;
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundView2 = this.secondaryStatusView;
        if (mAIconWithTextCompoundView2 != null) {
            mAIconWithTextCompoundView2.configure(config);
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundView3 = this.secondaryStatusView;
        if (mAIconWithTextCompoundView3 != null) {
            mAIconWithTextCompoundView3.setVisibility(0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setUpView(@NotNull final d model) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(model, "model");
        TextView textView = this.sectionTitle;
        if (textView != null) {
            textView.setText(model.getTitle().getText());
        }
        if (!(model instanceof d.SectionWithTitleDescCta)) {
            if (model instanceof d.SectionWithTitleAndCta) {
                TextView textView2 = this.sectionDescription;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                MAWarningView mAWarningView = this.sectionDescriptionWithIcon;
                if (mAWarningView != null) {
                    mAWarningView.setVisibility(8);
                }
                MAIconWithTextCompoundView mAIconWithTextCompoundView = this.statusView;
                if (mAIconWithTextCompoundView != null) {
                    mAIconWithTextCompoundView.setVisibility(8);
                }
                MAIconWithTextCompoundView mAIconWithTextCompoundView2 = this.secondaryStatusView;
                if (mAIconWithTextCompoundView2 != null) {
                    mAIconWithTextCompoundView2.setVisibility(8);
                }
                MAHyperionButton mAHyperionButton = this.sectionCta;
                if (mAHyperionButton != null) {
                    mAHyperionButton.setVisibility(0);
                }
                TextView textView3 = this.sectionSecondaryCta;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                TextView textView4 = this.sectionSupportingText;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
                View view = this.accessibilityView;
                if (view != null) {
                    view.setContentDescription(((d.SectionWithTitleAndCta) model).getTitle().getAccessibilityText());
                }
                MAHyperionButton mAHyperionButton2 = this.sectionCta;
                if (mAHyperionButton2 != null) {
                    mAHyperionButton2.configure(((d.SectionWithTitleAndCta) model).getCtaConfiguration().getConfiguration());
                }
                MAHyperionButton mAHyperionButton3 = this.sectionCta;
                if (mAHyperionButton3 != null) {
                    mAHyperionButton3.setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
                }
                MAHyperionButton mAHyperionButton4 = this.sectionCta;
                if (mAHyperionButton4 != null) {
                    mAHyperionButton4.setEnabled(((d.SectionWithTitleAndCta) model).getCtaConfiguration().getIsEnabled());
                }
                MAHyperionButton mAHyperionButton5 = this.sectionCta;
                if (mAHyperionButton5 != null) {
                    mAHyperionButton5.setOnClickListener(new View.OnClickListener() { // from class: ix.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            HawkeyeManageDetailsSectionView.i(model, view2);
                        }
                    });
                    return;
                }
                return;
            }
            if (!(model instanceof d.SectionWithTitleAndStatus)) {
                throw new NoWhenBranchMatchedException();
            }
            MAIconWithTextCompoundView mAIconWithTextCompoundView3 = this.statusView;
            if (mAIconWithTextCompoundView3 != null) {
                mAIconWithTextCompoundView3.setVisibility(0);
            }
            MAWarningView mAWarningView2 = this.sectionDescriptionWithIcon;
            if (mAWarningView2 != null) {
                mAWarningView2.setVisibility(8);
            }
            MAHyperionButton mAHyperionButton6 = this.sectionCta;
            if (mAHyperionButton6 != null) {
                mAHyperionButton6.setVisibility(8);
            }
            TextView textView5 = this.sectionSupportingText;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            View view2 = this.accessibilityView;
            if (view2 != null) {
                view2.setContentDescription(((d.SectionWithTitleAndStatus) model).getTitle().getAccessibilityText());
            }
            MAIconWithTextCompoundView mAIconWithTextCompoundView4 = this.statusView;
            if (mAIconWithTextCompoundView4 != null) {
                mAIconWithTextCompoundView4.configure(((d.SectionWithTitleAndStatus) model).getStatusConfiguration());
            }
            d.SectionWithTitleAndStatus sectionWithTitleAndStatus = (d.SectionWithTitleAndStatus) model;
            TextWithAccessibility subTitle = sectionWithTitleAndStatus.getSubTitle();
            if (subTitle == null || StringsKt.isBlank(subTitle.getText())) {
                TextView textView6 = this.sectionDescription;
                if (textView6 != null) {
                    textView6.setVisibility(8);
                }
            } else {
                TextView textView7 = this.sectionDescription;
                if (textView7 != null) {
                    textView7.setText(subTitle.getText());
                }
                TextView textView8 = this.sectionDescription;
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
            }
            final ManageDetailsSectionSecondaryCta secondaryCta = sectionWithTitleAndStatus.getSecondaryCta();
            if (secondaryCta == null || StringsKt.isBlank(secondaryCta.getText().getText())) {
                TextView textView9 = this.sectionSecondaryCta;
                if (textView9 != null) {
                    textView9.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView10 = this.sectionSecondaryCta;
            if (textView10 != null) {
                textView10.setText(secondaryCta.getText().getText());
            }
            TextView textView11 = this.sectionSecondaryCta;
            if (textView11 != null) {
                textView11.setContentDescription(secondaryCta.getText().getAccessibilityText());
            }
            TextView textView12 = this.sectionSecondaryCta;
            if (textView12 != null) {
                textView12.setOnClickListener(new View.OnClickListener() { // from class: ix.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        HawkeyeManageDetailsSectionView.j(secondaryCta, view3);
                    }
                });
            }
            TextView textView13 = this.sectionSecondaryCta;
            if (textView13 != null) {
                textView13.setVisibility(0);
                return;
            }
            return;
        }
        MAHyperionButton mAHyperionButton7 = this.sectionCta;
        if (mAHyperionButton7 != null) {
            mAHyperionButton7.setVisibility(0);
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundView5 = this.statusView;
        if (mAIconWithTextCompoundView5 != null) {
            mAIconWithTextCompoundView5.setVisibility(8);
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundView6 = this.secondaryStatusView;
        if (mAIconWithTextCompoundView6 != null) {
            mAIconWithTextCompoundView6.setVisibility(8);
        }
        View view3 = this.accessibilityView;
        if (view3 != null) {
            d.SectionWithTitleDescCta sectionWithTitleDescCta = (d.SectionWithTitleDescCta) model;
            view3.setContentDescription(sectionWithTitleDescCta.getTitle().getAccessibilityText() + " " + sectionWithTitleDescCta.getSubTitle().getAccessibilityText());
        }
        d.SectionWithTitleDescCta sectionWithTitleDescCta2 = (d.SectionWithTitleDescCta) model;
        if (sectionWithTitleDescCta2.getIconConfiguration() != null) {
            MAWarningView mAWarningView3 = this.sectionDescriptionWithIcon;
            if (mAWarningView3 != null) {
                mAWarningView3.setConfig(sectionWithTitleDescCta2.getIconConfiguration().getConfiguration());
            }
            MAWarningView mAWarningView4 = this.sectionDescriptionWithIcon;
            if (mAWarningView4 != null) {
                mAWarningView4.setVisibility(0);
            }
            TextView textView14 = this.sectionDescription;
            if (textView14 != null) {
                textView14.setVisibility(8);
            }
        } else {
            MAWarningView mAWarningView5 = this.sectionDescriptionWithIcon;
            if (mAWarningView5 != null) {
                mAWarningView5.setVisibility(8);
            }
            if (StringsKt.isBlank(sectionWithTitleDescCta2.getSubTitle().getText())) {
                TextView textView15 = this.sectionDescription;
                if (textView15 != null) {
                    textView15.setText((CharSequence) null);
                }
                TextView textView16 = this.sectionDescription;
                if (textView16 != null) {
                    textView16.setVisibility(8);
                }
            } else {
                TextView textView17 = this.sectionDescription;
                if (textView17 != null) {
                    textView17.setText(sectionWithTitleDescCta2.getSubTitle().getText());
                }
                TextView textView18 = this.sectionDescription;
                if (textView18 != null) {
                    textView18.setVisibility(0);
                }
            }
        }
        MAHyperionButton mAHyperionButton8 = this.sectionCta;
        if (mAHyperionButton8 != null) {
            mAHyperionButton8.configure(sectionWithTitleDescCta2.getCtaConfiguration().getConfiguration());
        }
        MAHyperionButton mAHyperionButton9 = this.sectionCta;
        if (mAHyperionButton9 != null) {
            mAHyperionButton9.setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
        }
        MAHyperionButton mAHyperionButton10 = this.sectionCta;
        if (mAHyperionButton10 != null) {
            mAHyperionButton10.setEnabled(sectionWithTitleDescCta2.getCtaConfiguration().getIsEnabled());
        }
        MAHyperionButton mAHyperionButton11 = this.sectionCta;
        if (mAHyperionButton11 != null) {
            mAHyperionButton11.setOnClickListener(new View.OnClickListener() { // from class: ix.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    HawkeyeManageDetailsSectionView.g(model, view4);
                }
            });
        }
        TextWithAccessibility supportingText = sectionWithTitleDescCta2.getSupportingText();
        if (supportingText == null || StringsKt.isBlank(supportingText.getText())) {
            TextView textView19 = this.sectionSupportingText;
            if (textView19 != null) {
                textView19.setVisibility(8);
            }
        } else {
            TextView textView20 = this.sectionSupportingText;
            if (textView20 != null) {
                textView20.setText(supportingText.getText());
            }
            TextView textView21 = this.sectionSupportingText;
            if (textView21 != null) {
                textView21.setContentDescription(supportingText.getAccessibilityText());
            }
            TextView textView22 = this.sectionSupportingText;
            if (textView22 != null) {
                textView22.setVisibility(0);
            }
        }
        final ManageDetailsSectionSecondaryCta secondaryCta2 = sectionWithTitleDescCta2.getSecondaryCta();
        if (secondaryCta2 == null || StringsKt.isBlank(secondaryCta2.getText().getText())) {
            TextView textView23 = this.sectionSecondaryCta;
            if (textView23 != null) {
                textView23.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView24 = this.sectionSecondaryCta;
        if (textView24 != null) {
            textView24.setText(secondaryCta2.getText().getText());
        }
        TextView textView25 = this.sectionSecondaryCta;
        if (textView25 != null) {
            textView25.setContentDescription(secondaryCta2.getText().getAccessibilityText());
        }
        TextView textView26 = this.sectionSecondaryCta;
        if (textView26 != null) {
            textView26.setOnClickListener(new View.OnClickListener() { // from class: ix.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    HawkeyeManageDetailsSectionView.h(secondaryCta2, view4);
                }
            });
        }
        TextView textView27 = this.sectionSecondaryCta;
        if (textView27 != null) {
            textView27.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HawkeyeManageDetailsSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(n.hawkeye_manage_details_section, (ViewGroup) this, true);
        this.sectionCta = findViewById(l.sectionCta);
        this.sectionDescription = (TextView) findViewById(l.sectionDescription);
        this.statusView = findViewById(l.statusView);
        this.secondaryStatusView = findViewById(l.secondaryStatusView);
        this.accessibilityView = findViewById(l.accessibilityView);
        this.sectionDescriptionWithIcon = findViewById(l.sectionDescriptionWithIcon);
        this.sectionTitle = (TextView) findViewById(l.sectionTitle);
        this.sectionSecondaryCta = (TextView) findViewById(l.sectionSecondaryCta);
        this.sectionSupportingText = (TextView) findViewById(l.sectionSupportingText);
    }

    public /* synthetic */ HawkeyeManageDetailsSectionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
