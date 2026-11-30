package p004xi0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: xi0.q0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, d2 = {"Lxi0/q0;", "", "", "isInImmersiveMode", "Lkotlin/Function0;", "", "toggleMode", "Lkotlin/Function1;", "", "showSnackBar", "<init>", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ImmersibleScreenScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isInImmersiveMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final Function0<Unit> toggleMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final Function1<String, Unit> showSnackBar;

    /* JADX WARN: Multi-variable type inference failed */
    public ImmersibleScreenScope(boolean z, @NotNull Function0<Unit> function0, @NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function0, "toggleMode");
        Intrinsics.checkNotNullParameter(function1, "showSnackBar");
        this.isInImmersiveMode = z;
        this.toggleMode = function0;
        this.showSnackBar = function1;
    }

    @NotNull
    public final Function1<String, Unit> a() {
        return this.showSnackBar;
    }

    @NotNull
    public final Function0<Unit> b() {
        return this.toggleMode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsInImmersiveMode() {
        return this.isInImmersiveMode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImmersibleScreenScope)) {
            return false;
        }
        ImmersibleScreenScope immersibleScreenScope = (ImmersibleScreenScope) other;
        return this.isInImmersiveMode == immersibleScreenScope.isInImmersiveMode && Intrinsics.areEqual(this.toggleMode, immersibleScreenScope.toggleMode) && Intrinsics.areEqual(this.showSnackBar, immersibleScreenScope.showSnackBar);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isInImmersiveMode) * 31) + this.toggleMode.hashCode()) * 31) + this.showSnackBar.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImmersibleScreenScope(isInImmersiveMode=" + this.isInImmersiveMode + ", toggleMode=" + this.toggleMode + ", showSnackBar=" + this.showSnackBar + ")";
    }
}
