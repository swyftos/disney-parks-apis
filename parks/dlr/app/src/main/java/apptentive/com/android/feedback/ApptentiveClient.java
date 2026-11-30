package apptentive.com.android.feedback;

import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u0000 92\u00020\u0001:\u00019J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J*\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH&J\u0016\u0010\u000e\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\rH&J\n\u0010\u0011\u001a\u0004\u0018\u00010\rH&J\b\u0010\u0012\u001a\u00020\u0013H&J7\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\r2%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0017H&J\b\u0010\u001c\u001a\u00020\bH&J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\rH&J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#2\u0006\u0010 \u001a\u00020\rH&J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\rH&J\u0010\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\rH&J\u0010\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020*H&J\u0010\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\rH&J\u0018\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\rH&J \u00100\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH&J.\u00101\u001a\u00020\b2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\rH&J\u0010\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\rH&JF\u00106\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\r2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\rH&J7\u00108\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\r2%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0017H&¨\u0006:"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveClient;", "", "canShowInteraction", "", TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/engagement/Event;", "canShowMessageCenter", "clearDependencies", "", "engage", "Lapptentive/com/android/feedback/EngagementResult;", "customData", "", "", "excludeEventsFromThrottling", "", "getPersonEmail", "getPersonName", "getUnreadMessageCount", "", "login", "jwtToken", "callback", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/LoginResult;", "Lkotlin/ParameterName;", "name", "result", "logout", "sendHiddenAttachmentFileBytes", "bytes", "", "mimeType", "sendHiddenAttachmentFileStream", "inputStream", "Ljava/io/InputStream;", "sendHiddenAttachmentFileUri", "uri", "sendHiddenTextMessage", "message", "setAuthenticationFailedListener", "listener", "Lapptentive/com/android/feedback/AuthenticationFailedListener;", "setLocalManifest", "json", "setPushIntegration", "pushProvider", NotificationUtils.KEY_TOKEN, "showMessageCenter", "updateDevice", "Lkotlin/Pair;", "deleteKey", "updateMParticleID", "id", "updatePerson", "email", "updateToken", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ApptentiveClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveClient$Companion;", "", "()V", "NULL", "Lapptentive/com/android/feedback/ApptentiveClient;", "getNULL", "()Lapptentive/com/android/feedback/ApptentiveClient;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final ApptentiveClient NULL = new ApptentiveNullClient();

        private Companion() {
        }

        @NotNull
        public final ApptentiveClient getNULL() {
            return NULL;
        }
    }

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

    boolean canShowInteraction(@NotNull Event event);

    boolean canShowMessageCenter();

    void clearDependencies();

    @NotNull
    EngagementResult engage(@NotNull Event event, @Nullable Map<String, ? extends Object> customData);

    void excludeEventsFromThrottling(@NotNull List<String> event);

    @Nullable
    String getPersonEmail();

    @Nullable
    String getPersonName();

    int getUnreadMessageCount();

    void login(@NotNull String jwtToken, @Nullable Function1<? super LoginResult, Unit> callback);

    void logout();

    void sendHiddenAttachmentFileBytes(@NotNull byte[] bytes, @NotNull String mimeType);

    void sendHiddenAttachmentFileStream(@NotNull InputStream inputStream, @NotNull String mimeType);

    void sendHiddenAttachmentFileUri(@NotNull String uri);

    void sendHiddenTextMessage(@NotNull String message);

    void setAuthenticationFailedListener(@NotNull AuthenticationFailedListener listener);

    void setLocalManifest(@NotNull String json);

    void setPushIntegration(int pushProvider, @NotNull String token);

    @NotNull
    EngagementResult showMessageCenter(@Nullable Map<String, ? extends Object> customData);

    void updateDevice(@Nullable Pair<String, ? extends Object> customData, @Nullable String deleteKey);

    void updateMParticleID(@NotNull String id2);

    void updatePerson(@Nullable String name, @Nullable String email, @Nullable Pair<String, ? extends Object> customData, @Nullable String deleteKey);

    void updateToken(@NotNull String jwtToken, @Nullable Function1<? super LoginResult, Unit> callback);
}
