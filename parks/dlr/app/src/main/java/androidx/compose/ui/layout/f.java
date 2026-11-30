package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u001f\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\n\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/layout/f;", "Landroidx/compose/ui/layout/j0;", "", "name", "", "rulers", "<init>", "(Ljava/lang/String;[Landroidx/compose/ui/layout/j0;)V", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "getName", "c", "[Landroidx/compose/ui/layout/j0;", "getRulers", "()[Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/x;", "d", "Landroidx/compose/ui/layout/x;", "a", "()Landroidx/compose/ui/layout/x;", "current", "e", "maximum", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.kt\nandroidx/compose/ui/layout/InnermostInsetsRulers\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,361:1\n11165#2:362\n11500#2,3:363\n11165#2:368\n11500#2,3:369\n37#3,2:366\n37#3,2:372\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.kt\nandroidx/compose/ui/layout/InnermostInsetsRulers\n*L\n294#1:362\n294#1:363,3\n296#1:368\n296#1:369,3\n294#1:366,2\n296#1:372,2\n*E\n"})
final class f implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0[] rulers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x current;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x maximum;

    public f(@Nullable String str, @NotNull j0[] j0VarArr) {
        this.name = str;
        this.rulers = j0VarArr;
        x.Companion companion = x.INSTANCE;
        ArrayList arrayList = new ArrayList(j0VarArr.length);
        for (j0 j0Var : j0VarArr) {
            arrayList.add(j0Var.getCurrent());
        }
        x[] xVarArr = (x[]) arrayList.toArray(new x[0]);
        this.current = z.b(companion, (x[]) Arrays.copyOf(xVarArr, xVarArr.length));
        x.Companion companion2 = x.INSTANCE;
        j0[] j0VarArr2 = this.rulers;
        ArrayList arrayList2 = new ArrayList(j0VarArr2.length);
        for (j0 j0Var2 : j0VarArr2) {
            arrayList2.add(j0Var2.getMaximum());
        }
        x[] xVarArr2 = (x[]) arrayList2.toArray(new x[0]);
        this.maximum = z.b(companion2, (x[]) Arrays.copyOf(xVarArr2, xVarArr2.length));
    }

    @Override // androidx.compose.ui.layout.j0
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public x getCurrent() {
        return this.current;
    }

    @Override // androidx.compose.ui.layout.j0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public x getMaximum() {
        return this.maximum;
    }

    @NotNull
    public String toString() {
        String str = this.name;
        return str == null ? ArraysKt.joinToString$default(this.rulers, (CharSequence) null, "innermostOf(", ")", 0, (CharSequence) null, (Function1) null, 57, (Object) null) : str;
    }
}
