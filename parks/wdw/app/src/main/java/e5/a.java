package e5;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a<C, T, A> implements Cloneable {
    private static final String TAG = "CallbackRegistry";
    private List<C> mCallbacks = new ArrayList();
    private long mFirst64Removed = 0;
    private int mNotificationLevel;
    private final AbstractC0147a<C, T, A> mNotifier;
    private long[] mRemainderRemoved;

    /* JADX INFO: renamed from: e5.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0147a<C, T, A> {
        public abstract void a(C c6, T t5, int i6, A a6);
    }

    public a(AbstractC0147a<C, T, A> abstractC0147a) {
        this.mNotifier = abstractC0147a;
    }

    private boolean c(int i6) {
        int i7;
        if (i6 < 64) {
            return (this.mFirst64Removed & (1 << i6)) != 0;
        }
        long[] jArr = this.mRemainderRemoved;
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
    private void e(T t5, int i6, A a6, int i7, int i8, long j6) {
        long j7 = 1;
        while (i7 < i8) {
            if ((j6 & j7) == 0) {
                this.mNotifier.a(this.mCallbacks.get(i7), t5, i6, a6);
            }
            j7 <<= 1;
            i7++;
        }
    }

    private void f(T t5, int i6, A a6) {
        e(t5, i6, a6, 0, Math.min(64, this.mCallbacks.size()), this.mFirst64Removed);
    }

    private void g(T t5, int i6, A a6) {
        int size = this.mCallbacks.size();
        long[] jArr = this.mRemainderRemoved;
        int length = jArr == null ? -1 : jArr.length - 1;
        h(t5, i6, a6, length);
        e(t5, i6, a6, (length + 2) * 64, size, 0L);
    }

    private void h(T t5, int i6, A a6, int i7) {
        if (i7 < 0) {
            f(t5, i6, a6);
            return;
        }
        long j6 = this.mRemainderRemoved[i7];
        int i8 = (i7 + 1) * 64;
        int iMin = Math.min(this.mCallbacks.size(), i8 + 64);
        h(t5, i6, a6, i7 - 1);
        e(t5, i6, a6, i8, iMin, j6);
    }

    private void j(int i6, long j6) {
        long j7 = Long.MIN_VALUE;
        for (int i7 = i6 + 63; i7 >= i6; i7--) {
            if ((j6 & j7) != 0) {
                this.mCallbacks.remove(i7);
            }
            j7 >>>= 1;
        }
    }

    private void k(int i6) {
        if (i6 < 64) {
            this.mFirst64Removed = (1 << i6) | this.mFirst64Removed;
            return;
        }
        int i7 = (i6 / 64) - 1;
        long[] jArr = this.mRemainderRemoved;
        if (jArr == null) {
            this.mRemainderRemoved = new long[this.mCallbacks.size() / 64];
        } else if (jArr.length <= i7) {
            long[] jArr2 = new long[this.mCallbacks.size() / 64];
            long[] jArr3 = this.mRemainderRemoved;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.mRemainderRemoved = jArr2;
        }
        long[] jArr4 = this.mRemainderRemoved;
        jArr4[i7] = (1 << (i6 % 64)) | jArr4[i7];
    }

    public synchronized void a(C c6) {
        try {
            if (c6 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.mCallbacks.lastIndexOf(c6);
            if (iLastIndexOf < 0 || c(iLastIndexOf)) {
                this.mCallbacks.add(c6);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized a<C, T, A> clone() {
        a<C, T, A> aVar;
        CloneNotSupportedException e6;
        try {
            aVar = (a) super.clone();
            try {
                aVar.mFirst64Removed = 0L;
                aVar.mRemainderRemoved = null;
                aVar.mNotificationLevel = 0;
                aVar.mCallbacks = new ArrayList();
                int size = this.mCallbacks.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (!c(i6)) {
                        aVar.mCallbacks.add(this.mCallbacks.get(i6));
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

    public synchronized void d(T t5, int i6, A a6) {
        try {
            this.mNotificationLevel++;
            g(t5, i6, a6);
            int i7 = this.mNotificationLevel - 1;
            this.mNotificationLevel = i7;
            if (i7 == 0) {
                long[] jArr = this.mRemainderRemoved;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j6 = this.mRemainderRemoved[length];
                        if (j6 != 0) {
                            j((length + 1) * 64, j6);
                            this.mRemainderRemoved[length] = 0;
                        }
                    }
                }
                long j7 = this.mFirst64Removed;
                if (j7 != 0) {
                    j(0, j7);
                    this.mFirst64Removed = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void i(C c6) {
        try {
            if (this.mNotificationLevel == 0) {
                this.mCallbacks.remove(c6);
            } else {
                int iLastIndexOf = this.mCallbacks.lastIndexOf(c6);
                if (iLastIndexOf >= 0) {
                    k(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
