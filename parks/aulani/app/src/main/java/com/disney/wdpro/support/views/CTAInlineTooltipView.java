package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.CTAAdapter;
import com.disney.wdpro.support.anim.AnimationListenerAdapter;
import com.disney.wdpro.support.anim.ToolTipAnimMediator;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CTAInlineTooltipView extends LinearLayout implements CTAAdapter.CTATooltipListener {
    private CTAInlineTooltip ctaInlineTooltip;
    private TextView descriptionTooltipTextView;
    private float pivotX;
    private TextView titleTooltipTextView;
    private CardView tooltipArrow;
    private LinearLayout tooltipCtaContainer;

    public CTAInlineTooltipView(Context context) {
        super(context);
        this.pivotX = 0.5f;
        init();
    }

    public CTAInlineTooltipView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.pivotX = 0.5f;
        init();
    }

    public CTAInlineTooltipView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.pivotX = 0.5f;
        init();
    }

    public void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_cta_inline_tooltip, (ViewGroup) this, true);
        this.descriptionTooltipTextView = (TextView) findViewById(R.id.description_tooltip_text_view);
        this.titleTooltipTextView = (TextView) findViewById(R.id.title_tooltip_text_view);
        this.tooltipCtaContainer = (LinearLayout) findViewById(R.id.cta_tooltip_container);
        this.tooltipArrow = findViewById(R.id.tooltip_arrow);
        ((TextView) findViewById(R.id.close_inline_popup)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.CTAInlineTooltipView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m146xb85736cb(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$init$0$com-disney-wdpro-support-views-CTAInlineTooltipView, reason: not valid java name */
    /* synthetic */ void m146xb85736cb(View view) {
        onHideCtaTooltip();
    }

    @Override // com.disney.wdpro.support.adapter.CTAAdapter.CTATooltipListener
    public void onShowCtaTooltip(CTAInlineTooltip ctaInlineTooltip, int[] ctaCoordinates, int ctaWidth) {
        this.ctaInlineTooltip = ctaInlineTooltip;
        this.descriptionTooltipTextView.setText(ctaInlineTooltip.getInlineText());
        this.titleTooltipTextView.setText(ctaInlineTooltip.getInlineTitle());
        this.tooltipCtaContainer.setVisibility(0);
        putTooltipArrowAboveCta(ctaCoordinates[0], ctaWidth);
        calculatePivotForTooltipClosingAnimation(ctaCoordinates[0], ctaWidth);
        setAccessibility(ctaInlineTooltip);
    }

    private void setAccessibility(CTAInlineTooltip ctaInlineTooltip) {
        setContentDescription(getContext().getString(R.string.content_description_tooltip, ctaInlineTooltip.getInlineTitle(), ctaInlineTooltip.getInlineText()));
    }

    @Override // com.disney.wdpro.support.adapter.CTAAdapter.CTATooltipListener
    public void onHideCtaTooltip() {
        this.ctaInlineTooltip.saveTooltipDismissedFlag();
        ToolTipAnimMediator.with(this.tooltipCtaContainer).animateTooltip(this.pivotX, new AnimationListenerAdapter() { // from class: com.disney.wdpro.support.views.CTAInlineTooltipView.1
            @Override // com.disney.wdpro.support.anim.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                super.onAnimationEnd(animation);
                CTAInlineTooltipView.this.tooltipCtaContainer.setVisibility(8);
            }
        });
    }

    private void putTooltipArrowAboveCta(int x, int ctaWidth) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams();
        marginLayoutParams.leftMargin = (x + (ctaWidth / 2)) - getHalfArrowPosition();
        this.tooltipArrow.setLayoutParams(marginLayoutParams);
    }

    private void calculatePivotForTooltipClosingAnimation(int x, int ctaWidth) {
        this.pivotX = getHalfPositionOfCtaOnX(x, ctaWidth) / ViewUtil.getScreenWidth(getContext());
    }

    private int getHalfPositionOfCtaOnX(int x, int ctaWidth) {
        return x + ((ctaWidth / 2) - getHalfArrowPosition());
    }

    private int getHalfArrowPosition() {
        return ((ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams()).width / 2;
    }

    public void fadeOutTooltipArrow() {
        if (this.tooltipArrow.getVisibility() == 0) {
            ToolTipAnimMediator.with(this.tooltipArrow).fadeOutArrow(new AnimationListenerAdapter() { // from class: com.disney.wdpro.support.views.CTAInlineTooltipView.2
                @Override // com.disney.wdpro.support.anim.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    super.onAnimationEnd(animation);
                    CTAInlineTooltipView.this.tooltipArrow.setVisibility(4);
                }
            });
        }
    }
}
