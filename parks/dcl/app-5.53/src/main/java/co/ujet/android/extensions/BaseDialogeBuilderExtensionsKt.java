package co.ujet.android.extensions;

import android.content.Context;
import co.ujet.android.app.common.DialogBuilder;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
public final class BaseDialogeBuilderExtensionsKt {
    public static final DialogBuilder a(DialogBuilder dialogBuilder, Context context) {
        Intrinsics.checkNotNullParameter(dialogBuilder, "<this>");
        if (Degrees.a(Degrees.a(context))) {
            dialogBuilder.d = DesignUtil.getDisplayMetrics(context).heightPixels;
            dialogBuilder.c = DesignUtil.getDisplayMetrics(context).widthPixels;
        }
        return dialogBuilder;
    }
}
