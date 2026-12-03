package androidx.room;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DatabaseConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T1.c.InterfaceC0047c f12562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f12563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.d f12565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<f.b> f12566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f.c f12568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f12569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f12570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f12571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f12572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f12573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<Integer> f12574m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f12575n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f12576o;

    public a(Context context, String str, T1.c.InterfaceC0047c interfaceC0047c, f.d dVar, List<f.b> list, boolean z4, f.c cVar, Executor executor, Executor executor2, boolean z5, boolean z6, boolean z7, Set<Integer> set, String str2, File file) {
        this.f12562a = interfaceC0047c;
        this.f12563b = context;
        this.f12564c = str;
        this.f12565d = dVar;
        this.f12566e = list;
        this.f12567f = z4;
        this.f12568g = cVar;
        this.f12569h = executor;
        this.f12570i = executor2;
        this.f12571j = z5;
        this.f12572k = z6;
        this.f12573l = z7;
        this.f12574m = set;
        this.f12575n = str2;
        this.f12576o = file;
    }

    public boolean a(int i5, int i6) {
        Set<Integer> set;
        return (i5 <= i6 || !this.f12573l) && this.f12572k && ((set = this.f12574m) == null || !set.contains(Integer.valueOf(i5)));
    }
}
