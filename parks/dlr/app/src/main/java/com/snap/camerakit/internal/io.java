package com.snap.camerakit.internal;

import com.looksery.sdk.ExperimentProvider;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class io implements ExperimentProvider {
    public final lk a;

    public io(lk lkVar) {
        vc0.j(lkVar, "configurationRepository");
        this.a = lkVar;
    }

    public final String getExperimentParameter(String str, String str2) {
        vc0.j(str, "studyName");
        vc0.j(str2, "variable");
        String strB = this.a.read().b(new q46(str, str2));
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("Get: studyName: [");
        sb.append(str);
        sb.append("], variable: [");
        sb.append(str2);
        sb.append("], parameter: [");
        r90Var.a("DefaultCoreExperimentProvider", vd5.a(sb, strB, ']'), new Object[0]);
        return strB;
    }
}
