package androidx.media3.exoplayer.audio;

/* JADX INFO: compiled from: AudioOffloadSupport.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f10425d = new b().d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10428c;

    /* JADX INFO: compiled from: AudioOffloadSupport.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10431c;

        public d d() {
            if (this.f10429a || !(this.f10430b || this.f10431c)) {
                return new d(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        public b e(boolean z4) {
            this.f10429a = z4;
            return this;
        }

        public b f(boolean z4) {
            this.f10430b = z4;
            return this;
        }

        public b g(boolean z4) {
            this.f10431c = z4;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f10426a == dVar.f10426a && this.f10427b == dVar.f10427b && this.f10428c == dVar.f10428c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f10426a ? 1 : 0) << 2) + ((this.f10427b ? 1 : 0) << 1) + (this.f10428c ? 1 : 0);
    }

    private d(b bVar) {
        this.f10426a = bVar.f10429a;
        this.f10427b = bVar.f10430b;
        this.f10428c = bVar.f10431c;
    }
}
