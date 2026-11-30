package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.core.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextModalModelFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalInteractionProvider;", "Lapptentive/com/android/core/Provider;", "Lapptentive/com/android/feedback/textmodal/TextModalModelFactory;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", "(Lapptentive/com/android/feedback/textmodal/TextModalInteraction;)V", "getInteraction", "()Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", "get", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalInteractionProvider implements Provider<TextModalModelFactory> {
    private final TextModalInteraction interaction;

    public TextModalInteractionProvider(TextModalInteraction interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.interaction = interaction;
    }

    public final TextModalInteraction getInteraction() {
        return this.interaction;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.core.Provider
    public TextModalModelFactory get() {
        return new TextModalModelFactory() { // from class: apptentive.com.android.feedback.textmodal.TextModalInteractionProvider.get.1
            @Override // apptentive.com.android.feedback.textmodal.TextModalModelFactory
            public TextModalModel getTextModalModel() {
                String id = TextModalInteractionProvider.this.getInteraction().getId();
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
                return new TextModalModel(id, title, body, maxHeight, richContent, arrayList);
            }
        };
    }
}
