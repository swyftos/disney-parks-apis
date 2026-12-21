package co.ujet.android.common.util;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.app.error.ResizeTextDialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/TouchEventUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class TouchEventUtil {
    public static boolean a;

    public static void a(final View view, final String str, final FragmentManager fragmentManager) {
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.ujet.android.common.util.TouchEventUtil$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return TouchEventUtil.a(str, view, fragmentManager, view2);
            }
        });
    }

    public static final boolean a(String str, View view, final FragmentManager fragmentManager, View view2) {
        Intrinsics.checkNotNullParameter(str, "$message");
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(fragmentManager, "$manager");
        if (!a) {
            int i = ResizeTextDialogFragment.p;
            Intrinsics.checkNotNullParameter(str, "message");
            final ResizeTextDialogFragment resizeTextDialogFragment = new ResizeTextDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("dialog_message", str);
            resizeTextDialogFragment.setArguments(bundle);
            a(view, new Function0<Unit>() { // from class: co.ujet.android.common.util.TouchEventUtil$registerListeners$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final Object invoke() {
                    ResizeTextDialogFragment resizeTextDialogFragment2 = resizeTextDialogFragment;
                    FragmentManager fragmentManager2 = fragmentManager;
                    resizeTextDialogFragment2.getClass();
                    Intrinsics.checkNotNullParameter(fragmentManager2, "fragmentManager");
                    resizeTextDialogFragment2.a(fragmentManager2);
                    return Unit.INSTANCE;
                }
            });
            resizeTextDialogFragment.show(fragmentManager, "Resize Text Dialog Fragment");
        }
        a = true;
        return false;
    }

    public static void a(View view, final Function0 function0) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: co.ujet.android.common.util.TouchEventUtil$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return TouchEventUtil.a(function0, view2, motionEvent);
            }
        });
    }

    public static final boolean a(Function0 function0, View view, MotionEvent motionEvent) {
        view.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 && a) {
            if (function0 != null) {
                function0.invoke();
            }
            a = false;
        }
        return false;
    }
}
