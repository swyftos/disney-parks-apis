package com.disney.wdpro.photopasslib.gallery.ui.filter.ui;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import i1.jg;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p0.i3;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$PhotoPassGalleryFilterScreenKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassGalleryFilterScreenKt INSTANCE = new ComposableSingletons$PhotoPassGalleryFilterScreenKt();

    /* JADX INFO: renamed from: lambda$-245253059, reason: not valid java name */
    @NotNull
    private static Function3<f3, n1.m, Integer, Unit> f34lambda$245253059 = v1.v.c(-245253059, false, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PhotoPassGalleryFilterScreenKt.lambda__245253059$lambda$0((f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function3<f3, n1.m, Integer, Unit> lambda$1950663782 = v1.v.c(1950663782, false, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.b
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PhotoPassGalleryFilterScreenKt.lambda_1950663782$lambda$0((f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1950663782$lambda$0(f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Button");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1950663782, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.ComposableSingletons$PhotoPassGalleryFilterScreenKt.lambda$1950663782.<anonymous> (PhotoPassGalleryFilterScreen.kt:306)");
            }
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_cta_apply, mVar, 0)), p2.p(androidx.compose.ui.e.a, 0.0f, e3.e.a(R.dimen.pp_gallery_filter_ctas_vertical_padding, mVar, 0), 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVar, 6).mo444getButtonLargeXSAIIZE(), (n3.z) null, n3.e0.b.e(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 1573248, 0, 262056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__245253059$lambda$0(f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Button");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-245253059, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.ComposableSingletons$PhotoPassGalleryFilterScreenKt.lambda$-245253059.<anonymous> (PhotoPassGalleryFilterScreen.kt:284)");
            }
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_cta_reset, mVar, 0)), p2.p(androidx.compose.ui.e.a, 0.0f, e3.e.a(R.dimen.pp_gallery_filter_ctas_vertical_padding, mVar, 0), 1, (Object) null), PhotoPassColorsKt.getPhotoPassFilterGalleryResetButtonTextColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVar, 6).mo444getButtonLargeXSAIIZE(), (n3.z) null, n3.e0.b.e(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, x3.w.f(0), (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777087, (DefaultConstructorMarker) null), mVar, 1573248, 12582912, 130984);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-245253059$photopass_release, reason: not valid java name */
    public final Function3<f3, n1.m, Integer, Unit> m394getLambda$245253059$photopass_release() {
        return f34lambda$245253059;
    }

    @NotNull
    public final Function3<f3, n1.m, Integer, Unit> getLambda$1950663782$photopass_release() {
        return lambda$1950663782;
    }
}
