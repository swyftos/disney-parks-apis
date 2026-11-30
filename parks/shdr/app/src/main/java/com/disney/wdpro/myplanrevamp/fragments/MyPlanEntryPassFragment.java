package com.disney.wdpro.myplanrevamp.fragments;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanEntryPassTicketListAdapter;
import com.disney.wdpro.myplanrevamp.databinding.FragmentMyplanEntryPassBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import com.disney.wdpro.myplanrevamp.model.TicketInfo;
import com.disney.wdpro.myplanrevamp.page_param.MyPlanDetailsPageParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanEntryPassViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.EntryPassPage;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.interceptors.SHDRDataAbusePreventionInterceptor;
import com.disney.wdpro.support.util.DensityUtils;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 C2\u00020\u0001:\u0001CB+\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J$\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020\u0003H\u0016J\b\u0010;\u001a\u00020/H\u0002J\b\u0010<\u001a\u00020/H\u0002J\b\u0010=\u001a\u00020/H\u0002J\u0012\u0010>\u001a\u00020/2\b\u0010?\u001a\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020/H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006D"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanEntryPassFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "planId", "", "planDate", "ticketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/FragmentMyplanEntryPassBinding;", "adapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanEntryPassTicketListAdapter;", "navigator", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "myPlanEntryPassViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanEntryPassViewModel;", "getMyPlanEntryPassViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanEntryPassViewModel;", "setMyPlanEntryPassViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanEntryPassViewModel;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "isTicketListValid", "", "getAnalyticsPageName", "handleNoTicketViews", "handleVerifySignatureFailureViews", "handleHasTicketViews", "navigateToDeeplink", "url", "navigatorToMyPlanDetailActivity", "ticketInfo", "finishAndSetResult", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanEntryPassFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int REQUEST_ENTRY_PASS_CODE = 12;
    public static final int RESULT_ENTRY_PASS_CLOSE_CODE = 13;

    @Inject
    public ACPUtils acpUtils;
    private MyPlanEntryPassTicketListAdapter adapter;
    private FragmentMyplanEntryPassBinding binding;

    @Inject
    public MyPlanEntryPassViewModel myPlanEntryPassViewModel;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private NavigationExecutor navigator;
    private final String planDate;
    private final String planId;
    private final List<TicketInfo> ticketInfos;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanEntryPassFragment$Companion;", "", "<init>", "()V", "REQUEST_ENTRY_PASS_CODE", "", "RESULT_ENTRY_PASS_CLOSE_CODE", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanEntryPassFragment;", "planId", "", "planDate", "ticketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyPlanEntryPassFragment newInstance(String planId, String planDate, List<TicketInfo> ticketInfos) {
            Intrinsics.checkNotNullParameter(ticketInfos, "ticketInfos");
            return new MyPlanEntryPassFragment(planId, planDate, ticketInfos, null);
        }
    }

    private MyPlanEntryPassFragment(String str, String str2, List<TicketInfo> list) {
        this.planId = str;
        this.planDate = str2;
        this.ticketInfos = list;
    }

    public /* synthetic */ MyPlanEntryPassFragment(String str, String str2, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list);
    }

    private final void finishAndSetResult() {
        requireActivity().setResult(13);
        requireActivity().finish();
    }

    private final void handleHasTicketViews() {
        String hasTicketBindTicketButton;
        String hasTicketMyPartyButton;
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding = this.binding;
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding2 = null;
        if (fragmentMyplanEntryPassBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding = null;
        }
        fragmentMyplanEntryPassBinding.noTicketLayout.setVisibility(8);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding3 = this.binding;
        if (fragmentMyplanEntryPassBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding3 = null;
        }
        fragmentMyplanEntryPassBinding3.hasTicketLayout.setVisibility(0);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding4 = this.binding;
        if (fragmentMyplanEntryPassBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding4 = null;
        }
        fragmentMyplanEntryPassBinding4.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MyPlanEntryPassTicketListAdapter myPlanEntryPassTicketListAdapter = new MyPlanEntryPassTicketListAdapter(contextRequireContext, this.ticketInfos);
        this.adapter = myPlanEntryPassTicketListAdapter;
        myPlanEntryPassTicketListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanEntryPassFragment.handleHasTicketViews$lambda$4(this.f$0, (TicketInfo) obj);
            }
        });
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding5 = this.binding;
        if (fragmentMyplanEntryPassBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding5 = null;
        }
        RecyclerView recyclerView = fragmentMyplanEntryPassBinding5.recyclerView;
        MyPlanEntryPassTicketListAdapter myPlanEntryPassTicketListAdapter2 = this.adapter;
        if (myPlanEntryPassTicketListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myPlanEntryPassTicketListAdapter2 = null;
        }
        recyclerView.setAdapter(myPlanEntryPassTicketListAdapter2);
        if (this.ticketInfos.size() >= 3) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            int iDipToPx = (int) (((double) densityUtils.dipToPx(contextRequireContext2, 200.0f)) * 2.6d);
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding6 = this.binding;
            if (fragmentMyplanEntryPassBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding6 = null;
            }
            RecyclerView recyclerView2 = fragmentMyplanEntryPassBinding6.recyclerView;
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding7 = this.binding;
            if (fragmentMyplanEntryPassBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding7 = null;
            }
            ViewGroup.LayoutParams layoutParams = fragmentMyplanEntryPassBinding7.recyclerView.getLayoutParams();
            layoutParams.height = iDipToPx;
            recyclerView2.setLayoutParams(layoutParams);
        }
        EntryPassPage entryPassPage = getAcpUtils().getEntryPassPage();
        String str = "";
        if (entryPassPage == null || (hasTicketBindTicketButton = entryPassPage.getHasTicketBindTicketButton()) == null) {
            hasTicketBindTicketButton = "";
        }
        if (!TextUtils.isEmpty(hasTicketBindTicketButton)) {
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding8 = this.binding;
            if (fragmentMyplanEntryPassBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding8 = null;
            }
            fragmentMyplanEntryPassBinding8.hasTicketBindTicketBtn.setText(hasTicketBindTicketButton);
        }
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding9 = this.binding;
        if (fragmentMyplanEntryPassBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding9 = null;
        }
        fragmentMyplanEntryPassBinding9.hasTicketBindTicketBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanEntryPassFragment.handleHasTicketViews$lambda$6(this.f$0, view);
            }
        });
        EntryPassPage entryPassPage2 = getAcpUtils().getEntryPassPage();
        if (entryPassPage2 != null && (hasTicketMyPartyButton = entryPassPage2.getHasTicketMyPartyButton()) != null) {
            str = hasTicketMyPartyButton;
        }
        if (!TextUtils.isEmpty(str)) {
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding10 = this.binding;
            if (fragmentMyplanEntryPassBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding10 = null;
            }
            fragmentMyplanEntryPassBinding10.hasTicketMyPartyBtn.setText(str);
        }
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding11 = this.binding;
        if (fragmentMyplanEntryPassBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanEntryPassBinding2 = fragmentMyplanEntryPassBinding11;
        }
        fragmentMyplanEntryPassBinding2.hasTicketMyPartyBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanEntryPassFragment.handleHasTicketViews$lambda$7(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleHasTicketViews$lambda$4(MyPlanEntryPassFragment myPlanEntryPassFragment, TicketInfo ticketInfo) {
        Intrinsics.checkNotNullParameter(ticketInfo, "ticketInfo");
        myPlanEntryPassFragment.navigatorToMyPlanDetailActivity(ticketInfo);
        myPlanEntryPassFragment.getMyPlanTrackingHelper().trackingEntryPassPageEvent("popup_click", MyPlanTrackingConstants.VALUE_ADMISSION);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleHasTicketViews$lambda$6(MyPlanEntryPassFragment myPlanEntryPassFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        EntryPassPage entryPassPage = myPlanEntryPassFragment.getAcpUtils().getEntryPassPage();
        String hasTicketBindTicketUrl = entryPassPage != null ? entryPassPage.getHasTicketBindTicketUrl() : null;
        if (hasTicketBindTicketUrl != null && hasTicketBindTicketUrl.length() != 0) {
            myPlanEntryPassFragment.navigateToDeeplink(hasTicketBindTicketUrl);
            myPlanEntryPassFragment.getMyPlanTrackingHelper().trackingEntryPassPageEvent("popup_click", MyPlanTrackingConstants.VALUE_GO_MY_BINDING);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleHasTicketViews$lambda$7(MyPlanEntryPassFragment myPlanEntryPassFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        EntryPassPage entryPassPage = myPlanEntryPassFragment.getAcpUtils().getEntryPassPage();
        String hasTicketMyPartyUrl = entryPassPage != null ? entryPassPage.getHasTicketMyPartyUrl() : null;
        if (hasTicketMyPartyUrl != null && hasTicketMyPartyUrl.length() != 0) {
            myPlanEntryPassFragment.navigateToDeeplink(hasTicketMyPartyUrl);
            myPlanEntryPassFragment.getMyPlanTrackingHelper().trackingEntryPassPageEvent("popup_click", MyPlanTrackingConstants.VALUE_MANAGE_PARTY);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void handleNoTicketViews() {
        String emptyEntryPassDefaultImage;
        String userHasNoEntryPass;
        String noTicketBindTicketButton;
        String noTicketMyPartyButton;
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding = this.binding;
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding2 = null;
        if (fragmentMyplanEntryPassBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding = null;
        }
        fragmentMyplanEntryPassBinding.noTicketLayout.setVisibility(0);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding3 = this.binding;
        if (fragmentMyplanEntryPassBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding3 = null;
        }
        fragmentMyplanEntryPassBinding3.hasTicketLayout.setVisibility(8);
        EntryPassPage entryPassPage = getAcpUtils().getEntryPassPage();
        String str = "";
        if (entryPassPage == null || (emptyEntryPassDefaultImage = entryPassPage.getEmptyEntryPassDefaultImage()) == null) {
            emptyEntryPassDefaultImage = "";
        }
        if (!TextUtils.isEmpty(emptyEntryPassDefaultImage)) {
            RequestBuilder<Drawable> requestBuilderLoad = Glide.with(requireContext()).load(emptyEntryPassDefaultImage);
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding4 = this.binding;
            if (fragmentMyplanEntryPassBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding4 = null;
            }
            requestBuilderLoad.into(fragmentMyplanEntryPassBinding4.noTicketDefaultIv);
        }
        EntryPassPage entryPassPage2 = getAcpUtils().getEntryPassPage();
        if (entryPassPage2 == null || (userHasNoEntryPass = entryPassPage2.getUserHasNoEntryPass()) == null) {
            userHasNoEntryPass = "";
        }
        if (!TextUtils.isEmpty(userHasNoEntryPass)) {
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding5 = this.binding;
            if (fragmentMyplanEntryPassBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding5 = null;
            }
            fragmentMyplanEntryPassBinding5.noTicketTipTv.setText(userHasNoEntryPass);
        }
        EntryPassPage entryPassPage3 = getAcpUtils().getEntryPassPage();
        if (entryPassPage3 == null || (noTicketBindTicketButton = entryPassPage3.getNoTicketBindTicketButton()) == null) {
            noTicketBindTicketButton = "";
        }
        if (!TextUtils.isEmpty(noTicketBindTicketButton)) {
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding6 = this.binding;
            if (fragmentMyplanEntryPassBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding6 = null;
            }
            fragmentMyplanEntryPassBinding6.noTicketBindTicketBtn.setText(noTicketBindTicketButton);
        }
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding7 = this.binding;
        if (fragmentMyplanEntryPassBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding7 = null;
        }
        fragmentMyplanEntryPassBinding7.noTicketBindTicketBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanEntryPassFragment.handleNoTicketViews$lambda$2(this.f$0, view);
            }
        });
        EntryPassPage entryPassPage4 = getAcpUtils().getEntryPassPage();
        if (entryPassPage4 != null && (noTicketMyPartyButton = entryPassPage4.getNoTicketMyPartyButton()) != null) {
            str = noTicketMyPartyButton;
        }
        if (!TextUtils.isEmpty(str)) {
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding8 = this.binding;
            if (fragmentMyplanEntryPassBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding8 = null;
            }
            fragmentMyplanEntryPassBinding8.noTicketMyPartyBtn.setText(str);
        }
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding9 = this.binding;
        if (fragmentMyplanEntryPassBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanEntryPassBinding2 = fragmentMyplanEntryPassBinding9;
        }
        fragmentMyplanEntryPassBinding2.noTicketMyPartyBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanEntryPassFragment.handleNoTicketViews$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleNoTicketViews$lambda$2(MyPlanEntryPassFragment myPlanEntryPassFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        EntryPassPage entryPassPage = myPlanEntryPassFragment.getAcpUtils().getEntryPassPage();
        String noTicketBindTicketUrl = entryPassPage != null ? entryPassPage.getNoTicketBindTicketUrl() : null;
        if (noTicketBindTicketUrl != null && noTicketBindTicketUrl.length() != 0) {
            myPlanEntryPassFragment.navigateToDeeplink(noTicketBindTicketUrl);
            myPlanEntryPassFragment.getMyPlanTrackingHelper().trackingEntryPassPageEvent("popup_click", MyPlanTrackingConstants.VALUE_GO_BINDING);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleNoTicketViews$lambda$3(MyPlanEntryPassFragment myPlanEntryPassFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        EntryPassPage entryPassPage = myPlanEntryPassFragment.getAcpUtils().getEntryPassPage();
        String noTicketMyPartyUrl = entryPassPage != null ? entryPassPage.getNoTicketMyPartyUrl() : null;
        if (noTicketMyPartyUrl != null && noTicketMyPartyUrl.length() != 0) {
            myPlanEntryPassFragment.navigateToDeeplink(noTicketMyPartyUrl);
            myPlanEntryPassFragment.getMyPlanTrackingHelper().trackingEntryPassPageEvent("popup_click", MyPlanTrackingConstants.VALUE_CREATE_PARTY);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void handleVerifySignatureFailureViews() {
        String emptyEntryPassDefaultImage;
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding = this.binding;
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding2 = null;
        if (fragmentMyplanEntryPassBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding = null;
        }
        fragmentMyplanEntryPassBinding.noTicketLayout.setVisibility(0);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding3 = this.binding;
        if (fragmentMyplanEntryPassBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding3 = null;
        }
        fragmentMyplanEntryPassBinding3.hasTicketLayout.setVisibility(8);
        EntryPassPage entryPassPage = getAcpUtils().getEntryPassPage();
        if (entryPassPage == null || (emptyEntryPassDefaultImage = entryPassPage.getEmptyEntryPassDefaultImage()) == null) {
            emptyEntryPassDefaultImage = "";
        }
        if (!TextUtils.isEmpty(emptyEntryPassDefaultImage)) {
            RequestBuilder<Drawable> requestBuilderLoad = Glide.with(requireContext()).load(emptyEntryPassDefaultImage);
            FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding4 = this.binding;
            if (fragmentMyplanEntryPassBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanEntryPassBinding4 = null;
            }
            requestBuilderLoad.into(fragmentMyplanEntryPassBinding4.noTicketDefaultIv);
        }
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding5 = this.binding;
        if (fragmentMyplanEntryPassBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding5 = null;
        }
        fragmentMyplanEntryPassBinding5.noTicketTipTv.setText(getString(R.string.message_notification_change_failed));
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding6 = this.binding;
        if (fragmentMyplanEntryPassBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding6 = null;
        }
        ViewGroup.LayoutParams layoutParams = fragmentMyplanEntryPassBinding6.noTicketTipTv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = requireContext().getResources().getDimensionPixelSize(com.disney.wdpro.myplanrevamp.R.dimen.myplan_entry_pass_no_ticket_image_margin);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding7 = this.binding;
        if (fragmentMyplanEntryPassBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding7 = null;
        }
        fragmentMyplanEntryPassBinding7.noTicketTipTv.setLayoutParams(marginLayoutParams);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding8 = this.binding;
        if (fragmentMyplanEntryPassBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding8 = null;
        }
        fragmentMyplanEntryPassBinding8.noTicketBindTicketBtn.setVisibility(8);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding9 = this.binding;
        if (fragmentMyplanEntryPassBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanEntryPassBinding2 = fragmentMyplanEntryPassBinding9;
        }
        fragmentMyplanEntryPassBinding2.noTicketMyPartyBtn.setVisibility(8);
    }

    private final boolean isTicketListValid() {
        return SharedPreferenceUtility.contains(getContext(), SHDRDataAbusePreventionInterceptor.VERIFY_SIGNATURE_TICKET_LIST_PATH) && SharedPreferenceUtility.getBoolean(getContext(), SHDRDataAbusePreventionInterceptor.VERIFY_SIGNATURE_TICKET_LIST_PATH, false);
    }

    private final void navigateToDeeplink(String url) {
        if (url == null || url.length() == 0) {
            return;
        }
        try {
            NavigationExecutor navigationExecutor = this.navigator;
            if (navigationExecutor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigationExecutor = null;
            }
            MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = getMyPlanRevampNavigationEntriesProvider();
            String strDecode = URLDecoder.decode(url, StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            navigationExecutor.navigate(null, myPlanRevampNavigationEntriesProvider.getDeepLinkNavigationEntry(strDecode));
        } catch (UnsupportedEncodingException e) {
            ExceptionHandler.normal(e).handleException();
        }
        requireActivity().finish();
    }

    private final void navigatorToMyPlanDetailActivity(TicketInfo ticketInfo) {
        String str;
        EntitlementType entitlementType = ticketInfo.getEntitlementType();
        if (entitlementType == null) {
            entitlementType = EntitlementType.TICKET;
        }
        EntitlementType entitlementType2 = entitlementType;
        String ticketVid = ticketInfo.getTicketVid();
        String str2 = this.planId;
        if (str2 == null || str2.length() == 0 || (str = this.planDate) == null || str.length() == 0 || entitlementType2 == null) {
            return;
        }
        MyPlanDetailsPageParam myPlanDetailsPageParam = new MyPlanDetailsPageParam(entitlementType2, this.planDate, this.planId, null, null, null, ticketVid, null, null, 440, null);
        MyPlanDetailActivity.Companion companion = MyPlanDetailActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext, myPlanDetailsPageParam)).withAnimations(new SlidingFromRightAnimation())).clearTop().build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$0(MyPlanEntryPassFragment myPlanEntryPassFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanEntryPassFragment.finishAndSetResult();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$1(MyPlanEntryPassFragment myPlanEntryPassFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanEntryPassFragment.finishAndSetResult();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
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
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final MyPlanEntryPassViewModel getMyPlanEntryPassViewModel() {
        MyPlanEntryPassViewModel myPlanEntryPassViewModel = this.myPlanEntryPassViewModel;
        if (myPlanEntryPassViewModel != null) {
            return myPlanEntryPassViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanEntryPassViewModel");
        return null;
    }

    public final MyPlanRevampNavigationEntriesProvider getMyPlanRevampNavigationEntriesProvider() {
        MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = this.myPlanRevampNavigationEntriesProvider;
        if (myPlanRevampNavigationEntriesProvider != null) {
            return myPlanRevampNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampNavigationEntriesProvider");
        return null;
    }

    public final MyPlanTrackingHelper getMyPlanTrackingHelper() {
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        if (myPlanTrackingHelper != null) {
            return myPlanTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanTrackingHelper");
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
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) applicationContext).getMyPlanRevampUIComponent().inject(this);
        setMyPlanEntryPassViewModel((MyPlanEntryPassViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(getMyPlanEntryPassViewModel().getClass()));
        getLifecycle().addObserver(getMyPlanEntryPassViewModel());
        ComponentActivity componentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = (NavigationExecutor) componentActivityRequireActivity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBindingInflate = FragmentMyplanEntryPassBinding.inflate(inflater, container, false);
        this.binding = fragmentMyplanEntryPassBindingInflate;
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding = null;
        if (fragmentMyplanEntryPassBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBindingInflate = null;
        }
        fragmentMyplanEntryPassBindingInflate.imgClose.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanEntryPassFragment.onCreateView$lambda$0(this.f$0, view);
            }
        });
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding2 = this.binding;
        if (fragmentMyplanEntryPassBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding2 = null;
        }
        fragmentMyplanEntryPassBinding2.outsideView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanEntryPassFragment.onCreateView$lambda$1(this.f$0, view);
            }
        });
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding3 = this.binding;
        if (fragmentMyplanEntryPassBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanEntryPassBinding3 = null;
        }
        MaterialTextView materialTextView = fragmentMyplanEntryPassBinding3.titleTv;
        EntryPassPage entryPassPage = getAcpUtils().getEntryPassPage();
        materialTextView.setText(entryPassPage != null ? entryPassPage.getMyEntryPass() : null);
        List<TicketInfo> list = this.ticketInfos;
        if (list == null || list.isEmpty()) {
            handleNoTicketViews();
        } else if (!getAcpUtils().getGeneralSetting().getVerifyingSignatureToggleOn() || isTicketListValid()) {
            handleHasTicketViews();
        } else {
            handleVerifySignatureFailureViews();
            SharedPreferenceUtility.remove(getContext(), SHDRDataAbusePreventionInterceptor.VERIFY_SIGNATURE_TICKET_LIST_PATH);
        }
        MyPlanTrackingHelper.trackingEntryPassPageEvent$default(getMyPlanTrackingHelper(), "popup_view", null, 2, null);
        FragmentMyplanEntryPassBinding fragmentMyplanEntryPassBinding4 = this.binding;
        if (fragmentMyplanEntryPassBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanEntryPassBinding = fragmentMyplanEntryPassBinding4;
        }
        LinearLayout root = fragmentMyplanEntryPassBinding.getRoot();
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

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setMyPlanEntryPassViewModel(MyPlanEntryPassViewModel myPlanEntryPassViewModel) {
        Intrinsics.checkNotNullParameter(myPlanEntryPassViewModel, "<set-?>");
        this.myPlanEntryPassViewModel = myPlanEntryPassViewModel;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
