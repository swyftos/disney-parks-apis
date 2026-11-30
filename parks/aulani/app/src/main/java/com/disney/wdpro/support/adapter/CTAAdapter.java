package com.disney.wdpro.support.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.util.CtaOnTouchListener;
import com.disney.wdpro.support.util.DrawableColorFilterSwitcher;
import com.disney.wdpro.support.views.CTAInlineTooltip;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CTAAdapter extends RecyclerView.Adapter<CTAViewHolder> {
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

        void onShowCtaTooltip(CTAInlineTooltip ctaInlineTooltip, int[] ctaCoordinates, int ctaWidth);
    }

    public CTAAdapter() {
        this.callsToAction = Lists.newArrayList();
    }

    public CTAAdapter(CTATooltipListener ctaTooltipListener) {
        this.callsToAction = Lists.newArrayList();
        this.ctaTooltipListener = ctaTooltipListener;
        this.isCTATooltipAlreadyShown = false;
    }

    public CTAViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new CTAViewHolder(parent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindViewHolder(CTAViewHolder cTAViewHolder, int i) {
        Object[] objArr;
        int measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context context = cTAViewHolder.itemView.getContext();
        CallToAction callToAction = this.callsToAction.get(i);
        cTAViewHolder.ctaText.setText(callToAction.text(context));
        cTAViewHolder.ctaText.setTypeface(cTAViewHolder.ctaText.getTypeface(), callToAction.isTextBold() ? 1 : 0);
        if (TextUtils.isEmpty(callToAction.subtitle(context))) {
            cTAViewHolder.subtitleText.setVisibility(8);
        } else {
            cTAViewHolder.subtitleText.setText(callToAction.subtitle(context));
            cTAViewHolder.subtitleText.setTypeface(cTAViewHolder.subtitleText.getTypeface(), callToAction.isSubtitleBold() ? 1 : 0);
            cTAViewHolder.subtitleText.setVisibility(0);
        }
        if (callToAction.iconString(context) != null) {
            cTAViewHolder.button.setVisibility(0);
            cTAViewHolder.button.setText(callToAction.iconString(context));
            cTAViewHolder.ctaText.setCompoundDrawables(null, null, null, null);
            cTAViewHolder.button.setOnTouchListener(new CtaOnTouchListener(context, R.color.dark_blue_icon_tapped, R.color.icon_default_color));
            objArr = 2;
        } else {
            cTAViewHolder.button.setVisibility(8);
            Drawable drawable = ContextCompat.getDrawable(context, callToAction.iconResource());
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cta_icon_size);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            cTAViewHolder.ctaText.setCompoundDrawables(null, drawable, null, null);
            cTAViewHolder.ctaText.setOnTouchListener(new DrawableColorFilterSwitcher(drawable, ContextCompat.getColor(context, R.color.icon_default_color), ContextCompat.getColor(context, R.color.dark_blue_icon_tapped)));
            objArr = 1;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.margin_normal) * 2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.margin_medium) * 2;
        if (this.callsToAction.size() <= 3) {
            measuredWidth = ((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / this.callsToAction.size()) - dimensionPixelSize3;
        } else {
            measuredWidth = (((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / 3) - dimensionPixelSize3) - context.getResources().getDimensionPixelSize(R.dimen.margin_small);
        }
        if (objArr == 2) {
            cTAViewHolder.button.setMinWidth(measuredWidth);
            cTAViewHolder.ctaText.setMaxWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cTAViewHolder.buttonContainer.getLayoutParams();
        } else {
            cTAViewHolder.ctaText.setMinWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cTAViewHolder.ctaText.getLayoutParams();
        }
        marginLayoutParams.setMargins(context.getResources().getDimensionPixelSize(R.dimen.margin_medium), marginLayoutParams.topMargin, context.getResources().getDimensionPixelSize(R.dimen.margin_medium), marginLayoutParams.bottomMargin);
        if (i == 0) {
            setMarginToFirstCTA(context, marginLayoutParams, this.callsToAction);
        }
        if (i == this.callsToAction.size() - 1) {
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.margin_normal);
            if (this.callsToAction.size() <= 3) {
                dimensionPixelSize4 += context.getResources().getDimensionPixelSize(R.dimen.margin_medium);
            }
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, dimensionPixelSize4, marginLayoutParams.bottomMargin);
        }
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(context);
        contentDescriptionBuilder.appendWithSeparator(callToAction.contentDescription(context)).appendPosition(i + 1, getItemCount()).appendWithSeparator(R.string.accessibility_button_suffix);
        cTAViewHolder.itemView.setContentDescription(contentDescriptionBuilder.toString());
        DebouncedCTAClickListener debouncedCTAClickListener = new DebouncedCTAClickListener(this.ctaListener, callToAction);
        cTAViewHolder.button.setOnClickListener(debouncedCTAClickListener);
        cTAViewHolder.ctaText.setOnClickListener(debouncedCTAClickListener);
        setupTooltip(cTAViewHolder, callToAction);
        cTAViewHolder.setIsRecyclable(false);
    }

    public int getItemCount() {
        return this.callsToAction.size();
    }

    public void addItems(List<? extends CallToAction> callToActionList) {
        this.callsToAction.clear();
        this.callsToAction.addAll(callToActionList);
        notifyDataSetChanged();
    }

    public void setCtaListener(CTASection.CTAListener ctaListener) {
        this.ctaListener = ctaListener;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    public static class CTAViewHolder extends RecyclerView.ViewHolder {
        TextView button;
        LinearLayout buttonContainer;
        TextView ctaText;
        TextView subtitleText;

        public CTAViewHolder(ViewGroup itemView) {
            super(LayoutInflater.from(itemView.getContext()).inflate(R.layout.cta_section_button_layout, itemView, false));
            this.buttonContainer = (LinearLayout) this.itemView.findViewById(R.id.cta_button);
            this.button = (TextView) this.itemView.findViewById(R.id.finder_detail_icon_cta);
            this.ctaText = (TextView) this.itemView.findViewById(R.id.finder_detail_text);
            this.subtitleText = (TextView) this.itemView.findViewById(R.id.finder_detail_subtitle);
        }
    }

    private static class DebouncedCTAClickListener extends DebouncedOnClickListener {
        private final CallToAction callToAction;
        private final CTASection.CTAListener ctaListener;

        private DebouncedCTAClickListener(CTASection.CTAListener ctaListener, CallToAction callToAction) {
            super(1000L);
            this.ctaListener = ctaListener;
            this.callToAction = callToAction;
        }

        @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
        public void onDebouncedClick(View v) {
            CTASection.CTAListener cTAListener = this.ctaListener;
            if (cTAListener != null) {
                cTAListener.onCallToActionClicked(this.callToAction);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupTooltip(final CTAViewHolder ctaViewHolder, CallToAction callToAction) {
        if (this.isCTATooltipAlreadyShown || !(callToAction instanceof CTAInlineTooltip)) {
            return;
        }
        CTAInlineTooltip cTAInlineTooltip = (CTAInlineTooltip) callToAction;
        if (!cTAInlineTooltip.shouldShowInlineTooltip() || this.ctaTooltipListener == null) {
            return;
        }
        this.isCTATooltipAlreadyShown = true;
        showTooltip(ctaViewHolder, cTAInlineTooltip);
    }

    private void showTooltip(final CTAViewHolder ctaViewHolder, final CTAInlineTooltip ctaInlineTooltip) {
        final View view = ctaViewHolder.itemView;
        view.post(new Runnable() { // from class: com.disney.wdpro.support.adapter.CTAAdapter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m26lambda$showTooltip$0$comdisneywdprosupportadapterCTAAdapter(view, ctaInlineTooltip, ctaViewHolder);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showTooltip$0$com-disney-wdpro-support-adapter-CTAAdapter, reason: not valid java name */
    /* synthetic */ void m26lambda$showTooltip$0$comdisneywdprosupportadapterCTAAdapter(View view, CTAInlineTooltip cTAInlineTooltip, CTAViewHolder cTAViewHolder) {
        this.ctaTooltipListener.onShowCtaTooltip(cTAInlineTooltip, new int[]{(int) view.getX(), (int) view.getY()}, cTAViewHolder.itemView.getMeasuredWidth());
    }

    private void setMarginToFirstCTA(Context context, ViewGroup.MarginLayoutParams layoutParams, List<CallToAction> callsToAction) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.margin_normal);
        if (callsToAction.size() <= 3) {
            dimensionPixelSize += context.getResources().getDimensionPixelSize(R.dimen.margin_medium);
        }
        layoutParams.setMargins(dimensionPixelSize, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
    }
}
