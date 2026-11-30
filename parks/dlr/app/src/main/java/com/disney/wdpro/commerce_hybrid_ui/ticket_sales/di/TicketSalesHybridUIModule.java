package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.di;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConstants;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.support.anim.e;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/di/TicketSalesHybridUIModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideTicketSalesAndroidHybridDeepLinks", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridUIModule {
    @Singleton
    @NotNull
    public final a0 provideTicketSalesAndroidHybridDeepLinks(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVar = new b();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(TicketSalesHybridActivity.INSTANCE.createIntent(context, TicketSalesHybridConstants.TICKET_MODS_ENTRYPOINT)).w(d.STACK).withAnimations(new e()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        bVar.register(TicketSalesHybridConstants.CHANGE_TICKET_DEEP_LINK, intentNavigationEntryM);
        return bVar;
    }
}
