package jp.tokyodisneyresort.portalapp.ui.fcm;

import U7.C1936n;
import android.content.Context;
import java.text.ParseException;
import java.util.Date;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;

/* JADX INFO: compiled from: PushNotificationConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ7\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/a;", "", "<init>", "()V", "", "", "data", "Lza/q;", "a", "(Ljava/util/Map;)Lza/q;", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fcm/a$a$a;", "displayType", "d", "(Landroid/content/Context;Ljava/util/Map;Ljp/tokyodisneyresort/portalapp/ui/fcm/a$a$a;)Ljava/lang/String;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a {
    private final q<String, String> a(Map<String, String> data) {
        String str = data.get("lastName");
        if (str == null) {
            str = "";
        }
        String str2 = data.get("firstName");
        return new q<>(str, str2 != null ? str2 : "");
    }

    public static /* synthetic */ String c(a aVar, Context context, Map map, Companion.EnumC0114a enumC0114a, int i, Object obj) {
        if ((i & 4) != 0) {
            enumC0114a = null;
        }
        return aVar.b(context, map, enumC0114a);
    }

    public static /* synthetic */ String e(a aVar, Context context, Map map, Companion.EnumC0114a enumC0114a, int i, Object obj) {
        if ((i & 4) != 0) {
            enumC0114a = null;
        }
        return aVar.d(context, map, enumC0114a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String b(Context context, Map<String, String> data, Companion.EnumC0114a displayType) throws ParseException {
        C1346t.f(context, "context");
        C1346t.f(data, "data");
        String str = data.get("loc-key");
        String strA = null;
        if (str != null) {
            switch (str.hashCode()) {
                case -1974341619:
                    if (str.equals("onlineCheckInGroupUnassign")) {
                        q<String, String> qVarA = a(data);
                        String strA2 = qVarA.a();
                        String strB = qVarA.b();
                        if (displayType == Companion.EnumC0114a.FOREGROUND) {
                            return (strA2.length() <= 0 && strB.length() <= 0) ? context.getString(R.string.push_notification_message_online_checkin_unassign_no_name) : context.getString(R.string.push_notification_message_online_checkin_unassign_message_foreground, strA2, strB);
                        }
                        return context.getString(R.string.push_notification_message_online_checkin_unassign_message_background);
                    }
                    break;
                case -1755935275:
                    if (str.equals("onlineCheckInSystemAttention")) {
                        return context.getString(R.string.push_notification_message_online_checkin_system_attention);
                    }
                    break;
                case -1581865531:
                    if (str.equals("futureMultiAssign")) {
                        if (displayType == Companion.EnumC0114a.BACKGROUND) {
                            return context.getString(R.string.push_notification_message_future_multi_assign_message_exclude_names);
                        }
                        return context.getString(R.string.push_notification_message_future_multi_assign_message_include_names, C1936n.o(context, data.get("lastName"), data.get("firstName"), false, false, 12, null));
                    }
                    break;
                case -1423321085:
                    if (str.equals("partyGroupJoin")) {
                        if (displayType != Companion.EnumC0114a.FOREGROUND) {
                            return context.getString(R.string.push_notification_message_experience_share_group_join_message_background);
                        }
                        String str2 = data.get("targetDate");
                        if (str2 != null) {
                            String string = context.getString(R.string.label_date_separated_by_hyphen);
                            C1346t.e(string, "getString(...)");
                            Date dateB = M.b(str2, string);
                            if (dateB != null) {
                                String string2 = context.getString(R.string.push_notification_message_experience_share_message_date_format);
                                C1346t.e(string2, "getString(...)");
                                strA = M.a(dateB, string2);
                            }
                        }
                        return context.getString(R.string.push_notification_message_experience_share_group_join_message_foreground, strA);
                    }
                    break;
                case -1171738882:
                    if (str.equals("partyGroupLeave")) {
                        if (displayType != Companion.EnumC0114a.FOREGROUND) {
                            return context.getString(R.string.push_notification_message_experience_share_group_leave_message_background);
                        }
                        String str3 = data.get("targetDate");
                        if (str3 != null) {
                            String string3 = context.getString(R.string.label_date_separated_by_hyphen);
                            C1346t.e(string3, "getString(...)");
                            Date dateB2 = M.b(str3, string3);
                            if (dateB2 != null) {
                                String string4 = context.getString(R.string.push_notification_message_experience_share_message_date_format);
                                C1346t.e(string4, "getString(...)");
                                strA = M.a(dateB2, string4);
                            }
                        }
                        return context.getString(R.string.push_notification_message_experience_share_group_leave_message_foreground, strA);
                    }
                    break;
                case -734004540:
                    if (str.equals("onlineCheckInSystemCheckIn")) {
                        return context.getString(R.string.push_notification_message_online_checkin_system_checkin);
                    }
                    break;
                case -573962892:
                    if (str.equals("onlineCheckInGroupAssign")) {
                        q<String, String> qVarA2 = a(data);
                        String strA3 = qVarA2.a();
                        String strB2 = qVarA2.b();
                        if (displayType == Companion.EnumC0114a.FOREGROUND) {
                            return (strA3.length() <= 0 && strB2.length() <= 0) ? context.getString(R.string.push_notification_message_online_checkin_assign_no_name) : context.getString(R.string.push_notification_message_online_checkin_assign_message_foreground, strA3, strB2);
                        }
                        return context.getString(R.string.push_notification_message_online_checkin_assign_message_background);
                    }
                    break;
                case -359241044:
                    if (str.equals("futureFastpassUpgrade")) {
                        return context.getString(R.string.push_notification_message_future_fastpass_upgrade);
                    }
                    break;
                case -54240620:
                    if (str.equals("onlineCheckInSystemRoomChange")) {
                        return context.getString(R.string.push_notification_message_online_checkin_system_room_change);
                    }
                    break;
                case 93831198:
                    if (str.equals("futureMultiUnassign")) {
                        if (displayType == Companion.EnumC0114a.BACKGROUND) {
                            return context.getString(R.string.push_notification_message_future_multi_unassign_message_exclude_names);
                        }
                        return context.getString(R.string.push_notification_message_future_multi_unassign_message_include_names, C1936n.o(context, data.get("lastName"), data.get("firstName"), false, false, 12, null));
                    }
                    break;
                case 609765691:
                    if (str.equals("onlineCheckInSystemDepartureChange")) {
                        return context.getString(R.string.push_notification_message_online_checkin_system_departure_change);
                    }
                    break;
                case 807169390:
                    if (str.equals("todayFastpassUpgrade")) {
                        return context.getString(R.string.push_notification_message_today_fastpass_upgrade);
                    }
                    break;
                case 931574474:
                    if (str.equals("partyGroupDissolve")) {
                        if (displayType != Companion.EnumC0114a.FOREGROUND) {
                            return context.getString(R.string.push_notification_message_experience_share_group_dissolve_message_background);
                        }
                        String str4 = data.get("targetDate");
                        if (str4 != null) {
                            String string5 = context.getString(R.string.label_date_separated_by_hyphen);
                            C1346t.e(string5, "getString(...)");
                            Date dateB3 = M.b(str4, string5);
                            if (dateB3 != null) {
                                String string6 = context.getString(R.string.push_notification_message_experience_share_message_date_format);
                                C1346t.e(string6, "getString(...)");
                                strA = M.a(dateB3, string6);
                            }
                        }
                        return context.getString(R.string.push_notification_message_experience_share_group_dissolve_message_foreground, strA);
                    }
                    break;
                case 1376313071:
                    if (str.equals("fastpassUpgrade")) {
                        return context.getString(R.string.push_notification_message_fastpass_upgrade);
                    }
                    break;
            }
        }
        if (C1346t.a(data.get("subject"), "MOBILE_ORDER")) {
            return data.get("body");
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String d(Context context, Map<String, String> data, Companion.EnumC0114a displayType) {
        C1346t.f(context, "context");
        C1346t.f(data, "data");
        String str = data.get("title-loc-key");
        if (str != null) {
            switch (str.hashCode()) {
                case -2089519804:
                    if (str.equals("onlineCheckInGroupAssignTitle")) {
                        return context.getString(R.string.push_notification_message_online_checkin_assign_title);
                    }
                    break;
                case -2027101163:
                    if (str.equals("partyGroupJoinTitle")) {
                        return context.getString(R.string.push_notification_message_experience_share_group_join_title);
                    }
                    break;
                case -1470321234:
                    if (str.equals("partyGroupDissolveTitle")) {
                        return context.getString(R.string.push_notification_message_experience_share_group_dissolve_title);
                    }
                    break;
                case -1153248038:
                    if (str.equals("futureMultiUnassignTitle")) {
                        return context.getString(R.string.push_notification_message_future_multi_unassign_title);
                    }
                    break;
                case -458989677:
                    if (str.equals("futureMultiAssignTitle")) {
                        return context.getString(R.string.push_notification_message_future_multi_assign_title);
                    }
                    break;
                case -429637045:
                    if (str.equals("onlineCheckInGroupUnassignTitle")) {
                        return context.getString(R.string.push_notification_message_online_checkin_unassign_title);
                    }
                    break;
                case 5517818:
                    if (str.equals("partyGroupLeaveTitle")) {
                        return context.getString(R.string.push_notification_message_experience_share_group_leave_title);
                    }
                    break;
            }
        }
        if (C1346t.a(data.get("subject"), "MOBILE_ORDER")) {
            return data.get("title");
        }
        return null;
    }
}
