package com.disney.wdpro.shdr.deeplink;

import android.net.Uri;
import androidx.activity.ComponentActivity;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.shdr.deeplink.analytics.AppLinkAnalyticsConstants;
import com.disney.wdpro.shdr.deeplink.model.DeepLinkData;
import com.disney.wdpro.shdr.deeplink.model.DeepLinkResponse;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.shdr.deeplink.AppLinkUtils$Companion$appLinkRouter$1", f = "AppLinkUtils.kt", l = {78}, m = "invokeSuspend")
final class AppLinkUtils$Companion$appLinkRouter$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ AnalyticsHelper $analyticsHelper;
    final /* synthetic */ String $appLinkUrl;
    final /* synthetic */ boolean $isNeedFinishActivity;
    final /* synthetic */ AppLinkApiImpl $smsAppLinkApiImpl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppLinkUtils$Companion$appLinkRouter$1(BaseActivity baseActivity, boolean z, AppLinkApiImpl appLinkApiImpl, String str, AnalyticsHelper analyticsHelper, Continuation continuation) {
        super(2, continuation);
        this.$activity = baseActivity;
        this.$isNeedFinishActivity = z;
        this.$smsAppLinkApiImpl = appLinkApiImpl;
        this.$appLinkUrl = str;
        this.$analyticsHelper = analyticsHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppLinkUtils$Companion$appLinkRouter$1(this.$activity, this.$isNeedFinishActivity, this.$smsAppLinkApiImpl, this.$appLinkUrl, this.$analyticsHelper, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppLinkUtils$Companion$appLinkRouter$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        DeepLinkData data;
        String routerPath;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AppLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1 appLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1 = new AppLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1(this.$smsAppLinkApiImpl, this.$appLinkUrl, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, appLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DeepLinkResponse deepLinkResponse = (DeepLinkResponse) obj;
            if (deepLinkResponse.isSuccess() && (data = deepLinkResponse.getData()) != null && (routerPath = data.getRouterPath()) != null) {
                AnalyticsHelper analyticsHelper = this.$analyticsHelper;
                ComponentActivity componentActivity = this.$activity;
                String str = this.$appLinkUrl;
                if (analyticsHelper != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(AppLinkAnalyticsConstants.PROPERTY_SHORT_LINK, str);
                    String linkName = deepLinkResponse.getData().getLinkName();
                    String str2 = "";
                    if (linkName == null) {
                        linkName = "";
                    }
                    linkedHashMap.put(AppLinkAnalyticsConstants.PROPERTY_DEEPLINK_NAME, linkName);
                    linkedHashMap.put(AppLinkAnalyticsConstants.PROPERTY_DEEPLINK_PREFIX, AppLinkUtils.INSTANCE.getTrackDeeplinkPrefix(str));
                    String channel = deepLinkResponse.getData().getChannel();
                    if (channel != null) {
                        str2 = channel;
                    }
                    linkedHashMap.put(AppLinkAnalyticsConstants.PROPERTY_DEEPLINK_CHANNEL, str2);
                    linkedHashMap.put(AppLinkAnalyticsConstants.PROPERTY_DEEPLINK_ROUTER, routerPath);
                    Unit unit = Unit.INSTANCE;
                    analyticsHelper.trackEvent(AppLinkAnalyticsConstants.EVENT_APP_DEEPLINK_LAUNCH, linkedHashMap);
                }
                AppLinkUtils.Companion companion = AppLinkUtils.INSTANCE;
                Uri uri = Uri.parse(Uri.decode(routerPath));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                companion.handleAppLinkFlow(componentActivity, uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            AppLinkUtils.INSTANCE.finishActivity(this.$activity, this.$isNeedFinishActivity);
        }
        return Unit.INSTANCE;
    }
}
