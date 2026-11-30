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

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class CTAInlineTooltipView extends LinearLayout implements com.disney.wdpro.support.adapter.b.InterfaceC0002b {
    private f ctaInlineTooltip;
    private TextView descriptionTooltipTextView;
    private float pivotX;
    private TextView titleTooltipTextView;
    private CardView tooltipArrow;
    private LinearLayout tooltipCtaContainer;

    class a extends com.disney.wdpro.support.anim.a {
        a() {
        }

        @Override // com.disney.wdpro.support.anim.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            CTAInlineTooltipView.this.tooltipCtaContainer.setVisibility(8);
        }
    }

    class b extends com.disney.wdpro.support.anim.a {
        b() {
        }

        @Override // com.disney.wdpro.support.anim.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            CTAInlineTooltipView.this.tooltipArrow.setVisibility(4);
        }
    }

    public CTAInlineTooltipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pivotX = 0.5f;
        g();
    }

    private void d(int i, int i2) {
        this.pivotX = f(i, i2) / com.disney.wdpro.facility.flex.e0.m(getContext());
    }

    private int f(int i, int i2) {
        return i + ((i2 / 2) - getHalfArrowPosition());
    }

    private int getHalfArrowPosition() {
        return ((ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams()).width / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        i();
    }

    private void j(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams();
        marginLayoutParams.leftMargin = (i + (i2 / 2)) - getHalfArrowPosition();
        this.tooltipArrow.setLayoutParams(marginLayoutParams);
    }

    private void setAccessibility(f fVar) {
        setContentDescription(com.disney.wdpro.commons.utils.m.e(getContext().getString(h70.l.content_description_tooltip), new Object[]{fVar.b(), fVar.d()}));
    }

    public void e() {
        if (this.tooltipArrow.getVisibility() == 0) {
            com.disney.wdpro.support.anim.g.f(this.tooltipArrow).c(new b());
        }
    }

    public void g() {
        LayoutInflater.from(getContext()).inflate(h70.i.view_cta_inline_tooltip, (ViewGroup) this, true);
        this.descriptionTooltipTextView = (TextView) findViewById(h70.g.description_tooltip_text_view);
        this.titleTooltipTextView = (TextView) findViewById(h70.g.title_tooltip_text_view);
        this.tooltipCtaContainer = (LinearLayout) findViewById(h70.g.cta_tooltip_container);
        this.tooltipArrow = findViewById(h70.g.tooltip_arrow);
        ((TextView) findViewById(h70.g.close_inline_popup)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.h(view);
            }
        });
    }

    public void i() {
        this.ctaInlineTooltip.c();
        com.disney.wdpro.support.anim.g.f(this.tooltipCtaContainer).b(this.pivotX, new a());
    }

    @Override // com.disney.wdpro.support.adapter.b.InterfaceC0002b
    public void onShowCtaTooltip(f fVar, int[] iArr, int i) {
        this.ctaInlineTooltip = fVar;
        this.descriptionTooltipTextView.setText(fVar.d());
        this.titleTooltipTextView.setText(fVar.b());
        this.tooltipCtaContainer.setVisibility(0);
        j(iArr[0], i);
        d(iArr[0], i);
        setAccessibility(fVar);
    }
}
