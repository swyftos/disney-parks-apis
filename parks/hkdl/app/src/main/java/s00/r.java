package s00;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class r {

    public interface a {
    }

    class b extends RecyclerView.f0 {
        TextView changeDiningPlanTextView;
        private String currentItemId;
        View itemTotalContainer;
        TextView itemTotalPerEntree;
        TextView primaryText;
        TextView secondaryText;

        b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(r.this.d().intValue(), viewGroup, false));
            this.changeDiningPlanTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_change_dining_plan);
            this.primaryText = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_footer_primary_text);
            this.secondaryText = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_footer_secondary_text);
            this.itemTotalContainer = ((RecyclerView.f0) this).itemView.findViewById(rx.f.item_total_container);
            this.itemTotalPerEntree = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_total_per_entree);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(View view) {
            r.c(r.this);
        }

        protected void g(t00.e eVar) {
            eVar.c();
            String id = eVar.getId();
            this.currentItemId = id;
            ((RecyclerView.f0) this).itemView.setTag(id);
            this.changeDiningPlanTextView.setVisibility(eVar.d() ? 0 : 8);
            this.changeDiningPlanTextView.setOnClickListener(new View.OnClickListener() { // from class: s00.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.h(view);
                }
            });
        }

        void i(CharSequence charSequence) {
            this.itemTotalContainer.setContentDescription(charSequence);
        }
    }

    r(a aVar) {
    }

    static /* bridge */ /* synthetic */ a c(r rVar) {
        rVar.getClass();
        return null;
    }

    abstract Integer d();
}
