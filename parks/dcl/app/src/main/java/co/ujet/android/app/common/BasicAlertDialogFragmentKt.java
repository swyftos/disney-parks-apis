package co.ujet.android.app.common;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBasicAlertDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicAlertDialogFragment.kt\nco/ujet/android/app/common/BasicAlertDialogFragmentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
public final class BasicAlertDialogFragmentKt {
    public static final void a(DialogFragment dialogFragment, FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(dialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.findFragmentByTag(str) != null) {
            return;
        }
        dialogFragment.showNow(manager, str);
    }
}
