package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: OpReorderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f12509a;

    /* JADX INFO: compiled from: OpReorderer.java */
    interface a {
        C0920a.b a(int i5, int i6, int i7, Object obj);

        void b(C0920a.b bVar);
    }

    s(a aVar) {
        this.f12509a = aVar;
    }

    private int a(List<C0920a.b> list) {
        boolean z4 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f12262a != 8) {
                z4 = true;
            } else if (z4) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<C0920a.b> list, int i5, C0920a.b bVar, int i6, C0920a.b bVar2) {
        int i7 = bVar.f12265d;
        int i8 = bVar2.f12263b;
        int i9 = i7 < i8 ? -1 : 0;
        int i10 = bVar.f12263b;
        if (i10 < i8) {
            i9++;
        }
        if (i8 <= i10) {
            bVar.f12263b = i10 + bVar2.f12265d;
        }
        int i11 = bVar2.f12263b;
        if (i11 <= i7) {
            bVar.f12265d = i7 + bVar2.f12265d;
        }
        bVar2.f12263b = i11 + i9;
        list.set(i5, bVar2);
        list.set(i6, bVar);
    }

    private void d(List<C0920a.b> list, int i5, int i6) {
        C0920a.b bVar = list.get(i5);
        C0920a.b bVar2 = list.get(i6);
        int i7 = bVar2.f12262a;
        if (i7 == 1) {
            c(list, i5, bVar, i6, bVar2);
        } else if (i7 == 2) {
            e(list, i5, bVar, i6, bVar2);
        } else {
            if (i7 != 4) {
                return;
            }
            f(list, i5, bVar, i6, bVar2);
        }
    }

    void b(List<C0920a.b> list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    void e(List<C0920a.b> list, int i5, C0920a.b bVar, int i6, C0920a.b bVar2) {
        boolean z4;
        int i7 = bVar.f12263b;
        int i8 = bVar.f12265d;
        boolean z5 = false;
        if (i7 < i8) {
            if (bVar2.f12263b == i7 && bVar2.f12265d == i8 - i7) {
                z4 = false;
                z5 = true;
            } else {
                z4 = false;
            }
        } else if (bVar2.f12263b == i8 + 1 && bVar2.f12265d == i7 - i8) {
            z4 = true;
            z5 = true;
        } else {
            z4 = true;
        }
        int i9 = bVar2.f12263b;
        if (i8 < i9) {
            bVar2.f12263b = i9 - 1;
        } else {
            int i10 = bVar2.f12265d;
            if (i8 < i9 + i10) {
                bVar2.f12265d = i10 - 1;
                bVar.f12262a = 2;
                bVar.f12265d = 1;
                if (bVar2.f12265d == 0) {
                    list.remove(i6);
                    this.f12509a.b(bVar2);
                    return;
                }
                return;
            }
        }
        int i11 = bVar.f12263b;
        int i12 = bVar2.f12263b;
        C0920a.b bVarA = null;
        if (i11 <= i12) {
            bVar2.f12263b = i12 + 1;
        } else {
            int i13 = bVar2.f12265d;
            if (i11 < i12 + i13) {
                bVarA = this.f12509a.a(2, i11 + 1, (i12 + i13) - i11, null);
                bVar2.f12265d = bVar.f12263b - bVar2.f12263b;
            }
        }
        if (z5) {
            list.set(i5, bVar2);
            list.remove(i6);
            this.f12509a.b(bVar);
            return;
        }
        if (z4) {
            if (bVarA != null) {
                int i14 = bVar.f12263b;
                if (i14 > bVarA.f12263b) {
                    bVar.f12263b = i14 - bVarA.f12265d;
                }
                int i15 = bVar.f12265d;
                if (i15 > bVarA.f12263b) {
                    bVar.f12265d = i15 - bVarA.f12265d;
                }
            }
            int i16 = bVar.f12263b;
            if (i16 > bVar2.f12263b) {
                bVar.f12263b = i16 - bVar2.f12265d;
            }
            int i17 = bVar.f12265d;
            if (i17 > bVar2.f12263b) {
                bVar.f12265d = i17 - bVar2.f12265d;
            }
        } else {
            if (bVarA != null) {
                int i18 = bVar.f12263b;
                if (i18 >= bVarA.f12263b) {
                    bVar.f12263b = i18 - bVarA.f12265d;
                }
                int i19 = bVar.f12265d;
                if (i19 >= bVarA.f12263b) {
                    bVar.f12265d = i19 - bVarA.f12265d;
                }
            }
            int i20 = bVar.f12263b;
            if (i20 >= bVar2.f12263b) {
                bVar.f12263b = i20 - bVar2.f12265d;
            }
            int i21 = bVar.f12265d;
            if (i21 >= bVar2.f12263b) {
                bVar.f12265d = i21 - bVar2.f12265d;
            }
        }
        list.set(i5, bVar2);
        if (bVar.f12263b != bVar.f12265d) {
            list.set(i6, bVar);
        } else {
            list.remove(i6);
        }
        if (bVarA != null) {
            list.add(i5, bVarA);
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
    void f(List<C0920a.b> list, int i5, C0920a.b bVar, int i6, C0920a.b bVar2) {
        C0920a.b bVarA;
        int i7;
        int i8;
        int i9;
        int i10 = bVar.f12265d;
        int i11 = bVar2.f12263b;
        C0920a.b bVarA2 = null;
        if (i10 >= i11) {
            int i12 = bVar2.f12265d;
            if (i10 < i11 + i12) {
                bVar2.f12265d = i12 - 1;
                bVarA = this.f12509a.a(4, bVar.f12263b, 1, bVar2.f12264c);
            }
            i7 = bVar.f12263b;
            i8 = bVar2.f12263b;
            if (i7 <= i8) {
                bVar2.f12263b = i8 + 1;
            } else {
                i9 = bVar2.f12265d;
                if (i7 < i8 + i9) {
                    int i13 = (i8 + i9) - i7;
                    bVarA2 = this.f12509a.a(4, i7 + 1, i13, bVar2.f12264c);
                    bVar2.f12265d -= i13;
                }
            }
            list.set(i6, bVar);
            if (bVar2.f12265d > 0) {
                list.set(i5, bVar2);
            } else {
                list.remove(i5);
                this.f12509a.b(bVar2);
            }
            if (bVarA != null) {
                list.add(i5, bVarA);
            }
            if (bVarA2 != null) {
                list.add(i5, bVarA2);
            }
        }
        bVar2.f12263b = i11 - 1;
        bVarA = null;
        i7 = bVar.f12263b;
        i8 = bVar2.f12263b;
        if (i7 <= i8) {
            bVar2.f12263b = i8 + 1;
        } else {
            i9 = bVar2.f12265d;
            if (i7 < i8 + i9) {
                int i14 = (i8 + i9) - i7;
                bVarA2 = this.f12509a.a(4, i7 + 1, i14, bVar2.f12264c);
                bVar2.f12265d -= i14;
            }
        }
        list.set(i6, bVar);
        if (bVar2.f12265d > 0) {
            list.set(i5, bVar2);
        } else {
            list.remove(i5);
            this.f12509a.b(bVar2);
        }
        if (bVarA != null) {
            list.add(i5, bVarA);
        }
        if (bVarA2 != null) {
            list.add(i5, bVarA2);
        }
    }
}
