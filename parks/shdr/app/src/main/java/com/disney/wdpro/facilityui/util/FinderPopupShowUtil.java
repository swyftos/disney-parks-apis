package com.disney.wdpro.facilityui.util;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007JD\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012J&\u0010\u0013\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J.\u0010\u0014\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FinderPopupShowUtil;", "", "<init>", "()V", "notInParkToast", "", ActionFloatingViewItem.a, "Landroidx/fragment/app/FragmentActivity;", "showLocationPermissionMulanDialog", "context", "Landroid/content/Context;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "mapListView", "", "onCloseButtonClick", "Lkotlin/Function0;", "analyticsLocationPermissionPopUpViewTrackEvent", "analyticsLocationPermissionPopUpClickTrackEvent", "ctaName", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderPopupShowUtil {
    public static final FinderPopupShowUtil INSTANCE = new FinderPopupShowUtil();

    private FinderPopupShowUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void analyticsLocationPermissionPopUpClickTrackEvent(AnalyticsHelper analyticsHelper, FinderItem finderItem, String ctaName, String mapListView) {
        if (analyticsHelper == null || finderItem == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("screen_type", FinderAnalyticsConstants.INSTANCE.buildFinderCategory(finderItem.getType().getType()));
        map.put("page_name", "content/map");
        map.put("popup_name", FinderAnalyticsConstants.FINDER_POP_NAME_TEXT);
        map.put("popup_text", FinderAnalyticsConstants.FINDER_POP_TEXT);
        map.put("cta_name", ctaName);
        if (mapListView != null && mapListView.length() != 0) {
            map.put(FinderAnalyticsConstants.FINDER_CATEGORY_CLICK_STATE, mapListView);
        }
        analyticsHelper.trackEvent("popup_click", map);
    }

    private final void analyticsLocationPermissionPopUpViewTrackEvent(AnalyticsHelper analyticsHelper, FinderItem finderItem, String mapListView) {
        if (analyticsHelper == null || finderItem == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("screen_type", FinderAnalyticsConstants.INSTANCE.buildFinderCategory(finderItem.getType().getType()));
        map.put("page_name", "content/map");
        map.put("popup_name", FinderAnalyticsConstants.FINDER_POP_NAME_TEXT);
        map.put("popup_text", FinderAnalyticsConstants.FINDER_POP_TEXT);
        if (mapListView != null && mapListView.length() != 0) {
            map.put(FinderAnalyticsConstants.FINDER_CATEGORY_CLICK_STATE, mapListView);
        }
        analyticsHelper.trackEvent("popup_view", map);
    }

    public static /* synthetic */ void showLocationPermissionMulanDialog$default(FinderPopupShowUtil finderPopupShowUtil, Context context, AnalyticsHelper analyticsHelper, FinderItem finderItem, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            analyticsHelper = null;
        }
        if ((i & 4) != 0) {
            finderItem = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            function0 = null;
        }
        finderPopupShowUtil.showLocationPermissionMulanDialog(context, analyticsHelper, finderItem, str, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void notInParkToast(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MulanBanner.from(activity.getString(R.string.finder_map_not_in_park), FacilityConstantsKt.FACILITY_LOCATION_NOTICE, activity).setBannerType(MulanBanner.BannerType.WARNING).setAutoCancelTime(2000).show();
    }

    public final void showLocationPermissionMulanDialog(final Context context, final AnalyticsHelper analyticsHelper, final FinderItem finderItem, final String mapListView, final Function0 onCloseButtonClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.location_permission_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.location_permission_des);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new MulanBottomDialog.Builder(context).setMulanTitle(string).setMulanSpanMessage(new SpannableString(Html.fromHtml(string2, 0))).setCloseButtonVisibility(0).setMulanDynamicHeight(true).setMulanDialogDimAmount(0.6f).setPositiveButton(context.getString(R.string.location_permission_positive)).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.util.FinderPopupShowUtil.showLocationPermissionMulanDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCancelTextClick() {
                FinderPopupShowUtil.INSTANCE.analyticsLocationPermissionPopUpClickTrackEvent(analyticsHelper, finderItem, "later", mapListView);
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCloseButtonClick() {
                Function0 function0 = onCloseButtonClick;
                if (function0 != null) {
                    function0.mo3339invoke();
                }
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                Utils.goToSettingPage(context);
                FinderPopupShowUtil.INSTANCE.analyticsLocationPermissionPopUpClickTrackEvent(analyticsHelper, finderItem, "go_to_setting", mapListView);
            }
        }).show();
        analyticsLocationPermissionPopUpViewTrackEvent(analyticsHelper, finderItem, mapListView);
    }
}
