package androidx.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: compiled from: AudioTimestampPoller.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f10438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10439f;

    /* JADX INFO: compiled from: AudioTimestampPoller.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f10440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f10441b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f10442c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f10443d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f10444e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10445f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f10446g;

        public a(AudioTrack audioTrack) {
            this.f10440a = audioTrack;
        }

        public void a() {
            this.f10445f = true;
        }

        public long b() {
            return this.f10444e;
        }

        public long c() {
            return this.f10441b.nanoTime / 1000;
        }

        public boolean d() {
            boolean timestamp = this.f10440a.getTimestamp(this.f10441b);
            if (timestamp) {
                long j5 = this.f10441b.framePosition;
                long j6 = this.f10443d;
                if (j6 > j5) {
                    if (this.f10445f) {
                        this.f10446g += j6;
                        this.f10445f = false;
                    } else {
                        this.f10442c++;
                    }
                }
                this.f10443d = j5;
                this.f10444e = j5 + this.f10446g + (this.f10442c << 32);
            }
            return timestamp;
        }
    }

    public f(AudioTrack audioTrack) {
        this.f10434a = new a(audioTrack);
        h();
    }

    private void i(int i5) {
        this.f10435b = i5;
        if (i5 == 0) {
            this.f10438e = 0L;
            this.f10439f = -1L;
            this.f10436c = System.nanoTime() / 1000;
            this.f10437d = 10000L;
            return;
        }
        if (i5 == 1) {
            this.f10437d = 10000L;
            return;
        }
        if (i5 == 2 || i5 == 3) {
            this.f10437d = 10000000L;
        } else {
            if (i5 != 4) {
                throw new IllegalStateException();
            }
            this.f10437d = 500000L;
        }
    }

    public void a() {
        if (this.f10435b == 4) {
            h();
        }
    }

    public void b() {
        a aVar = this.f10434a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public long c() {
        a aVar = this.f10434a;
        if (aVar != null) {
            return aVar.b();
        }
        return -1L;
    }

    public long d() {
        a aVar = this.f10434a;
        if (aVar != null) {
            return aVar.c();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f10435b == 2;
    }

    public boolean f(long j5) {
        a aVar = this.f10434a;
        if (aVar == null || j5 - this.f10438e < this.f10437d) {
            return false;
        }
        this.f10438e = j5;
        boolean zD = aVar.d();
        int i5 = this.f10435b;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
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
                if (this.f10434a.b() > this.f10439f) {
                    i(2);
                    return zD;
                }
            }
        } else {
            if (zD) {
                if (this.f10434a.c() < this.f10436c) {
                    return false;
                }
                this.f10439f = this.f10434a.b();
                i(1);
                return zD;
            }
            if (j5 - this.f10436c > 500000) {
                i(3);
            }
        }
        return zD;
    }

    public void g() {
        i(4);
    }

    public void h() {
        if (this.f10434a != null) {
            i(0);
        }
    }
}
