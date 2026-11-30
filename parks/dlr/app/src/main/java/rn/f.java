package rn;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import org.jetbrains.annotations.Nullable;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class f implements tk0.e<a0> {
    private final j<Context> contextProvider;
    private final j<com.disney.wdpro.commons.i18n.a> localeProvider;
    private final e module;

    private f(e eVar, j<Context> jVar, j<com.disney.wdpro.commons.i18n.a> jVar2) {
        this.module = eVar;
        this.contextProvider = jVar;
        this.localeProvider = jVar2;
    }

    public static f a(e eVar, j<Context> jVar, j<com.disney.wdpro.commons.i18n.a> jVar2) {
        return new f(eVar, jVar, jVar2);
    }

    public static a0 c(e eVar, @Nullable Context context, com.disney.wdpro.commons.i18n.a aVar) {
        return (a0) i.e(eVar.b(context, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.i18n.a) this.localeProvider.get());
    }
}
