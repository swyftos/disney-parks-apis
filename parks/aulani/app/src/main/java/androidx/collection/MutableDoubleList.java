package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DoubleList.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u0011\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\bJ\u0011\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086\bJ\u0018\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001J\u0018\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0003J\u0011\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\u0002J\u0011\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u000bH\u0086\nJ\u0011\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086\u0002J\u0011\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0001H\u0086\nJ\u0011\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u000bH\u0086\nJ\u0011\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086\nJ\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0001J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0017\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u0003J\u001a\u0010\u0018\u001a\u00020\f2\b\b\u0001\u0010\u0019\u001a\u00020\u00032\b\b\u0001\u0010\u001a\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0001J\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u001b\u0010\u001c\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002J\u0006\u0010\u001d\u001a\u00020\fJ\u0006\u0010\u001e\u001a\u00020\fJ\u0010\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\u0003R\u0012\u0010\u0005\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006!"}, d2 = {"Landroidx/collection/MutableDoubleList;", "Landroidx/collection/DoubleList;", "initialCapacity", "", "(I)V", "capacity", "getCapacity", "()I", "add", "", "element", "", "", "index", "addAll", "elements", "", "clear", "ensureCapacity", "minusAssign", "plusAssign", "remove", "removeAll", "removeAt", "removeRange", "start", "end", "retainAll", "set", "sort", "sortDescending", "trim", "minCapacity", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MutableDoubleList extends DoubleList {
    public MutableDoubleList() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public MutableDoubleList(int r2) {
        super(r2, null);
    }

    public /* synthetic */ MutableDoubleList(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 16;
    L5:
        this(r1);
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final boolean add(double r4) {
        ensureCapacity(this._size + 1);
        this.content[this._size] = r4;
        this._size++;
        return true;
    }

    public final void add(int r4, double r5) {
        if (r4 >= 0) goto L4;
    L6:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
    L7:
        ensureCapacity(this._size + 1);
        double[] r0 = this.content;
        if (r4 == this._size) goto L10;
        ArraysKt.copyInto(r0, r0, r4 + 1, r4, this._size);
    L10:
        r0[r4] = r5;
        this._size++;
        return;
    L4:
        if (r4 > this._size) goto L6;
        goto L6
    }

    public final boolean addAll(int r9, double[] r10) {
        Intrinsics.checkNotNullParameter(r10, "elements");
        if (r9 >= 0) goto L5;
    L7:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("");
    L9:
        if (r10.length != 0) goto L12;
        return false;
    L12:
        ensureCapacity(this._size + r10.length);
        double[] r2 = this.content;
        if (r9 == this._size) goto L15;
        ArraysKt.copyInto(r2, r2, r10.length + r9, r9, this._size);
    L15:
        ArraysKt.copyInto$default(r10, r2, r9, 0, 0, 12, null);
        this._size += r10.length;
        return true;
    L5:
        if (r9 > this._size) goto L7;
        goto L7
    }

    public final boolean addAll(int r5, DoubleList r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        if (r5 >= 0) goto L5;
    L7:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("");
    L9:
        if (r6._size != 0) goto L11;
        return false;
    L11:
        ensureCapacity(this._size + r6._size);
        double[] r0 = this.content;
        if (r5 == this._size) goto L14;
        ArraysKt.copyInto(r0, r0, r6._size + r5, r5, this._size);
    L14:
        ArraysKt.copyInto(r6.content, r0, r5, 0, r6._size);
        this._size += r6._size;
        return true;
    L5:
        if (r5 > this._size) goto L7;
        goto L7
    }

    public final boolean addAll(DoubleList r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return addAll(this._size, r2);
    }

    public final boolean addAll(double[] r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return addAll(this._size, r2);
    }

    public final void plusAssign(DoubleList r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        addAll(this._size, r2);
    }

    public final void plusAssign(double[] r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        addAll(this._size, r2);
    }

    public final void clear() {
        this._size = 0;
    }

    public static /* synthetic */ void trim$default(MutableDoubleList r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = r0._size;
    L5:
        r0.trim(r1);
    }

    public final void trim(int r2) {
        int r3 = Math.max(r2, this._size);
        if (this.content.length <= r3) goto L6;
        double[] r4 = Arrays.copyOf(this.content, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(...)");
        this.content = r4;
        return;
    }

    public final void ensureCapacity(int r3) {
        double[] r0 = this.content;
        if (r0.length >= r3) goto L6;
        double[] r4 = Arrays.copyOf(r0, Math.max(r3, (r0.length * 3) / 2));
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(...)");
        this.content = r4;
        return;
    }

    public final void plusAssign(double r1) {
        add(r1);
    }

    public final void minusAssign(double r1) {
        remove(r1);
    }

    public final boolean remove(double r1) {
        int r2 = indexOf(r1);
        if (r2 < 0) goto L6;
        removeAt(r2);
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(double[] r7) {
        Intrinsics.checkNotNullParameter(r7, "elements");
        int r0 = this._size;
        int r1 = r7.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L6;
        remove(r7[r3]);
        r3 = r3 + 1;
        goto L3
    L6:
        if (r0 == this._size) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean removeAll(DoubleList r8) {
        Intrinsics.checkNotNullParameter(r8, "elements");
        int r0 = this._size;
        int r1 = r8._size - 1;
        if (r1 < 0) goto L9;
        int r4 = 0;
    L5:
        remove(r8.get(r4));
        if (r4 == r1) goto L9;
        r4 = r4 + 1;
    L9:
        if (r0 == this._size) goto L11;
        return true;
    L11:
        return false;
    }

    public final double removeAt(int r6) {
        if (r6 >= 0) goto L4;
    L6:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
    L7:
        double[] r0 = this.content;
        double r1 = r0[r6];
        if (r6 == (this._size - 1)) goto L10;
        ArraysKt.copyInto(r0, r0, r6, r6 + 1, this._size);
    L10:
        this._size--;
        return r1;
    L4:
        if (r6 >= this._size) goto L6;
        goto L6
    }

    public final void removeRange(int r4, int r5) {
        if (r4 >= 0) goto L4;
    L9:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
    L10:
        if (r5 >= r4) goto L12;
        RuntimeHelpersKt.throwIllegalArgumentException("The end index must be < start index");
    L12:
        if (r5 != r4) goto L14;
        return;
    L14:
        if (r5 >= this._size) goto L16;
        ArraysKt.copyInto(this.content, this.content, r4, r5, this._size);
    L16:
        this._size -= r5 - r4;
        return;
    L4:
        if (r4 > this._size) goto L9;
        if (r5 < 0) goto L9;
        if (r5 > this._size) goto L9;
        goto L9
    }

    public final boolean retainAll(double[] r13) {
        Intrinsics.checkNotNullParameter(r13, "elements");
        int r0 = this._size;
        double[] r1 = this.content;
        int r2 = this._size - 1;
    L3:
        int r5 = -1;
        if ((-1) >= r2) goto L18;
        double r6 = r1[r2];
        int r8 = r13.length;
        int r9 = 0;
    L6:
        if (r9 >= r8) goto L14;
        if (r13[r9] != r6) goto L10;
        boolean r10 = true;
    L11:
        if (r10 == true) goto L12;
        r9 = r9 + 1;
        goto L6
    L12:
        r5 = r9;
        goto L14
    L10:
        r10 = false;
    L14:
        if (r5 >= 0) goto L16;
        removeAt(r2);
    L16:
        r2 = r2 - 1;
        goto L3
    L18:
        if (r0 == this._size) goto L20;
        return true;
    L20:
        return false;
    }

    public final boolean retainAll(DoubleList r7) {
        Intrinsics.checkNotNullParameter(r7, "elements");
        int r0 = this._size;
        double[] r1 = this.content;
        int r2 = this._size - 1;
    L4:
        if ((-1) >= r2) goto L10;
        if (r7.contains(r1[r2]) == true) goto L8;
        removeAt(r2);
    L8:
        r2 = r2 - 1;
        goto L4
    L10:
        if (r0 == this._size) goto L12;
        return true;
    L12:
        return false;
    }

    public final double set(int r3, double r4) {
        if (r3 >= 0) goto L4;
    L6:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
    L7:
        double[] r2 = this.content;
        double r0 = r2[r3];
        r2[r3] = r4;
        return r0;
    L4:
        if (r3 >= this._size) goto L6;
        goto L6
    }

    public final void sort() {
        if (this._size != 0) goto L5;
        return;
    L5:
        ArraysKt.sort(this.content, 0, this._size);
    }

    public final void sortDescending() {
        if (this._size != 0) goto L5;
        return;
    L5:
        ArraysKt.sortDescending(this.content, 0, this._size);
    }

    public final void minusAssign(double[] r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        remove(r5[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void minusAssign(DoubleList r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        double[] r0 = r5.content;
        int r6 = r5._size;
        int r1 = 0;
    L3:
        if (r1 >= r6) goto L5;
        remove(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }
}
