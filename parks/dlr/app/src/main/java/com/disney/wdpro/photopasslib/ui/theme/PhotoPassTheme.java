package com.disney.wdpro.photopasslib.ui.theme;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassTheme;", "", "<init>", "()V", "Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;", "getTypography", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;", "typography", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassTheme.kt\ncom/disney/wdpro/photopasslib/ui/theme/PhotoPassTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,48:1\n75#2:49\n*S KotlinDebug\n*F\n+ 1 PhotoPassTheme.kt\ncom/disney/wdpro/photopasslib/ui/theme/PhotoPassTheme\n*L\n46#1:49\n*E\n"})
public final class PhotoPassTheme {
    public static final int $stable = 0;

    @NotNull
    public static final PhotoPassTheme INSTANCE = new PhotoPassTheme();

    private PhotoPassTheme() {
    }

    @JvmName(name = "getTypography")
    @NotNull
    public final PhotoPassFontSizes getTypography(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(168963151, i, -1, "com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme.<get-typography> (PhotoPassTheme.kt:45)");
        }
        PhotoPassFontSizes photoPassFontSizes = (PhotoPassFontSizes) mVar.l(PhotoPassFontSizesKt.getLocalPhotoPassFontSizes());
        if (w.P()) {
            w.X();
        }
        return photoPassFontSizes;
    }
}
