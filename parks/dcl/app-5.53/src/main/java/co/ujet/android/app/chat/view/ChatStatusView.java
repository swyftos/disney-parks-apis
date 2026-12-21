package co.ujet.android.app.chat.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.modulemanager.common.ui.domain.ChatHeaderStyle;
import co.ujet.android.modulemanager.common.ui.domain.DividerStyle;
import co.ujet.android.modulemanager.common.ui.domain.FontStyle;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/view/ChatStatusView;", "Landroid/widget/LinearLayout;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChatStatusView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatStatusView.kt\nco/ujet/android/app/chat/view/ChatStatusView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final class ChatStatusView extends LinearLayout {
    public final UjetStyle a;
    public final ChatHeaderStyle b;
    public final String c;
    public final LinearLayout d;
    public final MarkdownTextView e;
    public final ImageView f;
    public final LinearLayout g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStatusView(FragmentActivity fragmentActivity, UjetStyle ujetStyle, ChatHeaderStyle chatHeaderStyle, String str) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter("", "message");
        this.a = ujetStyle;
        this.b = chatHeaderStyle;
        this.c = str;
        View.inflate(fragmentActivity, R.layout.ujet_view_chat_status, this);
        setFocusable(false);
        View viewFindViewById = findViewById(R.id.header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.header)");
        this.d = (LinearLayout) viewFindViewById;
        MarkdownTextView markdownTextViewFindViewById = findViewById(R.id.status_text);
        Intrinsics.checkNotNullExpressionValue(markdownTextViewFindViewById, "findViewById(R.id.status_text)");
        MarkdownTextView markdownTextView = markdownTextViewFindViewById;
        this.e = markdownTextView;
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleChatCustomTitleText(ujetStyle, markdownTextView);
        b("");
        View viewFindViewById2 = findViewById(R.id.agent_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.agent_avatar)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f = imageView;
        ujetViewStyler.applyAvatarBackgroundColor(ujetStyle, imageView);
        if (ujetStyle.getDefaultAvatar() != null) {
            imageView.setImageDrawable(ujetStyle.getDefaultAvatar());
        }
        View viewFindViewById3 = findViewById(R.id.divider_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.divider_line)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById3;
        this.g = linearLayout;
        linearLayout.setBackgroundColor(ujetStyle.getDividerBackgroundColor());
        a(chatHeaderStyle != null ? chatHeaderStyle.getTextContent() : null);
    }

    public final void a(String str) {
        Unit unit;
        Context context;
        String textContent;
        Boolean messageTrayVisible;
        ChatHeaderStyle chatHeaderStyle = this.b;
        this.d.setVisibility((chatHeaderStyle == null || (messageTrayVisible = chatHeaderStyle.getMessageTrayVisible()) == null) ? true : messageTrayVisible.booleanValue() ? 0 : 8);
        String str2 = this.c;
        FontStyle font = null;
        if (str2 != null && str2.length() != 0) {
            setVisibility(0);
            b(this.c);
            context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ChatHeaderStyle chatHeaderStyle2 = this.b;
            if (chatHeaderStyle2 != null) {
                font = chatHeaderStyle2.getFont();
            }
        } else {
            if (str == null || str.length() == 0) {
                setVisibility(8);
                return;
            }
            setVisibility(0);
            ChatHeaderStyle chatHeaderStyle3 = this.b;
            if (chatHeaderStyle3 == null || (textContent = chatHeaderStyle3.getTextContent()) == null) {
                unit = null;
            } else {
                b(textContent);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                b(str);
            }
            context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ChatHeaderStyle chatHeaderStyle4 = this.b;
            if (chatHeaderStyle4 != null) {
                font = chatHeaderStyle4.getFont();
            }
        }
        StyleUtil.INSTANCE.updateFontStyle(context, (TextView) this.e, font, this.a);
        a(this.b);
    }

    public final void b(String str) {
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleRemoteChatText(this.a, this.e);
        ujetViewStyler.styleRemoteChatLinkText(this.a, this.e, true);
        List list = MarkdownUtil.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        MarkdownUtil.a(context, this.e, str, null, true, 56);
    }

    public final void a(ChatHeaderStyle chatHeaderStyle) {
        DividerStyle divider;
        Integer width;
        DividerStyle divider2;
        this.f.setVisibility(chatHeaderStyle != null ? Intrinsics.areEqual(chatHeaderStyle.getAgentIconVisible(), Boolean.FALSE) : false ? 8 : 0);
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int colorResIdByName = styleUtil.getColorResIdByName(context, (chatHeaderStyle == null || (divider2 = chatHeaderStyle.getDivider()) == null) ? null : divider2.getColor());
        if (colorResIdByName != 0) {
            this.g.setBackgroundColor(ContextCompat.getColor(getContext(), colorResIdByName));
        }
        if (chatHeaderStyle == null || (divider = chatHeaderStyle.getDivider()) == null || (width = divider.getWidth()) == null) {
            return;
        }
        int iDpToPx = (int) this.a.dpToPx(width.intValue());
        LinearLayout linearLayout = this.g;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = iDpToPx;
        linearLayout.setLayoutParams(layoutParams);
    }
}
