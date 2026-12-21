package W0;

import J0.r;
import p224r1.h;

/* JADX INFO: compiled from: MetadataDecoderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12427a = new C0140a();

    /* JADX INFO: renamed from: W0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MetadataDecoderFactory.java */
    class C0140a implements a {
        C0140a() {
        }

        @Override // W0.a
        public p160m1.a a(r rVar) {
            String str = rVar.f3463n;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new n1.b();
                    case "application/x-icy":
                        return new p211q1.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new p185o1.b();
                    case "application/x-scte35":
                        return new p250t1.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // W0.a
        public boolean c(r rVar) {
            String str = rVar.f3463n;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }

    p160m1.a a(r rVar);

    boolean c(r rVar);
}
