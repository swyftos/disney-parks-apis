package ei;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lei/b;", "Lei/d;", ResidentOffersDataFactory.EMPTY_STRING, "key", ResidentOffersDataFactory.EMPTY_STRING, "value", "<init>", "(Ljava/lang/String;J)V", "d", "J", "c", "()J", "e", "a", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends d {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull String str, long j) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "key");
        if (j < 0) {
            d.INSTANCE.a().j("Dynamic Variable value is negative. Dynamic Variable is sent but the value is set to 0");
            this.value = 0L;
        } else {
            if (j <= 4294967295L) {
                this.value = j;
                return;
            }
            d.INSTANCE.a().j("Dynamic Variable value is too big: the current input has a size of " + j + " while the limit is 4294967295. Dynamic Variable is sent but the value truncated");
            this.value = 4294967295L;
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getValue() {
        return this.value;
    }
}
