package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5613x;

/* JADX INFO: compiled from: DebugSettingsScreenModule_ProvideDebugSettingsActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R0 implements p022b7.d<C5613x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q0 f37977a;

    public R0(Q0 q10) {
        this.f37977a = q10;
    }

    public static R0 a(Q0 q10) {
        return new R0(q10);
    }

    public static C5613x c(Q0 q10) {
        return (C5613x) p022b7.g.e(q10.a());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5613x get() {
        return c(this.f37977a);
    }
}
