package p199p2;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p264u2.h;

/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@TargetApi(19)
public class l implements m, j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f49920d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f49922f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f49917a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f49918b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f49919c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<m> f49921e = new ArrayList();

    /* JADX INFO: compiled from: MergePathsContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f49923a;

        static {
            int[] iArr = new int[h.a.values().length];
            f49923a = iArr;
            try {
                iArr[h.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49923a[h.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49923a[h.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49923a[h.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49923a[h.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(h hVar) {
        this.f49920d = hVar.c();
        this.f49922f = hVar;
    }

    private void a() {
        for (int i10 = 0; i10 < this.f49921e.size(); i10++) {
            this.f49919c.addPath(this.f49921e.get(i10).getPath());
        }
    }

    @TargetApi(19)
    private void c(Path.Op op) {
        this.f49918b.reset();
        this.f49917a.reset();
        for (int size = this.f49921e.size() - 1; size >= 1; size--) {
            m mVar = this.f49921e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List<m> listI = dVar.i();
                for (int size2 = listI.size() - 1; size2 >= 0; size2--) {
                    Path path = listI.get(size2).getPath();
                    path.transform(dVar.j());
                    this.f49918b.addPath(path);
                }
            } else {
                this.f49918b.addPath(mVar.getPath());
            }
        }
        m mVar2 = this.f49921e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> listI2 = dVar2.i();
            for (int i10 = 0; i10 < listI2.size(); i10++) {
                Path path2 = listI2.get(i10).getPath();
                path2.transform(dVar2.j());
                this.f49917a.addPath(path2);
            }
        } else {
            this.f49917a.set(mVar2.getPath());
        }
        this.f49919c.op(this.f49917a, this.f49918b, op);
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < this.f49921e.size(); i10++) {
            this.f49921e.get(i10).b(list, list2);
        }
    }

    @Override // p199p2.j
    public void f(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f49921e.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // p199p2.m
    public Path getPath() {
        this.f49919c.reset();
        if (this.f49922f.d()) {
            return this.f49919c;
        }
        int i10 = a.f49923a[this.f49922f.b().ordinal()];
        if (i10 == 1) {
            a();
        } else if (i10 == 2) {
            c(Path.Op.UNION);
        } else if (i10 == 3) {
            c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            c(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            c(Path.Op.XOR);
        }
        return this.f49919c;
    }
}
