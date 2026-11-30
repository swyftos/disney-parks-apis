package com.snap.camerakit.internal;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class py3 {
    public final Uri a;
    public final List b;
    public final if5 c;

    public py3(Uri uri, l33 l33Var, List list, if5 if5Var) {
        this.a = uri;
        this.b = list;
        this.c = if5Var;
        na2 na2VarK = u43.k();
        if (if5Var.size() <= 0) {
            na2VarK.f();
        } else {
            ((h94) if5Var.get(0)).a();
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py3)) {
            return false;
        }
        py3 py3Var = (py3) obj;
        return this.a.equals(py3Var.a) && up3.p(null, null) && up3.p(null, null) && up3.p(null, null) && this.b.equals(py3Var.b) && up3.p(null, null) && this.c.equals(py3Var.c) && up3.p(null, null);
    }

    public final int hashCode() {
        return (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 923521)) * 961)) * 31;
    }
}
