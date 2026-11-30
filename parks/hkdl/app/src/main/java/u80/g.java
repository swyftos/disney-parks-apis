package u80;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface g<H extends RecyclerView.f0> {
    int getHeaderType(int i);

    int getItemCount();

    int getNextHeaderOffset();

    boolean isHeader(int i);

    void onBindHeaderViewHolder(H h, int i);

    void onBindStickyHeaderViewHolder(H h, int i);

    H onCreateViewHolder(ViewGroup viewGroup, int i);
}
