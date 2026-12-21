package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.ChatMediaUtil;
import co.ujet.android.commons.domain.chat.message.DocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentVideoChatMessage;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.ui.style.UjetStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/MediaChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class MediaChatMessageViewHolder extends ChatMessageViewHolder {
    /* JADX WARN: Illegal instructions before constructor call */
    public MediaChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, FragmentActivity fragmentActivity, UjetStyle ujetStyle, View view) {
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "itemView");
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        super(chatAdapterInteractor, applicationContext, ujetStyle, view);
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(this.d)) {
            View viewFindViewById = view.findViewById(R.id.timestamp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.timestamp)");
            TextView textView = (TextView) viewFindViewById;
            Intrinsics.checkNotNullParameter(textView, "timestampTextView");
            if (resizeTextAccessibilityUtil.getChatTimestampFontSize() == 0.0f) {
                return;
            }
            textView.setTextSize(0, resizeTextAccessibilityUtil.getChatTimestampFontSize());
        }
    }

    public final void a(View view, final VirtualAgentVideoChatMessage virtualAgentVideoChatMessage, String str, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(virtualAgentVideoChatMessage, "message");
        View viewFindViewById = view.findViewById(R.id.document_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.document_container)");
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.MediaChatMessageViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MediaChatMessageViewHolder.a(this.f$0, virtualAgentVideoChatMessage, view2);
            }
        });
        View viewFindViewById2 = view.findViewById(R.id.file_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.file_name)");
        ((TextView) viewFindViewById2).setText(virtualAgentVideoChatMessage.getMediaFile().getFilename());
        a(view, virtualAgentVideoChatMessage, z3);
        View viewFindViewById3 = view.findViewById(R.id.file_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.file_icon)");
        ((ImageView) viewFindViewById3).setImageResource(virtualAgentVideoChatMessage.getThumbnail());
        ChatMediaUtil.a((ImageView) view.findViewById(R.id.download_attachment_icon), this.e, new Function0<Unit>() { // from class: co.ujet.android.app.chat.ChatMediaUtil$initializeDownloadAttachmentIconView$1
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Unit.INSTANCE;
            }
        });
        a(view, str, z2, z);
    }

    public static final void a(MediaChatMessageViewHolder mediaChatMessageViewHolder, DocumentChatMessage documentChatMessage, View view) {
        Intrinsics.checkNotNullParameter(mediaChatMessageViewHolder, "this$0");
        Intrinsics.checkNotNullParameter(documentChatMessage, "$message");
        mediaChatMessageViewHolder.a(documentChatMessage.getMediaFile());
    }
}
