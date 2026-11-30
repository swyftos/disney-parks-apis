package p008n1;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u00012\u00020\u00042\u00020\u0005:\u0001\u000eJ/\u0010\b\u001a\u00020\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Ln1/p2;", "", "Ln1/d0;", "Ln1/a5;", "Ln1/i0;", "Ln1/e0;", "key", "value", "f", "(Ln1/d0;Ln1/a5;)Ln1/p2;", "Ln1/p2$a;", "builder", "()Ln1/p2$a;", "T", "a", "(Ln1/d0;)Ljava/lang/Object;", "currentValue", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface p2 extends Map, KMappedMarker, i0, e0 {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0001J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Ln1/p2$a;", "", "Ln1/d0;", "Ln1/a5;", "Ln1/p2;", "build", "()Ln1/p2;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a extends Map, KMutableMap {
        @NotNull
        p2 build();
    }

    @Override // p008n1.e0
    default <T> T a(@NotNull d0<T> d0Var) {
        return (T) j0.b(this, d0Var);
    }

    @NotNull
    a builder();

    @NotNull
    p2 f(@NotNull d0<Object> key, @NotNull a5<Object> value);
}
