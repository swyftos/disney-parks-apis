package ml;

import android.view.LayoutInflater;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0004R(\u0010\u0012\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lml/b;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lgl/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "layoutInflater", "v2", "(Landroid/view/LayoutInflater;)Lgl/a;", C4Constants.LogDomain.DEFAULT, "x2", "(Lgl/a;)V", "observeViewModel", "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "a", "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "getViewModel", "()Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "viewModel", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "b", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "getRefreshListener", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "refreshListener", "Landroidx/recyclerview/widget/RecyclerView$h;", "getAdapter", "()Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class b extends HKDLBaseFragment<gl.a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HKDLBaseViewModel<?, ?, ?> viewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SwipeRefreshLayout.j refreshListener;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 a;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.a = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w2(b bVar, Boolean bool) {
        SwipeRefreshLayout swipeRefreshLayout = bVar.getBinding().e;
        Intrinsics.checkNotNull(bool);
        swipeRefreshLayout.setRefreshing(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public abstract RecyclerView.h<?> getAdapter();

    public SwipeRefreshLayout.j getRefreshListener() {
        return this.refreshListener;
    }

    public HKDLBaseViewModel<?, ?, ?> getViewModel() {
        return this.viewModel;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        m0<Boolean> m0VarIsProcessing;
        super.observeViewModel();
        HKDLBaseViewModel<?, ?, ?> viewModel = getViewModel();
        if (viewModel == null || (m0VarIsProcessing = viewModel.isProcessing()) == null) {
            return;
        }
        m0VarIsProcessing.observe(this, new a(new Function1() { // from class: ml.a
            public final Object invoke(Object obj) {
                return b.w2(this.a, (Boolean) obj);
            }
        }));
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    /* JADX INFO: renamed from: v2, reason: merged with bridge method [inline-methods] */
    public gl.a createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        gl.a aVarC = gl.a.c(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        return aVarC;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    /* JADX INFO: renamed from: x2, reason: merged with bridge method [inline-methods] */
    public void onViewCreated(gl.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.d.setAdapter(getAdapter());
        aVar.e.setEnabled(getRefreshListener() != null);
        aVar.e.setOnRefreshListener(getRefreshListener());
    }
}
