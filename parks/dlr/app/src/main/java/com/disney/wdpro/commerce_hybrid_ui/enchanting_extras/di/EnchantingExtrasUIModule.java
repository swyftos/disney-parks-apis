package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities.EnchantingExtrasActivity;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.commons.deeplink.n;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/di/EnchantingExtrasUIModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideEnchantingExtrasDeepLinks", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EnchantingExtrasUIModule {
    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideEnchantingExtrasDeepLinks$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(EnchantingExtrasActivity.INSTANCE.createIntent(context, EnchantingExtrasConstants.CONFIG_PAGE_ENTRYPOINT, uri.getQueryParameter("id"), uri.getQueryParameter("ageGroups"), uri.getQueryParameter("quantities"), uri.getQueryParameter(UniversalCheckoutHelper.MY_PLANS_URL_START_DATE_PARAMETER), uri.getQueryParameter("endDate"), uri.getQueryParameter("time"), uri.getQueryParameter("deeplink"))).w(d.STACK).m();
    }

    @Singleton
    @NotNull
    public final a0 provideEnchantingExtrasDeepLinks(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVar = new b();
        String link = n.LIST.getLink();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(EnchantingExtrasActivity.INSTANCE.createIntent(context, EnchantingExtrasConstants.LIST_PAGE_ENTRYPOINT)).w(d.STACK).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        bVar.register(link, intentNavigationEntryM);
        bVar.register(n.CONFIG.getLink(), new Function1() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di.a
            public final Object invoke(Object obj) {
                return EnchantingExtrasUIModule.provideEnchantingExtrasDeepLinks$lambda$0(context, (Uri) obj);
            }
        });
        return bVar;
    }
}
