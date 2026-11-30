package com.disney.wdpro.photopasslib.ui.theme;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassChipColorsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import n1.h0;
import n1.w2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ln1/w2;", "Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassChipColors;", "LocalPhotoPassFilterChipColors", "Ln1/w2;", "getLocalPhotoPassFilterChipColors", "()Ln1/w2;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassChipColorsKt {

    @NotNull
    private static final w2<PhotoPassChipColors> LocalPhotoPassFilterChipColors = h0.j(new Function0() { // from class: y40.a
        public final Object invoke() {
            return PhotoPassChipColorsKt.LocalPhotoPassFilterChipColors$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPassChipColors LocalPhotoPassFilterChipColors$lambda$0() {
        long plum_900 = PhotoPassColorsKt.getPlum_900();
        i0.a aVar = i0.b;
        return new PhotoPassChipColors(plum_900, aVar.k(), aVar.k(), PhotoPassColorsKt.getPlum_900(), PhotoPassColorsKt.getPlum_300(), null);
    }

    @NotNull
    public static final w2<PhotoPassChipColors> getLocalPhotoPassFilterChipColors() {
        return LocalPhotoPassFilterChipColors;
    }
}
