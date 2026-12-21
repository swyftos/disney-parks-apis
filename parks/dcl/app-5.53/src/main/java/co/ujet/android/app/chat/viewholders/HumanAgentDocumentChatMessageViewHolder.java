package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.ChatMediaUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.chat.message.HumanAgentDocumentChatMessage;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/HumanAgentDocumentChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/DocumentChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nHumanAgentDocumentChatMessageViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HumanAgentDocumentChatMessageViewHolder.kt\nco/ujet/android/app/chat/viewholders/HumanAgentDocumentChatMessageViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class HumanAgentDocumentChatMessageViewHolder extends DocumentChatMessageViewHolder {
    public static final /* synthetic */ int f = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HumanAgentDocumentChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) fragmentActivity, viewGroup, R.layout.ujet_view_chat_message_human_agent_document));
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x010e  */
    public final void a(HumanAgentDocumentChatMessage humanAgentDocumentChatMessage, boolean z, boolean z2, boolean z3) {
        String strValueOf;
        String upperCase;
        String fileSize;
        String extension;
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(humanAgentDocumentChatMessage, "message");
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.document_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.document_container)");
        UjetStylesOptions v = getB().getV();
        AgentMessageStyle agentMessageBubbles = (v == null || (chatStyles = v.getChatStyles()) == null) ? null : chatStyles.getAgentMessageBubbles();
        Drawable drawable = ContextCompat.getDrawable(getD(), R.drawable.ujet_chat_message_background_virtual_agent);
        int color = DesignUtil.getColor(getD(), co.ujet.android.ui.R.color.ujet_gray_light);
        if (agentMessageBubbles == null || (strValueOf = agentMessageBubbles.getCornerRadius()) == null) {
            strValueOf = String.valueOf(DesignUtil.dpToPx(getD(), 10));
        }
        String str = strValueOf;
        final MediaFile mediaFile = humanAgentDocumentChatMessage.getMediaFile();
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ChatMediaUtil.a(view);
        int i = R.id.download_attachment_icon;
        RelativeLayout relativeLayout = (RelativeLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.document_container);
        if (relativeLayout != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(16, i);
            relativeLayout.setLayoutParams(layoutParams);
        }
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.applyDefaultStyle(getD(), getE(), viewFindViewById, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, str, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null, drawable, color, null);
        styleUtil.updateBackgroundStyle(viewFindViewById, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null);
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.file_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.file_name)");
        TextView textView = (TextView) viewFindViewById2;
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleRemoteChatText(getE(), textView);
        TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.file_description);
        if (textView2 != null) {
            ujetViewStyler.styleRemoteChatText(getE(), textView2);
            String cacheFilePath = mediaFile.getCacheFilePath();
            File file = cacheFilePath != null ? new File(cacheFilePath) : null;
            if (file == null || (extension = FilesKt.getExtension(file)) == null) {
                upperCase = "";
            } else {
                upperCase = extension.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase == null) {
                    upperCase = "";
                }
            }
            if (file == null || (fileSize = FileUtil.INSTANCE.formatFileSize(file)) == null) {
                fileSize = "0 B";
            }
            textView2.setText(upperCase + " (" + fileSize + ")");
            ujetViewStyler.styleTertiaryText(getE(), textView2);
            UjetViewStyler.overrideTypeface(getE(), textView2);
        }
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        a(view2, humanAgentDocumentChatMessage, humanAgentDocumentChatMessage.getAgentName(), z, z2, z3, new Function0<Unit>() { // from class: co.ujet.android.app.chat.viewholders.HumanAgentDocumentChatMessageViewHolder$bind$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                HumanAgentDocumentChatMessageViewHolder humanAgentDocumentChatMessageViewHolder = this.a;
                int i2 = R.id.progressBar;
                int i3 = HumanAgentDocumentChatMessageViewHolder.f;
                RelativeLayout relativeLayout2 = (RelativeLayout) ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.document_container);
                if (relativeLayout2 != null) {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams2.addRule(16, i2);
                    relativeLayout2.setLayoutParams(layoutParams2);
                }
                View view3 = ((RecyclerView.ViewHolder) this.a).itemView;
                Intrinsics.checkNotNullExpressionValue(view3, "itemView");
                ChatMediaUtil.a(view3, this.a.e.getColorPrimary(), this.a.a.getE(), CollectionsKt.arrayListOf(new MediaFile[]{mediaFile}), this.a.getAdapterPosition(), "document");
                return Unit.INSTANCE;
            }
        });
        View view3 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view3, "itemView");
        a(view3, humanAgentDocumentChatMessage, z, z2);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        String string = getD().getString(R.string.ujet_chat_human_agent);
        String string2 = getD().getString(R.string.ujet_chat_type_document);
        TextView textView3 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.timestamp);
        int adapterPosition = getAdapterPosition();
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_human_agent)");
        Intrinsics.checkNotNullExpressionValue(textView3, "findViewById(R.id.timestamp)");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_type_document)");
        accessibilityUtil.addChatUserRole(string, viewFindViewById, (976 & 4) != 0 ? null : textView, textView3, (976 & 16) != 0 ? null : null, (976 & 32) != 0 ? "" : string2, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : null, (976 & 256) != 0 ? false : false, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : true, (976 & 2048) != 0 ? false : true, adapterPosition);
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }
}
