package co.ujet.android.app.chat.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatFragment$initChatOptionsMenuView$1;
import co.ujet.android.modulemanager.common.ui.domain.EndButtonStyle;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.extensions.ViewExtensionsKt;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import co.ujet.android.ui.widgets.UjetProgressBar;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0005\u0006J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/chat/view/ChatOptionsMenuView;", "Landroid/widget/LinearLayout;", "", "getEndChatButtonText", "()Ljava/lang/CharSequence;", "ChatMenuOptionsListener", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nChatOptionsMenuView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatOptionsMenuView.kt\nco/ujet/android/app/chat/view/ChatOptionsMenuView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,250:1\n260#2:251\n260#2:252\n260#2:253\n260#2:254\n*S KotlinDebug\n*F\n+ 1 ChatOptionsMenuView.kt\nco/ujet/android/app/chat/view/ChatOptionsMenuView\n*L\n105#1:251\n135#1:252\n139#1:253\n165#1:254\n*E\n"})
public final class ChatOptionsMenuView extends LinearLayout {
    public final ChatMenuOptionsListener a;
    public final TextView b;
    public final FancyButton c;
    public final LinearLayout d;
    public final UjetProgressBar e;
    public final ImageView f;
    public final CoroutineScope g;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/view/ChatOptionsMenuView$ChatMenuOptionsListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface ChatMenuOptionsListener {
        void a();

        void b();

        void c();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/chat/view/ChatOptionsMenuView$Companion;", "", "", "CLOSE_BUTTON", "Ljava/lang/String;", "DOWNLOAD_TRANSCRIPT", "END_CHAT_BUTTON", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:10:0x00a6  */
    public ChatOptionsMenuView(FragmentActivity fragmentActivity, boolean z, EndButtonStyle endButtonStyle, UjetStyle ujetStyle, final ChatFragment$initChatOptionsMenuView$1 chatFragment$initChatOptionsMenuView$1) {
        boolean z2;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(chatFragment$initChatOptionsMenuView$1, "listener");
        View.inflate(fragmentActivity, R.layout.ujet_view_chat_menu_options, this);
        setFocusable(false);
        this.a = chatFragment$initChatOptionsMenuView$1;
        View viewFindViewById = findViewById(R.id.title);
        TextView textView = (TextView) viewFindViewById;
        textView.setText(fragmentActivity.getString(R.string.ujet_chat_action_menu_title));
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView);
        textView.setTextColor(ujetStyle.getTextPrimaryColor());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<TextView>(R…xtPrimaryColor)\n        }");
        View viewFindViewById2 = findViewById(R.id.close_btn);
        TextView textView2 = (TextView) viewFindViewById2;
        textView2.setText(fragmentActivity.getString(R.string.ujet_chat_form_close));
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView2);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatOptionsMenuView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatOptionsMenuView.a(chatFragment$initChatOptionsMenuView$1, view);
            }
        });
        textView2.setTextColor(ujetStyle.getTextPrimaryColor());
        a(textView2, "closeButton");
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById<TextView>(R…, CLOSE_BUTTON)\n        }");
        this.b = textView2;
        View viewFindViewById3 = findViewById(R.id.ic_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.ic_back)");
        View viewFindViewById4 = findViewById(R.id.chat_ended_button);
        FancyButton fancyButton = (FancyButton) viewFindViewById4;
        Intrinsics.checkNotNullExpressionValue(fancyButton, "_init_$lambda$4");
        if (z) {
            z2 = true;
        } else {
            if (endButtonStyle != null ? Intrinsics.areEqual(endButtonStyle.getVisible(), Boolean.FALSE) : false) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        ViewExtensionsKt.setVisibility(fancyButton, z2, 8, 0);
        StyleUtil.INSTANCE.updateFontStyle((Context) fragmentActivity, fancyButton, endButtonStyle != null ? endButtonStyle.getFont() : null, ujetStyle);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatOptionsMenuView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatOptionsMenuView.b(chatFragment$initChatOptionsMenuView$1, view);
            }
        });
        a(fancyButton, "endChatButton");
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById<FancyButton…ND_CHAT_BUTTON)\n        }");
        this.c = fancyButton;
        View viewFindViewById5 = findViewById(R.id.download_transcript_container);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById5;
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatOptionsMenuView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatOptionsMenuView.a(this.f$0, chatFragment$initChatOptionsMenuView$1, view);
            }
        });
        TextView textView3 = (TextView) linearLayout.findViewById(R.id.download_transcript_text);
        textView3.setTextColor(ujetStyle.getTextPrimaryColor());
        Intrinsics.checkNotNullExpressionValue(textView3, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView3);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "this");
        a(linearLayout, "downloadTranscript");
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById<LinearLayou…OAD_TRANSCRIPT)\n        }");
        this.d = linearLayout;
        View viewFindViewById6 = findViewById(R.id.download_transcript_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(R.id.downlo…_transcript_progress_bar)");
        this.e = (UjetProgressBar) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.download_transcript_error_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(R.id.download_transcript_error_icon)");
        this.f = (ImageView) viewFindViewById7;
        this.g = CoroutineScopeKt.MainScope();
        View viewFindViewById8 = findViewById(R.id.chat_options_menu_container);
        Drawable drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.ujet_bottom_sheet_rounded_corner);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawable).setColor(ujetStyle.getPrimaryBackgroundColor());
        ((LinearLayout) viewFindViewById8).setBackground(drawable);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById<LinearLayou…kgroundDrawable\n        }");
    }

    public static final void b(ChatMenuOptionsListener chatMenuOptionsListener, View view) {
        Intrinsics.checkNotNullParameter(chatMenuOptionsListener, "$listener");
        chatMenuOptionsListener.c();
    }

    public final void a(View view, final String str) {
        view.setOnKeyListener(new View.OnKeyListener() { // from class: co.ujet.android.app.chat.view.ChatOptionsMenuView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return ChatOptionsMenuView.a(str, this, view2, i, keyEvent);
            }
        });
    }

    public final CharSequence getEndChatButtonText() {
        return this.c.getText();
    }

    public static final boolean a(String str, ChatOptionsMenuView chatOptionsMenuView, View view, int i, KeyEvent keyEvent) {
        ChatMenuOptionsListener chatMenuOptionsListener;
        View view2;
        ChatMenuOptionsListener chatMenuOptionsListener2;
        View view3;
        ChatMenuOptionsListener chatMenuOptionsListener3;
        Intrinsics.checkNotNullParameter(str, "$type");
        Intrinsics.checkNotNullParameter(chatOptionsMenuView, "this$0");
        int iHashCode = str.hashCode();
        if (iHashCode == -2008149019) {
            if (!str.equals("endChatButton") || keyEvent.getAction() != 0) {
                return false;
            }
            if (i == 19) {
                (chatOptionsMenuView.d.getVisibility() == 0 ? chatOptionsMenuView.d : chatOptionsMenuView.b).requestFocus();
            } else if (i == 66 && (chatMenuOptionsListener = chatOptionsMenuView.a) != null) {
                chatMenuOptionsListener.c();
            }
            return true;
        }
        if (iHashCode == -312699062) {
            if (!str.equals("closeButton") || keyEvent.getAction() != 0) {
                return false;
            }
            if (i == 20 || i == 61) {
                if (chatOptionsMenuView.d.getVisibility() == 0) {
                    view2 = chatOptionsMenuView.d;
                } else if (chatOptionsMenuView.c.getVisibility() == 0) {
                    view2 = chatOptionsMenuView.c;
                }
                view2.requestFocus();
            } else if (i == 66 && (chatMenuOptionsListener2 = chatOptionsMenuView.a) != null) {
                chatMenuOptionsListener2.a();
            }
            return true;
        }
        if (iHashCode != 293048926 || !str.equals("downloadTranscript") || keyEvent.getAction() != 0) {
            return false;
        }
        if (i != 19) {
            if (i == 20 || i == 61) {
                if (chatOptionsMenuView.c.getVisibility() == 0) {
                    view3 = chatOptionsMenuView.c;
                }
            } else if (i == 66 && (chatMenuOptionsListener3 = chatOptionsMenuView.a) != null) {
                chatMenuOptionsListener3.b();
            }
            return true;
        }
        view3 = chatOptionsMenuView.b;
        view3.requestFocus();
        return true;
    }

    public static final void a(ChatMenuOptionsListener chatMenuOptionsListener, View view) {
        Intrinsics.checkNotNullParameter(chatMenuOptionsListener, "$listener");
        chatMenuOptionsListener.a();
    }

    public static final void a(ChatOptionsMenuView chatOptionsMenuView, ChatMenuOptionsListener chatMenuOptionsListener, View view) {
        Intrinsics.checkNotNullParameter(chatOptionsMenuView, "this$0");
        Intrinsics.checkNotNullParameter(chatMenuOptionsListener, "$listener");
        chatOptionsMenuView.a(true, false);
        chatMenuOptionsListener.b();
    }

    public final void a(boolean z, boolean z2) {
        ViewExtensionsKt.setVisibility(this.e, z, 0, 8);
        this.d.setEnabled((z2 || z) ? false : true);
        if (z2) {
            ViewExtensionsKt.setVisibility(this.f, true, 0, 8);
            BuildersKt.launch$default(this.g, (CoroutineContext) null, (CoroutineStart) null, new ChatOptionsMenuView$updateDownloadButtonUI$1(this, null), 3, (Object) null);
        }
        this.d.setEnabled(!z);
    }
}
