package com.disney.wdpro.my_plans_ui.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.ExpeditedAccessDetails;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.adapter.PartyMemberAdapter;
import com.disney.wdpro.my_plans_ui.databinding.FragmentEecDetailScreenBinding;
import com.disney.wdpro.my_plans_ui.databinding.ViewPartySectionBinding;
import com.disney.wdpro.my_plans_ui.decorator.ViewHolderUtils;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.presentation.presenter.EECDetailsPresenter;
import com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansDetailsScreenActivity;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.my_plans_ui.util.MyPlansBannerConstants;
import com.disney.wdpro.my_plans_ui.util.MyPlansDateUtils;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001gB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0005J\u0017\u0010-\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010*J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0005J\u0019\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b0\u0010\nJ\u0019\u00101\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u0010\nJ\u0013\u00102\u001a\u00020'*\u0004\u0018\u00010\u0006¢\u0006\u0004\b2\u00103R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010f¨\u0006h"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansEECDetailScreenFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/dialog/p$d;", "Lcom/disney/wdpro/my_plans_ui/presentation/view/EECDetailsView;", "<init>", "()V", "", "completionDeepLink", "", "navigateToCompletionDeepLink", "(Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onResume", "onPause", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "uiEECItem", "populateView", "(Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;)V", "", "visibilityCTA", "displayCancelReservationView", "(I)V", "visibility", "phoneNumber", "displayPhoneNumber", "(ILjava/lang/String;)V", "", "show", "displayCreditCardGuaranteed", "(Z)V", "displayMissingInfoForDetailBanner", "displayCancelReservationBanner", "toggleCTAReservationCancel", "finishActivity", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "isDeepLinkValid", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", EADetailsManagerImpl.PLAN_ID, "Ljava/lang/String;", "Lcom/disney/wdpro/my_plans_ui/databinding/FragmentEecDetailScreenBinding;", "binding", "Lcom/disney/wdpro/my_plans_ui/databinding/FragmentEecDetailScreenBinding;", "Lcom/disney/wdpro/my_plans_ui/databinding/ViewPartySectionBinding;", "viewPartySectionBinding", "Lcom/disney/wdpro/my_plans_ui/databinding/ViewPartySectionBinding;", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/EECDetailsPresenter;", "presenter", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/EECDetailsPresenter;", "getPresenter", "()Lcom/disney/wdpro/my_plans_ui/presentation/presenter/EECDetailsPresenter;", "setPresenter", "(Lcom/disney/wdpro/my_plans_ui/presentation/presenter/EECDetailsPresenter;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "myPlansManager", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "getMyPlansManager", "()Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "setMyPlansManager", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;)V", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "myPlansConfiguration", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "getMyPlansConfiguration", "()Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "setMyPlansConfiguration", "(Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;)V", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/p;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/p;", "setFacilityUIManager", "(Lcom/disney/wdpro/facilityui/manager/p;)V", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "getMyPlansRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "setMyPlansRepository", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansEECDetailScreenFragment extends f implements p.d, EECDetailsView {
    public static final int MY_PLANS_ACTIVITY_DETAIL_REQUEST_CODE = 100;
    private FragmentEecDetailScreenBinding binding;

    @Nullable
    private String completionDeepLink;

    @Inject
    public com.disney.wdpro.facilityui.manager.p facilityUIManager;

    @Inject
    public MyPlansConfiguration myPlansConfiguration;

    @Inject
    public MyPlansManager myPlansManager;

    @Inject
    public MyPlansRepository myPlansRepository;

    @Nullable
    private String planId;

    @Inject
    public EECDetailsPresenter<EECDetailsView> presenter;

    @Inject
    public x time;

    @Nullable
    private UIEECItem uiEECItem;
    private ViewPartySectionBinding viewPartySectionBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String EEC_ITEM_KEY = "EEC_ITEM_KEY";

    @NotNull
    private static String EEC_PLAN_ID_KEY = "EEC_PLAN_ID_KEY";

    @NotNull
    private static String COMPLETION_DEEPLINK = MyPlansDetailsScreenActivity.COMPLETION_DEEPLINK;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0007J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansEECDetailScreenFragment$Companion;", "", "<init>", "()V", "MY_PLANS_ACTIVITY_DETAIL_REQUEST_CODE", "", "EEC_ITEM_KEY", "", "getEEC_ITEM_KEY", "()Ljava/lang/String;", "setEEC_ITEM_KEY", "(Ljava/lang/String;)V", "EEC_PLAN_ID_KEY", "getEEC_PLAN_ID_KEY", "setEEC_PLAN_ID_KEY", MyPlansDetailsScreenActivity.COMPLETION_DEEPLINK, "getCOMPLETION_DEEPLINK", "setCOMPLETION_DEEPLINK", "newInstance", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansEECDetailScreenFragment;", "uiEECItem", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "completionDeepLink", EADetailsManagerImpl.PLAN_ID, "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getCOMPLETION_DEEPLINK() {
            return MyPlansEECDetailScreenFragment.COMPLETION_DEEPLINK;
        }

        @NotNull
        public final String getEEC_ITEM_KEY() {
            return MyPlansEECDetailScreenFragment.EEC_ITEM_KEY;
        }

        @NotNull
        public final String getEEC_PLAN_ID_KEY() {
            return MyPlansEECDetailScreenFragment.EEC_PLAN_ID_KEY;
        }

        @JvmStatic
        @NotNull
        public final MyPlansEECDetailScreenFragment newInstance(@NotNull UIEECItem uiEECItem, @NotNull String completionDeepLink) {
            Intrinsics.checkNotNullParameter(uiEECItem, "uiEECItem");
            Intrinsics.checkNotNullParameter(completionDeepLink, "completionDeepLink");
            MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment = new MyPlansEECDetailScreenFragment();
            Bundle bundle = new Bundle();
            Companion companion = MyPlansEECDetailScreenFragment.INSTANCE;
            bundle.putSerializable(companion.getEEC_ITEM_KEY(), uiEECItem);
            bundle.putString(companion.getCOMPLETION_DEEPLINK(), completionDeepLink);
            myPlansEECDetailScreenFragment.setArguments(bundle);
            return myPlansEECDetailScreenFragment;
        }

        public final void setCOMPLETION_DEEPLINK(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            MyPlansEECDetailScreenFragment.COMPLETION_DEEPLINK = str;
        }

        public final void setEEC_ITEM_KEY(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            MyPlansEECDetailScreenFragment.EEC_ITEM_KEY = str;
        }

        public final void setEEC_PLAN_ID_KEY(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            MyPlansEECDetailScreenFragment.EEC_PLAN_ID_KEY = str;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final MyPlansEECDetailScreenFragment newInstance(@NotNull String planId, @NotNull String completionDeepLink) {
            Intrinsics.checkNotNullParameter(planId, EADetailsManagerImpl.PLAN_ID);
            Intrinsics.checkNotNullParameter(completionDeepLink, "completionDeepLink");
            MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment = new MyPlansEECDetailScreenFragment();
            Bundle bundle = new Bundle();
            Companion companion = MyPlansEECDetailScreenFragment.INSTANCE;
            bundle.putSerializable(companion.getEEC_PLAN_ID_KEY(), planId);
            bundle.putString(companion.getCOMPLETION_DEEPLINK(), completionDeepLink);
            myPlansEECDetailScreenFragment.setArguments(bundle);
            return myPlansEECDetailScreenFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCancelReservationView$lambda$0(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, View view) {
        myPlansEECDetailScreenFragment.getPresenter().cancelReservation();
    }

    private final void navigateToCompletionDeepLink(String completionDeepLink) {
        com.disney.wdpro.aligator.c cVar;
        IntentNavigationEntry.b bVarO = new IntentNavigationEntry.b(q0.d(completionDeepLink)).q().o();
        int i = R.anim.do_nothing;
        IntentNavigationEntry intentNavigationEntryM = bVarO.withAnimations(new NavigationEntry.b(i, i)).m();
        com.disney.wdpro.commons.d activity = getActivity();
        com.disney.wdpro.commons.d dVar = activity instanceof com.disney.wdpro.commons.d ? activity : null;
        if (dVar == null || (cVar = dVar.navigator) == null) {
            return;
        }
        cVar.o(intentNavigationEntryM);
    }

    @JvmStatic
    @NotNull
    public static final MyPlansEECDetailScreenFragment newInstance(@NotNull UIEECItem uIEECItem, @NotNull String str) {
        return INSTANCE.newInstance(uIEECItem, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateView$lambda$0(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, View view) {
        myPlansEECDetailScreenFragment.getPresenter().trackAnalyticsCTAClick();
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void displayCancelReservationBanner() {
        Banner.from(getMyPlansRepository().getString(getString(R.string.banner_error_message_my_plans_landing)), MyPlansBannerConstants.CANCELLING_EEC_RESERVATION, getActivity()).C(getMyPlansRepository().getString(getString(R.string.banner_error_title_my_plans_landing))).B().c(this).y();
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void displayCancelReservationView(int visibilityCTA) {
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding = this.binding;
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding2 = null;
        if (fragmentEecDetailScreenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding = null;
        }
        fragmentEecDetailScreenBinding.itineraryDetailCtaCancel.setVisibility(visibilityCTA);
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding3 = this.binding;
        if (fragmentEecDetailScreenBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentEecDetailScreenBinding2 = fragmentEecDetailScreenBinding3;
        }
        fragmentEecDetailScreenBinding2.itineraryDetailCtaCancel.setConfirmClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.ui.fragment.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlansEECDetailScreenFragment.displayCancelReservationView$lambda$0(this.a, view);
            }
        });
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void displayCreditCardGuaranteed(boolean show) {
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding = this.binding;
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding2 = null;
        if (fragmentEecDetailScreenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding = null;
        }
        fragmentEecDetailScreenBinding.containerCCG.setVisibility(show ? 0 : 8);
        if (show) {
            FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding3 = this.binding;
            if (fragmentEecDetailScreenBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentEecDetailScreenBinding3 = null;
            }
            fragmentEecDetailScreenBinding3.tvCcgHeader.setText(getMyPlansRepository().getString(getString(R.string.itinerary_credit_card_guarantee)));
            FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding4 = this.binding;
            if (fragmentEecDetailScreenBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentEecDetailScreenBinding2 = fragmentEecDetailScreenBinding4;
            }
            fragmentEecDetailScreenBinding2.tvCcgBody.setText(getMyPlansRepository().getString(getString(R.string.itinerary_credit_card_guarantee_detail)));
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void displayMissingInfoForDetailBanner() {
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding = this.binding;
        if (fragmentEecDetailScreenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding = null;
        }
        fragmentEecDetailScreenBinding.llItineraryDetailRoot.setVisibility(8);
        Banner.from(getMyPlansRepository().getString(getString(R.string.banner_error_message_my_plans_landing)), MyPlansBannerConstants.CANCELLING_EEC_RESERVATION, getActivity()).C(getMyPlansRepository().getString(getString(R.string.banner_error_title_my_plans_detail))).c(new p.d() { // from class: com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansEECDetailScreenFragment.displayMissingInfoForDetailBanner.1
            public void onErrorBannerDismiss(String tag) {
                r activity = MyPlansEECDetailScreenFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            public void onErrorBannerRetry(String tag) {
            }
        }).y();
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void displayPhoneNumber(int visibility, @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding = this.binding;
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding2 = null;
        if (fragmentEecDetailScreenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding = null;
        }
        fragmentEecDetailScreenBinding.tvCancelReservation.setVisibility(visibility);
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding3 = this.binding;
        if (fragmentEecDetailScreenBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentEecDetailScreenBinding2 = fragmentEecDetailScreenBinding3;
        }
        fragmentEecDetailScreenBinding2.tvCancelReservation.setText(getMyPlansRepository().getStringFormatted(getString(R.string.my_plans_cancel_reservation_msg), new Object[]{phoneNumber}));
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void finishActivity() {
        if (isDeepLinkValid(this.completionDeepLink)) {
            String str = this.completionDeepLink;
            Intrinsics.checkNotNull(str);
            navigateToCompletionDeepLink(str);
            return;
        }
        r activity = getActivity();
        if (activity != null) {
            r activity2 = getActivity();
            activity.setResult(-1, activity2 != null ? activity2.getIntent() : null);
        }
        r activity3 = getActivity();
        if (activity3 != null) {
            activity3.finish();
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return MyPlansAnalytics.PAGE_NAME_EEC;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.manager.p getFacilityUIManager() {
        com.disney.wdpro.facilityui.manager.p pVar = this.facilityUIManager;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUIManager");
        return null;
    }

    @NotNull
    public final MyPlansConfiguration getMyPlansConfiguration() {
        MyPlansConfiguration myPlansConfiguration = this.myPlansConfiguration;
        if (myPlansConfiguration != null) {
            return myPlansConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansConfiguration");
        return null;
    }

    @NotNull
    public final MyPlansManager getMyPlansManager() {
        MyPlansManager myPlansManager = this.myPlansManager;
        if (myPlansManager != null) {
            return myPlansManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansManager");
        return null;
    }

    @NotNull
    public final MyPlansRepository getMyPlansRepository() {
        MyPlansRepository myPlansRepository = this.myPlansRepository;
        if (myPlansRepository != null) {
            return myPlansRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansRepository");
        return null;
    }

    @NotNull
    public final EECDetailsPresenter<EECDetailsView> getPresenter() {
        EECDetailsPresenter<EECDetailsView> eECDetailsPresenter = this.presenter;
        if (eECDetailsPresenter != null) {
            return eECDetailsPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final boolean isDeepLinkValid(@Nullable String str) {
        return (str == null || StringsKt.isBlank(str) || !Pattern.compile("^(dlr|mdx)://(\\w+)").matcher(str).find()) ? false : true;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        Serializable serializable;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable(EEC_ITEM_KEY)) != null) {
            this.uiEECItem = (UIEECItem) serializable;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString(EEC_PLAN_ID_KEY)) == null) {
            string = "";
        }
        this.planId = string;
        Bundle arguments3 = getArguments();
        this.completionDeepLink = arguments3 != null ? arguments3.getString(COMPLETION_DEEPLINK) : null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBindingInflate = FragmentEecDetailScreenBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentEecDetailScreenBindingInflate, "inflate(...)");
        this.binding = fragmentEecDetailScreenBindingInflate;
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding = null;
        if (fragmentEecDetailScreenBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBindingInflate = null;
        }
        ViewPartySectionBinding viewPartySectionBinding = fragmentEecDetailScreenBindingInflate.itineraryEecDetailViewPartySection;
        Intrinsics.checkNotNullExpressionValue(viewPartySectionBinding, "itineraryEecDetailViewPartySection");
        this.viewPartySectionBinding = viewPartySectionBinding;
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding2 = this.binding;
        if (fragmentEecDetailScreenBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentEecDetailScreenBinding = fragmentEecDetailScreenBinding2;
        }
        return fragmentEecDetailScreenBinding.getRoot();
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        getPresenter().cancelReservation();
    }

    public void onPause() {
        super.onPause();
        getPresenter().unregister();
        getPresenter().detachView();
    }

    public void onResume() {
        super.onResume();
        getPresenter().attachView(this);
        getPresenter().register();
        if (this.uiEECItem != null) {
            EECDetailsPresenter<EECDetailsView> presenter = getPresenter();
            UIEECItem uIEECItem = this.uiEECItem;
            Intrinsics.checkNotNull(uIEECItem);
            presenter.checkInfoToDisplayDetail(uIEECItem);
            return;
        }
        String str = this.planId;
        if (str == null || StringsKt.isBlank(str)) {
            displayMissingInfoForDetailBanner();
            return;
        }
        EECDetailsPresenter<EECDetailsView> presenter2 = getPresenter();
        String str2 = this.planId;
        Intrinsics.checkNotNull(str2);
        presenter2.getEECPlanFromCacheAndCheckInfoToDisplayDetail(str2);
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void populateView(@NotNull UIEECItem uiEECItem) {
        SnowballHeader snowballHeader;
        Intrinsics.checkNotNullParameter(uiEECItem, "uiEECItem");
        String string = getMyPlansRepository().getString(getString(R.string.enchanting_extras_detail));
        Intrinsics.checkNotNull(string);
        ViewPartySectionBinding viewPartySectionBinding = null;
        if (string.length() > 0) {
            r activity = getActivity();
            if (activity != null) {
                activity.setTitle(string);
            }
            r activity2 = getActivity();
            if (activity2 == null || (snowballHeader = (SnowballHeader) activity2.findViewById(R.id.my_plans_detail_header)) == null) {
                r activity3 = getActivity();
                snowballHeader = activity3 != null ? (SnowballHeader) activity3.findViewById(R.id.snowball_header) : null;
            }
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(string);
            }
        }
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding = this.binding;
        if (fragmentEecDetailScreenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding = null;
        }
        TextView textView = fragmentEecDetailScreenBinding.tvItineraryDetailPlanDate;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MyPlansRepository myPlansRepository = getMyPlansRepository();
        x time = getTime();
        Date startDate = uiEECItem.getStartDate();
        Intrinsics.checkNotNullExpressionValue(startDate, "getStartDate(...)");
        textView.setText(MyPlansDateUtils.getFormattedDateForDetailScreen(contextRequireContext, myPlansRepository, time, startDate));
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding2 = this.binding;
        if (fragmentEecDetailScreenBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding2 = null;
        }
        fragmentEecDetailScreenBinding2.ivItineraryDetailImg.B(uiEECItem.getAvatarURL(), new AnimatedImageView.f().n(R.drawable.itinerary_placeholder_square));
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding3 = this.binding;
        if (fragmentEecDetailScreenBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding3 = null;
        }
        ViewHolderUtils.setText(fragmentEecDetailScreenBinding3.tvItineraryDetailName, uiEECItem.getName());
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding4 = this.binding;
        if (fragmentEecDetailScreenBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding4 = null;
        }
        ViewHolderUtils.setText(fragmentEecDetailScreenBinding4.tvItineraryDetailPlanPark, uiEECItem.getPark());
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding5 = this.binding;
        if (fragmentEecDetailScreenBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding5 = null;
        }
        ViewHolderUtils.setText(fragmentEecDetailScreenBinding5.tvItineraryDetailPlanLand, uiEECItem.getLand());
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding6 = this.binding;
        if (fragmentEecDetailScreenBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding6 = null;
        }
        fragmentEecDetailScreenBinding6.containerItineraryCardAttributes.removeAllViews();
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding7 = this.binding;
        if (fragmentEecDetailScreenBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding7 = null;
        }
        ViewHolderUtils.addAttribute(fragmentEecDetailScreenBinding7.containerItineraryCardAttributes, getContext(), getMyPlansRepository().getString(getString(R.string.itinerary_eec_reservation_at)), getTime().D().format(uiEECItem.getStartDate()));
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding8 = this.binding;
        if (fragmentEecDetailScreenBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding8 = null;
        }
        ViewHolderUtils.addAttribute(fragmentEecDetailScreenBinding8.containerItineraryCardAttributes, getContext(), getMyPlansRepository().getString(getString(R.string.my_plans_reservation_for)), String.valueOf(uiEECItem.getGuestNumber()) + EADetailsManagerImpl.NAME_SPACER + getMyPlansRepository().getString(getResources().getQuantityString(R.plurals.my_plans_guest_plurals, uiEECItem.getGuestNumber())));
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding9 = this.binding;
        if (fragmentEecDetailScreenBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding9 = null;
        }
        ViewHolderUtils.addNumericAttribute(fragmentEecDetailScreenBinding9.containerItineraryCardAttributes, getContext(), getMyPlansRepository().getString(getString(R.string.itinerary_eec_confirmation_number)), uiEECItem.getConfirmationNumber());
        ExpeditedAccessDetails eADetailsConfig = getMyPlansRepository().getEADetailsConfig();
        String cancelCTATitle = eADetailsConfig != null ? eADetailsConfig.getCancelCTATitle() : null;
        if (cancelCTATitle == null) {
            cancelCTATitle = "";
        }
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding10 = this.binding;
        if (fragmentEecDetailScreenBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding10 = null;
        }
        fragmentEecDetailScreenBinding10.itineraryDetailCtaCancel.setLocalizedTexts(cancelCTATitle, m.a(getString(R.string.my_plans_cancel_this_reservation)), m.a(getString(R.string.my_plans_no_go_back)), m.a(getString(R.string.my_plans_yes_cancel)));
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding11 = this.binding;
        if (fragmentEecDetailScreenBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding11 = null;
        }
        fragmentEecDetailScreenBinding11.itineraryDetailCtaCancel.setCTAButtonClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.ui.fragment.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlansEECDetailScreenFragment.populateView$lambda$0(this.a, view);
            }
        });
        ViewPartySectionBinding viewPartySectionBinding2 = this.viewPartySectionBinding;
        if (viewPartySectionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPartySectionBinding");
            viewPartySectionBinding2 = null;
        }
        viewPartySectionBinding2.tvItineraryDetailPartySize.setText(getMyPlansRepository().getString(getString(R.string.my_plans_party)) + EADetailsManagerImpl.NAME_SPACER + getString(R.string.my_plans_party_size, new Object[]{Integer.valueOf(uiEECItem.getGuestNumber())}));
        ViewPartySectionBinding viewPartySectionBinding3 = this.viewPartySectionBinding;
        if (viewPartySectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPartySectionBinding");
            viewPartySectionBinding3 = null;
        }
        r0.z0(viewPartySectionBinding3.rvItineraryParty, false);
        ViewPartySectionBinding viewPartySectionBinding4 = this.viewPartySectionBinding;
        if (viewPartySectionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPartySectionBinding");
            viewPartySectionBinding4 = null;
        }
        viewPartySectionBinding4.rvItineraryParty.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ViewPartySectionBinding viewPartySectionBinding5 = this.viewPartySectionBinding;
        if (viewPartySectionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPartySectionBinding");
        } else {
            viewPartySectionBinding = viewPartySectionBinding5;
        }
        RecyclerView recyclerView = viewPartySectionBinding.rvItineraryParty;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        List<Guest> guestList = uiEECItem.getGuestList();
        Intrinsics.checkNotNullExpressionValue(guestList, "getGuestList(...)");
        Map<String, String> guestAvatarURLsById = uiEECItem.getGuestAvatarURLsById();
        Intrinsics.checkNotNullExpressionValue(guestAvatarURLsById, "getGuestAvatarURLsById(...)");
        recyclerView.setAdapter(new PartyMemberAdapter(contextRequireContext2, guestList, guestAvatarURLsById, getMyPlansRepository()));
    }

    public final void setFacilityUIManager(@NotNull com.disney.wdpro.facilityui.manager.p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.facilityUIManager = pVar;
    }

    public final void setMyPlansConfiguration(@NotNull MyPlansConfiguration myPlansConfiguration) {
        Intrinsics.checkNotNullParameter(myPlansConfiguration, "<set-?>");
        this.myPlansConfiguration = myPlansConfiguration;
    }

    public final void setMyPlansManager(@NotNull MyPlansManager myPlansManager) {
        Intrinsics.checkNotNullParameter(myPlansManager, "<set-?>");
        this.myPlansManager = myPlansManager;
    }

    public final void setMyPlansRepository(@NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(myPlansRepository, "<set-?>");
        this.myPlansRepository = myPlansRepository;
    }

    public final void setPresenter(@NotNull EECDetailsPresenter<EECDetailsView> eECDetailsPresenter) {
        Intrinsics.checkNotNullParameter(eECDetailsPresenter, "<set-?>");
        this.presenter = eECDetailsPresenter;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView
    public void toggleCTAReservationCancel(boolean show) {
        FragmentEecDetailScreenBinding fragmentEecDetailScreenBinding = this.binding;
        if (fragmentEecDetailScreenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEecDetailScreenBinding = null;
        }
        fragmentEecDetailScreenBinding.itineraryDetailCtaCancel.toggleProgressView(show);
    }

    @JvmStatic
    @NotNull
    public static final MyPlansEECDetailScreenFragment newInstance(@NotNull String str, @NotNull String str2) {
        return INSTANCE.newInstance(str, str2);
    }
}
