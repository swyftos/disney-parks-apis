package jp.tokyodisneyresort.portalapp.ui.fcm;

import D8.PortalFirebaseMessagingScreen;
import U7.C1936n;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import androidx.core.app.k;
import com.braze.push.BrazeFirebaseMessagingService;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.U;
import java.text.ParseException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.Z4;
import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.main.PortalActivity;
import jp.tokyodisneyresort.portalapp.utils.C1278e0;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.q;
import p070x8.C1797n3;
import v7.f;

/* JADX INFO: compiled from: PortalFirebaseMessagingService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010(\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001b\u0010\"\u0012\u0004\b'\u0010\u0003\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010*¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/PortalFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "Lcom/google/firebase/messaging/U;", "remoteMessage", "Lza/G;", "f", "(Lcom/google/firebase/messaging/U;)V", "e", "onCreate", "onMessageReceived", "", "token", "onNewToken", "(Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;", "getStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;)V", "storeWrapper", "Lx8/n3;", "b", "Lx8/n3;", "c", "()Lx8/n3;", "setActionCreator", "(Lx8/n3;)V", "actionCreator", "Lw8/q;", "LD8/I;", "Lw8/q;", "d", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Ljp/tokyodisneyresort/portalapp/ui/fcm/a;", "Ljp/tokyodisneyresort/portalapp/ui/fcm/a;", "pushNotificationConverter", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PortalFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @o7.a
    public PortalFirebaseMessagingStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public C1797n3 actionCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public q<PortalFirebaseMessagingScreen> asyncDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final a pushNotificationConverter = new a();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x0111  */
    /* JADX WARN: Code duplicated, block: B:43:0x011a  */
    /* JADX WARN: Code duplicated, block: B:45:0x011f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0125  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:56:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0189  */
    /* JADX WARN: Code duplicated, block: B:73:0x018e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0194  */
    /* JADX WARN: Code duplicated, block: B:77:0x01aa  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void e(U remoteMessage) throws ParseException {
        Intent intent;
        Intent intent2;
        Object systemService = getSystemService("notification");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        C1278e0.a.a(notificationManager);
        Map<String, String> mapH = remoteMessage.h();
        C1346t.e(mapH, "getData(...)");
        int iHashCode = UUID.randomUUID().hashCode();
        String strE = a.e(this.pushNotificationConverter, this, mapH, null, 4, null);
        String strB = this.pushNotificationConverter.b(this, mapH, a.Companion.EnumC0114a.BACKGROUND);
        k.e eVarA = new k.e(this, "default").l(strE).k(strB).C(new k.c().a(strB)).f(true).A(R.drawable.notification_icon);
        C1346t.e(eVarA, "setSmallIcon(...)");
        String str = mapH.get("subject");
        if (str != null) {
            String str2 = "";
            switch (str) {
                case "FUTURE_MULTI_ASSIGN":
                    String str3 = mapH.get("subject");
                    if (C1346t.a(str3, "FUTURE_MULTI_ASSIGN")) {
                        str2 = "multiExperience_assign";
                    } else if (C1346t.a(str3, "FUTURE_MULTI_UNASSIGN")) {
                        str2 = "multiExperience_assignCancel";
                    }
                    String str4 = str2;
                    intent2 = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent2.putExtra("key_future_multi_notification_flag", true);
                    intent2.putExtra("key_analytics_label", str4);
                    intent = intent2;
                    break;
                case "FUTURE_FASTPASS_UPGRADE":
                    intent = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent.putExtra("key_fastpass_upgrade_message", strB);
                    intent.putExtra("key_analytics_label", "standbypass_upgrade");
                    break;
                case "GROUP_LEAVE":
                    String str5 = mapH.get("subject");
                    if (str5 != null) {
                        int iHashCode2 = str5.hashCode();
                        if (iHashCode2 != -130796361) {
                            if (iHashCode2 != 1796846346) {
                                if (iHashCode2 == 1986308689 && str5.equals("GROUP_DISSOLVE")) {
                                    str2 = "partygroup_deleted";
                                }
                            } else if (str5.equals("GROUP_JOIN")) {
                                str2 = "partygroup_memberJoined";
                            }
                        } else if (str5.equals("GROUP_LEAVE")) {
                            str2 = "partygroup_memberLeaved";
                        }
                    }
                    String str6 = str2;
                    intent2 = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent2.putExtra("key_experience_share_notification_flag", true);
                    intent2.putExtra("key_analytics_label", str6);
                    intent = intent2;
                    break;
                case "UNASSIGN":
                    intent = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent.putExtra("key_push_flag", true);
                    break;
                case "FUTURE_MULTI_UNASSIGN":
                    String str7 = mapH.get("subject");
                    if (C1346t.a(str7, "FUTURE_MULTI_ASSIGN")) {
                        str2 = "multiExperience_assign";
                    } else if (C1346t.a(str7, "FUTURE_MULTI_UNASSIGN")) {
                        str2 = "multiExperience_assignCancel";
                    }
                    String str8 = str2;
                    intent2 = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent2.putExtra("key_future_multi_notification_flag", true);
                    intent2.putExtra("key_analytics_label", str8);
                    intent = intent2;
                    break;
                case "FASTPASS_UPGRADE":
                case "TODAY_FASTPASS_UPGRADE":
                    intent = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent.putExtra("key_fastpass_upgrade_message", strB);
                    intent.putExtra("key_analytics_label", "standbypass_upgrade");
                    break;
                case "MOBILE_ORDER":
                    intent = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent.putExtra("key_mobile_order_notification_flag", true);
                    String str9 = mapH.get("orderId");
                    if (str9 == null) {
                        str9 = "";
                    }
                    intent.putExtra("orderId", str9);
                    break;
                case "GROUP_JOIN":
                    String str10 = mapH.get("subject");
                    if (str10 != null) {
                        int iHashCode3 = str10.hashCode();
                        if (iHashCode3 != -130796361) {
                            if (iHashCode3 != 1796846346) {
                                if (iHashCode3 == 1986308689 && str10.equals("GROUP_DISSOLVE")) {
                                    str2 = "partygroup_deleted";
                                }
                            } else if (str10.equals("GROUP_JOIN")) {
                                str2 = "partygroup_memberJoined";
                            }
                        } else if (str10.equals("GROUP_LEAVE")) {
                            str2 = "partygroup_memberLeaved";
                        }
                    }
                    String str11 = str2;
                    intent2 = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent2.putExtra("key_experience_share_notification_flag", true);
                    intent2.putExtra("key_analytics_label", str11);
                    intent = intent2;
                    break;
                case "ASSIGN":
                    intent = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent.putExtra("key_push_flag", true);
                    break;
                case "GROUP_DISSOLVE":
                    String str12 = mapH.get("subject");
                    if (str12 != null) {
                        int iHashCode4 = str12.hashCode();
                        if (iHashCode4 != -130796361) {
                            if (iHashCode4 != 1796846346) {
                                if (iHashCode4 == 1986308689 && str12.equals("GROUP_DISSOLVE")) {
                                    str2 = "partygroup_deleted";
                                }
                            } else if (str12.equals("GROUP_JOIN")) {
                                str2 = "partygroup_memberJoined";
                            }
                        } else if (str12.equals("GROUP_LEAVE")) {
                            str2 = "partygroup_memberLeaved";
                        }
                    }
                    String str13 = str2;
                    intent2 = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent2.putExtra("key_experience_share_notification_flag", true);
                    intent2.putExtra("key_analytics_label", str13);
                    intent = intent2;
                    break;
                default:
                    intent = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
                    intent.putExtra("key_online_check_in_receipt_no", mapH.get("receiptNo"));
                    intent.putExtra("key_online_check_in_hotel_code", mapH.get("hotelCode"));
                    intent.putExtra("key_push_flag", true);
                    intent.putExtra("key_analytics_label", "online_checkIn");
                    break;
            }
        } else {
            intent = new Intent(getApplicationContext(), (Class<?>) PortalActivity.class);
            intent.putExtra("key_online_check_in_receipt_no", mapH.get("receiptNo"));
            intent.putExtra("key_online_check_in_hotel_code", mapH.get("hotelCode"));
            intent.putExtra("key_push_flag", true);
            intent.putExtra("key_analytics_label", "online_checkIn");
        }
        intent.putExtra("key_from_notification", "key_from_notification");
        eVarA.j(PendingIntent.getActivity(getApplicationContext(), iHashCode, intent, 67108864));
        notificationManager.notify(iHashCode, eVarA.c());
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5 A[PHI: r1
  0x00f5: PHI (r1v11 ??) = (r1v30 ??), (r1v31 ??), (r1v32 ??) binds: [B:61:0x00f3, B:39:0x008f, B:36:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0115 A[PHI: r1
  0x0115: PHI (r1v8 ??) = (r1v33 ??), (r1v34 ??) binds: [B:64:0x0112, B:42:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService] */
    /* JADX WARN: Type inference failed for: r7v1, types: [jp.tokyodisneyresort.portalapp.ui.fcm.OnlineCheckInService$a] */
    /* JADX WARN: Type inference failed for: r7v28, types: [jp.tokyodisneyresort.portalapp.ui.fcm.a] */
    /* JADX WARN: Type inference failed for: r7v32, types: [jp.tokyodisneyresort.portalapp.ui.fcm.a] */
    /* JADX WARN: Type inference failed for: r8v12, types: [jp.tokyodisneyresort.portalapp.ui.fcm.FutureMultiMessageService$a] */
    /* JADX WARN: Type inference failed for: r8v13, types: [jp.tokyodisneyresort.portalapp.ui.fcm.FastPassMessageService$a] */
    /* JADX WARN: Type inference failed for: r8v16, types: [jp.tokyodisneyresort.portalapp.ui.fcm.MobileOrderMessageService$a] */
    /* JADX WARN: Type inference failed for: r8v19, types: [jp.tokyodisneyresort.portalapp.ui.fcm.OnlineCheckInAssignService$a] */
    /* JADX WARN: Type inference failed for: r8v22, types: [jp.tokyodisneyresort.portalapp.ui.fcm.ExperienceShareMessageService$a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void f(U remoteMessage) {
        ?? r1;
        Intent intentA;
        ?? r2;
        ?? r3;
        ?? r4;
        ?? r5;
        ?? r6;
        Map mapH = remoteMessage.h();
        C1346t.e(mapH, "getData(...)");
        if (C1936n.w(this)) {
            String str = (String) mapH.get("subject");
            if (str != null) {
                switch (str.hashCode()) {
                    case -1429572655:
                        r1 = this;
                        r3 = r1;
                        if (str.equals("FUTURE_MULTI_ASSIGN")) {
                            String strE = a.e(r3.pushNotificationConverter, r3, mapH, null, 4, null);
                            intentA = FutureMultiMessageService.INSTANCE.a(r3, strE != null ? strE : "", a.c(r3.pushNotificationConverter, r3, mapH, null, 4, null));
                            r2 = r3;
                            break;
                        }
                        break;
                    case -344330970:
                        r1 = this;
                        r4 = r1;
                        if (str.equals("FUTURE_FASTPASS_UPGRADE")) {
                            String strC = a.c(r4.pushNotificationConverter, r4, mapH, null, 4, null);
                            Intent intentA2 = FastPassMessageService.INSTANCE.a(r4);
                            intentA2.putExtra("key_fastpass_message", strC);
                            intentA = intentA2;
                            r2 = r4;
                        }
                        break;
                    case -130796361:
                        r1 = this;
                        r6 = r1;
                        if (str.equals("GROUP_LEAVE")) {
                            String strE2 = a.e(r6.pushNotificationConverter, r6, mapH, null, 4, null);
                            intentA = ExperienceShareMessageService.INSTANCE.a(r6, strE2 != null ? strE2 : "", r6.pushNotificationConverter.b(r6, mapH, a.Companion.EnumC0114a.FOREGROUND));
                            r2 = r6;
                            break;
                        }
                        break;
                    case 260925640:
                        r1 = this;
                        r5 = r1;
                        if (str.equals("UNASSIGN")) {
                            String strE3 = a.e(r5.pushNotificationConverter, r5, mapH, null, 4, null);
                            intentA = OnlineCheckInAssignService.INSTANCE.a(r5, strE3 != null ? strE3 : "", r5.pushNotificationConverter.b(r5, mapH, a.Companion.EnumC0114a.FOREGROUND));
                            r2 = r5;
                            break;
                        }
                        break;
                    case 418395946:
                        r1 = this;
                        r3 = r1;
                        if (str.equals("FUTURE_MULTI_UNASSIGN")) {
                            String strE4 = a.e(r3.pushNotificationConverter, r3, mapH, null, 4, null);
                            intentA = FutureMultiMessageService.INSTANCE.a(r3, strE4 != null ? strE4 : "", a.c(r3.pushNotificationConverter, r3, mapH, null, 4, null));
                            r2 = r3;
                            break;
                        }
                        break;
                    case 564637226:
                        r1 = this;
                        r4 = r1;
                        if (str.equals("FASTPASS_UPGRADE")) {
                            String strC2 = a.c(r4.pushNotificationConverter, r4, mapH, null, 4, null);
                            Intent intentA3 = FastPassMessageService.INSTANCE.a(r4);
                            intentA3.putExtra("key_fastpass_message", strC2);
                            intentA = intentA3;
                            r2 = r4;
                            break;
                        }
                        break;
                    case 767389576:
                        r1 = this;
                        r4 = r1;
                        if (str.equals("TODAY_FASTPASS_UPGRADE")) {
                            String strC3 = a.c(r4.pushNotificationConverter, r4, mapH, null, 4, null);
                            Intent intentA4 = FastPassMessageService.INSTANCE.a(r4);
                            intentA4.putExtra("key_fastpass_message", strC3);
                            intentA = intentA4;
                            r2 = r4;
                            break;
                        }
                        break;
                    case 1157100881:
                        if (!str.equals("MOBILE_ORDER")) {
                            r1 = this;
                        } else {
                            ?? r8 = MobileOrderMessageService.INSTANCE;
                            ?? r7 = this;
                            String strE5 = a.e(this.pushNotificationConverter, r7, mapH, null, 4, null);
                            if (strE5 == null) {
                                strE5 = "";
                            }
                            String strC4 = a.c(r7.pushNotificationConverter, r7, mapH, null, 4, null);
                            if (strC4 == null) {
                                strC4 = "";
                            }
                            String str2 = (String) mapH.get("orderId");
                            intentA = r8.a(r7, strE5, strC4, str2 != null ? str2 : "");
                            r2 = r7;
                        }
                        break;
                    case 1796846346:
                        if (!str.equals("GROUP_JOIN")) {
                            r1 = this;
                        }
                        r6 = this;
                        String strE6 = a.e(r6.pushNotificationConverter, r6, mapH, null, 4, null);
                        intentA = ExperienceShareMessageService.INSTANCE.a(r6, strE6 != null ? strE6 : "", r6.pushNotificationConverter.b(r6, mapH, a.Companion.EnumC0114a.FOREGROUND));
                        r2 = r6;
                        break;
                    case 1940092143:
                        if (!str.equals("ASSIGN")) {
                            r1 = this;
                        } else {
                            r5 = this;
                            String strE7 = a.e(r5.pushNotificationConverter, r5, mapH, null, 4, null);
                            intentA = OnlineCheckInAssignService.INSTANCE.a(r5, strE7 != null ? strE7 : "", r5.pushNotificationConverter.b(r5, mapH, a.Companion.EnumC0114a.FOREGROUND));
                            r2 = r5;
                        }
                        break;
                    case 1986308689:
                        if (!str.equals("GROUP_DISSOLVE")) {
                            r1 = this;
                        }
                        r6 = this;
                        String strE8 = a.e(r6.pushNotificationConverter, r6, mapH, null, 4, null);
                        intentA = ExperienceShareMessageService.INSTANCE.a(r6, strE8 != null ? strE8 : "", r6.pushNotificationConverter.b(r6, mapH, a.Companion.EnumC0114a.FOREGROUND));
                        r2 = r6;
                        break;
                    default:
                        r1 = this;
                        break;
                }
                r2.startService(intentA);
            }
            r1 = this;
            intentA = OnlineCheckInService.INSTANCE.a(r1);
            intentA.putExtra("key_online_check_in_receipt_no", (String) mapH.get("receiptNo"));
            intentA.putExtra("key_online_check_in_hotel_code", (String) mapH.get("hotelCode"));
            r2 = r1;
            r2.startService(intentA);
        }
    }

    public final C1797n3 c() {
        C1797n3 c1797n3 = this.actionCreator;
        if (c1797n3 != null) {
            return c1797n3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<PortalFirebaseMessagingScreen> d() {
        q<PortalFirebaseMessagingScreen> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        y7.a.a.a(this).o(new Z4()).a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(U remoteMessage) throws ParseException {
        C1346t.f(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        if (BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage(this, remoteMessage)) {
            return;
        }
        Map mapH = remoteMessage.h();
        C1346t.e(mapH, "getData(...)");
        List listN = C1321q.n("FASTPASS_UPGRADE", "TODAY_FASTPASS_UPGRADE", "FUTURE_FASTPASS_UPGRADE");
        if (listN == null || !listN.isEmpty()) {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                if (C1346t.a((String) it.next(), mapH.get("subject"))) {
                    q.g(d(), new Ka.a[]{c().b()}, null, null, 6, null);
                    break;
                }
            }
        }
        if (O.a()) {
            f(remoteMessage);
        } else {
            e(remoteMessage);
        }
    }

    public void onNewToken(String token) {
        C1346t.f(token, "token");
        super.onNewToken(token);
        f.a.B0(token);
    }
}
