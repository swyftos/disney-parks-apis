package com.disney.wdpro.ma.view_commons.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.view_commons.R$dimen;
import com.disney.wdpro.ma.view_commons.R$string;
import com.disney.wdpro.ma.view_commons.R$style;
import com.disney.wdpro.ma.view_commons.databinding.MaWarningViewBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAWarningView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/view_commons/databinding/MaWarningViewBinding;", "setConfig", "", "config", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "(Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;)Lkotlin/Unit;", "Config", "RetryAction", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAWarningView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAWarningView.kt\ncom/disney/wdpro/ma/view_commons/views/MAWarningView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class MAWarningView extends ConstraintLayout {
    private MaWarningViewBinding binding;

    /* JADX INFO: compiled from: MAWarningView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;", "", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RetryAction {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAWarningView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAWarningView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAWarningView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaWarningViewBinding maWarningViewBindingInflate = MaWarningViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(maWarningViewBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = maWarningViewBindingInflate;
        TextView textView = maWarningViewBindingInflate.retryText;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.retryText");
        String string = getResources().getString(R$string.ma_button_accessibility_role);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…utton_accessibility_role)");
        ViewAccessibilityExtensionsKt.setRoleDescription(textView, string);
    }

    /* JADX INFO: compiled from: MAWarningView.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b/\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b\u0010\u0010.R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", "", "iconColor", "iconBackgroundColor", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "viewMargins", "", "applyViewMargins", "messageStyle", "isImportantForAccessibility", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;", "retryAction", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;IILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;ZIZLcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "I", "getIconColor", "getIconBackgroundColor", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "Z", "getApplyViewMargins", "()Z", "getMessageStyle", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;", "getRetryAction", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Config {
        private final boolean applyViewMargins;
        private final MAAssetType icon;
        private final int iconBackgroundColor;
        private final int iconColor;
        private final boolean isImportantForAccessibility;
        private final TextWithAccessibility message;
        private final int messageStyle;
        private final MAAssetTypeRendererFactory rendererFactory;
        private final ViewMargins viewMargins;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.icon, config.icon) && this.iconColor == config.iconColor && this.iconBackgroundColor == config.iconBackgroundColor && Intrinsics.areEqual(this.message, config.message) && Intrinsics.areEqual(this.rendererFactory, config.rendererFactory) && Intrinsics.areEqual(this.viewMargins, config.viewMargins) && this.applyViewMargins == config.applyViewMargins && this.messageStyle == config.messageStyle && this.isImportantForAccessibility == config.isImportantForAccessibility && Intrinsics.areEqual((Object) null, (Object) null);
        }

        public final RetryAction getRetryAction() {
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [int] */
        /* JADX WARN: Type inference failed for: r0v17, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11, types: [int] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int iHashCode = ((((((((((this.icon.hashCode() * 31) + Integer.hashCode(this.iconColor)) * 31) + Integer.hashCode(this.iconBackgroundColor)) * 31) + this.message.hashCode()) * 31) + this.rendererFactory.hashCode()) * 31) + this.viewMargins.hashCode()) * 31;
            boolean z = this.applyViewMargins;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int iHashCode2 = (((iHashCode + r1) * 31) + Integer.hashCode(this.messageStyle)) * 31;
            boolean z2 = this.isImportantForAccessibility;
            return (iHashCode2 + (z2 ? 1 : z2)) * 31;
        }

        public String toString() {
            return "Config(icon=" + this.icon + ", iconColor=" + this.iconColor + ", iconBackgroundColor=" + this.iconBackgroundColor + ", message=" + this.message + ", rendererFactory=" + this.rendererFactory + ", viewMargins=" + this.viewMargins + ", applyViewMargins=" + this.applyViewMargins + ", messageStyle=" + this.messageStyle + ", isImportantForAccessibility=" + this.isImportantForAccessibility + ", retryAction=" + ((Object) null) + ")";
        }

        public Config(MAAssetType icon, int i, int i2, TextWithAccessibility message, MAAssetTypeRendererFactory rendererFactory, ViewMargins viewMargins, boolean z, int i3, boolean z2, RetryAction retryAction) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            this.icon = icon;
            this.iconColor = i;
            this.iconBackgroundColor = i2;
            this.message = message;
            this.rendererFactory = rendererFactory;
            this.viewMargins = viewMargins;
            this.applyViewMargins = z;
            this.messageStyle = i3;
            this.isImportantForAccessibility = z2;
        }

        public final MAAssetType getIcon() {
            return this.icon;
        }

        public final int getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        public /* synthetic */ Config(MAAssetType mAAssetType, int i, int i2, TextWithAccessibility textWithAccessibility, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, ViewMargins viewMargins, boolean z, int i3, boolean z2, RetryAction retryAction, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            ViewMargins viewMargins2;
            if ((i4 & 32) != 0) {
                int i5 = R$dimen.zero_dimen;
                viewMargins2 = new ViewMargins(i5, R$dimen.margin_normal, i5, i5);
            } else {
                viewMargins2 = viewMargins;
            }
            this(mAAssetType, i, i2, textWithAccessibility, mAAssetTypeRendererFactory, viewMargins2, (i4 & 64) != 0 ? true : z, (i4 & 128) != 0 ? R$style.TWDCFont_Light_B3_Hyperion900 : i3, (i4 & 256) != 0 ? false : z2, (i4 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : retryAction);
        }

        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public final boolean getApplyViewMargins() {
            return this.applyViewMargins;
        }

        public final int getMessageStyle() {
            return this.messageStyle;
        }

        /* JADX INFO: renamed from: isImportantForAccessibility, reason: from getter */
        public final boolean getIsImportantForAccessibility() {
            return this.isImportantForAccessibility;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ff  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Unit setConfig(Config config) throws MAAssetView.MARendererFactoryNotSetException {
        String text;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(config, "config");
        this.binding.iconContainerCardView.setCardBackgroundColor(ContextCompat.getColor(getContext(), config.getIconBackgroundColor()));
        this.binding.iconImageView.configure(new MAAssetView.MAAssetViewConfig(config.getRendererFactory(), null, null, 6, null));
        this.binding.iconImageView.drawAsset(config.getIcon());
        this.binding.warningTextView.setText(config.getMessage().getText());
        View view = this.binding.warningAccessibilityView;
        if (config.getMessage().getAccessibilityText().length() > 0) {
            text = config.getMessage().getAccessibilityText();
        } else {
            text = config.getMessage().getText();
        }
        view.setContentDescription(text);
        this.binding.warningAccessibilityView.setImportantForAccessibility(config.getIsImportantForAccessibility() ? 1 : 2);
        this.binding.warningTextView.setTextAppearance(config.getMessageStyle());
        if (config.getApplyViewMargins()) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                Intrinsics.checkNotNullExpressionValue(layoutParams, "layoutParams");
                ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.height = -1;
                    marginLayoutParams.width = -2;
                    Resources resources = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "resources");
                    int iPx = ResourcesExtensionsKt.px(resources, config.getViewMargins().getLeftMargin());
                    Resources resources2 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources2, "resources");
                    int iPx2 = ResourcesExtensionsKt.px(resources2, config.getViewMargins().getTopMargin());
                    Resources resources3 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources3, "resources");
                    int iPx3 = ResourcesExtensionsKt.px(resources3, config.getViewMargins().getRightMargin());
                    Resources resources4 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources4, "resources");
                    marginLayoutParams.setMargins(iPx, iPx2, iPx3, ResourcesExtensionsKt.px(resources4, config.getViewMargins().getBottomMargin()));
                } else {
                    marginLayoutParams = null;
                }
            } else {
                marginLayoutParams = null;
            }
            setLayoutParams(marginLayoutParams);
        }
        config.getRetryAction();
        return null;
    }
}
