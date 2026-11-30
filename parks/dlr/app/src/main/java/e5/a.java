package e5;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<C> f11331a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11332b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f11333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC0147a<C, T, A> f11335e;

    /* JADX INFO: renamed from: e5.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0147a<C, T, A> {
        public abstract void a(C c6, T t5, int i6, A a6);
    }

    public a(AbstractC0147a<C, T, A> abstractC0147a) {
        this.f11335e = abstractC0147a;
    }

    private boolean b(int i6) {
        int i7;
        if (i6 < 64) {
            return (this.f11332b & (1 << i6)) != 0;
        }
        long[] jArr = this.f11333c;
        if (jArr != null && (i7 = (i6 / 64) - 1) < jArr.length) {
            return ((1 << (i6 % 64)) & jArr[i7]) != 0;
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void d(T t5, int i6, A a6, int i7, int i8, long j6) {
        long j7 = 1;
        while (i7 < i8) {
            if ((j6 & j7) == 0) {
                this.f11335e.a(this.f11331a.get(i7), t5, i6, a6);
            }
            j7 <<= 1;
            i7++;
        }
    }

    private void e(T t5, int i6, A a6) {
        d(t5, i6, a6, 0, Math.min(64, this.f11331a.size()), this.f11332b);
    }

    private void f(T t5, int i6, A a6) {
        int size = this.f11331a.size();
        long[] jArr = this.f11333c;
        int length = jArr == null ? -1 : jArr.length - 1;
        g(t5, i6, a6, length);
        d(t5, i6, a6, (length + 2) * 64, size, 0L);
    }

    private void g(T t5, int i6, A a6, int i7) {
        if (i7 < 0) {
            e(t5, i6, a6);
            return;
        }
        long j6 = this.f11333c[i7];
        int i8 = (i7 + 1) * 64;
        int iMin = Math.min(this.f11331a.size(), i8 + 64);
        g(t5, i6, a6, i7 - 1);
        d(t5, i6, a6, i8, iMin, j6);
    }

    private void h(int i6, long j6) {
        long j7 = Long.MIN_VALUE;
        for (int i7 = i6 + 63; i7 >= i6; i7--) {
            if ((j6 & j7) != 0) {
                this.f11331a.remove(i7);
            }
            j7 >>>= 1;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized a<C, T, A> clone() {
        a<C, T, A> aVar;
        CloneNotSupportedException e6;
        try {
            aVar = (a) super.clone();
            try {
                aVar.f11332b = 0L;
                aVar.f11333c = null;
                aVar.f11334d = 0;
                aVar.f11331a = new ArrayList();
                int size = this.f11331a.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (!b(i6)) {
                        aVar.f11331a.add(this.f11331a.get(i6));
                    }
                }
            } catch (CloneNotSupportedException e7) {
                e6 = e7;
                e6.printStackTrace();
            }
        } catch (CloneNotSupportedException e8) {
            aVar = null;
            e6 = e8;
        }
        return aVar;
    }

    public synchronized void c(T t5, int i6, A a6) {
        try {
            this.f11334d++;
            f(t5, i6, a6);
            int i7 = this.f11334d - 1;
            this.f11334d = i7;
            if (i7 == 0) {
                long[] jArr = this.f11333c;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j6 = this.f11333c[length];
                        if (j6 != 0) {
                            h((length + 1) * 64, j6);
                            this.f11333c[length] = 0;
                        }
                    }
                }
                long j7 = this.f11332b;
                if (j7 != 0) {
                    h(0, j7);
                    this.f11332b = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
