package p196p;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: InputConfigurationCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f49811a;

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputConfiguration f49812a;

        a(Object obj) {
            this.f49812a = (InputConfiguration) obj;
        }

        @Override // p.j.c
        public Object a() {
            return this.f49812a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f49812a, ((c) obj).a());
            }
            return false;
        }

        public int hashCode() {
            return this.f49812a.hashCode();
        }

        public String toString() {
            return this.f49812a.toString();
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private static final class b extends a {
        b(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private interface c {
        Object a();
    }

    private j(c cVar) {
        this.f49811a = cVar;
    }

    public static j b(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new j(new b(obj)) : new j(new a(obj));
    }

    public Object a() {
        return this.f49811a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f49811a.equals(((j) obj).f49811a);
        }
        return false;
    }

    public int hashCode() {
        return this.f49811a.hashCode();
    }

    public String toString() {
        return this.f49811a.toString();
    }
}
