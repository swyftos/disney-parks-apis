package apptentive.com.android.feedback.messagecenter.viewmodel;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.concurrent.Executors;
import apptentive.com.android.core.BehaviorSubject;
import apptentive.com.android.core.LiveEvent;
import apptentive.com.android.core.MissingProviderException;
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
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.DateUtilsKt;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.UUIDUtils;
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

/* JADX INFO: compiled from: MessageCenterViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001{B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010O\u001a\u00020<2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020SJ\u0014\u0010T\u001a\u00020<2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020$0\rJ\f\u0010V\u001a\b\u0012\u0004\u0012\u00020E0\rJ\u0016\u0010W\u001a\u00020<2\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020$J\u0006\u0010Z\u001a\u00020<J\n\u0010[\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\\\u001a\u00020\u001bH\u0002J\u0014\u0010]\u001a\u00020^2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020E0\rJ\b\u0010`\u001a\u00020\u001bH\u0002J\u001c\u0010a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\u0006\u0010b\u001a\u00020<J\b\u0010c\u001a\u00020\u001dH\u0002J\b\u0010d\u001a\u00020\u001dH\u0002J\u0006\u0010e\u001a\u00020\u001dJ\u0006\u0010f\u001a\u00020\u001dJ\u0010\u0010g\u001a\u00020<2\u0006\u0010h\u001a\u00020\u001bH\u0002J\u001c\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\b\u0010j\u001a\u00020<H\u0014J&\u0010k\u001a\u00020<2\u0006\u0010l\u001a\u00020\u001b2\u0016\u0010m\u001a\u0012\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010o\u0018\u00010nJ\u000e\u0010p\u001a\u00020<2\u0006\u0010q\u001a\u00020\u001dJ\u000e\u0010r\u001a\u00020<2\u0006\u0010s\u001a\u00020$J&\u0010t\u001a\u00020<2\u0006\u0010X\u001a\u00020\u001b2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010v\u001a\u0004\u0018\u00010\u001bJ\u0006\u0010w\u001a\u00020\u001dJ\u0010\u0010x\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020\u001bH\u0002J\u001a\u0010y\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020\u001b2\b\u0010v\u001a\u0004\u0018\u00010\u001bH\u0007J\u0018\u0010z\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002R(\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010 \u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\r0\u0017¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u001a\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\r0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0017¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019R\u000e\u0010/\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00101\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u000e\u00106\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010:\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020<0;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010=\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\"R \u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001d\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\r0\u00178F¢\u0006\u0006\u001a\u0004\bF\u0010\u0019R\u001a\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\r0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010H\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010I\u0012\u0004\u0012\u00020<0;X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010J\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u00103\"\u0004\bL\u00105R\u0011\u0010M\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\"¨\u0006|"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "Landroidx/lifecycle/ViewModel;", "messageCenterModel", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "executors", "Lapptentive/com/android/concurrent/Executors;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "messageManager", "Lapptentive/com/android/feedback/message/MessageManager;", "(Lapptentive/com/android/feedback/model/MessageCenterModel;Lapptentive/com/android/concurrent/Executors;Lapptentive/com/android/feedback/engagement/EngagementContext;Lapptentive/com/android/feedback/message/MessageManager;)V", "automatedMessageSubject", "Lapptentive/com/android/core/BehaviorSubject;", "", "Lapptentive/com/android/feedback/model/Message;", "getAutomatedMessageSubject$annotations", "()V", "getAutomatedMessageSubject", "()Lapptentive/com/android/core/BehaviorSubject;", "avatarBitmapEvent", "Lapptentive/com/android/core/LiveEvent;", "Landroid/graphics/Bitmap;", "avatarBitmapStream", "Landroidx/lifecycle/LiveData;", "getAvatarBitmapStream", "()Landroidx/lifecycle/LiveData;", "avatarUrl", "", "clearMessageEvent", "", "clearMessageStream", "getClearMessageStream", "composerHint", "getComposerHint", "()Ljava/lang/String;", "draftAttachmentsStream", "Lapptentive/com/android/feedback/model/Message$Attachment;", "getDraftAttachmentsStream", "draftAttachmentsSubject", "Landroidx/lifecycle/MutableLiveData;", "errorMessagesEvent", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel$ValidationDataModel;", "errorMessagesStream", "getErrorMessagesStream", "exitEvent", "exitStream", "getExitStream", "greeting", "greetingBody", "hasAutomatedMessage", "getHasAutomatedMessage", "()Z", "setHasAutomatedMessage", "(Z)V", "isAvatarLoading", "isSendingMessage", "getMessageCenterModel", "()Lapptentive/com/android/feedback/model/MessageCenterModel;", "messageObserver", "Lkotlin/Function1;", "", "messageSLA", "getMessageSLA", "messages", "getMessages", "()Ljava/util/List;", "setMessages", "(Ljava/util/List;)V", "newMessages", "Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "getNewMessages", "newMessagesEvent", "profileObserver", "Lapptentive/com/android/feedback/model/Person;", "shouldCollectProfileData", "getShouldCollectProfileData", "setShouldCollectProfileData", "title", "getTitle", "addAttachment", "activity", "Landroid/app/Activity;", "uri", "Landroid/net/Uri;", "addAttachments", "files", "buildMessageViewDataModel", "downloadFile", "message", "attachment", "exitMessageCenter", "getAvatar", "getEmailHint", "getFirstUnreadMessagePosition", "", "adapterItems", "getNameHint", "groupMessages", "handleUnreadMessages", "hasAutomatedMessageInSending", "isProfileConfigured", "isProfileRequired", "isProfileViewVisible", "loadAvatar", "imageUrl", "mergeMessages", "onCleared", "onMessageCenterEvent", TextModalViewModel.CODE_POINT_EVENT, "data", "", "", "onMessageViewStatusChanged", "isActive", "removeAttachment", "file", "sendMessage", "name", "email", "shouldHideProfileIcon", "validateMessage", "validateMessageWithProfile", "filterAndGroupMessages", "ValidationDataModel", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterViewModel extends ViewModel {
    private final BehaviorSubject<List<Message>> automatedMessageSubject;
    private final LiveEvent<Bitmap> avatarBitmapEvent;
    private final LiveData<Bitmap> avatarBitmapStream;
    private final String avatarUrl;
    private final LiveEvent<Boolean> clearMessageEvent;
    private final LiveData<Boolean> clearMessageStream;
    private final String composerHint;
    private final EngagementContext context;
    private final LiveData<List<Message.Attachment>> draftAttachmentsStream;
    private final MutableLiveData<List<Message.Attachment>> draftAttachmentsSubject;
    private final LiveEvent<ValidationDataModel> errorMessagesEvent;
    private final LiveData<ValidationDataModel> errorMessagesStream;
    private final Executors executors;
    private final LiveEvent<Boolean> exitEvent;
    private final LiveData<Boolean> exitStream;
    private final String greeting;
    private final String greetingBody;
    private boolean hasAutomatedMessage;
    private boolean isAvatarLoading;
    private boolean isSendingMessage;
    private final MessageCenterModel messageCenterModel;
    private final MessageManager messageManager;
    private final Function1<List<Message>, Unit> messageObserver;
    private final String messageSLA;
    private List<Message> messages;
    private final LiveEvent<List<MessageViewData>> newMessagesEvent;
    private final Function1<Person, Unit> profileObserver;
    private boolean shouldCollectProfileData;
    private final String title;

    public static /* synthetic */ void getAutomatedMessageSubject$annotations() {
    }

    public final MessageCenterModel getMessageCenterModel() {
        return this.messageCenterModel;
    }

    public MessageCenterViewModel(MessageCenterModel messageCenterModel, Executors executors, EngagementContext engagementContext, MessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageCenterModel, "messageCenterModel");
        Intrinsics.checkNotNullParameter(executors, "executors");
        Intrinsics.checkNotNullParameter(engagementContext, "context");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.messageCenterModel = messageCenterModel;
        this.executors = executors;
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
        this.newMessagesEvent = new LiveEvent<>();
        MutableLiveData<List<Message.Attachment>> mutableLiveData = new MutableLiveData<>();
        this.draftAttachmentsSubject = mutableLiveData;
        this.draftAttachmentsStream = mutableLiveData;
        LiveEvent<Boolean> liveEvent = new LiveEvent<>();
        this.exitEvent = liveEvent;
        this.exitStream = liveEvent;
        LiveEvent<Boolean> liveEvent2 = new LiveEvent<>();
        this.clearMessageEvent = liveEvent2;
        this.clearMessageStream = liveEvent2;
        LiveEvent<ValidationDataModel> liveEvent3 = new LiveEvent<>();
        this.errorMessagesEvent = liveEvent3;
        this.errorMessagesStream = liveEvent3;
        LiveEvent<Bitmap> liveEvent4 = new LiveEvent<>();
        this.avatarBitmapEvent = liveEvent4;
        this.avatarBitmapStream = liveEvent4;
        Function1 function1 = new Function1<List<? extends Message>, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$messageObserver$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<Message>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<Message> list) {
                Intrinsics.checkNotNullParameter(list, "newMessageList");
                MessageCenterViewModel messageCenterViewModel = this.this$0;
                messageCenterViewModel.setMessages(messageCenterViewModel.mergeMessages(list));
                Executor main = this.this$0.executors.getMain();
                final MessageCenterViewModel messageCenterViewModel2 = this.this$0;
                main.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$messageObserver$1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m132invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m132invoke() {
                        if (messageCenterViewModel2.getMessages().isEmpty()) {
                            return;
                        }
                        messageCenterViewModel2.newMessagesEvent.setValue(messageCenterViewModel2.buildMessageViewDataModel());
                    }
                });
            }
        };
        this.messageObserver = function1;
        BehaviorSubject<List<Message>> behaviorSubject = new BehaviorSubject<>(CollectionsKt.emptyList());
        this.automatedMessageSubject = behaviorSubject;
        Function1<Person, Unit> function2 = new Function1<Person, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$profileObserver$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Person) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Person person) {
                String email;
                if (person == null || (email = person.getEmail()) == null || email.length() <= 0) {
                    return;
                }
                this.this$0.setShouldCollectProfileData(false);
            }
        };
        this.profileObserver = function2;
        messageManager.getMessages().observe(function1);
        behaviorSubject.observe(function1);
        messageManager.getProfile().observe(function2);
        liveEvent3.postValue(new ValidationDataModel(false, false, false, 7, null));
        if (this.hasAutomatedMessage) {
            MessageCenterInteraction.AutomatedMessage automatedMessage2 = messageCenterModel.getAutomatedMessage();
            behaviorSubject.setValue(CollectionsKt.listOf(new Message(null, null, Message.MESSAGE_TYPE_TEXT, null, automatedMessage2 != null ? automatedMessage2.getBody() : null, null, Message.Status.Sending, false, null, Boolean.TRUE, null, 0.0d, null, null, 15651, null)));
        }
        getAvatar();
        if (str.length() > 0) {
            onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_STATUS(), null);
        }
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getComposerHint() {
        return this.composerHint;
    }

    public final String getMessageSLA() {
        return this.messageSLA;
    }

    public final List<Message> getMessages() {
        return this.messages;
    }

    public final void setMessages(List<Message> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.messages = list;
    }

    public final boolean getHasAutomatedMessage() {
        return this.hasAutomatedMessage;
    }

    public final void setHasAutomatedMessage(boolean z) {
        this.hasAutomatedMessage = z;
    }

    public final boolean getShouldCollectProfileData() {
        return this.shouldCollectProfileData;
    }

    public final void setShouldCollectProfileData(boolean z) {
        this.shouldCollectProfileData = z;
    }

    public final LiveData<List<MessageViewData>> getNewMessages() {
        return this.newMessagesEvent;
    }

    public final LiveData<List<Message.Attachment>> getDraftAttachmentsStream() {
        return this.draftAttachmentsStream;
    }

    public final LiveData<Boolean> getExitStream() {
        return this.exitStream;
    }

    public final LiveData<Boolean> getClearMessageStream() {
        return this.clearMessageStream;
    }

    public final LiveData<ValidationDataModel> getErrorMessagesStream() {
        return this.errorMessagesStream;
    }

    public final LiveData<Bitmap> getAvatarBitmapStream() {
        return this.avatarBitmapStream;
    }

    public final BehaviorSubject<List<Message>> getAutomatedMessageSubject() {
        return this.automatedMessageSubject;
    }

    protected void onCleared() {
        this.messageManager.getMessages().removeObserver(this.messageObserver);
        this.messageManager.getProfile().removeObserver(this.profileObserver);
        this.automatedMessageSubject.removeObserver(this.messageObserver);
        super.onCleared();
    }

    public final List<Message> groupMessages(List<Message> messages) {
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

    public final List<Message> mergeMessages(List<Message> newMessages) {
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

    private final List<Message> filterAndGroupMessages(List<Message> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((Message) obj).getHidden(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return groupMessages(arrayList);
    }

    public final void exitMessageCenter() {
        onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_CLOSE(), MapsKt.mapOf(TuplesKt.to("cause", "menu_item")));
        this.exitEvent.postValue(Boolean.TRUE);
    }

    private final Bitmap getAvatar() {
        String str;
        if (!this.isAvatarLoading && (str = this.avatarUrl) != null && str.length() != 0 && this.avatarBitmapStream.getValue() == null) {
            Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Fetch message center avatar image");
            loadAvatar(this.avatarUrl);
        }
        return (Bitmap) this.avatarBitmapStream.getValue();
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

    public final void sendMessage(final String message, final String name, final String email) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.isSendingMessage && ((this.shouldCollectProfileData && validateMessageWithProfile(message, email)) || (!this.shouldCollectProfileData && validateMessage(message)))) {
            this.isSendingMessage = true;
            this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.sendMessage.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                public /* bridge */ /* synthetic */ Object invoke() throws MissingProviderException {
                    m135invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m135invoke() throws MissingProviderException {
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
        } else {
            Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Cannot send blank message or message sending");
        }
    }

    public final void onMessageCenterEvent(final String event, final Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.onMessageCenterEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m133invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m133invoke() {
                EngagementContext.engage$default(MessageCenterViewModel.this.context, Event.INSTANCE.internal(event, InteractionType.INSTANCE.getMessageCenter()), MessageCenterViewModel.this.getMessageCenterModel().getInteractionId(), data, null, null, null, 56, null);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void onMessageViewStatusChanged(boolean isActive) throws MissingProviderException {
        this.messageManager.onMessageCenterLaunchStatusChanged(isActive);
    }

    public final boolean validateMessageWithProfile(String message, String email) {
        Collection collection;
        Intrinsics.checkNotNullParameter(message, "message");
        if (StringsKt.isBlank(message) && ((collection = (Collection) this.draftAttachmentsStream.getValue()) == null || collection.isEmpty())) {
            ValidationDataModel validationDataModel = new ValidationDataModel(false, false, true, 3, null);
            this.errorMessagesEvent.setValue(validationDataModel);
            this.errorMessagesEvent.setValue(ValidationDataModel.copy$default(validationDataModel, false, !MessageCenterViewModelKt.validateProfile(email, this.messageCenterModel), false, 5, null));
            return false;
        }
        boolean zValidateProfile = MessageCenterViewModelKt.validateProfile(email, this.messageCenterModel);
        this.errorMessagesEvent.setValue(new ValidationDataModel(false, !zValidateProfile, false, 1, null));
        return zValidateProfile;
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

    public final boolean isProfileRequired() {
        MessageCenterInteraction.Profile profile = this.messageCenterModel.getProfile();
        if (profile != null) {
            return Intrinsics.areEqual(profile.getRequire(), Boolean.TRUE);
        }
        return false;
    }

    private final boolean isProfileConfigured() {
        MessageCenterInteraction.Profile profile = this.messageCenterModel.getProfile();
        if (profile != null ? Intrinsics.areEqual(profile.getRequest(), Boolean.TRUE) : false) {
            return true;
        }
        MessageCenterInteraction.Profile profile2 = this.messageCenterModel.getProfile();
        return profile2 != null ? Intrinsics.areEqual(profile2.getRequire(), Boolean.TRUE) : false;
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

    public final boolean shouldHideProfileIcon() {
        return this.messages.isEmpty() || hasAutomatedMessageInSending() || !isProfileConfigured();
    }

    public final boolean isProfileViewVisible() {
        if (isProfileConfigured()) {
            return this.messages.isEmpty() || hasAutomatedMessageInSending();
        }
        return false;
    }

    private final boolean hasAutomatedMessageInSending() {
        return this.messages.size() == 1 && Intrinsics.areEqual(this.messages.get(0).getAutomated(), Boolean.TRUE) && this.messages.get(0).getMessageStatus() == Message.Status.Sending;
    }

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

    /* JADX INFO: compiled from: MessageCenterViewModel.kt */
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

        public final ValidationDataModel copy(boolean nameError, boolean emailError, boolean messageError) {
            return new ValidationDataModel(nameError, emailError, messageError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationDataModel)) {
                return false;
            }
            ValidationDataModel validationDataModel = (ValidationDataModel) other;
            return this.nameError == validationDataModel.nameError && this.emailError == validationDataModel.emailError && this.messageError == validationDataModel.messageError;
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

        public final boolean getNameError() {
            return this.nameError;
        }

        public final boolean getEmailError() {
            return this.emailError;
        }

        public final boolean getMessageError() {
            return this.messageError;
        }
    }

    public final void addAttachment(final Activity activity, final Uri uri) {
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
        this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.addAttachment.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                m128invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m128invoke() throws Throwable {
                FileUtil fileUtil = FileUtil.INSTANCE;
                Activity activity2 = activity;
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                Message.Attachment attachmentCreateLocalStoredAttachment = fileUtil.createLocalStoredAttachment(activity2, string, UUIDUtils.generateUUID());
                if (attachmentCreateLocalStoredAttachment != null) {
                    final Ref.ObjectRef<List<Message.Attachment>> objectRef2 = objectRef;
                    final MessageCenterViewModel messageCenterViewModel = this;
                    Message.Attachment attachment2 = attachment;
                    List listEmptyList2 = (List) messageCenterViewModel.getDraftAttachmentsStream().getValue();
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objectRef2.element = CollectionsKt.plus(CollectionsKt.minus(listEmptyList2, attachment2), attachmentCreateLocalStoredAttachment);
                    messageCenterViewModel.executors.getMain().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$addAttachment$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m129invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m129invoke() {
                            messageCenterViewModel.draftAttachmentsSubject.setValue(objectRef2.element);
                        }
                    });
                }
            }
        });
        onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_ATTACH(), null);
    }

    public final void addAttachments(List<Message.Attachment> files) {
        Intrinsics.checkNotNullParameter(files, "files");
        List listEmptyList = (List) this.draftAttachmentsStream.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.draftAttachmentsSubject.setValue(CollectionsKt.plus(listEmptyList, files));
    }

    public final void removeAttachment(final Message.Attachment file) {
        Intrinsics.checkNotNullParameter(file, "file");
        List listEmptyList = (List) this.draftAttachmentsStream.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.draftAttachmentsSubject.setValue(CollectionsKt.minus(listEmptyList, file));
        this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.removeAttachment.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m134invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m134invoke() {
                FileUtil.INSTANCE.deleteFile(file.getLocalFilePath());
            }
        });
        onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_ATTACHMENT_DELETE(), null);
    }

    public final void downloadFile(final Message message, final Message.Attachment attachment) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        if (attachment.getUrl() != null) {
            this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel$downloadFile$1$1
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
                    this.this$0.messageManager.downloadAttachment(this.this$0.context.getAppActivity(), message, attachment);
                }
            });
        }
    }

    public final int getFirstUnreadMessagePosition(List<MessageViewData> adapterItems) {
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

    private final void loadAvatar(final String imageUrl) {
        this.isAvatarLoading = true;
        this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel.loadAvatar.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m131invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m131invoke() {
                Bitmap image = PrefetchManager.INSTANCE.getImage(imageUrl);
                if (image != null) {
                    this.avatarBitmapEvent.postValue(image);
                }
                this.isAvatarLoading = false;
            }
        });
    }
}
