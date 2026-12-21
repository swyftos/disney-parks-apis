package androidx.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: compiled from: AudioTimestampPoller.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f19789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f19790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f19791f;

    /* JADX INFO: compiled from: AudioTimestampPoller.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f19792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f19793b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f19794c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f19795d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f19796e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19797f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f19798g;

        public a(AudioTrack audioTrack) {
            this.f19792a = audioTrack;
        }

        public void a() {
            this.f19797f = true;
        }

        public long b() {
            return this.f19796e;
        }

        public long c() {
            return this.f19793b.nanoTime / 1000;
        }

        public boolean d() {
            boolean timestamp = this.f19792a.getTimestamp(this.f19793b);
            if (timestamp) {
                long j10 = this.f19793b.framePosition;
                long j11 = this.f19795d;
                if (j11 > j10) {
                    if (this.f19797f) {
                        this.f19798g += j11;
                        this.f19797f = false;
                    } else {
                        this.f19794c++;
                    }
                }
                this.f19795d = j10;
                this.f19796e = j10 + this.f19798g + (this.f19794c << 32);
            }
            return timestamp;
        }
    }

    public f(AudioTrack audioTrack) {
        this.f19786a = new a(audioTrack);
        h();
    }

    private void i(int i10) {
        this.f19787b = i10;
        if (i10 == 0) {
            this.f19790e = 0L;
            this.f19791f = -1L;
            this.f19788c = System.nanoTime() / 1000;
            this.f19789d = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f19789d = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f19789d = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f19789d = 500000L;
        }
    }

    public void a() {
        if (this.f19787b == 4) {
            h();
        }
    }

    public void b() {
        a aVar = this.f19786a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public long c() {
        a aVar = this.f19786a;
        if (aVar != null) {
            return aVar.b();
        }
        return -1L;
    }

    public long d() {
        a aVar = this.f19786a;
        if (aVar != null) {
            return aVar.c();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f19787b == 2;
    }

    public boolean f(long j10) {
        a aVar = this.f19786a;
        if (aVar == null || j10 - this.f19790e < this.f19789d) {
            return false;
        }
        this.f19790e = j10;
        boolean zD = aVar.d();
        int i10 = this.f19787b;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zD) {
                        h();
                        return zD;
                    }
                } else if (!zD) {
                    h();
                    return zD;
                }
            } else {
                if (!zD) {
                    h();
                    return zD;
                }
                if (this.f19786a.b() > this.f19791f) {
                    i(2);
                    return zD;
                }
            }
        } else {
            if (zD) {
                if (this.f19786a.c() < this.f19788c) {
                    return false;
                }
                this.f19791f = this.f19786a.b();
                i(1);
                return zD;
            }
            if (j10 - this.f19788c > 500000) {
                i(3);
            }
        }
        return zD;
    }

    public void g() {
        i(4);
    }

    public void h() {
        if (this.f19786a != null) {
            i(0);
        }
    }
}
