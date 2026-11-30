package kotlinx.coroutines;

import com.disney.wdpro.dine.util.DineConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/t;", "Lkotlinx/coroutines/k2;", "Lkotlinx/coroutines/p;", DineConstants.KEY_TYPE_PERSON_CHILD, "<init>", "(Lkotlinx/coroutines/p;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "e", "Lkotlinx/coroutines/p;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t extends k2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final p<?> child;

    public t(@NotNull p<?> pVar) {
        this.child = pVar;
    }

    @Override // kotlinx.coroutines.k2
    public boolean u() {
        return true;
    }

    @Override // kotlinx.coroutines.k2
    public void v(@Nullable Throwable cause) {
        p<?> pVar = this.child;
        pVar.K(pVar.r(t()));
    }
}
