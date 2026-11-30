package com.snap.camerakit.internal;

import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jq0 {
    public final File a;
    public final File b;
    public final File c;

    public jq0(File file, File file2, File file3) {
        this.a = file;
        this.b = file2;
        this.c = file3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jq0)) {
            return false;
        }
        jq0 jq0Var = (jq0) obj;
        return vc0.f(this.a, jq0Var.a) && vc0.f(this.b, jq0Var.b) && vc0.f(this.c, jq0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LensCoreStorageConfiguration(documentsPath=" + this.a + ", cachePath=" + this.b + ", userDataPath=" + this.c + ')';
    }
}
