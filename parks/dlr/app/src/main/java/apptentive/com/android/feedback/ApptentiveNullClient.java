package apptentive.com.android.feedback;

import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import fb.d;
import fb.g;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\rH\u0016J\u0016\u0010\u0010\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J5\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000e2#\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\u0018\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000eH\u0016J\u0018\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%2\u0006\u0010\"\u001a\u00020\u000eH\u0016J\u0010\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u000eH\u0016J\u0010\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u000eH\u0016J\u0010\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u000eH\u0016J\u0018\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u000eH\u0016J \u00102\u001a\u00020\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\rH\u0016J*\u00103\u001a\u00020\t2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\u000eH\u0016J>\u00108\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\b\u00109\u001a\u0004\u0018\u00010\u000e2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u000eH\u0016J5\u0010:\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000e2#\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016¨\u0006;"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveNullClient;", "Lapptentive/com/android/feedback/ApptentiveClient;", "()V", "canShowInteraction", "", TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/engagement/Event;", "canShowMessageCenter", "clearDependencies", "", "engage", "Lapptentive/com/android/feedback/EngagementResult;", "customData", "", "", "", "excludeEventsFromThrottling", "", "getPersonEmail", "getPersonName", "getUnreadMessageCount", "", "login", "jwtToken", "callback", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/LoginResult;", "Lkotlin/ParameterName;", "name", "result", "logout", "sendHiddenAttachmentFileBytes", "bytes", "", "mimeType", "sendHiddenAttachmentFileStream", "inputStream", "Ljava/io/InputStream;", "sendHiddenAttachmentFileUri", "uri", "sendHiddenTextMessage", "message", "setAuthenticationFailedListener", "listener", "Lapptentive/com/android/feedback/AuthenticationFailedListener;", "setLocalManifest", "json", "setPushIntegration", "pushProvider", NotificationUtils.KEY_TOKEN, "showMessageCenter", "updateDevice", "Lkotlin/Pair;", "deleteKey", "updateMParticleID", "id", "updatePerson", "email", "updateToken", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class ApptentiveNullClient implements ApptentiveClient {
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public boolean canShowInteraction(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        d.b(g.a.j(), "Apptentive SDK is not initialized. Cannot show interaction.");
        return false;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public boolean canShowMessageCenter() {
        d.b(g.a.p(), "Apptentive SDK is not initialized; can show message center check failed");
        return false;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void clearDependencies() {
        d.b(g.a.k(), "Apptentive SDK is not initialized; clear dependencies failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    @NotNull
    public EngagementResult engage(@NotNull Event event, @Nullable Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        return new EngagementResult.Error("Apptentive SDK is not initialized. Cannot engage event: " + event.getName());
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void excludeEventsFromThrottling(@NotNull List<String> event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        d.b(g.a.k(), "Apptentive SDK is not initialized; exempt rate limit event failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    @Nullable
    public String getPersonEmail() {
        d.b(g.a.v(), "Apptentive SDK is not initialized; get person email failed");
        return null;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    @Nullable
    public String getPersonName() {
        d.b(g.a.v(), "Apptentive SDK is not initialized; get person name failed");
        return null;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public int getUnreadMessageCount() {
        d.b(g.a.p(), "Apptentive SDK is not initialized; get unread message count failed");
        return 0;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void login(@NotNull String jwtToken, @Nullable Function1<? super LoginResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        d.b(g.a.k(), "Apptentive SDK is not initialized; login failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void logout() {
        d.b(g.a.k(), "Apptentive SDK is not initialized; logout failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileBytes(@NotNull byte[] bytes, @NotNull String mimeType) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        d.b(g.a.q(), "Apptentive SDK is not initialized; send attachment bytes failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileStream(@NotNull InputStream inputStream, @NotNull String mimeType) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        d.b(g.a.q(), "Apptentive SDK is not initialized; send attachment stream failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileUri(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        d.b(g.a.q(), "Apptentive SDK is not initialized; send attachment uri failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenTextMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        d.b(g.a.p(), "Apptentive SDK is not initialized; send attachment text failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setAuthenticationFailedListener(@NotNull AuthenticationFailedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        d.b(g.a.k(), "Apptentive SDK is not initialized; set authentication failed listener failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setLocalManifest(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        d.b(g.a.k(), "Apptentive SDK is not initialized; set local manifest failed ");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setPushIntegration(int pushProvider, @NotNull String token) {
        Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
        d.b(g.a.w(), "Apptentive SDK is not initialized; set push integration");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    @NotNull
    public EngagementResult showMessageCenter(@Nullable Map<String, ? extends Object> customData) {
        d.b(g.a.p(), "Apptentive SDK is not initialized; message center launch failed");
        return new EngagementResult.Error("Apptentive SDK is not initialized");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateDevice(@Nullable Pair<String, ? extends Object> customData, @Nullable String deleteKey) {
        d.b(g.a.w(), "Apptentive SDK is not initialized; update device failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateMParticleID(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        d.b(g.a.w(), "Apptentive SDK is not initialized; set mParticle id failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updatePerson(@Nullable String name, @Nullable String email, @Nullable Pair<String, ? extends Object> customData, @Nullable String deleteKey) {
        d.b(g.a.w(), "Apptentive SDK is not initialized; update person failed");
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateToken(@NotNull String jwtToken, @Nullable Function1<? super LoginResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        d.b(g.a.k(), "Apptentive SDK is not initialized; update token failed");
    }
}
