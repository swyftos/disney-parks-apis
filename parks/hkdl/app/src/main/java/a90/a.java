package a90;

import android.view.View;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class a implements b {
    public static boolean a(View view) {
        return view.canScrollVertically(-1);
    }

    public static boolean b(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return !a(view);
    }
}
