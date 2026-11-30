package com.disney.wdpro.dine.util;

import android.content.Context;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.service.manager.cms.CMSResponse;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/util/DownForMaintenanceContentHelper;", "", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/service/model/dining/BookingEnvironment;", "bookingEnvironment", "<init>", "(Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/service/model/dining/BookingEnvironment;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dine/service/manager/cms/CMSResponse;", "cmsResponse", "", "getErrorTitle", "(Landroid/content/Context;Lcom/disney/wdpro/dine/service/manager/cms/CMSResponse;)Ljava/lang/String;", "getErrorMessage", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/service/model/dining/BookingEnvironment;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DownForMaintenanceContentHelper {

    @NotNull
    public static final String DOWN_FOR_MAINTENANCE_ICON_URL = "https://cdn1.parksmedia.wdprapps.disney.com/dam/global/loading/Dante_DFM.png";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final BookingEnvironment bookingEnvironment;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DestinationCode.values().length];
            try {
                iArr[DestinationCode.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DestinationCode.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DownForMaintenanceContentHelper(@NotNull DineConfiguration dineConfiguration, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull BookingEnvironment bookingEnvironment) {
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(bookingEnvironment, "bookingEnvironment");
        this.dineConfiguration = dineConfiguration;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.bookingEnvironment = bookingEnvironment;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[PHI: r9
  0x0053: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v6 java.lang.String) binds: [B:21:0x0065, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public final String getErrorMessage(@NotNull Context context, @Nullable CMSResponse cmsResponse) {
        int i;
        String wdwDownForMaintenanceGlobalErrorMessage;
        String dlrDownForMaintenanceGlobalErrorMessage;
        String string;
        String wdwDownForMaintenanceMobileErrorMessage;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableDineBooking"), Boolean.TRUE) || this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineBooking"), false)) {
            DestinationCode destinationCode = this.dineConfiguration.getDestinationCode();
            i = destinationCode != null ? WhenMappings.$EnumSwitchMapping$0[destinationCode.ordinal()] : -1;
            if (i == 1) {
                if (cmsResponse != null && (wdwDownForMaintenanceGlobalErrorMessage = cmsResponse.getWdwDownForMaintenanceGlobalErrorMessage()) != null) {
                    return wdwDownForMaintenanceGlobalErrorMessage;
                }
                String string2 = context.getString(R.string.dine_message_down_screen_global);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            if (i != 2) {
                String string3 = context.getString(R.string.dine_message_down_screen_global);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            if (cmsResponse != null && (dlrDownForMaintenanceGlobalErrorMessage = cmsResponse.getDlrDownForMaintenanceGlobalErrorMessage()) != null) {
                return dlrDownForMaintenanceGlobalErrorMessage;
            }
            String string4 = context.getString(R.string.dine_message_down_screen_global);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        DestinationCode destinationCode2 = this.dineConfiguration.getDestinationCode();
        i = destinationCode2 != null ? WhenMappings.$EnumSwitchMapping$0[destinationCode2.ordinal()] : -1;
        if (i != 1) {
            if (i != 2) {
                string = context.getString(R.string.dine_message_down_screen_mobile);
                Intrinsics.checkNotNull(string);
            } else if (cmsResponse == null || (wdwDownForMaintenanceMobileErrorMessage = cmsResponse.getDlrDownForMaintenanceMobileErrorMessage()) == null) {
                string = context.getString(R.string.dine_message_down_screen_mobile);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = wdwDownForMaintenanceMobileErrorMessage;
            }
        } else if (cmsResponse == null || (wdwDownForMaintenanceMobileErrorMessage = cmsResponse.getWdwDownForMaintenanceMobileErrorMessage()) == null) {
            string = context.getString(R.string.dine_message_down_screen_mobile);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = wdwDownForMaintenanceMobileErrorMessage;
        }
        return string + StringUtils.NEW_LINE + this.bookingEnvironment.getItineraryServiceBaseUrl() + "/dining/";
    }

    @NotNull
    public final String getErrorTitle(@NotNull Context context, @Nullable CMSResponse cmsResponse) {
        int i;
        String wdwDownForMaintenanceGlobalErrorTitle;
        String dlrDownForMaintenanceGlobalErrorTitle;
        String wdwDownForMaintenanceMobileErrorTitle;
        String dlrDownForMaintenanceMobileErrorTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableDineBooking"), Boolean.TRUE) || this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineBooking"), false)) {
            DestinationCode destinationCode = this.dineConfiguration.getDestinationCode();
            i = destinationCode != null ? WhenMappings.$EnumSwitchMapping$0[destinationCode.ordinal()] : -1;
            if (i == 1) {
                if (cmsResponse != null && (wdwDownForMaintenanceGlobalErrorTitle = cmsResponse.getWdwDownForMaintenanceGlobalErrorTitle()) != null) {
                    return wdwDownForMaintenanceGlobalErrorTitle;
                }
                String string = context.getString(R.string.dine_title_down_screen_global);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (i != 2) {
                String string2 = context.getString(R.string.dine_title_down_screen_global);
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            if (cmsResponse != null && (dlrDownForMaintenanceGlobalErrorTitle = cmsResponse.getDlrDownForMaintenanceGlobalErrorTitle()) != null) {
                return dlrDownForMaintenanceGlobalErrorTitle;
            }
            String string3 = context.getString(R.string.dine_title_down_screen_global);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        DestinationCode destinationCode2 = this.dineConfiguration.getDestinationCode();
        i = destinationCode2 != null ? WhenMappings.$EnumSwitchMapping$0[destinationCode2.ordinal()] : -1;
        if (i == 1) {
            if (cmsResponse != null && (wdwDownForMaintenanceMobileErrorTitle = cmsResponse.getWdwDownForMaintenanceMobileErrorTitle()) != null) {
                return wdwDownForMaintenanceMobileErrorTitle;
            }
            String string4 = context.getString(R.string.dine_title_down_screen_mobile);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (i != 2) {
            String string5 = context.getString(R.string.dine_title_down_screen_mobile);
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        if (cmsResponse != null && (dlrDownForMaintenanceMobileErrorTitle = cmsResponse.getDlrDownForMaintenanceMobileErrorTitle()) != null) {
            return dlrDownForMaintenanceMobileErrorTitle;
        }
        String string6 = context.getString(R.string.dine_title_down_screen_mobile);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }
}
