package p074p;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: InputConfigurationCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f19260a;

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputConfiguration f19261a;

        a(Object obj) {
            this.f19261a = (InputConfiguration) obj;
        }

        @Override // p.j.c
        public Object a() {
            return this.f19261a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f19261a, ((c) obj).a());
            }
            return false;
        }

        public int hashCode() {
            return this.f19261a.hashCode();
        }

        public String toString() {
            return this.f19261a.toString();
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
        this.f19260a = cVar;
    }

    public static j b(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new j(new b(obj)) : new j(new a(obj));
    }

    public Object a() {
        return this.f19260a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f19260a.equals(((j) obj).f19260a);
        }
        return false;
    }

    public int hashCode() {
        return this.f19260a.hashCode();
    }

    public String toString() {
        return this.f19260a.toString();
    }
}
