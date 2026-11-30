package s90;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.facilityui.fragments.u3;

/* JADX INFO: loaded from: classes30.dex */
public final class s implements jm0.e<c0> {
    private final jm0.j<Context> contextProvider;
    private final r module;
    private final jm0.j<u3.b> wayfindingNavigationEntriesProvider;

    private s(r rVar, jm0.j<Context> jVar, jm0.j<u3.b> jVar2) {
        this.module = rVar;
        this.contextProvider = jVar;
        this.wayfindingNavigationEntriesProvider = jVar2;
    }

    public static s a(r rVar, jm0.j<Context> jVar, jm0.j<u3.b> jVar2) {
        return new s(rVar, jVar, jVar2);
    }

    public static c0 c(r rVar, Context context, u3.b bVar) {
        return (c0) jm0.i.e(rVar.b(context, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (u3.b) this.wayfindingNavigationEntriesProvider.get());
    }
}
