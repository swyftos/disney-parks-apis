package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.ui.style.UjetStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/VirtualAgentDocumentChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/DocumentChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VirtualAgentDocumentChatMessageViewHolder extends DocumentChatMessageViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualAgentDocumentChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a((Activity) fragmentActivity, viewGroup, R.layout.ujet_view_chat_message_virtual_agent_document));
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
    }
}
