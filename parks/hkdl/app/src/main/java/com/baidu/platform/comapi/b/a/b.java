package com.baidu.platform.comapi.b.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    private String a;
    private boolean b;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.b.a.b$b, reason: collision with other inner class name */
    public static class C0119b {
        private String a;
        private boolean b;

        public C0119b() {
            this(null);
        }

        public C0119b a(String str) {
            this.a = str;
            return this;
        }

        public C0119b(b bVar) {
            if (bVar != null) {
                this.a = bVar.a;
                this.b = bVar.b;
            }
        }

        public C0119b a(boolean z) {
            this.b = z;
            return this;
        }

        public b a() {
            return new b(this.a, this.b);
        }
    }

    private b(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public String a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }
}
