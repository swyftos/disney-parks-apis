package com.disney.wdpro.dine.mvvm.common.view.ext;

import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\u0086\b¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"findFragmentByTypeName", "T", "Landroidx/fragment/app/FragmentManager;", "(Landroidx/fragment/app/FragmentManager;)Ljava/lang/Object;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FragmentManagerExtensionsKt {
    public static final /* synthetic */ <T> T findFragmentByTypeName(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) fragmentManager.o0(Object.class.getName());
        Intrinsics.reifiedOperationMarker(2, "T");
        return t;
    }
}
