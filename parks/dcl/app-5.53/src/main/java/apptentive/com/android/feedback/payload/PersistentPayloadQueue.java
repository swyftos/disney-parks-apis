package apptentive.com.android.feedback.payload;

import android.content.Context;
import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogLevel;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PersistentPayloadQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/payload/PersistentPayloadQueue;", "Lapptentive/com/android/feedback/payload/PayloadQueue;", "dbHelper", "Lapptentive/com/android/feedback/payload/PayloadSQLiteHelper;", "(Lapptentive/com/android/feedback/payload/PayloadSQLiteHelper;)V", "deletePayloadAndAssociatedFiles", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "enqueuePayload", "invalidateCredential", "tag", "", "nextUnsentPayload", "printPayloads", "title", "updateCredential", "credentialProvider", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PersistentPayloadQueue implements PayloadQueue {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PayloadSQLiteHelper dbHelper;

    public PersistentPayloadQueue(PayloadSQLiteHelper payloadSQLiteHelper) {
        Intrinsics.checkNotNullParameter(payloadSQLiteHelper, "dbHelper");
        this.dbHelper = payloadSQLiteHelper;
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void enqueuePayload(PayloadData payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        this.dbHelper.addPayload(payload);
        printPayloads("Enqueue payload");
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public PayloadData nextUnsentPayload() {
        return this.dbHelper.nextUnsentPayload();
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void deletePayloadAndAssociatedFiles(PayloadData payload) {
        Intrinsics.checkNotNullParameter(payload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        FileUtil.INSTANCE.deleteFile(payload.getSidecarData().getDataFilePath());
        this.dbHelper.deletePayload(payload.getNonce());
        printPayloads("Delete payload and associated files");
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void updateCredential(ConversationCredentialProvider credentialProvider) {
        Intrinsics.checkNotNullParameter(credentialProvider, "credentialProvider");
        this.dbHelper.updateCredential$apptentive_feedback_release(credentialProvider);
    }

    @Override // apptentive.com.android.feedback.payload.PayloadQueue
    public void invalidateCredential(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.dbHelper.invalidateCredential(tag);
    }

    private final void printPayloads(String title) {
        String str;
        String str2;
        if (Log.canLog(LogLevel.Verbose)) {
            try {
                List<PayloadData> payloads$apptentive_feedback_release = this.dbHelper.readPayloads$apptentive_feedback_release();
                if (payloads$apptentive_feedback_release.isEmpty()) {
                    Log.v(LogTags.INSTANCE.getPAYLOADS(), title + " (0)");
                    return;
                }
                List listListOf = CollectionsKt.listOf(new Object[]{"nonce", "type", "tag", "token", "data"});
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
                    if (token == null) {
                        str2 = "null";
                    } else if (Intrinsics.areEqual(token, "embedded")) {
                        str2 = "embedded";
                    } else {
                        str2 = "JWT";
                    }
                    arrayList.add(new Object[]{payloadData.getNonce(), payloadData.getType(), payloadData.getTag(), str2, str});
                }
                Log.v(LogTags.INSTANCE.getPAYLOADS(), title + " (" + payloads$apptentive_feedback_release.size() + "):\n" + StringUtilsKt.createStringTable(CollectionsKt.plus(listListOf, arrayList)));
            } catch (Exception e) {
                Log.e(LogTags.INSTANCE.getPAYLOADS(), "Exception while printing payloads", e);
            }
        }
    }

    /* JADX INFO: compiled from: PersistentPayloadQueue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/payload/PersistentPayloadQueue$Companion;", "", "()V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Lapptentive/com/android/feedback/payload/PersistentPayloadQueue;", "context", "Landroid/content/Context;", "encryption", "Lapptentive/com/android/encryption/Encryption;", "clearCache", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PersistentPayloadQueue create(Context context, Encryption encryption, boolean clearCache) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(encryption, "encryption");
            PayloadSQLiteHelper payloadSQLiteHelper = new PayloadSQLiteHelper(context, encryption);
            if (clearCache) {
                payloadSQLiteHelper.deleteAllCachedPayloads$apptentive_feedback_release();
            }
            return new PersistentPayloadQueue(payloadSQLiteHelper);
        }
    }
}
