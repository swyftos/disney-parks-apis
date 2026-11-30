package s00;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class v implements com.disney.wdpro.commons.adapter.c<a, t00.i> {

    class a extends RecyclerView.f0 {
        private final TextView deleteButton;
        private final TextView editButton;
        private boolean wasEditProductClicked;

        a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(rx.h.opp_dine_cart_item_modify_view, viewGroup, false));
            this.editButton = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_modify_edit);
            this.deleteButton = (TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cart_item_modify_delete);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(t00.i iVar, View view) {
            v.c(v.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(t00.i iVar, View view) {
            v.c(v.this);
        }

        public void h(final t00.i iVar) {
            iVar.c();
            this.wasEditProductClicked = false;
            this.editButton.setOnClickListener(new View.OnClickListener() { // from class: s00.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.i(iVar, view);
                }
            });
            this.deleteButton.setOnClickListener(new View.OnClickListener() { // from class: s00.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.j(iVar, view);
                }
            });
        }
    }

    public interface b {
    }

    public v(b bVar) {
    }

    static /* bridge */ /* synthetic */ b c(v vVar) {
        vVar.getClass();
        return null;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, t00.i iVar) {
        aVar.h(iVar);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
