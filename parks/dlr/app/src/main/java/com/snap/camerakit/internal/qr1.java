package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qr1 implements tk0 {
    public final ge2 a;

    public qr1(ge2 ge2Var) {
        this.a = ge2Var;
    }

    public static va0 b(ge2 ge2Var, rk4 rk4Var, np5 np5Var, jh1 jh1Var) {
        va0 va0VarA;
        Object objA = ge2Var.a(new np5(jh1Var.value())).a();
        if (objA instanceof va0) {
            va0VarA = (va0) objA;
        } else {
            if (!(objA instanceof tk0)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + jw.g(np5Var.b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            va0VarA = ((tk0) objA).a(rk4Var, np5Var);
        }
        return (va0VarA == null || !jh1Var.nullSafe()) ? va0VarA : new p00(va0VarA);
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        jh1 jh1Var = (jh1) np5Var.a.getAnnotation(jh1.class);
        if (jh1Var == null) {
            return null;
        }
        return b(this.a, rk4Var, np5Var, jh1Var);
    }
}
