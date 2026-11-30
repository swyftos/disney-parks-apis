package p10;

import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements dl0.e<a> {
    private final j<q80.b> bluetoothSettingsHelperProvider;

    private b(j<q80.b> jVar) {
        this.bluetoothSettingsHelperProvider = jVar;
    }

    public static b a(j<q80.b> jVar) {
        return new b(jVar);
    }

    public static a c(q80.b bVar) {
        return new a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((q80.b) this.bluetoothSettingsHelperProvider.get());
    }
}
