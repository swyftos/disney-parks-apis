package com.disney.wdpro.zootopia_ui_lib.ticketlist;

import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.guestphotolib.dialog.PhotoDialog;
import com.disney.wdpro.guestphotolib.services.GuestImageHttpClient;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ZootopiaTicketListBinding;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaUIComponentProvider;
import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsBuilder;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsStandardKt;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaUIAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaFragmentChooseTicketActivateBinding;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiErrorCodeStyle;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaErrorCodeMessageKt;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaErrorBannerModel;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaActivateTicketResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaGuestPhotoModel;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaPartyMember;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketSharedViewModel;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel;
import com.disney.wdpro.zootopia_ui_lib.utils.FastClickCheckUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 _2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106H\u0016J$\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u001a\u0010=\u001a\u0002042\u0006\u0010>\u001a\u0002082\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010?\u001a\u000200H\u0016J\b\u0010@\u001a\u000204H\u0002J\b\u0010A\u001a\u000204H\u0002J\b\u0010B\u001a\u000204H\u0002J\u0010\u0010C\u001a\u0002042\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u0002042\u0006\u0010G\u001a\u00020HH\u0002J\u0016\u0010I\u001a\u0002042\f\u0010J\u001a\b\u0012\u0004\u0012\u00020L0KH\u0002J\b\u0010M\u001a\u000204H\u0002J\b\u0010N\u001a\u000204H\u0002J\b\u0010O\u001a\u000204H\u0002J\u0010\u0010P\u001a\u0002042\u0006\u0010Q\u001a\u00020RH\u0002J\u001c\u0010S\u001a\u0002042\b\u0010T\u001a\u0004\u0018\u0001002\b\u0010U\u001a\u0004\u0018\u000100H\u0002J(\u0010V\u001a\u0002042\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u0002002\u0006\u0010Z\u001a\u0002002\u0006\u0010[\u001a\u000200H\u0002J\b\u0010\\\u001a\u000204H\u0002J\b\u0010]\u001a\u000204H\u0002J\b\u0010^\u001a\u000204H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b*\u0010+R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketFragment;", "Lcom/disney/wdpro/zootopia_ui_lib/base/ZootopiaBaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "guestImageHttpClient", "Lcom/disney/wdpro/guestphotolib/services/GuestImageHttpClient;", "getGuestImageHttpClient", "()Lcom/disney/wdpro/guestphotolib/services/GuestImageHttpClient;", "setGuestImageHttpClient", "(Lcom/disney/wdpro/guestphotolib/services/GuestImageHttpClient;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "getZidInfoManager", "()Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "setZidInfoManager", "(Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;)V", "chooseTicketViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/vm/ZootopiaChooseTicketViewModel;", "sharedViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/vm/ZootopiaChooseTicketSharedViewModel;", "recycleViewAdaptor", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketListAdapter;", "activateErrorAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "getActivateErrorAcp", "()Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "activateErrorAcp$delegate", "Lkotlin/Lazy;", "ticketListAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$TicketListAcp;", "getTicketListAcp", "()Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$TicketListAcp;", "ticketListAcp$delegate", "mBindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaFragmentChooseTicketActivateBinding;", "mEntryPoint", "", "scanTipsDialog", "Landroid/app/Dialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAnalyticsPageName", "parsingArguments", "initRecycleView", "initObservers", "observeShowPhoto", "guestPhoto", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaGuestPhotoModel;", "observeIsLoading", "isShowLoading", "", "observeItems", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "observeBindHintDialog", "observeLinkTicket", "observeLinkTicketComplete", "observeSelectedSize", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "showActivateErrorTips", "code", "errorMessage", "showActivateErrorTipsDialog", "errorCodeStyle", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "title", "message", "cancelText", "showBindHintDialog", "retryRequest", "loadBackgroundImage", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaChooseTicketFragment extends ZootopiaBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRAS_KEY_ENTRY_POINT = "entry_point";

    @Inject
    public ACPUtils acpUtils;
    private ZootopiaChooseTicketViewModel chooseTicketViewModel;

    @Inject
    public GuestImageHttpClient guestImageHttpClient;
    private ZootopiaFragmentChooseTicketActivateBinding mBindingView;
    private String mEntryPoint;
    private ZootopiaChooseTicketListAdapter recycleViewAdaptor;
    private Dialog scanTipsDialog;
    private ZootopiaChooseTicketSharedViewModel sharedViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Inject
    public ZootopiaZidInfoManager zidInfoManager;

    /* JADX INFO: renamed from: activateErrorAcp$delegate, reason: from kotlin metadata */
    private final Lazy activateErrorAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaChooseTicketFragment.activateErrorAcp_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: ticketListAcp$delegate, reason: from kotlin metadata */
    private final Lazy ticketListAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaChooseTicketFragment.ticketListAcp_delegate$lambda$1(this.f$0);
        }
    });

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketFragment$Companion;", "", "<init>", "()V", "EXTRAS_KEY_ENTRY_POINT", "", "newInstance", "Landroidx/fragment/app/Fragment;", "entryPoint", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment newInstance(String entryPoint) {
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            ZootopiaChooseTicketFragment zootopiaChooseTicketFragment = new ZootopiaChooseTicketFragment();
            Bundle bundle = new Bundle();
            bundle.putString("entry_point", entryPoint);
            zootopiaChooseTicketFragment.setArguments(bundle);
            return zootopiaChooseTicketFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaExpansionAcpUtils.ActivateErrorAcp activateErrorAcp_delegate$lambda$0(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment) {
        return new ZootopiaExpansionAcpUtils.ActivateErrorAcp(zootopiaChooseTicketFragment.getAcpUtils());
    }

    private final ZootopiaExpansionAcpUtils.ActivateErrorAcp getActivateErrorAcp() {
        return (ZootopiaExpansionAcpUtils.ActivateErrorAcp) this.activateErrorAcp.getValue();
    }

    private final ZootopiaExpansionAcpUtils.TicketListAcp getTicketListAcp() {
        return (ZootopiaExpansionAcpUtils.TicketListAcp) this.ticketListAcp.getValue();
    }

    private final void initObservers() {
        ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel = this.chooseTicketViewModel;
        ZootopiaChooseTicketSharedViewModel zootopiaChooseTicketSharedViewModel = null;
        if (zootopiaChooseTicketViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTicketViewModel");
            zootopiaChooseTicketViewModel = null;
        }
        zootopiaChooseTicketViewModel.getBindHintDialogLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$4(this.f$0, (Unit) obj);
            }
        }));
        zootopiaChooseTicketViewModel.getBindTicketLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$5(this.f$0, (Unit) obj);
            }
        }));
        zootopiaChooseTicketViewModel.getTicketListLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$6(this.f$0, (List) obj);
            }
        }));
        zootopiaChooseTicketViewModel.getShowGuestPhotoLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$7(this.f$0, (ZootopiaGuestPhotoModel) obj);
            }
        }));
        zootopiaChooseTicketViewModel.getSelectedSizeLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$8(this.f$0, (Integer) obj);
            }
        }));
        zootopiaChooseTicketViewModel.getShowBottomErrorTipsLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$9(this.f$0, (ZootopiaErrorBannerModel) obj);
            }
        }));
        zootopiaChooseTicketViewModel.getLoadingStatusLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$10(this.f$0, (Boolean) obj);
            }
        }));
        zootopiaChooseTicketViewModel.getActivateTicketResultLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$12$lambda$11(this.f$0, (ZootopiaActivateTicketResponse) obj);
            }
        }));
        ZootopiaChooseTicketSharedViewModel zootopiaChooseTicketSharedViewModel2 = this.sharedViewModel;
        if (zootopiaChooseTicketSharedViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
        } else {
            zootopiaChooseTicketSharedViewModel = zootopiaChooseTicketSharedViewModel2;
        }
        zootopiaChooseTicketSharedViewModel.getBindTicketCompleteLiveData().observe(getViewLifecycleOwner(), new ZootopiaChooseTicketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketFragment.initObservers$lambda$14$lambda$13(this.f$0, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$10(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        zootopiaChooseTicketFragment.observeIsLoading(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$11(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, ZootopiaActivateTicketResponse zootopiaActivateTicketResponse) {
        if (zootopiaActivateTicketResponse.isSuccess() && Intrinsics.areEqual(zootopiaActivateTicketResponse.getData(), Boolean.TRUE)) {
            zootopiaChooseTicketFragment.requireActivity().setResult(-1);
            zootopiaChooseTicketFragment.requireActivity().finish();
        } else {
            zootopiaChooseTicketFragment.showActivateErrorTips(zootopiaActivateTicketResponse.getCode(), zootopiaActivateTicketResponse.getErr());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$4(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, Unit unit) {
        zootopiaChooseTicketFragment.observeBindHintDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$5(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, Unit unit) {
        zootopiaChooseTicketFragment.observeLinkTicket();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$6(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, List list) {
        Intrinsics.checkNotNull(list);
        zootopiaChooseTicketFragment.observeItems(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$7(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, ZootopiaGuestPhotoModel zootopiaGuestPhotoModel) {
        Intrinsics.checkNotNull(zootopiaGuestPhotoModel);
        zootopiaChooseTicketFragment.observeShowPhoto(zootopiaGuestPhotoModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$8(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, Integer num) {
        Intrinsics.checkNotNull(num);
        zootopiaChooseTicketFragment.observeSelectedSize(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$12$lambda$9(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, ZootopiaErrorBannerModel zootopiaErrorBannerModel) {
        zootopiaChooseTicketFragment.showBottomErrorTips(zootopiaErrorBannerModel.getTitle(), zootopiaErrorBannerModel.getMessage(), zootopiaErrorBannerModel.isAutoClose());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$14$lambda$13(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, Unit unit) {
        zootopiaChooseTicketFragment.observeLinkTicketComplete();
        return Unit.INSTANCE;
    }

    private final void initRecycleView() {
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding = this.mBindingView;
        ZootopiaChooseTicketListAdapter zootopiaChooseTicketListAdapter = null;
        if (zootopiaFragmentChooseTicketActivateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentChooseTicketActivateBinding = null;
        }
        zootopiaFragmentChooseTicketActivateBinding.recycleView.setItemAnimator(null);
        this.recycleViewAdaptor = new ZootopiaChooseTicketListAdapter();
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding2 = this.mBindingView;
        if (zootopiaFragmentChooseTicketActivateBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentChooseTicketActivateBinding2 = null;
        }
        zootopiaFragmentChooseTicketActivateBinding2.recycleView.setLayoutManager(new WrapContentLinearLayoutManager(requireContext()));
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$initRecycleView$itemDecoration$1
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
                ZootopiaChooseTicketListAdapter zootopiaChooseTicketListAdapter2 = this.this$0.recycleViewAdaptor;
                if (zootopiaChooseTicketListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
                    zootopiaChooseTicketListAdapter2 = null;
                }
                if (childAdapterPosition == zootopiaChooseTicketListAdapter2.getItemCount() - 1) {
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
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding3 = this.mBindingView;
        if (zootopiaFragmentChooseTicketActivateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentChooseTicketActivateBinding3 = null;
        }
        zootopiaFragmentChooseTicketActivateBinding3.recycleView.addItemDecoration(itemDecoration);
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding4 = this.mBindingView;
        if (zootopiaFragmentChooseTicketActivateBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentChooseTicketActivateBinding4 = null;
        }
        RecyclerView recyclerView = zootopiaFragmentChooseTicketActivateBinding4.recycleView;
        ZootopiaChooseTicketListAdapter zootopiaChooseTicketListAdapter2 = this.recycleViewAdaptor;
        if (zootopiaChooseTicketListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
        } else {
            zootopiaChooseTicketListAdapter = zootopiaChooseTicketListAdapter2;
        }
        recyclerView.setAdapter(zootopiaChooseTicketListAdapter);
    }

    private final void loadBackgroundImage() {
        String zootopiaTicketListBackgroundUrl = getAcpUtils().getZootopiaTicketListBackgroundUrl();
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding = null;
        if (zootopiaTicketListBackgroundUrl == null || zootopiaTicketListBackgroundUrl.length() == 0) {
            ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding2 = this.mBindingView;
            if (zootopiaFragmentChooseTicketActivateBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            } else {
                zootopiaFragmentChooseTicketActivateBinding = zootopiaFragmentChooseTicketActivateBinding2;
            }
            zootopiaFragmentChooseTicketActivateBinding.ivBackground.setBackgroundResource(R.mipmap.zootopia_ticket_list_page_bg);
            return;
        }
        RequestOptions requestOptionsError = new RequestOptions().placeholder(R.mipmap.zootopia_ticket_list_page_bg).fallback(R.mipmap.zootopia_ticket_list_page_bg).error(R.mipmap.zootopia_ticket_list_page_bg);
        Intrinsics.checkNotNullExpressionValue(requestOptionsError, "error(...)");
        RequestBuilder<Drawable> requestBuilderApply = Glide.with(this).load(zootopiaTicketListBackgroundUrl).apply((BaseRequestOptions<?>) requestOptionsError);
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding3 = this.mBindingView;
        if (zootopiaFragmentChooseTicketActivateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
        } else {
            zootopiaFragmentChooseTicketActivateBinding = zootopiaFragmentChooseTicketActivateBinding3;
        }
        Intrinsics.checkNotNull(requestBuilderApply.into(zootopiaFragmentChooseTicketActivateBinding.ivBackground));
    }

    private final void observeBindHintDialog() {
        showBindHintDialog();
    }

    private final void observeIsLoading(boolean isShowLoading) {
        if (isShowLoading) {
            showLoading();
        } else {
            dismissLoading();
        }
    }

    private final void observeItems(List<? extends ZootopiaTicketListItemModel> items) {
        ZootopiaChooseTicketListAdapter zootopiaChooseTicketListAdapter = this.recycleViewAdaptor;
        if (zootopiaChooseTicketListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
            zootopiaChooseTicketListAdapter = null;
        }
        zootopiaChooseTicketListAdapter.submitList(items);
    }

    private final void observeLinkTicket() {
        ZootopiaChooseTicketSharedViewModel zootopiaChooseTicketSharedViewModel = this.sharedViewModel;
        if (zootopiaChooseTicketSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            zootopiaChooseTicketSharedViewModel = null;
        }
        zootopiaChooseTicketSharedViewModel.linkTicket();
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddZootopiaIDProperty = ZootopiaAnalyticsStandardKt.createAnalyticsBuilder(ZootopiaUIAnalyticsConstants.EVENT_ZOOTOPIA_BINDING_LIST_BINDING_TICKET_AP_CLICK, analyticsHelper).addScreenTypeProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_ZOOTOPIA_HUB).addPageNameProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_ZID_BINDING_LIST).addZootopiaIDProperty(getZidInfoManager().getZid());
        String str = this.mEntryPoint;
        if (str == null) {
            str = "";
        }
        zootopiaAnalyticsBuilderAddZootopiaIDProperty.addEntryPointProperty(str).track();
    }

    private final void observeLinkTicketComplete() {
        ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel = this.chooseTicketViewModel;
        if (zootopiaChooseTicketViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTicketViewModel");
            zootopiaChooseTicketViewModel = null;
        }
        ZootopiaChooseTicketViewModel.onBackToCreateParty$default(zootopiaChooseTicketViewModel, false, 1, null);
    }

    private final void observeSelectedSize(int size) {
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding = this.mBindingView;
        if (zootopiaFragmentChooseTicketActivateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentChooseTicketActivateBinding = null;
        }
        AppCompatButton appCompatButton = zootopiaFragmentChooseTicketActivateBinding.btnActivateTicket;
        if (size == 0) {
            appCompatButton.setEnabled(false);
            appCompatButton.setBackgroundResource(R.mipmap.zootopia_choose_ticket_btn_confirm_not_click);
        } else {
            appCompatButton.setEnabled(true);
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZootopiaChooseTicketFragment.observeSelectedSize$lambda$18$lambda$17(this.f$0, view);
                }
            });
            appCompatButton.setBackgroundResource(R.mipmap.zootopia_choose_ticket_btn_confirm_can_click);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void observeSelectedSize$lambda$18$lambda$17(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, View view) {
        String ticketTypeName;
        String ticketTypeName2;
        String sku;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!FastClickCheckUtils.isFastClick()) {
            ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel = zootopiaChooseTicketFragment.chooseTicketViewModel;
            ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel2 = null;
            if (zootopiaChooseTicketViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseTicketViewModel");
                zootopiaChooseTicketViewModel = null;
            }
            ZootopiaTicketListItemModel.Normal activateTicketTrackData = zootopiaChooseTicketViewModel.getActivateTicketTrackData();
            if (activateTicketTrackData != null) {
                AnalyticsHelper analyticsHelper = zootopiaChooseTicketFragment.analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
                ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty = ZootopiaAnalyticsStandardKt.createAnalyticsBuilder(ZootopiaUIAnalyticsConstants.EVENT_ZOOTOPIA_BINDING_LIST_CONFIRMATION_CLICK, analyticsHelper).addScreenTypeProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_ZOOTOPIA_HUB).addPageNameProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_ZID_BINDING_LIST).addZootopiaIDProperty(zootopiaChooseTicketFragment.getZidInfoManager().getZid()).addProperty("product_category", activateTicketTrackData.isTicket() ? ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_PARK_TICKET : ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_ANNUAL_PASS);
                ZootopiaPartyMember sourceData = activateTicketTrackData.getSourceData();
                if (sourceData == null || (ticketTypeName = sourceData.getTicketTypeName()) == null) {
                    ticketTypeName = "";
                }
                ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty2 = zootopiaAnalyticsBuilderAddProperty.addProperty("product_type", ticketTypeName);
                ZootopiaPartyMember sourceData2 = activateTicketTrackData.getSourceData();
                if (sourceData2 == null || (ticketTypeName2 = sourceData2.getTicketTypeName()) == null) {
                    ticketTypeName2 = "";
                }
                ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty3 = zootopiaAnalyticsBuilderAddProperty2.addProperty("product_name", ticketTypeName2);
                ZootopiaPartyMember sourceData3 = activateTicketTrackData.getSourceData();
                if (sourceData3 == null || (sku = sourceData3.getSku()) == null) {
                    sku = "";
                }
                ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty4 = zootopiaAnalyticsBuilderAddProperty3.addProperty("product_code", sku);
                String str = zootopiaChooseTicketFragment.mEntryPoint;
                zootopiaAnalyticsBuilderAddProperty4.addEntryPointProperty(str != null ? str : "").track();
            }
            ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel3 = zootopiaChooseTicketFragment.chooseTicketViewModel;
            if (zootopiaChooseTicketViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseTicketViewModel");
            } else {
                zootopiaChooseTicketViewModel2 = zootopiaChooseTicketViewModel3;
            }
            zootopiaChooseTicketViewModel2.sendActivateTicketRequest();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void observeShowPhoto(ZootopiaGuestPhotoModel guestPhoto) {
        String photoUrl = guestPhoto.getPhotoUrl();
        String name = guestPhoto.getName();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Interceptor imageInterceptor = getGuestImageHttpClient().imageInterceptor;
        Intrinsics.checkNotNullExpressionValue(imageInterceptor, "imageInterceptor");
        PhotoDialog.Builder builder = new PhotoDialog.Builder(contextRequireContext, imageInterceptor);
        builder.setPhotoUrl(photoUrl);
        builder.setTicketNumberEnd(name);
        builder.build().show();
    }

    private final void parsingArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mEntryPoint = arguments.getString("entry_point", "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryRequest() {
        ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel = this.chooseTicketViewModel;
        if (zootopiaChooseTicketViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTicketViewModel");
            zootopiaChooseTicketViewModel = null;
        }
        zootopiaChooseTicketViewModel.onBackToCreateParty(false);
    }

    private final void showActivateErrorTips(String code, String errorMessage) {
        ZootopiaApiErrorCodeStyle errorCodeType;
        Resources resources;
        int i;
        if (code != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            errorCodeType = ZootopiaErrorCodeMessageKt.getErrorCodeType(code, contextRequireContext, getActivateErrorAcp());
        } else {
            errorCodeType = null;
        }
        if (errorCodeType == null) {
            ZootopiaBaseFragment.showBottomErrorTips$default(this, null, errorMessage, false, 5, null);
            return;
        }
        String errorMessage2 = errorCodeType.getErrorMessage();
        String errorTitle = getActivateErrorAcp().getErrorTitle();
        if (errorCodeType instanceof ZootopiaApiErrorCodeStyle.ZidNotFound) {
            resources = getResources();
            i = R.string.zootopia_activate_error_hint_exitbtn;
        } else {
            resources = getResources();
            i = R.string.zootopia_activate_error_hint_canclebtn;
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNull(string);
        showActivateErrorTipsDialog(errorCodeType, errorTitle, errorMessage2, string);
    }

    private final void showActivateErrorTipsDialog(final ZootopiaApiErrorCodeStyle errorCodeStyle, String title, String message, String cancelText) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new MulanStyleDialog.Builder(contextRequireContext).setMulanMessage(message).setMulanTitle(title).setPositiveButton(cancelText).setMulanCancelableOutSide(false).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment.showActivateErrorTipsDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                if (!(errorCodeStyle instanceof ZootopiaApiErrorCodeStyle.ZidNotFound)) {
                    this.retryRequest();
                    return;
                }
                ZootopiaChooseTicketSharedViewModel zootopiaChooseTicketSharedViewModel = this.sharedViewModel;
                if (zootopiaChooseTicketSharedViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
                    zootopiaChooseTicketSharedViewModel = null;
                }
                zootopiaChooseTicketSharedViewModel.navigateToHomePage();
            }
        }).show();
    }

    private final void showBindHintDialog() {
        String hintContent;
        ZootopiaTicketListBinding zootopiaBindingSetting = getAcpUtils().getZootopiaBindingSetting();
        if (zootopiaBindingSetting == null || (hintContent = zootopiaBindingSetting.getHintContent()) == null || hintContent.length() == 0) {
            return;
        }
        Dialog dialog = this.scanTipsDialog;
        if (dialog == null || !dialog.isShowing()) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(contextRequireContext);
            String hintTitle = zootopiaBindingSetting.getHintTitle();
            if (hintTitle == null) {
                hintTitle = "";
            }
            MulanStyleDialog.Builder mulanTitle = builder.setMulanTitle(hintTitle);
            String hintContent2 = zootopiaBindingSetting.getHintContent();
            if (hintContent2 == null) {
                hintContent2 = "";
            }
            MulanStyleDialog.Builder mulanMessage = mulanTitle.setMulanMessage(hintContent2);
            String hintConfirmBtn = zootopiaBindingSetting.getHintConfirmBtn();
            this.scanTipsDialog = mulanMessage.setPositiveButton(hintConfirmBtn != null ? hintConfirmBtn : "").setMulanCancelableOutSide(false).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment.showBindHintDialog.1
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel = null;
                    ZootopiaChooseTicketFragment.this.scanTipsDialog = null;
                    ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel2 = ZootopiaChooseTicketFragment.this.chooseTicketViewModel;
                    if (zootopiaChooseTicketViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chooseTicketViewModel");
                    } else {
                        zootopiaChooseTicketViewModel = zootopiaChooseTicketViewModel2;
                    }
                    zootopiaChooseTicketViewModel.onClickLinkTicket();
                }
            }).showDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaExpansionAcpUtils.TicketListAcp ticketListAcp_delegate$lambda$1(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment) {
        return new ZootopiaExpansionAcpUtils.TicketListAcp(zootopiaChooseTicketFragment.getAcpUtils());
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment, com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final GuestImageHttpClient getGuestImageHttpClient() {
        GuestImageHttpClient guestImageHttpClient = this.guestImageHttpClient;
        if (guestImageHttpClient != null) {
            return guestImageHttpClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestImageHttpClient");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final ZootopiaZidInfoManager getZidInfoManager() {
        ZootopiaZidInfoManager zootopiaZidInfoManager = this.zidInfoManager;
        if (zootopiaZidInfoManager != null) {
            return zootopiaZidInfoManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("zidInfoManager");
        return null;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.zootopia_ui_lib.ZootopiaUIComponentProvider");
        ((ZootopiaUIComponentProvider) application).getZootopiaUIComponent().inject(this);
        parsingArguments();
        this.chooseTicketViewModel = (ZootopiaChooseTicketViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(ZootopiaChooseTicketViewModel.class);
        this.sharedViewModel = (ZootopiaChooseTicketSharedViewModel) ViewModelProviders.of(requireActivity()).get(ZootopiaChooseTicketSharedViewModel.class);
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddZootopiaIDProperty = ZootopiaAnalyticsStandardKt.createAnalyticsBuilder("page_view", analyticsHelper).addScreenTypeProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_ZOOTOPIA_HUB).addPageNameProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_ZID_BINDING_LIST).addZootopiaIDProperty(getZidInfoManager().getZid());
        String str = this.mEntryPoint;
        if (str == null) {
            str = "";
        }
        zootopiaAnalyticsBuilderAddZootopiaIDProperty.addEntryPointProperty(str).track();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBindingInflate = ZootopiaFragmentChooseTicketActivateBinding.inflate(inflater, container, false);
        this.mBindingView = zootopiaFragmentChooseTicketActivateBindingInflate;
        if (zootopiaFragmentChooseTicketActivateBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentChooseTicketActivateBindingInflate = null;
        }
        ConstraintLayout root = zootopiaFragmentChooseTicketActivateBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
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
        String activeConfirmButton = getTicketListAcp().getActiveConfirmButton();
        if (activeConfirmButton.length() == 0) {
            activeConfirmButton = getResources().getString(R.string.zootopia_choose_and_continue);
            Intrinsics.checkNotNullExpressionValue(activeConfirmButton, "getString(...)");
        }
        ZootopiaFragmentChooseTicketActivateBinding zootopiaFragmentChooseTicketActivateBinding = this.mBindingView;
        ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel = null;
        if (zootopiaFragmentChooseTicketActivateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentChooseTicketActivateBinding = null;
        }
        zootopiaFragmentChooseTicketActivateBinding.btnActivateTicket.setText(activeConfirmButton);
        initRecycleView();
        initObservers();
        loadBackgroundImage();
        ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel2 = this.chooseTicketViewModel;
        if (zootopiaChooseTicketViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTicketViewModel");
        } else {
            zootopiaChooseTicketViewModel = zootopiaChooseTicketViewModel2;
        }
        zootopiaChooseTicketViewModel.requestTicketList(true);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setGuestImageHttpClient(GuestImageHttpClient guestImageHttpClient) {
        Intrinsics.checkNotNullParameter(guestImageHttpClient, "<set-?>");
        this.guestImageHttpClient = guestImageHttpClient;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final void setZidInfoManager(ZootopiaZidInfoManager zootopiaZidInfoManager) {
        Intrinsics.checkNotNullParameter(zootopiaZidInfoManager, "<set-?>");
        this.zidInfoManager = zootopiaZidInfoManager;
    }
}
