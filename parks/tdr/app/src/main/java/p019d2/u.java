package p019d2;

import androidx.work.b;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: WorkInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f16924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f16925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f16926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<String> f16927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f16928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16929f;

    /* JADX INFO: compiled from: WorkInfo.java */
    public enum a {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean a() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public u(UUID uuid, a aVar, b bVar, List<String> list, b bVar2, int i5) {
        this.f16924a = uuid;
        this.f16925b = aVar;
        this.f16926c = bVar;
        this.f16927d = new HashSet(list);
        this.f16928e = bVar2;
        this.f16929f = i5;
    }

    public a a() {
        return this.f16925b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f16929f == uVar.f16929f && this.f16924a.equals(uVar.f16924a) && this.f16925b == uVar.f16925b && this.f16926c.equals(uVar.f16926c) && this.f16927d.equals(uVar.f16927d)) {
            return this.f16928e.equals(uVar.f16928e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.f16924a.hashCode() * 31) + this.f16925b.hashCode()) * 31) + this.f16926c.hashCode()) * 31) + this.f16927d.hashCode()) * 31) + this.f16928e.hashCode()) * 31) + this.f16929f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f16924a + "', mState=" + this.f16925b + ", mOutputData=" + this.f16926c + ", mTags=" + this.f16927d + ", mProgress=" + this.f16928e + '}';
    }
}
