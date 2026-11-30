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

/* JADX INFO: loaded from: classes2.dex */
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

    public static final boolean a(String message, View view, final FragmentManager manager, View view2) {
        Intrinsics.checkNotNullParameter(message, "$message");
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(manager, "$manager");
        if (!a) {
            int i = ResizeTextDialogFragment.p;
            Intrinsics.checkNotNullParameter(message, "message");
            final ResizeTextDialogFragment resizeTextDialogFragment = new ResizeTextDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("dialog_message", message);
            resizeTextDialogFragment.setArguments(bundle);
            a(view, new Function0<Unit>() { // from class: co.ujet.android.common.util.TouchEventUtil$registerListeners$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    ResizeTextDialogFragment resizeTextDialogFragment2 = resizeTextDialogFragment;
                    FragmentManager fragmentManager = manager;
                    resizeTextDialogFragment2.getClass();
                    Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                    resizeTextDialogFragment2.a(fragmentManager);
                    return Unit.INSTANCE;
                }
            });
            resizeTextDialogFragment.show(manager, "Resize Text Dialog Fragment");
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
