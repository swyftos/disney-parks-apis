package okio;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lokio/q0;", "Lokio/BufferedSource;", "c", "(Lokio/q0;)Lokio/BufferedSource;", "Lokio/o0;", "Lokio/f;", "b", "(Lokio/o0;)Lokio/f;", "a", "()Lokio/o0;", "okio"}, k = 5, mv = {2, 2, 0}, xi = 48, xs = "okio/Okio")
final /* synthetic */ class c0 {
    @JvmName(name = "blackhole")
    public static final o0 a() {
        return new d();
    }

    public static final f b(o0 o0Var) {
        Intrinsics.checkNotNullParameter(o0Var, "<this>");
        return new buffer(o0Var);
    }

    public static final BufferedSource c(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "<this>");
        return new buffer(q0Var);
    }
}
