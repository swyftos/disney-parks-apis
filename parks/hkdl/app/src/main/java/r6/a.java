package r6;

import s7.h;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface a {
    public static final a a = new C0239a();

    /* JADX INFO: renamed from: r6.a$a, reason: collision with other inner class name */
    class C0239a implements a {
        C0239a() {
        }

        @Override // r6.a
        public boolean a(androidx.media3.common.a aVar) {
            String str = aVar.o;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // r6.a
        public n7.a b(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new o7.b();
                    case "application/x-icy":
                        return new r7.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new p7.b();
                    case "application/x-scte35":
                        return new u7.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(androidx.media3.common.a aVar);

    n7.a b(androidx.media3.common.a aVar);
}
