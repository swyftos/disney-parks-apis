package com.disney.wdpro.mmdp.navigation;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.commons.deeplink.k;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.foundation.MmdpFoundationFlowActivity;
import com.disney.wdpro.mmdp.navigation.MmdpDigitalPassDeepLinkModule;
import com.disney.wdpro.mmdp.stack.MmdpStackFlowActivity;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/navigation/MmdpDigitalPassDeepLinkModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getEnrollNavigationEntry", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getFoundationNavigationEntry", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "isDigitalPassEnabledForAppVersion", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideDigitalPassDeepLink$mmdp_lib_release", "(Landroid/content/Context;Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;)Lcom/disney/wdpro/commons/deeplink/a0;", "provideDigitalPassDeepLink", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDigitalPassDeepLinkModule {
    private final IntentNavigationEntry getEnrollNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MmdpStackFlowActivity.Companion.createIntent$default(MmdpStackFlowActivity.INSTANCE, context, false, null, 6, null)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getFoundationNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MmdpFoundationFlowActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDigitalPassDeepLink$lambda$0$0(MmdpDigitalPassDeepLinkModule mmdpDigitalPassDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return mmdpDigitalPassDeepLinkModule.getEnrollNavigationEntry(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDigitalPassDeepLink$lambda$0$1(MmdpDigitalPassDeepLinkModule mmdpDigitalPassDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return mmdpDigitalPassDeepLinkModule.getFoundationNavigationEntry(context);
    }

    @Singleton
    @NotNull
    public final a0 provideDigitalPassDeepLink$mmdp_lib_release(@NotNull final Context context, @NotNull MmdpIsDigitalPassEnabledForAppVersionUseCase isDigitalPassEnabledForAppVersion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isDigitalPassEnabledForAppVersion, "isDigitalPassEnabledForAppVersion");
        if (!isDigitalPassEnabledForAppVersion.invoke()) {
            return new b();
        }
        b bVar = new b();
        bVar.register(k.ENROLLMENT.getLink(), new Function1() { // from class: n20.a
            public final Object invoke(Object obj) {
                return MmdpDigitalPassDeepLinkModule.provideDigitalPassDeepLink$lambda$0$0(this.a, context, (Uri) obj);
            }
        });
        bVar.register(k.FOUNDATION.getLink(), new Function1() { // from class: n20.b
            public final Object invoke(Object obj) {
                return MmdpDigitalPassDeepLinkModule.provideDigitalPassDeepLink$lambda$0$1(this.a, context, (Uri) obj);
            }
        });
        return bVar;
    }
}
