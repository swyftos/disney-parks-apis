package androidx.preference;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class l extends RecyclerView.f0 {
    private final Drawable a;
    private ColorStateList b;
    private final SparseArray<View> c;
    private boolean d;
    private boolean e;

    l(View view) {
        super(view);
        SparseArray<View> sparseArray = new SparseArray<>(4);
        this.c = sparseArray;
        TextView textView = (TextView) view.findViewById(R.id.title);
        sparseArray.put(R.id.title, textView);
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        int i = o.a;
        sparseArray.put(i, view.findViewById(i));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
        this.a = view.getBackground();
        if (textView != null) {
            this.b = textView.getTextColors();
        }
    }

    public View f(int i) {
        View view = this.c.get(i);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(i);
        if (viewFindViewById != null) {
            this.c.put(i, viewFindViewById);
        }
        return viewFindViewById;
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.e;
    }

    void i() {
        Drawable background = this.itemView.getBackground();
        Drawable drawable = this.a;
        if (background != drawable) {
            q0.p0(this.itemView, drawable);
        }
        TextView textView = (TextView) f(R.id.title);
        if (textView == null || this.b == null || textView.getTextColors().equals(this.b)) {
            return;
        }
        textView.setTextColor(this.b);
    }

    public void j(boolean z) {
        this.d = z;
    }

    public void k(boolean z) {
        this.e = z;
    }
}
