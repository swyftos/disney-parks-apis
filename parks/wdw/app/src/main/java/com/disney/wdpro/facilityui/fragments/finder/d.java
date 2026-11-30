package com.disney.wdpro.facilityui.fragments.finder;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.looksery.sdk.touch.Gestures;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0083\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/d;", "", "Landroid/content/Context;", "context", "Lgp/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "", "hideLocationRelatedArea", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "locationSource", "", "facilityName", "withFoundationTransition", "deepLinkContext", "entitlementId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hideCtas", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "b", "(Landroid/content/Context;Lgp/x;ZLgp/q;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface d {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ IntentNavigationEntry c(d dVar, Context context, gp.x xVar, boolean z, gp.q qVar, int i, String str, boolean z2, String str2, String str3, ArrayList arrayList, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFacilityDetailsNavigationEntry");
        }
        if ((i2 & 32) != 0) {
            str = null;
        }
        if ((i2 & 64) != 0) {
            z2 = true;
        }
        if ((i2 & Gestures.TYPE_LONG_PRESS) != 0) {
            str2 = null;
        }
        if ((i2 & 256) != 0) {
            str3 = null;
        }
        if ((i2 & 512) != 0) {
            arrayList = new ArrayList();
        }
        return dVar.b(context, xVar, z, qVar, i, str, z2, str2, str3, arrayList);
    }

    @NotNull
    IntentNavigationEntry b(@NotNull Context context, @NotNull gp.x facility, boolean hideLocationRelatedArea, @NotNull gp.q facilityFilter, int locationSource, @Nullable String facilityName, boolean withFoundationTransition, @Nullable String deepLinkContext, @Nullable String entitlementId, @Nullable ArrayList<String> hideCtas);
}
