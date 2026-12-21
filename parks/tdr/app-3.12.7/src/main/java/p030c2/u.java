package p030c2;

import androidx.work.b;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: WorkInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f23136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f23137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f23138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<String> f23139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f23140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23141f;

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

    public u(UUID uuid, a aVar, b bVar, List<String> list, b bVar2, int i10) {
        this.f23136a = uuid;
        this.f23137b = aVar;
        this.f23138c = bVar;
        this.f23139d = new HashSet(list);
        this.f23140e = bVar2;
        this.f23141f = i10;
    }

    public a a() {
        return this.f23137b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f23141f == uVar.f23141f && this.f23136a.equals(uVar.f23136a) && this.f23137b == uVar.f23137b && this.f23138c.equals(uVar.f23138c) && this.f23139d.equals(uVar.f23139d)) {
            return this.f23140e.equals(uVar.f23140e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.f23136a.hashCode() * 31) + this.f23137b.hashCode()) * 31) + this.f23138c.hashCode()) * 31) + this.f23139d.hashCode()) * 31) + this.f23140e.hashCode()) * 31) + this.f23141f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f23136a + "', mState=" + this.f23137b + ", mOutputData=" + this.f23138c + ", mTags=" + this.f23139d + ", mProgress=" + this.f23140e + '}';
    }
}
