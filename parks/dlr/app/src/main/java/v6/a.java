package v6;

import x7.h;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface a {
    public static final a a = new C0322a();

    /* JADX INFO: renamed from: v6.a$a, reason: collision with other inner class name */
    class C0322a implements a {
        C0322a() {
        }

        @Override // v6.a
        public boolean a(androidx.media3.common.a aVar) {
            String str = aVar.o;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // v6.a
        public s7.a b(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new t7.b();
                    case "application/x-icy":
                        return new w7.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new u7.b();
                    case "application/x-scte35":
                        return new z7.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(androidx.media3.common.a aVar);

    s7.a b(androidx.media3.common.a aVar);
}
