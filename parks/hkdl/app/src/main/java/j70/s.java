package j70;

import android.content.Context;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class s implements dl0.e<BadgeCounterDatabase> {
    private final dl0.j<Context> contextProvider;
    private final q module;

    private s(q qVar, dl0.j<Context> jVar) {
        this.module = qVar;
        this.contextProvider = jVar;
    }

    public static s a(q qVar, dl0.j<Context> jVar) {
        return new s(qVar, jVar);
    }

    public static BadgeCounterDatabase c(q qVar, Context context) {
        return (BadgeCounterDatabase) dl0.i.e(qVar.b(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BadgeCounterDatabase get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
