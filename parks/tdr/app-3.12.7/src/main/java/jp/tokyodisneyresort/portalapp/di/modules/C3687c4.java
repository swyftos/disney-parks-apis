package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5612w3;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsScreenModule_ProvideNotificationSettingsScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3687c4 implements p022b7.d<C5612w3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3678b4 f38126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p114i8.c> f38127b;

    public C3687c4(C3678b4 c3678b4, p139k7.b<p114i8.c> bVar) {
        this.f38126a = c3678b4;
        this.f38127b = bVar;
    }

    public static C3687c4 a(C3678b4 c3678b4, p139k7.b<p114i8.c> bVar) {
        return new C3687c4(c3678b4, bVar);
    }

    public static C5612w3 c(C3678b4 c3678b4, p114i8.c cVar) {
        return (C5612w3) p022b7.g.e(c3678b4.a(cVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5612w3 get() {
        return c(this.f38126a, this.f38127b.get());
    }
}
