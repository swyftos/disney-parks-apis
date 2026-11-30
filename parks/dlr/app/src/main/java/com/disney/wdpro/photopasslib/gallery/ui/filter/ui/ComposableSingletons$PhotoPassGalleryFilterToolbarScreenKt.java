package com.disney.wdpro.photopasslib.gallery.ui.filter.ui;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.i3;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt INSTANCE = new ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$836350082 = v1.v.c(836350082, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.c
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.lambda_836350082$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$760802346 = v1.v.c(760802346, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.d
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.lambda_760802346$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-441980730, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f35lambda$441980730 = v1.v.c(-441980730, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.e
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.lambda__441980730$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_760802346$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(760802346, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.lambda$760802346.<anonymous> (PhotoPassGalleryFilterToolbarScreen.kt:234)");
            }
            d1.c(e3.d.c(R.drawable.pp_x_rounded_close, mVar, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar, 48, ProfilePreference.MAGIC_BAND_LINKED_REQUEST_CODE);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_836350082$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(836350082, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.lambda$836350082.<anonymous> (PhotoPassGalleryFilterToolbarScreen.kt:191)");
            }
            androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.c(i3.r(androidx.compose.ui.e.a, e3.e.a(R.dimen.pp_gallery_filter_fnf_toggle_thumb_size, mVar, 0)), androidx.compose.ui.graphics.i0.b.k(), o0.h.g()), mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__441980730$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-441980730, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.lambda$-441980730.<anonymous> (PhotoPassGalleryFilterToolbarScreen.kt:263)");
            }
            d1.c(e3.d.c(R.drawable.pp_x_rounded_close, mVar, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar, 48, ProfilePreference.MAGIC_BAND_LINKED_REQUEST_CODE);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-441980730$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m395getLambda$441980730$photopass_release() {
        return f35lambda$441980730;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$760802346$photopass_release() {
        return lambda$760802346;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$836350082$photopass_release() {
        return lambda$836350082;
    }
}
