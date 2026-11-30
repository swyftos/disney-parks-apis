package com.disney.wdpro.facilityui.fragments.finder;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/a;", "Lcom/disney/wdpro/facilityui/fragments/finder/c;", "<init>", "()V", "Landroid/content/Context;", "context", "Lro/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "", "facilityName", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "a", "(Landroid/content/Context;Lro/x;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements c {
    @Override // com.disney.wdpro.facilityui.fragments.finder.c
    @NotNull
    public IntentNavigationEntry a(@NotNull Context context, @NotNull ro.x facility, @Nullable String facilityName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(FinderDetailsActivity.INSTANCE.q(context, facility, facilityName)).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }
}
