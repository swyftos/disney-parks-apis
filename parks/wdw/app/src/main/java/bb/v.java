package bb;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u000e"}, d2 = {"Lbb/v;", "Lbb/j;", "<init>", "()V", "", "name", "value", "", "h", "(Ljava/lang/String;Ljava/lang/String;)V", "headers", "g", "(Lbb/j;)V", "clear", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class v extends j {
    public v() {
        super(null, 1, null);
    }

    public final void clear() {
        e().clear();
    }

    public final void g(@NotNull j headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        for (i iVar : headers) {
            h(iVar.getName(), iVar.getValue());
        }
    }

    public final void h(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        e().put(name, new i(name, value));
    }
}
