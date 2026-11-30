package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class f1 {
    private c4 a;

    /* synthetic */ f1(wa0.e eVar) {
    }

    public final wa0.c a() {
        c4 c4Var = this.a;
        if (c4Var != null) {
            return new e1(c4Var, null);
        }
        throw new IllegalStateException(String.valueOf(c4.class.getCanonicalName()).concat(" must be set"));
    }

    public final f1 b(c4 c4Var) {
        this.a = c4Var;
        return this;
    }
}
