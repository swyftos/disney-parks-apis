package com.disney.wdpro.park.linking;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.LinkToAccountModule;
import com.disney.wdpro.facility.model.ManualLinkTabModule;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.x6;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/park/linking/s;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Lcom/disney/wdpro/facility/model/LinkToAccountModule;", "linkToAccountModule", "", "p0", "(Lcom/disney/wdpro/facility/model/LinkToAccountModule;)V", "Lcom/disney/wdpro/park/linking/b0$a;", "errorMessage", "l0", "(Lcom/disney/wdpro/park/linking/b0$a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/park/linking/b0;", "linkingViewModel", "Lcom/disney/wdpro/park/linking/b0;", "Lcom/disney/wdpro/park/adapters/e;", "adapter", "Lcom/disney/wdpro/park/adapters/e;", "Landroidx/recyclerview/widget/RecyclerView;", "manualEntriesList", "Landroidx/recyclerview/widget/RecyclerView;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s extends com.disney.wdpro.commons.f {
    public static final int $stable = 8;

    @Nullable
    private com.disney.wdpro.park.adapters.e adapter;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private b0 linkingViewModel;
    private RecyclerView manualEntriesList;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final void l0(b0.LinkError errorMessage) {
        ManualLinkTabModule manualEntry;
        b0 b0Var = this.linkingViewModel;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        LinkToAccountModule linkToAccountModule = (LinkToAccountModule) b0Var.K().getValue();
        List manualEntries = (linkToAccountModule == null || (manualEntry = linkToAccountModule.getManualEntry()) == null) ? null : manualEntry.getManualEntries();
        Integer numValueOf = manualEntries != null ? Integer.valueOf(manualEntries.indexOf(errorMessage.getManualEntry())) : null;
        if (numValueOf == null || numValueOf.intValue() == -1) {
            return;
        }
        com.disney.wdpro.park.adapters.e eVar = this.adapter;
        if (eVar != null) {
            eVar.i0(errorMessage);
        }
        com.disney.wdpro.park.adapters.e eVar2 = this.adapter;
        if (eVar2 != null) {
            eVar2.notifyItemChanged(numValueOf.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(s sVar, LinkToAccountModule linkToAccountModule) {
        sVar.p0(linkToAccountModule);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(s sVar, b0.LinkError aVar) {
        Intrinsics.checkNotNull(aVar);
        sVar.l0(aVar);
        return Unit.INSTANCE;
    }

    private final void p0(LinkToAccountModule linkToAccountModule) {
        ManualLinkTabModule manualEntry;
        if (linkToAccountModule == null || (manualEntry = linkToAccountModule.getManualEntry()) == null) {
            return;
        }
        this.adapter = new com.disney.wdpro.park.adapters.e(manualEntry, getGlueTextUtil(), new Function2() { // from class: com.disney.wdpro.park.linking.r
            public final Object invoke(Object obj, Object obj2) {
                return s.q0(this.a, (ManualLinkTabModule.ManualEntry) obj, (List) obj2);
            }
        });
        RecyclerView recyclerView = this.manualEntriesList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualEntriesList");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.adapter);
        com.disney.wdpro.park.adapters.e eVar = this.adapter;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(s sVar, ManualLinkTabModule.ManualEntry manualEntry, List list) {
        Intrinsics.checkNotNullParameter(manualEntry, "manualEntry");
        Intrinsics.checkNotNullParameter(list, "inputStrings");
        b0 b0Var = sVar.linkingViewModel;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.N(manualEntry, list);
        return Unit.INSTANCE;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "";
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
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

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.linkingViewModel = (b0) v1.f(requireActivity(), getViewModelFactory()).a(b0.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(x6.fragment_linking_hub_manual_entry, container, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(v6.manualEntriesList);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.manualEntriesList = recyclerViewFindViewById;
        return viewInflate;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        b0 b0Var = this.linkingViewModel;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.K().observe(getViewLifecycleOwner(), new a(new Function1() { // from class: com.disney.wdpro.park.linking.p
            public final Object invoke(Object obj) {
                return s.m0(this.a, (LinkToAccountModule) obj);
            }
        }));
        b0 b0Var2 = this.linkingViewModel;
        if (b0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var2 = null;
        }
        b0Var2.I().observe(getViewLifecycleOwner(), new a(new Function1() { // from class: com.disney.wdpro.park.linking.q
            public final Object invoke(Object obj) {
                return s.o0(this.a, (b0.LinkError) obj);
            }
        }));
        androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(getContext(), 1);
        Drawable drawable = androidx.core.content.a.getDrawable(requireContext(), u6.divider);
        Intrinsics.checkNotNull(drawable);
        iVar.setDrawable(drawable);
        RecyclerView recyclerView = this.manualEntriesList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualEntriesList");
            recyclerView = null;
        }
        recyclerView.addItemDecoration(iVar);
        recyclerView.setItemAnimator((RecyclerView.n) null);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
    }
}
