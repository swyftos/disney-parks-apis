package co.ujet.android.app.common;

import android.os.Bundle;
import androidx.fragment.app.FragmentResultListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "resultBundle", "Landroid/os/Bundle;", "onFragmentResult"}, k = 3, mv = {1, 8, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nBasicAlertDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicAlertDialogFragment.kt\nco/ujet/android/app/common/BasicAlertDialogFragmentKt$showUniqueNow$5\n*L\n1#1,176:1\n*E\n"})
public final class BasicAlertDialogFragmentKt$showUniqueNow$5 implements FragmentResultListener {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nBasicAlertDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicAlertDialogFragment.kt\nco/ujet/android/app/common/BasicAlertDialogFragmentKt$showUniqueNow$5$WhenMappings\n*L\n1#1,176:1\n*E\n"})
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BasicAlertDialogFragment.Result.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public final void onFragmentResult(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(bundle, "resultBundle");
        throw null;
    }
}
