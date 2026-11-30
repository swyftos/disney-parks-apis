package pd;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pd.n;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\u0007\u0010\r\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lpd/n;", "T", "", "Lpd/q;", "listener", "<init>", "(Lpd/q;)V", "a", "Lpd/q;", "b", "()Lpd/q;", "", "Ljava/lang/String;", "()Ljava/lang/String;", "id", "Lpd/b;", "Lpd/h;", "Lpd/j;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class n<T extends n<T>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final q<T> listener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String id;

    public /* synthetic */ n(q qVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(qVar);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final q<T> b() {
        return this.listener;
    }

    private n(q<T> qVar) {
        this.listener = qVar;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.id = string;
    }
}
