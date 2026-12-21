package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextModalInteraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB[\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\u0002`\u000f0\f¢\u0006\u0002\u0010\u0010J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016R)\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\u0002`\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006 "}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "title", "body", "maxHeight", "", "richContent", "Lapptentive/com/android/feedback/textmodal/RichContent;", "actions", "", "", "", "Lapptentive/com/android/feedback/textmodal/TextModalActionConfiguration;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILapptentive/com/android/feedback/textmodal/RichContent;Ljava/util/List;)V", "getActions", "()Ljava/util/List;", "getBody", "()Ljava/lang/String;", "getMaxHeight", "()I", "getRichContent", "()Lapptentive/com/android/feedback/textmodal/RichContent;", "getTitle", "equals", "", "other", "hashCode", "toString", "Companion", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalInteraction extends Interaction {
    public static final String TAG = "APPTENTIVE_NOTE_DIALOG";
    private final List<Map<String, Object>> actions;
    private final String body;
    private final int maxHeight;
    private final RichContent richContent;
    private final String title;

    public /* synthetic */ TextModalInteraction(String str, String str2, String str3, int i, RichContent richContent, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? 100 : i, (i2 & 16) != 0 ? null : richContent, list);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final RichContent getRichContent() {
        return this.richContent;
    }

    public final List<Map<String, Object>> getActions() {
        return this.actions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TextModalInteraction(String str, String str2, String str3, int i, RichContent richContent, List<? extends Map<String, ? extends Object>> list) {
        super(str, InteractionType.INSTANCE.getTextModal());
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "actions");
        this.title = str2;
        this.body = str3;
        this.maxHeight = i;
        this.richContent = richContent;
        this.actions = list;
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    public String toString() {
        return TextModalInteraction.class.getSimpleName() + " (id=" + getId() + ", title=\"" + this.title + "\", body=\"" + this.body + "\", richContent=\"" + this.richContent + "\", actions=" + this.actions + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextModalInteraction)) {
            return false;
        }
        TextModalInteraction textModalInteraction = (TextModalInteraction) other;
        return Intrinsics.areEqual(this.title, textModalInteraction.title) && Intrinsics.areEqual(this.body, textModalInteraction.body) && this.maxHeight == textModalInteraction.maxHeight && Intrinsics.areEqual(this.richContent, textModalInteraction.richContent) && Intrinsics.areEqual(this.actions, textModalInteraction.actions);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.body;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.maxHeight) * 31) + this.actions.hashCode()) * 31;
        RichContent richContent = this.richContent;
        return iHashCode2 + (richContent != null ? richContent.hashCode() : 0);
    }
}
