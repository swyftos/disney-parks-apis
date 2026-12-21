package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CTAInlineTooltipView extends LinearLayout {
    private TextView descriptionTooltipTextView;
    private float pivotX;
    private TextView titleTooltipTextView;
    private CardView tooltipArrow;
    private LinearLayout tooltipCtaContainer;

    public CTAInlineTooltipView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.pivotX = 0.5f;
        init();
    }

    public void init() {
        LayoutInflater.from(getContext()).inflate(R$layout.view_cta_inline_tooltip, (ViewGroup) this, true);
        this.descriptionTooltipTextView = (TextView) findViewById(R$id.description_tooltip_text_view);
        this.titleTooltipTextView = (TextView) findViewById(R$id.title_tooltip_text_view);
        this.tooltipCtaContainer = (LinearLayout) findViewById(R$id.cta_tooltip_container);
        this.tooltipArrow = findViewById(R$id.tooltip_arrow);
        ((TextView) findViewById(R$id.close_inline_popup)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.CTAInlineTooltipView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$init$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view) {
        onHideCtaTooltip();
    }

    private void setAccessibility(CTAInlineTooltip ctaInlineTooltip) {
        setContentDescription(GlueTextUtilKt.asGlueTextFormatted(getContext().getString(R$string.content_description_tooltip), ctaInlineTooltip.getInlineTitle(), ctaInlineTooltip.getInlineText()));
    }

    public void onHideCtaTooltip() {
        throw null;
    }

    private int getHalfArrowPosition() {
        return ((ViewGroup.MarginLayoutParams) this.tooltipArrow.getLayoutParams()).width / 2;
    }
}
