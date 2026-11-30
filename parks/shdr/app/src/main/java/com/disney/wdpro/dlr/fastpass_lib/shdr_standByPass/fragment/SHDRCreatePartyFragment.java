package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.databinding.ShdrCreatePartyFragmentBinding;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyCardAdaptor;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestPhoto;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspBannerUtilKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspExpansionAcpUtils;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.CreatePartyEvent;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRDspSharedViewModel;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 L2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J&\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020!H\u0002J\b\u0010/\u001a\u00020!H\u0002J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0002J\u0010\u00106\u001a\u00020!2\u0006\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u00020!H\u0002J\u0010\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020!2\u0006\u0010>\u001a\u00020?H\u0002J\u0016\u0010@\u001a\u00020!2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BH\u0002J\b\u0010D\u001a\u00020!H\u0002J\b\u0010E\u001a\u00020!H\u0002J\u0010\u0010F\u001a\u00020!2\u0006\u0010G\u001a\u00020HH\u0002J\u001a\u0010I\u001a\u00020!2\u0006\u0010J\u001a\u00020-2\b\u0010K\u001a\u0004\u0018\u00010-H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006M"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRCreatePartyFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "createPartyViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRCreatePartyViewModel;", "sharedViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;", "recycleViewAdaptor", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyCardAdaptor;", "mulanDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "binding", "Lcom/disney/wdpro/dlr/fastpass_lib/databinding/ShdrCreatePartyFragmentBinding;", "createPartyAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$CreateParty;", "getCreatePartyAcp", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$CreateParty;", "createPartyAcp$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAnalyticsPageName", "", "initRecycleView", "initObservers", "observeCreatePartyEvent", "event", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "observeShowErrorBanner", "banner", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "observeNavigateToChooseAnExperience", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "observeBackToCreateParty", "observeShowPhoto", "guestPhoto", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestPhoto;", "observeIsLoading", "isLoading", "", "observeItems", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "observeLinkTicket", "observeLinkTicketComplete", "observeSelectedSize", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "observeEditName", "id", "nickname", "Companion", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRCreatePartyFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private ShdrCreatePartyFragmentBinding binding;

    /* JADX INFO: renamed from: createPartyAcp$delegate, reason: from kotlin metadata */
    private final Lazy createPartyAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return SHDRCreatePartyFragment.createPartyAcp_delegate$lambda$0(this.f$0);
        }
    });
    private SHDRCreatePartyViewModel createPartyViewModel;
    private MulanLoadingDialog mulanDialog;
    private SHDRCreatePartyCardAdaptor recycleViewAdaptor;
    private SHDRDspSharedViewModel sharedViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRCreatePartyFragment$Companion;", "", "<init>", "()V", "newInstance", "Landroidx/fragment/app/Fragment;", "args", "Landroid/os/Bundle;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment newInstance(Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            SHDRCreatePartyFragment sHDRCreatePartyFragment = new SHDRCreatePartyFragment();
            sHDRCreatePartyFragment.setArguments(args);
            return sHDRCreatePartyFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SHDRDspExpansionAcpUtils.CreateParty createPartyAcp_delegate$lambda$0(SHDRCreatePartyFragment sHDRCreatePartyFragment) {
        return new SHDRDspExpansionAcpUtils.CreateParty(sHDRCreatePartyFragment.getAcpUtils());
    }

    private final SHDRDspExpansionAcpUtils.CreateParty getCreatePartyAcp() {
        return (SHDRDspExpansionAcpUtils.CreateParty) this.createPartyAcp.getValue();
    }

    private final void initObservers() {
        SHDRCreatePartyViewModel sHDRCreatePartyViewModel = this.createPartyViewModel;
        SHDRDspSharedViewModel sHDRDspSharedViewModel = null;
        if (sHDRCreatePartyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createPartyViewModel");
            sHDRCreatePartyViewModel = null;
        }
        sHDRCreatePartyViewModel.getEvent().observe(getViewLifecycleOwner(), new SHDRCreatePartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRCreatePartyFragment.initObservers$lambda$6$lambda$3(this.f$0, (CreatePartyEvent) obj);
            }
        }));
        sHDRCreatePartyViewModel.getItems().observe(getViewLifecycleOwner(), new SHDRCreatePartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRCreatePartyFragment.initObservers$lambda$6$lambda$4(this.f$0, (List) obj);
            }
        }));
        sHDRCreatePartyViewModel.getSelectedSize().observe(getViewLifecycleOwner(), new SHDRCreatePartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRCreatePartyFragment.initObservers$lambda$6$lambda$5(this.f$0, (Integer) obj);
            }
        }));
        SHDRDspSharedViewModel sHDRDspSharedViewModel2 = this.sharedViewModel;
        if (sHDRDspSharedViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
        } else {
            sHDRDspSharedViewModel = sHDRDspSharedViewModel2;
        }
        sHDRDspSharedViewModel.getBackToCreateParty().observe(getViewLifecycleOwner(), new SHDRCreatePartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRCreatePartyFragment.initObservers$lambda$9$lambda$7(this.f$0, (Unit) obj);
            }
        }));
        sHDRDspSharedViewModel.getLinkTicketComplete().observe(getViewLifecycleOwner(), new SHDRCreatePartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRCreatePartyFragment.initObservers$lambda$9$lambda$8(this.f$0, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$6$lambda$3(SHDRCreatePartyFragment sHDRCreatePartyFragment, CreatePartyEvent createPartyEvent) {
        Intrinsics.checkNotNull(createPartyEvent);
        sHDRCreatePartyFragment.observeCreatePartyEvent(createPartyEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$6$lambda$4(SHDRCreatePartyFragment sHDRCreatePartyFragment, List list) {
        Intrinsics.checkNotNull(list);
        sHDRCreatePartyFragment.observeItems(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$6$lambda$5(SHDRCreatePartyFragment sHDRCreatePartyFragment, Integer num) {
        Intrinsics.checkNotNull(num);
        sHDRCreatePartyFragment.observeSelectedSize(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$9$lambda$7(SHDRCreatePartyFragment sHDRCreatePartyFragment, Unit unit) {
        sHDRCreatePartyFragment.observeBackToCreateParty();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$9$lambda$8(SHDRCreatePartyFragment sHDRCreatePartyFragment, Unit unit) {
        sHDRCreatePartyFragment.observeLinkTicketComplete();
        return Unit.INSTANCE;
    }

    private final void initRecycleView() {
        this.recycleViewAdaptor = new SHDRCreatePartyCardAdaptor();
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$initRecycleView$itemDecoration$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    FinderUtils finderUtils = FinderUtils.INSTANCE;
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    outRect.top = finderUtils.dipToPx(contextRequireContext, 12.0f);
                    Context contextRequireContext2 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    outRect.bottom = finderUtils.dipToPx(contextRequireContext2, 6.0f);
                    return;
                }
                SHDRCreatePartyCardAdaptor sHDRCreatePartyCardAdaptor = this.this$0.recycleViewAdaptor;
                if (sHDRCreatePartyCardAdaptor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
                    sHDRCreatePartyCardAdaptor = null;
                }
                if (childAdapterPosition == sHDRCreatePartyCardAdaptor.getItemCount() - 1) {
                    FinderUtils finderUtils2 = FinderUtils.INSTANCE;
                    Context contextRequireContext3 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    outRect.top = finderUtils2.dipToPx(contextRequireContext3, 6.0f);
                    Context contextRequireContext4 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    outRect.bottom = finderUtils2.dipToPx(contextRequireContext4, 12.0f);
                    return;
                }
                FinderUtils finderUtils3 = FinderUtils.INSTANCE;
                Context contextRequireContext5 = this.this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                outRect.bottom = finderUtils3.dipToPx(contextRequireContext5, 6.0f);
                Context contextRequireContext6 = this.this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                outRect.top = finderUtils3.dipToPx(contextRequireContext6, 6.0f);
            }
        };
        ShdrCreatePartyFragmentBinding shdrCreatePartyFragmentBinding = this.binding;
        SHDRCreatePartyCardAdaptor sHDRCreatePartyCardAdaptor = null;
        if (shdrCreatePartyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrCreatePartyFragmentBinding = null;
        }
        RecyclerView recyclerView = shdrCreatePartyFragmentBinding.recycleView;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new WrapContentLinearLayoutManager(requireContext()));
        recyclerView.addItemDecoration(itemDecoration);
        SHDRCreatePartyCardAdaptor sHDRCreatePartyCardAdaptor2 = this.recycleViewAdaptor;
        if (sHDRCreatePartyCardAdaptor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
        } else {
            sHDRCreatePartyCardAdaptor = sHDRCreatePartyCardAdaptor2;
        }
        recyclerView.setAdapter(sHDRCreatePartyCardAdaptor);
    }

    private final void observeBackToCreateParty() {
        SHDRCreatePartyViewModel sHDRCreatePartyViewModel = this.createPartyViewModel;
        if (sHDRCreatePartyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createPartyViewModel");
            sHDRCreatePartyViewModel = null;
        }
        sHDRCreatePartyViewModel.onBackToCreateParty();
    }

    private final void observeCreatePartyEvent(CreatePartyEvent event) {
        if (event instanceof CreatePartyEvent.LinkTicket) {
            observeLinkTicket();
            return;
        }
        if (event instanceof CreatePartyEvent.Loading) {
            observeIsLoading(((CreatePartyEvent.Loading) event).isLoading());
            return;
        }
        if (event instanceof CreatePartyEvent.ShowPhoto) {
            observeShowPhoto(((CreatePartyEvent.ShowPhoto) event).getPhoto());
            return;
        }
        if (event instanceof CreatePartyEvent.NavigateToChooseAnExperience) {
            observeNavigateToChooseAnExperience(((CreatePartyEvent.NavigateToChooseAnExperience) event).getArguments());
            return;
        }
        if (event instanceof CreatePartyEvent.ShowErrorBanner) {
            observeShowErrorBanner(((CreatePartyEvent.ShowErrorBanner) event).getBanner());
        } else {
            if (!(event instanceof CreatePartyEvent.EditName)) {
                throw new NoWhenBranchMatchedException();
            }
            CreatePartyEvent.EditName editName = (CreatePartyEvent.EditName) event;
            observeEditName(editName.getId(), editName.getNickname());
        }
    }

    private final void observeEditName(String id, String nickname) {
    }

    private final void observeIsLoading(boolean isLoading) {
        MulanLoadingDialog mulanLoadingDialog = null;
        if (isLoading) {
            MulanLoadingDialog mulanLoadingDialog2 = this.mulanDialog;
            if (mulanLoadingDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mulanDialog");
            } else {
                mulanLoadingDialog = mulanLoadingDialog2;
            }
            mulanLoadingDialog.show();
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.mulanDialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanDialog");
        } else {
            mulanLoadingDialog = mulanLoadingDialog3;
        }
        mulanLoadingDialog.dismiss();
    }

    private final void observeItems(List<? extends SHDRCreatePartyItem> items) {
        SHDRCreatePartyCardAdaptor sHDRCreatePartyCardAdaptor = this.recycleViewAdaptor;
        if (sHDRCreatePartyCardAdaptor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
            sHDRCreatePartyCardAdaptor = null;
        }
        sHDRCreatePartyCardAdaptor.submitList(items);
    }

    private final void observeLinkTicket() {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.linkTicket();
    }

    private final void observeLinkTicketComplete() {
        SHDRCreatePartyViewModel sHDRCreatePartyViewModel = this.createPartyViewModel;
        if (sHDRCreatePartyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createPartyViewModel");
            sHDRCreatePartyViewModel = null;
        }
        sHDRCreatePartyViewModel.onBackToCreateParty();
    }

    private final void observeNavigateToChooseAnExperience(SHDRChooseAnExperienceArguments arguments) {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.navigateToChooseAnExperience(arguments);
    }

    private final void observeSelectedSize(int size) {
        ShdrCreatePartyFragmentBinding shdrCreatePartyFragmentBinding = this.binding;
        if (shdrCreatePartyFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrCreatePartyFragmentBinding = null;
        }
        MaterialButton materialButton = shdrCreatePartyFragmentBinding.createParty;
        if (size == 0) {
            materialButton.setEnabled(false);
            materialButton.setText(getCreatePartyAcp().getInactiveConfirmButton());
        } else {
            materialButton.setEnabled(true);
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyFragment.observeSelectedSize$lambda$12$lambda$11(this.f$0, view);
                }
            });
            materialButton.setText(StringsKt.replace$default(getCreatePartyAcp().getActiveConfirmButton(), "[count]", String.valueOf(size), false, 4, (Object) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void observeSelectedSize$lambda$12$lambda$11(SHDRCreatePartyFragment sHDRCreatePartyFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SHDRCreatePartyViewModel sHDRCreatePartyViewModel = sHDRCreatePartyFragment.createPartyViewModel;
        if (sHDRCreatePartyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createPartyViewModel");
            sHDRCreatePartyViewModel = null;
        }
        sHDRCreatePartyViewModel.navigateToChooseAnExperience();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void observeShowErrorBanner(final SHDRErrorBanner banner) {
        SHDRDspBannerUtilKt.showBanner(this, banner.getMessage(), (60 & 2) != 0 ? "" : banner.getTitle(), (60 & 4) != 0 ? false : false, (60 & 8) != 0, (60 & 16) != 0 ? -1 : 0, (60 & 32) != 0 ? MulanBanner.BannerType.ERROR : null, (60 & 64) != 0 ? null : new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str) {
                banner.getOnClose();
            }
        });
    }

    private final void observeShowPhoto(SHDRGuestPhoto guestPhoto) {
        guestPhoto.getPhotoUrl();
        guestPhoto.getName();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        String string = getResources().getString(R.string.choose_members_to_create_party);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider");
        ((DLRFastPassUIComponentProvider) application).getDLRFastPassUIComponent().inject(this);
        this.createPartyViewModel = (SHDRCreatePartyViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(SHDRCreatePartyViewModel.class);
        this.sharedViewModel = (SHDRDspSharedViewModel) ViewModelProviders.of(requireActivity()).get(SHDRDspSharedViewModel.class);
        Bundle arguments = getArguments();
        SHDRCreatePartyViewModel sHDRCreatePartyViewModel = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("args") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyArguments");
        SHDRCreatePartyArguments sHDRCreatePartyArguments = (SHDRCreatePartyArguments) serializable;
        SHDRCreatePartyViewModel sHDRCreatePartyViewModel2 = this.createPartyViewModel;
        if (sHDRCreatePartyViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createPartyViewModel");
        } else {
            sHDRCreatePartyViewModel = sHDRCreatePartyViewModel2;
        }
        sHDRCreatePartyViewModel.init(sHDRCreatePartyArguments);
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(requireContext(), com.disney.wdpro.support.R.style.MulanLoadingDialog);
        mulanLoadingDialog.setCancelable(false);
        mulanLoadingDialog.show();
        this.mulanDialog = mulanLoadingDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ShdrCreatePartyFragmentBinding shdrCreatePartyFragmentBindingInflate = ShdrCreatePartyFragmentBinding.inflate(getLayoutInflater(), container, false);
        this.binding = shdrCreatePartyFragmentBindingInflate;
        if (shdrCreatePartyFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrCreatePartyFragmentBindingInflate = null;
        }
        LinearLayoutCompat root = shdrCreatePartyFragmentBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        initRecycleView();
        initObservers();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
