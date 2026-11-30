package s00;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class g implements com.disney.wdpro.commons.adapter.c<b, t00.s> {
    private a actions;

    public interface a {
        void e0(String str);
    }

    class b extends RecyclerView.f0 implements View.OnClickListener {
        private final String priceFormat;
        private final String priceFormatNegative;
        private final TextView promoName;
        private final TextView promoValue;

        b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(g.this.d().intValue(), viewGroup, false));
            Context context = ((RecyclerView.f0) this).itemView.getContext();
            this.priceFormatNegative = context.getString(rx.j.opp_dine_common_price_format_negative);
            this.priceFormat = context.getString(rx.j.opp_dine_common_price_format);
            TextView textView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_review_cart_item_promo_title);
            this.promoName = textView;
            textView.setOnClickListener(this);
            this.promoValue = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_review_cart_item_promo_value);
        }

        private String g(yz.a aVar) {
            return String.format(Locale.getDefault(), aVar.f() ? this.priceFormatNegative : this.priceFormat, Integer.valueOf(aVar.d()), Integer.valueOf(aVar.b()));
        }

        protected void f(t00.s sVar) {
            ((RecyclerView.f0) this).itemView.setTag(sVar.getId());
            String description = sVar.getDescription();
            TextView textView = this.promoName;
            if (com.google.common.base.v.b(description)) {
                description = "";
            }
            textView.setText(description);
            if (!sVar.g()) {
                this.promoValue.setVisibility(8);
            } else {
                this.promoValue.setVisibility(0);
                this.promoValue.setText(g(v00.h.c(sVar.f() ? Math.abs(sVar.c()) : sVar.c())));
            }
        }

        public TextView h() {
            return this.promoValue;
        }

        public void i(CharSequence charSequence) {
            ((RecyclerView.f0) this).itemView.setContentDescription(charSequence);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (g.this.actions != null) {
                g.this.actions.e0((String) ((RecyclerView.f0) this).itemView.getTag());
            }
        }
    }

    public g(a aVar) {
        this.actions = aVar;
    }

    abstract Integer d();

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, t00.s sVar) {
        bVar.f(sVar);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
