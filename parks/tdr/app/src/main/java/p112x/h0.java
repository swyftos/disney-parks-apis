package p112x;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: QuirkSettings.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f21190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<? extends g0>> f21191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<? extends g0>> f21192c;

    /* JADX INFO: compiled from: QuirkSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21193a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<Class<? extends g0>> f21194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Class<? extends g0>> f21195c;

        public h0 a() {
            return new h0(this.f21193a, this.f21194b, this.f21195c);
        }

        public b b(Set<Class<? extends g0>> set) {
            this.f21195c = new HashSet(set);
            return this;
        }

        public b c(Set<Class<? extends g0>> set) {
            this.f21194b = new HashSet(set);
            return this;
        }

        public b d(boolean z4) {
            this.f21193a = z4;
            return this;
        }
    }

    public static h0 b() {
        return new b().d(true).a();
    }

    public boolean a(Class<? extends g0> cls, boolean z4) {
        if (this.f21191b.contains(cls)) {
            return true;
        }
        return !this.f21192c.contains(cls) && this.f21190a && z4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        h0 h0Var = (h0) obj;
        return this.f21190a == h0Var.f21190a && Objects.equals(this.f21191b, h0Var.f21191b) && Objects.equals(this.f21192c, h0Var.f21192c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f21190a), this.f21191b, this.f21192c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f21190a + ", forceEnabledQuirks=" + this.f21191b + ", forceDisabledQuirks=" + this.f21192c + '}';
    }

    private h0(boolean z4, Set<Class<? extends g0>> set, Set<Class<? extends g0>> set2) {
        this.f21190a = z4;
        this.f21191b = set == null ? Collections.EMPTY_SET : new HashSet<>(set);
        this.f21192c = set2 == null ? Collections.EMPTY_SET : new HashSet<>(set2);
    }
}
