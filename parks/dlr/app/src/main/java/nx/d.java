package nx;

import android.content.Context;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<c> {
    private final j<tq.b<cr.a>> contentRepositoryProvider;
    private final j<Context> contextProvider;
    private final j<MAColorType> defaultGuestColorProvider;

    private d(j<Context> jVar, j<MAColorType> jVar2, j<tq.b<cr.a>> jVar3) {
        this.contextProvider = jVar;
        this.defaultGuestColorProvider = jVar2;
        this.contentRepositoryProvider = jVar3;
    }

    public static d a(j<Context> jVar, j<MAColorType> jVar2, j<tq.b<cr.a>> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(Context context, MAColorType mAColorType, tq.b<cr.a> bVar) {
        return new c(context, mAColorType, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (MAColorType) this.defaultGuestColorProvider.get(), (tq.b) this.contentRepositoryProvider.get());
    }
}
