package com.google.android.play.core.splitinstall;

import eb0.o;
import eb0.p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class SplitInstallRequest {
    private final List a;
    private final List b;

    public static class a {
        private final List a = new ArrayList();
        private final List b = new ArrayList();

        /* synthetic */ a(o oVar) {
        }

        public a a(String str) {
            this.a.add(str);
            return this;
        }

        public SplitInstallRequest b() {
            return new SplitInstallRequest(this, null);
        }
    }

    /* synthetic */ SplitInstallRequest(a aVar, p pVar) {
        this.a = new ArrayList(aVar.a);
        this.b = new ArrayList(aVar.b);
    }

    public static a a() {
        return new a(null);
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.a, this.b);
    }
}
