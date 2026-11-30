package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.anim.f;
import com.disney.wdpro.support.views.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/DigitalKeyCTA;", "Lcom/disney/wdpro/support/views/j;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortAnalyticsUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "", "iconStringResource", "()I", "textResource", "", "text", "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DigitalKeyCTA extends j {

    @NotNull
    private final Context context;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    @Nullable
    private final ResortItem resortItem;

    public DigitalKeyCTA(@NotNull Context context, @Nullable ResortItem resortItem, @NotNull ResortAnalyticsUtils resortAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        this.context = context;
        this.resortItem = resortItem;
        this.resortAnalyticsUtils = resortAnalyticsUtils;
    }

    @NotNull
    public NavigationEntry<?> getNavigationEntry() {
        this.resortAnalyticsUtils.trackDigitalKeyCTAButton(this.resortItem, "ResortDetail", "UnlockDoor");
        ResortItem resortItem = this.resortItem;
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(BaseUnlockActivity.createIntentForDigitalKey(this.context, resortItem != null ? resortItem.getReservationNumber() : null)).withAnimations(new f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    public int iconStringResource() {
        return R.string.icon_digital_key;
    }

    @Nullable
    public String text(@Nullable Context context) {
        return GlueTextUtilKt.asEServicesGlueText(context != null ? context.getString(textResource()) : null);
    }

    public int textResource() {
        return R.string.unlock_door;
    }
}
