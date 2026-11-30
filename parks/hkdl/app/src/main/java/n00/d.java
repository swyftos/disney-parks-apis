package n00;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class d implements com.disney.wdpro.commons.adapter.c<a, t00.m> {

    public class a extends RecyclerView.f0 {
        private TextView itemCountTextView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(d.this.c().intValue(), viewGroup, false));
            this.itemCountTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_review_payment_summary_item_count_text);
        }

        protected void f(t00.m mVar) {
            this.itemCountTextView.setText(mVar.c());
        }
    }

    abstract Integer c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, t00.m mVar) {
        aVar.f(mVar);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
