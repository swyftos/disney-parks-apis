package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nj1 implements gc0, og1 {
    public l11 a;
    public volatile boolean b;

    public nj1() {
    }

    public static void l(l11 l11Var) {
        if (l11Var == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : l11Var.d) {
            if (obj instanceof gc0) {
                try {
                    ((gc0) obj).c();
                } catch (Throwable th) {
                    lc4.a(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new xx2(arrayList);
            }
            throw z14.b((Throwable) arrayList.get(0));
        }
    }

    @Override // com.snap.camerakit.internal.og1
    public final boolean a(gc0 gc0Var) {
        Objects.requireNonNull(gc0Var, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        l11 l11Var = this.a;
                        if (l11Var == null) {
                            l11Var = new l11(16);
                            this.a = l11Var;
                        }
                        l11Var.b(gc0Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        gc0Var.c();
        return false;
    }

    @Override // com.snap.camerakit.internal.og1
    public final boolean b(gc0 gc0Var) {
        Object obj;
        Objects.requireNonNull(gc0Var, "disposable is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                l11 l11Var = this.a;
                if (l11Var != null) {
                    Object[] objArr = l11Var.d;
                    int i = l11Var.a;
                    int iHashCode = gc0Var.hashCode() * (-1640531527);
                    int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                    Object obj2 = objArr[i2];
                    if (obj2 != null) {
                        if (obj2.equals(gc0Var)) {
                            l11Var.a(i2, i, objArr);
                        } else {
                            do {
                                i2 = (i2 + 1) & i;
                                obj = objArr[i2];
                                if (obj == null) {
                                }
                            } while (!obj.equals(gc0Var));
                            l11Var.a(i2, i, objArr);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.og1
    public final boolean c(gc0 gc0Var) {
        if (!b(gc0Var)) {
            return false;
        }
        gc0Var.c();
        return true;
    }

    public final void k() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                l11 l11Var = this.a;
                this.a = null;
                l(l11Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b;
    }

    public nj1(gc0... gc0VarArr) {
        Objects.requireNonNull(gc0VarArr, "disposables is null");
        this.a = new l11(gc0VarArr.length + 1);
        for (gc0 gc0Var : gc0VarArr) {
            Objects.requireNonNull(gc0Var, "A Disposable in the disposables array is null");
            this.a.b(gc0Var);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                l11 l11Var = this.a;
                this.a = null;
                l(l11Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public nj1(ArrayList arrayList) {
        this.a = new l11(16);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gc0 gc0Var = (gc0) it.next();
            Objects.requireNonNull(gc0Var, "A Disposable item in the disposables sequence is null");
            this.a.b(gc0Var);
        }
    }
}
