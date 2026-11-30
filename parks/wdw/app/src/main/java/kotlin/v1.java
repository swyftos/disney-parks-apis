package kotlin;

import android.content.Context;
import androidx.view.e0;
import androidx.view.w1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lu8/v1;", "Lu8/n0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/lifecycle/e0;", "owner", ResidentOffersDataFactory.EMPTY_STRING, "f0", "(Landroidx/lifecycle/e0;)V", "Landroidx/lifecycle/w1;", "viewModelStore", "g0", "(Landroidx/lifecycle/w1;)V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class v1 extends n0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // kotlin.n0
    public final void f0(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.f0(owner);
    }

    @Override // kotlin.n0
    public final void g0(@NotNull w1 viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        super.g0(viewModelStore);
    }
}
