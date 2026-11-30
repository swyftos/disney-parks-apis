package com.disney.wdpro.ticketsandpasses.ui.views.cta;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.views.f;
import h70.i;
import h70.l;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class CTAInlineTooltipView extends LinearLayout implements CTAAdapter.CTATooltipListener {
    private f ctaInlineTooltip;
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

    private void calculatePivotForTooltipClosingAnimation(int i, int i2) {
        this.pivotX = getHalfPositionOfCtaOnX(i, i2) / e0.m(getContext());
    }

    private int getHalfArrowPosition() {
        return ((ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams()).width / 2;
    }

    private int getHalfPositionOfCtaOnX(int i, int i2) {
        return i + ((i2 / 2) - getHalfArrowPosition());
    }

    private void putTooltipArrowAboveCta(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams();
        marginLayoutParams.leftMargin = (i + (i2 / 2)) - getHalfArrowPosition();
        this.tooltipArrow.setLayoutParams(marginLayoutParams);
    }

    private void setAccessibility(f fVar) {
        setContentDescription(getContext().getString(l.content_description_tooltip, fVar.b(), fVar.d()));
    }

    public void fadeOutTooltipArrow() {
        if (this.tooltipArrow.getVisibility() == 0) {
            g.f(this.tooltipArrow).c(new com.disney.wdpro.support.anim.a() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAInlineTooltipView.3
                public void onAnimationEnd(Animation animation) {
                    super.onAnimationEnd(animation);
                    CTAInlineTooltipView.this.tooltipArrow.setVisibility(4);
                }
            });
        }
    }

    public void init() {
        LayoutInflater.from(getContext()).inflate(i.view_cta_inline_tooltip, (ViewGroup) this, true);
        this.descriptionTooltipTextView = (TextView) findViewById(h70.g.description_tooltip_text_view);
        this.titleTooltipTextView = (TextView) findViewById(h70.g.title_tooltip_text_view);
        this.tooltipCtaContainer = (LinearLayout) findViewById(h70.g.cta_tooltip_container);
        this.tooltipArrow = findViewById(h70.g.tooltip_arrow);
        ((TextView) findViewById(h70.g.close_inline_popup)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAInlineTooltipView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CTAInlineTooltipView.this.onHideCtaTooltip();
            }
        });
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAAdapter.CTATooltipListener
    public void onHideCtaTooltip() {
        this.ctaInlineTooltip.c();
        g.f(this.tooltipCtaContainer).b(this.pivotX, new com.disney.wdpro.support.anim.a() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAInlineTooltipView.2
            public void onAnimationEnd(Animation animation) {
                super.onAnimationEnd(animation);
                CTAInlineTooltipView.this.tooltipCtaContainer.setVisibility(8);
            }
        });
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.views.cta.CTAAdapter.CTATooltipListener
    public void onShowCtaTooltip(f fVar, int[] iArr, int i) {
        this.ctaInlineTooltip = fVar;
        this.descriptionTooltipTextView.setText(fVar.d());
        this.titleTooltipTextView.setText(fVar.b());
        this.tooltipCtaContainer.setVisibility(0);
        putTooltipArrowAboveCta(iArr[0], i);
        calculatePivotForTooltipClosingAnimation(iArr[0], i);
        setAccessibility(fVar);
    }

    public CTAInlineTooltipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pivotX = 0.5f;
        init();
    }

    public CTAInlineTooltipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pivotX = 0.5f;
        init();
    }
}
