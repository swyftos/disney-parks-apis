package com.disney.wdpro.popup;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.focus.ICampaignListener;
import com.disney.wdpro.focus.manager.AppStateManager;
import com.disney.wdpro.popup.model.BaseBean;
import com.disney.wdpro.popup.model.CampaignInfo;
import com.disney.wdpro.popup.model.FifthTemplateBean;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import com.disney.wdpro.popup.model.TempParam;
import com.disney.wdpro.popup.model.TemplateType;
import com.disney.wdpro.popup.track.Track$BaseProperties;
import com.disney.wdpro.popup.track.Track$ViewProperties;
import com.disney.wdpro.popup.ui.DialogActivity;
import com.disney.wdpro.popup.util.ParamParserUtil;
import com.disney.wdpro.popup.viewmodel.PopupViewModel;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.google.gson.Gson;
import com.sensorsdata.sf.core.SFContextManger;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CampaignListener implements ICampaignListener {

    /* JADX INFO: renamed from: com.disney.wdpro.popup.CampaignListener$onCampaignStart$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ BaseBean $baseBean;
        final /* synthetic */ CampaignInfo $campaignInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseBean baseBean, Activity activity, CampaignInfo campaignInfo, Continuation continuation) {
            super(2, continuation);
            this.$baseBean = baseBean;
            this.$activity = activity;
            this.$campaignInfo = campaignInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$baseBean, this.$activity, this.$campaignInfo, continuation);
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
                long displayDelayTime = ((long) this.$baseBean.getDisplayDelayTime()) * 1000;
                this.label = 1;
                if (DelayKt.delay(displayDelayTime, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!this.$activity.isFinishing() && AppStateManager.INSTANCE.isAppInForeground()) {
                Intent intent = new Intent(this.$activity, (Class<?>) DialogActivity.class);
                intent.putExtra("campaign_info", this.$campaignInfo);
                intent.putExtra("template_type", TemplateType.FIRST.getValue());
                this.$activity.startActivity(intent);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.popup.CampaignListener$onCampaignStart$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ SecondTemplateBean $bean;
        final /* synthetic */ CampaignInfo $campaignInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SecondTemplateBean secondTemplateBean, Activity activity, CampaignInfo campaignInfo, Continuation continuation) {
            super(2, continuation);
            this.$bean = secondTemplateBean;
            this.$activity = activity;
            this.$campaignInfo = campaignInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$bean, this.$activity, this.$campaignInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long displayDelayTime = ((long) this.$bean.getDisplayDelayTime()) * 1000;
                this.label = 1;
                if (DelayKt.delay(displayDelayTime, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$bean.getMaskLayerAlpha() == 0.0f) {
                new PopupHelper(new PopupViewModel(this.$bean)).showCard();
            } else if (!this.$activity.isFinishing() && AppStateManager.INSTANCE.isAppInForeground()) {
                Intent intent = new Intent(this.$activity, (Class<?>) DialogActivity.class);
                intent.putExtra("campaign_info", this.$campaignInfo);
                intent.putExtra("template_type", TemplateType.SECOND.getValue());
                this.$activity.startActivity(intent);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.popup.CampaignListener$onCampaignStart$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ BaseBean $baseBean;
        final /* synthetic */ CampaignInfo $campaignInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(BaseBean baseBean, CampaignInfo campaignInfo, Continuation continuation) {
            super(2, continuation);
            this.$baseBean = baseBean;
            this.$campaignInfo = campaignInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$baseBean, this.$campaignInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long displayDelayTime = ((long) this.$baseBean.getDisplayDelayTime()) * 1000;
                this.label = 1;
                if (DelayKt.delay(displayDelayTime, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            try {
                if (SFContextManger.getInstance().getContext() != null && AppStateManager.INSTANCE.isAppInForeground()) {
                    Intent intent = new Intent(SFContextManger.getInstance().getContext(), (Class<?>) DialogActivity.class);
                    intent.addFlags(268435456);
                    intent.putExtra("campaign_info", this.$campaignInfo);
                    intent.putExtra("template_type", TemplateType.Fourth.getValue());
                    SFContextManger.getInstance().getContext().startActivity(intent);
                }
            } catch (Error e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.popup.CampaignListener$onCampaignStart$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ BaseBean $baseBean;
        final /* synthetic */ FifthTemplateBean $bean;
        int label;
        final /* synthetic */ CampaignListener this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(BaseBean baseBean, Activity activity, CampaignListener campaignListener, FifthTemplateBean fifthTemplateBean, Continuation continuation) {
            super(2, continuation);
            this.$baseBean = baseBean;
            this.$activity = activity;
            this.this$0 = campaignListener;
            this.$bean = fifthTemplateBean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$baseBean, this.$activity, this.this$0, this.$bean, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long displayDelayTime = ((long) this.$baseBean.getDisplayDelayTime()) * 1000;
                this.label = 1;
                if (DelayKt.delay(displayDelayTime, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!this.$activity.isFinishing() && AppStateManager.INSTANCE.isAppInForeground()) {
                this.this$0.onCampaignClick(this.$activity, this.$bean.getDeeplink(), this.$bean.getViewEvent(), this.$bean.getViewProperties());
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.disney.wdpro.focus.ICampaignListener
    public void onCampaignClick(Activity activity, String str, String str2, Map map) {
        AnalyticsHelper analyticsHelper;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str != null) {
            if ((activity.getApplication() instanceof CommonsComponentProvider) && !TextUtils.isEmpty(str2) && map != null && !map.isEmpty()) {
                ComponentCallbacks2 application = activity.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
                CommonsComponent commonsComponent = ((CommonsComponentProvider) application).getCommonsComponent();
                if (commonsComponent != null && (analyticsHelper = commonsComponent.getAnalyticsHelper()) != null) {
                    analyticsHelper.trackEvent(str2, map);
                }
            }
            Intent intent = new Intent(activity, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
        }
    }

    @Override // com.disney.wdpro.focus.ICampaignListener
    public void onCampaignFailed(Context context, CampaignInfo campaignInfo) {
        AnalyticsHelper analyticsHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getApplication() instanceof CommonsComponentProvider) {
                ComponentCallbacks2 application = activity.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
                CommonsComponent commonsComponent = ((CommonsComponentProvider) application).getCommonsComponent();
                TempParam[] tempParamArr = (TempParam[]) new Gson().fromJson(campaignInfo.getContent(), TempParam[].class);
                ParamParserUtil paramParserUtil = ParamParserUtil.INSTANCE;
                Intrinsics.checkNotNull(tempParamArr);
                BaseBean baseBeanConvertToBaseBean = paramParserUtil.convertToBaseBean(campaignInfo, tempParamArr);
                if (commonsComponent == null || (analyticsHelper = commonsComponent.getAnalyticsHelper()) == null) {
                    return;
                }
                analyticsHelper.trackEvent(baseBeanConvertToBaseBean.getViewEvent(), Track$BaseProperties.build$default(Track$ViewProperties.INSTANCE, baseBeanConvertToBaseBean, 0, 2, null));
            }
        }
    }

    @Override // com.disney.wdpro.focus.ICampaignListener
    public void onCampaignStart(Activity activity, CampaignInfo campaignInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        TempParam[] tempParamArr = (TempParam[]) new Gson().fromJson(campaignInfo.getContent(), TempParam[].class);
        ParamParserUtil paramParserUtil = ParamParserUtil.INSTANCE;
        Intrinsics.checkNotNull(tempParamArr);
        BaseBean baseBeanConvertToBaseBean = paramParserUtil.convertToBaseBean(campaignInfo, tempParamArr);
        String template = baseBeanConvertToBaseBean.getTemplate();
        String string = (template == null || template.length() <= 0) ? null : StringsKt.trim((String) StringsKt.split$default((CharSequence) template, new String[]{","}, false, 0, 6, (Object) null).get(0)).toString();
        if (Intrinsics.areEqual(string, TemplateType.FIRST.getValue())) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(baseBeanConvertToBaseBean, activity, campaignInfo, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(string, TemplateType.SECOND.getValue())) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(paramParserUtil.convertToSecond(campaignInfo, tempParamArr), activity, campaignInfo, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(string, TemplateType.Fourth.getValue())) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass3(baseBeanConvertToBaseBean, campaignInfo, null), 3, null);
        } else if (Intrinsics.areEqual(string, TemplateType.Fifth.getValue())) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass4(baseBeanConvertToBaseBean, activity, this, paramParserUtil.convertToFifth(campaignInfo, tempParamArr), null), 3, null);
        } else {
            Unit unit = Unit.INSTANCE;
        }
    }
}
