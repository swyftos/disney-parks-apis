package bs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a implements s9.a {
    public final FrameLayout fragmentContainer;
    public final b olciEntryError;
    private final ConstraintLayout rootView;

    private a(ConstraintLayout constraintLayout, FrameLayout frameLayout, b bVar) {
        this.rootView = constraintLayout;
        this.fragmentContainer = frameLayout;
        this.olciEntryError = bVar;
    }

    public static a a(View view) {
        View viewA;
        int i = xr.a.fragment_container;
        FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
        if (frameLayout == null || (viewA = s9.b.a(view, (i = xr.a.olci_entry_error))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new a((ConstraintLayout) view, frameLayout, b.a(viewA));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(xr.c.activity_checkin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
