package com.disney.wdpro.reservation_mods.cta;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.reservation_mods.R;
import com.disney.wdpro.reservation_mods.activity.CancelReservationActivity;
import com.disney.wdpro.reservation_mods.utils.CancelReservationAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.anim.f;
import com.disney.wdpro.support.views.j;

/* JADX INFO: loaded from: classes26.dex */
public class CancelReservationCTA extends j {
    public static int cancelReservationRequestCode = 258;
    private CancelReservationAnalyticsUtils analyticsUtils;
    private Context context;
    private ResortItem resortItem;

    public interface ExternalRequestCodePlugin {
        default int getCancelReservationRequestCode() {
            return CancelReservationCTA.cancelReservationRequestCode;
        }

        default void setCancelReservationRequestCode(int i) {
            CancelReservationCTA.cancelReservationRequestCode = i;
        }
    }

    public CancelReservationCTA(Context context, CancelReservationAnalyticsUtils cancelReservationAnalyticsUtils, ResortItem resortItem) {
        this.context = context;
        this.analyticsUtils = cancelReservationAnalyticsUtils;
        this.resortItem = resortItem;
    }

    public NavigationEntry getNavigationEntry() {
        this.analyticsUtils.trackCancelReservationCTAButtonTap(this.resortItem);
        return new IntentNavigationEntry.b(CancelReservationActivity.createIntentForCancelRoom(this.context, this.resortItem)).withLoginCheck().v(cancelReservationRequestCode).withAnimations(new f()).m();
    }

    public int iconStringResource() {
        return R.string.icon_close_button;
    }

    public int textResource() {
        return R.string.cancel_reservation_cta_name;
    }
}
