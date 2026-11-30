package t80;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class a extends b {
    private final com.disney.wdpro.commons.adapter.a accessibilityDelegateAdapter;

    public a(com.disney.wdpro.commons.adapter.c cVar, com.disney.wdpro.commons.adapter.a aVar) {
        super(cVar);
        this.accessibilityDelegateAdapter = aVar;
    }

    @Override // t80.b
    public void onBindViewHolder(RecyclerView.f0 f0Var, g gVar) {
        super.onBindViewHolder(f0Var, gVar);
        this.accessibilityDelegateAdapter.a(f0Var, gVar);
    }
}
