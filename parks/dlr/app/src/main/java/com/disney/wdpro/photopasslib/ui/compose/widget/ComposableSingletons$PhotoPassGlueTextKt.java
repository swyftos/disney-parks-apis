package com.disney.wdpro.photopasslib.ui.compose.widget;

import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$PhotoPassGlueTextKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassGlueTextKt INSTANCE = new ComposableSingletons$PhotoPassGlueTextKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$699060139 = v1.v.c(699060139, false, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.l
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGlueTextKt.lambda_699060139$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-910242754, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f37lambda$910242754 = v1.v.c(-910242754, false, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.m
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGlueTextKt.lambda__910242754$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$305284650 = v1.v.c(305284650, false, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.n
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGlueTextKt.lambda_305284650$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_305284650$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(305284650, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassGlueTextKt.lambda$305284650.<anonymous> (PhotoPassGlueText.kt:135)");
            }
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(null, new PhotoPassGlueTextSource.FromResource(R.string.pp_gallery_missing_photos_banner_header, new Object[]{3, 20, "Magic Kingdom"}), 0L, 0L, null, null, 0L, 0, 0, null, mVar, 0, 1021);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_699060139$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(699060139, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassGlueTextKt.lambda$699060139.<anonymous> (PhotoPassGlueText.kt:118)");
            }
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(null, new PhotoPassGlueTextSource.FromResource(R.string.pp_gallery_missing_photos_banner_header, null, 2, null), 0L, 0L, null, null, 0L, 0, 0, null, mVar, 0, 1021);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__910242754$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-910242754, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassGlueTextKt.lambda$-910242754.<anonymous> (PhotoPassGlueText.kt:126)");
            }
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(null, new PhotoPassGlueTextSource.FromString("Can't find your photos?"), 0L, 0L, null, null, 0L, 0, 0, null, mVar, 0, 1021);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-910242754$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m407getLambda$910242754$photopass_release() {
        return f37lambda$910242754;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$305284650$photopass_release() {
        return lambda$305284650;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$699060139$photopass_release() {
        return lambda$699060139;
    }
}
