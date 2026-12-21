package co.ujet.android.extensions;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
public final class FragmentExtensionsKt {
    public static final void a(Fragment fragment, int i, Function1 function1, Function1 function2) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function1, "menuItemCallback");
        Intrinsics.checkNotNullParameter(function2, "itemSelectedCallback");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "viewLifecycleOwner");
        FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1 fragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1 = new FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1(i, null, function1, activity, function2);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.core.view.MenuHost");
        activity.addMenuProvider(fragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1, viewLifecycleOwner);
    }
}
