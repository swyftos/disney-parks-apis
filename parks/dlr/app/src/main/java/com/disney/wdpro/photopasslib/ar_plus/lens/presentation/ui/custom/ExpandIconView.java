package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/ExpandIconView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "expandText", "Landroid/widget/TextView;", "expandIcon", "Landroid/widget/ImageView;", "expandContent", "expandContainer", "isCounterRunning", "", "()Z", "setCounterRunning", "(Z)V", "counter", "Landroid/os/CountDownTimer;", "setUpView", "", "showMessage", "message", "", "hideMessage", "startCounter", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpandIconView extends ConstraintLayout {
    private static final long DURATION_ANIMATION = 500;
    private static final long ONE_SECOND = 1000;
    private static final long THREE_SECONDS = 3000;

    @NotNull
    private CountDownTimer counter;

    @NotNull
    private ConstraintLayout expandContainer;

    @NotNull
    private ConstraintLayout expandContent;

    @NotNull
    private ImageView expandIcon;

    @NotNull
    private TextView expandText;
    private boolean isCounterRunning;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExpandIconView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.counter = new CountDownTimer() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ExpandIconView$counter$1
            {
                super(ARPlusTutorialView.INITIAL_DELAY_BUBBLES, 1000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.this$0.hideMessage();
                this.this$0.setCounterRunning(false);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }
        };
        addView(LayoutInflater.from(context).inflate(R.layout.component_icon_expand, (ViewGroup) this, false));
        View viewFindViewById = findViewById(R.id.expand_component_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.expandText = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.expand_component_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.expandIcon = (ImageView) viewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.expand_component_content);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.expandContent = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.expand_component_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.expandContainer = constraintLayoutFindViewById2;
        setUpView();
    }

    private final void setUpView() {
        this.expandText.setTextAppearance(R.style.ArpAvenir);
    }

    private final void startCounter() {
        if (this.isCounterRunning) {
            this.counter.cancel();
            this.counter.start();
        } else {
            this.isCounterRunning = true;
            this.counter.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideMessage() {
        final int width = this.expandContent.getWidth();
        final int dimension = width - ((int) getResources().getDimension(R.dimen.expand_component_height));
        Animation animation = new Animation() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ExpandIconView$hideMessage$animation$1
            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                ConstraintLayout.b layoutParams = this.this$0.expandContent.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar = layoutParams;
                ((ViewGroup.MarginLayoutParams) bVar).width = (int) (width - (dimension * interpolatedTime));
                this.this$0.expandContent.setLayoutParams(bVar);
            }
        };
        animation.setDuration(500L);
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ExpandIconView$hideMessage$animation$2$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation p0) {
                this.this$0.expandContent.setVisibility(4);
                this.this$0.expandIcon.setBackgroundResource(R.drawable.bg_black_transparent);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation p0) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation p0) {
            }
        });
        this.expandContent.startAnimation(animation);
    }

    /* JADX INFO: renamed from: isCounterRunning, reason: from getter */
    public final boolean getIsCounterRunning() {
        return this.isCounterRunning;
    }

    public final void setCounterRunning(boolean z) {
        this.isCounterRunning = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.expandText.setText(message);
        r.g(this.expandContent, false, 0L, 3, (Object) null);
        ConstraintLayout.b layoutParams = this.expandContent.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).width = -2;
        this.expandContent.setLayoutParams(bVar);
        this.expandContent.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.scale_in_left));
        this.expandIcon.setBackgroundResource(0);
        startCounter();
    }
}
