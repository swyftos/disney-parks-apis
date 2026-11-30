package ak;

import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes13.dex */
public final class dh extends Lambda implements Function1<View, List<? extends SurfaceView>> {
    public static final dh l = new dh();

    public dh() {
        super(1);
    }

    public final Object invoke(Object obj) {
        Sequence sequenceA;
        Sequence map;
        Sequence sequenceFlattenSequenceOfIterable;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "child");
        if ((view instanceof SurfaceView) && view.getWidth() > 0 && ((SurfaceView) view).getHeight() > 0) {
            return CollectionsKt.listOf(view);
        }
        List list = null;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null && (sequenceA = androidx.core.view.x0.a(viewGroup)) != null && (map = SequencesKt.map(sequenceA, l)) != null && (sequenceFlattenSequenceOfIterable = SequencesKt.flattenSequenceOfIterable(map)) != null) {
            list = SequencesKt.toList(sequenceFlattenSequenceOfIterable);
        }
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
