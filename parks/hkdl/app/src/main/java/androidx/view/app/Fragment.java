package androidx.view.app;

import androidx.view.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.navigation.fragment.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/fragment/app/Fragment;", "Landroidx/navigation/n0;", "a", "(Landroidx/fragment/app/Fragment;)Landroidx/navigation/n0;", "navigation-fragment_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Fragment {
    public static final n0 a(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return NavHostFragment.INSTANCE.d(fragment);
    }
}
