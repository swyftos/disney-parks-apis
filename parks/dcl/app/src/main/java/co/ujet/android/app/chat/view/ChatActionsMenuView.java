package co.ujet.android.app.chat.view;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatFragment$initChatActionsMenuView$1;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.IconStyle;
import co.ujet.android.ui.extensions.ViewExtensionsKt;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\t\nJ\r\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lco/ujet/android/app/chat/view/ChatActionsMenuView;", "Landroid/widget/LinearLayout;", "getCoBrowseButtonView", "()Landroid/widget/LinearLayout;", "", "enabled", "", "setSendPhotoEnabled", "(Z)V", "ChatActionsMenuListener", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nChatActionsMenuView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatActionsMenuView.kt\nco/ujet/android/app/chat/view/ChatActionsMenuView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,284:1\n260#2:285\n260#2:286\n260#2:287\n260#2:288\n260#2:289\n260#2:290\n260#2:291\n260#2:292\n260#2:293\n*S KotlinDebug\n*F\n+ 1 ChatActionsMenuView.kt\nco/ujet/android/app/chat/view/ChatActionsMenuView\n*L\n123#1:285\n127#1:286\n153#1:287\n164#1:288\n191#1:289\n195#1:290\n224#1:291\n227#1:292\n230#1:293\n*E\n"})
public final class ChatActionsMenuView extends LinearLayout {
    public final ChatActionsMenuStyle a;
    public final ChatActionsMenuListener b;
    public final TextView c;
    public final LinearLayout d;
    public final LinearLayout e;
    public final LinearLayout f;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/view/ChatActionsMenuView$ChatActionsMenuListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface ChatActionsMenuListener {
        void a();

        void b();

        void c();

        void d();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lco/ujet/android/app/chat/view/ChatActionsMenuView$Companion;", "", "", "CLOSE_BUTTON", "Ljava/lang/String;", "COBROWSE", "SELECT_PHOTO_FROM_LIBRARY", "TAKE_PHOTO", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatActionsMenuView(FragmentActivity context, UjetStyle ujetStyle, UjetStylesOptions ujetStylesOptions, boolean z, final ChatFragment$initChatActionsMenuView$1 listener) {
        IconStyle selectPhotoFromLibraryIcon;
        IconStyle cameraIcon;
        IconStyle cameraIcon2;
        IconStyle selectPhotoFromLibraryIcon2;
        IconStyle cobrowseIcon;
        ChatStyles chatStyles;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View.inflate(context, R.layout.ujet_view_chat_menu_actions, this);
        setFocusable(false);
        this.b = listener;
        String icon = null;
        ChatActionsMenuStyle chatActionsMenuStyle = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getChatActionsMenuStyle();
        this.a = chatActionsMenuStyle;
        View viewFindViewById = findViewById(R.id.title);
        TextView textView = (TextView) viewFindViewById;
        textView.setText(context.getString(R.string.ujet_chat_action_menu_title));
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView);
        textView.setTextColor(ujetStyle.getTextPrimaryColor());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<TextView>(R…xtPrimaryColor)\n        }");
        View viewFindViewById2 = findViewById(R.id.close_btn);
        TextView textView2 = (TextView) viewFindViewById2;
        textView2.setText(context.getString(R.string.ujet_chat_form_close));
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView2);
        textView2.setTextColor(ujetStyle.getTextPrimaryColor());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatActionsMenuView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatActionsMenuView.b(listener, view);
            }
        });
        a(textView2, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById<TextView>(R…, CLOSE_BUTTON)\n        }");
        this.c = textView2;
        View viewFindViewById3 = findViewById(R.id.cobrowse_container);
        LinearLayout _init_$lambda$5 = (LinearLayout) viewFindViewById3;
        Intrinsics.checkNotNullExpressionValue(_init_$lambda$5, "_init_$lambda$5");
        boolean z2 = true;
        ViewExtensionsKt.setVisibility(_init_$lambda$5, (chatActionsMenuStyle == null || (cobrowseIcon = chatActionsMenuStyle.getCobrowseIcon()) == null || cobrowseIcon.getVisible()) ? false : true, 8, 0);
        _init_$lambda$5.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatActionsMenuView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatActionsMenuView.c(listener, view);
            }
        });
        TextView textView3 = (TextView) _init_$lambda$5.findViewById(R.id.cobrowse_text);
        textView3.setTextColor(ujetStyle.getTextPrimaryColor());
        Intrinsics.checkNotNullExpressionValue(textView3, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView3);
        a(_init_$lambda$5, "cobrowse");
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById<LinearLayou…this, COBROWSE)\n        }");
        this.d = _init_$lambda$5;
        View viewFindViewById4 = findViewById(R.id.select_photo_from_library_container);
        LinearLayout _init_$lambda$8 = (LinearLayout) viewFindViewById4;
        Intrinsics.checkNotNullExpressionValue(_init_$lambda$8, "_init_$lambda$8");
        ViewExtensionsKt.setVisibility(_init_$lambda$8, z || !(chatActionsMenuStyle == null || (selectPhotoFromLibraryIcon2 = chatActionsMenuStyle.getSelectPhotoFromLibraryIcon()) == null || selectPhotoFromLibraryIcon2.getVisible()), 8, 0);
        _init_$lambda$8.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatActionsMenuView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatActionsMenuView.d(listener, view);
            }
        });
        TextView textView4 = (TextView) _init_$lambda$8.findViewById(R.id.select_photo_from_library_text);
        textView4.setTextColor(ujetStyle.getTextPrimaryColor());
        Intrinsics.checkNotNullExpressionValue(textView4, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView4);
        _init_$lambda$8.setContentDescription(context.getString(R.string.ujet_chat_select_from_library));
        a(_init_$lambda$8, "selectPhotoFromLibrary");
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById<LinearLayou…O_FROM_LIBRARY)\n        }");
        this.e = _init_$lambda$8;
        View viewFindViewById5 = findViewById(R.id.take_photo_container);
        LinearLayout _init_$lambda$11 = (LinearLayout) viewFindViewById5;
        Intrinsics.checkNotNullExpressionValue(_init_$lambda$11, "_init_$lambda$11");
        if (!z && (chatActionsMenuStyle == null || (cameraIcon2 = chatActionsMenuStyle.getCameraIcon()) == null || cameraIcon2.getVisible())) {
            z2 = false;
        }
        ViewExtensionsKt.setVisibility(_init_$lambda$11, z2, 8, 0);
        _init_$lambda$11.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.view.ChatActionsMenuView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatActionsMenuView.a(listener, view);
            }
        });
        TextView textView5 = (TextView) _init_$lambda$11.findViewById(R.id.take_photo_text);
        textView5.setTextColor(ujetStyle.getTextPrimaryColor());
        Intrinsics.checkNotNullExpressionValue(textView5, "this");
        UjetViewStyler.overrideTypeface(ujetStyle, textView5);
        _init_$lambda$11.setContentDescription(context.getString(R.string.ujet_photo_take));
        a(_init_$lambda$11, "takePhoto");
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById<LinearLayou…is, TAKE_PHOTO)\n        }");
        this.f = _init_$lambda$11;
        View viewFindViewById6 = findViewById(R.id.take_photo_icon);
        ImageView imageView = (ImageView) viewFindViewById6;
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(imageView, "this");
        styleUtil.setButtonImageOfDefault(context, ujetStyle, imageView, (chatActionsMenuStyle == null || (cameraIcon = chatActionsMenuStyle.getCameraIcon()) == null) ? null : cameraIcon.getIcon(), R.drawable.ujet_ic_photo, false);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById<ImageView?>…c_photo, false)\n        }");
        View viewFindViewById7 = findViewById(R.id.select_photo_from_library_icon);
        ImageView imageView2 = (ImageView) viewFindViewById7;
        Intrinsics.checkNotNullExpressionValue(imageView2, "this");
        if (chatActionsMenuStyle != null && (selectPhotoFromLibraryIcon = chatActionsMenuStyle.getSelectPhotoFromLibraryIcon()) != null) {
            icon = selectPhotoFromLibraryIcon.getIcon();
        }
        styleUtil.setButtonImageOfDefault(context, ujetStyle, imageView2, icon, R.drawable.ujet_ic_photo_library, false);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById<ImageView?>…e\n            )\n        }");
    }

    public static final void b(ChatActionsMenuListener listener, View view) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.a();
    }

    public static final void c(ChatActionsMenuListener listener, View view) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.c();
    }

    public static final void d(ChatActionsMenuListener listener, View view) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.b();
    }

    public final void a(View view, final String str) {
        view.setOnKeyListener(new View.OnKeyListener() { // from class: co.ujet.android.app.chat.view.ChatActionsMenuView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return ChatActionsMenuView.a(str, this, view2, i, keyEvent);
            }
        });
    }

    /* JADX INFO: renamed from: getCoBrowseButtonView, reason: from getter */
    public final LinearLayout getD() {
        return this.d;
    }

    public final void setSendPhotoEnabled(boolean enabled) {
        this.f.setEnabled(enabled);
        this.e.setEnabled(enabled);
    }

    public static final boolean a(String type, ChatActionsMenuView this$0, View view, int i, KeyEvent keyEvent) {
        View view2;
        ChatActionsMenuListener chatActionsMenuListener;
        View view3;
        ChatActionsMenuListener chatActionsMenuListener2;
        LinearLayout linearLayout;
        ChatActionsMenuListener chatActionsMenuListener3;
        View view4;
        ChatActionsMenuListener chatActionsMenuListener4;
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int iHashCode = type.hashCode();
        if (iHashCode == -1669297861) {
            if (!type.equals("selectPhotoFromLibrary") || keyEvent.getAction() != 0) {
                return false;
            }
            if (i != 19) {
                if (i == 20 || i == 61) {
                    if (this$0.f.getVisibility() == 0) {
                        view2 = this$0.f;
                    } else if (this$0.d.getVisibility() == 0) {
                        view2 = this$0.d;
                    }
                } else if (i == 66 && (chatActionsMenuListener = this$0.b) != null) {
                    chatActionsMenuListener.b();
                }
                return true;
            }
            view2 = this$0.c;
            view2.requestFocus();
            return true;
        }
        if (iHashCode == -912412170) {
            if (!type.equals("cobrowse") || keyEvent.getAction() != 0) {
                return false;
            }
            if (i == 19) {
                if (this$0.f.getVisibility() == 0) {
                    view3 = this$0.f;
                } else {
                    view3 = this$0.e.getVisibility() == 0 ? this$0.e : this$0.c;
                }
                view3.requestFocus();
            } else if (i == 66 && (chatActionsMenuListener2 = this$0.b) != null) {
                chatActionsMenuListener2.c();
            }
            return true;
        }
        if (iHashCode != -312699062) {
            if (iHashCode != 1484838379 || !type.equals("takePhoto") || keyEvent.getAction() != 0) {
                return false;
            }
            if (i != 19) {
                if (i == 20 || i == 61) {
                    if (this$0.d.getVisibility() == 0) {
                        view4 = this$0.d;
                    }
                } else if (i == 66 && (chatActionsMenuListener4 = this$0.b) != null) {
                    chatActionsMenuListener4.d();
                }
                return true;
            }
            view4 = this$0.e.getVisibility() == 0 ? this$0.e : this$0.c;
            view4.requestFocus();
            return true;
        }
        if (!type.equals(OTUXParamsKeys.OT_UX_CLOSE_BUTTON) || keyEvent.getAction() != 0) {
            return false;
        }
        if (i == 20 || i == 61) {
            if (this$0.e.getVisibility() == 0) {
                linearLayout = this$0.e;
            } else if (this$0.f.getVisibility() == 0) {
                linearLayout = this$0.f;
            } else if (this$0.d.getVisibility() == 0) {
                linearLayout = this$0.d;
            }
            linearLayout.requestFocus();
        } else if (i == 66 && (chatActionsMenuListener3 = this$0.b) != null) {
            chatActionsMenuListener3.a();
        }
        return true;
    }

    public static final void a(ChatActionsMenuListener listener, View view) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.d();
    }
}
