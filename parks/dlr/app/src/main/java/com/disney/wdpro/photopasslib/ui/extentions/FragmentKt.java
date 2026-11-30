package com.disney.wdpro.photopasslib.ui.extentions;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"canSafelyAccessView", "", "Landroidx/fragment/app/Fragment;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FragmentKt {
    public static final boolean canSafelyAccessView(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return fragment.isAdded() && fragment.getView() != null;
    }
}
