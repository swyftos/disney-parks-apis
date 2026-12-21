package jp.tokyodisneyresort.portalapp.ui.fcm;

import C8.PortalFirebaseMessagingScreen;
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
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.di.modules.C3679b5;
import jp.tokyodisneyresort.portalapp.flux.stores.PortalFirebaseMessagingStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.main.PortalActivity;
import jp.tokyodisneyresort.portalapp.utils.C4373g0;
import jp.tokyodisneyresort.portalapp.utils.Q;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p283v8.r;
import p296w8.N3;
import p311xa.C5733n;

/* JADX INFO: compiled from: PortalFirebaseMessagingService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010(\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001b\u0010\"\u0012\u0004\b'\u0010\u0003\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010*¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/PortalFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "Lcom/google/firebase/messaging/U;", "remoteMessage", "Lza/G;", "f", "(Lcom/google/firebase/messaging/U;)V", "e", "onCreate", "onMessageReceived", "", "token", "onNewToken", "(Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;", "getStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PortalFirebaseMessagingStoreWrapper;)V", "storeWrapper", "Lw8/N3;", "b", "Lw8/N3;", "c", "()Lw8/N3;", "setActionCreator", "(Lw8/N3;)V", "actionCreator", "Lv8/r;", "LC8/J;", "Lv8/r;", "d", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Ljp/tokyodisneyresort/portalapp/ui/fcm/a;", "Ljp/tokyodisneyresort/portalapp/ui/fcm/a;", "pushNotificationConverter", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PortalFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PortalFirebaseMessagingStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public N3 actionCreator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r<PortalFirebaseMessagingScreen> asyncDispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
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
    private final void e(U remoteMessage) throws ParseException {
        Intent intent;
        Intent intent2;
        Object systemService = getSystemService("notification");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        C4373g0.f46907a.a(notificationManager);
        Map<String, String> mapH = remoteMessage.h();
        C4448t.e(mapH, "getData(...)");
        int iHashCode = UUID.randomUUID().hashCode();
        String strE = a.e(this.pushNotificationConverter, this, mapH, null, 4, null);
        String strB = this.pushNotificationConverter.b(this, mapH, a.Companion.EnumC0383a.BACKGROUND);
        k.e eVarA = new k.e(this, "default").l(strE).k(strB).C(new k.c().a(strB)).f(true).A(R$drawable.notification_icon);
        C4448t.e(eVarA, "setSmallIcon(...)");
        String str = mapH.get("subject");
        if (str != null) {
            String str2 = "";
            switch (str) {
                case "FUTURE_MULTI_ASSIGN":
                    String str3 = mapH.get("subject");
                    if (C4448t.a(str3, "FUTURE_MULTI_ASSIGN")) {
                        str2 = "multiExperience_assign";
                    } else if (C4448t.a(str3, "FUTURE_MULTI_UNASSIGN")) {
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
                    if (C4448t.a(str7, "FUTURE_MULTI_ASSIGN")) {
                        str2 = "multiExperience_assign";
                    } else if (C4448t.a(str7, "FUTURE_MULTI_UNASSIGN")) {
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
  0x00f5: PHI (r1v11 jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService) = 
  (r1v5 jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService)
  (r1v10 jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService)
  (r1v12 jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService)
 binds: [B:61:0x00f3, B:39:0x008f, B:36:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0115 A[PHI: r1
  0x0115: PHI (r1v8 jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService) = 
  (r1v4 jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService)
  (r1v9 jp.tokyodisneyresort.portalapp.ui.fcm.PortalFirebaseMessagingService)
 binds: [B:64:0x0112, B:42:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    private final void f(U remoteMessage) {
        PortalFirebaseMessagingService portalFirebaseMessagingService;
        Intent intentA;
        Map<String, String> mapH = remoteMessage.h();
        C4448t.e(mapH, "getData(...)");
        if (C5733n.v(this)) {
            String str = mapH.get("subject");
            if (str != null) {
                switch (str.hashCode()) {
                    case -1429572655:
                        portalFirebaseMessagingService = this;
                        if (str.equals("FUTURE_MULTI_ASSIGN")) {
                            String strE = a.e(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            intentA = FutureMultiMessageService.INSTANCE.a(portalFirebaseMessagingService, strE != null ? strE : "", a.c(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null));
                            break;
                        }
                        break;
                    case -344330970:
                        portalFirebaseMessagingService = this;
                        if (str.equals("FUTURE_FASTPASS_UPGRADE")) {
                            String strC = a.c(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            Intent intentA2 = FastPassMessageService.INSTANCE.a(portalFirebaseMessagingService);
                            intentA2.putExtra("key_fastpass_message", strC);
                            intentA = intentA2;
                        }
                        break;
                    case -130796361:
                        portalFirebaseMessagingService = this;
                        if (str.equals("GROUP_LEAVE")) {
                            String strE2 = a.e(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            intentA = ExperienceShareMessageService.INSTANCE.a(portalFirebaseMessagingService, strE2 != null ? strE2 : "", portalFirebaseMessagingService.pushNotificationConverter.b(portalFirebaseMessagingService, mapH, a.Companion.EnumC0383a.FOREGROUND));
                            break;
                        }
                        break;
                    case 260925640:
                        portalFirebaseMessagingService = this;
                        if (str.equals("UNASSIGN")) {
                            String strE3 = a.e(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            intentA = OnlineCheckInAssignService.INSTANCE.a(portalFirebaseMessagingService, strE3 != null ? strE3 : "", portalFirebaseMessagingService.pushNotificationConverter.b(portalFirebaseMessagingService, mapH, a.Companion.EnumC0383a.FOREGROUND));
                            break;
                        }
                        break;
                    case 418395946:
                        portalFirebaseMessagingService = this;
                        if (str.equals("FUTURE_MULTI_UNASSIGN")) {
                            String strE4 = a.e(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            intentA = FutureMultiMessageService.INSTANCE.a(portalFirebaseMessagingService, strE4 != null ? strE4 : "", a.c(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null));
                            break;
                        }
                        break;
                    case 564637226:
                        portalFirebaseMessagingService = this;
                        if (str.equals("FASTPASS_UPGRADE")) {
                            String strC2 = a.c(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            Intent intentA3 = FastPassMessageService.INSTANCE.a(portalFirebaseMessagingService);
                            intentA3.putExtra("key_fastpass_message", strC2);
                            intentA = intentA3;
                            break;
                        }
                        break;
                    case 767389576:
                        portalFirebaseMessagingService = this;
                        if (str.equals("TODAY_FASTPASS_UPGRADE")) {
                            String strC3 = a.c(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            Intent intentA4 = FastPassMessageService.INSTANCE.a(portalFirebaseMessagingService);
                            intentA4.putExtra("key_fastpass_message", strC3);
                            intentA = intentA4;
                            break;
                        }
                        break;
                    case 1157100881:
                        if (!str.equals("MOBILE_ORDER")) {
                            portalFirebaseMessagingService = this;
                        } else {
                            MobileOrderMessageService.Companion companion = MobileOrderMessageService.INSTANCE;
                            portalFirebaseMessagingService = this;
                            String strE5 = a.e(this.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            if (strE5 == null) {
                                strE5 = "";
                            }
                            String strC4 = a.c(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            if (strC4 == null) {
                                strC4 = "";
                            }
                            String str2 = mapH.get("orderId");
                            intentA = companion.a(portalFirebaseMessagingService, strE5, strC4, str2 != null ? str2 : "");
                        }
                        break;
                    case 1796846346:
                        if (!str.equals("GROUP_JOIN")) {
                            portalFirebaseMessagingService = this;
                        }
                        portalFirebaseMessagingService = this;
                        String strE6 = a.e(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                        intentA = ExperienceShareMessageService.INSTANCE.a(portalFirebaseMessagingService, strE6 != null ? strE6 : "", portalFirebaseMessagingService.pushNotificationConverter.b(portalFirebaseMessagingService, mapH, a.Companion.EnumC0383a.FOREGROUND));
                        break;
                    case 1940092143:
                        if (!str.equals("ASSIGN")) {
                            portalFirebaseMessagingService = this;
                        } else {
                            portalFirebaseMessagingService = this;
                            String strE7 = a.e(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                            intentA = OnlineCheckInAssignService.INSTANCE.a(portalFirebaseMessagingService, strE7 != null ? strE7 : "", portalFirebaseMessagingService.pushNotificationConverter.b(portalFirebaseMessagingService, mapH, a.Companion.EnumC0383a.FOREGROUND));
                        }
                        break;
                    case 1986308689:
                        if (!str.equals("GROUP_DISSOLVE")) {
                            portalFirebaseMessagingService = this;
                        }
                        portalFirebaseMessagingService = this;
                        String strE8 = a.e(portalFirebaseMessagingService.pushNotificationConverter, portalFirebaseMessagingService, mapH, null, 4, null);
                        intentA = ExperienceShareMessageService.INSTANCE.a(portalFirebaseMessagingService, strE8 != null ? strE8 : "", portalFirebaseMessagingService.pushNotificationConverter.b(portalFirebaseMessagingService, mapH, a.Companion.EnumC0383a.FOREGROUND));
                        break;
                    default:
                        portalFirebaseMessagingService = this;
                        break;
                }
                portalFirebaseMessagingService.startService(intentA);
            }
            portalFirebaseMessagingService = this;
            intentA = OnlineCheckInService.INSTANCE.a(portalFirebaseMessagingService);
            intentA.putExtra("key_online_check_in_receipt_no", mapH.get("receiptNo"));
            intentA.putExtra("key_online_check_in_hotel_code", mapH.get("hotelCode"));
            portalFirebaseMessagingService.startService(intentA);
        }
    }

    public final N3 c() {
        N3 n10 = this.actionCreator;
        if (n10 != null) {
            return n10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<PortalFirebaseMessagingScreen> d() {
        r<PortalFirebaseMessagingScreen> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        p269u7.a.INSTANCE.a(this).n(new C3679b5()).a(this);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(U remoteMessage) throws ParseException {
        C4448t.f(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        if (BrazeFirebaseMessagingService.INSTANCE.handleBrazeRemoteMessage(this, remoteMessage)) {
            return;
        }
        Map<String, String> mapH = remoteMessage.h();
        C4448t.e(mapH, "getData(...)");
        List listN = C4423q.n("FASTPASS_UPGRADE", "TODAY_FASTPASS_UPGRADE", "FUTURE_FASTPASS_UPGRADE");
        if (listN == null || !listN.isEmpty()) {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                if (C4448t.a((String) it.next(), mapH.get("subject"))) {
                    r.g(d(), new Ka.a[]{c().b()}, null, null, 6, null);
                    break;
                }
            }
        }
        if (Q.a()) {
            f(remoteMessage);
        } else {
            e(remoteMessage);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String token) {
        C4448t.f(token, "token");
        super.onNewToken(token);
        g.f51057a.B0(token);
    }
}
