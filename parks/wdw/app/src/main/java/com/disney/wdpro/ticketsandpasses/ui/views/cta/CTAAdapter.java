package com.disney.wdpro.ticketsandpasses.ui.views.cta;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.util.j;
import com.disney.wdpro.support.util.k;
import com.disney.wdpro.support.views.f;
import com.disney.wdpro.support.views.n;
import com.google.common.collect.q1;
import h80.c;
import h80.d;
import h80.g;
import h80.i;
import h80.l;
import java.util.List;

/* JADX INFO: loaded from: classes29.dex */
public class CTAAdapter extends RecyclerView.h<CTAViewHolder> {
    private static final int LEGACY_CTA = 1;
    private static final int MAX_VISIBLE_BUTTONS = 3;
    private static final long MINIMUM_INTERVAL_BETWEEN_CLICKS = 1000;
    private static final int PEPTASIA_CTA = 2;
    private List<CallToAction> callsToAction;
    private CTASection.CTAListener ctaListener;
    private CTATooltipListener ctaTooltipListener;
    private boolean isCTATooltipAlreadyShown;
    private RecyclerView recyclerView;

    public interface CTATooltipListener {
        void onHideCtaTooltip();

        void onShowCtaTooltip(f fVar, int[] iArr, int i);
    }

    public static class CTAViewHolder extends RecyclerView.g0 {
        TextView button;
        LinearLayout buttonContainer;
        TextView ctaText;
        TextView subtitleText;

        public CTAViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i.cta_section_button_layout, viewGroup, false));
            this.buttonContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(g.cta_button);
            this.button = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.finder_detail_icon_cta);
            this.ctaText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.finder_detail_text);
            this.subtitleText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.finder_detail_subtitle);
            this.ctaText.setTextSize(14.0f);
            TextView textView = this.button;
            textView.setTextColor(androidx.core.content.a.getColor(textView.getContext(), c.disney_actionable_blue));
        }
    }

    private static class DebouncedCTAClickListener extends n {
        private final CallToAction callToAction;
        private final CTASection.CTAListener ctaListener;

        public void onDebouncedClick(View view) {
            CTASection.CTAListener cTAListener = this.ctaListener;
            if (cTAListener != null) {
                cTAListener.onCallToActionClicked(this.callToAction);
            }
        }

        private DebouncedCTAClickListener(CTASection.CTAListener cTAListener, CallToAction callToAction) {
            super(CTAAdapter.MINIMUM_INTERVAL_BETWEEN_CLICKS);
            this.ctaListener = cTAListener;
            this.callToAction = callToAction;
        }
    }

    public CTAAdapter() {
        this.callsToAction = q1.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTooltip$0(View view, f fVar, CTAViewHolder cTAViewHolder) {
        this.ctaTooltipListener.onShowCtaTooltip(fVar, new int[]{(int) view.getX(), (int) view.getY()}, ((RecyclerView.g0) cTAViewHolder).itemView.getMeasuredWidth());
    }

    private void setupTooltip(CTAViewHolder cTAViewHolder, CallToAction callToAction) {
        if (this.isCTATooltipAlreadyShown || !(callToAction instanceof f)) {
            return;
        }
        f fVar = (f) callToAction;
        if (!fVar.a() || this.ctaTooltipListener == null) {
            return;
        }
        this.isCTATooltipAlreadyShown = true;
        showTooltip(cTAViewHolder, fVar);
    }

    private void showTooltip(final CTAViewHolder cTAViewHolder, final f fVar) {
        final View view = ((RecyclerView.g0) cTAViewHolder).itemView;
        view.post(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.cta.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showTooltip$0(view, fVar, cTAViewHolder);
            }
        });
    }

    public void addItems(List<? extends CallToAction> list) {
        this.callsToAction.clear();
        this.callsToAction.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.callsToAction.size();
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    public void setCtaListener(CTASection.CTAListener cTAListener) {
        this.ctaListener = cTAListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindViewHolder(CTAViewHolder cTAViewHolder, int i) {
        Object[] objArr;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context context = ((RecyclerView.g0) cTAViewHolder).itemView.getContext();
        CallToAction callToAction = this.callsToAction.get(i);
        cTAViewHolder.ctaText.setText(callToAction.text(context));
        TextView textView = cTAViewHolder.ctaText;
        textView.setTypeface(textView.getTypeface(), callToAction.isTextBold() ? 1 : 0);
        if (!callToAction.isEnabled()) {
            cTAViewHolder.button.setEnabled(false);
            cTAViewHolder.button.setTextColor(androidx.core.content.a.getColor(context, c.text_disabled));
            cTAViewHolder.ctaText.setEnabled(false);
            cTAViewHolder.ctaText.setTextColor(androidx.core.content.a.getColor(context, c.text_disabled));
        }
        if (TextUtils.isEmpty(callToAction.subtitle(context))) {
            cTAViewHolder.subtitleText.setVisibility(8);
        } else {
            cTAViewHolder.subtitleText.setText(callToAction.subtitle(context));
            TextView textView2 = cTAViewHolder.subtitleText;
            textView2.setTypeface(textView2.getTypeface(), callToAction.isSubtitleBold() ? 1 : 0);
            cTAViewHolder.subtitleText.setVisibility(0);
        }
        if (callToAction.iconString(context) != null) {
            cTAViewHolder.button.setVisibility(0);
            cTAViewHolder.button.setText(callToAction.iconString(context));
            cTAViewHolder.ctaText.setCompoundDrawables(null, null, null, null);
            cTAViewHolder.button.setOnTouchListener(new j(context, c.dark_blue_icon_tapped, c.disney_actionable_blue));
            objArr = 2;
        } else {
            cTAViewHolder.button.setVisibility(8);
            Drawable drawable = androidx.core.content.a.getDrawable(context, callToAction.iconResource());
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(d.cta_icon_size);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            cTAViewHolder.ctaText.setCompoundDrawables(null, drawable, null, null);
            cTAViewHolder.ctaText.setOnTouchListener(new k(drawable, androidx.core.content.a.getColor(context, c.disney_actionable_blue), androidx.core.content.a.getColor(context, c.dark_blue_icon_tapped)));
            objArr = 1;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(d.margin_normal) * 2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(d.margin_medium) * 2;
        int measuredWidth = this.callsToAction.size() <= 3 ? ((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / this.callsToAction.size()) - dimensionPixelSize3 : (((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / 3) - dimensionPixelSize3) - context.getResources().getDimensionPixelSize(d.margin_small);
        if (objArr == 2) {
            cTAViewHolder.button.setMinWidth(measuredWidth);
            cTAViewHolder.ctaText.setMaxWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cTAViewHolder.buttonContainer.getLayoutParams();
        } else {
            cTAViewHolder.ctaText.setMinWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cTAViewHolder.ctaText.getLayoutParams();
        }
        marginLayoutParams.setMargins(context.getResources().getDimensionPixelSize(d.margin_medium), marginLayoutParams.topMargin, context.getResources().getDimensionPixelSize(d.margin_medium), marginLayoutParams.bottomMargin);
        if (i == 0) {
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(d.margin_normal);
            if (this.callsToAction.size() <= 3) {
                dimensionPixelSize4 += context.getResources().getDimensionPixelSize(d.margin_medium);
            }
            marginLayoutParams.setMargins(dimensionPixelSize4, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        if (i == this.callsToAction.size() - 1) {
            int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(d.margin_normal);
            if (this.callsToAction.size() <= 3) {
                dimensionPixelSize5 += context.getResources().getDimensionPixelSize(d.margin_medium);
            }
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, dimensionPixelSize5, marginLayoutParams.bottomMargin);
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.m(callToAction.contentDescription(context)).j(i + 1, getItemCount()).k(l.accessibility_button_suffix);
        ((RecyclerView.g0) cTAViewHolder).itemView.setContentDescription(dVar.toString());
        n debouncedCTAClickListener = new DebouncedCTAClickListener(this.ctaListener, callToAction);
        cTAViewHolder.button.setOnClickListener(debouncedCTAClickListener);
        cTAViewHolder.ctaText.setOnClickListener(debouncedCTAClickListener);
        setupTooltip(cTAViewHolder, callToAction);
        cTAViewHolder.setIsRecyclable(false);
    }

    public CTAViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new CTAViewHolder(viewGroup);
    }

    public CTAAdapter(CTATooltipListener cTATooltipListener) {
        this.callsToAction = q1.i();
        this.ctaTooltipListener = cTATooltipListener;
        this.isCTATooltipAlreadyShown = false;
    }
}
