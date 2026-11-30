package cp;

import android.content.Context;
import androidx.lifecycle.u1;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.f;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcp/b;", "", "V", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "p2", "(Landroidx/lifecycle/u1$c;)Ljava/lang/Object;", "", "s2", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "r2", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory$android_ref_commons_release", "(Landroidx/lifecycle/u1$c;)V", "viewModelImpl", "Ljava/lang/Object;", "q2", "()Ljava/lang/Object;", "viewModel", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b<V> extends f {

    @Inject
    public u1.c viewModelFactory;
    private V viewModelImpl;

    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        s2();
        this.viewModelImpl = p2(r2());
    }

    public abstract V p2(u1.c factory);

    protected final V q2() {
        V v = this.viewModelImpl;
        if (v != null) {
            return v;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelImpl");
        return (V) Unit.INSTANCE;
    }

    public final u1.c r2() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void s2() {
    }
}
