package ay;

import android.content.Context;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<c> {
    private final j<hr.b<qr.a>> contentRepositoryProvider;
    private final j<Context> contextProvider;
    private final j<MAColorType> defaultGuestColorProvider;

    private d(j<Context> jVar, j<MAColorType> jVar2, j<hr.b<qr.a>> jVar3) {
        this.contextProvider = jVar;
        this.defaultGuestColorProvider = jVar2;
        this.contentRepositoryProvider = jVar3;
    }

    public static d a(j<Context> jVar, j<MAColorType> jVar2, j<hr.b<qr.a>> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(Context context, MAColorType mAColorType, hr.b<qr.a> bVar) {
        return new c(context, mAColorType, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (MAColorType) this.defaultGuestColorProvider.get(), (hr.b) this.contentRepositoryProvider.get());
    }
}
