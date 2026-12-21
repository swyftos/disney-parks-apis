package co.ujet.android.app.chat;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.R;
import co.ujet.android.app.chat.viewholders.HumanAgentDocumentChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.HumanAgentPhotosChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.HumanAgentVideosChatMessageViewHolder;
import co.ujet.android.ui.style.UjetStyle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "co.ujet.android.app.chat.ChatFragment$updateDownloadAttachmentView$1", f = "ChatFragment.kt", i = {}, l = {2037}, m = "invokeSuspend", n = {}, s = {})
final class ChatFragment$updateDownloadAttachmentView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ChatFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatFragment$updateDownloadAttachmentView$1(ChatFragment chatFragment, Continuation continuation) {
        super(2, continuation);
        this.c = chatFragment;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        ChatFragment$updateDownloadAttachmentView$1 chatFragment$updateDownloadAttachmentView$1 = new ChatFragment$updateDownloadAttachmentView$1(this.c, continuation);
        chatFragment$updateDownloadAttachmentView$1.b = obj;
        return chatFragment$updateDownloadAttachmentView$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        ChatFragment$updateDownloadAttachmentView$1 chatFragment$updateDownloadAttachmentView$1 = new ChatFragment$updateDownloadAttachmentView$1(this.c, (Continuation) obj2);
        chatFragment$updateDownloadAttachmentView$1.b = (CoroutineScope) obj;
        return chatFragment$updateDownloadAttachmentView$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x0115  */
    public final Object invokeSuspend(Object obj) {
        ChatFragment chatFragment;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        String str;
        int iHashCode;
        HumanAgentDocumentChatMessageViewHolder humanAgentDocumentChatMessageViewHolder;
        int i;
        RelativeLayout relativeLayout;
        HumanAgentPhotosChatMessageViewHolder humanAgentPhotosChatMessageViewHolder;
        AttachmentsAdapter attachmentsAdapter;
        HumanAgentVideosChatMessageViewHolder humanAgentVideosChatMessageViewHolder;
        AttachmentsAdapter attachmentsAdapter2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ChatFragment chatFragment2 = this.c;
            RecyclerView recyclerView = chatFragment2.t;
            if (recyclerView == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(chatFragment2.A0)) == null) {
                ChatFragment chatFragment3 = this.c;
                this.b = chatFragment3;
                this.a = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatFragment = chatFragment3;
            }
            str = this.c.v0;
            if (str != null) {
                iHashCode = str.hashCode();
                if (iHashCode != 93166550) {
                    if (iHashCode != 106642994) {
                        if (iHashCode != 112202875) {
                            if (iHashCode == 861720859 && str.equals("document")) {
                                humanAgentDocumentChatMessageViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentDocumentChatMessageViewHolder ? (HumanAgentDocumentChatMessageViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
                                if (humanAgentDocumentChatMessageViewHolder != null) {
                                    boolean z = this.c.u0;
                                    i = R.id.download_attachment_icon;
                                    relativeLayout = (RelativeLayout) ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.document_container);
                                    if (relativeLayout != null) {
                                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                                        layoutParams.addRule(16, i);
                                        relativeLayout.setLayoutParams(layoutParams);
                                    }
                                    View view = ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView;
                                    Intrinsics.checkNotNullExpressionValue(view, "itemView");
                                    UjetStyle ujetStyle = humanAgentDocumentChatMessageViewHolder.e;
                                    Intrinsics.checkNotNullParameter(view, "itemView");
                                    Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
                                    ChatMediaUtil.a(view);
                                    ChatMediaUtil.a((ImageView) view.findViewById(R.id.download_attachment_icon), ujetStyle, z);
                                }
                            }
                        } else if (str.equals("video")) {
                            humanAgentVideosChatMessageViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentVideosChatMessageViewHolder ? (HumanAgentVideosChatMessageViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
                            if (humanAgentVideosChatMessageViewHolder != null) {
                                boolean z2 = this.c.u0;
                                View view2 = ((RecyclerView.ViewHolder) humanAgentVideosChatMessageViewHolder).itemView;
                                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                                UjetStyle ujetStyle2 = humanAgentVideosChatMessageViewHolder.e;
                                Intrinsics.checkNotNullParameter(view2, "itemView");
                                Intrinsics.checkNotNullParameter(ujetStyle2, "ujetStyle");
                                ChatMediaUtil.a(view2);
                                ChatMediaUtil.a((ImageView) view2.findViewById(R.id.download_attachment_icon), ujetStyle2, z2);
                                attachmentsAdapter2 = humanAgentVideosChatMessageViewHolder.g;
                                if (attachmentsAdapter2 != null) {
                                    attachmentsAdapter2.notifyDataSetChanged();
                                }
                            }
                        }
                    } else if (str.equals("photo")) {
                        humanAgentPhotosChatMessageViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentPhotosChatMessageViewHolder ? (HumanAgentPhotosChatMessageViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
                        if (humanAgentPhotosChatMessageViewHolder != null) {
                            boolean z3 = this.c.u0;
                            View view3 = ((RecyclerView.ViewHolder) humanAgentPhotosChatMessageViewHolder).itemView;
                            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
                            UjetStyle ujetStyle3 = humanAgentPhotosChatMessageViewHolder.e;
                            Intrinsics.checkNotNullParameter(view3, "itemView");
                            Intrinsics.checkNotNullParameter(ujetStyle3, "ujetStyle");
                            ChatMediaUtil.a(view3);
                            ChatMediaUtil.a((ImageView) view3.findViewById(R.id.download_attachment_icon), ujetStyle3, z3);
                            attachmentsAdapter = humanAgentPhotosChatMessageViewHolder.g;
                            if (attachmentsAdapter != null) {
                                attachmentsAdapter.notifyDataSetChanged();
                            }
                        }
                    }
                } else if (str.equals("audio")) {
                    if (viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentDocumentChatMessageViewHolder) {
                    }
                    if (humanAgentDocumentChatMessageViewHolder != null) {
                        boolean z4 = this.c.u0;
                        i = R.id.download_attachment_icon;
                        relativeLayout = (RelativeLayout) ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.document_container);
                        if (relativeLayout != null) {
                            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                            layoutParams2.addRule(16, i);
                            relativeLayout.setLayoutParams(layoutParams2);
                        }
                        View view4 = ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView;
                        Intrinsics.checkNotNullExpressionValue(view4, "itemView");
                        UjetStyle ujetStyle4 = humanAgentDocumentChatMessageViewHolder.e;
                        Intrinsics.checkNotNullParameter(view4, "itemView");
                        Intrinsics.checkNotNullParameter(ujetStyle4, "ujetStyle");
                        ChatMediaUtil.a(view4);
                        ChatMediaUtil.a((ImageView) view4.findViewById(R.id.download_attachment_icon), ujetStyle4, z4);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        chatFragment = (ChatFragment) this.b;
        ResultKt.throwOnFailure(obj);
        RecyclerView recyclerView2 = chatFragment.t;
        viewHolderFindViewHolderForAdapterPosition = recyclerView2 != null ? recyclerView2.findViewHolderForAdapterPosition(chatFragment.A0) : null;
        str = this.c.v0;
        if (str != null) {
            iHashCode = str.hashCode();
            if (iHashCode != 93166550) {
                if (iHashCode != 106642994) {
                    if (iHashCode != 112202875) {
                        if (iHashCode == 861720859) {
                            if (viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentDocumentChatMessageViewHolder) {
                            }
                            if (humanAgentDocumentChatMessageViewHolder != null) {
                                boolean z5 = this.c.u0;
                                i = R.id.download_attachment_icon;
                                relativeLayout = (RelativeLayout) ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.document_container);
                                if (relativeLayout != null) {
                                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                                    layoutParams3.addRule(16, i);
                                    relativeLayout.setLayoutParams(layoutParams3);
                                }
                                View view5 = ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView;
                                Intrinsics.checkNotNullExpressionValue(view5, "itemView");
                                UjetStyle ujetStyle5 = humanAgentDocumentChatMessageViewHolder.e;
                                Intrinsics.checkNotNullParameter(view5, "itemView");
                                Intrinsics.checkNotNullParameter(ujetStyle5, "ujetStyle");
                                ChatMediaUtil.a(view5);
                                ChatMediaUtil.a((ImageView) view5.findViewById(R.id.download_attachment_icon), ujetStyle5, z5);
                            }
                        }
                    } else if (str.equals("video")) {
                        if (viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentVideosChatMessageViewHolder) {
                        }
                        if (humanAgentVideosChatMessageViewHolder != null) {
                            boolean z6 = this.c.u0;
                            View view6 = ((RecyclerView.ViewHolder) humanAgentVideosChatMessageViewHolder).itemView;
                            Intrinsics.checkNotNullExpressionValue(view6, "itemView");
                            UjetStyle ujetStyle6 = humanAgentVideosChatMessageViewHolder.e;
                            Intrinsics.checkNotNullParameter(view6, "itemView");
                            Intrinsics.checkNotNullParameter(ujetStyle6, "ujetStyle");
                            ChatMediaUtil.a(view6);
                            ChatMediaUtil.a((ImageView) view6.findViewById(R.id.download_attachment_icon), ujetStyle6, z6);
                            attachmentsAdapter2 = humanAgentVideosChatMessageViewHolder.g;
                            if (attachmentsAdapter2 != null) {
                                attachmentsAdapter2.notifyDataSetChanged();
                            }
                        }
                    }
                } else if (str.equals("photo")) {
                    if (viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentPhotosChatMessageViewHolder) {
                    }
                    if (humanAgentPhotosChatMessageViewHolder != null) {
                        boolean z7 = this.c.u0;
                        View view7 = ((RecyclerView.ViewHolder) humanAgentPhotosChatMessageViewHolder).itemView;
                        Intrinsics.checkNotNullExpressionValue(view7, "itemView");
                        UjetStyle ujetStyle7 = humanAgentPhotosChatMessageViewHolder.e;
                        Intrinsics.checkNotNullParameter(view7, "itemView");
                        Intrinsics.checkNotNullParameter(ujetStyle7, "ujetStyle");
                        ChatMediaUtil.a(view7);
                        ChatMediaUtil.a((ImageView) view7.findViewById(R.id.download_attachment_icon), ujetStyle7, z7);
                        attachmentsAdapter = humanAgentPhotosChatMessageViewHolder.g;
                        if (attachmentsAdapter != null) {
                            attachmentsAdapter.notifyDataSetChanged();
                        }
                    }
                }
            } else if (str.equals("audio")) {
                if (viewHolderFindViewHolderForAdapterPosition instanceof HumanAgentDocumentChatMessageViewHolder) {
                }
                if (humanAgentDocumentChatMessageViewHolder != null) {
                    boolean z8 = this.c.u0;
                    i = R.id.download_attachment_icon;
                    relativeLayout = (RelativeLayout) ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.document_container);
                    if (relativeLayout != null) {
                        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams4.addRule(16, i);
                        relativeLayout.setLayoutParams(layoutParams4);
                    }
                    View view8 = ((RecyclerView.ViewHolder) humanAgentDocumentChatMessageViewHolder).itemView;
                    Intrinsics.checkNotNullExpressionValue(view8, "itemView");
                    UjetStyle ujetStyle8 = humanAgentDocumentChatMessageViewHolder.e;
                    Intrinsics.checkNotNullParameter(view8, "itemView");
                    Intrinsics.checkNotNullParameter(ujetStyle8, "ujetStyle");
                    ChatMediaUtil.a(view8);
                    ChatMediaUtil.a((ImageView) view8.findViewById(R.id.download_attachment_icon), ujetStyle8, z8);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
