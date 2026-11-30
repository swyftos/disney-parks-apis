package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.ui.style.UjetStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/VirtualAgentDocumentChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/DocumentChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VirtualAgentDocumentChatMessageViewHolder extends DocumentChatMessageViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualAgentDocumentChatMessageViewHolder(ChatAdapterInteractor adapter, ViewGroup parent, FragmentActivity activity, UjetStyle ujetStyle) {
        super(adapter, activity, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) activity, parent, R.layout.ujet_view_chat_message_virtual_agent_document));
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
    }
}
