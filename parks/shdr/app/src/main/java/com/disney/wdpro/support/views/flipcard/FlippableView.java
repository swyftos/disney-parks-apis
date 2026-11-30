package com.disney.wdpro.support.views.flipcard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.annimations.FlipCardAnimationUtils;
import com.disney.wdpro.support.views.flipcard.interfaces.Flippable;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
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

    public FlippableView(Context context) {
        this(context, null);
    }

    public FlippableView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlippableView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.flippedViewVisibilityNotifier = new FlipCardAnimationUtils.FlippedViewVisibilityNotifier() { // from class: com.disney.wdpro.support.views.flipcard.FlippableView.1
            @Override // com.disney.wdpro.support.util.annimations.FlipCardAnimationUtils.FlippedViewVisibilityNotifier
            public void onViewVisibilityChanged(View view, FlipCardAnimationUtils.CurrentVisibleSide currentVisibleSide) {
                if (FlippableView.this.listener != null) {
                    if (FlippableView.this.frontView.getView().getVisibility() == 0) {
                        FlippableView.this.listener.onFrontCardFlipped();
                    } else {
                        FlippableView.this.listener.onBackCardFlipped();
                    }
                }
            }
        };
        init(context, attributeSet);
        inflateView();
    }

    private void inflateView() {
        if (this.frontLayoutId == -1 || this.backLayoutId == -1) {
            return;
        }
        addCardViews(new BaseCard(getContext(), this.frontLayoutId), new BaseCard(getContext(), this.backLayoutId));
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlippableView, 0, 0);
        try {
            this.frontLayoutId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FlippableView_front_layout, -1);
            this.backLayoutId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FlippableView_back_layout, -1);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initListeners() {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.views.flipcard.FlippableView.2
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                FlippableView.this.rotateCard();
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.frontView.getRotationView().setOnClickListener(onClickListener);
        this.backView.getRotationView().setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateCard() {
        if (this.frontView == null || this.backView == null) {
            return;
        }
        new FlipCardAnimationUtils(this.flippedViewVisibilityNotifier).flipCard(0.0f, 90.0f, this);
    }

    public void addCardViews(Flippable flippable, Flippable flippable2) {
        this.frontView = flippable;
        this.backView = flippable2;
        removeAllViews();
        this.frontView.getView().setVisibility(0);
        addView(flippable.getView());
        this.backView.getView().setVisibility(8);
        addView(flippable2.getView());
        initListeners();
    }

    public boolean isFlippable(View view) {
        return view != null && (view instanceof Flippable);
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

    public void setRotationListener(FlipCardListener flipCardListener) {
        this.listener = flipCardListener;
    }
}
