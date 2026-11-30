package en0;

import bn0.m;
import com.disney.wdpro.dash.dao.f0;
import kotlin.Metadata;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Len0/c;", "Len0/f;", "<init>", "()V", "", "parallelism", "", f0.NAME_PROPERTY, "Lkotlinx/coroutines/l0;", "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/l0;", "", "close", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends f {

    @NotNull
    public static final c l = new c();

    private c() {
        super(j.c, j.d, j.e, j.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    public l0 limitedParallelism(int parallelism, @Nullable String name) {
        m.a(parallelism);
        return parallelism >= j.c ? m.b(this, name) : super.limitedParallelism(parallelism, name);
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    /* JADX INFO: renamed from: toString */
    public String getCom.disney.wdpro.dash.dao.f0.NAME_PROPERTY java.lang.String() {
        return "Dispatchers.Default";
    }
}
