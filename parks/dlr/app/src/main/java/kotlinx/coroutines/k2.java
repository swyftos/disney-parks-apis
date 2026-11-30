package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlinx/coroutines/k2;", "Lbn0/p;", "Lkotlinx/coroutines/i1;", "Lkotlinx/coroutines/z1;", "<init>", "()V", "", "dispose", "", "toString", "()Ljava/lang/String;", "", "cause", "v", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/l2;", "d", "Lkotlinx/coroutines/l2;", "t", "()Lkotlinx/coroutines/l2;", "w", "(Lkotlinx/coroutines/l2;)V", "job", "", "u", "()Z", "onCancelling", "isActive", "Lkotlinx/coroutines/q2;", "a", "()Lkotlinx/coroutines/q2;", "list", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class k2 extends bn0.p implements i1, z1 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public l2 job;

    @Override // kotlinx.coroutines.z1
    @Nullable
    /* JADX INFO: renamed from: a */
    public q2 getList() {
        return null;
    }

    @Override // kotlinx.coroutines.i1
    public void dispose() {
        t().E0(this);
    }

    @Override // kotlinx.coroutines.z1
    /* JADX INFO: renamed from: isActive */
    public boolean getIsActive() {
        return true;
    }

    @NotNull
    public final l2 t() {
        l2 l2Var = this.job;
        if (l2Var != null) {
            return l2Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    @Override // bn0.p
    @NotNull
    public String toString() {
        return Continuation.a(this) + '@' + Continuation.b(this) + "[job@" + Continuation.b(t()) + AbstractJsonLexerKt.END_LIST;
    }

    public abstract boolean u();

    public abstract void v(@Nullable Throwable cause);

    public final void w(@NotNull l2 l2Var) {
        this.job = l2Var;
    }
}
