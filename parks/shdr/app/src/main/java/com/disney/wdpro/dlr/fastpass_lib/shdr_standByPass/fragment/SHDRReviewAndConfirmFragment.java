package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.databinding.ShdrReviewAndConfirmFragmentBinding;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRGuestInfoAdaptor;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestPhoto;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmOfferState;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.EventConstants;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspBannerUtilKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspExpansionAcpUtils;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRDspSharedViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.guestphotolib.dialog.PhotoDialog;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.interceptors.Http429ErrorCodeInterceptor;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 [2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J$\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u001a\u00106\u001a\u00020-2\u0006\u00107\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00108\u001a\u00020-H\u0002J\b\u00109\u001a\u00020-H\u0002J\u0010\u0010:\u001a\u00020-2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020-2\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020BH\u0002J\f\u0010C\u001a\u00020D*\u00020BH\u0002J\u0010\u0010E\u001a\u00020-2\u0006\u0010F\u001a\u00020GH\u0002J\u0016\u0010H\u001a\u00020-2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020K0JH\u0002J\u0010\u0010L\u001a\u00020-2\u0006\u0010M\u001a\u00020NH\u0002J\u0010\u0010O\u001a\u00020-2\u0006\u0010P\u001a\u00020QH\u0002J\u0010\u0010R\u001a\u00020-2\u0006\u0010P\u001a\u00020SH\u0002J\b\u0010T\u001a\u00020-H\u0002J\u0018\u0010U\u001a\u00020B2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020WH\u0002J\b\u0010Y\u001a\u00020-H\u0002J\b\u0010Z\u001a\u00020BH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRReviewAndConfirmFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "trackingHelper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "getTrackingHelper", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "setTrackingHelper", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;)V", "viewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRReviewAndConfirmViewModel;", "sharedViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;", "recycleViewAdaptor", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRGuestInfoAdaptor;", "mulanLoadingDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "binding", "Lcom/disney/wdpro/dlr/fastpass_lib/databinding/ShdrReviewAndConfirmFragmentBinding;", "reviewAndConfirmAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ReviewAndConfirm;", "getReviewAndConfirmAcp", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ReviewAndConfirm;", "reviewAndConfirmAcp$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initRecycleView", "initObserve", "observeShowErrorBanner", "banner", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "observeLoadingDialog", "show", "", "observeShowSuccessDialog", "timeStr", "", "toNextSelectionSpanMessage", "Landroid/text/SpannableString;", "observeShowPhoto", "guestPhoto", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestPhoto;", "observeGuestsInfo", "guestsInfo", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$GuestInfo;", "observeNoticeInfo", "noticeInfo", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$NoticeInfo;", "setUpNormalUI", "offerState", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$Normal;", "setUpNextSelectionUI", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState$NextSelection;", "setUpNotAvailable", "createTimeWindowStr", "startDateTime", "Ljava/util/Date;", "endDateTime", "initListener", "getAnalyticsPageName", "Companion", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRReviewAndConfirmFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private ShdrReviewAndConfirmFragmentBinding binding;
    private MulanLoadingDialog mulanLoadingDialog;
    private SHDRGuestInfoAdaptor recycleViewAdaptor;

    /* JADX INFO: renamed from: reviewAndConfirmAcp$delegate, reason: from kotlin metadata */
    private final Lazy reviewAndConfirmAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return SHDRReviewAndConfirmFragment.reviewAndConfirmAcp_delegate$lambda$0(this.f$0);
        }
    });
    private SHDRDspSharedViewModel sharedViewModel;

    @Inject
    public Time time;

    @Inject
    public SHDRSBPTrackingHelper trackingHelper;
    private SHDRReviewAndConfirmViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRReviewAndConfirmFragment$Companion;", "", "<init>", "()V", "newInstance", "Landroidx/fragment/app/Fragment;", "args", "Landroid/os/Bundle;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment newInstance(Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment = new SHDRReviewAndConfirmFragment();
            sHDRReviewAndConfirmFragment.setArguments(args);
            return sHDRReviewAndConfirmFragment;
        }
    }

    private final String createTimeWindowStr(Date startDateTime, Date endDateTime) {
        return DateTimeUtil.formatDate12or24Hour(getContext(), getTime(), startDateTime) + " - " + DateTimeUtil.formatDate12or24Hour(getContext(), getTime(), endDateTime);
    }

    private final SHDRDspExpansionAcpUtils.ReviewAndConfirm getReviewAndConfirmAcp() {
        return (SHDRDspExpansionAcpUtils.ReviewAndConfirm) this.reviewAndConfirmAcp.getValue();
    }

    private final void initListener() {
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding = this.binding;
        if (shdrReviewAndConfirmFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding = null;
        }
        shdrReviewAndConfirmFragmentBinding.confirmText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SHDRReviewAndConfirmFragment.initListener$lambda$12(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$12(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel = sHDRReviewAndConfirmFragment.viewModel;
        if (sHDRReviewAndConfirmViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sHDRReviewAndConfirmViewModel = null;
        }
        sHDRReviewAndConfirmViewModel.onClickBookOffer();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initObserve() {
        SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel = this.viewModel;
        if (sHDRReviewAndConfirmViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sHDRReviewAndConfirmViewModel = null;
        }
        sHDRReviewAndConfirmViewModel.getNoticeInfo().observe(getViewLifecycleOwner(), new SHDRReviewAndConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRReviewAndConfirmFragment.initObserve$lambda$8$lambda$2(this.f$0, (SHDRReviewAndConfirmItem.NoticeInfo) obj);
            }
        }));
        sHDRReviewAndConfirmViewModel.getGuestsInfo().observe(getViewLifecycleOwner(), new SHDRReviewAndConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRReviewAndConfirmFragment.initObserve$lambda$8$lambda$3(this.f$0, (List) obj);
            }
        }));
        sHDRReviewAndConfirmViewModel.getShowPhoto().observe(getViewLifecycleOwner(), new SHDRReviewAndConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRReviewAndConfirmFragment.initObserve$lambda$8$lambda$4(this.f$0, (SHDRGuestPhoto) obj);
            }
        }));
        sHDRReviewAndConfirmViewModel.getShowSuccessDialog().observe(getViewLifecycleOwner(), new SHDRReviewAndConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRReviewAndConfirmFragment.initObserve$lambda$8$lambda$5(this.f$0, (String) obj);
            }
        }));
        sHDRReviewAndConfirmViewModel.getLoadingDialog().observe(getViewLifecycleOwner(), new SHDRReviewAndConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRReviewAndConfirmFragment.initObserve$lambda$8$lambda$6(this.f$0, (Boolean) obj);
            }
        }));
        sHDRReviewAndConfirmViewModel.getShowErrorBanner().observe(getViewLifecycleOwner(), new SHDRReviewAndConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRReviewAndConfirmFragment.initObserve$lambda$8$lambda$7(this.f$0, (SHDRErrorBanner) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserve$lambda$8$lambda$2(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, SHDRReviewAndConfirmItem.NoticeInfo noticeInfo) {
        Intrinsics.checkNotNull(noticeInfo);
        sHDRReviewAndConfirmFragment.observeNoticeInfo(noticeInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserve$lambda$8$lambda$3(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, List list) {
        Intrinsics.checkNotNull(list);
        sHDRReviewAndConfirmFragment.observeGuestsInfo(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserve$lambda$8$lambda$4(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, SHDRGuestPhoto sHDRGuestPhoto) {
        Intrinsics.checkNotNull(sHDRGuestPhoto);
        sHDRReviewAndConfirmFragment.observeShowPhoto(sHDRGuestPhoto);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserve$lambda$8$lambda$5(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, String str) {
        Intrinsics.checkNotNull(str);
        sHDRReviewAndConfirmFragment.observeShowSuccessDialog(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserve$lambda$8$lambda$6(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        sHDRReviewAndConfirmFragment.observeLoadingDialog(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserve$lambda$8$lambda$7(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, SHDRErrorBanner sHDRErrorBanner) {
        Intrinsics.checkNotNull(sHDRErrorBanner);
        sHDRReviewAndConfirmFragment.observeShowErrorBanner(sHDRErrorBanner);
        return Unit.INSTANCE;
    }

    private final void initRecycleView() {
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding = this.binding;
        SHDRGuestInfoAdaptor sHDRGuestInfoAdaptor = null;
        if (shdrReviewAndConfirmFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding = null;
        }
        shdrReviewAndConfirmFragmentBinding.recyclerView.setItemAnimator(null);
        this.recycleViewAdaptor = new SHDRGuestInfoAdaptor();
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding2 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding2 = null;
        }
        shdrReviewAndConfirmFragmentBinding2.recyclerView.setLayoutManager(new WrapContentLinearLayoutManager(requireContext()));
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding3 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding3 = null;
        }
        RecyclerView recyclerView = shdrReviewAndConfirmFragmentBinding3.recyclerView;
        SHDRGuestInfoAdaptor sHDRGuestInfoAdaptor2 = this.recycleViewAdaptor;
        if (sHDRGuestInfoAdaptor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
        } else {
            sHDRGuestInfoAdaptor = sHDRGuestInfoAdaptor2;
        }
        recyclerView.setAdapter(sHDRGuestInfoAdaptor);
    }

    private final void observeGuestsInfo(List<SHDRReviewAndConfirmItem.GuestInfo> guestsInfo) {
        SHDRGuestInfoAdaptor sHDRGuestInfoAdaptor = this.recycleViewAdaptor;
        if (sHDRGuestInfoAdaptor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
            sHDRGuestInfoAdaptor = null;
        }
        sHDRGuestInfoAdaptor.submitList(guestsInfo);
    }

    private final void observeLoadingDialog(boolean show) {
        MulanLoadingDialog mulanLoadingDialog = null;
        if (show) {
            MulanLoadingDialog mulanLoadingDialog2 = this.mulanLoadingDialog;
            if (mulanLoadingDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            } else {
                mulanLoadingDialog = mulanLoadingDialog2;
            }
            mulanLoadingDialog.show();
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.mulanLoadingDialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
        } else {
            mulanLoadingDialog = mulanLoadingDialog3;
        }
        mulanLoadingDialog.dismiss();
    }

    private final void observeNoticeInfo(SHDRReviewAndConfirmItem.NoticeInfo noticeInfo) {
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding = this.binding;
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding2 = null;
        if (shdrReviewAndConfirmFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding = null;
        }
        shdrReviewAndConfirmFragmentBinding.date.setText(noticeInfo.getDate());
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding3 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding3 = null;
        }
        shdrReviewAndConfirmFragmentBinding3.partyTitleText.setText(getReviewAndConfirmAcp().getPartyTitle());
        RequestBuilder<Drawable> requestBuilderApply = Glide.with(requireContext()).load(noticeInfo.getExperienceImageUrl()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R.drawable.ap_default));
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding4 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding4 = null;
        }
        requestBuilderApply.into(shdrReviewAndConfirmFragmentBinding4.experienceImage);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding5 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding5 = null;
        }
        shdrReviewAndConfirmFragmentBinding5.experienceName.setText(noticeInfo.getExperienceName());
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding6 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding6 = null;
        }
        shdrReviewAndConfirmFragmentBinding6.guestsNumber.setText(noticeInfo.getGuestsNumber());
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding7 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding7 = null;
        }
        shdrReviewAndConfirmFragmentBinding7.bottomNoticeText.setText(getReviewAndConfirmAcp().getBottomNotice());
        if (noticeInfo.getTags() != null) {
            ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding8 = this.binding;
            if (shdrReviewAndConfirmFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                shdrReviewAndConfirmFragmentBinding8 = null;
            }
            shdrReviewAndConfirmFragmentBinding8.experienceTags.setText(CollectionsKt.joinToString$default(noticeInfo.getTags(), " | ", null, null, 0, null, null, 62, null));
            ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding9 = this.binding;
            if (shdrReviewAndConfirmFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                shdrReviewAndConfirmFragmentBinding9 = null;
            }
            shdrReviewAndConfirmFragmentBinding9.experienceTags.setVisibility(0);
        } else {
            ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding10 = this.binding;
            if (shdrReviewAndConfirmFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                shdrReviewAndConfirmFragmentBinding10 = null;
            }
            shdrReviewAndConfirmFragmentBinding10.experienceTags.setVisibility(8);
        }
        SHDRReviewAndConfirmOfferState offerState = noticeInfo.getOfferState();
        if (offerState instanceof SHDRReviewAndConfirmOfferState.Normal) {
            setUpNormalUI((SHDRReviewAndConfirmOfferState.Normal) noticeInfo.getOfferState());
        } else if (offerState instanceof SHDRReviewAndConfirmOfferState.NextSelection) {
            setUpNextSelectionUI((SHDRReviewAndConfirmOfferState.NextSelection) noticeInfo.getOfferState());
        } else {
            if (!(offerState instanceof SHDRReviewAndConfirmOfferState.NotAvailable)) {
                throw new NoWhenBranchMatchedException();
            }
            setUpNotAvailable();
        }
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding11 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            shdrReviewAndConfirmFragmentBinding2 = shdrReviewAndConfirmFragmentBinding11;
        }
        shdrReviewAndConfirmFragmentBinding2.scrollView.smoothScrollTo(0, 0, 600);
    }

    private final void observeShowErrorBanner(final SHDRErrorBanner banner) {
        SHDRDspBannerUtilKt.showBanner(this, banner.getMessage(), (60 & 2) != 0 ? "" : banner.getTitle(), (60 & 4) != 0 ? false : false, (60 & 8) != 0, (60 & 16) != 0 ? -1 : 0, (60 & 32) != 0 ? MulanBanner.BannerType.ERROR : null, (60 & 64) != 0 ? null : new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment$$ExternalSyntheticLambda8
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str) {
                banner.getOnClose();
            }
        });
    }

    private final void observeShowPhoto(SHDRGuestPhoto guestPhoto) {
        String photoUrl = guestPhoto.getPhotoUrl();
        String name = guestPhoto.getName();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PhotoDialog.Builder builder = new PhotoDialog.Builder(contextRequireContext, new Http429ErrorCodeInterceptor(getAcpUtils()));
        builder.setPhotoUrl(photoUrl);
        builder.setTicketNumberEnd(name);
        builder.build().show();
    }

    private final void observeShowSuccessDialog(String timeStr) {
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding = this.binding;
        if (shdrReviewAndConfirmFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding = null;
        }
        shdrReviewAndConfirmFragmentBinding.scrollView.smoothScrollTo(0, 0, 600);
        final SpannableString nextSelectionSpanMessage = toNextSelectionSpanMessage(timeStr);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new MulanStyleDialog.Builder(contextRequireContext).setMulanTitle(getReviewAndConfirmAcp().getDialogTitle()).setMulanHasHtmlText(false).setMulanSpanMessage(nextSelectionSpanMessage).setPositiveButton(getReviewAndConfirmAcp().getDialogActiveButton()).setNegativeButton(getReviewAndConfirmAcp().getDialogInactiveButton()).setMulanCancelable(false).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment.observeShowSuccessDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
                SHDRSBPTrackingHelper trackingHelper = SHDRReviewAndConfirmFragment.this.getTrackingHelper();
                String string = nextSelectionSpanMessage.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                trackingHelper.trackReviewAndConfirmPopupHomeClick(EventConstants.STANDBY_PASS_GET_SUCCESS, string);
                SHDRDspSharedViewModel sHDRDspSharedViewModel = SHDRReviewAndConfirmFragment.this.sharedViewModel;
                if (sHDRDspSharedViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
                    sHDRDspSharedViewModel = null;
                }
                sHDRDspSharedViewModel.navigateToHomePage();
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                SHDRSBPTrackingHelper trackingHelper = SHDRReviewAndConfirmFragment.this.getTrackingHelper();
                String string = nextSelectionSpanMessage.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                trackingHelper.trackReviewAndConfirmPopupMyPlanClick(EventConstants.STANDBY_PASS_GET_SUCCESS, string);
                SHDRDspSharedViewModel sHDRDspSharedViewModel = SHDRReviewAndConfirmFragment.this.sharedViewModel;
                if (sHDRDspSharedViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
                    sHDRDspSharedViewModel = null;
                }
                sHDRDspSharedViewModel.navigateToMyPlan();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SHDRDspExpansionAcpUtils.ReviewAndConfirm reviewAndConfirmAcp_delegate$lambda$0(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment) {
        return new SHDRDspExpansionAcpUtils.ReviewAndConfirm(sHDRReviewAndConfirmFragment.getAcpUtils());
    }

    private final void setUpNextSelectionUI(SHDRReviewAndConfirmOfferState.NextSelection offerState) {
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding = this.binding;
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding2 = null;
        if (shdrReviewAndConfirmFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding = null;
        }
        shdrReviewAndConfirmFragmentBinding.noticeText.setText(getReviewAndConfirmAcp().getNextSelectionNotice());
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding3 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding3 = null;
        }
        shdrReviewAndConfirmFragmentBinding3.noticeText.setVisibility(0);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding4 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding4 = null;
        }
        shdrReviewAndConfirmFragmentBinding4.timeWindowAndGuestsNumber.setVisibility(0);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding5 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding5 = null;
        }
        shdrReviewAndConfirmFragmentBinding5.experienceInfoLayout.setBackgroundResource(R.drawable.dsp_border_blue_bg_white_top_round_12);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding6 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding6 = null;
        }
        shdrReviewAndConfirmFragmentBinding6.timeWindow.setText(createTimeWindowStr(offerState.getStartDateTime(), offerState.getEndDateTime()));
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding7 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding7 = null;
        }
        shdrReviewAndConfirmFragmentBinding7.confirm.setVisibility(0);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding8 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            shdrReviewAndConfirmFragmentBinding2 = shdrReviewAndConfirmFragmentBinding8;
        }
        shdrReviewAndConfirmFragmentBinding2.confirmText.setText(getReviewAndConfirmAcp().getConfirmButton());
    }

    private final void setUpNormalUI(SHDRReviewAndConfirmOfferState.Normal offerState) {
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding = this.binding;
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding2 = null;
        if (shdrReviewAndConfirmFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding = null;
        }
        shdrReviewAndConfirmFragmentBinding.noticeText.setVisibility(8);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding3 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding3 = null;
        }
        shdrReviewAndConfirmFragmentBinding3.timeWindowAndGuestsNumber.setVisibility(0);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding4 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding4 = null;
        }
        shdrReviewAndConfirmFragmentBinding4.experienceInfoLayout.setBackgroundResource(R.drawable.dsp_border_blue_bg_white_top_round_12);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding5 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding5 = null;
        }
        shdrReviewAndConfirmFragmentBinding5.timeWindow.setText(createTimeWindowStr(offerState.getStartDateTime(), offerState.getEndDateTime()));
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding6 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding6 = null;
        }
        shdrReviewAndConfirmFragmentBinding6.confirm.setVisibility(0);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding7 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            shdrReviewAndConfirmFragmentBinding2 = shdrReviewAndConfirmFragmentBinding7;
        }
        shdrReviewAndConfirmFragmentBinding2.confirmText.setText(getReviewAndConfirmAcp().getConfirmButton());
    }

    private final void setUpNotAvailable() {
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding = this.binding;
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding2 = null;
        if (shdrReviewAndConfirmFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding = null;
        }
        shdrReviewAndConfirmFragmentBinding.noticeText.setText(getReviewAndConfirmAcp().getNotAvailableNotice());
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding3 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding3 = null;
        }
        shdrReviewAndConfirmFragmentBinding3.noticeText.setVisibility(0);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding4 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding4 = null;
        }
        shdrReviewAndConfirmFragmentBinding4.timeWindowAndGuestsNumber.setVisibility(8);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding5 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBinding5 = null;
        }
        shdrReviewAndConfirmFragmentBinding5.experienceInfoLayout.setBackgroundResource(R.drawable.dsp_border_blue_bg_white_round_12);
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBinding6 = this.binding;
        if (shdrReviewAndConfirmFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            shdrReviewAndConfirmFragmentBinding2 = shdrReviewAndConfirmFragmentBinding6;
        }
        shdrReviewAndConfirmFragmentBinding2.confirm.setVisibility(8);
    }

    private final SpannableString toNextSelectionSpanMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return new SpannableString("");
        }
        String strReplace$default = StringsKt.replace$default(getReviewAndConfirmAcp().getDialogMessage(), "[time]", str, false, 4, (Object) null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strReplace$default, str, 0, false, 6, (Object) null);
        int length = str.length() + iIndexOf$default;
        SpannableString spannableString = new SpannableString(strReplace$default);
        spannableString.setSpan(new TextAppearanceSpan(getString(com.disney.wdpro.support.R.string.font_family_heavy), 1, -1, null, null), iIndexOf$default, length, 18);
        return spannableString;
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
        String string = getString(R.string.review_and_confirm_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final SHDRSBPTrackingHelper getTrackingHelper() {
        SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
        if (sHDRSBPTrackingHelper != null) {
            return sHDRSBPTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackingHelper");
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

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider");
        ((DLRFastPassUIComponentProvider) application).getDLRFastPassUIComponent().inject(this);
        this.viewModel = (SHDRReviewAndConfirmViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(SHDRReviewAndConfirmViewModel.class);
        this.sharedViewModel = (SHDRDspSharedViewModel) ViewModelProviders.of(requireActivity()).get(SHDRDspSharedViewModel.class);
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(requireContext(), com.disney.wdpro.support.R.style.MulanLoadingDialog);
        mulanLoadingDialog.setCancelable(false);
        this.mulanLoadingDialog = mulanLoadingDialog;
        Bundle arguments = getArguments();
        SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("args") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments");
        SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments = (SHDRReviewAndConfirmArguments) serializable;
        SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel2 = this.viewModel;
        if (sHDRReviewAndConfirmViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sHDRReviewAndConfirmViewModel = sHDRReviewAndConfirmViewModel2;
        }
        sHDRReviewAndConfirmViewModel.init(sHDRReviewAndConfirmArguments);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ShdrReviewAndConfirmFragmentBinding shdrReviewAndConfirmFragmentBindingInflate = ShdrReviewAndConfirmFragmentBinding.inflate(getLayoutInflater(), container, false);
        this.binding = shdrReviewAndConfirmFragmentBindingInflate;
        if (shdrReviewAndConfirmFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrReviewAndConfirmFragmentBindingInflate = null;
        }
        ConstraintLayout root = shdrReviewAndConfirmFragmentBindingInflate.getRoot();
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
        initRecycleView();
        initListener();
        initObserve();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }

    public final void setTrackingHelper(SHDRSBPTrackingHelper sHDRSBPTrackingHelper) {
        Intrinsics.checkNotNullParameter(sHDRSBPTrackingHelper, "<set-?>");
        this.trackingHelper = sHDRSBPTrackingHelper;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
