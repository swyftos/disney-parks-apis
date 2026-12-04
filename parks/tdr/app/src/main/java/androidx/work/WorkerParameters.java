package androidx.work;

import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p019d2.g;
import p019d2.r;
import p019d2.x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f12907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f12908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f12909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f12910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f12912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p068n2.a f12913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f12914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f12915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f12916j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f12917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Uri> f12918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f12919c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f12917a = list;
            this.f12918b = list;
        }
    }

    public WorkerParameters(UUID uuid, b bVar, Collection<String> collection, a aVar, int i5, Executor executor, p068n2.a aVar2, x xVar, r rVar, g gVar) {
        this.f12907a = uuid;
        this.f12908b = bVar;
        this.f12909c = new HashSet(collection);
        this.f12910d = aVar;
        this.f12911e = i5;
        this.f12912f = executor;
        this.f12913g = aVar2;
        this.f12914h = xVar;
        this.f12915i = rVar;
        this.f12916j = gVar;
    }

    public Executor a() {
        return this.f12912f;
    }

    public g b() {
        return this.f12916j;
    }

    public UUID c() {
        return this.f12907a;
    }

    public b d() {
        return this.f12908b;
    }

    public p068n2.a e() {
        return this.f12913g;
    }

    public x f() {
        return this.f12914h;
    }
}
