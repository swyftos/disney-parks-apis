package com.contentsquare.android.sdk;

import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0163g8 extends Lambda implements Function1<View, List<? extends SurfaceView>> {
    public static final C0163g8 a = new C0163g8();

    public C0163g8() {
        super(1);
    }

    public final Object invoke(Object obj) {
        Sequence children;
        Sequence map;
        Sequence sequenceFlattenSequenceOfIterable;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "child");
        if ((view instanceof SurfaceView) && view.getWidth() > 0 && ((SurfaceView) view).getHeight() > 0) {
            return CollectionsKt.listOf(view);
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        List list = (viewGroup == null || (children = ViewGroupKt.getChildren(viewGroup)) == null || (map = SequencesKt.map(children, a)) == null || (sequenceFlattenSequenceOfIterable = SequencesKt.flattenSequenceOfIterable(map)) == null) ? null : SequencesKt.toList(sequenceFlattenSequenceOfIterable);
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
