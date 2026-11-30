package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/v;", "Lkotlinx/coroutines/k2;", "Lkotlinx/coroutines/u;", "Lkotlinx/coroutines/w;", "childJob", "<init>", "(Lkotlinx/coroutines/w;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "", "c", "(Ljava/lang/Throwable;)Z", "e", "Lkotlinx/coroutines/w;", "Lkotlinx/coroutines/f2;", "getParent", "()Lkotlinx/coroutines/f2;", "parent", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v extends k2 implements u {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final w childJob;

    public v(@NotNull w wVar) {
        this.childJob = wVar;
    }

    @Override // kotlinx.coroutines.u
    public boolean c(@NotNull Throwable cause) {
        return t().P(cause);
    }

    @Override // kotlinx.coroutines.u
    @NotNull
    public f2 getParent() {
        return t();
    }

    @Override // kotlinx.coroutines.k2
    public boolean u() {
        return true;
    }

    @Override // kotlinx.coroutines.k2
    public void v(@Nullable Throwable cause) {
        this.childJob.c(t());
    }
}
