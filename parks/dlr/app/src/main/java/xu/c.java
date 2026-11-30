package xu;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class c implements tk0.e<com.disney.wdpro.aligator.c> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static com.disney.wdpro.aligator.c c(a aVar) {
        return (com.disney.wdpro.aligator.c) i.e(aVar.getNavigator());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.aligator.c get() {
        return c(this.module);
    }
}
