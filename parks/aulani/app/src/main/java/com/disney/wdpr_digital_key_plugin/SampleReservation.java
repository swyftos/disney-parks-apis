package com.disney.wdpr_digital_key_plugin;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.utils.DateUtils;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SampleReservation.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fBK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/SampleReservation;", "Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "email", "", "swid", "id", "startDateTime", "Ljava/util/Date;", "endDateTime", "facilityId", "guestServicesPhone", "isEligibleForDK", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Z)V", "Companion", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SampleReservation extends ResortReservation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SampleReservation(String str, String str2, String str3, Date date, Date date2, String str4, String str5, boolean z) {
        super(str, str2, str3, date, date2, str4, str5, z);
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(str2, "swid");
        Intrinsics.checkNotNullParameter(date, "startDateTime");
        Intrinsics.checkNotNullParameter(date2, "endDateTime");
        Intrinsics.checkNotNullParameter(str5, "guestServicesPhone");
    }

    /* JADX INFO: compiled from: SampleReservation.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/SampleReservation$Companion;", "", "<init>", "()V", "fromMap", "Lcom/disney/wdpr_digital_key_plugin/SampleReservation;", "reservationData", "", "", "userSessionData", "dateUtils", "Lcom/disney/wdpr_digital_key_plugin/utils/DateUtils;", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SampleReservation fromMap(Map<String, ? extends Object> reservationData, Map<String, ? extends Object> userSessionData, DateUtils dateUtils) {
            Intrinsics.checkNotNullParameter(dateUtils, "dateUtils");
            Object obj = userSessionData != null ? userSessionData.get("email") : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = userSessionData.get("swid");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            Object obj3 = reservationData != null ? reservationData.get("reservationNumber") : null;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj3;
            Object obj4 = reservationData.get("isEligibleForDK");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
            Object obj5 = reservationData.get("startDate");
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj5;
            Object obj6 = reservationData.get("endDate");
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj6;
            Object obj7 = reservationData != null ? reservationData.get("facilityId") : null;
            String str6 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = reservationData != null ? reservationData.get("guestServicesPhone") : null;
            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
            return new SampleReservation(str, str2, str3, dateUtils.getServerFormattedDate(str4), dateUtils.getServerFormattedDate(str5), str6, (String) obj8, zBooleanValue);
        }
    }
}
