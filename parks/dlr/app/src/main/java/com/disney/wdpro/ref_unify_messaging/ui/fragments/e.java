package com.disney.wdpro.ref_unify_messaging.ui.fragments;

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
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.i;
import com.disney.wdpro.support.widget.q;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z50.g;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0005R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ref_unify_messaging/ui/fragments/e;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f$a;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$a;", "<init>", "()V", "Lcom/disney/wdpro/ref_unify_messaging/ui/viewmodels/a$a;", "errorEvent", "", "X", "(Lcom/disney/wdpro/ref_unify_messaging/ui/viewmodels/a$a;)V", "", "displayLoading", "e0", "(Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/ref_unify_messaging/model/d;", ScanAndGoApiPathConstants.PATH_ITEM, "checked", "r", "(Lcom/disney/wdpro/ref_unify_messaging/model/d;Z)V", "j", "onDestroyView", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/ref_unify_messaging/ui/viewmodels/a;", "viewModel", "Lcom/disney/wdpro/ref_unify_messaging/ui/viewmodels/a;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/e;", "adapter", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/e;", "Lb60/a;", "binding", "Lb60/a;", "Companion", "a", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class e extends com.disney.wdpro.commons.f implements com.disney.wdpro.ref_unify_messaging.ui.adapters.f.a, com.disney.wdpro.ref_unify_messaging.ui.adapters.b.a {

    @NotNull
    private static final String APP_NOTIFICATIONS_SETTINGS = "android.settings.APP_NOTIFICATION_SETTINGS";

    @NotNull
    private static final String APP_PACKAGE = "app_package";

    @NotNull
    private static final String APP_UID = "app_uid";

    @NotNull
    private static final String EXTRA_APP_PACKAGE = "android.provider.extra.APP_PACKAGE";
    private com.disney.wdpro.ref_unify_messaging.ui.adapters.e adapter;

    @Nullable
    private b60.a binding;
    private com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a viewModel;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/ref_unify_messaging/ui/fragments/e$b", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class b implements ErrorBannerFragment.d {
        final /* synthetic */ com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a.C0002a $errorEvent;
        final /* synthetic */ e this$0;

        b(com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a.C0002a c0002a, e eVar) {
            this.$errorEvent = c0002a;
            this.this$0 = eVar;
        }

        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
            if (this.$errorEvent.getType() == com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a.b.FETCH_FAILED) {
                com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar = this.this$0.viewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar = null;
                }
                aVar.A();
            }
        }
    }

    private final void X(com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a.C0002a errorEvent) {
        com.disney.wdpro.support.dialog.c.b bVarC = com.disney.wdpro.support.dialog.c.i(errorEvent.a(), "ERROR_SUBSCRIPTION_LISTS", getActivity()).C(errorEvent.b()).c(new b(errorEvent, this));
        if (errorEvent.d()) {
            bVarC.B();
        }
        bVarC.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(e eVar, List list) {
        com.disney.wdpro.ref_unify_messaging.ui.adapters.e eVar2 = eVar.adapter;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eVar2 = null;
        }
        eVar2.I(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(e eVar, com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a.C0002a c0002a) {
        Intrinsics.checkNotNull(c0002a);
        eVar.X(c0002a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(e eVar, com.disney.wdpro.ref_unify_messaging.model.d dVar) {
        com.disney.wdpro.ref_unify_messaging.ui.adapters.e eVar2 = eVar.adapter;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eVar2 = null;
        }
        Intrinsics.checkNotNull(dVar);
        eVar2.K(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(e eVar, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        eVar.e0(bool.booleanValue());
    }

    private final void e0(boolean displayLoading) {
        Loader loader;
        b60.a aVar = this.binding;
        if (aVar == null || (loader = aVar.loadingProgress) == null) {
            return;
        }
        loader.setVisibility(displayLoading ? 0 : 8);
    }

    @NotNull
    public String getAnalyticsPageName() {
        Context context = getContext();
        return (context == null || NotificationManagerCompat.from(context).areNotificationsEnabled()) ? "ignore" : "tools/account/profile/notifications";
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.ref_unify_messaging.ui.adapters.b.a
    public void j() {
        r activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.setAction(APP_NOTIFICATIONS_SETTINGS);
            intent.putExtra(APP_PACKAGE, activity.getPackageName());
            intent.putExtra(APP_UID, activity.getApplicationInfo().uid);
            intent.putExtra(EXTRA_APP_PACKAGE, activity.getPackageName());
            startActivity(intent);
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar = this.viewModel;
        com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.E().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ref_unify_messaging.ui.fragments.a
            public final void onChanged(Object obj) {
                e.Z(this.a, (List) obj);
            }
        });
        com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar3 = this.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar3 = null;
        }
        aVar3.B().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ref_unify_messaging.ui.fragments.b
            public final void onChanged(Object obj) {
                e.a0(this.a, (com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a.C0002a) obj);
            }
        });
        com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar4 = this.viewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar4 = null;
        }
        aVar4.C().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ref_unify_messaging.ui.fragments.c
            public final void onChanged(Object obj) {
                e.b0(this.a, (com.disney.wdpro.ref_unify_messaging.model.d) obj);
            }
        });
        com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar5 = this.viewModel;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar2 = aVar5;
        }
        aVar2.D().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ref_unify_messaging.ui.fragments.d
            public final void onChanged(Object obj) {
                e.c0(this.a, (Boolean) obj);
            }
        });
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        String string = context.getResources().getString(g.subscription_list_view_header);
        q activity = getActivity();
        q qVar = activity instanceof q ? activity : null;
        if (qVar != null) {
            qVar.setScreenTitle(m.a(string));
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a) v1.d(this, getViewModelFactory()).a(com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        b60.a aVarC = b60.a.c(inflater, container, false);
        this.binding = aVarC;
        LinearLayout root = aVarC != null ? aVarC.getRoot() : null;
        return root != null ? root : inflater.inflate(z50.f.fragment_subscription_lists_preferences, container, false);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            com.disney.wdpro.ref_unify_messaging.ui.adapters.e eVar = null;
            com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar = null;
            if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar2 = this.viewModel;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    aVar = aVar2;
                }
                aVar.A();
                return;
            }
            com.disney.wdpro.ref_unify_messaging.ui.adapters.e eVar2 = this.adapter;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                eVar = eVar2;
            }
            eVar.J();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Loader loader;
        SnowballHeader snowballHeader;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.ref_unify_messaging.ui.adapters.e eVar = new com.disney.wdpro.ref_unify_messaging.ui.adapters.e(this, this);
        this.adapter = eVar;
        b60.a aVar = this.binding;
        if (aVar != null && (recyclerView3 = aVar.notificationPreferenceRecycler) != null) {
            recyclerView3.setAdapter(eVar);
        }
        b60.a aVar2 = this.binding;
        if (aVar2 != null && (recyclerView2 = aVar2.notificationPreferenceRecycler) != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        b60.a aVar3 = this.binding;
        if (aVar3 != null && (recyclerView = aVar3.notificationPreferenceRecycler) != null) {
            recyclerView.addItemDecoration(new i(getContext()));
        }
        b60.a aVar4 = this.binding;
        if (aVar4 != null && (snowballHeader = aVar4.header) != null) {
            snowballHeader.setHeaderTitle(m.a(getString(g.subscription_list_view_header)));
        }
        b60.a aVar5 = this.binding;
        if (aVar5 == null || (loader = aVar5.loadingProgress) == null) {
            return;
        }
        loader.setMessage(m.a(getString(g.loader_component_default_loading_message)));
    }

    @Override // com.disney.wdpro.ref_unify_messaging.ui.adapters.f.a
    public void r(@NotNull com.disney.wdpro.ref_unify_messaging.model.d item, boolean checked) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        item.e(checked);
        com.disney.wdpro.ref_unify_messaging.ui.adapters.e eVar = this.adapter;
        com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar = null;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eVar = null;
        }
        eVar.K(item);
        com.disney.wdpro.ref_unify_messaging.ui.viewmodels.a aVar2 = this.viewModel;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar = aVar2;
        }
        aVar.G(item, checked);
    }
}
