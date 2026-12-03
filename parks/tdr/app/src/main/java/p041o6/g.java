package p041o6;

import com.google.firebase.remoteconfig.internal.j;

/* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class g {
    private final long a;
    private final long b;

    /* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
    public static class b {
        private long a = 60;
        private long b = j.j;

        public g c() {
            return new g(this);
        }

        public b d(long j) {
            if (j >= 0) {
                this.b = j;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j + " is an invalid argument");
        }
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    private g(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
    }
}
