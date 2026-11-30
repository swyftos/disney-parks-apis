package apptentive.com.android.feedback.messagecenter.viewmodel;

import ab.e;
import ab.g;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import apptentive.com.android.core.i;
import apptentive.com.android.core.n;
import apptentive.com.android.core.p;
import apptentive.com.android.feedback.PrefetchManager;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.message.MessageManager;
import apptentive.com.android.feedback.messagecenter.utils.MessageCenterEvents;
import apptentive.com.android.feedback.messagecenter.view.GreetingData;
import apptentive.com.android.feedback.messagecenter.view.ListItemType;
import apptentive.com.android.feedback.messagecenter.view.MessageViewData;
import apptentive.com.android.feedback.messagecenter.view.ProfileViewData;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.model.MessageCenterModel;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.DateUtilsKt;
import apptentive.com.android.feedback.utils.FileUtil;
import fb.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0093\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0014¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0007¢\u0006\u0004\b%\u0010\u0013J#\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0007¢\u0006\u0004\b'\u0010\u0013J\r\u0010(\u001a\u00020\u001f¢\u0006\u0004\b(\u0010#J-\u0010+\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b+\u0010,J-\u00101\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\f2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u00010.¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u0018¢\u0006\u0004\b4\u00105J!\u00106\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0018¢\u0006\u0004\b8\u0010\u001cJ\r\u00109\u001a\u00020\u001f¢\u0006\u0004\b9\u0010#J\r\u0010:\u001a\u00020\u0018¢\u0006\u0004\b:\u0010\u001cJ\r\u0010;\u001a\u00020\u0018¢\u0006\u0004\b;\u0010\u001cJ\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0010¢\u0006\u0004\b=\u0010>J\u001b\u0010A\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020<0\u0010¢\u0006\u0004\bA\u0010BJ\u001d\u0010G\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u001b\u0010K\u001a\u00020\u001f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u0010¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020I¢\u0006\u0004\bN\u0010OJ\u001d\u0010Q\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010P\u001a\u00020I¢\u0006\u0004\bQ\u0010RR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010XR\u0017\u0010Y\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\u000eR\u0014\u0010\\\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0014\u0010]\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010ZR\u0016\u0010^\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010ZR\u0017\u0010_\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010\u000eR\u0017\u0010a\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010\u000eR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010c\u001a\u0004\bd\u0010>\"\u0004\be\u0010LR\"\u0010f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010\u001c\"\u0004\bi\u00105R\"\u0010j\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010g\u001a\u0004\bk\u0010\u001c\"\u0004\bl\u00105R\u0016\u0010m\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010gR\u0016\u0010n\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010gR \u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00100o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR \u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u00100r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR#\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u00100u8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00180o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010qR\u001d\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00180u8\u0006¢\u0006\f\n\u0004\b{\u0010w\u001a\u0004\b|\u0010yR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00180o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010qR\u001d\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00180u8\u0006¢\u0006\f\n\u0004\b~\u0010w\u001a\u0004\b\u007f\u0010yR\u001d\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010o8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010qR!\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010u8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010w\u001a\u0005\b\u0083\u0001\u0010yR\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140o8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010qR \u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140u8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010w\u001a\u0005\b\u0086\u0001\u0010yR*\u0010\u0088\u0001\u001a\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u001f0\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R3\u0010\u008b\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u008a\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u0012\u0005\b\u008f\u0001\u0010#\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R'\u0010\u0091\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u0001\u0012\u0004\u0012\u00020\u001f0\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0089\u0001R\u001e\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00100u8F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010y¨\u0006\u0094\u0001"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "Landroidx/lifecycle/r1;", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "messageCenterModel", "Lab/g;", "executors", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "context", "Lapptentive/com/android/feedback/message/MessageManager;", "messageManager", "<init>", "(Lapptentive/com/android/feedback/model/MessageCenterModel;Lab/g;Lapptentive/com/android/feedback/engagement/EngagementContext;Lapptentive/com/android/feedback/message/MessageManager;)V", "", "getEmailHint", "()Ljava/lang/String;", "getNameHint", "", "Lapptentive/com/android/feedback/model/Message;", "filterAndGroupMessages", "(Ljava/util/List;)Ljava/util/List;", "Landroid/graphics/Bitmap;", "getAvatar", "()Landroid/graphics/Bitmap;", "message", "", "validateMessage", "(Ljava/lang/String;)Z", "isProfileConfigured", "()Z", "hasAutomatedMessageInSending", "imageUrl", "", "loadAvatar", "(Ljava/lang/String;)V", "onCleared", "()V", "messages", "groupMessages", "newMessages", "mergeMessages", "exitMessageCenter", "name", "email", "sendMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", TextModalViewModel.CODE_POINT_EVENT, "", "", "data", "onMessageCenterEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "isActive", "onMessageViewStatusChanged", "(Z)V", "validateMessageWithProfile", "(Ljava/lang/String;Ljava/lang/String;)Z", "isProfileRequired", "handleUnreadMessages", "shouldHideProfileIcon", "isProfileViewVisible", "Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "buildMessageViewDataModel", "()Ljava/util/List;", "adapterItems", "", "getFirstUnreadMessagePosition", "(Ljava/util/List;)I", "Landroid/app/Activity;", "activity", "Landroid/net/Uri;", "uri", "addAttachment", "(Landroid/app/Activity;Landroid/net/Uri;)V", "Lapptentive/com/android/feedback/model/Message$Attachment;", "files", "addAttachments", "(Ljava/util/List;)V", "file", "removeAttachment", "(Lapptentive/com/android/feedback/model/Message$Attachment;)V", "attachment", "downloadFile", "(Lapptentive/com/android/feedback/model/Message;Lapptentive/com/android/feedback/model/Message$Attachment;)V", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "getMessageCenterModel", "()Lapptentive/com/android/feedback/model/MessageCenterModel;", "Lab/g;", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "Lapptentive/com/android/feedback/message/MessageManager;", NotificationUtils.TITLE_DEFAULT, "Ljava/lang/String;", "getTitle", "greeting", "greetingBody", "avatarUrl", "composerHint", "getComposerHint", "messageSLA", "getMessageSLA", "Ljava/util/List;", "getMessages", "setMessages", "hasAutomatedMessage", "Z", "getHasAutomatedMessage", "setHasAutomatedMessage", "shouldCollectProfileData", "getShouldCollectProfileData", "setShouldCollectProfileData", "isAvatarLoading", "isSendingMessage", "Lapptentive/com/android/core/n;", "newMessagesEvent", "Lapptentive/com/android/core/n;", "Landroidx/lifecycle/r0;", "draftAttachmentsSubject", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "draftAttachmentsStream", "Landroidx/lifecycle/m0;", "getDraftAttachmentsStream", "()Landroidx/lifecycle/m0;", "exitEvent", "exitStream", "getExitStream", "clearMessageEvent", "clearMessageStream", "getClearMessageStream", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel$ValidationDataModel;", "errorMessagesEvent", "errorMessagesStream", "getErrorMessagesStream", "avatarBitmapEvent", "avatarBitmapStream", "getAvatarBitmapStream", "Lkotlin/Function1;", "messageObserver", "Lkotlin/jvm/functions/Function1;", "Lapptentive/com/android/core/i;", "automatedMessageSubject", "Lapptentive/com/android/core/i;", "getAutomatedMessageSubject", "()Lapptentive/com/android/core/i;", "getAutomatedMessageSubject$annotations", "Lapptentive/com/android/feedback/model/Person;", "profileObserver", "getNewMessages", "ValidationDataModel", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterViewModel extends r1 {

    @NotNull
    private final i<List<Message>> automatedMessageSubject;

    @NotNull
    private final n<Bitmap> avatarBitmapEvent;

    @NotNull
    private final m0<Bitmap> avatarBitmapStream;

    @Nullable
    private final String avatarUrl;

    @NotNull
    private final n<Boolean> clearMessageEvent;

    @NotNull
    private final m0<Boolean> clearMessageStream;

    @NotNull
    private final String composerHint;

    @NotNull
    private final EngagementContext context;

    @NotNull
    private final m0<List<Message.Attachment>> draftAttachmentsStream;

    @NotNull
    private final r0<List<Message.Attachment>> draftAttachmentsSubject;

    @NotNull
    private final n<ValidationDataModel> errorMessagesEvent;

    @NotNull
    private final m0<ValidationDataModel> errorMessagesStream;

    @NotNull
    private final g executors;

    @NotNull
    private final n<Boolean> exitEvent;

    @NotNull
    private final m0<Boolean> exitStream;

    @NotNull
    private final String greeting;

    @NotNull
    private final String greetingBody;
    private boolean hasAutomatedMessage;
    private boolean isAvatarLoading;
    private boolean isSendingMessage;

    @NotNull
    private final MessageCenterModel messageCenterModel;

    @NotNull
    private final MessageManager messageManager;

    @NotNull
    private final Function1<List<Message>, Unit> messageObserver;

    @NotNull
    private final String messageSLA;

    @NotNull
    private List<Message> messages;

    @NotNull
    private final n<List<MessageViewData>> newMessagesEvent;

    @NotNull
    private final Function1<Person, Unit> profileObserver;
    private boolean shouldCollectProfileData;

    @NotNull
    private final String title;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel$ValidationDataModel;", "", "nameError", "", "emailError", "messageError", "(ZZZ)V", "getEmailError", "()Z", "getMessageError", "getNameError", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class ValidationDataModel {
        private final boolean emailError;
        private final boolean messageError;
        private final boolean nameError;

        public ValidationDataModel() {
            this(false, false, false, 7, null);
        }

        public static /* synthetic */ ValidationDataModel copy$default(ValidationDataModel validationDataModel, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = validationDataModel.nameError;
            }
            if ((i & 2) != 0) {
                z2 = validationDataModel.emailError;
            }
            if ((i & 4) != 0) {
                z3 = validationDataModel.messageError;
            }
            return validationDataModel.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getNameError() {
            return this.nameError;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getEmailError() {
            return this.emailError;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getMessageError() {
            return this.messageError;
        }

        @NotNull
        public final ValidationDataModel copy(boolean nameError, boolean emailError, boolean messageError) {
            return new ValidationDataModel(nameError, emailError, messageError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationDataModel)) {
                return false;
            }
            ValidationDataModel validationDataModel = (ValidationDataModel) other;
            return this.nameError == validationDataModel.nameError && this.emailError == validationDataModel.emailError && this.messageError == validationDataModel.messageError;
        }

        public final boolean getEmailError() {
            return this.emailError;
        }

        public final boolean getMessageError() {
            return this.messageError;
        }

        public final boolean getNameError() {
            return this.nameError;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3 */
        public int hashCode() {
            boolean z = this.nameError;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.emailError;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i2 = (i + r2) * 31;
            boolean z3 = this.messageError;
            return i2 + (z3 ? 1 : z3);
        }

        @NotNull
        public String toString() {
            return "ValidationDataModel(nameError=" + this.nameError + ", emailError=" + this.emailError + ", messageError=" + this.messageError + ')';
        }

        public ValidationDataModel(boolean z, boolean z2, boolean z3) {
            this.nameError = z;
            this.emailError = z2;
            this.messageError = z3;
        }

        public /* synthetic */ ValidationDataModel(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
        }
    }

    public MessageCenterViewModel(@NotNull MessageCenterModel messageCenterModel, @NotNull g gVar, @NotNull EngagementContext engagementContext, @NotNull MessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageCenterModel, "messageCenterModel");
        Intrinsics.checkNotNullParameter(gVar, "executors");
        Intrinsics.checkNotNullParameter(engagementContext, "context");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.messageCenterModel = messageCenterModel;
        this.executors = gVar;
        this.context = engagementContext;
        this.messageManager = messageManager;
        String title = messageCenterModel.getTitle();
        this.title = title == null ? "" : title;
        MessageCenterInteraction.Greeting greeting = messageCenterModel.getGreeting();
        String title2 = greeting != null ? greeting.getTitle() : null;
        this.greeting = title2 == null ? "" : title2;
        MessageCenterInteraction.Greeting greeting2 = messageCenterModel.getGreeting();
        String body = greeting2 != null ? greeting2.getBody() : null;
        this.greetingBody = body == null ? "" : body;
        MessageCenterInteraction.Greeting greeting3 = messageCenterModel.getGreeting();
        this.avatarUrl = greeting3 != null ? greeting3.getImage() : null;
        MessageCenterInteraction.Composer composer = messageCenterModel.getComposer();
        String hintText = composer != null ? composer.getHintText() : null;
        this.composerHint = hintText == null ? "" : hintText;
        MessageCenterInteraction.Status status = messageCenterModel.getStatus();
        String body2 = status != null ? status.getBody() : null;
        String str = body2 != null ? body2 : "";
        this.messageSLA = str;
        this.messages = filterAndGroupMessages(messageManager.getAllMessages());
        MessageCenterInteraction.AutomatedMessage automatedMessage = messageCenterModel.getAutomatedMessage();
        String body3 = automatedMessage != null ? automatedMessage.getBody() : null;
        this.hasAutomatedMessage = !(body3 == null || body3.length() == 0);
        this.shouldCollectProfileData = isProfileViewVisible();
        this.newMessagesEvent = new n<>();
        r0<List<Message.Attachment>> r0Var = new r0<>();
        this.draftAttachmentsSubject = r0Var;
        this.draftAttachmentsStream = r0Var;
        n<Boolean> nVar = new n<>();
        this.exitEvent = nVar;
        this.exitStream = nVar;
        n<Boolean> nVar2 = new n<>();
        this.clearMessageEvent = nVar2;
        this.clearMessageStream = nVar2;
        n<ValidationDataModel> nVar3 = new n<>();
        this.errorMessagesEvent = nVar3;
        this.errorMessagesStream = nVar3;
        n<Bitmap> nVar4 = new n<>();
        this.avatarBitmapEvent = nVar4;
        this.avatarBitmapStream = nVar4;
        Function1 function1 = new Function1<List<? extends Message>, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$messageObserver$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<Message>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull List<Message> list) {
                Intrinsics.checkNotNullParameter(list, "newMessageList");
                MessageCenterViewModel messageCenterViewModel = this.this$0;
                messageCenterViewModel.setMessages(messageCenterViewModel.mergeMessages(list));
                e eVarA = this.this$0.executors.a();
                final MessageCenterViewModel messageCenterViewModel2 = this.this$0;
                eVarA.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$messageObserver$1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m129invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m129invoke() {
                        if (messageCenterViewModel2.getMessages().isEmpty()) {
                            return;
                        }
                        messageCenterViewModel2.newMessagesEvent.setValue(messageCenterViewModel2.buildMessageViewDataModel());
                    }
                });
            }
        };
        this.messageObserver = function1;
        i<List<Message>> iVar = new i<>(CollectionsKt.emptyList());
        this.automatedMessageSubject = iVar;
        Function1<Person, Unit> function2 = new Function1<Person, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$profileObserver$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Person) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Person person) {
                String email;
                if (person == null || (email = person.getEmail()) == null || email.length() <= 0) {
                    return;
                }
                this.this$0.setShouldCollectProfileData(false);
            }
        };
        this.profileObserver = function2;
        messageManager.getMessages().observe(function1);
        iVar.observe(function1);
        messageManager.getProfile().observe(function2);
        nVar3.postValue(new ValidationDataModel(false, false, false, 7, null));
        if (this.hasAutomatedMessage) {
            MessageCenterInteraction.AutomatedMessage automatedMessage2 = messageCenterModel.getAutomatedMessage();
            iVar.setValue(CollectionsKt.listOf(new Message(null, null, Message.MESSAGE_TYPE_TEXT, null, automatedMessage2 != null ? automatedMessage2.getBody() : null, null, Message.Status.Sending, false, null, Boolean.TRUE, null, 0.0d, null, null, 15651, null)));
        }
        getAvatar();
        if (str.length() > 0) {
            onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_STATUS(), null);
        }
    }

    private final List<Message> filterAndGroupMessages(List<Message> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((Message) obj).getHidden(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return groupMessages(arrayList);
    }

    public static /* synthetic */ void getAutomatedMessageSubject$annotations() {
    }

    private final Bitmap getAvatar() {
        String str;
        if (!this.isAvatarLoading && (str = this.avatarUrl) != null && str.length() != 0 && this.avatarBitmapStream.getValue() == null) {
            d.b(fb.g.a.p(), "Fetch message center avatar image");
            loadAvatar(this.avatarUrl);
        }
        return (Bitmap) this.avatarBitmapStream.getValue();
    }

    private final String getEmailHint() {
        MessageCenterInteraction.Profile.Initial initial;
        MessageCenterInteraction.Profile profile = this.messageCenterModel.getProfile();
        String emailHint = (profile == null || (initial = profile.getInitial()) == null) ? null : initial.getEmailHint();
        return emailHint == null ? "" : emailHint;
    }

    private final String getNameHint() {
        MessageCenterInteraction.Profile.Initial initial;
        MessageCenterInteraction.Profile profile = this.messageCenterModel.getProfile();
        String nameHint = (profile == null || (initial = profile.getInitial()) == null) ? null : initial.getNameHint();
        return nameHint == null ? "" : nameHint;
    }

    private final boolean hasAutomatedMessageInSending() {
        return this.messages.size() == 1 && Intrinsics.areEqual(this.messages.get(0).getAutomated(), Boolean.TRUE) && this.messages.get(0).getMessageStatus() == Message.Status.Sending;
    }

    private final boolean isProfileConfigured() {
        MessageCenterInteraction.Profile profile = this.messageCenterModel.getProfile();
        if (profile != null ? Intrinsics.areEqual(profile.getRequest(), Boolean.TRUE) : false) {
            return true;
        }
        MessageCenterInteraction.Profile profile2 = this.messageCenterModel.getProfile();
        return profile2 != null ? Intrinsics.areEqual(profile2.getRequire(), Boolean.TRUE) : false;
    }

    private final void loadAvatar(final String imageUrl) {
        this.isAvatarLoading = true;
        this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.loadAvatar.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m128invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m128invoke() {
                Bitmap image = PrefetchManager.INSTANCE.getImage(imageUrl);
                if (image != null) {
                    this.avatarBitmapEvent.postValue(image);
                }
                this.isAvatarLoading = false;
            }
        });
    }

    public static /* synthetic */ void sendMessage$default(MessageCenterViewModel messageCenterViewModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        messageCenterViewModel.sendMessage(str, str2, str3);
    }

    private final boolean validateMessage(String message) {
        Collection collection;
        if (StringsKt.isBlank(message) && ((collection = (Collection) this.draftAttachmentsStream.getValue()) == null || collection.isEmpty())) {
            this.errorMessagesEvent.setValue(new ValidationDataModel(false, false, true, 3, null));
            return false;
        }
        this.errorMessagesEvent.setValue(new ValidationDataModel(false, false, false, 3, null));
        return true;
    }

    public final void addAttachment(@NotNull final Activity activity, @NotNull final Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        final Message.Attachment attachment = new Message.Attachment(null, null, 0L, null, null, null, 0.0d, null, true, 255, null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List listEmptyList = (List) this.draftAttachmentsStream.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt.plus(listEmptyList, attachment);
        objectRef.element = listPlus;
        this.draftAttachmentsSubject.setValue(listPlus);
        this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.addAttachment.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                m125invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m125invoke() throws Throwable {
                FileUtil fileUtil = FileUtil.INSTANCE;
                Activity activity2 = activity;
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                Message.Attachment attachmentCreateLocalStoredAttachment = fileUtil.createLocalStoredAttachment(activity2, string, fb.n.a());
                if (attachmentCreateLocalStoredAttachment != null) {
                    final Ref.ObjectRef<List<Message.Attachment>> objectRef2 = objectRef;
                    final MessageCenterViewModel messageCenterViewModel = this;
                    Message.Attachment attachment2 = attachment;
                    List listEmptyList2 = (List) messageCenterViewModel.getDraftAttachmentsStream().getValue();
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objectRef2.element = CollectionsKt.plus(CollectionsKt.minus(listEmptyList2, attachment2), attachmentCreateLocalStoredAttachment);
                    messageCenterViewModel.executors.a().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$addAttachment$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m126invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m126invoke() {
                            messageCenterViewModel.draftAttachmentsSubject.setValue(objectRef2.element);
                        }
                    });
                }
            }
        });
        onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_ATTACH(), null);
    }

    public final void addAttachments(@NotNull List<Message.Attachment> files) {
        Intrinsics.checkNotNullParameter(files, "files");
        List listEmptyList = (List) this.draftAttachmentsStream.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.draftAttachmentsSubject.setValue(CollectionsKt.plus(listEmptyList, files));
    }

    @NotNull
    public final List<MessageViewData> buildMessageViewDataModel() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, new MessageViewData(ListItemType.HEADER, new GreetingData(this.greeting, this.greetingBody, getAvatar()), null, null));
        Iterator<T> it = this.messages.iterator();
        while (it.hasNext()) {
            arrayList.add(new MessageViewData(ListItemType.MESSAGE, null, null, (Message) it.next()));
        }
        arrayList.add(new MessageViewData(ListItemType.FOOTER, null, new ProfileViewData(getEmailHint(), getNameHint(), this.shouldCollectProfileData), null));
        return arrayList;
    }

    public final void downloadFile(@NotNull final Message message, @NotNull final Message.Attachment attachment) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        if (attachment.getUrl() != null) {
            this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$downloadFile$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m127invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m127invoke() {
                    this.this$0.messageManager.downloadAttachment(this.this$0.context.getAppActivity(), message, attachment);
                }
            });
        }
    }

    public final void exitMessageCenter() {
        onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_CLOSE(), MapsKt.mapOf(TuplesKt.to("cause", "menu_item")));
        this.exitEvent.postValue(Boolean.TRUE);
    }

    @NotNull
    public final i<List<Message>> getAutomatedMessageSubject() {
        return this.automatedMessageSubject;
    }

    @NotNull
    public final m0<Bitmap> getAvatarBitmapStream() {
        return this.avatarBitmapStream;
    }

    @NotNull
    public final m0<Boolean> getClearMessageStream() {
        return this.clearMessageStream;
    }

    @NotNull
    public final String getComposerHint() {
        return this.composerHint;
    }

    @NotNull
    public final m0<List<Message.Attachment>> getDraftAttachmentsStream() {
        return this.draftAttachmentsStream;
    }

    @NotNull
    public final m0<ValidationDataModel> getErrorMessagesStream() {
        return this.errorMessagesStream;
    }

    @NotNull
    public final m0<Boolean> getExitStream() {
        return this.exitStream;
    }

    public final int getFirstUnreadMessagePosition(@NotNull List<MessageViewData> adapterItems) {
        Intrinsics.checkNotNullParameter(adapterItems, "adapterItems");
        int i = 0;
        for (MessageViewData messageViewData : adapterItems) {
            if (messageViewData.getMessage() != null && !Intrinsics.areEqual(messageViewData.getMessage().getRead(), Boolean.TRUE) && !messageViewData.getMessage().getInbound()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean getHasAutomatedMessage() {
        return this.hasAutomatedMessage;
    }

    @NotNull
    public final MessageCenterModel getMessageCenterModel() {
        return this.messageCenterModel;
    }

    @NotNull
    public final String getMessageSLA() {
        return this.messageSLA;
    }

    @NotNull
    public final List<Message> getMessages() {
        return this.messages;
    }

    @NotNull
    public final m0<List<MessageViewData>> getNewMessages() {
        return this.newMessagesEvent;
    }

    public final boolean getShouldCollectProfileData() {
        return this.shouldCollectProfileData;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<Message> groupMessages(@NotNull List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        List<Message> list = messages;
        String str = null;
        for (Message message : list) {
            String strConvertToGroupDate = DateUtilsKt.convertToGroupDate(message.getCreatedAt());
            if (!Intrinsics.areEqual(str, strConvertToGroupDate)) {
                message.setGroupTimestamp(strConvertToGroupDate);
                str = strConvertToGroupDate;
            }
        }
        return list;
    }

    public final void handleUnreadMessages() {
        List<Message> list = this.messages;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(((Message) it.next()).getRead(), Boolean.TRUE)) {
                List<Message> list2 = this.messages;
                ArrayList<Message> arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (!Intrinsics.areEqual(((Message) obj).getRead(), Boolean.TRUE)) {
                        arrayList.add(obj);
                    }
                }
                for (Message message : arrayList) {
                    if (!message.getInbound()) {
                        onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_READ(), MapsKt.mapOf(new Pair[]{TuplesKt.to("message_id", message.getId()), TuplesKt.to("message_type", message.getType())}));
                    }
                    message.setRead(Boolean.TRUE);
                }
                this.messageManager.updateMessages(this.messages);
                return;
            }
        }
    }

    public final boolean isProfileRequired() {
        MessageCenterInteraction.Profile profile = this.messageCenterModel.getProfile();
        if (profile != null) {
            return Intrinsics.areEqual(profile.getRequire(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isProfileViewVisible() {
        if (isProfileConfigured()) {
            return this.messages.isEmpty() || hasAutomatedMessageInSending();
        }
        return false;
    }

    @NotNull
    public final List<Message> mergeMessages(@NotNull List<Message> newMessages) {
        Object next;
        Intrinsics.checkNotNullParameter(newMessages, "newMessages");
        ArrayList arrayList = new ArrayList();
        List<Message> list = this.messages;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Message message : list) {
            Iterator<T> it = newMessages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Message) next).getNonce(), message.getNonce()));
            Message message2 = (Message) next;
            if (message2 != null) {
                message = message2;
            }
            arrayList2.add(message);
        }
        arrayList.addAll(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : newMessages) {
            if (!arrayList.contains((Message) obj)) {
                arrayList3.add(obj);
            }
        }
        arrayList.addAll(arrayList3);
        return filterAndGroupMessages(arrayList);
    }

    protected void onCleared() {
        this.messageManager.getMessages().removeObserver(this.messageObserver);
        this.messageManager.getProfile().removeObserver(this.profileObserver);
        this.automatedMessageSubject.removeObserver(this.messageObserver);
        super.onCleared();
    }

    public final void onMessageCenterEvent(@NotNull final String event, @Nullable final Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.onMessageCenterEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m130invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m130invoke() {
                EngagementContext.engage$default(MessageCenterViewModel.this.context, Event.INSTANCE.internal(event, InteractionType.INSTANCE.getMessageCenter()), MessageCenterViewModel.this.getMessageCenterModel().getInteractionId(), data, null, null, null, 56, null);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void onMessageViewStatusChanged(boolean isActive) throws p {
        this.messageManager.onMessageCenterLaunchStatusChanged(isActive);
    }

    public final void removeAttachment(@NotNull final Message.Attachment file) {
        Intrinsics.checkNotNullParameter(file, "file");
        List listEmptyList = (List) this.draftAttachmentsStream.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.draftAttachmentsSubject.setValue(CollectionsKt.minus(listEmptyList, file));
        this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.removeAttachment.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m131invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m131invoke() {
                FileUtil.INSTANCE.deleteFile(file.getLocalFilePath());
            }
        });
        onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_ATTACHMENT_DELETE(), null);
    }

    public final void sendMessage(@NotNull final String message, @Nullable final String name, @Nullable final String email) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.isSendingMessage || (!(this.shouldCollectProfileData && validateMessageWithProfile(message, email)) && (this.shouldCollectProfileData || !validateMessage(message)))) {
            d.b(fb.g.a.p(), "Cannot send blank message or message sending");
        } else {
            this.isSendingMessage = true;
            this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.sendMessage.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                public /* bridge */ /* synthetic */ Object invoke() throws p {
                    m132invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m132invoke() throws p {
                    List listEmptyList;
                    Message messagePrevious;
                    MessageCenterViewModel.this.setShouldCollectProfileData(false);
                    if (MessageCenterViewModel.this.getHasAutomatedMessage()) {
                        List<Message> messages = MessageCenterViewModel.this.getMessages();
                        ListIterator<Message> listIterator = messages.listIterator(messages.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                messagePrevious = null;
                                break;
                            }
                            messagePrevious = listIterator.previous();
                        } while (!Intrinsics.areEqual(messagePrevious.getAutomated(), Boolean.TRUE));
                        Message message2 = messagePrevious;
                        if (message2 != null) {
                            MessageCenterViewModel messageCenterViewModel = MessageCenterViewModel.this;
                            messageCenterViewModel.messageManager.sendMessage(message2);
                            messageCenterViewModel.setHasAutomatedMessage(false);
                        }
                    }
                    List list = (List) MessageCenterViewModel.this.getDraftAttachmentsStream().getValue();
                    if (list != null) {
                        listEmptyList = new ArrayList();
                        for (Object obj : list) {
                            if (((Message.Attachment) obj).hasLocalFile()) {
                                listEmptyList.add(obj);
                            }
                        }
                    } else {
                        listEmptyList = null;
                    }
                    MessageManager messageManager = MessageCenterViewModel.this.messageManager;
                    String str = message;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    MessageManager.sendMessage$default(messageManager, str, listEmptyList, null, 4, null);
                    MessageCenterViewModel.this.draftAttachmentsSubject.postValue(CollectionsKt.emptyList());
                    MessageCenterViewModel.this.clearMessageEvent.postValue(Boolean.TRUE);
                    MessageCenterViewModel.this.messageManager.updateProfile(name, email);
                    MessageCenterViewModel.this.isSendingMessage = false;
                    MessageCenterViewModel.this.onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_SEND(), null);
                }
            });
        }
    }

    public final void setHasAutomatedMessage(boolean z) {
        this.hasAutomatedMessage = z;
    }

    public final void setMessages(@NotNull List<Message> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.messages = list;
    }

    public final void setShouldCollectProfileData(boolean z) {
        this.shouldCollectProfileData = z;
    }

    public final boolean shouldHideProfileIcon() {
        return this.messages.isEmpty() || hasAutomatedMessageInSending() || !isProfileConfigured();
    }

    public final boolean validateMessageWithProfile(@NotNull String message, @Nullable String email) {
        Collection collection;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!StringsKt.isBlank(message) || ((collection = (Collection) this.draftAttachmentsStream.getValue()) != null && !collection.isEmpty())) {
            boolean zValidateProfile = MessageCenterViewModelKt.validateProfile(email, this.messageCenterModel);
            this.errorMessagesEvent.setValue(new ValidationDataModel(false, !zValidateProfile, false, 1, null));
            return zValidateProfile;
        }
        ValidationDataModel validationDataModel = new ValidationDataModel(false, false, true, 3, null);
        this.errorMessagesEvent.setValue(validationDataModel);
        this.errorMessagesEvent.setValue(ValidationDataModel.copy$default(validationDataModel, false, !MessageCenterViewModelKt.validateProfile(email, this.messageCenterModel), false, 5, null));
        return false;
    }
}
