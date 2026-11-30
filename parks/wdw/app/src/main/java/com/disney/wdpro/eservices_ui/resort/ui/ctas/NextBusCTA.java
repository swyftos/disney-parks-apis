package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import android.content.Context;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.facilityui.fragments.o3;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.util.c0;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.views.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0015\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/NextBusCTA;", "Lcom/disney/wdpro/support/views/j;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/util/c0;", "nextBusAnalytics", "", "facilityId", "resortName", "", "navigatorContainerId", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/util/c0;Ljava/lang/String;Ljava/lang/String;I)V", "iconStringResource", "()I", "textResource", "text", "(Landroid/content/Context;)Ljava/lang/String;", "contentDescriptionResource", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "getIdentifier", "()Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/util/c0;", "Ljava/lang/String;", "I", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NextBusCTA extends j {

    @NotNull
    private final Context context;

    @NotNull
    private final String facilityId;
    private final int navigatorContainerId;

    @NotNull
    private final c0 nextBusAnalytics;

    @NotNull
    private final String resortName;

    public NextBusCTA(@NotNull Context context, @NotNull c0 c0Var, @NotNull String str, @NotNull String str2, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c0Var, "nextBusAnalytics");
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "resortName");
        this.context = context;
        this.nextBusAnalytics = c0Var;
        this.facilityId = str;
        this.resortName = str2;
        this.navigatorContainerId = i;
    }

    public int contentDescriptionResource() {
        return R.string.next_bus_cta_accessibility;
    }

    @NotNull
    public String getIdentifier() {
        return "nextbus";
    }

    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        this.nextBusAnalytics.f(this.resortName);
        return new FragmentNavigationEntry.b(o3.m0(this.facilityId)).o(this.navigatorContainerId).withAnimations(new g()).k();
    }

    public int iconStringResource() {
        return o2.icon_bus_schedule;
    }

    @Nullable
    public String text(@Nullable Context context) {
        return GlueTextUtilKt.asEServicesGlueText(context != null ? context.getString(textResource()) : null);
    }

    public int textResource() {
        return R.string.next_bus_cta_name;
    }
}
