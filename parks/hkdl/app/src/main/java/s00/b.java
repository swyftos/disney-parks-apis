package s00;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class b extends r implements com.disney.wdpro.commons.adapter.c<a, t00.d> {

    class a extends r.b {
        private final TextView modifierPriceTextView;
        private final String negativeModifierExtraPriceFormat;
        private final String positiveModifierExtraPriceFormat;

        a(ViewGroup viewGroup) {
            super(viewGroup);
            this.modifierPriceTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_footer_modifier_price);
            Context context = ((RecyclerView.f0) this).itemView.getContext();
            this.positiveModifierExtraPriceFormat = context.getString(rx.j.opp_dine_cart_item_footer_positive_modifier_extra_price);
            this.negativeModifierExtraPriceFormat = context.getString(rx.j.opp_dine_cart_item_footer_negative_modifier_extra_price);
        }

        protected void j(t00.d dVar) {
            super.g(dVar);
            this.primaryText.setText(dVar.e(((RecyclerView.f0) this).itemView.getContext()));
            if (!dVar.g()) {
                this.modifierPriceTextView.setVisibility(8);
                return;
            }
            int iF = dVar.f();
            this.modifierPriceTextView.setText(String.format(iF < 0 ? this.negativeModifierExtraPriceFormat : this.positiveModifierExtraPriceFormat, v00.h.a(Math.abs(iF))));
            this.modifierPriceTextView.setVisibility(0);
        }
    }

    public b() {
        super(null);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, t00.d dVar) {
        aVar.j(dVar);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
