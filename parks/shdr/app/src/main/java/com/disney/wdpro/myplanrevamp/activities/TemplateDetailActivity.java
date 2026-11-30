package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.adapters.TemplateDetailTodoListAdapter;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.TemplateDetailLayoutBinding;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment;
import com.disney.wdpro.myplanrevamp.model.CopyTemplateDataResponse;
import com.disney.wdpro.myplanrevamp.model.CopyTemplateResponse;
import com.disney.wdpro.myplanrevamp.model.CtaLink;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpcomingResponse;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.model.SectionData;
import com.disney.wdpro.myplanrevamp.model.SectionItems;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import com.disney.wdpro.myplanrevamp.model.TemplateDetail;
import com.disney.wdpro.myplanrevamp.model.UpsellInfo;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeMessageUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanCalenderViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanRevampViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateDetailViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.CopiedTwoDayPlanTemplateReminder;
import com.disney.wdpro.support.acp.model.MyPlanTemplateConfiguration;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.fort.andjni.JniLib0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0014J\"\u0010E\u001a\u00020B2\u0006\u0010F\u001a\u0002042\u0006\u0010G\u001a\u0002042\b\u0010H\u001a\u0004\u0018\u00010IH\u0014J\b\u0010J\u001a\u00020BH\u0002J\b\u0010K\u001a\u00020BH\u0002J\u0018\u0010L\u001a\u00020B2\u0006\u0010M\u001a\u0002042\u0006\u0010N\u001a\u000204H\u0002J\b\u0010O\u001a\u00020BH\u0002J\b\u0010P\u001a\u00020BH\u0002J\b\u0010Q\u001a\u00020BH\u0002J\b\u0010R\u001a\u00020BH\u0002J\u0010\u0010S\u001a\u00020B2\u0006\u0010T\u001a\u00020UH\u0002J\u0010\u0010V\u001a\u00020B2\u0006\u0010W\u001a\u000208H\u0002J\u0010\u0010X\u001a\u00020B2\u0006\u0010Y\u001a\u000208H\u0002J\b\u0010Z\u001a\u00020BH\u0002J\b\u0010[\u001a\u00020BH\u0002J\b\u0010\\\u001a\u00020BH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u000204X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000204X\u0082D¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010:\u001a\u0012\u0012\u0004\u0012\u0002080;j\b\u0012\u0004\u0012\u000208`<X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u0012\u0012\u0004\u0012\u0002080;j\b\u0012\u0004\u0012\u000208`<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010@¨\u0006^"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/TemplateDetailActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateDetailViewModel;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/TemplateDetailLayoutBinding;", "firstDayAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/TemplateDetailTodoListAdapter;", "secondDayAdapter", "myPlanCalenderViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanCalenderViewModel;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "myPlanRevampViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;", "getMyPlanRevampViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;", "setMyPlanRevampViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "zeroAlpha", "", "titleBarBackgroundStartAlpha", "titleBarBackgroundAlpha", "planId", "", "ctaTemplateName", "firstDayFacilityIds", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayFacilityIds", "isTokenExpired", "", "()Z", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "initViewModel", "initView", "headerTitleBarAlpha", "scrollY", "viewTop", "observeLiveData", "navigatorToMyPlanPage", "clickCopyAsMyPlan", "navigatorToCalendarPage", "handleDetailUi", "detail", "Lcom/disney/wdpro/myplanrevamp/model/TemplateDetail;", "navigateToDeeplink", "url", "navigatorToFinderDetail", "facilityId", "initLoadingDialog", "showDialog", "dismissDialog", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PLAN_ID = "plan_id";
    public static final String PLAN_TEMPLATE_PARAM = "plan_template";

    @Inject
    public ACPUtils acpUtils;
    private TemplateDetailLayoutBinding bindingView;
    private MulanLoadingDialog dialog;
    private TemplateDetailTodoListAdapter firstDayAdapter;
    private MyPlanCalenderViewModel myPlanCalenderViewModel;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanRevampViewModel myPlanRevampViewModel;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private TemplateDetailTodoListAdapter secondDayAdapter;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private TemplateDetailViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private final int zeroAlpha;
    private final int titleBarBackgroundStartAlpha = 82;
    private final int titleBarBackgroundAlpha = 255;
    private String planId = "";
    private String ctaTemplateName = "";
    private ArrayList<String> firstDayFacilityIds = new ArrayList<>();
    private ArrayList<String> secondDayFacilityIds = new ArrayList<>();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/TemplateDetailActivity$Companion;", "", "<init>", "()V", "PLAN_TEMPLATE_PARAM", "", "PLAN_ID", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "planTemplateId", "planId", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = "";
            }
            return companion.createIntent(context, str, str2);
        }

        public final synchronized Intent createIntent(Context context, String planTemplateId, String planId) {
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planTemplateId, "planTemplateId");
            intent = new Intent(context, (Class<?>) TemplateDetailActivity.class);
            intent.putExtra(TemplateDetailActivity.PLAN_TEMPLATE_PARAM, planTemplateId);
            intent.putExtra("plan_id", planId);
            return intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickCopyAsMyPlan() {
        MyPlanCalenderViewModel myPlanCalenderViewModel = null;
        if (!isUserLoggedIn() || isTokenExpired()) {
            this.navigator.navigateTo((NavigationEntry) getMyPlanRevampNavigationEntriesProvider().getHybridLoginNavigationEntry(null));
            return;
        }
        if (TextUtils.isEmpty(this.planId)) {
            getMyPlanRevampViewModel().getUpComingPlan().removeObservers(this);
            MyPlanCalenderViewModel myPlanCalenderViewModel2 = this.myPlanCalenderViewModel;
            if (myPlanCalenderViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
            } else {
                myPlanCalenderViewModel = myPlanCalenderViewModel2;
            }
            myPlanCalenderViewModel.getCopyTemplateMyPlan().removeObservers(this);
            navigatorToCalendarPage();
            return;
        }
        showDialog();
        MyPlanCalenderViewModel myPlanCalenderViewModel3 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
        } else {
            myPlanCalenderViewModel = myPlanCalenderViewModel3;
        }
        String str = this.planId;
        Intrinsics.checkNotNull(str);
        myPlanCalenderViewModel.copyTemplate("", str, this.firstDayFacilityIds, this.secondDayFacilityIds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleDetailUi(final TemplateDetail detail) {
        ArrayList arrayList;
        String buttonStyle;
        String description;
        String title;
        getMyPlanTrackingHelper().trackingTemplateDetailPageViewEvent(detail.getTitle());
        TemplateDetailLayoutBinding templateDetailLayoutBinding = this.bindingView;
        TemplateDetailLayoutBinding templateDetailLayoutBinding2 = null;
        if (templateDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding = null;
        }
        ImageView bannerIv = templateDetailLayoutBinding.bannerIv;
        Intrinsics.checkNotNullExpressionValue(bannerIv, "bannerIv");
        GlideUtilKt.loadUriWithDisneyStyle$default(bannerIv, detail.getBannerImage(), null, 2, null);
        if (!TextUtils.isEmpty(detail.getTitle())) {
            this.ctaTemplateName = detail.getTitle();
            TemplateDetailLayoutBinding templateDetailLayoutBinding3 = this.bindingView;
            if (templateDetailLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding3 = null;
            }
            MaterialTextView materialTextView = templateDetailLayoutBinding3.titleText;
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            String title2 = detail.getTitle();
            Intrinsics.checkNotNull(title2);
            materialTextView.setText(viewUtils.stripHtml(title2));
            TemplateDetailLayoutBinding templateDetailLayoutBinding4 = this.bindingView;
            if (templateDetailLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding4 = null;
            }
            templateDetailLayoutBinding4.titleTv.post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateDetailActivity.handleDetailUi$lambda$9(this.f$0, detail);
                }
            });
        }
        List<TagFilter> facetTag = detail.getFacetTag();
        if (facetTag != null) {
            arrayList = new ArrayList();
            Iterator<T> it = facetTag.iterator();
            while (it.hasNext()) {
                String value = ((TagFilter) it.next()).getValue();
                if (value != null) {
                    arrayList.add(value);
                }
            }
        } else {
            arrayList = null;
        }
        TemplateDetailLayoutBinding templateDetailLayoutBinding5 = this.bindingView;
        if (templateDetailLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding5 = null;
        }
        templateDetailLayoutBinding5.textFlowLayout.setSubTextSize(12.0f);
        if (arrayList != null) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding6 = this.bindingView;
            if (templateDetailLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding6 = null;
            }
            templateDetailLayoutBinding6.textFlowLayout.initData(arrayList);
            Unit unit = Unit.INSTANCE;
        }
        if (!TextUtils.isEmpty(detail.getDescription())) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding7 = this.bindingView;
            if (templateDetailLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding7 = null;
            }
            templateDetailLayoutBinding7.descriptionTv.post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateDetailActivity.handleDetailUi$lambda$12(this.f$0, detail);
                }
            });
        }
        List<SectionData> sections = detail.getSections();
        if (sections != null && (!sections.isEmpty()) && detail.getSections().size() <= 2) {
            SectionData sectionData = detail.getSections().get(0);
            List<SectionItems> sectionItems = sectionData.getSectionItems();
            Integer numValueOf = sectionItems != null ? Integer.valueOf(sectionItems.size()) : null;
            TemplateDetailLayoutBinding templateDetailLayoutBinding8 = this.bindingView;
            if (templateDetailLayoutBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding8 = null;
            }
            templateDetailLayoutBinding8.firstDayTodoListLayout.getRoot().setVisibility(0);
            TemplateDetailLayoutBinding templateDetailLayoutBinding9 = this.bindingView;
            if (templateDetailLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding9 = null;
            }
            MaterialTextView materialTextView2 = templateDetailLayoutBinding9.firstDayTodoListLayout.todoListTitleTv;
            String title3 = sectionData.getTitle();
            materialTextView2.setText(title3 != null ? StringsKt.replace$default(title3, "%@", String.valueOf(numValueOf), false, 4, (Object) null) : null);
            TemplateDetailLayoutBinding templateDetailLayoutBinding10 = this.bindingView;
            if (templateDetailLayoutBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding10 = null;
            }
            templateDetailLayoutBinding10.firstDayTodoListLayout.todoListRv.setLayoutManager(new LinearLayoutManager(this, 1, false));
            List<SectionItems> sectionItems2 = sectionData.getSectionItems();
            Intrinsics.checkNotNull(sectionItems2);
            this.firstDayAdapter = new TemplateDetailTodoListAdapter(this, sectionItems2);
            TemplateDetailLayoutBinding templateDetailLayoutBinding11 = this.bindingView;
            if (templateDetailLayoutBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding11 = null;
            }
            RecyclerView recyclerView = templateDetailLayoutBinding11.firstDayTodoListLayout.todoListRv;
            TemplateDetailTodoListAdapter templateDetailTodoListAdapter = this.firstDayAdapter;
            if (templateDetailTodoListAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstDayAdapter");
                templateDetailTodoListAdapter = null;
            }
            recyclerView.setAdapter(templateDetailTodoListAdapter);
            TemplateDetailTodoListAdapter templateDetailTodoListAdapter2 = this.firstDayAdapter;
            if (templateDetailTodoListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstDayAdapter");
                templateDetailTodoListAdapter2 = null;
            }
            templateDetailTodoListAdapter2.setOnClickListener(new TemplateDetailTodoListAdapter.OnClickLister() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity.handleDetailUi.4
                @Override // com.disney.wdpro.myplanrevamp.adapters.TemplateDetailTodoListAdapter.OnClickLister
                public void onItemClick(String facilityId) {
                    Intrinsics.checkNotNullParameter(facilityId, "facilityId");
                    TemplateDetailActivity.this.navigatorToFinderDetail(facilityId);
                }
            });
            List<SectionItems> sectionItems3 = sectionData.getSectionItems();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = sectionItems3.iterator();
            while (it2.hasNext()) {
                String facilityId = ((SectionItems) it2.next()).getFacilityId();
                if (facilityId != null) {
                    arrayList2.add(facilityId);
                }
            }
            this.firstDayFacilityIds = new ArrayList<>(arrayList2);
            if (detail.getSections().size() == 2) {
                SectionData sectionData2 = detail.getSections().get(1);
                List<SectionItems> sectionItems4 = sectionData2.getSectionItems();
                Integer numValueOf2 = sectionItems4 != null ? Integer.valueOf(sectionItems4.size()) : null;
                TemplateDetailLayoutBinding templateDetailLayoutBinding12 = this.bindingView;
                if (templateDetailLayoutBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    templateDetailLayoutBinding12 = null;
                }
                templateDetailLayoutBinding12.secondDayTodoListLayout.getRoot().setVisibility(0);
                TemplateDetailLayoutBinding templateDetailLayoutBinding13 = this.bindingView;
                if (templateDetailLayoutBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    templateDetailLayoutBinding13 = null;
                }
                MaterialTextView materialTextView3 = templateDetailLayoutBinding13.secondDayTodoListLayout.todoListTitleTv;
                String title4 = sectionData2.getTitle();
                materialTextView3.setText(title4 != null ? StringsKt.replace$default(title4, "%@", String.valueOf(numValueOf2), false, 4, (Object) null) : null);
                TemplateDetailLayoutBinding templateDetailLayoutBinding14 = this.bindingView;
                if (templateDetailLayoutBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    templateDetailLayoutBinding14 = null;
                }
                templateDetailLayoutBinding14.secondDayTodoListLayout.todoListRv.setLayoutManager(new LinearLayoutManager(this, 1, false));
                List<SectionItems> sectionItems5 = sectionData2.getSectionItems();
                Intrinsics.checkNotNull(sectionItems5);
                this.secondDayAdapter = new TemplateDetailTodoListAdapter(this, sectionItems5);
                TemplateDetailLayoutBinding templateDetailLayoutBinding15 = this.bindingView;
                if (templateDetailLayoutBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    templateDetailLayoutBinding15 = null;
                }
                RecyclerView recyclerView2 = templateDetailLayoutBinding15.secondDayTodoListLayout.todoListRv;
                TemplateDetailTodoListAdapter templateDetailTodoListAdapter3 = this.secondDayAdapter;
                if (templateDetailTodoListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("secondDayAdapter");
                    templateDetailTodoListAdapter3 = null;
                }
                recyclerView2.setAdapter(templateDetailTodoListAdapter3);
                TemplateDetailTodoListAdapter templateDetailTodoListAdapter4 = this.secondDayAdapter;
                if (templateDetailTodoListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("secondDayAdapter");
                    templateDetailTodoListAdapter4 = null;
                }
                templateDetailTodoListAdapter4.setOnClickListener(new TemplateDetailTodoListAdapter.OnClickLister() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity.handleDetailUi.7
                    @Override // com.disney.wdpro.myplanrevamp.adapters.TemplateDetailTodoListAdapter.OnClickLister
                    public void onItemClick(String facilityId2) {
                        Intrinsics.checkNotNullParameter(facilityId2, "facilityId");
                        TemplateDetailActivity.this.navigatorToFinderDetail(facilityId2);
                    }
                });
                List<SectionItems> sectionItems6 = sectionData2.getSectionItems();
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it3 = sectionItems6.iterator();
                while (it3.hasNext()) {
                    String facilityId2 = ((SectionItems) it3.next()).getFacilityId();
                    if (facilityId2 != null) {
                        arrayList3.add(facilityId2);
                    }
                }
                this.secondDayFacilityIds = new ArrayList<>(arrayList3);
            }
        }
        String disclaimer = detail.getDisclaimer();
        if (disclaimer != null) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding16 = this.bindingView;
            if (templateDetailLayoutBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding16 = null;
            }
            templateDetailLayoutBinding16.disclaimerTv.setText(disclaimer);
            TemplateDetailLayoutBinding templateDetailLayoutBinding17 = this.bindingView;
            if (templateDetailLayoutBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding17 = null;
            }
            templateDetailLayoutBinding17.disclaimerTv.setVisibility(0);
            Unit unit2 = Unit.INSTANCE;
        }
        if (detail.getUpsellInfo() == null) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding18 = this.bindingView;
            if (templateDetailLayoutBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateDetailLayoutBinding2 = templateDetailLayoutBinding18;
            }
            templateDetailLayoutBinding2.recommendBannerBg.setVisibility(8);
            return;
        }
        TemplateDetailLayoutBinding templateDetailLayoutBinding19 = this.bindingView;
        if (templateDetailLayoutBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding19 = null;
        }
        templateDetailLayoutBinding19.recommendBannerBg.setVisibility(0);
        Glide.with(this).load(detail.getRecommendationBackgroundImage()).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity.handleDetailUi.11
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                TemplateDetailLayoutBinding templateDetailLayoutBinding20 = TemplateDetailActivity.this.bindingView;
                if (templateDetailLayoutBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    templateDetailLayoutBinding20 = null;
                }
                templateDetailLayoutBinding20.recommendBannerBg.setBackground(resource);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }
        });
        TemplateDetailLayoutBinding templateDetailLayoutBinding20 = this.bindingView;
        if (templateDetailLayoutBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding20 = null;
        }
        ImageView recommendItemIv = templateDetailLayoutBinding20.recommendItemIv;
        Intrinsics.checkNotNullExpressionValue(recommendItemIv, "recommendItemIv");
        UpsellInfo upsellInfo = detail.getUpsellInfo();
        GlideUtilKt.loadUriWithDisneyStyle$default(recommendItemIv, upsellInfo != null ? upsellInfo.getImage() : null, null, 2, null);
        UpsellInfo upsellInfo2 = detail.getUpsellInfo();
        if (upsellInfo2 != null && (title = upsellInfo2.getTitle()) != null) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding21 = this.bindingView;
            if (templateDetailLayoutBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding21 = null;
            }
            templateDetailLayoutBinding21.recommendItemTitleTv.setText(title);
            Unit unit3 = Unit.INSTANCE;
        }
        UpsellInfo upsellInfo3 = detail.getUpsellInfo();
        if (upsellInfo3 != null && (description = upsellInfo3.getDescription()) != null) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding22 = this.bindingView;
            if (templateDetailLayoutBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding22 = null;
            }
            templateDetailLayoutBinding22.recommendItemDescriptionTv.setText(description);
            Unit unit4 = Unit.INSTANCE;
        }
        final UpsellInfo upsellInfo4 = detail.getUpsellInfo();
        if (upsellInfo4 == null || (buttonStyle = upsellInfo4.getButtonStyle()) == null) {
            return;
        }
        if (Intrinsics.areEqual(buttonStyle, "Link")) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding23 = this.bindingView;
            if (templateDetailLayoutBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding23 = null;
            }
            templateDetailLayoutBinding23.linkCtaLayout.setVisibility(0);
            TemplateDetailLayoutBinding templateDetailLayoutBinding24 = this.bindingView;
            if (templateDetailLayoutBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding24 = null;
            }
            templateDetailLayoutBinding24.secondaryCtaLayout.setVisibility(8);
            TemplateDetailLayoutBinding templateDetailLayoutBinding25 = this.bindingView;
            if (templateDetailLayoutBinding25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding25 = null;
            }
            templateDetailLayoutBinding25.linkCtaTv.setText(upsellInfo4.getButtonName());
            TemplateDetailLayoutBinding templateDetailLayoutBinding26 = this.bindingView;
            if (templateDetailLayoutBinding26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateDetailLayoutBinding2 = templateDetailLayoutBinding26;
            }
            templateDetailLayoutBinding2.linkCtaTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TemplateDetailActivity.handleDetailUi$lambda$22$lambda$20(this.f$0, upsellInfo4, view);
                }
            });
            Intrinsics.checkNotNull(Glide.with(this).asDrawable().load(upsellInfo4.getButtonIcon()).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$handleDetailUi$14$2
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    resource.mutate();
                    int iApplyDimension = (int) TypedValue.applyDimension(1, 16.0f, this.this$0.getResources().getDisplayMetrics());
                    resource.setBounds(0, 0, iApplyDimension, iApplyDimension);
                    TemplateDetailLayoutBinding templateDetailLayoutBinding27 = this.this$0.bindingView;
                    if (templateDetailLayoutBinding27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                        templateDetailLayoutBinding27 = null;
                    }
                    templateDetailLayoutBinding27.linkCtaTv.setCompoundDrawablesRelative(null, null, resource, null);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }
            }));
            return;
        }
        if (!Intrinsics.areEqual(buttonStyle, MyPlanConstants.RECOMMEND_BUTTON_TYPE_SECONDARY)) {
            Unit unit5 = Unit.INSTANCE;
            return;
        }
        TemplateDetailLayoutBinding templateDetailLayoutBinding27 = this.bindingView;
        if (templateDetailLayoutBinding27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding27 = null;
        }
        templateDetailLayoutBinding27.linkCtaLayout.setVisibility(8);
        TemplateDetailLayoutBinding templateDetailLayoutBinding28 = this.bindingView;
        if (templateDetailLayoutBinding28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding28 = null;
        }
        templateDetailLayoutBinding28.secondaryCtaLayout.setVisibility(0);
        TemplateDetailLayoutBinding templateDetailLayoutBinding29 = this.bindingView;
        if (templateDetailLayoutBinding29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding29 = null;
        }
        templateDetailLayoutBinding29.secondaryCtaTv.setText(upsellInfo4.getButtonName());
        TemplateDetailLayoutBinding templateDetailLayoutBinding30 = this.bindingView;
        if (templateDetailLayoutBinding30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding30 = null;
        }
        templateDetailLayoutBinding30.priceCurrencyTv.setText(upsellInfo4.getPriceCurrency());
        TemplateDetailLayoutBinding templateDetailLayoutBinding31 = this.bindingView;
        if (templateDetailLayoutBinding31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding31 = null;
        }
        templateDetailLayoutBinding31.priceTv.setText(upsellInfo4.getPrice());
        TemplateDetailLayoutBinding templateDetailLayoutBinding32 = this.bindingView;
        if (templateDetailLayoutBinding32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding32 = null;
        }
        templateDetailLayoutBinding32.priceLabelTv.setText(upsellInfo4.getPriceLabel());
        TemplateDetailLayoutBinding templateDetailLayoutBinding33 = this.bindingView;
        if (templateDetailLayoutBinding33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateDetailLayoutBinding2 = templateDetailLayoutBinding33;
        }
        templateDetailLayoutBinding2.secondaryCtaTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateDetailActivity.handleDetailUi$lambda$22$lambda$21(this.f$0, upsellInfo4, view);
            }
        });
        Unit unit6 = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDetailUi$lambda$12(TemplateDetailActivity templateDetailActivity, TemplateDetail templateDetail) {
        try {
            TemplateDetailLayoutBinding templateDetailLayoutBinding = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding = null;
            }
            MaterialTextView materialTextView = templateDetailLayoutBinding.descriptionTv;
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            String description = templateDetail.getDescription();
            Intrinsics.checkNotNull(description);
            materialTextView.setText(viewUtils.buildHtmlDescription(description));
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleDetailUi$lambda$22$lambda$20(TemplateDetailActivity templateDetailActivity, UpsellInfo upsellInfo, View view) {
        String androidDeepLink;
        NBSActionInstrumentation.onClickEventEnter(view);
        templateDetailActivity.getMyPlanTrackingHelper().trackingTemplateClickEvent("template_detail", MyPlanTrackingConstants.CHECK_PRICE_CAT_NAME, templateDetailActivity.ctaTemplateName);
        CtaLink ctaLink = upsellInfo.getCtaLink();
        if (ctaLink == null || (androidDeepLink = ctaLink.getAndroidDeepLink()) == null) {
            androidDeepLink = "";
        }
        templateDetailActivity.navigateToDeeplink(androidDeepLink);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleDetailUi$lambda$22$lambda$21(TemplateDetailActivity templateDetailActivity, UpsellInfo upsellInfo, View view) {
        String androidDeepLink;
        NBSActionInstrumentation.onClickEventEnter(view);
        templateDetailActivity.getMyPlanTrackingHelper().trackingTemplateClickEvent("template_detail", MyPlanTrackingConstants.CHOOSE_CAT_NAME, templateDetailActivity.ctaTemplateName);
        CtaLink ctaLink = upsellInfo.getCtaLink();
        if (ctaLink == null || (androidDeepLink = ctaLink.getAndroidDeepLink()) == null) {
            androidDeepLink = "";
        }
        templateDetailActivity.navigateToDeeplink(androidDeepLink);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDetailUi$lambda$9(TemplateDetailActivity templateDetailActivity, TemplateDetail templateDetail) {
        try {
            TemplateDetailLayoutBinding templateDetailLayoutBinding = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding = null;
            }
            MaterialTextView materialTextView = templateDetailLayoutBinding.titleTv;
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            String title = templateDetail.getTitle();
            Intrinsics.checkNotNull(title);
            materialTextView.setText(viewUtils.buildHtmlDescription(title));
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void headerTitleBarAlpha(int scrollY, int viewTop) {
        TemplateDetailLayoutBinding templateDetailLayoutBinding = null;
        if (scrollY <= this.zeroAlpha) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding2 = this.bindingView;
            if (templateDetailLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding2 = null;
            }
            templateDetailLayoutBinding2.titleBar.getBackground().setAlpha(this.zeroAlpha);
            TemplateDetailLayoutBinding templateDetailLayoutBinding3 = this.bindingView;
            if (templateDetailLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateDetailLayoutBinding = templateDetailLayoutBinding3;
            }
            templateDetailLayoutBinding.titleText.setTextColor(getColor(R.color.transparent));
            return;
        }
        if (1 > scrollY || scrollY > viewTop) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding4 = this.bindingView;
            if (templateDetailLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding4 = null;
            }
            templateDetailLayoutBinding4.titleBar.setBackgroundColor(getColor(R.color.white));
            TemplateDetailLayoutBinding templateDetailLayoutBinding5 = this.bindingView;
            if (templateDetailLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding5 = null;
            }
            templateDetailLayoutBinding5.titleText.setTextColor(getColor(R.color.shdr_mulan_gray));
            TemplateDetailLayoutBinding templateDetailLayoutBinding6 = this.bindingView;
            if (templateDetailLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding6 = null;
            }
            templateDetailLayoutBinding6.backIcon.setImageResource(com.disney.wdpro.myplanrevamp.R.drawable.back_icon_dark_75_percent);
            TemplateDetailLayoutBinding templateDetailLayoutBinding7 = this.bindingView;
            if (templateDetailLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateDetailLayoutBinding = templateDetailLayoutBinding7;
            }
            templateDetailLayoutBinding.backView.setBackgroundColor(0);
            return;
        }
        TemplateDetailLayoutBinding templateDetailLayoutBinding8 = this.bindingView;
        if (templateDetailLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding8 = null;
        }
        templateDetailLayoutBinding8.titleBar.setBackgroundColor(getColor(R.color.white));
        int i = (int) ((scrollY / viewTop) * this.titleBarBackgroundAlpha);
        if (i > this.titleBarBackgroundStartAlpha) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding9 = this.bindingView;
            if (templateDetailLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding9 = null;
            }
            templateDetailLayoutBinding9.titleBar.getBackground().setAlpha(i);
        } else {
            TemplateDetailLayoutBinding templateDetailLayoutBinding10 = this.bindingView;
            if (templateDetailLayoutBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding10 = null;
            }
            templateDetailLayoutBinding10.titleBar.getBackground().setAlpha(this.titleBarBackgroundStartAlpha);
        }
        TemplateDetailLayoutBinding templateDetailLayoutBinding11 = this.bindingView;
        if (templateDetailLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding11 = null;
        }
        templateDetailLayoutBinding11.titleText.setTextColor(getColor(R.color.shdr_mulan_gray));
        TemplateDetailLayoutBinding templateDetailLayoutBinding12 = this.bindingView;
        if (templateDetailLayoutBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding12 = null;
        }
        templateDetailLayoutBinding12.backIcon.setImageResource(com.disney.wdpro.facilityui.R.drawable.finder_detail_topbar_back_icon);
        TemplateDetailLayoutBinding templateDetailLayoutBinding13 = this.bindingView;
        if (templateDetailLayoutBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateDetailLayoutBinding = templateDetailLayoutBinding13;
        }
        templateDetailLayoutBinding.backView.setBackgroundResource(com.disney.wdpro.facilityui.R.drawable.finder_detail_topbar_back_icon_bg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(this, R.style.MulanLoadingDialog);
        this.dialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.dialog;
        MulanLoadingDialog mulanLoadingDialog3 = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.dismissDialog();
            }
        });
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog4 = this.dialog;
        if (mulanLoadingDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog3 = mulanLoadingDialog4;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog3);
    }

    private final void initView() {
        headerTitleBarAlpha(0, 0);
        TemplateDetailLayoutBinding templateDetailLayoutBinding = this.bindingView;
        TemplateDetailLayoutBinding templateDetailLayoutBinding2 = null;
        if (templateDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding = null;
        }
        templateDetailLayoutBinding.backView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateDetailActivity.initView$lambda$0(this.f$0, view);
            }
        });
        TemplateDetailLayoutBinding templateDetailLayoutBinding3 = this.bindingView;
        if (templateDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding3 = null;
        }
        templateDetailLayoutBinding3.toolbarBackIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateDetailActivity.initView$lambda$1(this.f$0, view);
            }
        });
        TemplateDetailLayoutBinding templateDetailLayoutBinding4 = this.bindingView;
        if (templateDetailLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding4 = null;
        }
        templateDetailLayoutBinding4.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda2
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                TemplateDetailActivity.initView$lambda$2(this.f$0, nestedScrollView, i, i2, i3, i4);
            }
        });
        TemplateDetailLayoutBinding templateDetailLayoutBinding5 = this.bindingView;
        if (templateDetailLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding5 = null;
        }
        templateDetailLayoutBinding5.bottomButton.setText(getAcpUtils().getMyPlanTemplateConfiguration().getAddTemplateBtnText());
        TemplateDetailLayoutBinding templateDetailLayoutBinding6 = this.bindingView;
        if (templateDetailLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding6 = null;
        }
        MaterialButton bottomButton = templateDetailLayoutBinding6.bottomButton;
        Intrinsics.checkNotNullExpressionValue(bottomButton, "bottomButton");
        ViewExtensionKt.setDebouncedOnClickListener$default(bottomButton, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return TemplateDetailActivity.initView$lambda$3(this.f$0);
            }
        }, 1, null);
        TemplateDetailLayoutBinding templateDetailLayoutBinding7 = this.bindingView;
        if (templateDetailLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateDetailLayoutBinding2 = templateDetailLayoutBinding7;
        }
        templateDetailLayoutBinding2.loadFailedLayout.setRetryClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return TemplateDetailActivity.initView$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(TemplateDetailActivity templateDetailActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        templateDetailActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$1(TemplateDetailActivity templateDetailActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        templateDetailActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(TemplateDetailActivity templateDetailActivity, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        TemplateDetailLayoutBinding templateDetailLayoutBinding = templateDetailActivity.bindingView;
        if (templateDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateDetailLayoutBinding = null;
        }
        templateDetailActivity.headerTitleBarAlpha(i2, templateDetailLayoutBinding.contentLl.getTop());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context, androidx.fragment.app.FragmentActivity, com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity, java.lang.Object] */
    public static final Unit initView$lambda$3(TemplateDetailActivity templateDetailActivity) {
        ?? r1;
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        if (viewUtils.isNotConnectNetwork(templateDetailActivity)) {
            ?? r2 = templateDetailActivity;
            ViewUtils.showNotNetworkToast$default(viewUtils, r2, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
            r1 = r2;
        } else {
            viewUtils.checkIsTncAccepted(templateDetailActivity, templateDetailActivity.getAcpUtils(), new TemplateDetailActivity$initView$4$1(templateDetailActivity));
            r1 = templateDetailActivity;
        }
        r1.getMyPlanTrackingHelper().trackingTemplateClickEvent("template_detail", MyPlanTrackingConstants.ADD_CAT_NAME, ((TemplateDetailActivity) r1).ctaTemplateName);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4(TemplateDetailActivity templateDetailActivity) {
        TemplateDetailViewModel templateDetailViewModel = templateDetailActivity.viewModel;
        if (templateDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateDetailViewModel = null;
        }
        templateDetailViewModel.callTemplateDetailService();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViewModel() {
        String stringExtra = getIntent().getStringExtra(PLAN_TEMPLATE_PARAM);
        this.planId = getIntent().getStringExtra("plan_id");
        this.viewModel = (TemplateDetailViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(TemplateDetailViewModel.class);
        setMyPlanRevampViewModel((MyPlanRevampViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(MyPlanRevampViewModel.class));
        this.myPlanCalenderViewModel = (MyPlanCalenderViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(MyPlanCalenderViewModel.class);
        TemplateDetailViewModel templateDetailViewModel = this.viewModel;
        MyPlanCalenderViewModel myPlanCalenderViewModel = null;
        if (templateDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateDetailViewModel = null;
        }
        templateDetailViewModel.setPlanTemplateId(stringExtra);
        Lifecycle lifecycle = getLifecycle();
        TemplateDetailViewModel templateDetailViewModel2 = this.viewModel;
        if (templateDetailViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateDetailViewModel2 = null;
        }
        lifecycle.addObserver(templateDetailViewModel2);
        getLifecycle().addObserver(getMyPlanRevampViewModel());
        Lifecycle lifecycle2 = getLifecycle();
        MyPlanCalenderViewModel myPlanCalenderViewModel2 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
        } else {
            myPlanCalenderViewModel = myPlanCalenderViewModel2;
        }
        lifecycle2.addObserver(myPlanCalenderViewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isTokenExpired() {
        HybridLoginManager companion = HybridLoginManager.INSTANCE.getInstance();
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        return companion.isNativeTokenExpire(this, authenticationManager);
    }

    private final void navigateToDeeplink(String url) {
        if (TextUtils.isEmpty(url)) {
            return;
        }
        try {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
            MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = getMyPlanRevampNavigationEntriesProvider();
            String strDecode = URLDecoder.decode(url, StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            navigate(null, myPlanRevampNavigationEntriesProvider.getDeepLinkNavigationEntry(strDecode));
        } catch (UnsupportedEncodingException e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigatorToCalendarPage() {
        MyPlanCalenderActivity.Companion companion = MyPlanCalenderActivity.INSTANCE;
        String str = this.planId;
        if (str == null) {
            str = "";
        }
        navigate(null, ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(MyPlanCalenderActivity.Companion.createIntent$default(companion, this, null, MyPlanCalenderFragment.ENTRY_FROM_TYPE_TEMPLATE_DETAIL, str, this.firstDayFacilityIds, this.secondDayFacilityIds, 2, null)).withAnimations(new SlidingUpAnimation())).clearTop().build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigatorToFinderDetail(String facilityId) {
        try {
            this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createFacilityDetailActivityIntent(this, facilityId, null, null, null)).withAnimations(new SlidingFromRightAnimation())).build());
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigatorToMyPlanPage() {
        try {
            this.navigator.navigateTo((NavigationEntry) getMyPlanRevampNavigationEntriesProvider().getDeepLinkNavigationEntry(MyPlanConstants.MYPLAN_PAGE_DEEPLINK));
            finish();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void observeLiveData() {
        TemplateDetailViewModel templateDetailViewModel = this.viewModel;
        MyPlanCalenderViewModel myPlanCalenderViewModel = null;
        if (templateDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateDetailViewModel = null;
        }
        templateDetailViewModel.getTemplateDetail().observe(this, new TemplateDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateDetailActivity.observeLiveData$lambda$5(this.f$0, (TemplateDetail) obj);
            }
        }));
        TemplateDetailViewModel templateDetailViewModel2 = this.viewModel;
        if (templateDetailViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateDetailViewModel2 = null;
        }
        templateDetailViewModel2.getShowLoadFailedView().observe(this, new TemplateDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateDetailActivity.observeLiveData$lambda$6(this.f$0, (Boolean) obj);
            }
        }));
        MyPlanCalenderViewModel myPlanCalenderViewModel2 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
        } else {
            myPlanCalenderViewModel = myPlanCalenderViewModel2;
        }
        myPlanCalenderViewModel.getCopyTemplateMyPlan().observe(this, new TemplateDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateDetailActivity.observeLiveData$lambda$7(this.f$0, (CopyTemplateResponse) obj);
            }
        }));
        getMyPlanRevampViewModel().getUpComingPlan().observe(this, new TemplateDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateDetailActivity.observeLiveData$lambda$8(this.f$0, (MyPlanUpcomingResponse) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(TemplateDetailActivity templateDetailActivity, TemplateDetail templateDetail) {
        templateDetailActivity.dismissDialog();
        Intrinsics.checkNotNull(templateDetail);
        templateDetailActivity.handleDetailUi(templateDetail);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observeLiveData$lambda$6(TemplateDetailActivity templateDetailActivity, Boolean bool) {
        templateDetailActivity.dismissDialog();
        TemplateDetailLayoutBinding templateDetailLayoutBinding = null;
        if (bool.booleanValue()) {
            TemplateDetailLayoutBinding templateDetailLayoutBinding2 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding2 = null;
            }
            templateDetailLayoutBinding2.loadFailedLayout.setVisibility(0);
            TemplateDetailLayoutBinding templateDetailLayoutBinding3 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding3 = null;
            }
            templateDetailLayoutBinding3.contentFl.setVisibility(8);
            TemplateDetailLayoutBinding templateDetailLayoutBinding4 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding4 = null;
            }
            templateDetailLayoutBinding4.bottomButtonLl.setVisibility(8);
            TemplateDetailLayoutBinding templateDetailLayoutBinding5 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateDetailLayoutBinding = templateDetailLayoutBinding5;
            }
            templateDetailLayoutBinding.getRoot().setBackgroundColor(-1);
        } else {
            TemplateDetailLayoutBinding templateDetailLayoutBinding6 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding6 = null;
            }
            templateDetailLayoutBinding6.loadFailedLayout.setVisibility(8);
            TemplateDetailLayoutBinding templateDetailLayoutBinding7 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding7 = null;
            }
            templateDetailLayoutBinding7.contentFl.setVisibility(0);
            TemplateDetailLayoutBinding templateDetailLayoutBinding8 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateDetailLayoutBinding8 = null;
            }
            templateDetailLayoutBinding8.bottomButtonLl.setVisibility(0);
            TemplateDetailLayoutBinding templateDetailLayoutBinding9 = templateDetailActivity.bindingView;
            if (templateDetailLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateDetailLayoutBinding = templateDetailLayoutBinding9;
            }
            templateDetailLayoutBinding.getRoot().setBackgroundColor(templateDetailActivity.getColor(R.color.shdr_mulan_gray_five));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Unit observeLiveData$lambda$7(TemplateDetailActivity templateDetailActivity, CopyTemplateResponse copyTemplateResponse) {
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder;
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder2;
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder3;
        templateDetailActivity.dismissDialog();
        if (copyTemplateResponse == null) {
            return Unit.INSTANCE;
        }
        String code = copyTemplateResponse.getCode();
        if (code != null) {
            int iHashCode = code.hashCode();
            String confirm = null;
            if (iHashCode != 48) {
                switch (iHashCode) {
                    case -91599306:
                        if (code.equals(ErrorCodeMessageUtils.COPY_TEMPLATE_PLAN_FAILED_CODE)) {
                            templateDetailActivity.getSharedViewModel().getShowCopyTemplateToast().setValue(ErrorCodeMessageUtils.COPY_TEMPLATE_PLAN_FAILED_CODE);
                            templateDetailActivity.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                            templateDetailActivity.navigatorToMyPlanPage();
                        }
                        break;
                    case -91599305:
                        if (code.equals(ErrorCodeMessageUtils.COPY_TEMPLATE_PLAN_EXCEED_MAX_LIMIT_CODE)) {
                            ViewUtils viewUtils = ViewUtils.INSTANCE;
                            MyPlanTemplateConfiguration myPlanTemplateConfiguration = templateDetailActivity.getAcpUtils().getMyPlanTemplateConfiguration();
                            confirm = myPlanTemplateConfiguration != null ? myPlanTemplateConfiguration.getAddLimitToast() : null;
                            viewUtils.showToast(templateDetailActivity, new ToastCopyCase(confirm == null ? "" : confirm, MulanBanner.BannerType.ERROR, false, false, 12, null));
                        }
                        break;
                }
            } else if (code.equals("0")) {
                CopyTemplateDataResponse data = copyTemplateResponse.getData();
                if (data != null ? Intrinsics.areEqual(data.getTwoDayPlan(), Boolean.TRUE) : false) {
                    MutableLiveData showCopyTemplateDialog = templateDetailActivity.getSharedViewModel().getShowCopyTemplateDialog();
                    MyPlanTemplateConfiguration myPlanTemplateConfiguration2 = templateDetailActivity.getAcpUtils().getMyPlanTemplateConfiguration();
                    String title = (myPlanTemplateConfiguration2 == null || (copiedTwoDayPlanTemplateReminder3 = myPlanTemplateConfiguration2.getCopiedTwoDayPlanTemplateReminder()) == null) ? null : copiedTwoDayPlanTemplateReminder3.getTitle();
                    MyPlanTemplateConfiguration myPlanTemplateConfiguration3 = templateDetailActivity.getAcpUtils().getMyPlanTemplateConfiguration();
                    String message = (myPlanTemplateConfiguration3 == null || (copiedTwoDayPlanTemplateReminder2 = myPlanTemplateConfiguration3.getCopiedTwoDayPlanTemplateReminder()) == null) ? null : copiedTwoDayPlanTemplateReminder2.getMessage();
                    MyPlanTemplateConfiguration myPlanTemplateConfiguration4 = templateDetailActivity.getAcpUtils().getMyPlanTemplateConfiguration();
                    if (myPlanTemplateConfiguration4 != null && (copiedTwoDayPlanTemplateReminder = myPlanTemplateConfiguration4.getCopiedTwoDayPlanTemplateReminder()) != null) {
                        confirm = copiedTwoDayPlanTemplateReminder.getConfirm();
                    }
                    showCopyTemplateDialog.setValue(new DialogCopyCase(title, message, confirm, null, 8, null));
                } else {
                    templateDetailActivity.getSharedViewModel().getShowCopyTemplateToast().setValue("0");
                }
                templateDetailActivity.navigatorToMyPlanPage();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$8(TemplateDetailActivity templateDetailActivity, MyPlanUpcomingResponse myPlanUpcomingResponse) {
        if (myPlanUpcomingResponse == null || myPlanUpcomingResponse.getData() == null || myPlanUpcomingResponse.getData().getPlan() == null) {
            templateDetailActivity.navigatorToCalendarPage();
        } else {
            templateDetailActivity.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
            templateDetailActivity.navigatorToMyPlanPage();
        }
        return Unit.INSTANCE;
    }

    private final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog2 = mulanLoadingDialog3;
        }
        mulanLoadingDialog2.show();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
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

    public final MyPlanRevampViewModel getMyPlanRevampViewModel() {
        MyPlanRevampViewModel myPlanRevampViewModel = this.myPlanRevampViewModel;
        if (myPlanRevampViewModel != null) {
            return myPlanRevampViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampViewModel");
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

    public final MyPlanSharedViewModel getSharedViewModel() {
        MyPlanSharedViewModel myPlanSharedViewModel = this.sharedViewModel;
        if (myPlanSharedViewModel != null) {
            return myPlanSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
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

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Integer num = BaseActivity.REQUEST_SIGNIN;
        if (num != null && requestCode == num.intValue() && resultCode == -1 && isUserLoggedIn()) {
            getMyPlanRevampViewModel().getUpcomingPlan();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(TemplateDetailActivity.class, this, savedInstanceState, 37);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setMyPlanRevampViewModel(MyPlanRevampViewModel myPlanRevampViewModel) {
        Intrinsics.checkNotNullParameter(myPlanRevampViewModel, "<set-?>");
        this.myPlanRevampViewModel = myPlanRevampViewModel;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.sharedViewModel = myPlanSharedViewModel;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
