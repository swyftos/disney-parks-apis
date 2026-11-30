package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "isAccessibilityEnabled", "isGenuineSelection", "Lyk/a;", "currentlyAppliedLens", "tappedLens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/LensSelectionAction;", "resolveLensSelectionAction", "(ZZLyk/a;Lyk/a;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/LensSelectionAction;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ARPlusLensFragmentKt {
    @NotNull
    public static final LensSelectionAction resolveLensSelectionAction(boolean z, boolean z2, @Nullable yk.a aVar, @NotNull yk.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar2, "tappedLens");
        if (!z) {
            return LensSelectionAction.APPLY;
        }
        if (z2) {
            return PhotoPassExtensionsUtils.isSameLens(aVar, aVar2) ? LensSelectionAction.CAPTURE : LensSelectionAction.APPLY;
        }
        return LensSelectionAction.DISMISS;
    }
}
