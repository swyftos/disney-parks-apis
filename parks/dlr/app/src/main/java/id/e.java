package id;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\f\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lid/e;", "Lid/a;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "A", "Ljava/lang/String;", "B", "()Ljava/lang/String;", "inputBoxReceiverName", "C", "inputTextHint", "feedbackText", "D", "z", "feedbackImage", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e extends a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final String inputBoxReceiverName;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    private final String inputTextHint;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    private final String feedbackText;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @Nullable
    private final String feedbackImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull jd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        this.inputBoxReceiverName = bVar.a("adb_input_receiver");
        this.inputTextHint = bVar.getString("adb_input_txt");
        this.feedbackText = bVar.getString("adb_feedback_txt");
        this.feedbackImage = bVar.getString("adb_feedback_img");
    }

    @Nullable
    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getFeedbackText() {
        return this.feedbackText;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getInputBoxReceiverName() {
        return this.inputBoxReceiverName;
    }

    @Nullable
    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getInputTextHint() {
        return this.inputTextHint;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getFeedbackImage() {
        return this.feedbackImage;
    }
}
