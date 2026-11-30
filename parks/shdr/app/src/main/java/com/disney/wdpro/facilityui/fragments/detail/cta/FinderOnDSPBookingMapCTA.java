package com.disney.wdpro.facilityui.fragments.detail.cta;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.activities.DetailMapType;
import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.CallToAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/cta/FinderOnDSPBookingMapCTA;", "Lcom/disney/wdpro/support/views/CallToAction;", "context", "Landroid/content/Context;", "finderDetailModel", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;)V", "getContext", "()Landroid/content/Context;", "getFinderDetailModel", "()Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "iconStringResource", "", "textResource", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderOnDSPBookingMapCTA extends CallToAction {
    private final Context context;
    private final FinderDetailModel finderDetailModel;

    public FinderOnDSPBookingMapCTA(Context context, FinderDetailModel finderDetailModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(finderDetailModel, "finderDetailModel");
        this.context = context;
        this.finderDetailModel = finderDetailModel;
    }

    public final Context getContext() {
        return this.context;
    }

    public final FinderDetailModel getFinderDetailModel() {
        return this.finderDetailModel;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: getNavigationEntry */
    public NavigationEntry getNavigation() {
        return ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailMapActivity.INSTANCE.createIntent(this.context, this.finderDetailModel, DetailMapType.DSP, false)).withAnimations(new SlidingFromRightAnimation())).clearTop().build();
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int iconStringResource() {
        return R.string.icon_maps;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: textResource */
    public int getTxt() {
        return com.disney.wdpro.facilityui.R.string.finder_detail_find_on_map;
    }
}
