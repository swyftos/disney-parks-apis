package bb;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lbb/f;", "Lbb/u;", "", "<init>", "()V", "Lbb/p;", "response", "a", "(Lbb/p;)[B", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class f implements u<byte[]> {
    @Override // bb.u
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] read(@NotNull HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return response.getData();
    }
}
