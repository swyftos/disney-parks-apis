package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.adapters.AllPlanListGroupAdapter;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.AllPlanLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.AllPlanListDataResponse;
import com.disney.wdpro.myplanrevamp.model.GroupPlans;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.model.Plans;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.AllPlanViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.fort.andjni.JniLib0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 G2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0014J\b\u00103\u001a\u000200H\u0014J\"\u00104\u001a\u0002002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000109H\u0014J\b\u0010:\u001a\u000200H\u0002J\b\u0010;\u001a\u000200H\u0002J\b\u0010<\u001a\u000200H\u0002J\u0010\u0010=\u001a\u0002002\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010@\u001a\u0002002\u0006\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u000200H\u0002J\b\u0010D\u001a\u000200H\u0002J\b\u0010E\u001a\u000200H\u0002J\b\u0010F\u001a\u000200H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006H"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/AllPlanActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/AllPlanViewModel;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanLayoutBinding;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "adapter", "Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter;", "planId", "", "isTokenExpired", "", "()Z", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "observeLiveData", "initViewModel", "initView", "handleAllPlanListDataBindingView", "allPlanListData", "Lcom/disney/wdpro/myplanrevamp/model/AllPlanListDataResponse;", "clickListItem", "plan", "Lcom/disney/wdpro/myplanrevamp/model/Plans;", "navigateToHistoryPlanDetail", "initLoadingDialog", "showDialog", "dismissDialog", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AllPlanActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private AllPlanListGroupAdapter adapter;
    private AllPlanLayoutBinding bindingView;
    private MulanLoadingDialog dialog;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private String planId = "";

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private AllPlanViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/AllPlanActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) AllPlanActivity.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void clickListItem(Plans plan) {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        if (viewUtils.isNotConnectNetwork(this)) {
            ViewUtils.showNotNetworkToast$default(viewUtils, this, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
            return;
        }
        if (Intrinsics.areEqual(plan.getSource(), MyPlanConstants.UPCOMING_SOURCE)) {
            getSharedViewModel().getNewPlanData().setValue(new NewPlanData(plan.getPlanId(), "", ""));
            finish();
        } else if (Intrinsics.areEqual(plan.getSource(), MyPlanConstants.HISTORY_SOURCE)) {
            String planId = plan.getPlanId();
            this.planId = planId != null ? planId : "";
            if (!isUserLoggedIn() || isTokenExpired()) {
                this.navigator.navigateTo((NavigationEntry) getMyPlanRevampNavigationEntriesProvider().getHybridLoginNavigationEntry(null));
            } else {
                navigateToHistoryPlanDetail();
            }
        }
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
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void handleAllPlanListDataBindingView(AllPlanListDataResponse allPlanListData) {
        AllPlanLayoutBinding allPlanLayoutBinding = this.bindingView;
        AllPlanLayoutBinding allPlanLayoutBinding2 = null;
        AllPlanListGroupAdapter allPlanListGroupAdapter = null;
        if (allPlanLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding = null;
        }
        allPlanLayoutBinding.titleBar.getTitleTv().setText(allPlanListData.getTitle());
        List<GroupPlans> groupPlans = allPlanListData.getGroupPlans();
        if (groupPlans != null && !groupPlans.isEmpty()) {
            AllPlanLayoutBinding allPlanLayoutBinding3 = this.bindingView;
            if (allPlanLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding3 = null;
            }
            allPlanLayoutBinding3.emptyLl.setVisibility(8);
            AllPlanLayoutBinding allPlanLayoutBinding4 = this.bindingView;
            if (allPlanLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding4 = null;
            }
            allPlanLayoutBinding4.hasListLl.setVisibility(0);
            AllPlanLayoutBinding allPlanLayoutBinding5 = this.bindingView;
            if (allPlanLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding5 = null;
            }
            allPlanLayoutBinding5.getRoot().setBackgroundResource(R.drawable.bg_no_plan);
            if (!TextUtils.isEmpty(allPlanListData.getBackgroundImage())) {
                Glide.with(this).asBitmap().load(allPlanListData.getBackgroundImage()).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity.handleAllPlanListDataBindingView.2
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(Drawable errorDrawable) {
                        AllPlanLayoutBinding allPlanLayoutBinding6 = AllPlanActivity.this.bindingView;
                        if (allPlanLayoutBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                            allPlanLayoutBinding6 = null;
                        }
                        allPlanLayoutBinding6.getRoot().setBackgroundResource(R.drawable.bg_no_plan);
                    }

                    public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(AllPlanActivity.this.getResources(), bitmap);
                        AllPlanLayoutBinding allPlanLayoutBinding6 = AllPlanActivity.this.bindingView;
                        if (allPlanLayoutBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                            allPlanLayoutBinding6 = null;
                        }
                        allPlanLayoutBinding6.getRoot().setBackground(bitmapDrawable);
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                    }
                });
            }
            AllPlanLayoutBinding allPlanLayoutBinding6 = this.bindingView;
            if (allPlanLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding6 = null;
            }
            allPlanLayoutBinding6.titleBar.getTitleTv().setTextColor(getColor(com.disney.wdpro.support.R.color.white));
            AllPlanLayoutBinding allPlanLayoutBinding7 = this.bindingView;
            if (allPlanLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding7 = null;
            }
            allPlanLayoutBinding7.titleBar.getBackIv().setImageResource(R.drawable.back_icon_white);
            AllPlanLayoutBinding allPlanLayoutBinding8 = this.bindingView;
            if (allPlanLayoutBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding8 = null;
            }
            allPlanLayoutBinding8.allPlanListRv.setLayoutManager(new LinearLayoutManager(this, 1, false));
            List<GroupPlans> groupPlans2 = allPlanListData.getGroupPlans();
            if (groupPlans2 == null) {
                groupPlans2 = CollectionsKt.emptyList();
            }
            List<GroupPlans> list = groupPlans2;
            String leftDecoration = allPlanListData.getLeftDecoration();
            String str = leftDecoration == null ? "" : leftDecoration;
            String rightDecoration = allPlanListData.getRightDecoration();
            String str2 = rightDecoration == null ? "" : rightDecoration;
            String linkIcon = allPlanListData.getLinkIcon();
            String str3 = linkIcon == null ? "" : linkIcon;
            String disclaimerFirstLine = allPlanListData.getDisclaimerFirstLine();
            String str4 = disclaimerFirstLine == null ? "" : disclaimerFirstLine;
            String disclaimerSecondLine = allPlanListData.getDisclaimerSecondLine();
            AllPlanListGroupAdapter allPlanListGroupAdapter2 = new AllPlanListGroupAdapter(list, str, str2, str3, str4, disclaimerSecondLine == null ? "" : disclaimerSecondLine);
            this.adapter = allPlanListGroupAdapter2;
            allPlanListGroupAdapter2.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AllPlanActivity.handleAllPlanListDataBindingView$lambda$6(this.f$0, (Plans) obj);
                }
            });
            AllPlanLayoutBinding allPlanLayoutBinding9 = this.bindingView;
            if (allPlanLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding9 = null;
            }
            RecyclerView recyclerView = allPlanLayoutBinding9.allPlanListRv;
            AllPlanListGroupAdapter allPlanListGroupAdapter3 = this.adapter;
            if (allPlanListGroupAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                allPlanListGroupAdapter = allPlanListGroupAdapter3;
            }
            recyclerView.setAdapter(allPlanListGroupAdapter);
            return;
        }
        AllPlanLayoutBinding allPlanLayoutBinding10 = this.bindingView;
        if (allPlanLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding10 = null;
        }
        allPlanLayoutBinding10.emptyLl.setVisibility(0);
        AllPlanLayoutBinding allPlanLayoutBinding11 = this.bindingView;
        if (allPlanLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding11 = null;
        }
        allPlanLayoutBinding11.hasListLl.setVisibility(8);
        AllPlanLayoutBinding allPlanLayoutBinding12 = this.bindingView;
        if (allPlanLayoutBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding12 = null;
        }
        allPlanLayoutBinding12.getRoot().setBackgroundColor(getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_two));
        AllPlanLayoutBinding allPlanLayoutBinding13 = this.bindingView;
        if (allPlanLayoutBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding13 = null;
        }
        allPlanLayoutBinding13.titleBar.getTitleTv().setTextColor(getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray));
        AllPlanLayoutBinding allPlanLayoutBinding14 = this.bindingView;
        if (allPlanLayoutBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding14 = null;
        }
        allPlanLayoutBinding14.titleBar.getBackIv().setImageResource(R.drawable.back_icon_dark);
        if (!TextUtils.isEmpty(allPlanListData.getEmptyPageDefaultImage())) {
            RequestBuilder<Drawable> requestBuilderLoad = Glide.with(this).load(allPlanListData.getEmptyPageDefaultImage());
            AllPlanLayoutBinding allPlanLayoutBinding15 = this.bindingView;
            if (allPlanLayoutBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                allPlanLayoutBinding15 = null;
            }
            requestBuilderLoad.into(allPlanLayoutBinding15.emptyIv);
        }
        AllPlanLayoutBinding allPlanLayoutBinding16 = this.bindingView;
        if (allPlanLayoutBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding16 = null;
        }
        MaterialTextView materialTextView = allPlanLayoutBinding16.emptyFirstTipTv;
        String disclaimerFirstLine2 = allPlanListData.getDisclaimerFirstLine();
        if (disclaimerFirstLine2 == null) {
            disclaimerFirstLine2 = "";
        }
        materialTextView.setText(disclaimerFirstLine2);
        AllPlanLayoutBinding allPlanLayoutBinding17 = this.bindingView;
        if (allPlanLayoutBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding17 = null;
        }
        MaterialTextView materialTextView2 = allPlanLayoutBinding17.emptySecondTipTv;
        String disclaimerSecondLine2 = allPlanListData.getDisclaimerSecondLine();
        if (disclaimerSecondLine2 == null) {
            disclaimerSecondLine2 = "";
        }
        materialTextView2.setText(disclaimerSecondLine2);
        AllPlanLayoutBinding allPlanLayoutBinding18 = this.bindingView;
        if (allPlanLayoutBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding18 = null;
        }
        MaterialButton materialButton = allPlanLayoutBinding18.createNewPlanBtn;
        String createNewPlan = getAcpUtils().getAllPlanPage().getCreateNewPlan();
        materialButton.setText(createNewPlan != null ? createNewPlan : "");
        AllPlanLayoutBinding allPlanLayoutBinding19 = this.bindingView;
        if (allPlanLayoutBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            allPlanLayoutBinding2 = allPlanLayoutBinding19;
        }
        allPlanLayoutBinding2.createNewPlanBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllPlanActivity.handleAllPlanListDataBindingView$lambda$5(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void handleAllPlanListDataBindingView$lambda$5(AllPlanActivity allPlanActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            allPlanActivity.navigate(null, allPlanActivity.getMyPlanRevampNavigationEntriesProvider().getDeepLinkNavigationEntry(MyPlanConstants.MYPLAN_PAGE_DEEPLINK));
            allPlanActivity.finish();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleAllPlanListDataBindingView$lambda$6(AllPlanActivity allPlanActivity, Plans plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        allPlanActivity.clickListItem(plan);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(this, com.disney.wdpro.support.R.style.MulanLoadingDialog);
        this.dialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.dialog;
        MulanLoadingDialog mulanLoadingDialog3 = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda2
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
        AllPlanLayoutBinding allPlanLayoutBinding = this.bindingView;
        AllPlanLayoutBinding allPlanLayoutBinding2 = null;
        if (allPlanLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding = null;
        }
        allPlanLayoutBinding.titleBar.getBackIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllPlanActivity.initView$lambda$3(this.f$0, view);
            }
        });
        AllPlanLayoutBinding allPlanLayoutBinding3 = this.bindingView;
        if (allPlanLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            allPlanLayoutBinding2 = allPlanLayoutBinding3;
        }
        allPlanLayoutBinding2.loadFailedLayout.setRetryClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return AllPlanActivity.initView$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$3(AllPlanActivity allPlanActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        allPlanActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4(AllPlanActivity allPlanActivity) {
        AllPlanViewModel allPlanViewModel = allPlanActivity.viewModel;
        if (allPlanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            allPlanViewModel = null;
        }
        allPlanViewModel.getAllPlanList();
        return Unit.INSTANCE;
    }

    private final void initViewModel() {
        this.viewModel = (AllPlanViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(AllPlanViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        AllPlanViewModel allPlanViewModel = this.viewModel;
        if (allPlanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            allPlanViewModel = null;
        }
        lifecycle.addObserver(allPlanViewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isTokenExpired() {
        HybridLoginManager companion = HybridLoginManager.INSTANCE.getInstance();
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        return companion.isNativeTokenExpire(this, authenticationManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToHistoryPlanDetail() {
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(HistoryPlanDetailActivity.INSTANCE.createIntent(this, this.planId)).withAnimations(new SlidingFromRightAnimation())).withRequestCode(10).clearTop().build());
    }

    private final void observeLiveData() {
        AllPlanViewModel allPlanViewModel = this.viewModel;
        AllPlanViewModel allPlanViewModel2 = null;
        if (allPlanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            allPlanViewModel = null;
        }
        allPlanViewModel.getAllPlanListData().observe(this, new AllPlanActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllPlanActivity.observeLiveData$lambda$0(this.f$0, (AllPlanListDataResponse) obj);
            }
        }));
        getSharedViewModel().getDeleteHistoryPlanSuccessShowToast().observe(this, new AllPlanActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllPlanActivity.observeLiveData$lambda$1(this.f$0, (ToastCopyCase) obj);
            }
        }));
        AllPlanViewModel allPlanViewModel3 = this.viewModel;
        if (allPlanViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            allPlanViewModel2 = allPlanViewModel3;
        }
        allPlanViewModel2.getShowLoadFailedView().observe(this, new AllPlanActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.AllPlanActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllPlanActivity.observeLiveData$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(AllPlanActivity allPlanActivity, AllPlanListDataResponse allPlanListDataResponse) {
        allPlanActivity.dismissDialog();
        Intrinsics.checkNotNull(allPlanListDataResponse);
        allPlanActivity.handleAllPlanListDataBindingView(allPlanListDataResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(AllPlanActivity allPlanActivity, ToastCopyCase toastCopyCase) {
        if (toastCopyCase != null) {
            ViewUtils.INSTANCE.showToast(allPlanActivity, toastCopyCase);
            allPlanActivity.getSharedViewModel().getDeleteHistoryPlanSuccessShowToast().setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(AllPlanActivity allPlanActivity, Boolean bool) {
        allPlanActivity.dismissDialog();
        AllPlanLayoutBinding allPlanLayoutBinding = allPlanActivity.bindingView;
        if (allPlanLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            allPlanLayoutBinding = null;
        }
        allPlanLayoutBinding.loadFailedLayout.setVisibility(bool.booleanValue() ? 0 : 8);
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
        if (num != null && requestCode == num.intValue()) {
            if (resultCode == -1 && isUserLoggedIn()) {
                navigateToHistoryPlanDetail();
            }
        } else if (resultCode == 10) {
            showDialog();
            AllPlanViewModel allPlanViewModel = this.viewModel;
            if (allPlanViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                allPlanViewModel = null;
            }
            allPlanViewModel.getAllPlanList();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(AllPlanActivity.class, this, savedInstanceState, 32);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        getMyPlanTrackingHelper().trackingPageViewEvent("page_view", MyPlanTrackingConstants.VALUE_ALL_PLAN_LIST);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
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
