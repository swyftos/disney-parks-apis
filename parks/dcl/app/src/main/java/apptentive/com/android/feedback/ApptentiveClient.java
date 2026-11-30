package apptentive.com.android.feedback;

import apptentive.com.android.feedback.engagement.Event;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;
import org.jivesoftware.smackx.mam.element.MamElements;

/* JADX INFO: compiled from: ApptentiveClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u0000 62\u00020\u0001:\u00016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J*\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\nH&J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\r\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u000e\u001a\u00020\u000fH&J7\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H&J\b\u0010\u0019\u001a\u00020\u0011H&J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000bH&J\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u000bH&J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u000bH&J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u000bH&J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'H&J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u000bH&J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000bH&J \u0010-\u001a\u00020\b2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\nH&J.\u0010.\u001a\u00020\u00112\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000bH&J\u0010\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u000bH&JF\u00103\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u000b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000bH&J7\u00105\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H&¨\u00067"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveClient;", "", "canShowInteraction", "", "event", "Lapptentive/com/android/feedback/engagement/Event;", "canShowMessageCenter", "engage", "Lapptentive/com/android/feedback/EngagementResult;", "customData", "", "", "getPersonEmail", "getPersonName", "getUnreadMessageCount", "", "login", "", "jwtToken", "callback", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/LoginResult;", "Lkotlin/ParameterName;", "name", MamElements.MamResultExtension.ELEMENT, AnalyticsConstants.LOG_OUT, "sendHiddenAttachmentFileBytes", "bytes", "", "mimeType", "sendHiddenAttachmentFileStream", "inputStream", "Ljava/io/InputStream;", "sendHiddenAttachmentFileUri", "uri", "sendHiddenTextMessage", "message", "setAuthenticationFailedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lapptentive/com/android/feedback/AuthenticationFailedListener;", "setLocalManifest", JsonPacketExtension.ELEMENT, "setPushIntegration", "pushProvider", "token", "showMessageCenter", "updateDevice", "Lkotlin/Pair;", "deleteKey", "updateMParticleID", "id", "updatePerson", Scopes.EMAIL, "updateToken", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ApptentiveClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    boolean canShowInteraction(Event event);

    boolean canShowMessageCenter();

    EngagementResult engage(Event event, Map<String, ? extends Object> customData);

    String getPersonEmail();

    String getPersonName();

    int getUnreadMessageCount();

    void login(String jwtToken, Function1<? super LoginResult, Unit> callback);

    void logout();

    void sendHiddenAttachmentFileBytes(byte[] bytes, String mimeType);

    void sendHiddenAttachmentFileStream(InputStream inputStream, String mimeType);

    void sendHiddenAttachmentFileUri(String uri);

    void sendHiddenTextMessage(String message);

    void setAuthenticationFailedListener(AuthenticationFailedListener listener);

    void setLocalManifest(String json);

    void setPushIntegration(int pushProvider, String token);

    EngagementResult showMessageCenter(Map<String, ? extends Object> customData);

    void updateDevice(Pair<String, ? extends Object> customData, String deleteKey);

    void updateMParticleID(String id);

    void updatePerson(String name, String email, Pair<String, ? extends Object> customData, String deleteKey);

    void updateToken(String jwtToken, Function1<? super LoginResult, Unit> callback);

    /* JADX INFO: compiled from: ApptentiveClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EngagementResult engage$default(ApptentiveClient apptentiveClient, Event event, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: engage");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            return apptentiveClient.engage(event, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void updateDevice$default(ApptentiveClient apptentiveClient, Pair pair, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateDevice");
            }
            if ((i & 1) != 0) {
                pair = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            apptentiveClient.updateDevice(pair, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void updatePerson$default(ApptentiveClient apptentiveClient, String str, String str2, Pair pair, String str3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePerson");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                pair = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            apptentiveClient.updatePerson(str, str2, pair, str3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void login$default(ApptentiveClient apptentiveClient, String str, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: login");
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            apptentiveClient.login(str, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void updateToken$default(ApptentiveClient apptentiveClient, String str, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateToken");
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            apptentiveClient.updateToken(str, function1);
        }
    }

    /* JADX INFO: compiled from: ApptentiveClient.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveClient$Companion;", "", "()V", "NULL", "Lapptentive/com/android/feedback/ApptentiveClient;", "getNULL", "()Lapptentive/com/android/feedback/ApptentiveClient;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ApptentiveClient NULL = new ApptentiveNullClient();

        private Companion() {
        }

        public final ApptentiveClient getNULL() {
            return NULL;
        }
    }
}
