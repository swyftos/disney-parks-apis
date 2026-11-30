package w60;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bp.m;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.i;
import com.disney.wdpro.support.widget.q;
import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0005R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lw60/e;", "Lcom/disney/wdpro/commons/f;", "Lv60/f$a;", "Lv60/b$a;", "<init>", "()V", "Lx60/a$a;", "errorEvent", "", "u2", "(Lx60/a$a;)V", "", "displayLoading", "z2", "(Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Ls60/d;", "item", "checked", "G1", "(Ls60/d;Z)V", "X", "onDestroyView", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lx60/a;", "viewModel", "Lx60/a;", "Lv60/e;", "adapter", "Lv60/e;", "Lp60/a;", "binding", "Lp60/a;", "Companion", "a", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends f implements v60.f.a, v60.b.a {
    private v60.e adapter;
    private p60.a binding;
    private x60.a viewModel;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"w60/e$b", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ErrorBannerFragment.d {
        final /* synthetic */ x60.a.C0069a $errorEvent;
        final /* synthetic */ e this$0;

        b(x60.a.C0069a c0069a, e eVar) {
            this.$errorEvent = c0069a;
            this.this$0 = eVar;
        }

        @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
        public void onErrorBannerDismiss(String tag) {
        }

        @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
        public void onErrorBannerRetry(String tag) {
            if (this.$errorEvent.getType() == x60.a.b.FETCH_FAILED) {
                x60.a aVar = this.this$0.viewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar = null;
                }
                aVar.M();
            }
        }
    }

    private final void u2(x60.a.C0069a errorEvent) {
        com.disney.wdpro.support.dialog.c.b bVarC = com.disney.wdpro.support.dialog.c.h(errorEvent.a(), "ERROR_SUBSCRIPTION_LISTS", getActivity()).z(errorEvent.b()).c(new b(errorEvent, this));
        if (errorEvent.d()) {
            bVarC.y();
        }
        bVarC.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v2(e eVar, List list) {
        v60.e eVar2 = eVar.adapter;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eVar2 = null;
        }
        eVar2.I(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w2(e eVar, x60.a.C0069a c0069a) {
        Intrinsics.checkNotNull(c0069a);
        eVar.u2(c0069a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x2(e eVar, s60.d dVar) {
        v60.e eVar2 = eVar.adapter;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eVar2 = null;
        }
        Intrinsics.checkNotNull(dVar);
        eVar2.K(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(e eVar, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        eVar.z2(bool.booleanValue());
    }

    private final void z2(boolean displayLoading) {
        Loader loader;
        p60.a aVar = this.binding;
        if (aVar == null || (loader = aVar.loadingProgress) == null) {
            return;
        }
        loader.setVisibility(displayLoading ? 0 : 8);
    }

    @Override // v60.f.a
    public void G1(s60.d item, boolean checked) {
        Intrinsics.checkNotNullParameter(item, "item");
        item.f(checked);
        v60.e eVar = this.adapter;
        x60.a aVar = null;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eVar = null;
        }
        eVar.K(item);
        x60.a aVar2 = this.viewModel;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar = aVar2;
        }
        aVar.R(item, checked);
    }

    @Override // v60.b.a
    public void X() {
        r activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.setAction(VirtualQueueFoundationActivity.APP_NOTIFICATIONS_SETTINGS);
            intent.putExtra(VirtualQueueFoundationActivity.APP_PACKAGE, activity.getPackageName());
            intent.putExtra(VirtualQueueFoundationActivity.APP_UID, activity.getApplicationInfo().uid);
            intent.putExtra(VirtualQueueFoundationActivity.EXTRA_APP_PACKAGE, activity.getPackageName());
            startActivity(intent);
        }
    }

    public String getAnalyticsPageName() {
        Context context = getContext();
        return (context == null || NotificationManagerCompat.from(context).areNotificationsEnabled()) ? "ignore" : "tools/account/profile/notifications";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        x60.a aVar = this.viewModel;
        x60.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.P().observe(getViewLifecycleOwner(), new s0() { // from class: w60.a
            public final void onChanged(Object obj) {
                e.v2(this.a, (List) obj);
            }
        });
        x60.a aVar3 = this.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar3 = null;
        }
        aVar3.getError().observe(getViewLifecycleOwner(), new s0() { // from class: w60.b
            public final void onChanged(Object obj) {
                e.w2(this.a, (x60.a.C0069a) obj);
            }
        });
        x60.a aVar4 = this.viewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar4 = null;
        }
        aVar4.N().observe(getViewLifecycleOwner(), new s0() { // from class: w60.c
            public final void onChanged(Object obj) {
                e.x2(this.a, (s60.d) obj);
            }
        });
        x60.a aVar5 = this.viewModel;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar2 = aVar5;
        }
        aVar2.O().observe(getViewLifecycleOwner(), new s0() { // from class: w60.d
            public final void onChanged(Object obj) {
                e.y2(this.a, (Boolean) obj);
            }
        });
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        String string = context.getResources().getString(n60.e.subscription_list_view_header);
        q activity = getActivity();
        q qVar = activity instanceof q ? activity : null;
        if (qVar != null) {
            qVar.setScreenTitle(m.a(string));
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (x60.a) v1.c(this, getViewModelFactory()).a(x60.a.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p60.a aVarC = p60.a.c(inflater, container, false);
        this.binding = aVarC;
        LinearLayout root = aVarC != null ? aVarC.getRoot() : null;
        return root != null ? root : inflater.inflate(n60.d.fragment_subscription_lists_preferences, container, false);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            v60.e eVar = null;
            x60.a aVar = null;
            if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                x60.a aVar2 = this.viewModel;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    aVar = aVar2;
                }
                aVar.M();
                return;
            }
            v60.e eVar2 = this.adapter;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                eVar = eVar2;
            }
            eVar.J();
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Loader loader;
        SnowballHeader snowballHeader;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        v60.e eVar = new v60.e(this, this);
        this.adapter = eVar;
        p60.a aVar = this.binding;
        if (aVar != null && (recyclerView3 = aVar.notificationPreferenceRecycler) != null) {
            recyclerView3.setAdapter(eVar);
        }
        p60.a aVar2 = this.binding;
        if (aVar2 != null && (recyclerView2 = aVar2.notificationPreferenceRecycler) != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        p60.a aVar3 = this.binding;
        if (aVar3 != null && (recyclerView = aVar3.notificationPreferenceRecycler) != null) {
            recyclerView.s(new i(getContext()));
        }
        p60.a aVar4 = this.binding;
        if (aVar4 != null && (snowballHeader = aVar4.header) != null) {
            snowballHeader.setHeaderTitle(m.a(getString(n60.e.subscription_list_view_header)));
        }
        p60.a aVar5 = this.binding;
        if (aVar5 == null || (loader = aVar5.loadingProgress) == null) {
            return;
        }
        loader.setMessage(m.a(getString(n60.e.loader_component_default_loading_message)));
    }
}
