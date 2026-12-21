package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.model.InvocationData;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextModalModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eBI\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalModel;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "title", "body", "maxHeight", "", "richContent", "Lapptentive/com/android/feedback/textmodal/RichContent;", "actions", "", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILapptentive/com/android/feedback/textmodal/RichContent;Ljava/util/List;)V", "getActions", "()Ljava/util/List;", "getBody", "()Ljava/lang/String;", "getMaxHeight", "()I", "getRichContent", "()Lapptentive/com/android/feedback/textmodal/RichContent;", "getTitle", "equals", "", "other", "", "hashCode", "toString", "Action", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalModel extends Interaction {
    private final List<Action> actions;
    private final String body;
    private final int maxHeight;
    private final RichContent richContent;
    private final String title;

    public /* synthetic */ TextModalModel(String str, String str2, String str3, int i, RichContent richContent, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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

    public final List<Action> getActions() {
        return this.actions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TextModalModel(String str, String str2, String str3, int i, RichContent richContent, List<? extends Action> list) {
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
        return TextModalModel.class.getSimpleName() + " (id=" + getId() + ", title=\"" + this.title + "\", body=\"" + this.body + "\", richContent=" + this.richContent + ", actions=" + this.actions + ')';
    }

    /* JADX INFO: compiled from: TextModalModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "", "id", "", PushTemplateConstants.ActionButtons.LABEL, "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "equals", "", "other", "hashCode", "", "Dismiss", "Event", "Invoke", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action$Dismiss;", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action$Event;", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action$Invoke;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class Action {
        private final String id;
        private final String label;

        public /* synthetic */ Action(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        private Action(String str, String str2) {
            this.id = str;
            this.label = str2;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: compiled from: TextModalModel.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalModel$Action$Invoke;", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "id", "", PushTemplateConstants.ActionButtons.LABEL, "invocations", "", "Lapptentive/com/android/feedback/model/InvocationData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getInvocations", "()Ljava/util/List;", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Invoke extends Action {
            private final List<InvocationData> invocations;

            public final List<InvocationData> getInvocations() {
                return this.invocations;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Invoke(String str, String str2, List<InvocationData> list) {
                super(str, str2, null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
                Intrinsics.checkNotNullParameter(list, "invocations");
                this.invocations = list;
            }

            public String toString() {
                return Invoke.class.getSimpleName() + " (id=" + getId() + ", label=\"" + getLabel() + "\", invocations=" + this.invocations + ')';
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalModel.Action
            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Invoke) && super.equals(other) && Intrinsics.areEqual(this.invocations, ((Invoke) other).invocations);
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalModel.Action
            public int hashCode() {
                return (super.hashCode() * 31) + this.invocations.hashCode();
            }
        }

        /* JADX INFO: compiled from: TextModalModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalModel$Action$Dismiss;", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "id", "", PushTemplateConstants.ActionButtons.LABEL, "(Ljava/lang/String;Ljava/lang/String;)V", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dismiss extends Action {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Dismiss(String str, String str2) {
                super(str, str2, null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
            }
        }

        /* JADX INFO: compiled from: TextModalModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalModel$Action$Event;", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "id", "", PushTemplateConstants.ActionButtons.LABEL, TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/engagement/Event;", "(Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/engagement/Event;)V", "getEvent", "()Lapptentive/com/android/feedback/engagement/Event;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Event extends Action {
            private final apptentive.com.android.feedback.engagement.Event event;

            public final apptentive.com.android.feedback.engagement.Event getEvent() {
                return this.event;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Event(String str, String str2, apptentive.com.android.feedback.engagement.Event event) {
                super(str, str2, null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
                Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
                this.event = event;
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.areEqual(this.id, action.id) && Intrinsics.areEqual(this.label, action.label);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.label.hashCode();
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextModalModel)) {
            return false;
        }
        TextModalModel textModalModel = (TextModalModel) other;
        return Intrinsics.areEqual(this.title, textModalModel.title) && Intrinsics.areEqual(this.body, textModalModel.body) && this.maxHeight == textModalModel.maxHeight && Intrinsics.areEqual(this.richContent, textModalModel.richContent) && Intrinsics.areEqual(this.actions, textModalModel.actions);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.body;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.maxHeight) * 31;
        RichContent richContent = this.richContent;
        return ((iHashCode2 + (richContent != null ? richContent.hashCode() : 0)) * 31) + this.actions.hashCode();
    }
}
