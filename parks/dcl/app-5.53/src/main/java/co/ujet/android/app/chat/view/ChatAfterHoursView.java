package co.ujet.android.app.chat.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.internal.Configuration;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.SystemMessageStyle;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\f\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lco/ujet/android/app/chat/view/ChatAfterHoursView;", "Landroid/widget/LinearLayout;", "Lkotlin/Function0;", "", "listener", "setRestartChatButtonClickListener$ujet_basicRelease", "(Lkotlin/jvm/functions/Function0;)V", "setRestartChatButtonClickListener", "", "afterHourMessage", "setMessage$ujet_basicRelease", "(Ljava/lang/String;)V", "setMessage", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"ViewConstructor"})
public final class ChatAfterHoursView extends LinearLayout {
    public final UjetStyle a;
    public Function0 b;
    public final MarkdownTextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatAfterHoursView(FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        ChatStyles chatStyles;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        this.a = ujetStyle;
        View.inflate(fragmentActivity, R.layout.ujet_view_chat_after_hours, this);
        setFocusable(false);
        UjetStylesOptions ujetStylesOptions = Configuration.Companion.a().v;
        SystemMessageStyle systemMessages = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getSystemMessages();
        MarkdownTextView markdownTextViewFindViewById = findViewById(R.id.after_hours_message);
        Intrinsics.checkNotNullExpressionValue(markdownTextViewFindViewById, "this");
        UjetViewStyler.styleSecondaryText(ujetStyle, markdownTextViewFindViewById);
        UjetViewStyler.overrideTypeface(ujetStyle, markdownTextViewFindViewById);
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.updateFontStyle((Context) fragmentActivity, (TextView) markdownTextViewFindViewById, systemMessages != null ? systemMessages.getFont() : null, ujetStyle);
        styleUtil.updateBackgroundStyle((TextView) markdownTextViewFindViewById, systemMessages != null ? systemMessages.getBackgroundColor() : null, systemMessages != null ? systemMessages.getCornerRadius() : null, systemMessages != null ? systemMessages.getBorder() : null);
        Integer textPaddingWithInBorder = styleUtil.getTextPaddingWithInBorder(fragmentActivity, systemMessages != null ? systemMessages.getCornerRadius() : null, systemMessages != null ? systemMessages.getBorder() : null);
        int iIntValue = textPaddingWithInBorder != null ? textPaddingWithInBorder.intValue() : 0;
        markdownTextViewFindViewById.setPaddingRelative(markdownTextViewFindViewById.getPaddingStart() + iIntValue, markdownTextViewFindViewById.getPaddingTop() + iIntValue, markdownTextViewFindViewById.getPaddingEnd() + iIntValue, markdownTextViewFindViewById.getPaddingBottom() + iIntValue);
        this.c = markdownTextViewFindViewById;
        FancyButton fancyButton = (FancyButton) findViewById(R.id.restart_button);
        fancyButton.setCustomTypeFace(ujetStyle.getTypeFace());
        ButtonStyle buttonStyle = systemMessages != null ? systemMessages.getButtonStyle() : null;
        Intrinsics.checkNotNullExpressionValue(fancyButton, "this");
        StyleUtil.updateFontStyle$default(styleUtil, (Context) fragmentActivity, fancyButton, buttonStyle != null ? buttonStyle.getFont() : null, (UjetStyle) null, 8, (Object) null);
        styleUtil.updateBackgroundStyle(fancyButton, buttonStyle != null ? buttonStyle.getBackgroundColor() : null, buttonStyle != null ? buttonStyle.getCornerRadius() : null, buttonStyle != null ? buttonStyle.getBorder() : null);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatAfterHoursView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatAfterHoursView.a(this.f$0, view);
            }
        });
    }

    public static final void a(ChatAfterHoursView chatAfterHoursView, View view) {
        Intrinsics.checkNotNullParameter(chatAfterHoursView, "this$0");
        Function0 function0 = chatAfterHoursView.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setMessage$ujet_basicRelease(String afterHourMessage) {
        TextView textView = this.c;
        if (textView != null) {
            UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
            ujetViewStyler.styleRemoteChatText(this.a, textView);
            ujetViewStyler.styleRemoteChatLinkText(this.a, textView, true);
            if (afterHourMessage != null) {
                List list = MarkdownUtil.a;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                MarkdownUtil.a(context, textView, afterHourMessage, "after_hours", false, 88);
            }
        }
    }

    public final void setRestartChatButtonClickListener$ujet_basicRelease(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }
}
