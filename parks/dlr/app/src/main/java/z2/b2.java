package z2;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122 \u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\"\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, d2 = {"Lz2/b2;", "", "<init>", "()V", "Landroidx/compose/ui/layout/b0;", "ruler", "", "defaultValue", "c", "(Landroidx/compose/ui/layout/b0;F)F", "value", "", "e", "(Landroidx/compose/ui/layout/b0;F)V", "", "b", "(Landroidx/compose/ui/layout/b0;)Z", "isLookingAhead", "Lz2/s0;", "node", "Landroidx/collection/t0;", "Landroidx/collection/u0;", "Lz2/n2;", "Lz2/j0;", "rulerReaders", "d", "(ZLz2/s0;Landroidx/collection/t0;)V", "a", "", "I", "size", "", "[Landroidx/compose/ui/layout/b0;", "rulers", "", "[F", "values", "", "[B", "accessFlags", "Landroidx/collection/u0;", "layoutNodes", "f", "newRulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/RulerTrackingMap\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,686:1\n231#2,3:687\n200#2,7:690\n211#2,3:698\n214#2,9:702\n234#2:711\n231#2,3:712\n200#2,7:715\n211#2,3:723\n214#2,9:727\n234#2:736\n1399#3:697\n1270#3:701\n1399#3:722\n1270#3:726\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/RulerTrackingMap\n*L\n639#1:687,3\n639#1:690,7\n639#1:698,3\n639#1:702,9\n639#1:711\n646#1:712,3\n646#1:715,7\n646#1:723,3\n646#1:727,9\n646#1:736\n639#1:697\n639#1:701\n646#1:722\n646#1:726\n*E\n"})
final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.ui.layout.b0[] rulers = new androidx.compose.ui.layout.b0[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private float[] values = new float[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private byte[] accessFlags = new byte[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.collection.u0<n2<j0>> layoutNodes = androidx.collection.i1.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.u0<androidx.compose.ui.layout.b0> newRulers = androidx.collection.i1.b();

    public final void a() {
        int i6 = this.size;
        for (int i7 = 0; i7 < i6; i7++) {
            this.rulers[i7] = null;
            this.values[i7] = Float.NaN;
            this.accessFlags[i7] = 0;
        }
        this.size = 0;
    }

    public final boolean b(@NotNull androidx.compose.ui.layout.b0 ruler) {
        return ArraysKt.contains(this.rulers, ruler);
    }

    public final float c(@NotNull androidx.compose.ui.layout.b0 ruler, float defaultValue) {
        int iIndexOf = ArraysKt.indexOf(this.rulers, ruler);
        return iIndexOf < 0 ? defaultValue : this.values[iIndexOf];
    }

    /* JADX WARN: Code duplicated, block: B:64:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x012c A[LOOP:5: B:51:0x00f1->B:65:0x012c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x012f A[EDGE_INSN: B:84:0x012f->B:66:0x012f BREAK  A[LOOP:5: B:51:0x00f1->B:65:0x012c], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(boolean isLookingAhead, @NotNull s0 node, @Nullable androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> rulerReaders) {
        char c6;
        char c7;
        long j6;
        long j7;
        j0 j0Var;
        char c8;
        int i6 = this.size;
        for (int i7 = 0; i7 < i6; i7++) {
            byte b6 = this.accessFlags[i7];
            if (b6 == 3) {
                androidx.collection.u0<androidx.compose.ui.layout.b0> u0Var = this.newRulers;
                androidx.compose.ui.layout.b0 b0Var = this.rulers[i7];
                Intrinsics.checkNotNull(b0Var);
                u0Var.x(b0Var);
            } else if (b6 != 0 && rulerReaders != null) {
                androidx.compose.ui.layout.b0 b0Var2 = this.rulers[i7];
                Intrinsics.checkNotNull(b0Var2);
                androidx.collection.u0<n2<j0>> u0VarU = rulerReaders.u(b0Var2);
                if (u0VarU != null) {
                    this.layoutNodes.v(u0VarU);
                }
            }
        }
        int i8 = this.size;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            c6 = 2;
            if (i9 >= i8) {
                break;
            }
            byte[] bArr = this.accessFlags;
            if (bArr[i9] == 2) {
                i10++;
            } else if (i10 > 0) {
                androidx.compose.ui.layout.b0[] b0VarArr = this.rulers;
                b0VarArr[i9 - i10] = b0VarArr[i9];
            }
            bArr[i9] = 2;
            i9++;
        }
        int i11 = this.size;
        for (int i12 = i11 - i10; i12 < i11; i12++) {
            this.rulers[i12] = null;
        }
        this.size -= i10;
        s0 s0VarG1 = node.G1();
        androidx.collection.u0<androidx.compose.ui.layout.b0> u0Var2 = this.newRulers;
        Object[] objArr = u0Var2.elements;
        long[] jArr = u0Var2.metadata;
        int length = jArr.length - 2;
        char c9 = 7;
        if (length >= 0) {
            int i13 = 0;
            j6 = 128;
            while (true) {
                long j8 = jArr[i13];
                j7 = 255;
                if ((((~j8) << c9) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j8 & 255) < 128) {
                            (s0VarG1 == null ? node : s0VarG1).M1((androidx.compose.ui.layout.b0) objArr[(i13 << 3) + i15]);
                        }
                        j8 >>= 8;
                        i15++;
                        c6 = c6;
                        c9 = c9;
                    }
                    c8 = c6;
                    c7 = c9;
                    if (i14 != 8) {
                        break;
                    }
                } else {
                    c8 = c6;
                    c7 = c9;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
                c6 = c8;
                c9 = c7;
            }
        } else {
            c7 = 7;
            j6 = 128;
            j7 = 255;
        }
        this.newRulers.m();
        androidx.collection.u0<n2<j0>> u0Var3 = this.layoutNodes;
        Object[] objArr2 = u0Var3.elements;
        long[] jArr2 = u0Var3.metadata;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i16 = 0;
            while (true) {
                long j9 = jArr2[i16];
                if ((((~j9) << c7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i16 != length2) {
                        break;
                        break;
                    }
                    i16++;
                } else {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j9 & j7) < j6 && (j0Var = (j0) ((n2) objArr2[(i16 << 3) + i18]).get()) != null) {
                            if (isLookingAhead) {
                                j0Var.B1(false);
                            } else {
                                j0Var.F1(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i17 != 8) {
                        break;
                    } else if (i16 != length2) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
        }
        this.layoutNodes.m();
    }

    public final void e(@NotNull androidx.compose.ui.layout.b0 ruler, float value) {
        int iIndexOf = ArraysKt.indexOf(this.rulers, ruler);
        if (iIndexOf >= 0) {
            float[] fArr = this.values;
            if (fArr[iIndexOf] != value) {
                fArr[iIndexOf] = value;
                this.accessFlags[iIndexOf] = 1;
                return;
            } else {
                byte[] bArr = this.accessFlags;
                if (bArr[iIndexOf] == 2) {
                    bArr[iIndexOf] = 0;
                    return;
                }
                return;
            }
        }
        int i6 = this.size;
        androidx.compose.ui.layout.b0[] b0VarArr = this.rulers;
        if (i6 == b0VarArr.length) {
            int i7 = i6 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(b0VarArr, i7);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.rulers = (androidx.compose.ui.layout.b0[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(this.values, i7);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.values = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(this.accessFlags, i7);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.accessFlags = bArrCopyOf;
        }
        this.rulers[i6] = ruler;
        this.accessFlags[i6] = 3;
        this.values[i6] = value;
        this.size++;
    }
}
