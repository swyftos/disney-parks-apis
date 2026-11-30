package apptentive.com.android.feedback.payload;

import android.content.Context;
import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import fb.d;
import fb.e;
import fb.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/payload/PersistentPayloadQueue;", "Lapptentive/com/android/feedback/payload/PayloadQueue;", "dbHelper", "Lapptentive/com/android/feedback/payload/PayloadSQLiteHelper;", "(Lapptentive/com/android/feedback/payload/PayloadSQLiteHelper;)V", "deletePayloadAndAssociatedFiles", "", "payload", "Lapptentive/com/android/feedback/payload/PayloadData;", "enqueuePayload", "invalidateCredential", "tag", "", "nextUnsentPayload", "printPayloads", NotificationUtils.TITLE_DEFAULT, "updateCredential", "credentialProvider", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PersistentPayloadQueue implements PayloadQueue {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PayloadSQLiteHelper dbHelper;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/payload/PersistentPayloadQueue$Companion;", "", "()V", "create", "Lapptentive/com/android/feedback/payload/PersistentPayloadQueue;", "context", "Landroid/content/Context;", "encryption", "Lapptentive/com/android/encryption/Encryption;", "clearCache", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PersistentPayloadQueue create(@NotNull Context context, @NotNull Encryption encryption, boolean clearCache) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(encryption, "encryption");
            PayloadSQLiteHelper payloadSQLiteHelper = new PayloadSQLiteHelper(context, encryption);
            if (clearCache) {
                payloadSQLiteHelper.deleteAllCachedPayloads$apptentive_feedback_release();
            }
            return new PersistentPayloadQueue(payloadSQLiteHelper);
        }

        private Companion() {
        }
    }

    public PersistentPayloadQueue(@NotNull PayloadSQLiteHelper payloadSQLiteHelper) {
        Intrinsics.checkNotNullParameter(payloadSQLiteHelper, "dbHelper");
        this.dbHelper = payloadSQLiteHelper;
    }

    private final void printPayloads(String title) {
        String str;
        if (d.a(e.Verbose)) {
            try {
                List<PayloadData> payloads$apptentive_feedback_release = this.dbHelper.readPayloads$apptentive_feedback_release();
                if (payloads$apptentive_feedback_release.isEmpty()) {
                    d.l(g.a.s(), title + " (0)");
                    return;
                }
                List listListOf = CollectionsKt.listOf(new Object[]{"nonce", "type", "tag", NotificationUtils.KEY_TOKEN, "data"});
                List<PayloadData> list = payloads$apptentive_feedback_release;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (PayloadData payloadData : list) {
                    if (payloadData.getData().length > 5000) {
                        str = "Request body too large to print.";
                    } else if (Intrinsics.areEqual(payloadData.getMediaType(), MediaType.INSTANCE.getApplicationJson())) {
                        str = new String(payloadData.getData(), Charsets.UTF_8);
                    } else {
                        str = "Binary data: " + Base64.getEncoder().encodeToString(payloadData.getData());
                    }
                    String token = payloadData.getToken();
                    arrayList.add(new Object[]{payloadData.getNonce(), payloadData.getType(), payloadData.getTag(), token == null ? "null" : Intrinsics.areEqual(token, "embedded") ? "embedded" : "JWT", str});
                }
                d.l(g.a.s(), title + " (" + payloads$apptentive_feedback_release.size() + "):\n" + StringUtilsKt.createStringTable(CollectionsKt.plus(listListOf, arrayList)));
            } catch (Exception e) {
                d.e(g.a.s(), "Exception while printing payloads", e);
            }
        }
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void deletePayloadAndAssociatedFiles(@NotNull PayloadData payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        FileUtil.INSTANCE.deleteFile(payload.getSidecarData().getDataFilePath());
        this.dbHelper.deletePayload(payload.getNonce());
        printPayloads("Delete payload and associated files");
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void enqueuePayload(@NotNull PayloadData payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.dbHelper.addPayload(payload);
        printPayloads("Enqueue payload");
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void invalidateCredential(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.dbHelper.invalidateCredential(tag);
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    @Nullable
    public PayloadData nextUnsentPayload() {
        return this.dbHelper.nextUnsentPayload();
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void updateCredential(@NotNull ConversationCredentialProvider credentialProvider) {
        Intrinsics.checkNotNullParameter(credentialProvider, "credentialProvider");
        this.dbHelper.updateCredential$apptentive_feedback_release(credentialProvider);
    }
}
