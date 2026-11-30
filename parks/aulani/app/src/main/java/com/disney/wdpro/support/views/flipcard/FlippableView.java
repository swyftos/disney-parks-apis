package com.disney.wdpro.support.views.flipcard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.animation.FlipCardAnimationUtils;
import com.disney.wdpro.support.views.flipcard.interfaces.Flippable;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class FlippableView extends FrameLayout {
    protected int backLayoutId;
    protected Flippable backView;
    private FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;
    protected int frontLayoutId;
    protected Flippable frontView;
    private FlipCardListener listener;

    public interface FlipCardListener {
        void onBackCardFlipped();

        void onFrontCardFlipped();
    }

    /* JADX INFO: renamed from: lambda$new$0$com-disney-wdpro-support-views-flipcard-FlippableView, reason: not valid java name */
    /* synthetic */ void m163x9920b534(View view, FlipCardAnimationUtils.CurrentVisibleSide currentVisibleSide) {
        if (this.listener != null) {
            if (this.frontView.getView().getVisibility() == 0) {
                this.listener.onFrontCardFlipped();
            } else {
                this.listener.onBackCardFlipped();
            }
        }
    }

    public FlippableView(Context context) {
        this(context, null);
    }

    public FlippableView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FlippableView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.flippedViewVisibilityNotifier = new FlipCardAnimationUtils.FlippedViewVisibilityNotifier() { // from class: com.disney.wdpro.support.views.flipcard.FlippableView$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.util.animation.FlipCardAnimationUtils.FlippedViewVisibilityNotifier
            public final void onViewVisibilityChanged(View view, FlipCardAnimationUtils.CurrentVisibleSide currentVisibleSide) {
                this.f$0.m163x9920b534(view, currentVisibleSide);
            }
        };
        init(context, attrs);
        inflateView();
    }

    private void inflateView() {
        if (this.frontLayoutId == -1 || this.backLayoutId == -1) {
            return;
        }
        addCardViews(new BaseCard(getContext(), this.frontLayoutId), new BaseCard(getContext(), this.backLayoutId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View viewFindViewById = findViewById(R.id.flippable_front_card);
        View viewFindViewById2 = findViewById(R.id.flippable_back_card);
        if (isFlippable(viewFindViewById) && isFlippable(viewFindViewById2)) {
            this.frontView = (Flippable) viewFindViewById;
            this.backView = (Flippable) viewFindViewById2;
            initListeners();
        }
    }

    public boolean isFlippable(View view) {
        return view instanceof Flippable;
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.FlippableView, 0, 0);
        try {
            this.frontLayoutId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FlippableView_front_layout, -1);
            this.backLayoutId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FlippableView_back_layout, -1);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void rotateCard() {
        Flippable flippable = this.frontView;
        if (flippable == null || this.backView == null) {
            return;
        }
        new FlipCardAnimationUtils(this.flippedViewVisibilityNotifier).flipCard(0.0f, flippable.getView().getVisibility() == 0 ? 90.0f : -90.0f, this);
    }

    public void addCardViews(Flippable frontView, Flippable backView) {
        this.frontView = frontView;
        this.backView = backView;
        removeAllViews();
        this.frontView.getView().setVisibility(0);
        addView(frontView.getView());
        this.backView.getView().setVisibility(8);
        addView(backView.getView());
        initListeners();
    }

    private void initListeners() {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.views.flipcard.FlippableView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m162x4375724(view);
            }
        };
        this.frontView.getRotationView().setOnClickListener(onClickListener);
        this.backView.getRotationView().setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: lambda$initListeners$1$com-disney-wdpro-support-views-flipcard-FlippableView, reason: not valid java name */
    /* synthetic */ void m162x4375724(View view) {
        rotateCard();
    }

    public void setRotationListener(FlipCardListener listener) {
        this.listener = listener;
    }
}
