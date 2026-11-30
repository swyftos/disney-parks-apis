package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ec2 implements uc, Serializable {
    public final int a;

    public ec2(int i) {
        this.a = i;
    }

    @Override // com.snap.camerakit.internal.uc
    public final int b() {
        return this.a;
    }

    public final String toString() {
        ez1.a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        vc0.i(string, "renderLambdaToString(this)");
        return string;
    }
}
