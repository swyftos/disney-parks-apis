package gl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.support.views.HyperionButton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class c implements s9.a {
    private final HyperionButton a;
    public final HyperionButton b;

    private c(HyperionButton hyperionButton, HyperionButton hyperionButton2) {
        this.a = hyperionButton;
        this.b = hyperionButton2;
    }

    public static c a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HyperionButton hyperionButton = (HyperionButton) view;
        return new c(hyperionButton, hyperionButton);
    }

    public static c c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static c d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(zk.d.b, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HyperionButton getRoot() {
        return this.a;
    }
}
