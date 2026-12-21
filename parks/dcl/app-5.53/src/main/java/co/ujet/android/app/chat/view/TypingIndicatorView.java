package co.ujet.android.app.chat.view;

import android.annotation.SuppressLint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.common.ui.TriangleView;
import co.ujet.android.ui.style.UjetStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/view/TypingIndicatorView;", "Landroid/widget/LinearLayout;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"ViewConstructor"})
public final class TypingIndicatorView extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypingIndicatorView(FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        View.inflate(fragmentActivity, R.layout.ujet_view_chat_typing_indicator, this);
        setFocusable(false);
        ((LinearLayout) findViewById(R.id.typing_indicator_background)).setBackgroundColor(ujetStyle.getChatFooterBackgroundColor());
        ((TriangleView) findViewById(R.id.triangle_view)).setColor(ujetStyle.getChatFooterBackgroundColor());
        ImageView imageView = (ImageView) findViewById(R.id.circle_image_view_1);
        int chatTypingIndicatorColor = ujetStyle.getChatTypingIndicatorColor();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(chatTypingIndicatorColor, mode);
        ((ImageView) findViewById(R.id.circle_image_view_2)).setColorFilter(ujetStyle.getChatTypingIndicatorColor(), mode);
        ((ImageView) findViewById(R.id.circle_image_view_3)).setColorFilter(ujetStyle.getChatTypingIndicatorColor(), mode);
    }
}
