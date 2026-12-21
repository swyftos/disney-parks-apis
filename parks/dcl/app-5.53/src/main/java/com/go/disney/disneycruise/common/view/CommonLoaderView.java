package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonLoaderView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CommonLoaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "", "isLoaderWheelCenter", "setLoaderConstraintCenter", "(Z)V", "", "text", "setLoaderText", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "common_loader_textView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "common_loader_progress_wheel", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "screen_loader_container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonLoaderView extends ConstraintLayout {
    private final ProgressWheel common_loader_progress_wheel;
    private final TextView common_loader_textView;
    private final ConstraintLayout screen_loader_container;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonLoaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_common_loader, (ViewGroup) this, true);
        this.common_loader_textView = (TextView) findViewById(R$id.common_loader_textView);
        this.common_loader_progress_wheel = findViewById(R$id.common_loader_progress_wheel);
        this.screen_loader_container = findViewById(R$id.screen_loader_container);
        readAttributes(attributeSet, 0);
    }

    public final void setLoaderText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.common_loader_textView.setText(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.CommonLoaderView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CommonLoaderView_isLoaderWheelCenter, false);
        typedArrayObtainStyledAttributes.recycle();
        setLoaderConstraintCenter(z);
    }

    private final void setLoaderConstraintCenter(boolean isLoaderWheelCenter) {
        if (isLoaderWheelCenter) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this);
            constraintSet.connect(this.screen_loader_container.getId(), 3, 0, 3);
            constraintSet.connect(this.screen_loader_container.getId(), 4, 0, 4);
            constraintSet.constrainHeight(this.screen_loader_container.getId(), 0);
            constraintSet.constrainDefaultHeight(this.screen_loader_container.getId(), 0);
            constraintSet.applyTo(this);
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(this.screen_loader_container);
            constraintSet2.connect(this.common_loader_progress_wheel.getId(), 4, 0, 4);
            constraintSet2.applyTo(this.screen_loader_container);
            this.common_loader_textView.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams = this.common_loader_progress_wheel.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        }
    }
}
