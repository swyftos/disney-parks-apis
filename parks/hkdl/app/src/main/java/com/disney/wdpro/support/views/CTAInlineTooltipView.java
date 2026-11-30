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

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class CTAInlineTooltipView extends LinearLayout implements o70.b.InterfaceC0042b {
    private f ctaInlineTooltip;
    private TextView descriptionTooltipTextView;
    private float pivotX;
    private TextView titleTooltipTextView;
    private CardView tooltipArrow;
    private LinearLayout tooltipCtaContainer;

    class a extends p70.a {
        a() {
        }

        @Override // p70.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            CTAInlineTooltipView.this.tooltipCtaContainer.setVisibility(8);
        }
    }

    class b extends p70.a {
        b() {
        }

        @Override // p70.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            CTAInlineTooltipView.this.tooltipArrow.setVisibility(4);
        }
    }

    public CTAInlineTooltipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pivotX = 0.5f;
        h();
    }

    private void e(int i, int i2) {
        this.pivotX = g(i, i2) / v80.b0.m(getContext());
    }

    private int g(int i, int i2) {
        return i + ((i2 / 2) - getHalfArrowPosition());
    }

    private int getHalfArrowPosition() {
        return ((ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams()).width / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        j();
    }

    private void k(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams();
        marginLayoutParams.leftMargin = (i + (i2 / 2)) - getHalfArrowPosition();
        this.tooltipArrow.setLayoutParams(marginLayoutParams);
    }

    private void setAccessibility(f fVar) {
        setContentDescription(bp.m.e(getContext().getString(j70.l.content_description_tooltip), new Object[]{fVar.b(), fVar.d()}));
    }

    @Override // o70.b.InterfaceC0042b
    public void a(f fVar, int[] iArr, int i) {
        this.ctaInlineTooltip = fVar;
        this.descriptionTooltipTextView.setText(fVar.d());
        this.titleTooltipTextView.setText(fVar.b());
        this.tooltipCtaContainer.setVisibility(0);
        k(iArr[0], i);
        e(iArr[0], i);
        setAccessibility(fVar);
    }

    public void f() {
        if (this.tooltipArrow.getVisibility() == 0) {
            p70.g.f(this.tooltipArrow).c(new b());
        }
    }

    public void h() {
        LayoutInflater.from(getContext()).inflate(j70.i.view_cta_inline_tooltip, (ViewGroup) this, true);
        this.descriptionTooltipTextView = (TextView) findViewById(j70.g.description_tooltip_text_view);
        this.titleTooltipTextView = (TextView) findViewById(j70.g.title_tooltip_text_view);
        this.tooltipCtaContainer = (LinearLayout) findViewById(j70.g.cta_tooltip_container);
        this.tooltipArrow = findViewById(j70.g.tooltip_arrow);
        ((TextView) findViewById(j70.g.close_inline_popup)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.i(view);
            }
        });
    }

    public void j() {
        this.ctaInlineTooltip.c();
        p70.g.f(this.tooltipCtaContainer).b(this.pivotX, new a());
    }
}
