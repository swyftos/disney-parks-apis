package p300x;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: QuirkSettings.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f59985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<? extends g0>> f59986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<? extends g0>> f59987c;

    /* JADX INFO: compiled from: QuirkSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f59988a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<Class<? extends g0>> f59989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Class<? extends g0>> f59990c;

        public h0 a() {
            return new h0(this.f59988a, this.f59989b, this.f59990c);
        }

        public b b(Set<Class<? extends g0>> set) {
            this.f59990c = new HashSet(set);
            return this;
        }

        public b c(Set<Class<? extends g0>> set) {
            this.f59989b = new HashSet(set);
            return this;
        }

        public b d(boolean z10) {
            this.f59988a = z10;
            return this;
        }
    }

    public static h0 b() {
        return new b().d(true).a();
    }

    public boolean a(Class<? extends g0> cls, boolean z10) {
        if (this.f59986b.contains(cls)) {
            return true;
        }
        return !this.f59987c.contains(cls) && this.f59985a && z10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        h0 h0Var = (h0) obj;
        return this.f59985a == h0Var.f59985a && Objects.equals(this.f59986b, h0Var.f59986b) && Objects.equals(this.f59987c, h0Var.f59987c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f59985a), this.f59986b, this.f59987c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f59985a + ", forceEnabledQuirks=" + this.f59986b + ", forceDisabledQuirks=" + this.f59987c + '}';
    }

    private h0(boolean z10, Set<Class<? extends g0>> set, Set<Class<? extends g0>> set2) {
        this.f59985a = z10;
        this.f59986b = set == null ? Collections.EMPTY_SET : new HashSet<>(set);
        this.f59987c = set2 == null ? Collections.EMPTY_SET : new HashSet<>(set2);
    }
}
