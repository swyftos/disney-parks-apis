package z2;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0017J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0019J-\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010\u000fJ\r\u0010$\u001a\u00020\u0002¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0016¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\r¢\u0006\u0004\b(\u0010)R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010*R\u0016\u0010,\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010+R\u0011\u0010\"\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b-\u0010%¨\u0006."}, d2 = {"Lz2/z;", "", "", "initialCapacity", "<init>", "(I)V", "", "stack", "j", "([I)[I", "start", "end", "elSize", "", "i", "(III)V", "e", "(III)I", "l", "(II)V", "a", "b", "", "(II)Z", "index", "(I)I", "oldStart", "oldEnd", "newStart", "newEnd", "h", "(IIII)V", "x", "y", "size", "g", "f", "()I", "d", "()Z", "k", "()V", "[I", "I", "lastIndex", "c", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyersDiff.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/IntStack\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,488:1\n57#2,4:489\n*S KotlinDebug\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/IntStack\n*L\n440#1:489,4\n*E\n"})
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private int[] stack;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int lastIndex;

    public z(int i6) {
        this.stack = new int[i6];
    }

    private final boolean a(int a6, int b6) {
        int[] iArr = this.stack;
        int i6 = iArr[a6];
        int i7 = iArr[b6];
        return i6 < i7 || (i6 == i7 && iArr[a6 + 1] <= iArr[b6 + 1]);
    }

    private final int e(int start, int end, int elSize) {
        int i6 = start - elSize;
        while (start < end) {
            if (a(start, end)) {
                i6 += elSize;
                l(i6, start);
            }
            start += elSize;
        }
        int i7 = i6 + elSize;
        l(i7, end);
        return i7;
    }

    private final void i(int start, int end, int elSize) {
        if (start < end) {
            int iE = e(start, end, elSize);
            i(start, iE - elSize, elSize);
            i(iE + elSize, end, elSize);
        }
    }

    private final int[] j(int[] stack) {
        int[] iArrCopyOf = Arrays.copyOf(stack, stack.length * 2);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.stack = iArrCopyOf;
        return iArrCopyOf;
    }

    private final void l(int i6, int j6) {
        int[] iArr = this.stack;
        c1.i(iArr, i6, j6);
        c1.i(iArr, i6 + 1, j6 + 1);
        c1.i(iArr, i6 + 2, j6 + 2);
    }

    public final int b(int index) {
        return this.stack[index];
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getLastIndex() {
        return this.lastIndex;
    }

    public final boolean d() {
        return this.lastIndex != 0;
    }

    public final int f() {
        int[] iArr = this.stack;
        int i6 = this.lastIndex - 1;
        this.lastIndex = i6;
        return iArr[i6];
    }

    public final void g(int x5, int y5, int size) {
        int i6 = this.lastIndex;
        int[] iArrJ = this.stack;
        int i7 = i6 + 3;
        if (i7 >= iArrJ.length) {
            iArrJ = j(iArrJ);
        }
        iArrJ[i6] = x5 + size;
        iArrJ[i6 + 1] = y5 + size;
        iArrJ[i6 + 2] = size;
        this.lastIndex = i7;
    }

    public final void h(int oldStart, int oldEnd, int newStart, int newEnd) {
        int i6 = this.lastIndex;
        int[] iArrJ = this.stack;
        int i7 = i6 + 4;
        if (i7 >= iArrJ.length) {
            iArrJ = j(iArrJ);
        }
        iArrJ[i6] = oldStart;
        iArrJ[i6 + 1] = oldEnd;
        iArrJ[i6 + 2] = newStart;
        iArrJ[i6 + 3] = newEnd;
        this.lastIndex = i7;
    }

    public final void k() {
        int i6 = this.lastIndex;
        if (!(i6 % 3 == 0)) {
            w2.a.b("Array size not a multiple of 3");
        }
        if (i6 > 3) {
            i(0, i6 - 3, 3);
        }
    }
}
