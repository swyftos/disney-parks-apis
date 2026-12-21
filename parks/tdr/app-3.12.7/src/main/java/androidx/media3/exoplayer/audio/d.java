package androidx.media3.exoplayer.audio;

/* JADX INFO: compiled from: AudioOffloadSupport.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f19777d = new b().d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19780c;

    /* JADX INFO: compiled from: AudioOffloadSupport.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f19781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19783c;

        public d d() {
            if (this.f19781a || !(this.f19782b || this.f19783c)) {
                return new d(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        public b e(boolean z10) {
            this.f19781a = z10;
            return this;
        }

        public b f(boolean z10) {
            this.f19782b = z10;
            return this;
        }

        public b g(boolean z10) {
            this.f19783c = z10;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f19778a == dVar.f19778a && this.f19779b == dVar.f19779b && this.f19780c == dVar.f19780c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19778a ? 1 : 0) << 2) + ((this.f19779b ? 1 : 0) << 1) + (this.f19780c ? 1 : 0);
    }

    private d(b bVar) {
        this.f19778a = bVar.f19781a;
        this.f19779b = bVar.f19782b;
        this.f19780c = bVar.f19783c;
    }
}
