package co.ujet.android.common.util;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/common/util/TouchEventUtil$handleLongPressAndReleaseEvents$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class TouchEventUtil$handleLongPressAndReleaseEvents$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ String b;
    public final /* synthetic */ FragmentManager c;

    public TouchEventUtil$handleLongPressAndReleaseEvents$1(View view, String str, FragmentManager fragmentManager) {
        this.a = view;
        this.b = str;
        this.c = fragmentManager;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        TouchEventUtil.a(this.a, this.b, this.c);
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
