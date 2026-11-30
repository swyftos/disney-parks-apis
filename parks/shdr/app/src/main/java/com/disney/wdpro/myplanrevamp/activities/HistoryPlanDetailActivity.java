package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.adapters.HistoryPlanDetailGroupAdapter;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.HistoryPlanDetailLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.HistoryPlanDetailDataResponse;
import com.disney.wdpro.myplanrevamp.model.ItemData;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.HistoryPlanDetailViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.ShareCategoriesCode;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.AllPlanPage;
import com.disney.wdpro.support.acp.model.DeleteIcon;
import com.disney.wdpro.support.acp.model.DeletePopup;
import com.disney.wdpro.support.acp.model.MyPlanShareConfig;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.fort.andjni.JniLib0;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 c2\u00020\u0001:\u0001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OH\u0014J\b\u0010P\u001a\u00020MH\u0014J\b\u0010Q\u001a\u00020MH\u0002J\b\u0010R\u001a\u00020MH\u0002J\b\u0010S\u001a\u00020MH\u0002J\b\u0010T\u001a\u00020MH\u0002J\b\u0010U\u001a\u00020MH\u0002J\b\u0010V\u001a\u00020MH\u0002J\b\u0010W\u001a\u00020MH\u0002J\u0018\u0010X\u001a\u00020M2\u0006\u0010Y\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\rH\u0002J\u0018\u0010[\u001a\u00020M2\u0006\u0010\\\u001a\u00020A2\u0006\u0010]\u001a\u00020\rH\u0002J\u0010\u0010^\u001a\u00020M2\u0006\u0010E\u001a\u00020FH\u0002J\b\u0010_\u001a\u00020MH\u0002J\b\u0010`\u001a\u00020MH\u0002J\b\u0010a\u001a\u00020MH\u0002J\b\u0010b\u001a\u00020MH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010:\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006d"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/HistoryPlanDetailActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/HistoryPlanDetailLayoutBinding;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/HistoryPlanDetailViewModel;", "adapter", "Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter;", "zeroAlpha", "", "titleBarBackgroundStartAlpha", "titleBarBackgroundAlpha", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "shareEnvironment", "Lcom/disney/wdpro/share_lib/ShareEnvironment;", "getShareEnvironment", "()Lcom/disney/wdpro/share_lib/ShareEnvironment;", "setShareEnvironment", "(Lcom/disney/wdpro/share_lib/ShareEnvironment;)V", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "getHttpApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "setHttpApiClient", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "planId", "", "lastUserSWID", "isClickShareGoToLoginPage", "", "historyPlanDetail", "Lcom/disney/wdpro/myplanrevamp/model/HistoryPlanDetailDataResponse;", "isTokenExpired", "()Z", "currentUserSWID", "getCurrentUserSWID", "()Ljava/lang/String;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "observeLiveData", "initViewModel", "initView", "initShareButton", "handleShareClickEvent", "navigateToLoginPage", "showShareMenuPopWindow", "headerTitleBarAlpha", "scrollY", "viewTop", "handleDeleteIcon", "iconUrl", "defaultIcon", "handleDetailBindingView", "initLoadingDialog", "showDialog", "dismissDialog", "navigatorToMyPlanPage", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HistoryPlanDetailActivity extends BaseActivity {
    public static final int CODE_DELETE_HISTORY_PLAN_SUCCESS = 10;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PLAN_ID = "plan_id";

    @Inject
    public ACPUtils acpUtils;
    private HistoryPlanDetailGroupAdapter adapter;

    @Inject
    public AuthenticationManager authenticationManager;
    private HistoryPlanDetailLayoutBinding bindingView;
    private MulanLoadingDialog dialog;
    private HistoryPlanDetailDataResponse historyPlanDetail;

    @Inject
    public OAuthApiClient httpApiClient;
    private boolean isClickShareGoToLoginPage;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;

    @Inject
    public ShareEnvironment shareEnvironment;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private HistoryPlanDetailViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private final int zeroAlpha;
    private final int titleBarBackgroundStartAlpha = 82;
    private final int titleBarBackgroundAlpha = 255;
    private String planId = "";
    private String lastUserSWID = "";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/HistoryPlanDetailActivity$Companion;", "", "<init>", "()V", "PLAN_ID", "", "CODE_DELETE_HISTORY_PLAN_SUCCESS", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "planId", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Intent createIntent(Context context, String planId) {
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planId, "planId");
            intent = new Intent(context, (Class<?>) HistoryPlanDetailActivity.class);
            intent.putExtra("plan_id", planId);
            return intent;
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

    private final String getCurrentUserSWID() {
        String userSwid = getAuthenticationManager().getUserSwid();
        Intrinsics.checkNotNullExpressionValue(userSwid, "getUserSwid(...)");
        return userSwid;
    }

    private final void handleDeleteIcon(String iconUrl, int defaultIcon) {
        RequestBuilder requestBuilderPlaceholder = Glide.with(this).load(iconUrl).error(defaultIcon).placeholder(defaultIcon);
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = this.bindingView;
        if (historyPlanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding = null;
        }
        requestBuilderPlaceholder.into(historyPlanDetailLayoutBinding.titleBar.getRightIv());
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
    private final void handleDetailBindingView(HistoryPlanDetailDataResponse historyPlanDetail) {
        String str;
        List<ItemData> premierItems;
        List<ItemData> planItems;
        this.historyPlanDetail = historyPlanDetail;
        if (!TextUtils.isEmpty(historyPlanDetail.getBackgroundImage())) {
            Glide.with(this).asBitmap().load(historyPlanDetail.getBackgroundImage()).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity.handleDetailBindingView.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Drawable errorDrawable) {
                }

                public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    Resources resources = HistoryPlanDetailActivity.this.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
                    HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = HistoryPlanDetailActivity.this.bindingView;
                    if (historyPlanDetailLayoutBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                        historyPlanDetailLayoutBinding = null;
                    }
                    historyPlanDetailLayoutBinding.getRoot().setBackground(bitmapDrawable);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }
            });
        }
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = this.bindingView;
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding2 = null;
        HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter = null;
        if (historyPlanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding = null;
        }
        historyPlanDetailLayoutBinding.planDateTv.setText(historyPlanDetail.getPlanDateText());
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding3 = this.bindingView;
        if (historyPlanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding3 = null;
        }
        MaterialTextView materialTextView = historyPlanDetailLayoutBinding3.planDescTv;
        if (TextUtils.isEmpty(historyPlanDetail.getItemQuantityDescription())) {
            str = "";
        } else {
            str = historyPlanDetail.getItemQuantityDescription() + " | ";
        }
        materialTextView.setText(str + historyPlanDetail.getPlanName());
        List<ItemData> earlyEnterItems = historyPlanDetail.getEarlyEnterItems();
        if ((earlyEnterItems == null || earlyEnterItems.isEmpty()) && (((premierItems = historyPlanDetail.getPremierItems()) == null || premierItems.isEmpty()) && ((planItems = historyPlanDetail.getPlanItems()) == null || planItems.isEmpty()))) {
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding4 = this.bindingView;
            if (historyPlanDetailLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding4 = null;
            }
            historyPlanDetailLayoutBinding4.noItemLl.setVisibility(0);
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding5 = this.bindingView;
            if (historyPlanDetailLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding5 = null;
            }
            historyPlanDetailLayoutBinding5.listRv.setVisibility(8);
            if (!TextUtils.isEmpty(historyPlanDetail.getEmptyPageDefaultImage())) {
                RequestBuilder<Drawable> requestBuilderLoad = Glide.with(this).load(historyPlanDetail.getEmptyPageDefaultImage());
                HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding6 = this.bindingView;
                if (historyPlanDetailLayoutBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    historyPlanDetailLayoutBinding6 = null;
                }
                requestBuilderLoad.into(historyPlanDetailLayoutBinding6.emptyDefaultIv);
            }
            if (TextUtils.isEmpty(historyPlanDetail.getEmptyPageDefaultText())) {
                return;
            }
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding7 = this.bindingView;
            if (historyPlanDetailLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                historyPlanDetailLayoutBinding2 = historyPlanDetailLayoutBinding7;
            }
            historyPlanDetailLayoutBinding2.emptyDefaultTv.setText(historyPlanDetail.getEmptyPageDefaultText());
            return;
        }
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding8 = this.bindingView;
        if (historyPlanDetailLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding8 = null;
        }
        historyPlanDetailLayoutBinding8.noItemLl.setVisibility(8);
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding9 = this.bindingView;
        if (historyPlanDetailLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding9 = null;
        }
        historyPlanDetailLayoutBinding9.listRv.setVisibility(0);
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding10 = this.bindingView;
        if (historyPlanDetailLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding10 = null;
        }
        historyPlanDetailLayoutBinding10.listRv.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.adapter = new HistoryPlanDetailGroupAdapter(this, historyPlanDetail, getAcpUtils());
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding11 = this.bindingView;
        if (historyPlanDetailLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding11 = null;
        }
        RecyclerView recyclerView = historyPlanDetailLayoutBinding11.listRv;
        HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter2 = this.adapter;
        if (historyPlanDetailGroupAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            historyPlanDetailGroupAdapter = historyPlanDetailGroupAdapter2;
        }
        recyclerView.setAdapter(historyPlanDetailGroupAdapter);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005b A[EDGE_INSN: B:31:0x005b->B:32:0x005c BREAK  A[LOOP:0: B:26:0x0047->B:105:?]] */
    /* JADX WARN: Code duplicated, block: B:47:0x008e A[EDGE_INSN: B:47:0x008e->B:48:0x008f BREAK  A[LOOP:1: B:42:0x007a->B:108:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void handleShareClickEvent() {
        String noSharableItemsInHistoryToast;
        boolean z;
        boolean z2;
        String dialogBeforeShareTitle;
        String dialogBeforeShareContent;
        String dialogBeforeShareConfirmTitle;
        String dialogBeforeShareCancelTitle;
        List<ItemData> earlyEnterItems;
        List<ItemData> premierItems;
        List<ItemData> planItems;
        boolean z3 = true;
        if (!isUserLoggedIn() || isTokenExpired()) {
            this.isClickShareGoToLoginPage = true;
            navigateToLoginPage();
            return;
        }
        HistoryPlanDetailDataResponse historyPlanDetailDataResponse = this.historyPlanDetail;
        List<ItemData> planItems2 = historyPlanDetailDataResponse != null ? historyPlanDetailDataResponse.getPlanItems() : null;
        String str = "";
        if (planItems2 == null || planItems2.isEmpty()) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            MyPlanShareConfig myPlanShareConfig = getAcpUtils().getMyPlanShareConfig();
            viewUtils.showToast(this, new ToastCopyCase((myPlanShareConfig == null || (noSharableItemsInHistoryToast = myPlanShareConfig.getNoSharableItemsInHistoryToast()) == null) ? "" : noSharableItemsInHistoryToast, MulanBanner.BannerType.ERROR, false, false, 12, null));
            return;
        }
        HistoryPlanDetailDataResponse historyPlanDetailDataResponse2 = this.historyPlanDetail;
        boolean z4 = false;
        if (historyPlanDetailDataResponse2 != null && (planItems = historyPlanDetailDataResponse2.getPlanItems()) != null) {
            List<ItemData> list = planItems;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (((ItemData) it.next()).isPurchaseItem()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        HistoryPlanDetailDataResponse historyPlanDetailDataResponse3 = this.historyPlanDetail;
        if (historyPlanDetailDataResponse3 != null && (premierItems = historyPlanDetailDataResponse3.getPremierItems()) != null) {
            List<ItemData> list2 = premierItems;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    } else if (((ItemData) it2.next()).isPurchaseItem()) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
        } else {
            z2 = false;
            break;
        }
        HistoryPlanDetailDataResponse historyPlanDetailDataResponse4 = this.historyPlanDetail;
        if (historyPlanDetailDataResponse4 != null && (earlyEnterItems = historyPlanDetailDataResponse4.getEarlyEnterItems()) != null) {
            List<ItemData> list3 = earlyEnterItems;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it3 = list3.iterator();
                do {
                    if (!it3.hasNext()) {
                        z3 = false;
                        break;
                    }
                } while (!((ItemData) it3.next()).isPurchaseItem());
            } else {
                z3 = false;
                break;
            }
            z4 = z3;
        }
        if (!z && !z2 && !z4) {
            showShareMenuPopWindow();
            return;
        }
        MyPlanShareConfig myPlanShareConfig2 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig2 == null || (dialogBeforeShareTitle = myPlanShareConfig2.getDialogBeforeShareTitle()) == null) {
            dialogBeforeShareTitle = "";
        }
        MyPlanShareConfig myPlanShareConfig3 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig3 == null || (dialogBeforeShareContent = myPlanShareConfig3.getDialogBeforeShareContent()) == null) {
            dialogBeforeShareContent = "";
        }
        MyPlanShareConfig myPlanShareConfig4 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig4 == null || (dialogBeforeShareConfirmTitle = myPlanShareConfig4.getDialogBeforeShareConfirmTitle()) == null) {
            dialogBeforeShareConfirmTitle = "";
        }
        MyPlanShareConfig myPlanShareConfig5 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig5 != null && (dialogBeforeShareCancelTitle = myPlanShareConfig5.getDialogBeforeShareCancelTitle()) != null) {
            str = dialogBeforeShareCancelTitle;
        }
        ViewUtils.INSTANCE.showDialog(this, new DialogCopyCase(dialogBeforeShareTitle, dialogBeforeShareContent, dialogBeforeShareConfirmTitle, str), new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity.handleShareClickEvent.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                HistoryPlanDetailActivity.this.showShareMenuPopWindow();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void headerTitleBarAlpha(int scrollY, int viewTop) {
        DeleteIcon deleteIcon;
        String darkIconUrl;
        DeleteIcon deleteIcon2;
        String whiteIconUrl;
        String str = "";
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = null;
        if (scrollY <= this.zeroAlpha) {
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding2 = this.bindingView;
            if (historyPlanDetailLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding2 = null;
            }
            historyPlanDetailLayoutBinding2.titleBar.getTitleBarCl().getBackground().setAlpha(this.zeroAlpha);
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding3 = this.bindingView;
            if (historyPlanDetailLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding3 = null;
            }
            historyPlanDetailLayoutBinding3.titleBar.setBackgroundColor(0);
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding4 = this.bindingView;
            if (historyPlanDetailLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding4 = null;
            }
            historyPlanDetailLayoutBinding4.titleBar.getBackIv().setImageResource(R.drawable.back_icon_white);
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding5 = this.bindingView;
            if (historyPlanDetailLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding5 = null;
            }
            historyPlanDetailLayoutBinding5.titleBar.getSecondRightIv().setImageResource(com.disney.wdpro.support.R.drawable.btn_share);
            AllPlanPage allPlanPage = getAcpUtils().getAllPlanPage();
            if (allPlanPage != null && (deleteIcon2 = allPlanPage.getDeleteIcon()) != null && (whiteIconUrl = deleteIcon2.getWhiteIconUrl()) != null) {
                str = whiteIconUrl;
            }
            handleDeleteIcon(str, R.drawable.ic_all_plan_delete_white);
        } else if (1 > scrollY || scrollY > viewTop) {
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding6 = this.bindingView;
            if (historyPlanDetailLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding6 = null;
            }
            historyPlanDetailLayoutBinding6.titleBar.getTitleBarCl().setBackgroundColor(getColor(com.disney.wdpro.support.R.color.white));
        } else {
            int i = (int) ((scrollY / viewTop) * this.titleBarBackgroundAlpha);
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding7 = this.bindingView;
            if (historyPlanDetailLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding7 = null;
            }
            historyPlanDetailLayoutBinding7.titleBar.getTitleBarCl().setBackgroundColor(getColor(com.disney.wdpro.support.R.color.white));
            if (i > this.titleBarBackgroundStartAlpha) {
                HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding8 = this.bindingView;
                if (historyPlanDetailLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    historyPlanDetailLayoutBinding8 = null;
                }
                historyPlanDetailLayoutBinding8.titleBar.getTitleBarCl().getBackground().setAlpha(i);
            } else {
                HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding9 = this.bindingView;
                if (historyPlanDetailLayoutBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    historyPlanDetailLayoutBinding9 = null;
                }
                historyPlanDetailLayoutBinding9.titleBar.getTitleBarCl().getBackground().setAlpha(this.titleBarBackgroundStartAlpha);
            }
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding10 = this.bindingView;
            if (historyPlanDetailLayoutBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding10 = null;
            }
            historyPlanDetailLayoutBinding10.titleBar.getBackIv().setImageResource(R.drawable.back_icon_dark);
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding11 = this.bindingView;
            if (historyPlanDetailLayoutBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding11 = null;
            }
            historyPlanDetailLayoutBinding11.titleBar.getSecondRightIv().setImageResource(com.disney.wdpro.support.R.drawable.btn_share_dark);
            AllPlanPage allPlanPage2 = getAcpUtils().getAllPlanPage();
            if (allPlanPage2 != null && (deleteIcon = allPlanPage2.getDeleteIcon()) != null && (darkIconUrl = deleteIcon.getDarkIconUrl()) != null) {
                str = darkIconUrl;
            }
            handleDeleteIcon(str, R.drawable.ic_all_plan_delete_dark);
        }
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding12 = this.bindingView;
        if (historyPlanDetailLayoutBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            historyPlanDetailLayoutBinding = historyPlanDetailLayoutBinding12;
        }
        historyPlanDetailLayoutBinding.titleBar.setRightIconSize((int) getResources().getDimension(com.disney.wdpro.support.R.dimen.margin_xlarge), (int) getResources().getDimension(com.disney.wdpro.support.R.dimen.margin_xlarge));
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
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda10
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void initShareButton() {
        boolean zIsCategoryShareEnabled = ShareUIUtils.isCategoryShareEnabled(this, ShareCategoriesCode.MyPlanList.getCode());
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = this.bindingView;
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding2 = null;
        if (historyPlanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding = null;
        }
        historyPlanDetailLayoutBinding.titleBar.getSecondRightIv().setVisibility(zIsCategoryShareEnabled ? 0 : 8);
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding3 = this.bindingView;
        if (historyPlanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            historyPlanDetailLayoutBinding2 = historyPlanDetailLayoutBinding3;
        }
        historyPlanDetailLayoutBinding2.titleBar.getSecondRightIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistoryPlanDetailActivity.initShareButton$lambda$7(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initShareButton$lambda$7(HistoryPlanDetailActivity historyPlanDetailActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        historyPlanDetailActivity.handleShareClickEvent();
        historyPlanDetailActivity.getMyPlanTrackingHelper().trackingCTAClickEvent("share", MyPlanTrackingConstants.PAGE_NAME_PLAN_DETAIL);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initView() {
        initShareButton();
        headerTitleBarAlpha(0, 0);
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = this.bindingView;
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding2 = null;
        if (historyPlanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding = null;
        }
        historyPlanDetailLayoutBinding.titleBar.getBackIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistoryPlanDetailActivity.initView$lambda$3(this.f$0, view);
            }
        });
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding3 = this.bindingView;
        if (historyPlanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding3 = null;
        }
        historyPlanDetailLayoutBinding3.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda4
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                HistoryPlanDetailActivity.initView$lambda$4(this.f$0, nestedScrollView, i, i2, i3, i4);
            }
        });
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding4 = this.bindingView;
        if (historyPlanDetailLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding4 = null;
        }
        historyPlanDetailLayoutBinding4.titleBar.getRightIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistoryPlanDetailActivity.initView$lambda$5(this.f$0, view);
            }
        });
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding5 = this.bindingView;
        if (historyPlanDetailLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            historyPlanDetailLayoutBinding2 = historyPlanDetailLayoutBinding5;
        }
        historyPlanDetailLayoutBinding2.loadFailedLayout.setRetryClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return HistoryPlanDetailActivity.initView$lambda$6(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$3(HistoryPlanDetailActivity historyPlanDetailActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        historyPlanDetailActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$4(HistoryPlanDetailActivity historyPlanDetailActivity, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        historyPlanDetailActivity.headerTitleBarAlpha(i2, (int) ViewUtils.INSTANCE.dpToPx(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, historyPlanDetailActivity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$5(final HistoryPlanDetailActivity historyPlanDetailActivity, View view) {
        String strReplace$default;
        String content;
        String confirmBtn;
        DeletePopup deletePopup;
        String cancelBtn;
        DeletePopup deletePopup2;
        DeletePopup deletePopup3;
        DeletePopup deletePopup4;
        String title;
        NBSActionInstrumentation.onClickEventEnter(view);
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        if (viewUtils.isNotConnectNetwork(historyPlanDetailActivity)) {
            ViewUtils.showNotNetworkToast$default(viewUtils, historyPlanDetailActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 4, null);
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        AllPlanPage allPlanPage = historyPlanDetailActivity.getAcpUtils().getAllPlanPage();
        String str = "";
        if (allPlanPage == null || (deletePopup4 = allPlanPage.getDeletePopup()) == null || (title = deletePopup4.getTitle()) == null) {
            strReplace$default = "";
        } else {
            HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = historyPlanDetailActivity.bindingView;
            if (historyPlanDetailLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                historyPlanDetailLayoutBinding = null;
            }
            strReplace$default = StringsKt.replace$default(title, "%@", historyPlanDetailLayoutBinding.planDateTv.getText().toString(), false, 4, (Object) null);
            if (strReplace$default == null) {
                strReplace$default = "";
            }
        }
        AllPlanPage allPlanPage2 = historyPlanDetailActivity.getAcpUtils().getAllPlanPage();
        if (allPlanPage2 == null || (deletePopup3 = allPlanPage2.getDeletePopup()) == null || (content = deletePopup3.getContent()) == null) {
            content = "";
        }
        AllPlanPage allPlanPage3 = historyPlanDetailActivity.getAcpUtils().getAllPlanPage();
        if (allPlanPage3 == null || (deletePopup2 = allPlanPage3.getDeletePopup()) == null || (confirmBtn = deletePopup2.getConfirmBtn()) == null) {
            confirmBtn = "";
        }
        AllPlanPage allPlanPage4 = historyPlanDetailActivity.getAcpUtils().getAllPlanPage();
        if (allPlanPage4 != null && (deletePopup = allPlanPage4.getDeletePopup()) != null && (cancelBtn = deletePopup.getCancelBtn()) != null) {
            str = cancelBtn;
        }
        viewUtils.showDialog(historyPlanDetailActivity, new DialogCopyCase(strReplace$default, content, confirmBtn, str), new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$initView$3$1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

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
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                String planId;
                ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                if (viewUtils2.isNotConnectNetwork(this.this$0)) {
                    ViewUtils.showNotNetworkToast$default(viewUtils2, this.this$0, MulanBanner.BannerType.ERROR, false, 0.0f, 4, null);
                    return;
                }
                this.this$0.showDialog();
                HistoryPlanDetailViewModel historyPlanDetailViewModel = this.this$0.viewModel;
                if (historyPlanDetailViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    historyPlanDetailViewModel = null;
                }
                HistoryPlanDetailDataResponse historyPlanDetailDataResponse = this.this$0.historyPlanDetail;
                if (historyPlanDetailDataResponse == null || (planId = historyPlanDetailDataResponse.getPlanId()) == null) {
                    planId = "";
                }
                historyPlanDetailViewModel.deleteHistoryPlan(planId);
            }
        });
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6(HistoryPlanDetailActivity historyPlanDetailActivity) {
        HistoryPlanDetailViewModel historyPlanDetailViewModel = historyPlanDetailActivity.viewModel;
        if (historyPlanDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyPlanDetailViewModel = null;
        }
        historyPlanDetailViewModel.getHistoryPlanDetail(historyPlanDetailActivity.planId);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViewModel() {
        this.planId = getIntent().getStringExtra("plan_id");
        this.viewModel = (HistoryPlanDetailViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(HistoryPlanDetailViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        HistoryPlanDetailViewModel historyPlanDetailViewModel = this.viewModel;
        if (historyPlanDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyPlanDetailViewModel = null;
        }
        lifecycle.addObserver(historyPlanDetailViewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isTokenExpired() {
        return HybridLoginManager.INSTANCE.getInstance().isNativeTokenExpire(this, getAuthenticationManager());
    }

    private final void navigateToLoginPage() {
        navigate(null, getMyPlanRevampNavigationEntriesProvider().getHybridLoginNavigationEntry(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigatorToMyPlanPage() {
        try {
            navigate(null, getMyPlanRevampNavigationEntriesProvider().getDeepLinkNavigationEntry(MyPlanConstants.MYPLAN_PAGE_DEEPLINK));
            finish();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void observeLiveData() {
        HistoryPlanDetailViewModel historyPlanDetailViewModel = this.viewModel;
        HistoryPlanDetailViewModel historyPlanDetailViewModel2 = null;
        if (historyPlanDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyPlanDetailViewModel = null;
        }
        historyPlanDetailViewModel.getHistoryPlanDetailData().observe(this, new HistoryPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryPlanDetailActivity.observeLiveData$lambda$0(this.f$0, (HistoryPlanDetailDataResponse) obj);
            }
        }));
        HistoryPlanDetailViewModel historyPlanDetailViewModel3 = this.viewModel;
        if (historyPlanDetailViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyPlanDetailViewModel3 = null;
        }
        historyPlanDetailViewModel3.getDeleteHistoryPlanStatus().observe(this, new HistoryPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryPlanDetailActivity.observeLiveData$lambda$1(this.f$0, (Pair) obj);
            }
        }));
        HistoryPlanDetailViewModel historyPlanDetailViewModel4 = this.viewModel;
        if (historyPlanDetailViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            historyPlanDetailViewModel2 = historyPlanDetailViewModel4;
        }
        historyPlanDetailViewModel2.getShowLoadFailedView().observe(this, new HistoryPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryPlanDetailActivity.observeLiveData$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(HistoryPlanDetailActivity historyPlanDetailActivity, HistoryPlanDetailDataResponse historyPlanDetailDataResponse) {
        historyPlanDetailActivity.dismissDialog();
        Intrinsics.checkNotNull(historyPlanDetailDataResponse);
        historyPlanDetailActivity.handleDetailBindingView(historyPlanDetailDataResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observeLiveData$lambda$1(HistoryPlanDetailActivity historyPlanDetailActivity, Pair pair) {
        String deleteFailedToast;
        DeletePopup deletePopup;
        historyPlanDetailActivity.dismissDialog();
        if (((Boolean) pair.getFirst()).booleanValue()) {
            historyPlanDetailActivity.getSharedViewModel().getDeleteHistoryPlanSuccessShowToast().setValue(pair.getSecond());
            historyPlanDetailActivity.setResult(10);
            historyPlanDetailActivity.finish();
        } else {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            AllPlanPage allPlanPage = historyPlanDetailActivity.getAcpUtils().getAllPlanPage();
            if (allPlanPage == null || (deletePopup = allPlanPage.getDeletePopup()) == null || (deleteFailedToast = deletePopup.getDeleteFailedToast()) == null) {
                deleteFailedToast = "";
            }
            viewUtils.showToast(historyPlanDetailActivity, new ToastCopyCase(deleteFailedToast, MulanBanner.BannerType.ERROR, false, false, 12, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(HistoryPlanDetailActivity historyPlanDetailActivity, Boolean bool) {
        historyPlanDetailActivity.dismissDialog();
        HistoryPlanDetailLayoutBinding historyPlanDetailLayoutBinding = historyPlanDetailActivity.bindingView;
        if (historyPlanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            historyPlanDetailLayoutBinding = null;
        }
        historyPlanDetailLayoutBinding.loadFailedLayout.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDialog() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void showShareMenuPopWindow() {
        ViewUtils.INSTANCE.showShareMenuPopWindow(this, getAcpUtils(), getShareEnvironment(), getHttpApiClient(), this.planId, MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_PLAN_DETAIL), new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryPlanDetailActivity.showShareMenuPopWindow$lambda$11(this.f$0, (Pair) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryPlanDetailActivity.showShareMenuPopWindow$lambda$12(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showShareMenuPopWindow$lambda$11(HistoryPlanDetailActivity historyPlanDetailActivity, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        ViewUtils.showToast$default(ViewUtils.INSTANCE, historyPlanDetailActivity, (String) pair.getFirst(), (MulanBanner.BannerType) pair.getSecond(), false, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showShareMenuPopWindow$lambda$12(HistoryPlanDetailActivity historyPlanDetailActivity, String linkUrl) {
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        historyPlanDetailActivity.navigate(null, historyPlanDetailActivity.getMyPlanRevampNavigationEntriesProvider().webNavigationEntry(linkUrl));
        return Unit.INSTANCE;
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final OAuthApiClient getHttpApiClient() {
        OAuthApiClient oAuthApiClient = this.httpApiClient;
        if (oAuthApiClient != null) {
            return oAuthApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("httpApiClient");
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

    public final ShareEnvironment getShareEnvironment() {
        ShareEnvironment shareEnvironment = this.shareEnvironment;
        if (shareEnvironment != null) {
            return shareEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shareEnvironment");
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
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(HistoryPlanDetailActivity.class, this, savedInstanceState, 34);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        if (this.isClickShareGoToLoginPage) {
            this.isClickShareGoToLoginPage = false;
            if (Intrinsics.areEqual(this.lastUserSWID, getCurrentUserSWID())) {
                return;
            }
            navigatorToMyPlanPage();
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setHttpApiClient(OAuthApiClient oAuthApiClient) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "<set-?>");
        this.httpApiClient = oAuthApiClient;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setShareEnvironment(ShareEnvironment shareEnvironment) {
        Intrinsics.checkNotNullParameter(shareEnvironment, "<set-?>");
        this.shareEnvironment = shareEnvironment;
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
