package t80;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class b<H extends RecyclerView.f0, T extends g> implements com.disney.wdpro.commons.adapter.c<H, T> {
    private final com.disney.wdpro.commons.adapter.c delegateAdapter;

    protected b(com.disney.wdpro.commons.adapter.c cVar) {
        this.delegateAdapter = cVar;
    }

    public void onBindViewHolder(H h, T t) {
        this.delegateAdapter.onBindViewHolder(h, t);
    }

    public H onCreateViewHolder(ViewGroup viewGroup) {
        return (H) this.delegateAdapter.onCreateViewHolder(viewGroup);
    }
}
