package p087r2;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p106v2.l;

/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<l, Path>> f19704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a<Integer, Integer>> f19705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<p106v2.g> f19706c;

    public g(List<p106v2.g> list) {
        this.f19706c = list;
        this.f19704a = new ArrayList(list.size());
        this.f19705b = new ArrayList(list.size());
        for (int i5 = 0; i5 < list.size(); i5++) {
            this.f19704a.add(list.get(i5).b().a());
            this.f19705b.add(list.get(i5).c().a());
        }
    }

    public List<a<l, Path>> a() {
        return this.f19704a;
    }

    public List<p106v2.g> b() {
        return this.f19706c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f19705b;
    }
}
