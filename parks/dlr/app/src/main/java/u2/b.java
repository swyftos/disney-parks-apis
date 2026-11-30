package u2;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t2.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0011J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\rH\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u0003J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0011R$\u0010 \u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010!¨\u0006#"}, d2 = {"Lu2/b;", "", "<init>", "()V", "", "minSize", "", "i", "(I)[J", "index", "Lt2/z;", "d", "(I)J", "", "pointerIdValue", "", "g", "(J)Z", "h", "(I)Z", "f", "()Z", "value", "a", "", "j", "(IJ)V", "b", "c", "I", "e", "()I", "size", "[J", "internalArray", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private long[] internalArray = new long[2];

    private final long[] i(int minSize) {
        long[] jArr = this.internalArray;
        long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(minSize, jArr.length * 2));
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        this.internalArray = jArrCopyOf;
        return jArrCopyOf;
    }

    public final boolean a(long value) {
        if (c(value)) {
            return false;
        }
        j(this.size, value);
        return true;
    }

    public final void b() {
        this.size = 0;
    }

    public final boolean c(long pointerIdValue) {
        int i6 = this.size;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.internalArray[i7] == pointerIdValue) {
                return true;
            }
        }
        return false;
    }

    public final long d(int index) {
        return z.a(this.internalArray[index]);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final boolean f() {
        return this.size == 0;
    }

    public final boolean g(long pointerIdValue) {
        int i6 = this.size;
        int i7 = 0;
        while (i7 < i6) {
            if (pointerIdValue == this.internalArray[i7]) {
                int i8 = this.size - 1;
                while (i7 < i8) {
                    long[] jArr = this.internalArray;
                    int i9 = i7 + 1;
                    jArr[i7] = jArr[i9];
                    i7 = i9;
                }
                this.size--;
                return true;
            }
            i7++;
        }
        return false;
    }

    public final boolean h(int index) {
        int i6 = this.size;
        if (index >= i6) {
            return false;
        }
        int i7 = i6 - 1;
        while (index < i7) {
            long[] jArr = this.internalArray;
            int i8 = index + 1;
            jArr[index] = jArr[i8];
            index = i8;
        }
        this.size--;
        return true;
    }

    public final void j(int index, long value) {
        long[] jArrI = this.internalArray;
        if (index >= jArrI.length) {
            jArrI = i(index + 1);
        }
        jArrI[index] = value;
        if (index >= this.size) {
            this.size = index + 1;
        }
    }
}
