package p212q2;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p264u2.l;

/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<l, Path>> f50301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a<Integer, Integer>> f50302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<p264u2.g> f50303c;

    public g(List<p264u2.g> list) {
        this.f50303c = list;
        this.f50301a = new ArrayList(list.size());
        this.f50302b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f50301a.add(list.get(i10).b().a());
            this.f50302b.add(list.get(i10).c().a());
        }
    }

    public List<a<l, Path>> a() {
        return this.f50301a;
    }

    public List<p264u2.g> b() {
        return this.f50303c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f50302b;
    }
}
