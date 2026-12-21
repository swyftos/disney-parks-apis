package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.R;
import co.ujet.android.app.chat.AttachmentsAdapter;
import co.ujet.android.app.chat.ChatAdapter;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.ChatMediaUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.chat.message.HumanAgentPhotoChatMessage;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.ui.style.UjetStyle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/HumanAgentPhotosChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/MediaChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HumanAgentPhotosChatMessageViewHolder extends MediaChatMessageViewHolder {
    public final LifecycleOwner f;
    public AttachmentsAdapter g;

    /* JADX WARN: Illegal instructions before constructor call */
    public HumanAgentPhotosChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a(applicationContext, viewGroup, R.layout.ujet_view_chat_message_human_agent_photos));
        this.f = lifecycleOwner;
    }

    public final void a(final HumanAgentPhotoChatMessage humanAgentPhotoChatMessage, boolean z, boolean z2, boolean z3) {
        String cornerRadius;
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(humanAgentPhotoChatMessage, "message");
        RelativeLayout relativeLayout = (RelativeLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.main_container);
        relativeLayout.setVisibility(8);
        if (!humanAgentPhotoChatMessage.getIsVisible()) {
            Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
            return;
        }
        final ChatAdapter.ChatItemClickListener e = this.a.getE();
        UjetStylesOptions ujetStylesOptions = this.b.v;
        AgentMessageStyle agentMessageBubbles = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getAgentMessageBubbles();
        float f = (agentMessageBubbles == null || (cornerRadius = agentMessageBubbles.getCornerRadius()) == null) ? 0.0f : Float.parseFloat(cornerRadius);
        float fDpToPx = f > 0.0f ? this.e.dpToPx(f) : 16.0f;
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ChatMediaUtil.a(view);
        int iA = ChatMediaUtil.a(this.d, humanAgentPhotoChatMessage.getMediaFiles());
        RecyclerView recyclerViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.photos_recycler_view);
        Context context = recyclerViewFindViewById.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ArrayList<MediaFile> mediaFiles = humanAgentPhotoChatMessage.getMediaFiles();
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.timestamp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.timestamp)");
        AttachmentsAdapter attachmentsAdapter = new AttachmentsAdapter(context, mediaFiles, fDpToPx, (TextView) viewFindViewById, new MediaClickedCallback() { // from class: co.ujet.android.app.chat.viewholders.HumanAgentPhotosChatMessageViewHolder$bind$recyclerView$1$1
            @Override // co.ujet.android.app.chat.viewholders.MediaClickedCallback
            public final void a(int i) {
                ChatAdapter.ChatItemClickListener chatItemClickListener = e;
                if (chatItemClickListener != null) {
                    chatItemClickListener.a(humanAgentPhotoChatMessage, i);
                }
            }
        }, false, iA);
        this.g = attachmentsAdapter;
        recyclerViewFindViewById.setAdapter(attachmentsAdapter);
        int size = humanAgentPhotoChatMessage.getMediaFiles().size();
        if (size >= 3) {
            size = 3;
        }
        recyclerViewFindViewById.setLayoutManager(new GridLayoutManager(recyclerViewFindViewById.getContext(), size));
        ChatMediaUtil.a(recyclerViewFindViewById, humanAgentPhotoChatMessage.getMediaFiles(), iA);
        ImageView imageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.download_attachment_icon);
        if (imageView != null) {
            UjetStyle ujetStyle = this.e;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: co.ujet.android.app.chat.viewholders.HumanAgentPhotosChatMessageViewHolder$bind$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final Object invoke() {
                    View view2 = ((RecyclerView.ViewHolder) this.a).itemView;
                    Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                    ChatMediaUtil.a(view2, this.a.e.getColorPrimary(), e, humanAgentPhotoChatMessage.getMediaFiles(), this.a.getAdapterPosition(), "photo");
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
            Intrinsics.checkNotNullParameter(function0, "onDownloadIconClicked");
            ChatMediaUtil.a(imageView, ujetStyle, function0);
            imageView.setContentDescription(imageView.getContext().getString(R.string.ujet_chat_save_image_accessibility));
        }
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        a(view2, humanAgentPhotoChatMessage, z3);
        View view3 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view3, "itemView");
        a(view3, humanAgentPhotoChatMessage, z, z2);
        LifecycleOwner lifecycleOwner = this.f;
        ArrayList<MediaFile> mediaFiles2 = humanAgentPhotoChatMessage.getMediaFiles();
        AttachmentsAdapter attachmentsAdapter2 = this.g;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mediaFiles2, "mediaFiles");
        ChatMediaUtil.a(this.d, lifecycleOwner, mediaFiles2, new MediaChatMessageViewHolder$loadBitmapFromCacheFile$1(relativeLayout, recyclerViewFindViewById, attachmentsAdapter2));
        Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) this).itemView, "itemView");
    }
}
