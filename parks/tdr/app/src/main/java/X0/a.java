package X0;

import K0.r;
import p091s1.h;

/* JADX INFO: compiled from: MetadataDecoderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4932a = new C0056a();

    /* JADX INFO: renamed from: X0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MetadataDecoderFactory.java */
    class C0056a implements a {
        C0056a() {
        }

        @Override // X0.a
        public p067n1.a a(r rVar) {
            String str = rVar.f1908n;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new o1.b();
                    case "application/x-icy":
                        return new p086r1.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new p076p1.b();
                    case "application/x-scte35":
                        return new p100u1.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // X0.a
        public boolean b(r rVar) {
            String str = rVar.f1908n;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }

    p067n1.a a(r rVar);

    boolean b(r rVar);
}
