package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R0\u0010,\u001a\u00020$2\u000b\u0010&\u001a\u00070$¢\u0006\u0002\b%8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u00101\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/compose/foundation/layout/f;", "Landroidx/compose/foundation/layout/u3;", "", "type", "", "name", "<init>", "(ILjava/lang/String;)V", "Lx3/d;", "density", "Lx3/t;", "layoutDirection", "d", "(Lx3/d;Lx3/t;)I", "a", "(Lx3/d;)I", "b", "c", "Landroidx/core/view/l1;", "windowInsetsCompat", "typeMask", "", "i", "(Landroidx/core/view/l1;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "getType$foundation_layout", "Ljava/lang/String;", "Lm4/e;", "Lkotlin/jvm/internal/EnhancedNullability;", "<set-?>", "Ln1/b2;", "e", "()Lm4/e;", "g", "(Lm4/e;)V", "insets", "f", "()Z", "h", "(Z)V", "isVisible", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/AndroidWindowInsets\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,698:1\n85#2:699\n117#2,2:700\n85#2:702\n117#2,2:703\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/AndroidWindowInsets\n*L\n56#1:699\n56#1:700,2\n62#1:702\n62#1:703,2\n*E\n"})
public final class f implements u3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 insets = q4.d(m4.e.f19366e, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 isVisible = q4.d(Boolean.TRUE, null, 2, null);

    public f(int i6, @NotNull String str) {
        this.type = i6;
        this.name = str;
    }

    private final void h(boolean z5) {
        this.isVisible.setValue(Boolean.valueOf(z5));
    }

    @Override // androidx.compose.foundation.layout.u3
    public int a(@NotNull x3.d density) {
        return e().f19368b;
    }

    @Override // androidx.compose.foundation.layout.u3
    public int b(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return e().f19369c;
    }

    @Override // androidx.compose.foundation.layout.u3
    public int c(@NotNull x3.d density) {
        return e().f19370d;
    }

    @Override // androidx.compose.foundation.layout.u3
    public int d(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return e().f19367a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final m4.e e() {
        return (m4.e) this.insets.getValue();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof f) && this.type == ((f) other).type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f() {
        return ((Boolean) this.isVisible.getValue()).booleanValue();
    }

    public final void g(@NotNull m4.e eVar) {
        this.insets.setValue(eVar);
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getType() {
        return this.type;
    }

    public final void i(@NotNull androidx.core.view.l1 windowInsetsCompat, int typeMask) {
        if (typeMask == 0 || (typeMask & this.type) != 0) {
            g(windowInsetsCompat.g(this.type));
            h(windowInsetsCompat.v(this.type));
        }
    }

    @NotNull
    public String toString() {
        return this.name + '(' + e().f19367a + ", " + e().f19368b + ", " + e().f19369c + ", " + e().f19370d + ')';
    }
}
