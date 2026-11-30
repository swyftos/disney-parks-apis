package com.disney.wdpro.ma.orion.ui.common.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import androidx.core.view.r0;
import com.disney.wdpro.ma.orion.ui.databinding.OrionMoveToTopLayoutBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.android.material.card.MaterialCardView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\rJ\u0006\u0010\u0014\u001a\u00020\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/views/OrionFabView;", "Lcom/google/android/material/card/MaterialCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionMoveToTopLayoutBinding;", "setText", "", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "setDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "show", "hide", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFabView extends MaterialCardView {
    private static final long ANIMATION_DURATION = 350;

    @NotNull
    private final OrionMoveToTopLayoutBinding binding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionFabView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void hide$lambda$0(OrionFabView orionFabView) {
        orionFabView.setVisibility(8);
        orionFabView.setAlpha(0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hide() {
        animate().alpha(0.0f).setDuration(ANIMATION_DURATION).withEndAction(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.common.views.c
            @Override // java.lang.Runnable
            public final void run() {
                OrionFabView.hide$lambda$0(this.a);
            }
        }).start();
    }

    public final void setDrawable(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.binding.fabIconImageView.setImageDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setText(@NotNull TextWithAccessibility text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.binding.fabText.setText(text.getText());
        setContentDescription(text.getAccessibilityText());
        r0.n0(this, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.common.views.OrionFabView.setText.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void show() {
        setVisibility(0);
        animate().alpha(1.0f).setDuration(ANIMATION_DURATION).withEndAction(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.common.views.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.setAlpha(1.0f);
            }
        }).start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionFabView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrionFabView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrionMoveToTopLayoutBinding orionMoveToTopLayoutBindingInflate = OrionMoveToTopLayoutBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(orionMoveToTopLayoutBindingInflate, "inflate(...)");
        this.binding = orionMoveToTopLayoutBindingInflate;
    }

    public /* synthetic */ OrionFabView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
