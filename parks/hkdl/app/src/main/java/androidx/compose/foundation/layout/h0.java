package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/h0;", "Lv2/d;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s3;", "", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lv2/k;", "scope", "n", "(Lv2/k;)V", "d", "Lkotlin/jvm/functions/Function1;", "e", "Landroidx/compose/foundation/layout/s3;", "oldWindowInsets", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class h0 implements v2.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function1<s3, Unit> block;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private s3 oldWindowInsets;

    /* JADX WARN: Multi-variable type inference failed */
    public h0(Function1<? super s3, Unit> function1) {
        this.block = function1;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof h0) && ((h0) other).block == this.block;
    }

    public int hashCode() {
        return this.block.hashCode();
    }

    @Override // v2.d
    public void n(v2.k scope) {
        s3 s3Var = (s3) scope.t(x3.e());
        if (Intrinsics.areEqual(s3Var, this.oldWindowInsets)) {
            return;
        }
        this.oldWindowInsets = s3Var;
        this.block.invoke(s3Var);
    }
}
