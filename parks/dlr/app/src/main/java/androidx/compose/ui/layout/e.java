package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0019\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\f\u0010\u0013¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/layout/e;", "Landroidx/compose/ui/layout/x;", "", "rulers", "<init>", "([Landroidx/compose/ui/layout/x;)V", "", "toString", "()Ljava/lang/String;", "b", "[Landroidx/compose/ui/layout/x;", "Landroidx/compose/ui/layout/i0;", "c", "Landroidx/compose/ui/layout/i0;", "()Landroidx/compose/ui/layout/i0;", "left", "Landroidx/compose/ui/layout/d;", "d", "Landroidx/compose/ui/layout/d;", "()Landroidx/compose/ui/layout/d;", "top", "e", "a", "right", "f", "bottom", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x[] rulers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i0 left;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d top;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i0 right;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d bottom;

    public e(@NotNull x[] xVarArr) {
        this.rulers = xVarArr;
        i0.Companion companion = i0.INSTANCE;
        int length = xVarArr.length;
        i0[] i0VarArr = new i0[length];
        for (int i6 = 0; i6 < length; i6++) {
            i0VarArr[i6] = this.rulers[i6].getLeft();
        }
        this.left = companion.b(i0VarArr);
        d.Companion companion2 = d.INSTANCE;
        int length2 = this.rulers.length;
        d[] dVarArr = new d[length2];
        for (int i7 = 0; i7 < length2; i7++) {
            dVarArr[i7] = this.rulers[i7].getTop();
        }
        this.top = companion2.a(dVarArr);
        i0.Companion companion3 = i0.INSTANCE;
        int length3 = this.rulers.length;
        i0[] i0VarArr2 = new i0[length3];
        for (int i8 = 0; i8 < length3; i8++) {
            i0VarArr2[i8] = this.rulers[i8].getRight();
        }
        this.right = companion3.c(i0VarArr2);
        d.Companion companion4 = d.INSTANCE;
        int length4 = this.rulers.length;
        d[] dVarArr2 = new d[length4];
        for (int i9 = 0; i9 < length4; i9++) {
            dVarArr2[i9] = this.rulers[i9].getBottom();
        }
        this.bottom = companion4.b(dVarArr2);
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public i0 getRight() {
        return this.right;
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public i0 getLeft() {
        return this.left;
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public d getBottom() {
        return this.bottom;
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public d getTop() {
        return this.top;
    }

    @NotNull
    public String toString() {
        return ArraysKt.joinToString$default(this.rulers, (CharSequence) null, "innermostOf(", ")", 0, (CharSequence) null, (Function1) null, 57, (Object) null);
    }
}
