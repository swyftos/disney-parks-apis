package p005k0;

import androidx.compose.foundation.lazy.layout.s;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028gX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lk0/x;", "", "", "index", "key", "", "g", "(ILjava/lang/Object;Ln1/m;I)V", "e", "(I)Ljava/lang/Object;", "c", "b", "(Ljava/lang/Object;)I", "getItemCount", "()I", "itemCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface x {
    default int b(@NotNull Object key) {
        return -1;
    }

    @NotNull
    default Object c(int index) {
        return s.a(index);
    }

    @Nullable
    default Object e(int index) {
        return null;
    }

    void g(int i6, @NotNull Object obj, @Nullable m mVar, int i7);

    int getItemCount();
}
