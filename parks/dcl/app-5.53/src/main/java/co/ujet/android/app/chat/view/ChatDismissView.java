package co.ujet.android.app.chat.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.SystemMessageStyle;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lco/ujet/android/app/chat/view/ChatDismissView;", "Landroid/widget/LinearLayout;", "Lkotlin/Function0;", "", "listener", "setResumeChatButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setNewChatButtonClickListener", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatDismissView extends LinearLayout {
    public Function0 a;
    public Function0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatDismissView(FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        BorderStyle border;
        Integer width;
        ChatStyles chatStyles;
        SystemMessageStyle systemMessages;
        ChatStyles chatStyles2;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        View.inflate(fragmentActivity, R.layout.ujet_view_chat_dismiss, this);
        setFocusable(false);
        TextView textView = (TextView) findViewById(R.id.message_text_view);
        Intrinsics.checkNotNullExpressionValue(textView, "messageTextView");
        UjetViewStyler.styleSecondaryText(ujetStyle, textView);
        UjetViewStyler.overrideTypeface(ujetStyle, textView);
        UjetStylesOptions ujetStylesOptions = Configuration.Companion.a().v;
        ButtonStyle buttonStyle = null;
        SystemMessageStyle systemMessages2 = (ujetStylesOptions == null || (chatStyles2 = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles2.getSystemMessages();
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.updateFontStyle((Context) fragmentActivity, textView, systemMessages2 != null ? systemMessages2.getFont() : null, ujetStyle);
        styleUtil.updateBackgroundStyle(textView, systemMessages2 != null ? systemMessages2.getBackgroundColor() : null, systemMessages2 != null ? systemMessages2.getCornerRadius() : null, systemMessages2 != null ? systemMessages2.getBorder() : null);
        Integer textPaddingWithInBorder = styleUtil.getTextPaddingWithInBorder(fragmentActivity, systemMessages2 != null ? systemMessages2.getCornerRadius() : null, systemMessages2 != null ? systemMessages2.getBorder() : null);
        int iIntValue = textPaddingWithInBorder != null ? textPaddingWithInBorder.intValue() : 0;
        textView.setPaddingRelative(textView.getPaddingStart() + iIntValue, textView.getPaddingTop() + iIntValue, textView.getPaddingEnd() + iIntValue, textView.getPaddingBottom() + iIntValue);
        UjetStylesOptions ujetStylesOptions2 = Configuration.Companion.a().v;
        if (ujetStylesOptions2 != null && (chatStyles = ujetStylesOptions2.getChatStyles()) != null && (systemMessages = chatStyles.getSystemMessages()) != null) {
            buttonStyle = systemMessages.getButtonStyle();
        }
        if (buttonStyle != null && (border = buttonStyle.getBorder()) != null && (width = border.getWidth()) != null) {
            int iIntValue2 = width.intValue();
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i = (iIntValue2 / 20) + (iIntValue2 / 3);
            gradientDrawable.setSize((int) DesignUtil.dpToPx((Context) fragmentActivity, i), (int) DesignUtil.dpToPx((Context) fragmentActivity, i));
            MaterialButtonToggleGroup materialButtonToggleGroup = (CustomMaterialButtonToggleGroup) findViewById(R.id.button_group_layout);
            materialButtonToggleGroup.setDividerDrawable(gradientDrawable);
            materialButtonToggleGroup.setShowDividers(2);
        }
        MaterialButton materialButton = (MaterialButton) findViewById(R.id.resume_chat_button);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(materialButton, "this");
        ujetViewStyler.stylePrimaryButton(ujetStyle, materialButton);
        a(materialButton);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatDismissView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatDismissView.a(this.f$0, view);
            }
        });
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        String string = fragmentActivity.getString(R.string.ujet_chat_activate_text_talkback);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…t_activate_text_talkback)");
        accessibilityUtil.addButtonRoleToToggleButton(materialButton, string);
        MaterialButton materialButton2 = (MaterialButton) findViewById(R.id.new_chat_button);
        if (Configuration.Companion.a().y) {
            materialButton2.setVisibility(8);
        }
        Intrinsics.checkNotNullExpressionValue(materialButton2, "this");
        ujetViewStyler.stylePrimaryButton(ujetStyle, materialButton2);
        a(materialButton2);
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatDismissView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatDismissView.b(this.f$0, view);
            }
        });
        String string2 = fragmentActivity.getString(R.string.ujet_chat_activate_text_talkback);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…t_activate_text_talkback)");
        accessibilityUtil.addButtonRoleToToggleButton(materialButton2, string2);
    }

    public static final void a(ChatDismissView chatDismissView, View view) {
        Intrinsics.checkNotNullParameter(chatDismissView, "this$0");
        Function0 function0 = chatDismissView.a;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void b(ChatDismissView chatDismissView, View view) {
        Intrinsics.checkNotNullParameter(chatDismissView, "this$0");
        Function0 function0 = chatDismissView.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setNewChatButtonClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public final void setResumeChatButtonClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public final void a(MaterialButton materialButton) {
        ChatStyles chatStyles;
        SystemMessageStyle systemMessages;
        UjetStylesOptions ujetStylesOptions = Configuration.Companion.a().v;
        ButtonStyle buttonStyle = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null || (systemMessages = chatStyles.getSystemMessages()) == null) ? null : systemMessages.getButtonStyle();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        UjetStyle ujetStyleO = Injection.o(context);
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        styleUtil.updateFontStyle(context2, materialButton, buttonStyle != null ? buttonStyle.getFont() : null, ujetStyleO);
        styleUtil.updateBackgroundStyle(materialButton, buttonStyle != null ? buttonStyle.getBackgroundColor() : null, buttonStyle != null ? buttonStyle.getCornerRadius() : null, buttonStyle != null ? buttonStyle.getBorder() : null);
    }
}
