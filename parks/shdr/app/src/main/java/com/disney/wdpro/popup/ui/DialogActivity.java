package com.disney.wdpro.popup.ui;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.media3.exoplayer.RendererCapabilities;
import com.baidu.location.LocationConst;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.focus.manager.AppStateManager;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.popup.model.CampaignInfo;
import com.disney.wdpro.popup.model.FirstTemplateBean;
import com.disney.wdpro.popup.model.FourTemplateBean;
import com.disney.wdpro.popup.model.ItemBean;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import com.disney.wdpro.popup.model.TempParam;
import com.disney.wdpro.popup.model.TemplateType;
import com.disney.wdpro.popup.model.UiBean;
import com.disney.wdpro.popup.track.Track$BaseProperties;
import com.disney.wdpro.popup.track.Track$ClickProperties;
import com.disney.wdpro.popup.track.Track$CloseProperties;
import com.disney.wdpro.popup.track.Track$ViewProperties;
import com.disney.wdpro.popup.util.ParamParserUtil;
import com.disney.wdpro.popup.util.ViewUtil;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.fort.andjni.JniLib0;
import com.google.gson.Gson;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J6\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0018\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000eH\u0002J\u001f\u0010\u000f\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/popup/ui/DialogActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", HybridActionConstants.ACTION_TRACK_EVENT, "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "event", "", "analyticsContext", "", "showFifthTemp", "data", "Lcom/disney/wdpro/popup/model/FourTemplateBean;", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/popup/model/FourTemplateBean;Landroidx/compose/runtime/Composer;I)V", "showFirstTemp", "bean", "Lcom/disney/wdpro/popup/model/FirstTemplateBean;", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/popup/model/FirstTemplateBean;Landroidx/compose/runtime/Composer;I)V", "showSecondTemp", "Lcom/disney/wdpro/popup/model/SecondTemplateBean;", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/popup/model/SecondTemplateBean;Landroidx/compose/runtime/Composer;I)V", "popup_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogActivity extends ComponentActivity {

    /* JADX INFO: renamed from: com.disney.wdpro.popup.ui.DialogActivity$onCreate$1, reason: invalid class name */
    static final class AnonymousClass1 implements Function2 {
        AnonymousClass1() {
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0075  */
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
        public final void invoke(Composer composer, int i) {
            AnalyticsHelper analyticsHelper;
            FourTemplateBean fourTemplateBeanConvertToFourth;
            SecondTemplateBean secondTemplateBeanConvertToSecond;
            FirstTemplateBean firstTemplateBeanConvertToFirst;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-418561367, i, -1, "com.disney.wdpro.popup.ui.DialogActivity.onCreate.<anonymous> (DialogActivity.kt:38)");
            }
            CampaignInfo campaignInfo = (CampaignInfo) DialogActivity.this.getIntent().getParcelableExtra("campaign_info");
            String stringExtra = DialogActivity.this.getIntent().getStringExtra("template_type");
            UiBean uiBean = null;
            TempParam[] tempParamArr = (TempParam[]) new Gson().fromJson(campaignInfo != null ? campaignInfo.getContent() : null, TempParam[].class);
            if (DialogActivity.this.getApplication() instanceof CommonsComponentProvider) {
                ComponentCallbacks2 application = DialogActivity.this.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
                CommonsComponent commonsComponent = ((CommonsComponentProvider) application).getCommonsComponent();
                if (commonsComponent != null) {
                    analyticsHelper = commonsComponent.getAnalyticsHelper();
                } else {
                    analyticsHelper = null;
                }
            } else {
                analyticsHelper = null;
            }
            if (Intrinsics.areEqual(stringExtra, TemplateType.FIRST.getValue())) {
                composer.startReplaceableGroup(-1070991111);
                ParamParserUtil paramParserUtil = ParamParserUtil.INSTANCE;
                Intrinsics.checkNotNull(campaignInfo);
                Intrinsics.checkNotNull(tempParamArr);
                firstTemplateBeanConvertToFirst = paramParserUtil.convertToFirst(campaignInfo, tempParamArr);
                DialogActivity.this.showFirstTemp(analyticsHelper, firstTemplateBeanConvertToFirst, composer, 0);
                composer.endReplaceableGroup();
            } else if (Intrinsics.areEqual(stringExtra, TemplateType.SECOND.getValue())) {
                composer.startReplaceableGroup(-1070785705);
                ParamParserUtil paramParserUtil2 = ParamParserUtil.INSTANCE;
                Intrinsics.checkNotNull(campaignInfo);
                Intrinsics.checkNotNull(tempParamArr);
                secondTemplateBeanConvertToSecond = paramParserUtil2.convertToSecond(campaignInfo, tempParamArr);
                DialogActivity.this.showSecondTemp(analyticsHelper, secondTemplateBeanConvertToSecond, composer, 0);
                composer.endReplaceableGroup();
            } else if (Intrinsics.areEqual(stringExtra, TemplateType.Fourth.getValue())) {
                composer.startReplaceableGroup(-1070578408);
                ParamParserUtil paramParserUtil3 = ParamParserUtil.INSTANCE;
                Intrinsics.checkNotNull(campaignInfo);
                Intrinsics.checkNotNull(tempParamArr);
                fourTemplateBeanConvertToFourth = paramParserUtil3.convertToFourth(campaignInfo, tempParamArr);
                DialogActivity.this.showFifthTemp(analyticsHelper, fourTemplateBeanConvertToFourth, composer, 0);
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceableGroup(-1070397399);
                composer.endReplaceableGroup();
                DialogActivity.this.finish();
            }
            if (uiBean != null) {
                uiBean = fourTemplateBeanConvertToFourth;
                uiBean = secondTemplateBeanConvertToSecond;
                final DialogActivity dialogActivity = DialogActivity.this;
                composer.startReplaceableGroup(1489495311);
                if (uiBean.getCloseCountDown() > 0) {
                    Handler handler = new Handler(Looper.getMainLooper());
                    composer.startReplaceableGroup(5004770);
                    boolean zChanged = composer.changed(dialogActivity);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        uiBean = firstTemplateBeanConvertToFirst;
                        uiBean = firstTemplateBeanConvertToFirst;
                        objRememberedValue = new Runnable() { // from class: com.disney.wdpro.popup.ui.DialogActivity$onCreate$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                dialogActivity.finish();
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    uiBean = firstTemplateBeanConvertToFirst;
                    composer.endReplaceableGroup();
                    handler.postDelayed((Runnable) objRememberedValue, ((long) uiBean.getCloseCountDown()) * 1000);
                }
                uiBean = firstTemplateBeanConvertToFirst;
                composer.endReplaceableGroup();
            }
            uiBean = fourTemplateBeanConvertToFourth;
            uiBean = secondTemplateBeanConvertToSecond;
            uiBean = firstTemplateBeanConvertToFirst;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showFifthTemp$lambda$0(DialogActivity dialogActivity, AnalyticsHelper analyticsHelper, FourTemplateBean fourTemplateBean, int i, Composer composer, int i2) {
        dialogActivity.showFifthTemp(analyticsHelper, fourTemplateBean, composer, i | 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showFirstTemp$lambda$2$lambda$1(DialogActivity dialogActivity, AnalyticsHelper analyticsHelper, FirstTemplateBean firstTemplateBean, FirstTemplateBean firstBean, int i) {
        Intrinsics.checkNotNullParameter(firstBean, "firstBean");
        dialogActivity.trackEvent(analyticsHelper, firstTemplateBean.getCloseEvent(), Track$CloseProperties.INSTANCE.build(firstBean, i));
        dialogActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showFirstTemp$lambda$5$lambda$4(DialogActivity dialogActivity, AnalyticsHelper analyticsHelper, FirstTemplateBean firstTemplateBean, FirstTemplateBean firstBean, int i) {
        ItemBean itemBean;
        Intrinsics.checkNotNullParameter(firstBean, "firstBean");
        List items = firstBean.getItems();
        if (items != null && (itemBean = (ItemBean) items.get(i)) != null) {
            dialogActivity.trackEvent(analyticsHelper, itemBean.getClickEvent(), Track$ClickProperties.INSTANCE.build(firstBean, i));
            Intent intent = new Intent((Context) dialogActivity, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.setData(Uri.parse(itemBean.getDeepLink()));
            dialogActivity.startActivity(intent);
            if (firstTemplateBean.getCloseAfterClick()) {
                dialogActivity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showFirstTemp$lambda$6(DialogActivity dialogActivity, AnalyticsHelper analyticsHelper, FirstTemplateBean firstTemplateBean, int i, Composer composer, int i2) {
        dialogActivity.showFirstTemp(analyticsHelper, firstTemplateBean, composer, i | 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showSecondTemp$lambda$10$lambda$9(DialogActivity dialogActivity, AnalyticsHelper analyticsHelper, SecondTemplateBean secondTemplateBean) {
        dialogActivity.trackEvent(analyticsHelper, secondTemplateBean.getCloseEvent(), Track$BaseProperties.build$default(Track$CloseProperties.INSTANCE, secondTemplateBean, 0, 2, null));
        dialogActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSecondTemp$lambda$12(DialogActivity dialogActivity, AnalyticsHelper analyticsHelper, SecondTemplateBean secondTemplateBean, int i, Composer composer, int i2) {
        dialogActivity.showSecondTemp(analyticsHelper, secondTemplateBean, composer, i | 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showSecondTemp$lambda$8$lambda$7(DialogActivity dialogActivity, AnalyticsHelper analyticsHelper, SecondTemplateBean secondTemplateBean, String str) {
        dialogActivity.trackEvent(analyticsHelper, secondTemplateBean.getClickEvent(), Track$BaseProperties.build$default(Track$ClickProperties.INSTANCE, secondTemplateBean, 0, 2, null));
        Intent intent = new Intent((Context) dialogActivity, (Class<?>) DeepLinkDispatcherActivity.class);
        intent.setData(Uri.parse(secondTemplateBean.getDeeplink()));
        dialogActivity.startActivity(intent);
        dialogActivity.finish();
        return Unit.INSTANCE;
    }

    private final void trackEvent(AnalyticsHelper analyticsHelper, String event, Map analyticsContext) {
        if (TextUtils.isEmpty(event) || analyticsContext == null || analyticsContext.isEmpty() || analyticsHelper == null) {
            return;
        }
        analyticsHelper.trackEvent(event, analyticsContext);
    }

    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(DialogActivity.class, this, savedInstanceState, 50);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showFifthTemp(final AnalyticsHelper analyticsHelper, final FourTemplateBean data, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-778462337);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(analyticsHelper) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(data) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-778462337, i2, -1, "com.disney.wdpro.popup.ui.DialogActivity.showFifthTemp (DialogActivity.kt:86)");
            }
            TextBannerKt.showTextBanner(this, data, analyticsHelper, composerStartRestartGroup, ((i2 >> 6) & 14) | (i2 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i2 << 6) & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.DialogActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DialogActivity.showFifthTemp$lambda$0(this.f$0, analyticsHelper, data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showFirstTemp(final AnalyticsHelper analyticsHelper, final FirstTemplateBean bean, Composer composer, final int i) {
        int i2;
        final AnalyticsHelper analyticsHelper2;
        final FirstTemplateBean firstTemplateBean;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Composer composerStartRestartGroup = composer.startRestartGroup(2049399068);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(analyticsHelper) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(bean) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            analyticsHelper2 = analyticsHelper;
            firstTemplateBean = bean;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2049399068, i2, -1, "com.disney.wdpro.popup.ui.DialogActivity.showFirstTemp (DialogActivity.kt:91)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1746271574);
            boolean zChanged = composerStartRestartGroup.changed(this) | composerStartRestartGroup.changed(analyticsHelper) | composerStartRestartGroup.changed(bean);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function2() { // from class: com.disney.wdpro.popup.ui.DialogActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DialogActivity.showFirstTemp$lambda$2$lambda$1(this.f$0, analyticsHelper, bean, (FirstTemplateBean) obj, ((Integer) obj2).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function2 function2 = (Function2) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1746271574);
            boolean zChanged2 = composerStartRestartGroup.changed(this) | composerStartRestartGroup.changed(analyticsHelper) | composerStartRestartGroup.changed(bean);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.disney.wdpro.popup.ui.DialogActivity$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DialogActivity.showFirstTemp$lambda$5$lambda$4(this.f$0, analyticsHelper, bean, (FirstTemplateBean) obj, ((Integer) obj2).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function2 function3 = (Function2) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            List items = bean.getItems();
            if (items == null || items.isEmpty()) {
                analyticsHelper2 = analyticsHelper;
                firstTemplateBean = bean;
                finish();
            } else {
                analyticsHelper2 = analyticsHelper;
                firstTemplateBean = bean;
                MarqueeBannerKt.showMarqueeBanner(analyticsHelper2, firstTemplateBean, function2, function3, composerStartRestartGroup, i2 & 126);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.DialogActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DialogActivity.showFirstTemp$lambda$6(this.f$0, analyticsHelper2, firstTemplateBean, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void showSecondTemp(final AnalyticsHelper analyticsHelper, final SecondTemplateBean bean, Composer composer, final int i) {
        int i2;
        final SecondTemplateBean secondTemplateBean;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1667894236);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(analyticsHelper) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(bean) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            secondTemplateBean = bean;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1667894236, i2, -1, "com.disney.wdpro.popup.ui.DialogActivity.showSecondTemp (DialogActivity.kt:123)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1746271574);
            boolean zChanged = composerStartRestartGroup.changed(this) | composerStartRestartGroup.changed(analyticsHelper) | composerStartRestartGroup.changed(bean);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.disney.wdpro.popup.ui.DialogActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DialogActivity.showSecondTemp$lambda$8$lambda$7(this.f$0, analyticsHelper, bean, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1746271574);
            boolean zChanged2 = composerStartRestartGroup.changed(this) | composerStartRestartGroup.changed(analyticsHelper) | composerStartRestartGroup.changed(bean);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.disney.wdpro.popup.ui.DialogActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return DialogActivity.showSecondTemp$lambda$10$lambda$9(this.f$0, analyticsHelper, bean);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            Activity topActivity = AppStateManager.INSTANCE.getTopActivity();
            if (topActivity == null) {
                secondTemplateBean = bean;
            } else {
                trackEvent(analyticsHelper, bean.getViewEvent(), Track$BaseProperties.build$default(Track$ViewProperties.INSTANCE, bean, 0, 2, null));
                ViewUtil viewUtil = ViewUtil.INSTANCE;
                secondTemplateBean = bean;
                BottomBannerOnlyImageKt.showBottomBannerOnlyImage(secondTemplateBean, viewUtil.getPaddingBottom(viewUtil.getContentView(topActivity)), function1, function0, composerStartRestartGroup, (i2 >> 3) & 14);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.DialogActivity$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DialogActivity.showSecondTemp$lambda$12(this.f$0, analyticsHelper, secondTemplateBean, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
