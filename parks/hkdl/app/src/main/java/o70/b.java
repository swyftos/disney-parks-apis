package o70;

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
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.f;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.views.n;
import com.google.common.collect.u0;
import j70.g;
import j70.i;
import j70.l;
import java.util.List;
import v80.h;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class b extends RecyclerView.h<c> {
    private CTASection.c ctaListener;
    private InterfaceC0042b ctaTooltipListener;
    private RecyclerView recyclerView;
    private List<j> callsToAction = u0.h();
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
            this.val$holder.ctaText.setText(this.val$callToAction.o(this.val$context));
            TextView textView = this.val$holder.ctaText;
            textView.setTypeface(textView.getTypeface(), this.val$callToAction.l() ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: o70.b$b, reason: collision with other inner class name */
    public interface InterfaceC0042b {
        void a(f fVar, int[] iArr, int i);
    }

    public static class c extends RecyclerView.f0 {
        TextView button;
        LinearLayout buttonContainer;
        TextView ctaText;
        TextView subtitleText;

        public c(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i.cta_section_button_layout, viewGroup, false));
            this.buttonContainer = (LinearLayout) ((RecyclerView.f0) this).itemView.findViewById(g.cta_button);
            this.button = (TextView) ((RecyclerView.f0) this).itemView.findViewById(g.finder_detail_icon_cta);
            this.ctaText = (TextView) ((RecyclerView.f0) this).itemView.findViewById(g.finder_detail_text);
            this.subtitleText = (TextView) ((RecyclerView.f0) this).itemView.findViewById(g.finder_detail_subtitle);
        }
    }

    private static class d extends n {
        private final j callToAction;
        private final CTASection.c ctaListener;

        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View view) {
            CTASection.c cVar = this.ctaListener;
            if (cVar != null) {
                cVar.q0(this.callToAction);
            }
        }

        private d(CTASection.c cVar, j jVar) {
            super(1000L);
            this.ctaListener = cVar;
            this.callToAction = jVar;
        }
    }

    public b(InterfaceC0042b interfaceC0042b) {
        this.ctaTooltipListener = interfaceC0042b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view, f fVar, c cVar) {
        this.ctaTooltipListener.a(fVar, new int[]{(int) view.getX(), (int) view.getY()}, ((RecyclerView.f0) cVar).itemView.getMeasuredWidth());
    }

    private void O(Context context, ViewGroup.MarginLayoutParams marginLayoutParams, List<j> list) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(j70.d.margin_normal);
        if (list.size() <= 3) {
            dimensionPixelSize += context.getResources().getDimensionPixelSize(j70.d.margin_medium);
        }
        marginLayoutParams.setMargins(dimensionPixelSize, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void P(c cVar, j jVar) {
        if (this.isCTATooltipAlreadyShown || !(jVar instanceof f)) {
            return;
        }
        f fVar = (f) jVar;
        if (!fVar.a() || this.ctaTooltipListener == null) {
            return;
        }
        this.isCTATooltipAlreadyShown = true;
        Q(cVar, fVar);
    }

    private void Q(final c cVar, final f fVar) {
        final View view = ((RecyclerView.f0) cVar).itemView;
        view.post(new Runnable() { // from class: o70.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.K(view, fVar, cVar);
            }
        });
    }

    public void J(List<? extends j> list) {
        this.callsToAction.clear();
        this.callsToAction.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i) {
        Object[] objArr;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context context = ((RecyclerView.f0) cVar).itemView.getContext();
        j jVar = this.callsToAction.get(i);
        if (this.callsToAction.size() <= 3) {
            cVar.ctaText.setText(jVar.o(context));
            TextView textView = cVar.ctaText;
            textView.setTypeface(textView.getTypeface(), jVar.l() ? 1 : 0);
        } else {
            cVar.ctaText.post(new a(cVar, jVar, context));
        }
        if (TextUtils.isEmpty(jVar.m(context))) {
            cVar.subtitleText.setVisibility(8);
        } else {
            cVar.subtitleText.setText(jVar.m(context));
            TextView textView2 = cVar.subtitleText;
            textView2.setTypeface(textView2.getTypeface(), jVar.k() ? 1 : 0);
            cVar.subtitleText.setVisibility(0);
        }
        if (jVar.i(context) != null) {
            cVar.button.setVisibility(0);
            cVar.button.setText(jVar.i(context));
            cVar.ctaText.setCompoundDrawables(null, null, null, null);
            cVar.button.setTextColor(androidx.core.content.a.getColorStateList(context, j70.c.cta_icon_text_color));
            objArr = 2;
        } else {
            cVar.button.setVisibility(8);
            Drawable drawable = androidx.core.content.a.getDrawable(context, jVar.getIcon());
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(j70.d.cta_icon_size);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            cVar.ctaText.setCompoundDrawables(null, drawable, null, null);
            cVar.ctaText.setOnTouchListener(new h(drawable, androidx.core.content.a.getColor(context, j70.c.icon_default_color), androidx.core.content.a.getColor(context, j70.c.dark_blue_icon_tapped)));
            objArr = 1;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(j70.d.margin_normal) * 2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(this.callsToAction.size() > 3 ? j70.d.margin_small : j70.d.margin_medium);
        int i2 = dimensionPixelSize3 * 2;
        int measuredWidth = this.callsToAction.size() <= 3 ? ((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / this.callsToAction.size()) - i2 : (((this.recyclerView.getMeasuredWidth() - dimensionPixelSize2) / 3) - i2) - context.getResources().getDimensionPixelSize(j70.d.margin_small);
        if (objArr == 2) {
            cVar.button.setMinWidth(measuredWidth);
            cVar.ctaText.setMaxWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.buttonContainer.getLayoutParams();
        } else {
            cVar.ctaText.setMinWidth(measuredWidth);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.ctaText.getLayoutParams();
        }
        marginLayoutParams.setMargins(dimensionPixelSize3, marginLayoutParams.topMargin, dimensionPixelSize3, marginLayoutParams.bottomMargin);
        if (i == 0) {
            O(context, marginLayoutParams, this.callsToAction);
        }
        if (i == this.callsToAction.size() - 1) {
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(j70.d.margin_normal);
            if (this.callsToAction.size() <= 3) {
                dimensionPixelSize4 += context.getResources().getDimensionPixelSize(j70.d.margin_medium);
            }
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, dimensionPixelSize4, marginLayoutParams.bottomMargin);
        }
        k70.d dVar = new k70.d(context);
        dVar.l(jVar.e(context)).i(i + 1, getItemCount()).j(l.accessibility_button_suffix);
        ((RecyclerView.f0) cVar).itemView.setContentDescription(dVar.toString());
        d dVar2 = new d(this.ctaListener, jVar);
        cVar.buttonContainer.setOnClickListener(dVar2);
        cVar.buttonContainer.setClickable(true);
        cVar.ctaText.setOnClickListener(dVar2);
        P(cVar, jVar);
        cVar.setIsRecyclable(false);
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new c(viewGroup);
    }

    public void N(CTASection.c cVar) {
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
