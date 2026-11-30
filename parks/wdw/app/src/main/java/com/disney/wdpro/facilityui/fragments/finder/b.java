package com.disney.wdpro.facilityui.fragments.finder;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.o2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jy\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/b;", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "<init>", "()V", "Landroid/content/Context;", "context", "Lgp/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "", "hideLocationRelatedArea", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "locationSource", "", "facilityName", "withFoundationTransition", "deepLinkContext", "entitlementId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hideCtas", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "b", "(Landroid/content/Context;Lgp/x;ZLgp/q;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements d {
    @Override // com.disney.wdpro.facilityui.fragments.finder.d
    @NotNull
    public IntentNavigationEntry b(@NotNull Context context, @NotNull gp.x facility, boolean hideLocationRelatedArea, @NotNull gp.q facilityFilter, int locationSource, @Nullable String facilityName, boolean withFoundationTransition, @Nullable String deepLinkContext, @Nullable String entitlementId, @Nullable ArrayList<String> hideCtas) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        Intrinsics.checkNotNullParameter(facilityFilter, com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER);
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(FinderDetailsActivity.Companion.n(FinderDetailsActivity.INSTANCE, context, facility, hideLocationRelatedArea, facilityFilter, locationSource, null, facilityName, null, null, null, deepLinkContext, entitlementId, hideCtas, 800, null));
        if (entitlementId != null && entitlementId.length() != 0) {
            bVar.v(FinderDetailsActivity.MA_DETAIL_REQUEST_CODE);
        }
        if (withFoundationTransition) {
            bVar.x(k2.tabContainer, context.getString(o2.foundationTransitionName));
        }
        IntentNavigationEntry intentNavigationEntryM = bVar.m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }
}
