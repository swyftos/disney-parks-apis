package com.disney.wdpro.sag.tutorial.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.databinding.ScanAndGoTutorialDotsIndicatorBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/view/ScanAndGoTutorialDotIndicator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/sag/databinding/ScanAndGoTutorialDotsIndicatorBinding;", "setActiveDot", "", "position", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoTutorialDotIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoTutorialDotIndicator.kt\ncom/disney/wdpro/sag/tutorial/view/ScanAndGoTutorialDotIndicator\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,50:1\n62#2,4:51\n*S KotlinDebug\n*F\n+ 1 ScanAndGoTutorialDotIndicator.kt\ncom/disney/wdpro/sag/tutorial/view/ScanAndGoTutorialDotIndicator\n*L\n33#1:51,4\n*E\n"})
public final class ScanAndGoTutorialDotIndicator extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private ScanAndGoTutorialDotsIndicatorBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScanAndGoTutorialDotIndicator(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setActiveDot(int position) {
        ConstraintLayout constraintLayout = this.binding.sagDotsContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "sagDotsContainer");
        int childCount = constraintLayout.getChildCount();
        int i = 0;
        while (i < childCount) {
            constraintLayout.getChildAt(i).setBackground(i == position ? h.f(getResources(), R.drawable.scanngo_tutorial_active_dot_indicator, getContext().getTheme()) : h.f(getResources(), R.drawable.scanngo_tutorial_default_dot_indicator, getContext().getTheme()));
            i++;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScanAndGoTutorialDotIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ScanAndGoTutorialDotIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ScanAndGoTutorialDotsIndicatorBinding scanAndGoTutorialDotsIndicatorBindingInflate = ScanAndGoTutorialDotsIndicatorBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(scanAndGoTutorialDotsIndicatorBindingInflate, "inflate(...)");
        this.binding = scanAndGoTutorialDotsIndicatorBindingInflate;
    }

    public /* synthetic */ ScanAndGoTutorialDotIndicator(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
