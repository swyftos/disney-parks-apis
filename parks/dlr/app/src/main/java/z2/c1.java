package z2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aW\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001aW\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001c\u001a?\u0010$\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0016H\u0000¢\u0006\u0004\b$\u0010%\u001a#\u0010&\u001a\u00020\n*\u00020\u00162\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010(¨\u0006)"}, d2 = {"", "oldSize", "newSize", "Lz2/q;", "cb", "Lz2/z;", "d", "(IILz2/q;)Lz2/z;", "diagonals", "callback", "", "b", "(Lz2/z;Lz2/q;)V", "e", "(IILz2/q;)V", "oldStart", "oldEnd", "newStart", "newEnd", "Lz2/f;", "forward", "backward", "", "snake", "", "h", "(IIIILz2/q;[I[I[I)Z", "g", "(IIIILz2/q;[I[II[I)Z", "c", "startX", "startY", "endX", "endY", "reverse", "data", "f", "(IIIIZ[I)V", "i", "j", "([III)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyersDiff.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/MyersDiffKt\n+ 2 MyersDiff.kt\nandroidx/compose/ui/node/Snake\n*L\n1#1,488:1\n354#1:498\n354#1:499\n308#2:489\n297#2:490\n289#2:491\n301#2:492\n293#2:493\n289#2:494\n293#2:495\n297#2:496\n301#2:497\n*S KotlinDebug\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/MyersDiffKt\n*L\n196#1:498\n256#1:499\n71#1:489\n71#1:490\n71#1:491\n71#1:492\n71#1:493\n78#1:494\n80#1:495\n85#1:496\n87#1:497\n*E\n"})
public final class c1 {
    private static final void b(z zVar, q qVar) {
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < zVar.getLastIndex()) {
            int i9 = i6 + 2;
            int iB = zVar.b(i6) - zVar.b(i9);
            int iB2 = zVar.b(i6 + 1) - zVar.b(i9);
            int iB3 = zVar.b(i9);
            i6 += 3;
            while (i7 < iB) {
                qVar.b(i8, i7);
                i7++;
            }
            while (i8 < iB2) {
                qVar.c(i8);
                i8++;
            }
            while (true) {
                int i10 = iB3 - 1;
                if (iB3 > 0) {
                    qVar.d(i7, i8);
                    i7++;
                    i8++;
                    iB3 = i10;
                }
            }
        }
    }

    private static final boolean c(int i6, int i7, int i8, int i9, q qVar, int[] iArr, int[] iArr2, int i10, int[] iArr3) {
        int iB;
        int i11;
        int i12;
        int i13 = (i7 - i6) - (i9 - i8);
        boolean z5 = (i13 & 1) == 0;
        int i14 = -i10;
        for (int i15 = i14; i15 <= i10; i15 += 2) {
            if (i15 == i14 || (i15 != i10 && f.b(iArr2, i15 + 1) < f.b(iArr2, i15 - 1))) {
                iB = f.b(iArr2, i15 + 1);
                i11 = iB;
            } else {
                iB = f.b(iArr2, i15 - 1);
                i11 = iB - 1;
            }
            int i16 = i9 - ((i7 - i11) - i15);
            int i17 = ((i10 != 0 ? 1 : 0) & (i11 == iB ? 1 : 0)) + i16;
            while (true) {
                if (i11 <= i6 || i16 <= i8) {
                    break;
                }
                if (!qVar.a(i11 - 1, i16 - 1)) {
                    break;
                }
                i11--;
                i16--;
            }
            f.d(iArr2, i15, i11);
            if (z5 && (i12 = i13 - i15) >= i14 && i12 <= i10) {
                if (f.b(iArr, i12) >= i11) {
                    f(i11, i16, iB, i17, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    private static final z d(int i6, int i7, q qVar) {
        char c6 = 1;
        int i8 = ((i6 + i7) + 1) / 2;
        z zVar = new z(i8 * 3);
        z zVar2 = new z(i8 * 4);
        zVar2.h(0, i6, 0, i7);
        int i9 = (i8 * 2) + 1;
        int[] iArrA = f.a(new int[i9]);
        int[] iArrA2 = f.a(new int[i9]);
        int[] iArrB = e2.b(new int[5]);
        while (zVar2.d()) {
            int iF = zVar2.f();
            int iF2 = zVar2.f();
            int iF3 = zVar2.f();
            int iF4 = zVar2.f();
            iArrB = iArrB;
            if (h(iF4, iF3, iF2, iF, qVar, iArrA, iArrA2, iArrB)) {
                char c7 = c6;
                if (Math.min(iArrB[2] - iArrB[0], iArrB[3] - iArrB[c6]) > 0) {
                    e2.a(iArrB, zVar);
                }
                zVar2.h(iF4, iArrB[0], iF2, iArrB[c7]);
                zVar2.h(iArrB[2], iF3, iArrB[3], iF);
                c6 = c7;
            }
        }
        zVar.k();
        zVar.g(i6, i7, 0);
        return zVar;
    }

    public static final void e(int i6, int i7, @NotNull q qVar) {
        b(d(i6, i7, qVar), qVar);
    }

    public static final void f(int i6, int i7, int i8, int i9, boolean z5, @NotNull int[] iArr) {
        if (iArr.length < 5) {
            return;
        }
        iArr[0] = i6;
        iArr[1] = i7;
        iArr[2] = i8;
        iArr[3] = i9;
        iArr[4] = z5 ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final boolean g(int i6, int i7, int i8, int i9, q qVar, int[] iArr, int[] iArr2, int i10, int[] iArr3) {
        int iB;
        int i11;
        boolean z5;
        int i12 = (i7 - i6) - (i9 - i8);
        boolean z6 = true;
        boolean z7 = (Math.abs(i12) & 1) == 1;
        int i13 = -i10;
        int i14 = i13;
        while (i14 <= i10) {
            if (i14 == i13 || (i14 != i10 && f.b(iArr, i14 + 1) > f.b(iArr, i14 - 1))) {
                iB = f.b(iArr, i14 + 1);
                i11 = iB;
            } else {
                iB = f.b(iArr, i14 - 1);
                i11 = iB + 1;
            }
            int i15 = (i8 + (i11 - i6)) - i14;
            int i16 = i15 - ((i10 != 0 ? z6 : 0) & (i11 == iB ? z6 : 0));
            while (true) {
                if (i11 < i7 && i15 < i9) {
                    if (!qVar.a(i11, i15)) {
                        break;
                    }
                    i11++;
                    i15++;
                } else {
                    break;
                }
            }
            f.d(iArr, i14, i11);
            if (z7) {
                int i17 = i12 - i14;
                z5 = z6;
                if (i17 >= i13 + 1 && i17 <= i10 - 1) {
                    if (f.b(iArr2, i17) <= i11) {
                        f(iB, i16, i11, i15, false, iArr3);
                        return z5;
                    }
                }
                i14 += 2;
                z6 = z5;
            } else {
                z5 = z6;
            }
            i14 += 2;
            z6 = z5;
        }
        return false;
    }

    private static final boolean h(int i6, int i7, int i8, int i9, q qVar, int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = i7 - i6;
        int i11 = i9 - i8;
        if (i10 >= 1 && i11 >= 1) {
            int i12 = ((i10 + i11) + 1) / 2;
            int[] iArr4 = iArr;
            f.d(iArr4, 1, i6);
            int[] iArr5 = iArr2;
            f.d(iArr5, 1, i7);
            int i13 = 0;
            while (i13 < i12) {
                if (g(i6, i7, i8, i9, qVar, iArr4, iArr5, i13, iArr3) || c(i6, i7, i8, i9, qVar, iArr, iArr2, i13, iArr3)) {
                    return true;
                }
                i13++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(int[] iArr, int i6, int i7) {
        int i8 = iArr[i6];
        iArr[i6] = iArr[i7];
        iArr[i7] = i8;
    }
}
