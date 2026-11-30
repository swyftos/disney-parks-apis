package t2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lt2/r0;", "Lkotlin/Function1;", "", "", "<init>", "()V", "disallowIntercept", "a", "(Z)V", "Lt2/k0;", "Lt2/k0;", "getPointerInteropFilter$ui_release", "()Lt2/k0;", "b", "(Lt2/k0;)V", "pointerInteropFilter", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r0 implements Function1<Boolean, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k0 pointerInteropFilter;

    public void a(boolean disallowIntercept) {
        k0 k0Var = this.pointerInteropFilter;
        if (k0Var != null) {
            k0Var.e(disallowIntercept);
        }
    }

    public final void b(@Nullable k0 k0Var) {
        this.pointerInteropFilter = k0Var;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
