package com.disney.wdpro.support.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.k;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.f;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.views.n;
import com.google.common.collect.q1;
import h80.g;
import h80.i;
import h80.l;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class b extends RecyclerView.h<c> {
    private static final int LEGACY_CTA = 1;
    private static final int MAX_VISIBLE_BUTTONS = 3;
    private static final long MINIMUM_INTERVAL_BETWEEN_CLICKS = 1000;
    private static final int PEPTASIA_CTA = 2;
    private CTASection.c ctaListener;
    private InterfaceC0002b ctaTooltipListener;
    private RecyclerView recyclerView;
    private List<j> callsToAction = q1.i();
    private boolean isCTATooltipAlreadyShown = false;

    class a implements Runnable {
        final /* synthetic */ j val$callToAction;
        final /* synthetic */ Context val$context;
        final /* synthetic */ c val$holder;

        a(c cVar, j jVar, Context context) {
            this.val$holder = cVar;
            this.val$callToAction = jVar;
            this.val$context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$holder.ctaText.setText(this.val$callToAction.text(this.val$context));
            TextView textView = this.val$holder.ctaText;
            textView.setTypeface(textView.getTypeface(), this.val$callToAction.isTextBold() ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.adapter.b$b, reason: collision with other inner class name */
    public interface InterfaceC0002b {
        void onShowCtaTooltip(f fVar, int[] iArr, int i);
    }

    public static class c extends RecyclerView.g0 {
        TextView button;
        LinearLayout buttonContainer;
        TextView ctaText;
        TextView subtitleText;

        public c(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i.cta_section_button_layout, viewGroup, false));
            this.buttonContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(g.cta_button);
            this.button = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.finder_detail_icon_cta);
            this.ctaText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.finder_detail_text);
            this.subtitleText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.finder_detail_subtitle);
        }
    }

    private static class d extends n {
        private final j callToAction;
        private final CTASection.c ctaListener;

        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View view) {
            CTASection.c cVar = this.ctaListener;
            if (cVar != null) {
                cVar.onCallToActionClicked(this.callToAction);
            }
        }

        private d(CTASection.c cVar, j jVar) {
            super(1000L);
            this.ctaListener = cVar;
            this.callToAction = jVar;
        }
    }

    public b(InterfaceC0002b interfaceC0002b) {
        this.ctaTooltipListener = interfaceC0002b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(View view, f fVar, c cVar) {
        this.ctaTooltipListener.onShowCtaTooltip(fVar, new int[]{(int) view.getX(), (int) view.getY()}, ((RecyclerView.g0) cVar).itemView.getMeasuredWidth());
    }

    private void g0(Context context, ViewGroup.MarginLayoutParams marginLayoutParams, List<j> list) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(h80.d.margin_normal);
        if (list.size() <= 3) {
            dimensionPixelSize += context.getResources().getDimensionPixelSize(h80.d.margin_medium);
        }
        marginLayoutParams.setMargins(dimensionPixelSize, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h0(c cVar, j jVar) {
        if (this.isCTATooltipAlreadyShown || !(jVar instanceof f)) {
            return;
        }
        f fVar = (f) jVar;
        if (!fVar.a() || this.ctaTooltipListener == null) {
            return;
        }
        this.isCTATooltipAlreadyShown = true;
        i0(cVar, fVar);
    }

    private void i0(final c cVar, final f fVar) {
        final View view = ((RecyclerView.g0) cVar).itemView;
        view.post(new Runnable() { // from class: com.disney.wdpro.support.adapter.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c0(view, fVar, cVar);
            }
        });
    }

    public void addItems(List<? extends j> list) {
        this.callsToAction.clear();
        this.callsToAction.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i) {
        Object[] objArr;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context context = ((RecyclerView.g0) cVar).itemView.getContext();
        j jVar = this.callsToAction.get(i);
        if (this.callsToAction.size() <= 3) {
            cVar.ctaText.setText(jVar.text(context));
            TextView textView = cVar.ctaText;
            textView.setTypeface(textView.getTypeface(), jVar.isTextBold() ? 1 : 0);
        } else {
            cVar.ctaText.post(new a(cVar, jVar, context));
        }
        if (TextUtils.isEmpty(jVar.subtitle(context))) {
            cVar.subtitleText.setVisibility(8);
        } else {
            cVar.subtitleText.setText(jVar.subtitle(context));
            TextView textView2 = cVar.subtitleText;
            textView2.setTypeface(textView2.getTypeface(), jVar.isSubtitleBold() ? 1 : 0);
            cVar.subtitleText.setVisibility(0);
        }
        if (jVar.iconString(context) != null) {
            cVar.button.setVisibility(0);
            cVar.button.setText(jVar.iconString(context));
            cVar.ctaText.setCompoundDrawables(null, null, null, null);
            cVar.button.setTextColor(androidx.core.content.a.getColorStateList(context, h80.c.cta_icon_text_color));
            objArr = 2;
        } else {
            cVar.button.setVisibility(8);
            Drawable drawable = androidx.core.content.a.getDrawable(context, jVar.iconResource());
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(h80.d.cta_icon_size);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            cVar.ctaText.setCompoundDrawables(null, drawable, null, null);
            cVar.ctaText.setOnTouchListener(new k(drawable, androidx.core.content.a.getColor(context, h80.c.icon_default_color), androidx.core.content.a.getColor(context, h80.c.dark_blue_icon_tapped)));
            objArr = 1;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(h80.d.margin_normal) * 2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(h80.d.margin_medium) * 2;
        int measuredWidth = this.callsToAction.size() <= 3 ? ((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / this.callsToAction.size()) - dimensionPixelSize3 : (((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / 3) - dimensionPixelSize3) - context.getResources().getDimensionPixelSize(h80.d.margin_small);
        if (objArr == 2) {
            cVar.button.setMinWidth(measuredWidth);
            cVar.ctaText.setMaxWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.buttonContainer.getLayoutParams();
        } else {
            cVar.ctaText.setMinWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.ctaText.getLayoutParams();
        }
        marginLayoutParams.setMargins(context.getResources().getDimensionPixelSize(h80.d.margin_medium), marginLayoutParams.topMargin, context.getResources().getDimensionPixelSize(h80.d.margin_medium), marginLayoutParams.bottomMargin);
        if (i == 0) {
            g0(context, marginLayoutParams, this.callsToAction);
        }
        if (i == this.callsToAction.size() - 1) {
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(h80.d.margin_normal);
            if (this.callsToAction.size() <= 3) {
                dimensionPixelSize4 += context.getResources().getDimensionPixelSize(h80.d.margin_medium);
            }
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, dimensionPixelSize4, marginLayoutParams.bottomMargin);
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.m(jVar.contentDescription(context)).j(i + 1, getItemCount()).k(l.accessibility_button_suffix);
        ((RecyclerView.g0) cVar).itemView.setContentDescription(dVar.toString());
        d dVar2 = new d(this.ctaListener, jVar);
        cVar.buttonContainer.setOnClickListener(dVar2);
        cVar.buttonContainer.setClickable(true);
        cVar.ctaText.setOnClickListener(dVar2);
        h0(cVar, jVar);
        cVar.setIsRecyclable(false);
    }

    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new c(viewGroup);
    }

    public void f0(CTASection.c cVar) {
        this.ctaListener = cVar;
    }

    public int getItemCount() {
        return this.callsToAction.size();
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }
}
