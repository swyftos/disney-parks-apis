package s90;

import com.disney.wdpro.facilityui.fragments.u3;

/* JADX INFO: loaded from: classes30.dex */
public final class u implements jm0.e<u3.b> {
    private final r module;

    private u(r rVar) {
        this.module = rVar;
    }

    public static u a(r rVar) {
        return new u(rVar);
    }

    public static u3.b c(r rVar) {
        return (u3.b) jm0.i.e(rVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u3.b get() {
        return c(this.module);
    }
}
