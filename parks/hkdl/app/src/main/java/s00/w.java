package s00;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class w implements com.disney.wdpro.commons.adapter.c<a, t00.i> {

    class a extends RecyclerView.f0 {
        a(ViewGroup viewGroup) {
            super(new View(viewGroup.getContext()));
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, t00.i iVar) {
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
