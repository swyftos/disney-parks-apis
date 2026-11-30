package com.disney.wdpro.glimmer.ui.binding;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.glimmer.R$string;
import com.disney.wdpro.glimmer.databinding.ActivityGlimmerBindingTicketsBinding;
import com.disney.wdpro.glimmer.di.GlimmerNavigationEntriesProvider;
import com.disney.wdpro.glimmer.di.GlimmerProvider;
import com.disney.wdpro.glimmer.manager.GlimmerAcpManager;
import com.disney.wdpro.glimmer.model.GlimmerBaseResponse;
import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.glimmer.ui.binding.adapter.GlimmerBindingTicketsAdapter;
import com.disney.wdpro.glimmer.ui.binding.model.GlimmerPartyMember;
import com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListData;
import com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem;
import com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListResponse;
import com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity;
import com.disney.wdpro.glimmer.utils.ColorUtils;
import com.disney.wdpro.glimmer.utils.GlimmerAnalyticsUtils;
import com.disney.wdpro.glimmer.utils.RouterUtil;
import com.disney.wdpro.glimmer.widget.BindTicketAlertView;
import com.disney.wdpro.glimmer.widget.CustomGlimmerToast;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GlimmerBinding;
import com.fort.andjni.JniLib0;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010\u0018J\u0019\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\"\u0010\rJ\u0019\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J)\u0010+\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010\u001a\u001a\u0004\u0018\u00010*H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0014¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0003R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006S"}, d2 = {"Lcom/disney/wdpro/glimmer/ui/binding/GlimmerBindingTicketsActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "", "initAcpData", "initViews", "requestTicketData", "initListener", "deeplinkClick", "", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "linkTicket", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/glimmer/service/GlimmerService$BindTicketEvent;", "event", "onUserTicketBindEvent", "(Lcom/disney/wdpro/glimmer/service/GlimmerService$BindTicketEvent;)V", "Lcom/disney/wdpro/glimmer/service/GlimmerService$UserTicketListEvent;", "onUserTicketListEvent", "(Lcom/disney/wdpro/glimmer/service/GlimmerService$UserTicketListEvent;)V", "", MyPlanTrackingConstants.VALUE_EMPTY, "showEmptyLayout", "(Z)V", "Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerTicketListData;", "data", "", "Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerTicketListItem;", "toSHDRCreatePartyCardItem", "(Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerTicketListData;)Ljava/util/List;", "showLoading", "changeLoadingStatus", "msg", "showCustomToast", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", Constant.LOGIN_ACTIVITY_REQUEST_CODE, com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "finish", "Lcom/disney/wdpro/glimmer/databinding/ActivityGlimmerBindingTicketsBinding;", "binding", "Lcom/disney/wdpro/glimmer/databinding/ActivityGlimmerBindingTicketsBinding;", "Lcom/disney/wdpro/glimmer/service/GlimmerService;", "glimmerService", "Lcom/disney/wdpro/glimmer/service/GlimmerService;", "getGlimmerService", "()Lcom/disney/wdpro/glimmer/service/GlimmerService;", "setGlimmerService", "(Lcom/disney/wdpro/glimmer/service/GlimmerService;)V", "Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;)V", "Lcom/disney/wdpro/support/acp/ACPUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "Lcom/disney/wdpro/glimmer/di/GlimmerProvider;", "glimmerProvider", "Lcom/disney/wdpro/glimmer/di/GlimmerProvider;", "getGlimmerProvider", "()Lcom/disney/wdpro/glimmer/di/GlimmerProvider;", "setGlimmerProvider", "(Lcom/disney/wdpro/glimmer/di/GlimmerProvider;)V", "Lcom/disney/wdpro/glimmer/ui/binding/adapter/GlimmerBindingTicketsAdapter;", "adapter", "Lcom/disney/wdpro/glimmer/ui/binding/adapter/GlimmerBindingTicketsAdapter;", "binedTicket", "Z", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlimmerBindingTicketsActivity extends BaseActivity {

    @Inject
    public ACPUtils acpUtils;
    private GlimmerBindingTicketsAdapter adapter;
    private ActivityGlimmerBindingTicketsBinding binding;
    private boolean binedTicket;

    @Inject
    public GlimmerProvider glimmerProvider;

    @Inject
    public GlimmerService glimmerService;

    @Inject
    public GlimmerNavigationEntriesProvider navigationEntriesProvider;

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$linkTicket$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $vid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$vid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerBindingTicketsActivity.this.new AnonymousClass1(this.$vid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                GlimmerBindingTicketsActivity$linkTicket$1$event$1 glimmerBindingTicketsActivity$linkTicket$1$event$1 = new GlimmerBindingTicketsActivity$linkTicket$1$event$1(GlimmerBindingTicketsActivity.this, this.$vid, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, glimmerBindingTicketsActivity$linkTicket$1$event$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerBindingTicketsActivity.this.onUserTicketBindEvent((GlimmerService.BindTicketEvent) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$requestTicketData$1, reason: invalid class name and case insensitive filesystem */
    static final class C03641 extends SuspendLambda implements Function2 {
        int label;

        C03641(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerBindingTicketsActivity.this.new C03641(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                GlimmerBindingTicketsActivity$requestTicketData$1$event$1 glimmerBindingTicketsActivity$requestTicketData$1$event$1 = new GlimmerBindingTicketsActivity$requestTicketData$1$event$1(GlimmerBindingTicketsActivity.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, glimmerBindingTicketsActivity$requestTicketData$1$event$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerBindingTicketsActivity.this.onUserTicketListEvent((GlimmerService.UserTicketListEvent) obj);
            return Unit.INSTANCE;
        }
    }

    private final void changeLoadingStatus(boolean showLoading) {
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = this.binding;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = null;
        if (activityGlimmerBindingTicketsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding = null;
        }
        activityGlimmerBindingTicketsBinding.loadingLayout.getRoot().setVisibility(showLoading ? 0 : 8);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding3 = this.binding;
        if (activityGlimmerBindingTicketsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGlimmerBindingTicketsBinding2 = activityGlimmerBindingTicketsBinding3;
        }
        activityGlimmerBindingTicketsBinding2.activateButton.setVisibility(showLoading ? 8 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void deeplinkClick() {
        String centralDomain = getGlimmerProvider().getCentralDomain();
        RouterUtil routerUtil = RouterUtil.INSTANCE;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getResources().getString(R$string.my_links_url);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{centralDomain}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        startActivity((Intent) getNavigationEntriesProvider().getHybridNavigationEntry(routerUtil.getPathUrlWithoutBusinessCode(str), false).getTarget());
    }

    private final void initAcpData() {
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = this.binding;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = null;
        if (activityGlimmerBindingTicketsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding = null;
        }
        GlimmerAcpManager glimmerAcpManagerWith = GlimmerAcpManager.Companion.with();
        ACPUtils acpUtils = getAcpUtils();
        AppCompatImageView loadingImage = activityGlimmerBindingTicketsBinding.loadingLayout.loadingImage;
        Intrinsics.checkNotNullExpressionValue(loadingImage, "loadingImage");
        glimmerAcpManagerWith.showLoadingView(acpUtils, loadingImage);
        GlimmerBinding glimmerBinding = getAcpUtils().getGlimmerBinding();
        Glide.with(this).load(glimmerBinding.getEmptyImage()).into(activityGlimmerBindingTicketsBinding.emptyImageView);
        activityGlimmerBindingTicketsBinding.emptyTextView.setText(glimmerBinding.getEmptyText());
        activityGlimmerBindingTicketsBinding.addTicketButton.setText(glimmerBinding.getButtonText());
        activityGlimmerBindingTicketsBinding.activateButton.setText(glimmerBinding.getButtonText());
        activityGlimmerBindingTicketsBinding.bindingButton.setText(glimmerBinding.getAddMore());
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding3 = this.binding;
        if (activityGlimmerBindingTicketsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGlimmerBindingTicketsBinding2 = activityGlimmerBindingTicketsBinding3;
        }
        activityGlimmerBindingTicketsBinding2.bindedTicketText.setText(glimmerBinding.getBindingBindedPagePromptText());
        activityGlimmerBindingTicketsBinding.reconfirmView.setViewsCopy(glimmerBinding.getConfirmPopupTitle(), glimmerBinding.getConfirmPopupText(), glimmerBinding.getConfirmPopupOK(), glimmerBinding.getConfirmPopupCancel());
        activityGlimmerBindingTicketsBinding.errorView.setViewsCopy(glimmerBinding.getErrorPopupTitle(), glimmerBinding.getErrorPopupText(), glimmerBinding.getErrorPopupRefresh(), glimmerBinding.getErrorPopupTryLater());
    }

    private final void initListener() {
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = this.binding;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = null;
        if (activityGlimmerBindingTicketsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding = null;
        }
        activityGlimmerBindingTicketsBinding.backImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerBindingTicketsActivity.initListener$lambda$6$lambda$2(this.f$0, view);
            }
        });
        activityGlimmerBindingTicketsBinding.activateButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerBindingTicketsActivity.initListener$lambda$6$lambda$3(this.f$0, view);
            }
        });
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding3 = this.binding;
        if (activityGlimmerBindingTicketsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding3 = null;
        }
        activityGlimmerBindingTicketsBinding3.reconfirmView.setOnActionListener(new BindTicketAlertView.OnActionListener() { // from class: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$initListener$1$3
            @Override // com.disney.wdpro.glimmer.widget.BindTicketAlertView.OnActionListener
            public void onLater() {
                GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
                AnalyticsHelper analyticsHelper = ((BaseActivity) this.this$0).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper, "access$getAnalyticsHelper$p$s427743106(...)");
                glimmerAnalyticsUtils.trackWithPopupClick(analyticsHelper, glimmerAnalyticsUtils.withPopUpName(glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createBindingLinkage(), "confirm_bind"), "back"));
            }

            @Override // com.disney.wdpro.glimmer.widget.BindTicketAlertView.OnActionListener
            public void onRefresh() {
                GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
                AnalyticsHelper analyticsHelper = ((BaseActivity) this.this$0).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper, "access$getAnalyticsHelper$p$s427743106(...)");
                glimmerAnalyticsUtils.trackWithPopupClick(analyticsHelper, glimmerAnalyticsUtils.withPopUpName(glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createBindingLinkage(), "confirm_bind"), "confirm"));
                GlimmerBindingTicketsActivity glimmerBindingTicketsActivity = this.this$0;
                GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter = glimmerBindingTicketsActivity.adapter;
                if (glimmerBindingTicketsAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    glimmerBindingTicketsAdapter = null;
                }
                glimmerBindingTicketsActivity.linkTicket(glimmerBindingTicketsAdapter.getSelectedTicketVid());
            }
        });
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding4 = this.binding;
        if (activityGlimmerBindingTicketsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGlimmerBindingTicketsBinding2 = activityGlimmerBindingTicketsBinding4;
        }
        activityGlimmerBindingTicketsBinding2.errorView.setOnActionListener(new BindTicketAlertView.OnActionListener() { // from class: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$initListener$1$4
            @Override // com.disney.wdpro.glimmer.widget.BindTicketAlertView.OnActionListener
            public void onLater() {
            }

            @Override // com.disney.wdpro.glimmer.widget.BindTicketAlertView.OnActionListener
            public void onRefresh() {
                this.this$0.requestTicketData();
            }
        });
        activityGlimmerBindingTicketsBinding.addTicketButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerBindingTicketsActivity.initListener$lambda$6$lambda$4(this.f$0, view);
            }
        });
        activityGlimmerBindingTicketsBinding.bindingButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerBindingTicketsActivity.initListener$lambda$6$lambda$5(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6$lambda$2(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        glimmerBindingTicketsActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6$lambda$3(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = glimmerBindingTicketsActivity.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        glimmerAnalyticsUtils.trackWithCTAClick(analyticsHelper, glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createBindingLinkage(), "bind_tkt_ap"));
        GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter = glimmerBindingTicketsActivity.adapter;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = null;
        if (glimmerBindingTicketsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            glimmerBindingTicketsAdapter = null;
        }
        if (glimmerBindingTicketsAdapter.getSelectedTicketVid().length() == 0) {
            glimmerBindingTicketsActivity.showCustomToast(glimmerBindingTicketsActivity.getAcpUtils().getGlimmerBinding().getPleaseSelectToastText());
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = glimmerBindingTicketsActivity.binding;
        if (activityGlimmerBindingTicketsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGlimmerBindingTicketsBinding = activityGlimmerBindingTicketsBinding2;
        }
        activityGlimmerBindingTicketsBinding.reconfirmView.show();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6$lambda$4(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = glimmerBindingTicketsActivity.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        glimmerAnalyticsUtils.trackWithCTAClick(analyticsHelper, glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createBindingLinkage(), "bind_tkt_ap"));
        glimmerBindingTicketsActivity.deeplinkClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6$lambda$5(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = glimmerBindingTicketsActivity.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        glimmerAnalyticsUtils.trackWithCTAClick(analyticsHelper, glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createBindingLinkage(), "bind_more"));
        glimmerBindingTicketsActivity.deeplinkClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViews() {
        this.adapter = new GlimmerBindingTicketsAdapter();
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = this.binding;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = null;
        if (activityGlimmerBindingTicketsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding = null;
        }
        activityGlimmerBindingTicketsBinding.bindingListRecycleView.setLayoutManager(new LinearLayoutManager(this));
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding3 = this.binding;
        if (activityGlimmerBindingTicketsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding3 = null;
        }
        RecyclerView recyclerView = activityGlimmerBindingTicketsBinding3.bindingListRecycleView;
        GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter = this.adapter;
        if (glimmerBindingTicketsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            glimmerBindingTicketsAdapter = null;
        }
        recyclerView.setAdapter(glimmerBindingTicketsAdapter);
        ColorUtils colorUtils = ColorUtils.INSTANCE;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding4 = this.binding;
        if (activityGlimmerBindingTicketsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGlimmerBindingTicketsBinding2 = activityGlimmerBindingTicketsBinding4;
        }
        MaterialTextView emptyTextView = activityGlimmerBindingTicketsBinding2.emptyTextView;
        Intrinsics.checkNotNullExpressionValue(emptyTextView, "emptyTextView");
        colorUtils.setTextViewStyles(emptyTextView, new float[]{0.02f, 0.31f, 0.64f, 0.99f});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void linkTicket(String vid) {
        changeLoadingStatus(true);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(vid, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUserTicketBindEvent(GlimmerService.BindTicketEvent event) {
        changeLoadingStatus(false);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = null;
        if (event.isSuccess()) {
            GlimmerBaseResponse glimmerBaseResponse = (GlimmerBaseResponse) event.getPayload();
            Boolean success = glimmerBaseResponse != null ? glimmerBaseResponse.getSuccess() : null;
            Intrinsics.checkNotNull(success);
            if (success.booleanValue()) {
                GlimmerBaseResponse glimmerBaseResponse2 = (GlimmerBaseResponse) event.getPayload();
                Boolean bool = glimmerBaseResponse2 != null ? (Boolean) glimmerBaseResponse2.getData() : null;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    ActivityManager.getInstance().clearTop(GlimmerMainActivity.class, true);
                    finish();
                    return;
                }
            }
        }
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = this.binding;
        if (activityGlimmerBindingTicketsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGlimmerBindingTicketsBinding = activityGlimmerBindingTicketsBinding2;
        }
        activityGlimmerBindingTicketsBinding.errorView.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUserTicketListEvent(GlimmerService.UserTicketListEvent event) {
        changeLoadingStatus(false);
        if (event.isSuccess()) {
            GlimmerTicketListResponse glimmerTicketListResponse = (GlimmerTicketListResponse) event.getPayload();
            GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter = null;
            Boolean success = glimmerTicketListResponse != null ? glimmerTicketListResponse.getSuccess() : null;
            Intrinsics.checkNotNull(success);
            if (success.booleanValue()) {
                GlimmerTicketListResponse glimmerTicketListResponse2 = (GlimmerTicketListResponse) event.getPayload();
                GlimmerTicketListData data = glimmerTicketListResponse2 != null ? glimmerTicketListResponse2.getData() : null;
                Intrinsics.checkNotNull(data);
                List sHDRCreatePartyCardItem = toSHDRCreatePartyCardItem(data);
                showEmptyLayout(sHDRCreatePartyCardItem.isEmpty());
                if (sHDRCreatePartyCardItem.isEmpty()) {
                    return;
                }
                GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter2 = this.adapter;
                if (glimmerBindingTicketsAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    glimmerBindingTicketsAdapter = glimmerBindingTicketsAdapter2;
                }
                glimmerBindingTicketsAdapter.setData(sHDRCreatePartyCardItem, getAcpUtils());
                return;
            }
        }
        showEmptyLayout(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestTicketData() {
        this.binedTicket = false;
        changeLoadingStatus(true);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03641(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showCustomToast(String msg) {
        new CustomGlimmerToast.Builder(this).setText(msg).build().show();
    }

    private final void showEmptyLayout(boolean empty) {
        if (empty) {
            GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
            glimmerAnalyticsUtils.trackWithPageView(analyticsHelper, glimmerAnalyticsUtils.createBindStatusView(false));
        }
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = this.binding;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = null;
        if (activityGlimmerBindingTicketsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding = null;
        }
        activityGlimmerBindingTicketsBinding.layoutEmpty.setVisibility(empty ? 0 : 8);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding3 = this.binding;
        if (activityGlimmerBindingTicketsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding3 = null;
        }
        activityGlimmerBindingTicketsBinding3.bindingListRecycleView.setVisibility(empty ? 8 : 0);
        if (this.binedTicket) {
            return;
        }
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding4 = this.binding;
        if (activityGlimmerBindingTicketsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding4 = null;
        }
        activityGlimmerBindingTicketsBinding4.activateButton.setVisibility(empty ? 8 : 0);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding5 = this.binding;
        if (activityGlimmerBindingTicketsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGlimmerBindingTicketsBinding2 = activityGlimmerBindingTicketsBinding5;
        }
        activityGlimmerBindingTicketsBinding2.bindingButton.setVisibility(empty ? 8 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0157  */
    /* JADX WARN: Code duplicated, block: B:72:0x01de  */
    private final List toSHDRCreatePartyCardItem(GlimmerTicketListData data) {
        String str;
        String ticketTypeName;
        String ticketAgeGroupName;
        String str2;
        String ticketTypeName2;
        String ticketAgeGroupName2;
        String str3;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding = this.binding;
        if (activityGlimmerBindingTicketsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding = null;
        }
        activityGlimmerBindingTicketsBinding.activateButton.setVisibility(0);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding2 = this.binding;
        if (activityGlimmerBindingTicketsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding2 = null;
        }
        activityGlimmerBindingTicketsBinding2.bindingButton.setVisibility(0);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding3 = this.binding;
        if (activityGlimmerBindingTicketsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding3 = null;
        }
        activityGlimmerBindingTicketsBinding3.bindedTicketText.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        arrayList.add(new GlimmerTicketListItem.ListTitle(String.valueOf(UUID.randomUUID().getMostSignificantBits()), getAcpUtils().getGlimmerBinding().getTicketsListTitle()));
        arrayList2.add(new GlimmerTicketListItem.AvailableTicketTitle(String.valueOf(UUID.randomUUID().getMostSignificantBits()), getAcpUtils().getGlimmerBinding().getTicketsListCanSelect()));
        arrayList4.add(new GlimmerTicketListItem.UnAvailableTicketTitle(String.valueOf(UUID.randomUUID().getMostSignificantBits()), getAcpUtils().getGlimmerBinding().getTicketsListCantSelect()));
        GlimmerPartyMember boundTicket = data.getBoundTicket();
        if (boundTicket != null) {
            String vid = boundTicket.getVid();
            String originalVid = boundTicket.getOriginalVid();
            String guestName = boundTicket.getGuestName();
            String ticketAgeGroupName3 = boundTicket.getTicketAgeGroupName();
            if (ticketAgeGroupName3 != null) {
                str3 = " - " + ticketAgeGroupName3;
                if (str3 == null) {
                    str3 = "";
                }
            } else {
                str3 = "";
            }
            String ticketTypeName3 = boundTicket.getTicketTypeName();
            if (ticketTypeName3 == null) {
                ticketTypeName3 = "";
            }
            String passImageUrl = boundTicket.getPassImageUrl();
            Intrinsics.checkNotNull(vid);
            Intrinsics.checkNotNull(originalVid);
            arrayList6.add(new GlimmerTicketListItem.LinkedTicket(vid, originalVid, passImageUrl, guestName, ticketTypeName3 + str3, boundTicket));
        }
        List<GlimmerPartyMember> partyMembers = data.getPartyMembers();
        if (partyMembers != null) {
            Iterator<GlimmerPartyMember> it = partyMembers.iterator();
            while (it.hasNext()) {
                GlimmerPartyMember next = it.next();
                String vid2 = next != null ? next.getVid() : null;
                String originalVid2 = next != null ? next.getOriginalVid() : null;
                String guestName2 = next != null ? next.getGuestName() : null;
                if (next == null || (ticketAgeGroupName2 = next.getTicketAgeGroupName()) == null) {
                    str2 = "";
                } else {
                    str2 = " - " + ticketAgeGroupName2;
                    if (str2 == null) {
                        str2 = "";
                    }
                }
                if (next == null || (ticketTypeName2 = next.getTicketTypeName()) == null) {
                    ticketTypeName2 = "";
                }
                String str4 = ticketTypeName2 + str2;
                String passImageUrl2 = next != null ? next.getPassImageUrl() : null;
                Intrinsics.checkNotNull(vid2);
                Intrinsics.checkNotNull(originalVid2);
                arrayList3.add(new GlimmerTicketListItem.AvailableTicket(vid2, originalVid2, passImageUrl2, guestName2, str4, false, next));
            }
        }
        List<GlimmerPartyMember> conflicts = data.getConflicts();
        if (conflicts != null) {
            Iterator<GlimmerPartyMember> it2 = conflicts.iterator();
            while (it2.hasNext()) {
                GlimmerPartyMember next2 = it2.next();
                String vid3 = next2 != null ? next2.getVid() : null;
                String originalVid3 = next2 != null ? next2.getOriginalVid() : null;
                String guestName3 = next2 != null ? next2.getGuestName() : null;
                if (next2 == null || (ticketAgeGroupName = next2.getTicketAgeGroupName()) == null) {
                    str = "";
                } else {
                    str = " - " + ticketAgeGroupName;
                    if (str == null) {
                        str = "";
                    }
                }
                if (next2 == null || (ticketTypeName = next2.getTicketTypeName()) == null) {
                    ticketTypeName = "";
                }
                String str5 = ticketTypeName + str;
                String passImageUrl3 = next2 != null ? next2.getPassImageUrl() : null;
                Intrinsics.checkNotNull(vid3);
                Intrinsics.checkNotNull(originalVid3);
                arrayList5.add(new GlimmerTicketListItem.UnAvailableTicket(vid3, originalVid3, passImageUrl3, guestName3, str5, next2));
            }
        }
        if (arrayList6.isEmpty()) {
            if (arrayList3.isEmpty() || arrayList5.isEmpty()) {
                if (arrayList3.isEmpty()) {
                    return !arrayList5.isEmpty() ? CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList4), (Iterable) arrayList5) : CollectionsKt.emptyList();
                }
                return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2), (Iterable) arrayList3);
            }
            GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
            glimmerAnalyticsUtils.trackWithPageView(analyticsHelper, glimmerAnalyticsUtils.createBindingLinkage());
            return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2), (Iterable) arrayList3), (Iterable) arrayList4), (Iterable) arrayList5);
        }
        GlimmerAnalyticsUtils glimmerAnalyticsUtils2 = GlimmerAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper2 = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "analyticsHelper");
        glimmerAnalyticsUtils2.trackWithPageView(analyticsHelper2, glimmerAnalyticsUtils2.createBindStatusView(true));
        this.binedTicket = true;
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding4 = this.binding;
        if (activityGlimmerBindingTicketsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding4 = null;
        }
        activityGlimmerBindingTicketsBinding4.activateButton.setVisibility(8);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding5 = this.binding;
        if (activityGlimmerBindingTicketsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding5 = null;
        }
        activityGlimmerBindingTicketsBinding5.bindingButton.setVisibility(8);
        ActivityGlimmerBindingTicketsBinding activityGlimmerBindingTicketsBinding6 = this.binding;
        if (activityGlimmerBindingTicketsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGlimmerBindingTicketsBinding6 = null;
        }
        activityGlimmerBindingTicketsBinding6.bindedTicketText.setVisibility(0);
        arrayList.clear();
        arrayList.add(new GlimmerTicketListItem.ListTitle(String.valueOf(UUID.randomUUID().getMostSignificantBits()), getAcpUtils().getGlimmerBinding().getBindingBindedPageTitle()));
        return CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        setResult(-1);
        super/*android.app.Activity*/.finish();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final GlimmerProvider getGlimmerProvider() {
        GlimmerProvider glimmerProvider = this.glimmerProvider;
        if (glimmerProvider != null) {
            return glimmerProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glimmerProvider");
        return null;
    }

    public final GlimmerService getGlimmerService() {
        GlimmerService glimmerService = this.glimmerService;
        if (glimmerService != null) {
            return glimmerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glimmerService");
        return null;
    }

    public final GlimmerNavigationEntriesProvider getNavigationEntriesProvider() {
        GlimmerNavigationEntriesProvider glimmerNavigationEntriesProvider = this.navigationEntriesProvider;
        if (glimmerNavigationEntriesProvider != null) {
            return glimmerNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Integer num;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 0 && (num = BaseActivity.REQUEST_SIGNIN) != null && requestCode == num.intValue()) {
            ActivityManager.getInstance().clearTop(GlimmerMainActivity.class, false);
            startActivity((Intent) getNavigationEntriesProvider().getHybridNavigationEntry(getAcpUtils().getGlimmerH5Links().getKnowMoreAbout10thCelebration(), false).getTarget());
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(GlimmerBindingTicketsActivity.class, this, savedInstanceState, 21);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        requestTicketData();
    }
}
