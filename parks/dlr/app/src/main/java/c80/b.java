package c80;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.f;
import h70.g;

/* JADX INFO: loaded from: classes26.dex */
public class b extends f.a {
    private final View fadeView;

    public b(ViewGroup viewGroup, int i) {
        this(viewGroup, i, null);
    }

    public void changeFade(boolean z) {
        View view = this.fadeView;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public b(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        super(viewGroup, i, onClickListener);
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(g.fade_view);
        this.fadeView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(onClickListener);
        }
    }
}
