package uv;

import androidx.fragment.app.FragmentManager;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<FragmentManager> {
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
