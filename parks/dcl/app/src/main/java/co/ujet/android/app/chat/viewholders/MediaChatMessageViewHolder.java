package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.ChatMediaUtil;
import co.ujet.android.app.chat.ChatMediaUtil$initializeDownloadAttachmentIconView$1;
import co.ujet.android.commons.domain.chat.message.DocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentVideoChatMessage;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.ui.style.UjetStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/MediaChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class MediaChatMessageViewHolder extends ChatMessageViewHolder {
    /* JADX WARN: Illegal instructions before constructor call */
    public MediaChatMessageViewHolder(ChatAdapterInteractor adapter, FragmentActivity activity, UjetStyle ujetStyle, View itemView) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        super(adapter, applicationContext, ujetStyle, itemView);
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(this.d)) {
            View viewFindViewById = itemView.findViewById(R.id.timestamp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.timestamp)");
            TextView timestampTextView = (TextView) viewFindViewById;
            Intrinsics.checkNotNullParameter(timestampTextView, "timestampTextView");
            if (resizeTextAccessibilityUtil.getChatTimestampFontSize() == 0.0f) {
                return;
            }
            timestampTextView.setTextSize(0, resizeTextAccessibilityUtil.getChatTimestampFontSize());
        }
    }

    public final void a(View view, final VirtualAgentVideoChatMessage message, String str, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        View viewFindViewById = view.findViewById(R.id.document_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.document_container)");
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.MediaChatMessageViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MediaChatMessageViewHolder.a(this.f$0, message, view2);
            }
        });
        View viewFindViewById2 = view.findViewById(R.id.file_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.file_name)");
        ((TextView) viewFindViewById2).setText(message.getMediaFile().getFilename());
        a(view, message, z3);
        View viewFindViewById3 = view.findViewById(R.id.file_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.file_icon)");
        ((ImageView) viewFindViewById3).setImageResource(message.getThumbnail());
        ChatMediaUtil.a((ImageView) view.findViewById(R.id.download_attachment_icon), this.e, ChatMediaUtil$initializeDownloadAttachmentIconView$1.a);
        a(view, str, z2, z);
    }

    public static final void a(MediaChatMessageViewHolder this$0, DocumentChatMessage message, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(message, "$message");
        this$0.a(message.getMediaFile());
    }
}
