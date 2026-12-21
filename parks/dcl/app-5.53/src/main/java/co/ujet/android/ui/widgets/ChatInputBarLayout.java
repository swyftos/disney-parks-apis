package co.ujet.android.ui.widgets;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.commons.domain.chat.message.QuickReplyButton;
import co.ujet.android.commons.domain.chat.message.QuickReplyLinkButton;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyButtonsChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatInputBarStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatInputFieldStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.IconStyle;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import co.ujet.android.ui.R;
import co.ujet.android.ui.extensions.ViewExtensionsKt;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.google.android.material.button.MaterialButton;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatInputBarLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 r2\u00020\u0001:\u0002qrB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020!H\u0002J\b\u0010/\u001a\u00020-H\u0002J$\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u00102\u001a\u00020-2\u0006\u00103\u001a\u00020!H\u0002J\u0012\u00104\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u00105\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0006\u00106\u001a\u00020-J\u000e\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020!J\u0010\u00109\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0016H\u0002J\b\u0010;\u001a\u00020\u0012H\u0002J\b\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010=\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0016H\u0002J\u0006\u0010>\u001a\u00020\u0012J\b\u0010?\u001a\u00020!H\u0002J\u0010\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u0012H\u0002J\u000e\u0010B\u001a\u00020-2\u0006\u0010\u0002\u001a\u00020\u0003J\b\u0010C\u001a\u00020-H\u0002J0\u0010D\u001a\u00020-2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u00162\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u00103\u001a\u00020!J\u0006\u0010G\u001a\u00020-J\u0006\u0010H\u001a\u00020\u0016J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010I\u001a\u00020-J\u0006\u0010J\u001a\u00020-J\u000e\u0010K\u001a\u00020-2\u0006\u0010L\u001a\u00020!J%\u0010M\u001a\u00020-2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010PJ\u0016\u0010Q\u001a\u00020-2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u0016J\u000e\u0010U\u001a\u00020-2\u0006\u0010V\u001a\u00020\u0016J\u000e\u0010W\u001a\u00020-2\u0006\u0010X\u001a\u00020\u0016J\u0010\u0010Y\u001a\u00020-2\b\u0010Z\u001a\u0004\u0018\u00010!J\u000e\u0010[\u001a\u00020-2\u0006\u0010\\\u001a\u00020!J\u0010\u0010]\u001a\u00020-2\u0006\u0010^\u001a\u00020\u0016H\u0002J\u000e\u0010_\u001a\u00020-2\u0006\u0010`\u001a\u00020\u0012J\u0006\u0010a\u001a\u00020-J\u000e\u0010b\u001a\u00020-2\u0006\u00108\u001a\u00020!J\u000e\u0010c\u001a\u00020-2\u0006\u00108\u001a\u00020!J\u0006\u0010d\u001a\u00020-J\u0010\u0010e\u001a\u00020-2\u0006\u0010:\u001a\u00020\u0016H\u0002J\u0010\u0010f\u001a\u00020-2\u0006\u0010:\u001a\u00020\u0016H\u0002J\u0010\u0010g\u001a\u00020-2\u0006\u0010:\u001a\u00020\u0016H\u0002J>\u0010h\u001a\u00020-2\b\u0010i\u001a\u0004\u0018\u00010j2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010l\u001a\u0004\u0018\u00010m2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010o2\b\b\u0002\u0010p\u001a\u00020\u0016R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006s"}, d2 = {"Lco/ujet/android/ui/widgets/ChatInputBarLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bannerContainer", "bannerTopBorder", "Landroid/view/View;", "chatActionsMenuButton", "Landroid/widget/ImageView;", "chatActionsMenuStyle", "Lco/ujet/android/modulemanager/common/ui/domain/ChatActionsMenuStyle;", "descriptionText", "Landroid/widget/TextView;", "escalateButton", "footerViewHeight", "", "inputBarStyles", "Lco/ujet/android/modulemanager/common/ui/domain/ChatInputBarStyle;", "isQuickReplyButtonsVisible", "", "listener", "Lco/ujet/android/ui/widgets/ChatInputBarLayout$ChatInputBarListener;", "mainInputContainer", "messageEditText", "Landroid/widget/EditText;", "messageEditTextLayout", "Landroid/widget/RelativeLayout;", "messageUpdateHandler", "Landroid/os/Handler;", "ongoingInput", "", "progressBar", "Lco/ujet/android/ui/widgets/UjetProgressBar;", "quickReplyButtons", "rootView", "successIcon", "textCountPerLine", "textSizeWhenIconsAlignedVertically", "Ljava/lang/Integer;", "ujetStyle", "Lco/ujet/android/ui/style/UjetStyle;", "alignActionIcons", "", "input", "applyBannerContainerStyles", "applyChatActionsMenuButtonStyles", "hideMediaAttachment", "applyEscalateButtonStyles", "escalateButtonText", "applyMainInputContainerStyles", "applyMessageBoxStyles", "clearResources", "displaySavedChatInput", "message", "getChatActionsMenuButtonTopMargin", "areIconsAlignedVertically", "getIconLayoutParams", "getIconMargin", "getLayoutParamsRule", "getMainInputContainerHeight", "getOngoingInputMessage", "getPixelSize", "dimenResId", "hideKeyboard", "hideTransferBanner", "init", "ujetStylesOptions", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "invokeFocusEventOnEscalateButton", "isEscalateButtonVisible", "onStop", "requestFocusOfChatActionsMenu", "setActionsMenuContentDescription", "description", "setBannerViewVisibility", "showBannerViews", "successViewVisible", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "setChatInputVisible", "activity", "Landroid/app/Activity;", "isVisible", "setEscalateEnabled", "enabled", "setFocus", "value", "setHint", "hint", "setImeActionLabel", PushTemplateConstants.ActionButtons.LABEL, "setMainContainerEnabled", "isEnabled", "setQuickReplyButtonsBottomMargin", "margin", "showChatActionsMenuButton", "showTransferBanner", "showTransferFinishedView", "updateActionIconsAlignment", "updateChatActionsMenuButtonParams", "updateEscalationButtonParams", "updateMessageEditTextParams", "updateQuickReplyButtons", "lastMessage", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "postSessionQuickReplyListContainer", "postSessionQuickReplyButtons", "Landroid/widget/HorizontalScrollView;", "chatMessageRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "isPostSessionChatInProgress", "ChatInputBarListener", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatInputBarLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatInputBarLayout.kt\nco/ujet/android/ui/widgets/ChatInputBarLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,689:1\n329#2,4:690\n260#2:699\n162#2,8:700\n1855#3,2:694\n1864#3,3:696\n*S KotlinDebug\n*F\n+ 1 ChatInputBarLayout.kt\nco/ujet/android/ui/widgets/ChatInputBarLayout\n*L\n127#1:690,4\n594#1:699\n571#1:700,8\n135#1:694,2\n510#1:696,3\n*E\n"})
public final class ChatInputBarLayout extends LinearLayout {
    private static final long ESCALATE_BUTTON_ANNOUNCEMENT_DELAY_DURATION = 300;
    private static final int INPUT_FIELD_MAX_LINES = 4;
    private static final long MESSAGE_PREVIEW_DELAY = 2000;
    private static final int MSG_UPDATE_MESSAGE_PREVIEW = 1;
    private final LinearLayout bannerContainer;
    private View bannerTopBorder;
    private final ImageView chatActionsMenuButton;
    private ChatActionsMenuStyle chatActionsMenuStyle;
    private TextView descriptionText;
    private final ImageView escalateButton;
    private int footerViewHeight;
    private ChatInputBarStyle inputBarStyles;
    private boolean isQuickReplyButtonsVisible;
    private ChatInputBarListener listener;
    private final LinearLayout mainInputContainer;
    private final EditText messageEditText;
    private final RelativeLayout messageEditTextLayout;
    private final Handler messageUpdateHandler;
    private String ongoingInput;
    private UjetProgressBar progressBar;
    private View quickReplyButtons;
    private final LinearLayout rootView;
    private ImageView successIcon;
    private int textCountPerLine;
    private Integer textSizeWhenIconsAlignedVertically;
    private UjetStyle ujetStyle;

    /* JADX INFO: compiled from: ChatInputBarLayout.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\fH&J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\fH&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0005H&J\b\u0010\u001a\u001a\u00020\tH&¨\u0006\u001b"}, d2 = {"Lco/ujet/android/ui/widgets/ChatInputBarLayout$ChatInputBarListener;", "", "getActionIconAlignment", "", "getTextCountPerLine", "", "isChatPreviewAvailable", "()Ljava/lang/Boolean;", "onChatActionsMenuIconClicked", "", "onChatMessageSend", "message", "", "onQuickReplyClicked", "lastMessage", "Lco/ujet/android/commons/domain/chat/message/VirtualAgentQuickReplyButtonsChatMessage;", "quickReply", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "onSendChatMessagePreview", "ongoingInputMessage", "onSetChatInput", "input", "setActionIconAlignment", "alignIconsVertically", "setTextCountPerLine", "textCountPerLine", "showEscalateConfirmation", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ChatInputBarListener {
        boolean getActionIconAlignment();

        int getTextCountPerLine();

        Boolean isChatPreviewAvailable();

        void onChatActionsMenuIconClicked();

        void onChatMessageSend(String message);

        void onQuickReplyClicked(VirtualAgentQuickReplyButtonsChatMessage lastMessage, QuickReplyButton quickReply);

        void onSendChatMessagePreview(String ongoingInputMessage);

        void onSetChatInput(String input);

        void setActionIconAlignment(boolean alignIconsVertically);

        void setTextCountPerLine(int textCountPerLine);

        void showEscalateConfirmation();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ChatInputBarLayout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    private final int getLayoutParamsRule(boolean areIconsAlignedVertically) {
        return areIconsAlignedVertically ? 3 : 17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatInputBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ongoingInput = "";
        this.messageUpdateHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ChatInputBarLayout.messageUpdateHandler$lambda$0(this.f$0, message);
            }
        });
        LayoutInflater.from(context).inflate(R.layout.chat_input_bar_layout, this).setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        View viewFindViewById = findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.root_view)");
        this.rootView = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.banner_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.banner_container)");
        this.bannerContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.main_input_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.main_input_container)");
        this.mainInputContainer = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.chat_actions_menu_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.chat_actions_menu_button)");
        this.chatActionsMenuButton = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.escalate_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.escalate_button)");
        this.escalateButton = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.message_edit_text_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(R.id.message_edit_text_layout)");
        this.messageEditTextLayout = (RelativeLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.message_edit_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(R.id.message_edit_text)");
        this.messageEditText = (EditText) viewFindViewById7;
    }

    public /* synthetic */ ChatInputBarLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean messageUpdateHandler$lambda$0(ChatInputBarLayout chatInputBarLayout, Message message) {
        Intrinsics.checkNotNullParameter(chatInputBarLayout, "this$0");
        Intrinsics.checkNotNullParameter(message, "it");
        if (message.what != 1) {
            return false;
        }
        ChatInputBarListener chatInputBarListener = chatInputBarLayout.listener;
        if (chatInputBarListener != null) {
            chatInputBarListener.onSendChatMessagePreview(chatInputBarLayout.getOngoingInputMessage());
        }
        return true;
    }

    public final void init(UjetStyle ujetStyle, ChatInputBarListener listener, boolean hideMediaAttachment, UjetStylesOptions ujetStylesOptions, String escalateButtonText) {
        ChatStyles chatStyles;
        ChatStyles chatStyles2;
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(escalateButtonText, "escalateButtonText");
        this.ujetStyle = ujetStyle;
        this.listener = listener;
        ChatActionsMenuStyle chatActionsMenuStyle = null;
        this.inputBarStyles = (ujetStylesOptions == null || (chatStyles2 = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles2.getUserInputBar();
        if (ujetStylesOptions != null && (chatStyles = ujetStylesOptions.getChatStyles()) != null) {
            chatActionsMenuStyle = chatStyles.getChatActionsMenuStyle();
        }
        this.chatActionsMenuStyle = chatActionsMenuStyle;
        LinearLayout linearLayout = this.rootView;
        this.footerViewHeight = linearLayout.getLayoutParams().height;
        View viewFindViewById = linearLayout.findViewById(R.id.footer_quick_reply_buttons);
        this.quickReplyButtons = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setImportantForAccessibility(1);
        }
        applyBannerContainerStyles();
        applyMainInputContainerStyles(this.inputBarStyles);
        applyChatActionsMenuButtonStyles(hideMediaAttachment, this.inputBarStyles, this.chatActionsMenuStyle);
        applyEscalateButtonStyles(escalateButtonText);
        applyMessageBoxStyles(this.inputBarStyles);
    }

    public final int getMainInputContainerHeight() {
        return this.mainInputContainer.getHeight();
    }

    public final void setQuickReplyButtonsBottomMargin(int margin) {
        View view = this.quickReplyButtons;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = margin;
                view.setLayoutParams(marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    public final void setFocus(boolean value) {
        int i = value ? 1 : 2;
        this.messageEditText.setImportantForAccessibility(i);
        for (ImageView imageView : CollectionsKt.listOf(new ImageView[]{this.escalateButton, this.chatActionsMenuButton})) {
            imageView.setFocusable(value);
            imageView.setImportantForAccessibility(i);
        }
    }

    private final void applyBannerContainerStyles() {
        UjetStyle ujetStyle = this.ujetStyle;
        if (ujetStyle == null) {
            return;
        }
        this.bannerContainer.setVisibility(8);
        this.bannerContainer.setBackgroundColor(ujetStyle.getPrimaryBackgroundColor());
        View viewFindViewById = findViewById(R.id.banner_top_border);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(ujetStyle.getDividerBackgroundColor());
        }
        this.bannerTopBorder = this.bannerContainer.findViewById(R.id.banner_top_border);
        TextView textView = (TextView) this.bannerContainer.findViewById(R.id.description);
        ImageView imageView = null;
        if (textView != null) {
            UjetViewStyler.overrideTypeface(ujetStyle, textView);
            UjetViewStyler.styleSecondaryText(ujetStyle, textView);
        } else {
            textView = null;
        }
        this.descriptionText = textView;
        UjetProgressBar ujetProgressBar = (UjetProgressBar) this.bannerContainer.findViewById(R.id.progressBar);
        ujetProgressBar.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(ujetProgressBar.getContext(), R.color.ujet_gray_lighter), BlendModeCompat.SRC_IN));
        this.progressBar = ujetProgressBar;
        ImageView imageView2 = (ImageView) this.bannerContainer.findViewById(R.id.success_icon);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView = imageView2;
        }
        this.successIcon = imageView;
    }

    private final void applyMainInputContainerStyles(ChatInputBarStyle inputBarStyles) {
        BorderStyle topBorder;
        Integer width;
        int color;
        BorderStyle topBorder2;
        UjetStyle ujetStyle = this.ujetStyle;
        if (ujetStyle == null) {
            return;
        }
        View viewFindViewById = this.mainInputContainer.findViewById(R.id.top_border);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "mainInputContainer.findViewById(R.id.top_border)");
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int colorResIdByName = styleUtil.getColorResIdByName(context, (inputBarStyles == null || (topBorder2 = inputBarStyles.getTopBorder()) == null) ? null : topBorder2.getColor());
        int iIntValue = 0;
        if (colorResIdByName == 0) {
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            viewFindViewById.setBackgroundColor(DesignUtil.getColor(context2, colorResIdByName));
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            if (inputBarStyles != null && (topBorder = inputBarStyles.getTopBorder()) != null && (width = topBorder.getWidth()) != null) {
                iIntValue = width.intValue();
            }
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) DesignUtil.dpToPx(context3, iIntValue)));
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        int colorResIdByName2 = styleUtil.getColorResIdByName(context4, inputBarStyles != null ? inputBarStyles.getBackgroundColor() : null);
        if (colorResIdByName2 == 0) {
            color = ujetStyle.getChatFooterBackgroundColor();
        } else {
            color = ContextCompat.getColor(getContext(), colorResIdByName2);
        }
        this.mainInputContainer.setBackgroundColor(color);
    }

    private final void applyChatActionsMenuButtonStyles(boolean hideMediaAttachment, ChatInputBarStyle inputBarStyles, ChatActionsMenuStyle chatActionsMenuStyle) {
        IconStyle chatActionsMenuIcon;
        IconStyle cameraIcon;
        IconStyle selectPhotoFromLibraryIcon;
        final ImageView imageView = this.chatActionsMenuButton;
        ViewExtensionsKt.setVisibility(imageView, hideMediaAttachment || !(chatActionsMenuStyle == null || (cameraIcon = chatActionsMenuStyle.getCameraIcon()) == null || cameraIcon.getVisible() || (selectPhotoFromLibraryIcon = chatActionsMenuStyle.getSelectPhotoFromLibraryIcon()) == null || selectPhotoFromLibraryIcon.getVisible()), 8, 0);
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        StyleUtil.setButtonImageOfDefault$default(styleUtil, context, this.ujetStyle, imageView, (inputBarStyles == null || (chatActionsMenuIcon = inputBarStyles.getChatActionsMenuIcon()) == null) ? null : chatActionsMenuIcon.getIcon(), R.drawable.ujet_ic_chat_actions, false, 32, null);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatInputBarLayout.applyChatActionsMenuButtonStyles$lambda$11$lambda$10(this.f$0, imageView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyChatActionsMenuButtonStyles$lambda$11$lambda$10(ChatInputBarLayout chatInputBarLayout, ImageView imageView, View view) {
        Intrinsics.checkNotNullParameter(chatInputBarLayout, "this$0");
        Intrinsics.checkNotNullParameter(imageView, "$this_with");
        ChatInputBarListener chatInputBarListener = chatInputBarLayout.listener;
        if (chatInputBarListener != null) {
            chatInputBarListener.onChatActionsMenuIconClicked();
        }
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        chatInputBarLayout.hideKeyboard(context);
    }

    public final void showChatActionsMenuButton() {
        this.chatActionsMenuButton.setVisibility(0);
    }

    public final void setActionsMenuContentDescription(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.chatActionsMenuButton.setContentDescription(description);
    }

    private final void applyEscalateButtonStyles(String escalateButtonText) {
        IconStyle escalateIcon;
        IconStyle escalateIcon2;
        ImageView imageView = this.escalateButton;
        imageView.setContentDescription(escalateButtonText);
        ChatInputBarStyle chatInputBarStyle = this.inputBarStyles;
        ViewExtensionsKt.setVisibility(imageView, (chatInputBarStyle == null || (escalateIcon2 = chatInputBarStyle.getEscalateIcon()) == null || escalateIcon2.getVisible()) ? false : true, 8, 0);
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        UjetStyle ujetStyle = this.ujetStyle;
        ChatInputBarStyle chatInputBarStyle2 = this.inputBarStyles;
        StyleUtil.setButtonImageOfDefault$default(styleUtil, context, ujetStyle, imageView, (chatInputBarStyle2 == null || (escalateIcon = chatInputBarStyle2.getEscalateIcon()) == null) ? null : escalateIcon.getIcon(), R.drawable.ujet_ic_escalate_chat, false, 32, null);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatInputBarLayout.applyEscalateButtonStyles$lambda$13$lambda$12(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyEscalateButtonStyles$lambda$13$lambda$12(ChatInputBarLayout chatInputBarLayout, View view) {
        Intrinsics.checkNotNullParameter(chatInputBarLayout, "this$0");
        ChatInputBarListener chatInputBarListener = chatInputBarLayout.listener;
        if (chatInputBarListener != null) {
            chatInputBarListener.showEscalateConfirmation();
        }
    }

    private final void applyMessageBoxStyles(ChatInputBarStyle inputBarStyles) {
        int color;
        ChatInputFieldStyle inputField;
        String cornerRadius;
        ChatInputFieldStyle inputField2;
        BorderStyle border;
        ChatInputFieldStyle inputField3;
        BorderStyle border2;
        Integer width;
        ChatInputFieldStyle inputField4;
        ChatInputFieldStyle inputField5;
        String placeholderText;
        ChatInputFieldStyle inputField6;
        UjetStyle ujetStyle = this.ujetStyle;
        if (ujetStyle == null) {
            return;
        }
        UjetViewStyler.overrideTypeface(ujetStyle, this.messageEditText);
        UjetViewStyler.INSTANCE.styleTertiaryEditText(ujetStyle, this.messageEditText);
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String color2 = null;
        int colorResIdByName = styleUtil.getColorResIdByName(context, (inputBarStyles == null || (inputField6 = inputBarStyles.getInputField()) == null) ? null : inputField6.getCursorColor());
        if (colorResIdByName != 0) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int iDpToPx = (int) DesignUtil.dpToPx(context2, 2);
            int color3 = ContextCompat.getColor(getContext(), colorResIdByName);
            EditText editText = this.messageEditText;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{color3, color3});
            gradientDrawable.setSize(iDpToPx, (int) this.messageEditText.getTextSize());
            editText.setTextCursorDrawable(gradientDrawable);
        }
        if (inputBarStyles != null && (inputField5 = inputBarStyles.getInputField()) != null && (placeholderText = inputField5.getPlaceholderText()) != null) {
            setHint(placeholderText);
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        styleUtil.updateFontStyle(context3, this.messageEditText, (inputBarStyles == null || (inputField4 = inputBarStyles.getInputField()) == null) ? null : inputField4.getFont(), ujetStyle);
        this.messageEditText.addTextChangedListener(new TextWatcher() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout.applyMessageBoxStyles.3
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
                String string = s.toString();
                ChatInputBarLayout.this.ongoingInput = string;
                if (string.length() == 0) {
                    ChatInputBarLayout.this.textSizeWhenIconsAlignedVertically = null;
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                String string = s.toString();
                ChatInputBarListener chatInputBarListener = ChatInputBarLayout.this.listener;
                if (chatInputBarListener != null) {
                    chatInputBarListener.onSetChatInput(string);
                }
                if (StringsKt.isBlank(string)) {
                    return;
                }
                ChatInputBarListener chatInputBarListener2 = ChatInputBarLayout.this.listener;
                if ((chatInputBarListener2 != null ? Intrinsics.areEqual(chatInputBarListener2.isChatPreviewAvailable(), Boolean.TRUE) : false) && !Intrinsics.areEqual(ChatInputBarLayout.this.ongoingInput, string) && !ChatInputBarLayout.this.messageUpdateHandler.hasMessages(1)) {
                    ChatInputBarLayout.this.ongoingInput = string;
                    ChatInputBarLayout.this.messageUpdateHandler.sendMessageDelayed(ChatInputBarLayout.this.messageUpdateHandler.obtainMessage(1), ChatInputBarLayout.MESSAGE_PREVIEW_DELAY);
                }
                if (ChatInputBarLayout.this.messageEditText.getLineCount() == 1) {
                    ChatInputBarLayout.this.textCountPerLine = string.length();
                }
                ChatInputBarLayout.this.alignActionIcons(string);
            }
        });
        this.messageEditText.setImeOptions(4);
        this.messageEditText.setRawInputType(1);
        this.messageEditText.setMaxLines(4);
        this.messageEditText.setImeActionLabel("Send", 66);
        this.messageEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ChatInputBarLayout.applyMessageBoxStyles$lambda$16(this.f$0, textView, i, keyEvent);
            }
        });
        this.messageEditText.setText("");
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        int colorResIdByName2 = styleUtil.getColorResIdByName(context4, inputBarStyles != null ? inputBarStyles.getBackgroundColor() : null);
        if (colorResIdByName2 == 0) {
            color = ujetStyle.getChatFooterBackgroundColor();
        } else {
            color = ContextCompat.getColor(getContext(), colorResIdByName2);
        }
        int i = color;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        int i2 = 0;
        float fDpToPx = DesignUtil.dpToPx(context5, (inputBarStyles == null || (inputField3 = inputBarStyles.getInputField()) == null || (border2 = inputField3.getBorder()) == null || (width = border2.getWidth()) == null) ? 0 : width.intValue());
        if (inputBarStyles != null && (inputField2 = inputBarStyles.getInputField()) != null && (border = inputField2.getBorder()) != null) {
            color2 = border.getColor();
        }
        String str = color2;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "context");
        if (inputBarStyles != null && (inputField = inputBarStyles.getInputField()) != null && (cornerRadius = inputField.getCornerRadius()) != null) {
            i2 = Integer.parseInt(cornerRadius);
        }
        float fDpToPx2 = DesignUtil.dpToPx(context6, i2);
        EditText editText2 = this.messageEditText;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "context");
        editText2.setBackground(styleUtil.createBorderedBackground(context7, i, fDpToPx, str, fDpToPx2));
        DesignUtil designUtil = DesignUtil.INSTANCE;
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "context");
        int dimensionPixelSize = (int) (fDpToPx + designUtil.getDimensionPixelSize(context8, R.dimen.ujet_chat_input_bar_layout_padding));
        int i3 = ((int) (fDpToPx2 / 4)) + dimensionPixelSize;
        this.messageEditText.setPadding(dimensionPixelSize, i3, dimensionPixelSize, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean applyMessageBoxStyles$lambda$16(ChatInputBarLayout chatInputBarLayout, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(chatInputBarLayout, "this$0");
        if (keyEvent == null) {
            return false;
        }
        Editable text = chatInputBarLayout.messageEditText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "messageEditText.text");
        if (text.length() <= 0 || keyEvent.getKeyCode() != 66) {
            return true;
        }
        ChatInputBarListener chatInputBarListener = chatInputBarLayout.listener;
        if (chatInputBarListener != null) {
            chatInputBarListener.onChatMessageSend(textView.getText().toString());
        }
        chatInputBarLayout.messageEditText.setText("");
        return true;
    }

    public final void requestFocusOfChatActionsMenu() {
        this.chatActionsMenuButton.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void alignActionIcons(String input) {
        Pair pair;
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (resizeTextAccessibilityUtil.getMaxFontSize(context) < 2.0f) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            if (!resizeTextAccessibilityUtil.isFontSizeExceededLimit(context2)) {
                return;
            }
        }
        int lineCount = this.messageEditText.getLineCount();
        Integer num = this.textSizeWhenIconsAlignedVertically;
        if (num != null) {
            int iIntValue = num.intValue();
            pair = new Pair(Boolean.valueOf(iIntValue <= input.length()), Boolean.valueOf(iIntValue > input.length()));
        } else {
            Boolean bool = Boolean.FALSE;
            pair = new Pair(bool, bool);
        }
        boolean z = !((Boolean) pair.component2()).booleanValue() && (((Boolean) pair.component1()).booleanValue() || lineCount > 1);
        ChatInputBarListener chatInputBarListener = this.listener;
        if (chatInputBarListener != null) {
            chatInputBarListener.setActionIconAlignment(z);
        }
        updateActionIconsAlignment();
        if (z && this.textSizeWhenIconsAlignedVertically == null) {
            if (this.messageEditText.getLineCount() > 1) {
                ChatInputBarListener chatInputBarListener2 = this.listener;
                if ((chatInputBarListener2 != null ? chatInputBarListener2.getTextCountPerLine() : 0) > 0) {
                    ChatInputBarListener chatInputBarListener3 = this.listener;
                    this.textSizeWhenIconsAlignedVertically = chatInputBarListener3 != null ? Integer.valueOf(chatInputBarListener3.getTextCountPerLine()) : null;
                    return;
                }
            }
            this.textSizeWhenIconsAlignedVertically = Integer.valueOf(this.textCountPerLine);
            ChatInputBarListener chatInputBarListener4 = this.listener;
            if (chatInputBarListener4 != null) {
                chatInputBarListener4.setTextCountPerLine(this.textCountPerLine);
            }
        }
    }

    public final void updateActionIconsAlignment() {
        ChatInputBarListener chatInputBarListener = this.listener;
        boolean z = false;
        if (chatInputBarListener != null && chatInputBarListener.getActionIconAlignment()) {
            z = true;
        }
        if (this.chatActionsMenuButton.getVisibility() == 0) {
            updateChatActionsMenuButtonParams(z);
        }
        if (this.escalateButton.getVisibility() == 0) {
            updateEscalationButtonParams(z);
        }
        updateMessageEditTextParams(z);
    }

    private final void updateChatActionsMenuButtonParams(boolean areIconsAlignedVertically) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(getIconLayoutParams(), getIconLayoutParams());
        layoutParams.topMargin = getChatActionsMenuButtonTopMargin(areIconsAlignedVertically);
        layoutParams.bottomMargin = getIconMargin();
        layoutParams.setMarginStart(getIconMargin());
        layoutParams.setMarginEnd(getIconMargin());
        this.chatActionsMenuButton.setLayoutParams(layoutParams);
        this.chatActionsMenuButton.setPadding(getIconMargin(), getIconMargin(), getIconMargin(), getIconMargin());
    }

    private final void updateEscalationButtonParams(boolean areIconsAlignedVertically) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(getIconLayoutParams(), getIconLayoutParams());
        layoutParams.addRule(getLayoutParamsRule(areIconsAlignedVertically), R.id.chat_actions_menu_button);
        if (areIconsAlignedVertically) {
            layoutParams.setMarginStart(getIconMargin());
        } else {
            layoutParams.topMargin = getIconMargin();
        }
        layoutParams.bottomMargin = getIconMargin();
        layoutParams.setMarginEnd(getIconMargin());
        this.escalateButton.setLayoutParams(layoutParams);
        this.escalateButton.setPadding(getIconMargin(), getIconMargin(), getIconMargin(), getIconMargin());
    }

    private final void updateMessageEditTextParams(boolean areIconsAlignedVertically) {
        int i;
        if (!areIconsAlignedVertically && this.escalateButton.getVisibility() == 0) {
            i = R.id.escalate_button;
        } else {
            i = R.id.chat_actions_menu_button;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(17, i);
        layoutParams.topMargin = getIconMargin();
        layoutParams.bottomMargin = getIconMargin();
        layoutParams.setMarginEnd(getIconMargin());
        this.messageEditTextLayout.setLayoutParams(layoutParams);
    }

    private final int getChatActionsMenuButtonTopMargin(boolean areIconsAlignedVertically) {
        int height;
        int i;
        int iconMargin = getIconMargin();
        if (areIconsAlignedVertically) {
            int height2 = this.mainInputContainer.getHeight() + (getIconMargin() * 2);
            if (this.chatActionsMenuButton.getVisibility() == 0) {
                height = this.chatActionsMenuButton.getHeight();
                i = 1;
            } else {
                height = 0;
                i = 0;
            }
            if (this.escalateButton.getVisibility() == 0) {
                height += this.escalateButton.getHeight();
                i++;
            }
            int iconMargin2 = (height2 - (height + ((i + 1) * getIconMargin()))) / 2;
            if (iconMargin2 >= 0) {
                return iconMargin2;
            }
        }
        return iconMargin;
    }

    private final int getIconMargin() {
        return getPixelSize(R.dimen.ujet_chat_input_bar_icon_margin);
    }

    private final int getIconLayoutParams() {
        return getPixelSize(R.dimen.ujet_chat_input_bar_icon_params);
    }

    private final int getPixelSize(int dimenResId) {
        return getResources().getDimensionPixelSize(dimenResId);
    }

    public final void setChatInputVisible(Activity activity, boolean isVisible) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewGroup.LayoutParams layoutParams = this.rootView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        ViewExtensionsKt.setVisibility(this.messageEditText, isVisible, 0, 8);
        if (isVisible) {
            layoutParams.height = this.footerViewHeight;
            this.rootView.setLayoutParams(layoutParams);
        } else {
            layoutParams.height = 0;
            this.rootView.setLayoutParams(layoutParams);
            hideKeyboard(activity);
        }
    }

    public final void setHint(String hint) {
        this.messageEditText.setHint(hint);
    }

    public final void setImeActionLabel(String label) {
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        this.messageEditText.setImeActionLabel(label, 4);
    }

    public final void hideKeyboard(Context context) {
        IBinder windowToken;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null || (windowToken = this.messageEditText.getWindowToken()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    public static /* synthetic */ void updateQuickReplyButtons$default(ChatInputBarLayout chatInputBarLayout, ChatMessage chatMessage, LinearLayout linearLayout, HorizontalScrollView horizontalScrollView, RecyclerView recyclerView, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            linearLayout = null;
        }
        if ((i & 4) != 0) {
            horizontalScrollView = null;
        }
        if ((i & 8) != 0) {
            recyclerView = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        chatInputBarLayout.updateQuickReplyButtons(chatMessage, linearLayout, horizontalScrollView, recyclerView, z);
    }

    public final void updateQuickReplyButtons(final ChatMessage lastMessage, LinearLayout postSessionQuickReplyListContainer, HorizontalScrollView postSessionQuickReplyButtons, final RecyclerView chatMessageRecyclerView, boolean isPostSessionChatInProgress) {
        LinearLayout linearLayout;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.rootView.findViewById(R.id.quick_reply_list_view);
        if (isPostSessionChatInProgress) {
            objectRef.element = postSessionQuickReplyListContainer;
            this.quickReplyButtons = postSessionQuickReplyButtons;
        }
        if (lastMessage instanceof VirtualAgentQuickReplyButtonsChatMessage) {
            VirtualAgentQuickReplyButtonsChatMessage virtualAgentQuickReplyButtonsChatMessage = (VirtualAgentQuickReplyButtonsChatMessage) lastMessage;
            if (virtualAgentQuickReplyButtonsChatMessage.getQuickReplyButtonsVisible()) {
                View view = this.quickReplyButtons;
                if (view != null) {
                    view.setVisibility(0);
                }
                LinearLayout linearLayout2 = (LinearLayout) objectRef.element;
                if (linearLayout2 != null) {
                    linearLayout2.removeAllViews();
                }
                int i = 0;
                for (Object obj : virtualAgentQuickReplyButtonsChatMessage.getQuickReplyButtons()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final QuickReplyButton quickReplyButton = (QuickReplyButton) obj;
                    UjetStyle ujetStyle = this.ujetStyle;
                    if (ujetStyle == null) {
                        return;
                    }
                    MaterialButton materialButton = new MaterialButton(getContext(), (AttributeSet) null, R.style.UjetButton_QuickReplyButton);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
                    layoutParams.setMarginStart(getPixelSize(R.dimen.ujet_chat_message_margin));
                    layoutParams.setMarginEnd(getPixelSize(R.dimen.ujet_chat_message_margin));
                    materialButton.setLayoutParams(layoutParams);
                    int i3 = getResources().getConfiguration().screenWidthDp;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    materialButton.setMaxWidth((int) DesignUtil.dpToPx(context, (int) DesignUtil.dpToPx(context2, i3 / 4.5f)));
                    materialButton.setMinWidth(getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_min_width));
                    materialButton.setText(quickReplyButton.getTitle());
                    materialButton.setStrokeWidth(getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_stroke));
                    materialButton.setInsetTop(getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_inset_top_bottom));
                    materialButton.setInsetBottom(getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_inset_top_bottom));
                    materialButton.setCornerRadius(getPixelSize(R.dimen.ujet_chat_sticky_buttons_corner_radius));
                    materialButton.setMinHeight(getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_min_height));
                    materialButton.setGravity(17);
                    materialButton.setTextSize(14.0f);
                    materialButton.setAllCaps(false);
                    materialButton.setPaddingRelative(getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_horizontal_padding_start_end), getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_horizontal_padding_top_bottom), getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_horizontal_padding_start_end), getPixelSize(R.dimen.ujet_chat_quick_reply_buttons_horizontal_padding_top_bottom));
                    if (quickReplyButton instanceof QuickReplyLinkButton) {
                        materialButton.setPaintFlags(8);
                    }
                    UjetViewStyler.INSTANCE.stylePrimaryButton(ujetStyle, materialButton);
                    materialButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ChatInputBarLayout.updateQuickReplyButtons$lambda$20$lambda$19(quickReplyButton, this, lastMessage, view2);
                        }
                    });
                    ((LinearLayout) objectRef.element).addView(materialButton);
                    this.isQuickReplyButtonsVisible = true;
                    i = i2;
                }
                if (!isPostSessionChatInProgress || (linearLayout = (LinearLayout) objectRef.element) == null) {
                    return;
                }
                linearLayout.post(new Runnable() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatInputBarLayout.updateQuickReplyButtons$lambda$21(chatMessageRecyclerView, objectRef);
                    }
                });
                return;
            }
        }
        ((LinearLayout) objectRef.element).removeAllViews();
        this.isQuickReplyButtonsVisible = false;
        View view2 = this.quickReplyButtons;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateQuickReplyButtons$lambda$20$lambda$19(QuickReplyButton quickReplyButton, ChatInputBarLayout chatInputBarLayout, ChatMessage chatMessage, View view) {
        Intrinsics.checkNotNullParameter(quickReplyButton, "$quickReply");
        Intrinsics.checkNotNullParameter(chatInputBarLayout, "this$0");
        if ((quickReplyButton instanceof QuickReplyLinkButton) && quickReplyButton.getLink() != null) {
            try {
                chatInputBarLayout.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(quickReplyButton.getLink())));
            } catch (ActivityNotFoundException e) {
                Logger.INSTANCE.w(e, e.getMessage(), new Object[0]);
            }
        }
        ChatInputBarListener chatInputBarListener = chatInputBarLayout.listener;
        if (chatInputBarListener != null) {
            chatInputBarListener.onQuickReplyClicked((VirtualAgentQuickReplyButtonsChatMessage) chatMessage, quickReplyButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateQuickReplyButtons$lambda$21(RecyclerView recyclerView, Ref.ObjectRef objectRef) {
        Intrinsics.checkNotNullParameter(objectRef, "$mainContainer");
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), ((LinearLayout) objectRef.element).getHeight());
        }
    }

    /* JADX INFO: renamed from: isQuickReplyButtonsVisible, reason: from getter */
    public final boolean getIsQuickReplyButtonsVisible() {
        return this.isQuickReplyButtonsVisible;
    }

    public final void onStop() {
        this.messageUpdateHandler.removeMessages(1);
    }

    public final void displaySavedChatInput(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.length() <= 0 || Intrinsics.areEqual(message, getOngoingInputMessage())) {
            return;
        }
        this.messageEditText.setText(message);
    }

    public final boolean isEscalateButtonVisible() {
        return this.escalateButton.getVisibility() == 0;
    }

    public final void setEscalateEnabled(boolean enabled) {
        ChatInputBarStyle chatInputBarStyle;
        IconStyle escalateIcon;
        ViewExtensionsKt.setVisibility(this.escalateButton, enabled && ((chatInputBarStyle = this.inputBarStyles) == null || (escalateIcon = chatInputBarStyle.getEscalateIcon()) == null || escalateIcon.getVisible()), 0, 8);
        updateActionIconsAlignment();
    }

    public final void clearResources() {
        hideTransferBanner();
        this.bannerTopBorder = null;
        this.descriptionText = null;
        this.progressBar = null;
    }

    public final void showTransferBanner(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        setMainContainerEnabled(false);
        setBannerViewVisibility(Boolean.TRUE, Boolean.FALSE);
        TextView textView = this.descriptionText;
        if (textView != null) {
            textView.setText(message);
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.bannerContainer.getHeight(), 0.0f);
        translateAnimation.setDuration(ESCALATE_BUTTON_ANNOUNCEMENT_DELAY_DURATION);
        translateAnimation.setFillAfter(true);
        this.bannerContainer.startAnimation(translateAnimation);
    }

    public final void showTransferFinishedView(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        TextView textView = this.descriptionText;
        if (textView != null) {
            textView.setText(message);
        }
        setBannerViewVisibility$default(this, null, Boolean.TRUE, 1, null);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                ChatInputBarLayout.showTransferFinishedView$lambda$22(this.f$0);
            }
        }, TimeUnit.SECONDS.toMillis(2L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTransferFinishedView$lambda$22(ChatInputBarLayout chatInputBarLayout) {
        Intrinsics.checkNotNullParameter(chatInputBarLayout, "this$0");
        chatInputBarLayout.hideTransferBanner();
    }

    private final void hideTransferBanner() {
        setBannerViewVisibility$default(this, Boolean.FALSE, null, 2, null);
        setMainContainerEnabled(true);
    }

    private final void setMainContainerEnabled(boolean isEnabled) {
        this.messageEditText.setEnabled(isEnabled);
        this.chatActionsMenuButton.setEnabled(isEnabled);
        this.escalateButton.setEnabled(isEnabled);
    }

    static /* synthetic */ void setBannerViewVisibility$default(ChatInputBarLayout chatInputBarLayout, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        chatInputBarLayout.setBannerViewVisibility(bool, bool2);
    }

    private final void setBannerViewVisibility(Boolean showBannerViews, Boolean successViewVisible) {
        if (showBannerViews != null) {
            boolean zBooleanValue = showBannerViews.booleanValue();
            View view = this.bannerTopBorder;
            if (view != null) {
                view.setVisibility(zBooleanValue ? 0 : 8);
            }
            TextView textView = this.descriptionText;
            if (textView != null) {
                textView.setVisibility(zBooleanValue ? 0 : 8);
            }
            this.bannerContainer.setVisibility(zBooleanValue ? 0 : 8);
        }
        if (successViewVisible != null) {
            boolean zBooleanValue2 = successViewVisible.booleanValue();
            UjetProgressBar ujetProgressBar = this.progressBar;
            if (ujetProgressBar != null) {
                ujetProgressBar.setVisibility(zBooleanValue2 ? 8 : 0);
            }
            ImageView imageView = this.successIcon;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(zBooleanValue2 ? 0 : 8);
        }
    }

    public final void invokeFocusEventOnEscalateButton() {
        getHandler().postDelayed(new Runnable() { // from class: co.ujet.android.ui.widgets.ChatInputBarLayout$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                ChatInputBarLayout.invokeFocusEventOnEscalateButton$lambda$25(this.f$0);
            }
        }, ESCALATE_BUTTON_ANNOUNCEMENT_DELAY_DURATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeFocusEventOnEscalateButton$lambda$25(ChatInputBarLayout chatInputBarLayout) {
        Intrinsics.checkNotNullParameter(chatInputBarLayout, "this$0");
        chatInputBarLayout.escalateButton.requestFocus();
        chatInputBarLayout.escalateButton.sendAccessibilityEvent(8);
    }

    private final String getOngoingInputMessage() {
        return this.messageEditText.getText().toString();
    }
}
