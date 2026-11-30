package s00;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class c extends r implements com.disney.wdpro.commons.adapter.c<a, t00.f> {

    class a extends r.b {
        private final int marginText;
        private final TextView modifierPriceTextView;
        private final String negativeModifierExtraPriceFormat;
        private final String negativePrimaryTextFormat;
        private final TextView perEntreeTextView;
        private final String positiveModifierExtraPriceFormat;

        a(ViewGroup viewGroup) {
            super(viewGroup);
            this.perEntreeTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_total_per_entree);
            this.modifierPriceTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_footer_modifier_price);
            Context context = ((RecyclerView.f0) this).itemView.getContext();
            this.positiveModifierExtraPriceFormat = context.getString(rx.j.opp_dine_cart_item_footer_positive_modifier_extra_price);
            this.negativeModifierExtraPriceFormat = context.getString(rx.j.opp_dine_cart_item_footer_negative_modifier_extra_price);
            this.negativePrimaryTextFormat = context.getString(rx.j.opp_dine_cart_item_footer_negative_primary_text);
            this.marginText = ((RecyclerView.f0) this).itemView.getResources().getDimensionPixelSize(rx.c.margin_medium);
        }

        protected void j(t00.f fVar) {
            super.g(fVar);
            Context context = ((RecyclerView.f0) this).itemView.getContext();
            int i = 0;
            if (fVar.m()) {
                String strA = u00.b.a(context.getResources(), fVar.e(), fVar.f());
                if (fVar.l()) {
                    strA = String.format(this.negativePrimaryTextFormat, strA);
                }
                this.primaryText.setText(strA);
                this.primaryText.setVisibility(0);
                if (fVar.h()) {
                    this.perEntreeTextView.setVisibility(0);
                }
            } else {
                this.primaryText.setVisibility(8);
                this.perEntreeTextView.setVisibility(8);
            }
            String str = fVar.j() ? this.negativeModifierExtraPriceFormat : this.positiveModifierExtraPriceFormat;
            if (fVar.n()) {
                this.modifierPriceTextView.setText(String.format(str, v00.h.a(Math.abs(fVar.g()))));
                this.modifierPriceTextView.setVisibility(0);
                if (fVar.h()) {
                    i = this.marginText;
                }
            } else {
                this.modifierPriceTextView.setVisibility(8);
            }
            ((ViewGroup.MarginLayoutParams) this.modifierPriceTextView.getLayoutParams()).bottomMargin = i;
        }
    }

    public c() {
        super(null);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, t00.f fVar) {
        aVar.j(fVar);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
