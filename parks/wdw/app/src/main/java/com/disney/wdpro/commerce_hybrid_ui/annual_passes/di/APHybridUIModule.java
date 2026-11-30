package com.disney.wdpro.commerce_hybrid_ui.annual_passes.di;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.config.APHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.support.anim.f;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/di/APHybridUIModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/c0;", "provideAPHybridDeepLinks", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/c0;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class APHybridUIModule {
    @Singleton
    @NotNull
    public final c0 provideAPHybridDeepLinks(@Nullable Context context) {
        b bVar = new b();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(APHybridActivity.INSTANCE.createIntent(context, HybridUtilities.ENTRY_POINT_AP_UPGRADES_UPLIFT)).w(d.STACK).withAnimations(new f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        bVar.register(APHybridConstants.UPGRADE_AP_DEEP_LINK, intentNavigationEntryM);
        return bVar;
    }
}
