package qo0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lqo0/b;", "Lqo0/a;", "", "name", "", "isToken", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "b", "Z", "()Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class b extends a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isToken;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull String str, boolean z) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.isToken = z;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsToken() {
        return this.isToken;
    }

    @Override // qo0.a
    @NotNull
    public String toString() {
        return "Markdown:" + super.toString();
    }

    public /* synthetic */ b(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
