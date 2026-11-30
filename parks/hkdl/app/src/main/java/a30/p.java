package a30;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class p implements dl0.e<o> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<b20.b> finderConfigProvider;

    private p(dl0.j<Context> jVar, dl0.j<b20.b> jVar2) {
        this.contextProvider = jVar;
        this.finderConfigProvider = jVar2;
    }

    public static p a(dl0.j<Context> jVar, dl0.j<b20.b> jVar2) {
        return new p(jVar, jVar2);
    }

    public static o c(Context context, b20.b bVar) {
        return new o(context, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.contextProvider.get(), (b20.b) this.finderConfigProvider.get());
    }
}
