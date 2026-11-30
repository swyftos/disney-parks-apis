package ua;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lua/l;", "T", "Lua/u;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Lua/p;", "response", "read", "(Lua/p;)Ljava/lang/Object;", "a", "Ljava/lang/Class;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class l<T> implements u<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Class<T> type;

    public l(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "type");
        this.type = cls;
    }

    @Override // ua.u
    public T read(HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] data = response.getData();
        return (T) xa.a.a.a(data.length == 0 ? "{}" : new String(data, Charsets.UTF_8), this.type);
    }
}
