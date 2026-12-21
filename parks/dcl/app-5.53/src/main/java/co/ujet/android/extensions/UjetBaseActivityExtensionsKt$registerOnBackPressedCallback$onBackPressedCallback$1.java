package co.ujet.android.extensions;

import androidx.activity.OnBackPressedCallback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/extensions/UjetBaseActivityExtensionsKt$registerOnBackPressedCallback$onBackPressedCallback$1", "Landroidx/activity/OnBackPressedCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetBaseActivityExtensionsKt$registerOnBackPressedCallback$onBackPressedCallback$1 extends OnBackPressedCallback {
    public final /* synthetic */ Function0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjetBaseActivityExtensionsKt$registerOnBackPressedCallback$onBackPressedCallback$1(Function0 function0) {
        super(true);
        this.a = function0;
    }

    public final void handleOnBackPressed() {
        this.a.invoke();
    }
}
