package co.ujet.android.app.chat;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.R;
import co.ujet.android.app.chat.data.ChatMessageChangeListener;
import co.ujet.android.app.chat.data.ChatMessageDataSource;
import co.ujet.android.app.chat.viewholders.BaseChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.ChatEndedMessageViewHolder;
import co.ujet.android.app.chat.viewholders.ContentCardsChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.DividerMarkerChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.DocumentChatMessageViewHolder$setupDocumentViewCommonAttributes$1;
import co.ujet.android.app.chat.viewholders.EndUserChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.EndUserDocumentChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.EndUserPhotoChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.EndUserVideoChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.GreetingChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.HeaderFooterMessageViewHolder;
import co.ujet.android.app.chat.viewholders.HumanAgentChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.HumanAgentDocumentChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.HumanAgentPhotosChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.HumanAgentVideosChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.NotificationChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.VirtualAgentChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.VirtualAgentDocumentChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.VirtualAgentPhotoChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.VirtualAgentVideoChatMessageViewHolder;
import co.ujet.android.app.chat.viewholders.WebFormChatMessageViewHolder;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.domain.chat.ContentCardButton;
import co.ujet.android.commons.domain.chat.message.ChatEndedMessage;
import co.ujet.android.commons.domain.chat.message.ContentCardChatMessage;
import co.ujet.android.commons.domain.chat.message.DividerMarkerChatMessage;
import co.ujet.android.commons.domain.chat.message.EndUserChatMessage;
import co.ujet.android.commons.domain.chat.message.EndUserDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.EndUserPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.FooterChatMessage;
import co.ujet.android.commons.domain.chat.message.GreetingChatMessage;
import co.ujet.android.commons.domain.chat.message.HeaderChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.NotificationMessage;
import co.ujet.android.commons.domain.chat.message.QuickReplyButton;
import co.ujet.android.commons.domain.chat.message.TransferStartedMessage;
import co.ujet.android.commons.domain.chat.message.VideoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyButtonsChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyListChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.WebFormChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import co.ujet.android.commons.extensions.ImageViewExtensionsKt;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/chat/ChatAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lco/ujet/android/app/chat/viewholders/BaseChatMessageViewHolder;", "Lco/ujet/android/app/chat/data/ChatMessageChangeListener;", "Lco/ujet/android/app/chat/ChatAdapterInteractor;", "ChatItemClickListener", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\nco/ujet/android/app/chat/ChatAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,420:1\n1#2:421\n*E\n"})
public final class ChatAdapter extends RecyclerView.Adapter<BaseChatMessageViewHolder> implements ChatMessageChangeListener, ChatAdapterInteractor {
    public static final HashMap j = MapsKt.hashMapOf(new Pair[]{new Pair(Reflection.getOrCreateKotlinClass(HumanAgentChatMessage.class), 0), new Pair(Reflection.getOrCreateKotlinClass(EndUserChatMessage.class), 1), new Pair(Reflection.getOrCreateKotlinClass(GreetingChatMessage.class), 2), new Pair(Reflection.getOrCreateKotlinClass(EndUserPhotoChatMessage.class), 3), new Pair(Reflection.getOrCreateKotlinClass(VideoChatMessage.class), 4), new Pair(Reflection.getOrCreateKotlinClass(VirtualAgentChatMessage.class), 5), new Pair(Reflection.getOrCreateKotlinClass(VirtualAgentQuickReplyListChatMessage.class), 5), new Pair(Reflection.getOrCreateKotlinClass(VirtualAgentQuickReplyButtonsChatMessage.class), 5), new Pair(Reflection.getOrCreateKotlinClass(EndUserDocumentChatMessage.class), 8), new Pair(Reflection.getOrCreateKotlinClass(HumanAgentDocumentChatMessage.class), 9), new Pair(Reflection.getOrCreateKotlinClass(VirtualAgentDocumentChatMessage.class), 10), new Pair(Reflection.getOrCreateKotlinClass(VirtualAgentPhotoChatMessage.class), 11), new Pair(Reflection.getOrCreateKotlinClass(ChatEndedMessage.class), 12), new Pair(Reflection.getOrCreateKotlinClass(HumanAgentPhotoChatMessage.class), 13), new Pair(Reflection.getOrCreateKotlinClass(HumanAgentVideoChatMessage.class), 14), new Pair(Reflection.getOrCreateKotlinClass(VirtualAgentVideoChatMessage.class), 15), new Pair(Reflection.getOrCreateKotlinClass(ContentCardChatMessage.class), 16), new Pair(Reflection.getOrCreateKotlinClass(DividerMarkerChatMessage.class), 17), new Pair(Reflection.getOrCreateKotlinClass(WebFormChatMessage.class), 18), new Pair(Reflection.getOrCreateKotlinClass(HeaderChatMessage.class), 99), new Pair(Reflection.getOrCreateKotlinClass(FooterChatMessage.class), 100)});
    public final Activity a;
    public final UjetStyle b;
    public final LifecycleOwner c;
    public Boolean d;
    public ChatItemClickListener e;
    public ChatMessageDataSource f;
    public final LinkedHashMap g;
    public final ArrayList h;
    public final ArrayList i;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/ChatAdapter$ChatItemClickListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface ChatItemClickListener {
        void K();

        void a(ContentCard contentCard);

        void a(ContentCardButton contentCardButton, ContentCard contentCard, int i);

        void a(VirtualAgentQuickReplyChatMessage virtualAgentQuickReplyChatMessage, QuickReplyButton quickReplyButton);

        void a(WebFormChatMessage webFormChatMessage, int i);

        void a(ChatMessage chatMessage, int i);

        void a(ArrayList arrayList, int i, String str);

        void b(SendableChatMessage sendableChatMessage);

        void f0();

        void g(int i);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R(\u0010\u001b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019\u0012\u0004\u0012\u00020\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lco/ujet/android/app/chat/ChatAdapter$Companion;", "", "", "CHAT_ENDED_MESSAGE", "I", "CONTENT_CARD_CHAT_MESSAGE", "DIVIDER_MARKER_CHAT_MESSAGE", "END_USER_CHAT_MESSAGE", "END_USER_DOCUMENT_CHAT_MESSAGE", "END_USER_PHOTO_CHAT_MESSAGE", "FOOTER_CHAT_MESSAGE", "GREETING_CHAT_MESSAGE", "HEADER_CHAT_MESSAGE", "HUMAN_AGENT_CHAT_MESSAGE", "HUMAN_AGENT_DOCUMENT_CHAT_MESSAGE", "HUMAN_AGENT_PHOTO_CHAT_MESSAGE", "HUMAN_AGENT_VIDEO_CHAT_MESSAGE", "UNKNOWN_MESSAGE_TYPE", "VIDEO_CHAT_MESSAGE", "VIRTUAL_AGENT_CHAT_MESSAGE", "VIRTUAL_AGENT_DOCUMENT_CHAT_MESSAGE", "VIRTUAL_AGENT_PHOTO_CHAT_MESSAGE", "VIRTUAL_AGENT_VIDEO_CHAT_MESSAGE", "WEB_FORM_CHAT_MESSAGE", "Ljava/util/HashMap;", "Lkotlin/reflect/KClass;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "itemTypes", "Ljava/util/HashMap;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public ChatAdapter(FragmentActivity fragmentActivity, UjetStyle ujetStyle, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = fragmentActivity;
        this.b = ujetStyle;
        this.c = lifecycleOwner;
        this.g = new LinkedHashMap();
        this.h = new ArrayList();
        this.i = new ArrayList();
    }

    @Override // co.ujet.android.app.chat.ChatAdapterInteractor
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ChatItemClickListener getE() {
        return this.e;
    }

    @Override // co.ujet.android.app.chat.data.ChatMessageChangeListener
    public final void b() {
        d();
        notifyDataSetChanged();
    }

    @Override // co.ujet.android.app.chat.ChatAdapterInteractor
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getD() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    public final void d() {
        ChatMessage chatMessageA;
        ChatMessage chatMessageA2;
        this.g.clear();
        ChatMessageDataSource chatMessageDataSource = this.f;
        int count = chatMessageDataSource != null ? chatMessageDataSource.getCount() : 0;
        long time = 0;
        Agent agent = null;
        boolean zMessageByEndUser = false;
        for (int i = 0; i < count; i++) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(GroupFlag.class);
            ChatMessageDataSource chatMessageDataSource2 = this.f;
            if (chatMessageDataSource2 != null && (chatMessageA = chatMessageDataSource2.a(i)) != null) {
                ChatMessageDataSource chatMessageDataSource3 = this.f;
                ChatMessage chatMessageA3 = chatMessageDataSource3 != null ? chatMessageDataSource3.a(i + 1) : null;
                if (chatMessageA.getTimestamp().getTime() - time > 180000 || !Intrinsics.areEqual(chatMessageA.getVirtualAgent(), agent) || chatMessageA.messageByEndUser() != zMessageByEndUser) {
                    enumSetNoneOf.add(GroupFlag.START);
                    time = chatMessageA.getTimestamp().getTime();
                    agent = chatMessageA.getVirtualAgent();
                    zMessageByEndUser = chatMessageA.messageByEndUser();
                }
                if (((chatMessageA3 instanceof VirtualAgentPhotoChatMessage) || (chatMessageA3 instanceof VirtualAgentDocumentChatMessage) || (chatMessageA3 instanceof VirtualAgentChatMessage) || (chatMessageA3 instanceof VirtualAgentVideoChatMessage)) && (chatMessageA3 instanceof VirtualAgentQuickReplyButtonsChatMessage) && StringsKt.isBlank(((VirtualAgentQuickReplyButtonsChatMessage) chatMessageA3).getMessage())) {
                    enumSetNoneOf.add(GroupFlag.END);
                }
                if (i != count - 1) {
                    ChatMessageDataSource chatMessageDataSource4 = this.f;
                    if (chatMessageDataSource4 != null && (chatMessageA2 = chatMessageDataSource4.a(i + 1)) != null) {
                        Agent agent2 = chatMessageA.getVirtualAgent();
                        boolean zMessageByEndUser2 = chatMessageA.messageByEndUser();
                        if (chatMessageA2.getTimestamp().getTime() - time > 180000 || !Intrinsics.areEqual(chatMessageA2.getVirtualAgent(), agent2) || chatMessageA2.messageByEndUser() != zMessageByEndUser2) {
                            enumSetNoneOf.add(GroupFlag.END);
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        LinkedHashMap linkedHashMap = this.g;
                        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "flags");
                        linkedHashMap.put(numValueOf, enumSetNoneOf);
                    }
                } else {
                    enumSetNoneOf.add(GroupFlag.END);
                    Integer numValueOf2 = Integer.valueOf(i);
                    LinkedHashMap linkedHashMap2 = this.g;
                    Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "flags");
                    linkedHashMap2.put(numValueOf2, enumSetNoneOf);
                }
            }
        }
    }

    public final int getItemCount() {
        ChatMessageDataSource chatMessageDataSource = this.f;
        return this.i.size() + this.h.size() + (chatMessageDataSource != null ? chatMessageDataSource.getCount() : 0);
    }

    public final long getItemId(int i) {
        ChatMessageDataSource chatMessageDataSource = this.f;
        ChatMessage chatMessageA = chatMessageDataSource != null ? chatMessageDataSource.a(i) : null;
        if (chatMessageA != null) {
            return chatMessageA.getLocalId();
        }
        return 0L;
    }

    public final int getItemViewType(int i) {
        Integer num;
        if (i == 0 && !this.h.isEmpty()) {
            return 99;
        }
        if (i >= getItemCount() - this.i.size() && !this.i.isEmpty()) {
            return 100;
        }
        int size = i - this.h.size();
        ChatMessageDataSource chatMessageDataSource = this.f;
        ChatMessage chatMessageA = chatMessageDataSource != null ? chatMessageDataSource.a(size) : null;
        if (chatMessageA == null || (num = (Integer) j.get(Reflection.getOrCreateKotlinClass(chatMessageA.getClass()))) == null) {
            num = 1000;
        }
        return num.intValue();
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i != 99 && i != 100) {
            if (i == 0) {
                return new HumanAgentChatMessageViewHolder(this, viewGroup, this.a, this.b);
            }
            if (i == 1) {
                return new EndUserChatMessageViewHolder(this, viewGroup, this.a, this.b);
            }
            if (i == 2) {
                return new GreetingChatMessageViewHolder(this, viewGroup, this.a, this.b);
            }
            if (i == 3) {
                return new EndUserPhotoChatMessageViewHolder(this, viewGroup, this.a, this.b);
            }
            if (i == 4) {
                return new EndUserVideoChatMessageViewHolder(this, viewGroup, this.a, this.b);
            }
            if (i == 5) {
                return new VirtualAgentChatMessageViewHolder(this, viewGroup, this.a, this.b);
            }
            switch (i) {
                case 8:
                    return new EndUserDocumentChatMessageViewHolder(this, viewGroup, this.a, this.b);
                case 9:
                    return new HumanAgentDocumentChatMessageViewHolder(this, viewGroup, this.a, this.b);
                case 10:
                    return new VirtualAgentDocumentChatMessageViewHolder(this, viewGroup, this.a, this.b);
                case 11:
                    return new VirtualAgentPhotoChatMessageViewHolder(this, viewGroup, this.a, this.b);
                case 12:
                    return new ChatEndedMessageViewHolder(this, viewGroup, this.a, this.b);
                case 13:
                    return new HumanAgentPhotosChatMessageViewHolder(this, viewGroup, this.a, this.b, this.c);
                case 14:
                    return new HumanAgentVideosChatMessageViewHolder(this, viewGroup, this.a, this.b, this.c);
                case 15:
                    return new VirtualAgentVideoChatMessageViewHolder(this, viewGroup, this.a, this.b);
                case 16:
                    return new ContentCardsChatMessageViewHolder(this, viewGroup, this.a, this.b);
                case 17:
                    return new DividerMarkerChatMessageViewHolder(this, viewGroup, this.a, this.b);
                case 18:
                    return new WebFormChatMessageViewHolder(this, viewGroup, this.a, this.b);
                default:
                    return new NotificationChatMessageViewHolder(this, viewGroup, this.a, this.b);
            }
        }
        return new HeaderFooterMessageViewHolder(this, viewGroup, this.a);
    }

    public static final void a(ChatAdapter chatAdapter, ChatMessage chatMessage, int i, View view) {
        Intrinsics.checkNotNullParameter(chatAdapter, "this$0");
        ChatItemClickListener chatItemClickListener = chatAdapter.e;
        if (chatItemClickListener != null) {
            chatItemClickListener.a(chatMessage, i);
        }
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(view, "it");
        AccessibilityUtil.updateAccessibilityAction$default(accessibilityUtil, view, true, null, 4, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onBindViewHolder(BaseChatMessageViewHolder baseChatMessageViewHolder, final int i) {
        Object objFirst;
        Pair pair;
        ChatStyles chatStyles;
        String cornerRadius;
        ChatStyles chatStyles2;
        ChatStyles chatStyles3;
        Intrinsics.checkNotNullParameter(baseChatMessageViewHolder, "holder");
        int size = i - this.h.size();
        ChatMessageDataSource chatMessageDataSource = this.f;
        final ChatMessage chatMessageA = chatMessageDataSource != null ? chatMessageDataSource.a(size) : null;
        EnumSet enumSet = (EnumSet) this.g.get(Integer.valueOf(size));
        boolean zContains = enumSet != null ? enumSet.contains(GroupFlag.START) : true;
        EnumSet enumSet2 = (EnumSet) this.g.get(Integer.valueOf(size));
        boolean zContains2 = enumSet2 != null ? enumSet2.contains(GroupFlag.END) : true;
        ChatMessageDataSource chatMessageDataSource2 = this.f;
        boolean z = chatMessageDataSource2 != null && chatMessageDataSource2.getC();
        ((RecyclerView.ViewHolder) baseChatMessageViewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.ChatAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatAdapter.a(this.f$0, chatMessageA, i, view);
            }
        });
        if (baseChatMessageViewHolder instanceof EndUserChatMessageViewHolder) {
            EndUserChatMessageViewHolder endUserChatMessageViewHolder = (EndUserChatMessageViewHolder) baseChatMessageViewHolder;
            EndUserChatMessage endUserChatMessage = chatMessageA instanceof EndUserChatMessage ? (EndUserChatMessage) chatMessageA : null;
            if (endUserChatMessage == null) {
                return;
            }
            endUserChatMessageViewHolder.a(endUserChatMessage, zContains, zContains2);
            return;
        }
        if (baseChatMessageViewHolder instanceof EndUserDocumentChatMessageViewHolder) {
            EndUserDocumentChatMessageViewHolder endUserDocumentChatMessageViewHolder = (EndUserDocumentChatMessageViewHolder) baseChatMessageViewHolder;
            EndUserDocumentChatMessage endUserDocumentChatMessage = chatMessageA instanceof EndUserDocumentChatMessage ? (EndUserDocumentChatMessage) chatMessageA : null;
            if (endUserDocumentChatMessage == null) {
                return;
            }
            endUserDocumentChatMessageViewHolder.a(endUserDocumentChatMessage, z, zContains, zContains2);
            return;
        }
        if (baseChatMessageViewHolder instanceof EndUserPhotoChatMessageViewHolder) {
            EndUserPhotoChatMessageViewHolder endUserPhotoChatMessageViewHolder = (EndUserPhotoChatMessageViewHolder) baseChatMessageViewHolder;
            EndUserPhotoChatMessage endUserPhotoChatMessage = chatMessageA instanceof EndUserPhotoChatMessage ? (EndUserPhotoChatMessage) chatMessageA : null;
            if (endUserPhotoChatMessage == null) {
                return;
            }
            endUserPhotoChatMessageViewHolder.a(endUserPhotoChatMessage, zContains, zContains2);
            return;
        }
        if (baseChatMessageViewHolder instanceof EndUserVideoChatMessageViewHolder) {
            EndUserVideoChatMessageViewHolder endUserVideoChatMessageViewHolder = (EndUserVideoChatMessageViewHolder) baseChatMessageViewHolder;
            VideoChatMessage videoChatMessage = chatMessageA instanceof VideoChatMessage ? (VideoChatMessage) chatMessageA : null;
            if (videoChatMessage == null) {
                return;
            }
            endUserVideoChatMessageViewHolder.a(videoChatMessage, zContains, zContains2);
            return;
        }
        if (baseChatMessageViewHolder instanceof HumanAgentChatMessageViewHolder) {
            HumanAgentChatMessageViewHolder humanAgentChatMessageViewHolder = (HumanAgentChatMessageViewHolder) baseChatMessageViewHolder;
            HumanAgentChatMessage humanAgentChatMessage = chatMessageA instanceof HumanAgentChatMessage ? (HumanAgentChatMessage) chatMessageA : null;
            if (humanAgentChatMessage == null) {
                return;
            }
            humanAgentChatMessageViewHolder.a(humanAgentChatMessage, z, zContains, zContains2, ((HumanAgentChatMessage) chatMessageA).getIsMarkDownSupported());
            return;
        }
        if (baseChatMessageViewHolder instanceof HumanAgentDocumentChatMessageViewHolder) {
            HumanAgentDocumentChatMessageViewHolder humanAgentDocumentChatMessageViewHolder = (HumanAgentDocumentChatMessageViewHolder) baseChatMessageViewHolder;
            HumanAgentDocumentChatMessage humanAgentDocumentChatMessage = chatMessageA instanceof HumanAgentDocumentChatMessage ? (HumanAgentDocumentChatMessage) chatMessageA : null;
            if (humanAgentDocumentChatMessage == null) {
                return;
            }
            humanAgentDocumentChatMessageViewHolder.a(humanAgentDocumentChatMessage, z, zContains, zContains2);
            return;
        }
        if (baseChatMessageViewHolder instanceof HumanAgentPhotosChatMessageViewHolder) {
            HumanAgentPhotosChatMessageViewHolder humanAgentPhotosChatMessageViewHolder = (HumanAgentPhotosChatMessageViewHolder) baseChatMessageViewHolder;
            HumanAgentPhotoChatMessage humanAgentPhotoChatMessage = chatMessageA instanceof HumanAgentPhotoChatMessage ? (HumanAgentPhotoChatMessage) chatMessageA : null;
            if (humanAgentPhotoChatMessage == null) {
                return;
            }
            humanAgentPhotosChatMessageViewHolder.a(humanAgentPhotoChatMessage, z, zContains, zContains2);
            return;
        }
        if (baseChatMessageViewHolder instanceof HumanAgentVideosChatMessageViewHolder) {
            HumanAgentVideosChatMessageViewHolder humanAgentVideosChatMessageViewHolder = (HumanAgentVideosChatMessageViewHolder) baseChatMessageViewHolder;
            HumanAgentVideoChatMessage humanAgentVideoChatMessage = chatMessageA instanceof HumanAgentVideoChatMessage ? (HumanAgentVideoChatMessage) chatMessageA : null;
            if (humanAgentVideoChatMessage == null) {
                return;
            }
            humanAgentVideosChatMessageViewHolder.a(humanAgentVideoChatMessage, z, zContains, zContains2);
            return;
        }
        if (baseChatMessageViewHolder instanceof VirtualAgentChatMessageViewHolder) {
            VirtualAgentChatMessageViewHolder virtualAgentChatMessageViewHolder = (VirtualAgentChatMessageViewHolder) baseChatMessageViewHolder;
            VirtualAgentChatMessage virtualAgentChatMessage = chatMessageA instanceof VirtualAgentChatMessage ? (VirtualAgentChatMessage) chatMessageA : null;
            if (virtualAgentChatMessage == null) {
                return;
            }
            virtualAgentChatMessageViewHolder.a(virtualAgentChatMessage, z, zContains, zContains2, ((VirtualAgentChatMessage) chatMessageA).getIsMarkDownSupported());
            return;
        }
        if (baseChatMessageViewHolder instanceof VirtualAgentDocumentChatMessageViewHolder) {
            VirtualAgentDocumentChatMessageViewHolder virtualAgentDocumentChatMessageViewHolder = (VirtualAgentDocumentChatMessageViewHolder) baseChatMessageViewHolder;
            VirtualAgentDocumentChatMessage virtualAgentDocumentChatMessage = chatMessageA instanceof VirtualAgentDocumentChatMessage ? (VirtualAgentDocumentChatMessage) chatMessageA : null;
            if (virtualAgentDocumentChatMessage == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(virtualAgentDocumentChatMessage, "message");
            View viewFindViewById = ((RecyclerView.ViewHolder) virtualAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.document_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.document_container)");
            UjetStylesOptions ujetStylesOptions = virtualAgentDocumentChatMessageViewHolder.b.v;
            AgentMessageStyle agentMessageBubbles = (ujetStylesOptions == null || (chatStyles3 = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles3.getAgentMessageBubbles();
            Drawable drawable = ContextCompat.getDrawable(virtualAgentDocumentChatMessageViewHolder.d, R.drawable.ujet_chat_message_background_virtual_agent);
            StyleUtil styleUtil = StyleUtil.INSTANCE;
            styleUtil.applyDefaultStyle(virtualAgentDocumentChatMessageViewHolder.d, virtualAgentDocumentChatMessageViewHolder.e, viewFindViewById, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null, drawable, virtualAgentDocumentChatMessageViewHolder.e.getChatVirtualAgentMessageBubbleBorderColor(), null);
            styleUtil.updateBackgroundStyle(viewFindViewById, agentMessageBubbles != null ? agentMessageBubbles.getBackgroundColor() : null, agentMessageBubbles != null ? agentMessageBubbles.getCornerRadius() : null, agentMessageBubbles != null ? agentMessageBubbles.getBorder() : null);
            View viewFindViewById2 = ((RecyclerView.ViewHolder) virtualAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.file_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.file_name)");
            TextView textView = (TextView) viewFindViewById2;
            UjetViewStyler.INSTANCE.styleRemoteChatText(virtualAgentDocumentChatMessageViewHolder.e, textView);
            View view = ((RecyclerView.ViewHolder) virtualAgentDocumentChatMessageViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            boolean z2 = z;
            virtualAgentDocumentChatMessageViewHolder.a(view, virtualAgentDocumentChatMessage, virtualAgentDocumentChatMessage.getAgentName(), z2, zContains, zContains2, DocumentChatMessageViewHolder$setupDocumentViewCommonAttributes$1.a);
            View view2 = ((RecyclerView.ViewHolder) virtualAgentDocumentChatMessageViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            virtualAgentDocumentChatMessageViewHolder.a(view2, virtualAgentDocumentChatMessage, z2, zContains);
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            String string = virtualAgentDocumentChatMessageViewHolder.d.getString(R.string.ujet_chat_virtual_agent);
            String string2 = virtualAgentDocumentChatMessageViewHolder.d.getString(R.string.ujet_chat_type_document);
            TextView textView2 = (TextView) ((RecyclerView.ViewHolder) virtualAgentDocumentChatMessageViewHolder).itemView.findViewById(R.id.timestamp);
            int adapterPosition = virtualAgentDocumentChatMessageViewHolder.getAdapterPosition();
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_virtual_agent)");
            Intrinsics.checkNotNullExpressionValue(textView2, "findViewById(R.id.timestamp)");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_type_document)");
            accessibilityUtil.addChatUserRole(string, viewFindViewById, (976 & 4) != 0 ? null : textView, textView2, (976 & 16) != 0 ? null : null, (976 & 32) != 0 ? "" : string2, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : null, (976 & 256) != 0 ? false : false, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : true, (976 & 2048) != 0 ? false : true, adapterPosition);
            Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) virtualAgentDocumentChatMessageViewHolder).itemView, "itemView");
            return;
        }
        if (baseChatMessageViewHolder instanceof VirtualAgentPhotoChatMessageViewHolder) {
            VirtualAgentPhotoChatMessageViewHolder virtualAgentPhotoChatMessageViewHolder = (VirtualAgentPhotoChatMessageViewHolder) baseChatMessageViewHolder;
            VirtualAgentPhotoChatMessage virtualAgentPhotoChatMessage = chatMessageA instanceof VirtualAgentPhotoChatMessage ? (VirtualAgentPhotoChatMessage) chatMessageA : null;
            if (virtualAgentPhotoChatMessage == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(virtualAgentPhotoChatMessage, "message");
            View viewFindViewById3 = ((RecyclerView.ViewHolder) virtualAgentPhotoChatMessageViewHolder).itemView.findViewById(R.id.photo_image_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.photo_image_view)");
            ImageView imageView = (ImageView) viewFindViewById3;
            UjetStylesOptions ujetStylesOptions2 = virtualAgentPhotoChatMessageViewHolder.b.v;
            AgentMessageStyle agentMessageBubbles2 = (ujetStylesOptions2 == null || (chatStyles2 = ujetStylesOptions2.getChatStyles()) == null) ? null : chatStyles2.getAgentMessageBubbles();
            float f = (agentMessageBubbles2 == null || (cornerRadius = agentMessageBubbles2.getCornerRadius()) == null) ? 0.0f : Float.parseFloat(cornerRadius);
            ImageViewExtensionsKt.loadOrSetInvisible(imageView, virtualAgentPhotoChatMessage.getPhotoUrl(), f > 0.0f ? (int) virtualAgentPhotoChatMessageViewHolder.e.dpToPx(f) : virtualAgentPhotoChatMessageViewHolder.a(co.ujet.android.ui.R.dimen.ujet_chat_corner_radius));
            StyleUtil.INSTANCE.updateBackgroundStyle(imageView, agentMessageBubbles2 != null ? agentMessageBubbles2.getBackgroundColor() : null, agentMessageBubbles2 != null ? agentMessageBubbles2.getCornerRadius() : null, agentMessageBubbles2 != null ? agentMessageBubbles2.getBorder() : null);
            View view3 = ((RecyclerView.ViewHolder) virtualAgentPhotoChatMessageViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            virtualAgentPhotoChatMessageViewHolder.a(view3, virtualAgentPhotoChatMessage, zContains2);
            View view4 = ((RecyclerView.ViewHolder) virtualAgentPhotoChatMessageViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view4, "itemView");
            virtualAgentPhotoChatMessageViewHolder.a(view4, virtualAgentPhotoChatMessage, z, zContains);
            AccessibilityUtil accessibilityUtil2 = AccessibilityUtil.INSTANCE;
            String string3 = virtualAgentPhotoChatMessageViewHolder.d.getString(R.string.ujet_chat_virtual_agent);
            TextView textView3 = (TextView) ((RecyclerView.ViewHolder) virtualAgentPhotoChatMessageViewHolder).itemView.findViewById(R.id.timestamp);
            String string4 = virtualAgentPhotoChatMessageViewHolder.d.getString(R.string.ujet_chat_type_image);
            int adapterPosition2 = virtualAgentPhotoChatMessageViewHolder.getAdapterPosition();
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_chat_virtual_agent)");
            Intrinsics.checkNotNullExpressionValue(textView3, "findViewById(R.id.timestamp)");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.ujet_chat_type_image)");
            accessibilityUtil2.addChatUserRole(string3, imageView, (976 & 4) != 0 ? null : null, textView3, (976 & 16) != 0 ? null : null, (976 & 32) != 0 ? "" : null, (976 & 64) != 0 ? "" : null, (976 & 128) != 0 ? "" : string4, (976 & 256) != 0 ? false : true, (976 & 512) != 0 ? false : false, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : false, (976 & 2048) != 0 ? false : true, adapterPosition2);
            Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) virtualAgentPhotoChatMessageViewHolder).itemView, "itemView");
            return;
        }
        if (baseChatMessageViewHolder instanceof VirtualAgentVideoChatMessageViewHolder) {
            VirtualAgentVideoChatMessageViewHolder virtualAgentVideoChatMessageViewHolder = (VirtualAgentVideoChatMessageViewHolder) baseChatMessageViewHolder;
            VirtualAgentVideoChatMessage virtualAgentVideoChatMessage = chatMessageA instanceof VirtualAgentVideoChatMessage ? (VirtualAgentVideoChatMessage) chatMessageA : null;
            if (virtualAgentVideoChatMessage == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(virtualAgentVideoChatMessage, "message");
            View viewFindViewById4 = ((RecyclerView.ViewHolder) virtualAgentVideoChatMessageViewHolder).itemView.findViewById(R.id.document_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.document_container)");
            UjetStylesOptions ujetStylesOptions3 = virtualAgentVideoChatMessageViewHolder.b.v;
            AgentMessageStyle agentMessageBubbles3 = (ujetStylesOptions3 == null || (chatStyles = ujetStylesOptions3.getChatStyles()) == null) ? null : chatStyles.getAgentMessageBubbles();
            Drawable drawable2 = ContextCompat.getDrawable(virtualAgentVideoChatMessageViewHolder.d, R.drawable.ujet_chat_message_background_virtual_agent);
            StyleUtil styleUtil2 = StyleUtil.INSTANCE;
            styleUtil2.applyDefaultStyle(virtualAgentVideoChatMessageViewHolder.d, virtualAgentVideoChatMessageViewHolder.e, viewFindViewById4, agentMessageBubbles3 != null ? agentMessageBubbles3.getBackgroundColor() : null, agentMessageBubbles3 != null ? agentMessageBubbles3.getCornerRadius() : null, agentMessageBubbles3 != null ? agentMessageBubbles3.getBorder() : null, drawable2, virtualAgentVideoChatMessageViewHolder.e.getChatVirtualAgentMessageBubbleBorderColor(), null);
            styleUtil2.updateBackgroundStyle(viewFindViewById4, agentMessageBubbles3 != null ? agentMessageBubbles3.getBackgroundColor() : null, agentMessageBubbles3 != null ? agentMessageBubbles3.getCornerRadius() : null, agentMessageBubbles3 != null ? agentMessageBubbles3.getBorder() : null);
            View viewFindViewById5 = ((RecyclerView.ViewHolder) virtualAgentVideoChatMessageViewHolder).itemView.findViewById(R.id.file_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.id.file_name)");
            UjetViewStyler.INSTANCE.styleRemoteChatText(virtualAgentVideoChatMessageViewHolder.e, (TextView) viewFindViewById5);
            View view5 = ((RecyclerView.ViewHolder) virtualAgentVideoChatMessageViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view5, "itemView");
            boolean z3 = z;
            virtualAgentVideoChatMessageViewHolder.a(view5, virtualAgentVideoChatMessage, virtualAgentVideoChatMessage.getAgentName(), z3, zContains, zContains2);
            View view6 = ((RecyclerView.ViewHolder) virtualAgentVideoChatMessageViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view6, "itemView");
            virtualAgentVideoChatMessageViewHolder.a(view6, virtualAgentVideoChatMessage, z3, zContains);
            AccessibilityUtil accessibilityUtil3 = AccessibilityUtil.INSTANCE;
            String string5 = virtualAgentVideoChatMessageViewHolder.d.getString(R.string.ujet_chat_virtual_agent);
            TextView textView4 = (TextView) ((RecyclerView.ViewHolder) virtualAgentVideoChatMessageViewHolder).itemView.findViewById(R.id.timestamp);
            String string6 = virtualAgentVideoChatMessageViewHolder.d.getString(R.string.ujet_chat_type_video);
            int adapterPosition3 = virtualAgentVideoChatMessageViewHolder.getAdapterPosition();
            Intrinsics.checkNotNullExpressionValue(string5, "getString(R.string.ujet_chat_virtual_agent)");
            Intrinsics.checkNotNullExpressionValue(textView4, "findViewById(R.id.timestamp)");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(R.string.ujet_chat_type_video)");
            accessibilityUtil3.addChatUserRole(string5, viewFindViewById4, (976 & 4) != 0 ? null : null, textView4, (976 & 16) != 0 ? null : null, (976 & 32) != 0 ? "" : null, (976 & 64) != 0 ? "" : string6, (976 & 128) != 0 ? "" : null, (976 & 256) != 0 ? false : false, (976 & 512) != 0 ? false : true, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : false, (976 & 2048) != 0 ? false : true, adapterPosition3);
            Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) virtualAgentVideoChatMessageViewHolder).itemView, "itemView");
            return;
        }
        if (baseChatMessageViewHolder instanceof DividerMarkerChatMessageViewHolder) {
            DividerMarkerChatMessageViewHolder dividerMarkerChatMessageViewHolder = (DividerMarkerChatMessageViewHolder) baseChatMessageViewHolder;
            DividerMarkerChatMessage dividerMarkerChatMessage = chatMessageA instanceof DividerMarkerChatMessage ? (DividerMarkerChatMessage) chatMessageA : null;
            if (dividerMarkerChatMessage == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(dividerMarkerChatMessage, "message");
            TextView textView5 = (TextView) ((RecyclerView.ViewHolder) dividerMarkerChatMessageViewHolder).itemView.findViewById(R.id.divider_text);
            if (textView5 != null) {
                textView5.setText(dividerMarkerChatMessage.getMessage());
                UjetViewStyler.INSTANCE.styleTertiaryText(dividerMarkerChatMessageViewHolder.e, textView5);
                UjetViewStyler.overrideTypeface(dividerMarkerChatMessageViewHolder.e, textView5);
            }
            AccessibilityUtil accessibilityUtil4 = AccessibilityUtil.INSTANCE;
            View view7 = ((RecyclerView.ViewHolder) dividerMarkerChatMessageViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view7, "itemView");
            accessibilityUtil4.updateAccessibilityAction(view7, true, null);
            Intrinsics.checkNotNullExpressionValue(((RecyclerView.ViewHolder) dividerMarkerChatMessageViewHolder).itemView, "itemView");
            return;
        }
        if (baseChatMessageViewHolder instanceof GreetingChatMessageViewHolder) {
            GreetingChatMessageViewHolder greetingChatMessageViewHolder = (GreetingChatMessageViewHolder) baseChatMessageViewHolder;
            GreetingChatMessage greetingChatMessage = chatMessageA instanceof GreetingChatMessage ? (GreetingChatMessage) chatMessageA : null;
            if (greetingChatMessage == null) {
                return;
            }
            greetingChatMessageViewHolder.a(greetingChatMessage, z, zContains, ((GreetingChatMessage) chatMessageA).getIsMarkDownSupported());
            return;
        }
        if (baseChatMessageViewHolder instanceof NotificationChatMessageViewHolder) {
            if (chatMessageA instanceof TransferStartedMessage) {
                pair = new Pair(((TransferStartedMessage) chatMessageA).getMessage(), Boolean.FALSE);
            } else {
                if (!(chatMessageA instanceof NotificationMessage)) {
                    return;
                }
                NotificationMessage notificationMessage = (NotificationMessage) chatMessageA;
                pair = new Pair(notificationMessage.getMessage(), Boolean.valueOf(notificationMessage.getIsMarkDownSupported()));
            }
            ((NotificationChatMessageViewHolder) baseChatMessageViewHolder).a((String) pair.component1(), ((Boolean) pair.component2()).booleanValue());
            return;
        }
        if (baseChatMessageViewHolder instanceof ChatEndedMessageViewHolder) {
            ChatEndedMessageViewHolder chatEndedMessageViewHolder = (ChatEndedMessageViewHolder) baseChatMessageViewHolder;
            ChatEndedMessage chatEndedMessage = chatMessageA instanceof ChatEndedMessage ? (ChatEndedMessage) chatMessageA : null;
            if (chatEndedMessage == null) {
                return;
            }
            chatEndedMessageViewHolder.a(chatEndedMessage);
            return;
        }
        if (baseChatMessageViewHolder instanceof ContentCardsChatMessageViewHolder) {
            ContentCardsChatMessageViewHolder contentCardsChatMessageViewHolder = (ContentCardsChatMessageViewHolder) baseChatMessageViewHolder;
            ContentCardChatMessage contentCardChatMessage = chatMessageA instanceof ContentCardChatMessage ? (ContentCardChatMessage) chatMessageA : null;
            if (contentCardChatMessage == null) {
                return;
            }
            contentCardsChatMessageViewHolder.a(contentCardChatMessage);
            return;
        }
        if (baseChatMessageViewHolder instanceof WebFormChatMessageViewHolder) {
            WebFormChatMessageViewHolder webFormChatMessageViewHolder = (WebFormChatMessageViewHolder) baseChatMessageViewHolder;
            WebFormChatMessage webFormChatMessage = chatMessageA instanceof WebFormChatMessage ? (WebFormChatMessage) chatMessageA : null;
            if (webFormChatMessage == null) {
                return;
            }
            webFormChatMessageViewHolder.a(webFormChatMessage);
            return;
        }
        if (baseChatMessageViewHolder instanceof HeaderFooterMessageViewHolder) {
            if (i == 0) {
                objFirst = CollectionsKt.first(this.h);
            } else {
                int size2 = i - this.h.size();
                ChatMessageDataSource chatMessageDataSource3 = this.f;
                objFirst = this.i.get(size2 - (chatMessageDataSource3 != null ? chatMessageDataSource3.getCount() : 0));
            }
            ((HeaderFooterMessageViewHolder) baseChatMessageViewHolder).a((View) objFirst);
        }
    }

    @Override // co.ujet.android.app.chat.data.ChatMessageChangeListener
    public final void a(int i) {
        d();
        notifyItemRangeInserted(0, i);
    }
}
