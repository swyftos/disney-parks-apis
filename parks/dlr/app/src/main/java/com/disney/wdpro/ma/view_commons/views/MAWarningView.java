package com.disney.wdpro.ma.view_commons.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.R;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.databinding.MaWarningViewBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/view_commons/databinding/MaWarningViewBinding;", "setConfig", "", "config", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "(Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;)Lkotlin/Unit;", "RetryAction", "Config", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAWarningView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAWarningView.kt\ncom/disney/wdpro/ma/view_commons/views/MAWarningView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
public final class MAWarningView extends ConstraintLayout {

    @NotNull
    private MaWarningViewBinding binding;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;", "", "retryText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "retryCTA", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getRetryText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getRetryCTA", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RetryAction {

        @NotNull
        private final Function0<Unit> retryCTA;

        @NotNull
        private final TextWithAccessibility retryText;

        public RetryAction(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "retryText");
            Intrinsics.checkNotNullParameter(function0, "retryCTA");
            this.retryText = textWithAccessibility;
            this.retryCTA = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RetryAction copy$default(RetryAction retryAction, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = retryAction.retryText;
            }
            if ((i & 2) != 0) {
                function0 = retryAction.retryCTA;
            }
            return retryAction.copy(textWithAccessibility, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getRetryText() {
            return this.retryText;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.retryCTA;
        }

        @NotNull
        public final RetryAction copy(@NotNull TextWithAccessibility retryText, @NotNull Function0<Unit> retryCTA) {
            Intrinsics.checkNotNullParameter(retryText, "retryText");
            Intrinsics.checkNotNullParameter(retryCTA, "retryCTA");
            return new RetryAction(retryText, retryCTA);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RetryAction)) {
                return false;
            }
            RetryAction retryAction = (RetryAction) other;
            return Intrinsics.areEqual(this.retryText, retryAction.retryText) && Intrinsics.areEqual(this.retryCTA, retryAction.retryCTA);
        }

        @NotNull
        public final Function0<Unit> getRetryCTA() {
            return this.retryCTA;
        }

        @NotNull
        public final TextWithAccessibility getRetryText() {
            return this.retryText;
        }

        public int hashCode() {
            return (this.retryText.hashCode() * 31) + this.retryCTA.hashCode();
        }

        @NotNull
        public String toString() {
            return "RetryAction(retryText=" + this.retryText + ", retryCTA=" + this.retryCTA + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAWarningView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConfig$lambda$0$2$0(RetryAction retryAction) {
        retryAction.getRetryCTA().invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00fb  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Unit setConfig(@NotNull Config config) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(config, "config");
        this.binding.iconContainerCardView.setCardBackgroundColor(androidx.core.content.a.getColor(getContext(), config.getIconBackgroundColor()));
        this.binding.iconImageView.configure(new MAAssetView.MAAssetViewConfig(config.getRendererFactory(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        this.binding.iconImageView.drawAsset(config.getIcon());
        this.binding.warningTextView.setText(config.getMessage().getText());
        this.binding.warningAccessibilityView.setContentDescription(config.getMessage().getAccessibilityText().length() > 0 ? config.getMessage().getAccessibilityText() : config.getMessage().getText());
        this.binding.warningAccessibilityView.setImportantForAccessibility(config.isImportantForAccessibility() ? 1 : 2);
        this.binding.warningTextView.setTextAppearance(config.getMessageStyle());
        if (config.getApplyViewMargins()) {
            if (getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.height = -1;
                    marginLayoutParams.width = -2;
                    Resources resources = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    int iPx = ResourcesExtensionsKt.px(resources, config.getViewMargins().getLeftMargin());
                    Resources resources2 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                    int iPx2 = ResourcesExtensionsKt.px(resources2, config.getViewMargins().getTopMargin());
                    Resources resources3 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                    int iPx3 = ResourcesExtensionsKt.px(resources3, config.getViewMargins().getRightMargin());
                    Resources resources4 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                    marginLayoutParams.setMargins(iPx, iPx2, iPx3, ResourcesExtensionsKt.px(resources4, config.getViewMargins().getBottomMargin()));
                } else {
                    marginLayoutParams = null;
                }
            } else {
                marginLayoutParams = null;
            }
            setLayoutParams(marginLayoutParams);
        }
        final RetryAction retryAction = config.getRetryAction();
        if (retryAction == null) {
            return null;
        }
        this.binding.retryText.setVisibility(0);
        this.binding.retryText.setText(retryAction.getRetryText().getText());
        TextView textView = this.binding.retryText;
        Intrinsics.checkNotNullExpressionValue(textView, "retryText");
        ViewExtensionsKt.setOnDebouncedClickListener$default(textView, 0, new Function0() { // from class: com.disney.wdpro.ma.view_commons.views.a
            public final Object invoke() {
                return MAWarningView.setConfig$lambda$0$2$0(retryAction);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAWarningView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAWarningView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaWarningViewBinding maWarningViewBindingInflate = MaWarningViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(maWarningViewBindingInflate, "inflate(...)");
        this.binding = maWarningViewBindingInflate;
        r0.n0(maWarningViewBindingInflate.retryText, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.view_commons.views.MAWarningView.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
    }

    public /* synthetic */ MAWarningView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jo\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0005HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "iconColor", "", "iconBackgroundColor", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "applyViewMargins", "", "messageStyle", "isImportantForAccessibility", "retryAction", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;IILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;ZIZLcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getIconColor", "()I", "getIconBackgroundColor", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getApplyViewMargins", "()Z", "getMessageStyle", "getRetryAction", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$RetryAction;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {
        private final boolean applyViewMargins;

        @NotNull
        private final MAAssetType icon;
        private final int iconBackgroundColor;
        private final int iconColor;
        private final boolean isImportantForAccessibility;

        @NotNull
        private final TextWithAccessibility message;
        private final int messageStyle;

        @NotNull
        private final MAAssetTypeRendererFactory rendererFactory;

        @Nullable
        private final RetryAction retryAction;

        @NotNull
        private final ViewMargins viewMargins;

        public Config(@NotNull MAAssetType mAAssetType, int i, int i2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull ViewMargins viewMargins, boolean z, int i3, boolean z2, @Nullable RetryAction retryAction) {
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
            Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            this.icon = mAAssetType;
            this.iconColor = i;
            this.iconBackgroundColor = i2;
            this.message = textWithAccessibility;
            this.rendererFactory = mAAssetTypeRendererFactory;
            this.viewMargins = viewMargins;
            this.applyViewMargins = z;
            this.messageStyle = i3;
            this.isImportantForAccessibility = z2;
            this.retryAction = retryAction;
        }

        public static /* synthetic */ Config copy$default(Config config, MAAssetType mAAssetType, int i, int i2, TextWithAccessibility textWithAccessibility, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, ViewMargins viewMargins, boolean z, int i3, boolean z2, RetryAction retryAction, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                mAAssetType = config.icon;
            }
            if ((i4 & 2) != 0) {
                i = config.iconColor;
            }
            if ((i4 & 4) != 0) {
                i2 = config.iconBackgroundColor;
            }
            if ((i4 & 8) != 0) {
                textWithAccessibility = config.message;
            }
            if ((i4 & 16) != 0) {
                mAAssetTypeRendererFactory = config.rendererFactory;
            }
            if ((i4 & 32) != 0) {
                viewMargins = config.viewMargins;
            }
            if ((i4 & 64) != 0) {
                z = config.applyViewMargins;
            }
            if ((i4 & 128) != 0) {
                i3 = config.messageStyle;
            }
            if ((i4 & 256) != 0) {
                z2 = config.isImportantForAccessibility;
            }
            if ((i4 & 512) != 0) {
                retryAction = config.retryAction;
            }
            boolean z3 = z2;
            RetryAction retryAction2 = retryAction;
            boolean z4 = z;
            int i5 = i3;
            MAAssetTypeRendererFactory mAAssetTypeRendererFactory2 = mAAssetTypeRendererFactory;
            ViewMargins viewMargins2 = viewMargins;
            return config.copy(mAAssetType, i, i2, textWithAccessibility, mAAssetTypeRendererFactory2, viewMargins2, z4, i5, z3, retryAction2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final RetryAction getRetryAction() {
            return this.retryAction;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIconColor() {
            return this.iconColor;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getApplyViewMargins() {
            return this.applyViewMargins;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getMessageStyle() {
            return this.messageStyle;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getIsImportantForAccessibility() {
            return this.isImportantForAccessibility;
        }

        @NotNull
        public final Config copy(@NotNull MAAssetType icon, int iconColor, int iconBackgroundColor, @NotNull TextWithAccessibility message, @NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull ViewMargins viewMargins, boolean applyViewMargins, int messageStyle, boolean isImportantForAccessibility, @Nullable RetryAction retryAction) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            return new Config(icon, iconColor, iconBackgroundColor, message, rendererFactory, viewMargins, applyViewMargins, messageStyle, isImportantForAccessibility, retryAction);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.icon, config.icon) && this.iconColor == config.iconColor && this.iconBackgroundColor == config.iconBackgroundColor && Intrinsics.areEqual(this.message, config.message) && Intrinsics.areEqual(this.rendererFactory, config.rendererFactory) && Intrinsics.areEqual(this.viewMargins, config.viewMargins) && this.applyViewMargins == config.applyViewMargins && this.messageStyle == config.messageStyle && this.isImportantForAccessibility == config.isImportantForAccessibility && Intrinsics.areEqual(this.retryAction, config.retryAction);
        }

        public final boolean getApplyViewMargins() {
            return this.applyViewMargins;
        }

        @NotNull
        public final MAAssetType getIcon() {
            return this.icon;
        }

        public final int getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        public final int getIconColor() {
            return this.iconColor;
        }

        @NotNull
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        public final int getMessageStyle() {
            return this.messageStyle;
        }

        @NotNull
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        @Nullable
        public final RetryAction getRetryAction() {
            return this.retryAction;
        }

        @NotNull
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.icon.hashCode() * 31) + Integer.hashCode(this.iconColor)) * 31) + Integer.hashCode(this.iconBackgroundColor)) * 31) + this.message.hashCode()) * 31) + this.rendererFactory.hashCode()) * 31) + this.viewMargins.hashCode()) * 31) + Boolean.hashCode(this.applyViewMargins)) * 31) + Integer.hashCode(this.messageStyle)) * 31) + Boolean.hashCode(this.isImportantForAccessibility)) * 31;
            RetryAction retryAction = this.retryAction;
            return iHashCode + (retryAction == null ? 0 : retryAction.hashCode());
        }

        public final boolean isImportantForAccessibility() {
            return this.isImportantForAccessibility;
        }

        @NotNull
        public String toString() {
            return "Config(icon=" + this.icon + ", iconColor=" + this.iconColor + ", iconBackgroundColor=" + this.iconBackgroundColor + ", message=" + this.message + ", rendererFactory=" + this.rendererFactory + ", viewMargins=" + this.viewMargins + ", applyViewMargins=" + this.applyViewMargins + ", messageStyle=" + this.messageStyle + ", isImportantForAccessibility=" + this.isImportantForAccessibility + ", retryAction=" + this.retryAction + ")";
        }

        public /* synthetic */ Config(MAAssetType mAAssetType, int i, int i2, TextWithAccessibility textWithAccessibility, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, ViewMargins viewMargins, boolean z, int i3, boolean z2, RetryAction retryAction, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            ViewMargins viewMargins2;
            if ((i4 & 32) != 0) {
                int i5 = R.dimen.zero_dimen;
                viewMargins2 = new ViewMargins(i5, R.dimen.margin_normal, i5, i5);
            } else {
                viewMargins2 = viewMargins;
            }
            this(mAAssetType, i, i2, textWithAccessibility, mAAssetTypeRendererFactory, viewMargins2, (i4 & 64) != 0 ? true : z, (i4 & 128) != 0 ? R.style.TWDCFont_Light_B3_Hyperion900 : i3, (i4 & 256) != 0 ? false : z2, (i4 & 512) != 0 ? null : retryAction);
        }
    }
}
