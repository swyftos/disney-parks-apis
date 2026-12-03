package p082q2;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p106v2.h;

/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@TargetApi(19)
public class l implements m, j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19483d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f19485f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f19480a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f19481b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f19482c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<m> f19484e = new ArrayList();

    /* JADX INFO: compiled from: MergePathsContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19486a;

        static {
            int[] iArr = new int[h.a.values().length];
            f19486a = iArr;
            try {
                iArr[h.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19486a[h.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19486a[h.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19486a[h.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19486a[h.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(h hVar) {
        this.f19483d = hVar.c();
        this.f19485f = hVar;
    }

    private void a() {
        for (int i5 = 0; i5 < this.f19484e.size(); i5++) {
            this.f19482c.addPath(this.f19484e.get(i5).getPath());
        }
    }

    @TargetApi(19)
    private void c(Path.Op op) {
        this.f19481b.reset();
        this.f19480a.reset();
        for (int size = this.f19484e.size() - 1; size >= 1; size--) {
            m mVar = this.f19484e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List<m> listI = dVar.i();
                for (int size2 = listI.size() - 1; size2 >= 0; size2--) {
                    Path path = listI.get(size2).getPath();
                    path.transform(dVar.j());
                    this.f19481b.addPath(path);
                }
            } else {
                this.f19481b.addPath(mVar.getPath());
            }
        }
        m mVar2 = this.f19484e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> listI2 = dVar2.i();
            for (int i5 = 0; i5 < listI2.size(); i5++) {
                Path path2 = listI2.get(i5).getPath();
                path2.transform(dVar2.j());
                this.f19480a.addPath(path2);
            }
        } else {
            this.f19480a.set(mVar2.getPath());
        }
        this.f19482c.op(this.f19480a, this.f19481b, op);
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        for (int i5 = 0; i5 < this.f19484e.size(); i5++) {
            this.f19484e.get(i5).b(list, list2);
        }
    }

    @Override // p082q2.j
    public void f(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f19484e.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // p082q2.m
    public Path getPath() {
        this.f19482c.reset();
        if (this.f19485f.d()) {
            return this.f19482c;
        }
        int i5 = a.f19486a[this.f19485f.b().ordinal()];
        if (i5 == 1) {
            a();
        } else if (i5 == 2) {
            c(Path.Op.UNION);
        } else if (i5 == 3) {
            c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i5 == 4) {
            c(Path.Op.INTERSECT);
        } else if (i5 == 5) {
            c(Path.Op.XOR);
        }
        return this.f19482c;
    }
}
