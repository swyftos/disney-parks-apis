package com.disney.wdpro.ma.ui.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.ui.databinding.MaLayoutDrawableSpecButtonBinding;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MADrawableSpecButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J/\u0010&\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config$IconConfig;", "iconConfig", "", "setUpIcon", "(Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config$IconConfig;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "setIcon", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textConfig", "setTextStyle", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setButtonBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "showBtnIcon", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "", "getText", "()Ljava/lang/String;", "left", "top", "right", "bottom", "setPadding", "(IIII)V", "Lcom/disney/wdpro/ma/ui/databinding/MaLayoutDrawableSpecButtonBinding;", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaLayoutDrawableSpecButtonBinding;", "iconAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMADrawableSpecButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADrawableSpecButton.kt\ncom/disney/wdpro/ma/ui/views/MADrawableSpecButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
public final class MADrawableSpecButton extends FrameLayout implements MAViewAccessibilityExtensions {
    private MaLayoutDrawableSpecButtonBinding binding;
    private MAAssetType iconAssetType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MADrawableSpecButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MADrawableSpecButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MADrawableSpecButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaLayoutDrawableSpecButtonBinding maLayoutDrawableSpecButtonBindingInflate = MaLayoutDrawableSpecButtonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maLayoutDrawableSpecButtonBindingInflate, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = maLayoutDrawableSpecButtonBindingInflate;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(true);
        setFocusable(true);
    }

    private final void setUpIcon(MADrawableSpecButton$Config$IconConfig iconConfig) {
        throw null;
    }

    private final void setIcon(MAAssetType assetType) throws MAAssetView.MARendererFactoryNotSetException {
        this.iconAssetType = assetType;
        showBtnIcon(assetType);
    }

    /* JADX INFO: renamed from: getIcon, reason: from getter */
    public final MAAssetType getIconAssetType() {
        return this.iconAssetType;
    }

    private final void setTextStyle(MATextStyleConfig textConfig) {
        setContentDescription(textConfig.getTextWithAccessibility().getAccessibilityText());
        this.binding.buttonText.setText(textConfig.getTextWithAccessibility().getText());
        Integer textStyle = textConfig.getTextStyle();
        if (textStyle != null) {
            TextView textView = this.binding.buttonText;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.buttonText");
            textView.setTextAppearance(textStyle.intValue());
        }
    }

    public final String getText() {
        return this.binding.buttonText.getText().toString();
    }

    private final void setButtonBackgroundDrawable(Drawable drawable) {
        this.binding.widgetsContainerCl.setBackground(drawable);
    }

    private final void showBtnIcon(MAAssetType assetType) throws MAAssetView.MARendererFactoryNotSetException {
        this.binding.buttonIcon.setVisibility(0);
        this.binding.buttonIcon.drawAsset(assetType);
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        this.binding.widgetsContainerCl.setPadding(left, top, right, bottom);
    }
}
