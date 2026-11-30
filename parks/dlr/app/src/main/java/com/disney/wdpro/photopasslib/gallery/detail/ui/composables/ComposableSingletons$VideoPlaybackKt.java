package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$VideoPlaybackKt {

    @NotNull
    public static final ComposableSingletons$VideoPlaybackKt INSTANCE = new ComposableSingletons$VideoPlaybackKt();

    /* JADX INFO: renamed from: lambda$-97591615, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f18lambda$97591615 = v1.v.c(-97591615, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VideoPlaybackKt.lambda__97591615$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1167701208, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f16lambda$1167701208 = v1.v.c(-1167701208, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VideoPlaybackKt.lambda__1167701208$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1847320743, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f17lambda$1847320743 = v1.v.c(-1847320743, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VideoPlaybackKt.lambda__1847320743$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1167701208$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1167701208, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.ComposableSingletons$VideoPlaybackKt.lambda$-1167701208.<anonymous> (VideoPlayback.kt:152)");
            }
            VideoPlaybackKt.PlaceholderPoster(mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1847320743$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1847320743, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.ComposableSingletons$VideoPlaybackKt.lambda$-1847320743.<anonymous> (VideoPlayback.kt:164)");
            }
            VideoPlaybackKt.PlaceholderPoster(mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__97591615$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-97591615, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.ComposableSingletons$VideoPlaybackKt.lambda$-97591615.<anonymous> (VideoPlayback.kt:140)");
            }
            VideoPlaybackKt.PlaceholderPoster(mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1167701208$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m248getLambda$1167701208$photopass_release() {
        return f16lambda$1167701208;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1847320743$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m249getLambda$1847320743$photopass_release() {
        return f17lambda$1847320743;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-97591615$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m250getLambda$97591615$photopass_release() {
        return f18lambda$97591615;
    }
}
