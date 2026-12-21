package co.ujet.android.data;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.data.constant.KVSType;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.Device;
import co.ujet.android.data.model.OngoingSmartAction;
import co.ujet.android.data.model.VideoCall;
import co.ujet.android.data.repository.CallRepository;
import co.ujet.android.data.repository.ChatRepository;
import co.ujet.android.data.repository.RateRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.data.SmartActionType;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class LocalRepository {
    private static final String CALL = "co.ujet.android.call";
    private static final String CHAT = "co.ujet.android.chat";
    private static final String COMPANY = "co.ujet.android.company";
    private static final String DEVICE = "co.ujet.android.device";
    private static final String EMAIL_SENT = "co.ujet.android.email_sent";
    private static final String KVS = "co.ujet.android.kvs";
    private static final String LANGUAGE = "co.ujet.android.language";
    private static final String ONGOING_PSA = "co.ujet.android.ongoing_psa";
    private static final String ONGOING_SMART_ACTION = "co.ujet.android.ongoing_smart_action";
    private static final String PENDING_PSA_RESULTS_SENT = "co.ujet.android.pending_psa_results_sent";
    private static final String PREFERRED_VOIP_PROVIDER = "co.ujet.android.preferredVoipProvider";
    private static final String PREFIX = "co.ujet.android";
    private static final String SUBDOMAIN = "co.ujet.android.subdomain";
    private static final String VIDEO = "co.ujet.android.video";
    private static WeakReference<LocalRepository> reference;
    private Call cachedCall;
    private Chat cachedChat;
    private final CallRepository callRepository;
    private final ChatRepository chatRepository;
    private final SharedPreferences preferences;
    private final RateRepository rateRepository;
    private final Uson uson;

    private LocalRepository(Configuration configuration, Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.preferences." + configuration.a, 0);
        this.preferences = sharedPreferences;
        Uson uson = new Uson();
        this.uson = uson;
        this.rateRepository = new RateRepository(sharedPreferences, uson);
        this.chatRepository = new ChatRepository(sharedPreferences);
        this.callRepository = new CallRepository(sharedPreferences);
    }

    public static LocalRepository getInstance(Context context, Configuration configuration) {
        WeakReference<LocalRepository> weakReference = reference;
        LocalRepository localRepository = weakReference != null ? weakReference.get() : null;
        if (localRepository != null) {
            return localRepository;
        }
        LocalRepository localRepository2 = new LocalRepository(configuration, context);
        reference = new WeakReference<>(localRepository2);
        return localRepository2;
    }

    public void clearOngoingSmartAction() {
        this.preferences.edit().remove(ONGOING_SMART_ACTION).apply();
    }

    public void clearSessionData() {
        setOngoingSmartAction(0, null, false);
        setCall(null);
        setChat(null);
    }

    public Call getCall() {
        Call call = this.cachedCall;
        if (call != null) {
            return call;
        }
        Call call2 = (Call) this.uson.fromJson(this.preferences.getString(CALL, null), Call.class);
        this.cachedCall = call2;
        return call2;
    }

    public CallRepository getCallRepository() {
        return this.callRepository;
    }

    public Chat getChat() {
        Chat chat = this.cachedChat;
        if (chat != null) {
            return chat;
        }
        Chat chat2 = (Chat) this.uson.fromJson(this.preferences.getString(CHAT, null), Chat.class);
        this.cachedChat = chat2;
        return chat2;
    }

    public ChatRepository getChatRepository() {
        return this.chatRepository;
    }

    public Company getCompany() {
        return (Company) this.uson.fromJson(this.preferences.getString(COMPANY, null), Company.class);
    }

    public Device getDevice() {
        Device device = (Device) this.uson.fromJson(this.preferences.getString(DEVICE, null), Device.class);
        String strOnRequestPushToken = UjetInternal.getUjetRequestListener().onRequestPushToken();
        if (device == null) {
            return new Device(strOnRequestPushToken);
        }
        if (strOnRequestPushToken != null) {
            device.a(strOnRequestPushToken);
        }
        return device;
    }

    public String getKVS(KVSType kVSType) {
        return this.preferences.getString("co.ujet.android.kvs." + kVSType.a, null);
    }

    public Communication getOngoingCommunication() {
        Communication call = getCall();
        if (call == null) {
            call = getChat();
        }
        return call == null ? getVideoCall() : call;
    }

    public SmartActionType getOngoingSmartAction() {
        OngoingSmartAction ongoingSmartAction = (OngoingSmartAction) this.uson.fromJson(this.preferences.getString(ONGOING_SMART_ACTION, null), OngoingSmartAction.class);
        if (ongoingSmartAction != null) {
            return ongoingSmartAction.b();
        }
        return null;
    }

    public int getOngoingSmartActionId() {
        OngoingSmartAction ongoingSmartAction = (OngoingSmartAction) this.uson.fromJson(this.preferences.getString(ONGOING_SMART_ACTION, null), OngoingSmartAction.class);
        if (ongoingSmartAction != null) {
            return ongoingSmartAction.a();
        }
        return 0;
    }

    public String getPreferredVoipProvider() {
        return this.preferences.getString(PREFERRED_VOIP_PROVIDER, null);
    }

    public RateRepository getRateRepository() {
        return this.rateRepository;
    }

    public String getSubdomain() {
        return this.preferences.getString(SUBDOMAIN, null);
    }

    public String getUserPreferredLanguage() {
        return this.preferences.getString(LANGUAGE, null);
    }

    public VideoCall getVideoCall() {
        return (VideoCall) this.uson.fromJson(this.preferences.getString(VIDEO, null), VideoCall.class);
    }

    public boolean isEmailSent() {
        return this.preferences.getBoolean(EMAIL_SENT, false);
    }

    public boolean isOngoingPsa() {
        return this.preferences.getBoolean(ONGOING_PSA, false);
    }

    public boolean isOngoingSmartActionAgentRequest() {
        OngoingSmartAction ongoingSmartAction = (OngoingSmartAction) this.uson.fromJson(this.preferences.getString(ONGOING_SMART_ACTION, null), OngoingSmartAction.class);
        return ongoingSmartAction != null && ongoingSmartAction.c();
    }

    public boolean isPendingPsaResultsSent() {
        return this.preferences.getBoolean(PENDING_PSA_RESULTS_SENT, false);
    }

    public void removeKVS(KVSType kVSType) {
        this.preferences.edit().remove("co.ujet.android.kvs." + kVSType.a).apply();
    }

    public void setCall(Call call) {
        this.cachedCall = call;
        if (call != null) {
            this.preferences.edit().putString(CALL, this.uson.toJson(call, Call.class)).apply();
        } else if (this.preferences.contains(CALL)) {
            this.preferences.edit().remove(CALL).apply();
            Logger.a("Remove the cached call");
        }
    }

    public void setChat(Chat chat) {
        this.cachedChat = chat;
        if (chat != null) {
            this.preferences.edit().putString(CHAT, this.uson.toJson(chat, Chat.class)).apply();
        } else if (this.preferences.contains(CHAT)) {
            this.preferences.edit().remove(CHAT).apply();
            Logger.a("Remove the cached chat");
        }
    }

    public void setCompany(Company company) {
        this.preferences.edit().putString(COMPANY, this.uson.toJson(company, Company.class)).apply();
    }

    public void setDevice(Device device) {
        this.preferences.edit().putString(DEVICE, this.uson.toJson(device, Device.class)).apply();
    }

    public void setEmailSent(boolean z) {
        this.preferences.edit().putBoolean(EMAIL_SENT, z).apply();
    }

    public void setKVS(KVSType kVSType, String str) {
        String str2 = "co.ujet.android.kvs." + kVSType.a;
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        (str == null ? editorEdit.remove(str2) : editorEdit.putString(str2, str)).apply();
    }

    public void setOngoingPsa(boolean z) {
        this.preferences.edit().putBoolean(ONGOING_PSA, z).apply();
    }

    public void setOngoingSmartAction(int i, SmartActionType smartActionType, boolean z) {
        if (smartActionType == null) {
            clearOngoingSmartAction();
        } else {
            this.preferences.edit().putString(ONGOING_SMART_ACTION, this.uson.toJson(new OngoingSmartAction(i, smartActionType, z))).apply();
        }
    }

    public void setPendingPsaResultsSent(boolean z) {
        this.preferences.edit().putBoolean(PENDING_PSA_RESULTS_SENT, z).apply();
    }

    public void setPreferredVoipProvider(String str) {
        this.preferences.edit().putString(PREFERRED_VOIP_PROVIDER, str).apply();
    }

    public void setSubdomain(String str) {
        this.preferences.edit().putString(SUBDOMAIN, str).apply();
    }

    public void setUserPreferredLanguage(String str) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        (str == null ? editorEdit.remove(LANGUAGE) : editorEdit.putString(LANGUAGE, str)).apply();
    }

    public void setVideoCall(VideoCall videoCall) {
        SharedPreferences.Editor editorPutString;
        if (videoCall == null) {
            editorPutString = this.preferences.edit().remove(VIDEO);
        } else {
            editorPutString = this.preferences.edit().putString(VIDEO, this.uson.toJson(videoCall, VideoCall.class));
        }
        editorPutString.apply();
    }
}
