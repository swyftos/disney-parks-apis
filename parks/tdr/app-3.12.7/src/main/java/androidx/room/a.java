package androidx.room;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DatabaseConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S1.c.InterfaceC0117c f21914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f21915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.d f21917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<f.b> f21918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f.c f21920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f21921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f21922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f21923j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f21924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21925l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<Integer> f21926m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f21927n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f21928o;

    public a(Context context, String str, S1.c.InterfaceC0117c interfaceC0117c, f.d dVar, List<f.b> list, boolean z10, f.c cVar, Executor executor, Executor executor2, boolean z11, boolean z12, boolean z13, Set<Integer> set, String str2, File file) {
        this.f21914a = interfaceC0117c;
        this.f21915b = context;
        this.f21916c = str;
        this.f21917d = dVar;
        this.f21918e = list;
        this.f21919f = z10;
        this.f21920g = cVar;
        this.f21921h = executor;
        this.f21922i = executor2;
        this.f21923j = z11;
        this.f21924k = z12;
        this.f21925l = z13;
        this.f21926m = set;
        this.f21927n = str2;
        this.f21928o = file;
    }

    public boolean a(int i10, int i11) {
        Set<Integer> set;
        return (i10 <= i11 || !this.f21925l) && this.f21924k && ((set = this.f21926m) == null || !set.contains(Integer.valueOf(i10)));
    }
}
