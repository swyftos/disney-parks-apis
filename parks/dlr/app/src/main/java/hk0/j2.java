package hk0;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j2 implements p4, f8 {
    public ro a;
    public volatile boolean b;

    public static void d(ro roVar) {
        if (roVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : roVar.d) {
            if (obj instanceof p4) {
                try {
                    ((p4) obj).b();
                } catch (Throwable th) {
                    gd.a(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new e8(arrayList);
            }
            throw cc.b((Throwable) arrayList.get(0));
        }
    }

    @Override // hk0.f8
    public final boolean a(p4 p4Var) {
        Objects.requireNonNull(p4Var, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        ro roVar = this.a;
                        if (roVar == null) {
                            roVar = new ro();
                            this.a = roVar;
                        }
                        roVar.a(p4Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        p4Var.b();
        return false;
    }

    @Override // hk0.f8
    public final boolean b(p4 p4Var) {
        if (!c(p4Var)) {
            return false;
        }
        p4Var.b();
        return true;
    }

    @Override // hk0.f8
    public final boolean c(p4 p4Var) {
        Object obj;
        int i;
        Object obj2;
        int i2;
        Object obj3;
        Objects.requireNonNull(p4Var, "disposable is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                ro roVar = this.a;
                if (roVar != null) {
                    Object[] objArr = roVar.d;
                    int i3 = roVar.a;
                    int iHashCode = p4Var.hashCode() * (-1640531527);
                    int i4 = (iHashCode ^ (iHashCode >>> 16)) & i3;
                    Object obj4 = objArr[i4];
                    if (obj4 != null) {
                        if (obj4.equals(p4Var)) {
                            roVar.b--;
                            loop0: while (true) {
                                int i5 = i4 + 1;
                                while (true) {
                                    i2 = i5 & i3;
                                    obj3 = objArr[i2];
                                    if (obj3 != null) {
                                        int iHashCode2 = obj3.hashCode() * (-1640531527);
                                        int i6 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i3;
                                        if (i4 > i2) {
                                            if (i4 >= i6 && i6 > i2) {
                                                break;
                                            }
                                            i5 = i2 + 1;
                                        } else {
                                            if (i4 >= i6 || i6 > i2) {
                                                break;
                                                break;
                                            }
                                            i5 = i2 + 1;
                                        }
                                    } else {
                                        break loop0;
                                    }
                                }
                                objArr[i4] = obj3;
                                i4 = i2;
                            }
                            objArr[i4] = null;
                        } else {
                            do {
                                i4 = (i4 + 1) & i3;
                                obj = objArr[i4];
                                if (obj == null) {
                                }
                            } while (!obj.equals(p4Var));
                            roVar.b--;
                            loop3: while (true) {
                                int i7 = i4 + 1;
                                while (true) {
                                    i = i7 & i3;
                                    obj2 = objArr[i];
                                    if (obj2 != null) {
                                        int iHashCode3 = obj2.hashCode() * (-1640531527);
                                        int i8 = (iHashCode3 ^ (iHashCode3 >>> 16)) & i3;
                                        if (i4 > i) {
                                            if (i4 >= i8 && i8 > i) {
                                                break;
                                            }
                                            i7 = i + 1;
                                        } else {
                                            if (i4 >= i8 || i8 > i) {
                                                break;
                                                break;
                                            }
                                            i7 = i + 1;
                                        }
                                    } else {
                                        break loop3;
                                    }
                                }
                                objArr[i4] = obj2;
                                i4 = i;
                            }
                            objArr[i4] = null;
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

    @Override // hk0.p4
    public final void b() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                ro roVar = this.a;
                this.a = null;
                d(roVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
