package zx;

import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<FragmentManager> {
    private final f module;

    private h(f fVar) {
        this.module = fVar;
    }

    public static h a(f fVar) {
        return new h(fVar);
    }

    public static FragmentManager c(f fVar) {
        return (FragmentManager) jm0.i.e(fVar.getFragmentManager());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FragmentManager get() {
        return c(this.module);
    }
}
