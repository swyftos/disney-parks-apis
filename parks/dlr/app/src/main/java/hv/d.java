package hv;

import androidx.fragment.app.FragmentManager;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<FragmentManager> {
    private final b module;

    private d(b bVar) {
        this.module = bVar;
    }

    public static d a(b bVar) {
        return new d(bVar);
    }

    public static FragmentManager c(b bVar) {
        return (FragmentManager) i.e(bVar.getFragmentManager());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FragmentManager get() {
        return c(this.module);
    }
}
