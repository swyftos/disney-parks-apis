package co.ujet.android.app.common;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.commons.util.Preconditions;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/common/DialogBuilder;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class DialogBuilder {
    public final BaseDialogFragment a;
    public final UjetStyle b;
    public int c;
    public int d;
    public String e;
    public String f;
    public int g;
    public boolean h;
    public int i;
    public View j;
    public int k;
    public final ViewGroup l;
    public final Context m;

    public DialogBuilder(BaseDialogFragment baseDialogFragment, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(baseDialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        this.i = 1;
        Object objCheckNotNull = Preconditions.checkNotNull(baseDialogFragment);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(dialogFragment)");
        this.a = (BaseDialogFragment) objCheckNotNull;
        Object objCheckNotNull2 = Preconditions.checkNotNull(ujetStyle);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull2, "checkNotNull(ujetStyle)");
        this.b = (UjetStyle) objCheckNotNull2;
        View viewInflate = LayoutInflater.from(baseDialogFragment.getContext()).inflate(R.layout.ujet_base_dialog, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.l = viewGroup;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "baseDialogLayout.context");
        this.m = context;
        FragmentActivity activity = baseDialogFragment.getActivity();
        this.d = activity == null ? 0 : DesignUtil.getDisplayMetrics(activity).heightPixels - ((int) baseDialogFragment.getResources().getDimension(co.ujet.android.ui.R.dimen.ujet_dialog_top_margin));
        this.c = DesignUtil.getDisplayMetrics(context).widthPixels - ((int) context.getResources().getDimension(co.ujet.android.ui.R.dimen.ujet_dialog_outside_margin));
    }

    public abstract Dialog a();

    public final DialogBuilder a(boolean z) {
        this.i = z ? (this.i | 1) & (-3) : this.i & (-2);
        return this;
    }
}
