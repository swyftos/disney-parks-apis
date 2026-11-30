package com.disney.wdpro.ma.orion.ui.before_we_get_started.helper;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelper;", "", "handleDeepLink", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "maItinerary", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "(Landroid/content/Context;Landroid/net/Uri;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionBeforeWeGetStartedHelper {
    @Nullable
    Object handleDeepLink(@NotNull Context context, @Nullable Uri uri, @NotNull MAItinerary mAItinerary, @NotNull Continuation<? super Result<? extends IntentNavigationEntry>> continuation);
}
