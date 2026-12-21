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
import p030c2.g;
import p030c2.r;
import p030c2.x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f22259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f22260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f22261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f22262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f22264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p161m2.a f22265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f22266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f22267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f22268j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f22269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Uri> f22270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f22271c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f22269a = list;
            this.f22270b = list;
        }
    }

    public WorkerParameters(UUID uuid, b bVar, Collection<String> collection, a aVar, int i10, Executor executor, p161m2.a aVar2, x xVar, r rVar, g gVar) {
        this.f22259a = uuid;
        this.f22260b = bVar;
        this.f22261c = new HashSet(collection);
        this.f22262d = aVar;
        this.f22263e = i10;
        this.f22264f = executor;
        this.f22265g = aVar2;
        this.f22266h = xVar;
        this.f22267i = rVar;
        this.f22268j = gVar;
    }

    public Executor a() {
        return this.f22264f;
    }

    public g b() {
        return this.f22268j;
    }

    public UUID c() {
        return this.f22259a;
    }

    public b d() {
        return this.f22260b;
    }

    public p161m2.a e() {
        return this.f22265g;
    }

    public x f() {
        return this.f22266h;
    }
}
