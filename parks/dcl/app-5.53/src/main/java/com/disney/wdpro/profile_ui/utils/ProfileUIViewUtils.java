package com.disney.wdpro.profile_ui.utils;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.base.Preconditions;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileUIViewUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ProfileUIViewUtils;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "resId", "", "setTextAppearance", "(Landroid/view/View;I)V", "Landroid/widget/TextView;", "textView", "", "text", "setText", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Landroid/widget/ImageView;", "imageView", "setImageDrawable", "(Landroid/widget/ImageView;I)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileUIViewUtils {
    public static final ProfileUIViewUtils INSTANCE = new ProfileUIViewUtils();

    private ProfileUIViewUtils() {
    }

    @JvmStatic
    public static final void setTextAppearance(View view, int resId) {
        Intrinsics.checkNotNullParameter(view, "view");
        Preconditions.checkArgument(view instanceof TextView, "The given View must be or inherit from TextView", new Object[0]);
        ((TextView) view).setTextAppearance(resId);
    }

    @JvmStatic
    public static final void setText(TextView textView, String text) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText(text);
        textView.setVisibility((text == null || text.length() == 0) ? 8 : 0);
    }

    @JvmStatic
    public static final void setImageDrawable(ImageView imageView, int resId) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setImageDrawable(imageView.getContext().getResources().getDrawable(resId, imageView.getContext().getApplicationContext().getTheme()));
    }
}
