package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.SystemMessageStyle;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/NotificationChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class NotificationChatMessageViewHolder extends ChatMessageViewHolder {
    /* JADX WARN: Illegal instructions before constructor call */
    public NotificationChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        super(chatAdapterInteractor, applicationContext, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) fragmentActivity, viewGroup, R.layout.ujet_view_chat_message_notification));
    }

    public final void a(String str, boolean z) {
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(str, "message");
        MarkdownTextView markdownTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.message);
        Intrinsics.checkNotNullExpressionValue(markdownTextViewFindViewById, "itemView.findViewById(R.id.message)");
        MarkdownTextView markdownTextView = markdownTextViewFindViewById;
        UjetViewStyler.styleSecondaryText(this.e, markdownTextView);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleSecondaryLinkText(this.e, markdownTextView);
        UjetViewStyler.overrideTypeface(this.e, markdownTextView);
        markdownTextView.setGravity(17);
        if (z) {
            ujetViewStyler.styleRemoteChatText(this.e, markdownTextView);
            ujetViewStyler.styleRemoteChatLinkText(this.e, markdownTextView, true);
            List list = MarkdownUtil.a;
            MarkdownUtil.a(this.d, markdownTextView, str, null, false, 120);
        } else {
            markdownTextView.setText(HtmlCompat.fromHtml(str, 0));
        }
        UjetStylesOptions ujetStylesOptions = this.b.v;
        SystemMessageStyle systemMessages = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getSystemMessages();
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.updateFontStyle(this.d, (TextView) markdownTextView, systemMessages != null ? systemMessages.getFont() : null, this.e);
        styleUtil.updateBackgroundStyle((TextView) markdownTextView, systemMessages != null ? systemMessages.getBackgroundColor() : null, systemMessages != null ? systemMessages.getCornerRadius() : null, systemMessages != null ? systemMessages.getBorder() : null);
        Integer textPaddingWithInBorder = styleUtil.getTextPaddingWithInBorder(this.d, systemMessages != null ? systemMessages.getCornerRadius() : null, systemMessages != null ? systemMessages.getBorder() : null);
        int iIntValue = textPaddingWithInBorder != null ? textPaddingWithInBorder.intValue() : 0;
        markdownTextView.setPaddingRelative(markdownTextView.getPaddingStart() + iIntValue, markdownTextView.getPaddingTop() + iIntValue, markdownTextView.getPaddingEnd() + iIntValue, markdownTextView.getPaddingBottom() + iIntValue);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        accessibilityUtil.updateAccessibilityAction(markdownTextView, true, null);
        Object systemService = this.d.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        accessibilityUtil.invokeAnnouncementOnce((AccessibilityManager) systemService, getAdapterPosition(), markdownTextView.getText().toString());
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }
}
