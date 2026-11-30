package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J4\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderActionView;", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "layoutResId", "", "setActions", "", "dataModelPrimary", "Lcom/disney/wdpro/support/dashboard/CTA;", "dataModelSecondary", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "primaryAccessibility", "", "secondaryAccessibility", "removePaddingFromSecondaryAction", "makeSecondaryActionLeftAligned", "disableSecondaryButtonClick", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderActionView extends ActionsView {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommenderActionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void disableSecondaryButtonClick() {
        getTmpsubactsSecondary().setClickable(false);
    }

    @Override // com.disney.wdpro.support.dashboard.ActionsView
    public int layoutResId() {
        return h70.i.template_recommendar_actions;
    }

    public final void makeSecondaryActionLeftAligned() {
        ConstraintLayout.b layoutParams = getTmpsubactsSecondary().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        layoutParams.G = 0.0f;
    }

    public final void removePaddingFromSecondaryAction() {
        getTmpsubactsSecondary().setPadding(getTmpsubactsSecondary().getPaddingLeft(), 0, getTmpsubactsSecondary().getPaddingRight(), 0);
    }

    @Override // com.disney.wdpro.support.dashboard.ActionsView
    public void setActions(@Nullable CTA dataModelPrimary, @Nullable CTA dataModelSecondary, @NotNull ActionHandler actionHandler, boolean primaryAccessibility, boolean secondaryAccessibility) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        if (dataModelPrimary == null) {
            getTmpsubactsPrimary().setVisibility(8);
        } else {
            setupAction(getTmpsubactsPrimary(), dataModelPrimary, actionHandler);
        }
        if (dataModelSecondary == null) {
            getTmpsubactsSecondary().setVisibility(8);
        } else {
            setupAction(getTmpsubactsSecondary(), dataModelSecondary, actionHandler);
        }
    }

    public /* synthetic */ RecommenderActionView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
