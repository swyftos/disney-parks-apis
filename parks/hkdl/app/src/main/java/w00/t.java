package w00;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t implements dl0.e<s> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<jt.d> facilityDetailsNavigationProvider;

    private t(dl0.j<Context> jVar, dl0.j<jt.d> jVar2) {
        this.contextProvider = jVar;
        this.facilityDetailsNavigationProvider = jVar2;
    }

    public static t a(dl0.j<Context> jVar, dl0.j<jt.d> jVar2) {
        return new t(jVar, jVar2);
    }

    public static s c(Context context, jt.d dVar) {
        return new s(context, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Context) this.contextProvider.get(), (jt.d) this.facilityDetailsNavigationProvider.get());
    }
}
