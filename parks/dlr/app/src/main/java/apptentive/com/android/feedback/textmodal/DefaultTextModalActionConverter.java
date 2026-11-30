package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.feedback.engagement.Event;
import fb.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006j\u0002`\tH\u0016¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/textmodal/DefaultTextModalActionConverter;", "Lapptentive/com/android/feedback/textmodal/TextModalActionConverter;", "()V", "convert", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "config", "", "", "", "Lapptentive/com/android/feedback/textmodal/TextModalActionConfiguration;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultTextModalActionConverter implements TextModalActionConverter {
    @Override // apptentive.com.android.feedback.textmodal.TextModalActionConverter
    @NotNull
    public TextModalModel.Action convert(@NotNull Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String strC = h.c(config, "id");
        String strC2 = h.c(config, "label");
        String strC3 = h.c(config, "action");
        if (!Intrinsics.areEqual(strC3, TextModalViewModel.CODE_POINT_INTERACTION)) {
            if (Intrinsics.areEqual(strC3, "dismiss")) {
                return new TextModalModel.Action.Dismiss(strC, strC2);
            }
            throw new IllegalArgumentException("Unexpected action: " + strC3);
        }
        String strL = h.l(config, TextModalViewModel.CODE_POINT_EVENT, null, 2, null);
        if (strL != null) {
            return new TextModalModel.Action.Event(strC, strC2, Event.INSTANCE.parse(strL));
        }
        List<?> listA = h.a(config, "invokes");
        Intrinsics.checkNotNull(listA, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
        List<?> list = listA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TextModalActionConverterKt.convertInvocation((Map) it.next()));
        }
        return new TextModalModel.Action.Invoke(strC, strC2, arrayList);
    }
}
