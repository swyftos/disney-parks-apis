package os;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Los/c;", StringUtils.EMPTY, StringUtils.EMPTY, "guestId", "productCategory", StringUtils.EMPTY, "i", "(Ljava/lang/String;Ljava/lang/String;)V", "reason", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "d", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {
    void d(@NotNull String guestId, @Nullable String productCategory);

    void g(@NotNull String guestId, @Nullable String productCategory, @NotNull String reason);

    void i(@NotNull String guestId, @Nullable String productCategory);
}
