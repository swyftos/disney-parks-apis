package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.core.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalInteractionProvider;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/textmodal/TextModalModelFactory;", "Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", TextModalViewModel.CODE_POINT_INTERACTION, "<init>", "(Lapptentive/com/android/feedback/textmodal/TextModalInteraction;)V", "get", "()Lapptentive/com/android/feedback/textmodal/TextModalModelFactory;", "Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", "getInteraction", "()Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalInteractionProvider implements s<TextModalModelFactory> {

    @NotNull
    private final TextModalInteraction interaction;

    public TextModalInteractionProvider(@NotNull TextModalInteraction textModalInteraction) {
        Intrinsics.checkNotNullParameter(textModalInteraction, TextModalViewModel.CODE_POINT_INTERACTION);
        this.interaction = textModalInteraction;
    }

    @NotNull
    public final TextModalInteraction getInteraction() {
        return this.interaction;
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TextModalModelFactory m189get() {
        return new TextModalModelFactory() { // from class: apptentive.com.android.feedback.textmodal.TextModalInteractionProvider.get.1
            @Override // apptentive.com.android.feedback.textmodal.TextModalModelFactory
            @NotNull
            public TextModalModel getTextModalModel() {
                String id2 = TextModalInteractionProvider.this.getInteraction().getId();
                String title = TextModalInteractionProvider.this.getInteraction().getTitle();
                String body = TextModalInteractionProvider.this.getInteraction().getBody();
                int maxHeight = TextModalInteractionProvider.this.getInteraction().getMaxHeight();
                RichContent richContent = TextModalInteractionProvider.this.getInteraction().getRichContent();
                List<Map<String, Object>> actions = TextModalInteractionProvider.this.getInteraction().getActions();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions, 10));
                Iterator<T> it = actions.iterator();
                while (it.hasNext()) {
                    arrayList.add(new DefaultTextModalActionConverter().convert((Map) it.next()));
                }
                return new TextModalModel(id2, title, body, maxHeight, richContent, arrayList);
            }
        };
    }
}
