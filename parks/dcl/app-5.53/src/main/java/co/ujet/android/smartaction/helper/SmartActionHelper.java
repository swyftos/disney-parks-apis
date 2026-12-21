package co.ujet.android.smartaction.helper;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.InSessionStatusRequest;
import co.ujet.android.api.request.PreSessionStatusRequest;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.factory.SmartActionsFactory;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.presession.PhotoPreSessionSmartAction;
import co.ujet.android.smartaction.presession.TextPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VerificationPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VideoPreSessionSmartAction;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/helper/SmartActionHelper;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SmartActionHelper {
    public static final String a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "df.format(Date())");
        return str;
    }

    public static final void a(ApiManager apiManager, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(str, "communicationType");
        ApiCallback<Map<?, ?>> apiCallback = new ApiCallback<Map<?, ?>>() { // from class: co.ujet.android.smartaction.helper.SmartActionHelper$notifySmartActionReceived$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "Notifying smart action received request failed", new Object[0]);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                int i3 = apiResponse.a;
                if (i3 == 200 || i3 == 204) {
                    Logger.d("Notified smart action received request", new Object[0]);
                } else {
                    Logger.f("Failed to notify smart action received request with code : %d", Integer.valueOf(i3));
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(str, "communicationType");
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "{commType}/{commId}/smart_actions/{smartActionId}/notified", HttpMethod.Put).a("commType", (Object) str).a("commId", Integer.valueOf(i)).a("smartActionId", Integer.valueOf(i2)).a(), Map.class, apiCallback);
    }

    public static final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter("canceled", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        int iHashCode = str.hashCode();
        if (iHashCode == -1484401125) {
            if (str.equals("verification")) {
                SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
                Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
                Object obj = SmartActionsFactory.b.get(VerificationPreSessionSmartAction.class);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                VerificationPreSessionSmartAction verificationPreSessionSmartAction = (VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj);
                verificationPreSessionSmartAction.e("canceled");
                Lazy lazy = SmartActionManager.a;
                Intrinsics.checkNotNullParameter(verificationPreSessionSmartAction, "smartAction");
                SmartActionManager.b(verificationPreSessionSmartAction);
                return;
            }
            return;
        }
        if (iHashCode == 3556653) {
            if (str.equals(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                SmartActionsFactory smartActionsFactory2 = SmartActionsFactory.a;
                Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
                Object obj2 = SmartActionsFactory.b.get(TextPreSessionSmartAction.class);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                TextPreSessionSmartAction textPreSessionSmartAction = (TextPreSessionSmartAction) ((PreSessionSmartAction) obj2);
                textPreSessionSmartAction.e("canceled");
                Lazy lazy2 = SmartActionManager.a;
                Intrinsics.checkNotNullParameter(textPreSessionSmartAction, "smartAction");
                SmartActionManager.b(textPreSessionSmartAction);
                return;
            }
            return;
        }
        if (iHashCode == 106642994) {
            if (str.equals("photo")) {
                SmartActionsFactory smartActionsFactory3 = SmartActionsFactory.a;
                Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
                Object obj3 = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                PhotoPreSessionSmartAction photoPreSessionSmartAction = (PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj3);
                photoPreSessionSmartAction.e("canceled");
                Lazy lazy3 = SmartActionManager.a;
                Intrinsics.checkNotNullParameter(photoPreSessionSmartAction, "smartAction");
                SmartActionManager.b(photoPreSessionSmartAction);
                return;
            }
            return;
        }
        if (iHashCode == 112202875 && str.equals("video")) {
            SmartActionsFactory smartActionsFactory4 = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
            Object obj4 = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            VideoPreSessionSmartAction videoPreSessionSmartAction = (VideoPreSessionSmartAction) ((PreSessionSmartAction) obj4);
            videoPreSessionSmartAction.e("canceled");
            Lazy lazy4 = SmartActionManager.a;
            Intrinsics.checkNotNullParameter(videoPreSessionSmartAction, "smartAction");
            SmartActionManager.b(videoPreSessionSmartAction);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x016a  */
    public static final void a(ApiManager apiManager, LocalRepository localRepository, String str, String str2, int i) {
        String notifiedAt;
        String endedAt;
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        Communication ongoingCommunication = localRepository.getOngoingCommunication();
        if (ongoingCommunication != null) {
            String a = ongoingCommunication.getA();
            int id = ongoingCommunication.getId();
            if (str == null) {
                return;
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1484401125) {
                if (iHashCode != 3556653) {
                    if (iHashCode != 106642994) {
                        if (iHashCode == 112202875 && str.equals("video")) {
                            SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
                            Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
                            Object obj = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                            notifiedAt = ((VideoPreSessionSmartAction) ((PreSessionSmartAction) obj)).getNotifiedAt();
                        } else {
                            notifiedAt = null;
                        }
                    } else if (str.equals("photo")) {
                        SmartActionsFactory smartActionsFactory2 = SmartActionsFactory.a;
                        Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
                        Object obj2 = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                        notifiedAt = ((PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj2)).getNotifiedAt();
                    } else {
                        notifiedAt = null;
                    }
                } else if (str.equals(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                    SmartActionsFactory smartActionsFactory3 = SmartActionsFactory.a;
                    Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
                    Object obj3 = SmartActionsFactory.b.get(TextPreSessionSmartAction.class);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                    notifiedAt = ((TextPreSessionSmartAction) ((PreSessionSmartAction) obj3)).getNotifiedAt();
                } else {
                    notifiedAt = null;
                }
            } else if (str.equals("verification")) {
                SmartActionsFactory smartActionsFactory4 = SmartActionsFactory.a;
                Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
                Object obj4 = SmartActionsFactory.b.get(VerificationPreSessionSmartAction.class);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                notifiedAt = ((VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj4)).getNotifiedAt();
            } else {
                notifiedAt = null;
            }
            if (notifiedAt == null) {
                return;
            }
            int iHashCode2 = str.hashCode();
            if (iHashCode2 != -1484401125) {
                if (iHashCode2 != 3556653) {
                    if (iHashCode2 != 106642994) {
                        if (iHashCode2 == 112202875 && str.equals("video")) {
                            SmartActionsFactory smartActionsFactory5 = SmartActionsFactory.a;
                            Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
                            Object obj5 = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
                            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                            endedAt = ((VideoPreSessionSmartAction) ((PreSessionSmartAction) obj5)).getEndedAt();
                        } else {
                            endedAt = null;
                        }
                    } else if (str.equals("photo")) {
                        SmartActionsFactory smartActionsFactory6 = SmartActionsFactory.a;
                        Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
                        Object obj6 = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                        endedAt = ((PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj6)).getEndedAt();
                    } else {
                        endedAt = null;
                    }
                } else if (str.equals(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                    SmartActionsFactory smartActionsFactory7 = SmartActionsFactory.a;
                    Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
                    Object obj7 = SmartActionsFactory.b.get(TextPreSessionSmartAction.class);
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                    endedAt = ((TextPreSessionSmartAction) ((PreSessionSmartAction) obj7)).getEndedAt();
                } else {
                    endedAt = null;
                }
            } else if (str.equals("verification")) {
                SmartActionsFactory smartActionsFactory8 = SmartActionsFactory.a;
                Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
                Object obj8 = SmartActionsFactory.b.get(VerificationPreSessionSmartAction.class);
                Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                endedAt = ((VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj8)).getEndedAt();
            } else {
                endedAt = null;
            }
            boolean z = !SmartActionManager.o;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(notifiedAt, "notifiedAt");
            Intrinsics.checkNotNullParameter(str2, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
            PreSessionStatusRequest preSessionStatusRequest = new PreSessionStatusRequest();
            preSessionStatusRequest.preSessionData = new PreSessionStatusRequest.Data(str, notifiedAt, endedAt, z, i, str2);
            ApiCallback<Map<?, ?>> apiCallback = new ApiCallback<Map<?, ?>>() { // from class: co.ujet.android.smartaction.helper.SmartActionHelper$sendPreSessionStatus$2
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    Logger.b(th, "Sending pre session smart action status request failed", new Object[0]);
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    int i2 = apiResponse.a;
                    if (i2 == 200) {
                        Logger.d("Sent pre session smart action status request", new Object[0]);
                    } else {
                        Logger.f("Failed to send pre session smart action status request with code : %d", Integer.valueOf(i2));
                    }
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(a, "communicationType");
            Intrinsics.checkNotNullParameter(preSessionStatusRequest, "preSessionStatusRequest");
            Intrinsics.checkNotNullParameter(apiCallback, "callback");
            HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager.d, "{commType}/{commId}/pre_session_smart_action", HttpMethod.Post).a("commType", (Object) a).a("commId", Integer.valueOf(id));
            builderA.g = apiManager.b.serialize(preSessionStatusRequest);
            builderA.a("Content-Type", "application/json; charset=UTF-8");
            apiManager.c.a(builderA.a(), Map.class, apiCallback);
        }
    }

    public static final void a(ApiManager apiManager, LocalRepository localRepository, String str, final String str2) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        if (!localRepository.isOngoingSmartActionAgentRequest()) {
            a(apiManager, localRepository, str, str2, 0);
            return;
        }
        Communication ongoingCommunication = localRepository.getOngoingCommunication();
        if (ongoingCommunication != null) {
            final String a = ongoingCommunication.getA();
            final int id = ongoingCommunication.getId();
            final int ongoingSmartActionId = localRepository.getOngoingSmartActionId();
            Intrinsics.checkNotNullParameter(apiManager, "apiManager");
            Intrinsics.checkNotNullParameter(a, "communicationType");
            Intrinsics.checkNotNullParameter(str2, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
            InSessionStatusRequest inSessionStatusRequest = new InSessionStatusRequest(str2);
            ApiCallback<Map<?, ?>> apiCallback = new ApiCallback<Map<?, ?>>(a, id, ongoingSmartActionId, str2) { // from class: co.ujet.android.smartaction.helper.SmartActionHelper$sendInSessionStatus$1
                public final String a;

                {
                    this.a = "communication: " + a + "/" + id + ", smartActionId: " + ongoingSmartActionId + ", status: " + str2;
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    Logger.b(th, "Sending in session smart action status request failed, " + this.a, new Object[0]);
                }

                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    if (apiResponse.getA() == 200) {
                        Logger.d("Sent in session smart action status request, " + this.a, new Object[0]);
                        return;
                    }
                    Logger.f("Failed to send in session smart action status request with code : " + apiResponse.getA() + ", " + this.a, new Object[0]);
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(a, "communicationType");
            Intrinsics.checkNotNullParameter(inSessionStatusRequest, "inSessionStatusRequest");
            Intrinsics.checkNotNullParameter(apiCallback, "callback");
            HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager.d, "{commType}/{commId}/smart_actions/{smartActionId}", HttpMethod.Put).a("commType", (Object) a).a("commId", Integer.valueOf(id)).a("smartActionId", Integer.valueOf(ongoingSmartActionId));
            builderA.g = apiManager.b.serialize(inSessionStatusRequest);
            builderA.a("Content-Type", "application/json; charset=UTF-8");
            apiManager.c.a(builderA.a(), Map.class, apiCallback);
        }
    }
}
