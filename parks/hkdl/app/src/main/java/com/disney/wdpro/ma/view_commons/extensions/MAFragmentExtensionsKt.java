package com.disney.wdpro.ma.view_commons.extensions;

import androidx.fragment.app.Fragment;
import com.google.common.base.p;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\u0086\b¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"requireActivityAsImpl", "T", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;)Ljava/lang/Object;", "ma-view-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAFragmentExtensionsKt {
    public static final /* synthetic */ <T> T requireActivityAsImpl(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        T t = (T) fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(t, "requireActivity(...)");
        Intrinsics.reifiedOperationMarker(3, "T");
        boolean zNonNull = Objects.nonNull(t);
        Intrinsics.reifiedOperationMarker(4, "T");
        p.F(zNonNull, t + " must implement " + Object.class.getName(), new Object[0]);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t;
    }
}
