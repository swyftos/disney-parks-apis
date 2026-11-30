package com.disney.wdpro.digital_key_core.utils;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import com.disney.wdpro.digital_key_core.services.ActivationService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SilentPushUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/SilentPushUtils;", "", "()V", "respondToSilentActivationNotification", "", "context", "Landroid/content/Context;", "currentReservation", "Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "respondToSilentDeactivationNotification", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SilentPushUtils {
    public static final String FACILITY_ID = "facilityId";
    public static final String RESERVATION_NUMBER = "reservationNumber";
    public static final String SWID = "swid";

    @Inject
    public SilentPushUtils() {
    }

    public final void respondToSilentActivationNotification(Context context, ResortReservation currentReservation) {
        Intrinsics.checkNotNullParameter(context, "context");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("reservationNumber", currentReservation != null ? currentReservation.getReservationNumber() : null);
        persistableBundle.putString("facilityId", currentReservation != null ? currentReservation.getFacilityId() : null);
        persistableBundle.putString("swid", currentReservation != null ? currentReservation.getUserSwid() : null);
        Object systemService = context.getSystemService("jobscheduler");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        ((JobScheduler) systemService).schedule(new JobInfo.Builder(ActivationService.ACTIVATION_JOB_ID, new ComponentName(context, (Class<?>) ActivationService.class)).setRequiredNetworkType(1).setPersisted(true).setExtras(persistableBundle).build());
    }

    public final void respondToSilentDeactivationNotification(Context context, ResortReservation currentReservation) {
        Intrinsics.checkNotNullParameter(context, "context");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("reservationNumber", currentReservation != null ? currentReservation.getReservationNumber() : null);
        persistableBundle.putString("facilityId", currentReservation != null ? currentReservation.getFacilityId() : null);
        persistableBundle.putString("swid", currentReservation != null ? currentReservation.getUserSwid() : null);
        Object systemService = context.getSystemService("jobscheduler");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        ((JobScheduler) systemService).schedule(new JobInfo.Builder(ActivationService.DEACTIVATION_JOB_ID, new ComponentName(context, (Class<?>) ActivationService.class)).setRequiredNetworkType(1).setPersisted(true).setExtras(persistableBundle).build());
    }
}
