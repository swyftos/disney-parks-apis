package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: OpReorderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f21861a;

    /* JADX INFO: compiled from: OpReorderer.java */
    interface a {
        C2393a.b a(int i10, int i11, int i12, Object obj);

        void b(C2393a.b bVar);
    }

    s(a aVar) {
        this.f21861a = aVar;
    }

    private int a(List<C2393a.b> list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f21614a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<C2393a.b> list, int i10, C2393a.b bVar, int i11, C2393a.b bVar2) {
        int i12 = bVar.f21617d;
        int i13 = bVar2.f21615b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f21615b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f21615b = i15 + bVar2.f21617d;
        }
        int i16 = bVar2.f21615b;
        if (i16 <= i12) {
            bVar.f21617d = i12 + bVar2.f21617d;
        }
        bVar2.f21615b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    private void d(List<C2393a.b> list, int i10, int i11) {
        C2393a.b bVar = list.get(i10);
        C2393a.b bVar2 = list.get(i11);
        int i12 = bVar2.f21614a;
        if (i12 == 1) {
            c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            f(list, i10, bVar, i11, bVar2);
        }
    }

    void b(List<C2393a.b> list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    void e(List<C2393a.b> list, int i10, C2393a.b bVar, int i11, C2393a.b bVar2) {
        boolean z10;
        int i12 = bVar.f21615b;
        int i13 = bVar.f21617d;
        boolean z11 = false;
        if (i12 < i13) {
            if (bVar2.f21615b == i12 && bVar2.f21617d == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (bVar2.f21615b == i13 + 1 && bVar2.f21617d == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = bVar2.f21615b;
        if (i13 < i14) {
            bVar2.f21615b = i14 - 1;
        } else {
            int i15 = bVar2.f21617d;
            if (i13 < i14 + i15) {
                bVar2.f21617d = i15 - 1;
                bVar.f21614a = 2;
                bVar.f21617d = 1;
                if (bVar2.f21617d == 0) {
                    list.remove(i11);
                    this.f21861a.b(bVar2);
                    return;
                }
                return;
            }
        }
        int i16 = bVar.f21615b;
        int i17 = bVar2.f21615b;
        C2393a.b bVarA = null;
        if (i16 <= i17) {
            bVar2.f21615b = i17 + 1;
        } else {
            int i18 = bVar2.f21617d;
            if (i16 < i17 + i18) {
                bVarA = this.f21861a.a(2, i16 + 1, (i17 + i18) - i16, null);
                bVar2.f21617d = bVar.f21615b - bVar2.f21615b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f21861a.b(bVar);
            return;
        }
        if (z10) {
            if (bVarA != null) {
                int i19 = bVar.f21615b;
                if (i19 > bVarA.f21615b) {
                    bVar.f21615b = i19 - bVarA.f21617d;
                }
                int i20 = bVar.f21617d;
                if (i20 > bVarA.f21615b) {
                    bVar.f21617d = i20 - bVarA.f21617d;
                }
            }
            int i21 = bVar.f21615b;
            if (i21 > bVar2.f21615b) {
                bVar.f21615b = i21 - bVar2.f21617d;
            }
            int i22 = bVar.f21617d;
            if (i22 > bVar2.f21615b) {
                bVar.f21617d = i22 - bVar2.f21617d;
            }
        } else {
            if (bVarA != null) {
                int i23 = bVar.f21615b;
                if (i23 >= bVarA.f21615b) {
                    bVar.f21615b = i23 - bVarA.f21617d;
                }
                int i24 = bVar.f21617d;
                if (i24 >= bVarA.f21615b) {
                    bVar.f21617d = i24 - bVarA.f21617d;
                }
            }
            int i25 = bVar.f21615b;
            if (i25 >= bVar2.f21615b) {
                bVar.f21615b = i25 - bVar2.f21617d;
            }
            int i26 = bVar.f21617d;
            if (i26 >= bVar2.f21615b) {
                bVar.f21617d = i26 - bVar2.f21617d;
            }
        }
        list.set(i10, bVar2);
        if (bVar.f21615b != bVar.f21617d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVarA != null) {
            list.add(i10, bVarA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    void f(List<C2393a.b> list, int i10, C2393a.b bVar, int i11, C2393a.b bVar2) {
        C2393a.b bVarA;
        int i12;
        int i13;
        int i14;
        int i15 = bVar.f21617d;
        int i16 = bVar2.f21615b;
        C2393a.b bVarA2 = null;
        if (i15 >= i16) {
            int i17 = bVar2.f21617d;
            if (i15 < i16 + i17) {
                bVar2.f21617d = i17 - 1;
                bVarA = this.f21861a.a(4, bVar.f21615b, 1, bVar2.f21616c);
            }
            i12 = bVar.f21615b;
            i13 = bVar2.f21615b;
            if (i12 <= i13) {
                bVar2.f21615b = i13 + 1;
            } else {
                i14 = bVar2.f21617d;
                if (i12 < i13 + i14) {
                    int i18 = (i13 + i14) - i12;
                    bVarA2 = this.f21861a.a(4, i12 + 1, i18, bVar2.f21616c);
                    bVar2.f21617d -= i18;
                }
            }
            list.set(i11, bVar);
            if (bVar2.f21617d > 0) {
                list.set(i10, bVar2);
            } else {
                list.remove(i10);
                this.f21861a.b(bVar2);
            }
            if (bVarA != null) {
                list.add(i10, bVarA);
            }
            if (bVarA2 != null) {
                list.add(i10, bVarA2);
            }
        }
        bVar2.f21615b = i16 - 1;
        bVarA = null;
        i12 = bVar.f21615b;
        i13 = bVar2.f21615b;
        if (i12 <= i13) {
            bVar2.f21615b = i13 + 1;
        } else {
            i14 = bVar2.f21617d;
            if (i12 < i13 + i14) {
                int i19 = (i13 + i14) - i12;
                bVarA2 = this.f21861a.a(4, i12 + 1, i19, bVar2.f21616c);
                bVar2.f21617d -= i19;
            }
        }
        list.set(i11, bVar);
        if (bVar2.f21617d > 0) {
            list.set(i10, bVar2);
        } else {
            list.remove(i10);
            this.f21861a.b(bVar2);
        }
        if (bVarA != null) {
            list.add(i10, bVarA);
        }
        if (bVarA2 != null) {
            list.add(i10, bVarA2);
        }
    }
}
