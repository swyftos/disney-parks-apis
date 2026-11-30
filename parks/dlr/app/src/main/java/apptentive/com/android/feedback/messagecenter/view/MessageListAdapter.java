package apptentive.com.android.feedback.messagecenter.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.messagecenter.R;
import apptentive.com.android.feedback.messagecenter.view.custom.AttachmentBottomSheet;
import apptentive.com.android.feedback.messagecenter.view.custom.MessageCenterAttachmentThumbnailView;
import apptentive.com.android.feedback.messagecenter.view.custom.ProfileView;
import apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.model.Sender;
import apptentive.com.android.feedback.utils.DateUtilsKt;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import com.google.android.material.textview.MaterialTextView;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 92\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00029:B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u0015*\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b#\u0010!J\u001f\u0010(\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020&2\u0006\u0010+\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020&H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107¨\u0006;"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/MessageListAdapter;", "Landroidx/recyclerview/widget/r;", "Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "messageViewModel", "<init>", "(Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;)V", "Lapptentive/com/android/feedback/model/Message$Status;", "status", "", "getMessageStatus", "(Lapptentive/com/android/feedback/model/Message$Status;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "isAccessibilityEnabled", "(Landroid/content/Context;)Z", "Landroid/widget/LinearLayout;", "Lapptentive/com/android/feedback/model/Message;", "message", "", "addAttachments", "(Landroid/widget/LinearLayout;Lapptentive/com/android/feedback/model/Message;)V", "getProfileName", "()Ljava/lang/String;", "getProfileEmail", "value", "setEmailError", "(Z)V", "setNameError", "email", "updateEmail", "(Ljava/lang/String;)V", "name", "updateName", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "Lapptentive/com/android/feedback/messagecenter/view/custom/ProfileView;", "profileView", "Lapptentive/com/android/feedback/messagecenter/view/custom/ProfileView;", "restoreEmailFromDraft", "Ljava/lang/String;", "restoreNameFromDraft", "Companion", "DiffCallback", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageListAdapter extends r<MessageViewData, RecyclerView.g0> {
    private static final int TYPE_FOOTER = 2;
    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEMS = 1;

    @NotNull
    private final MessageCenterViewModel messageViewModel;

    @Nullable
    private ProfileView profileView;

    @NotNull
    private String restoreEmailFromDraft;

    @NotNull
    private String restoreNameFromDraft;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/MessageListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/h$f;", "Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "<init>", "()V", "oldItem", "newItem", "", "areItemsTheSame", "(Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;)Z", "areContentsTheSame", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class DiffCallback extends androidx.recyclerview.widget.h.f<MessageViewData> {
        public boolean areContentsTheSame(@NotNull MessageViewData oldItem, @NotNull MessageViewData newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public boolean areItemsTheSame(@NotNull MessageViewData oldItem, @NotNull MessageViewData newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.getListItemType() != newItem.getListItemType()) {
                return false;
            }
            Message message = oldItem.getMessage();
            String id2 = message != null ? message.getId() : null;
            Message message2 = newItem.getMessage();
            return Intrinsics.areEqual(id2, message2 != null ? message2.getId() : null);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Message.Status.values().length];
            try {
                iArr[Message.Status.Failed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Message.Status.Sending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Message.Status.Sent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageListAdapter(@NotNull MessageCenterViewModel messageCenterViewModel) {
        super(new DiffCallback());
        Intrinsics.checkNotNullParameter(messageCenterViewModel, "messageViewModel");
        this.messageViewModel = messageCenterViewModel;
        this.restoreEmailFromDraft = "";
        this.restoreNameFromDraft = "";
    }

    private final void addAttachments(LinearLayout linearLayout, final Message message) {
        List<Message.Attachment> attachments;
        if (message == null || (attachments = message.getAttachments()) == null) {
            return;
        }
        for (final Message.Attachment attachment : attachments) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            final MessageCenterAttachmentThumbnailView messageCenterAttachmentThumbnailView = new MessageCenterAttachmentThumbnailView(context, null);
            messageCenterAttachmentThumbnailView.setAttachmentView(attachment, new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageListAdapter$addAttachments$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m122invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m122invoke() {
                    if (!attachment.hasLocalFile()) {
                        this.messageViewModel.downloadFile(message, attachment);
                        return;
                    }
                    Context context2 = messageCenterAttachmentThumbnailView.getContext();
                    Intent intent = new Intent(messageCenterAttachmentThumbnailView.getContext(), (Class<?>) ImagePreviewActivity.class);
                    Message.Attachment attachment2 = attachment;
                    intent.putExtra(AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILENAME, attachment2.getOriginalName());
                    intent.putExtra(AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILEPATH, attachment2.getLocalFilePath());
                    context2.startActivity(intent);
                }
            });
            linearLayout.addView(messageCenterAttachmentThumbnailView);
        }
    }

    private final String getMessageStatus(Message.Status status) {
        String sendOk;
        MessageCenterInteraction.Composer composer = this.messageViewModel.getMessageCenterModel().getComposer();
        if (composer == null) {
            return status.name();
        }
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1) {
            String sendFail = composer.getSendFail();
            return sendFail == null ? status.name() : sendFail;
        }
        if (i != 2) {
            return (i == 3 && (sendOk = composer.getSendOk()) != null) ? sendOk : status.name();
        }
        String sendStart = composer.getSendStart();
        return sendStart == null ? status.name() : sendStart;
    }

    private final boolean isAccessibilityEnabled(Context context) {
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null ? accessibilityManager.isEnabled() : false) {
            if (accessibilityManager != null ? accessibilityManager.isTouchExplorationEnabled() : false) {
                return true;
            }
        }
        return false;
    }

    public int getItemCount() {
        return getCurrentList().size();
    }

    public int getItemViewType(int position) {
        if (position == 0) {
            return 0;
        }
        return position == getCurrentList().size() - 1 ? 2 : 1;
    }

    @NotNull
    public final String getProfileEmail() {
        ProfileView profileView = this.profileView;
        String profileEmail = profileView != null ? profileView.getProfileEmail() : null;
        if (profileEmail == null) {
            profileEmail = "";
        }
        return StringsKt.trim(profileEmail).toString();
    }

    @NotNull
    public final String getProfileName() {
        ProfileView profileView = this.profileView;
        String profileName = profileView != null ? profileView.getProfileName() : null;
        return profileName == null ? "" : profileName;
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
    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Bitmap avatarBitmap;
        int i;
        Sender sender;
        Sender sender2;
        Object messageStatus;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof MessageViewHolder)) {
            if (holder instanceof MessageHeaderViewHolder) {
                GreetingData greetingData = ((MessageViewData) getItem(position)).getGreetingData();
                TextView textView = (TextView) holder.itemView.findViewById(R.id.apptentive_message_center_greeting_title);
                TextView textView2 = (TextView) holder.itemView.findViewById(R.id.apptentive_message_center_greeting_body);
                ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.apptentive_message_center_greeting_image);
                if (greetingData != null && (avatarBitmap = greetingData.getAvatarBitmap()) != null) {
                    imageView.setImageBitmap(avatarBitmap);
                }
                textView.setText(greetingData != null ? greetingData.getGreetingTitle() : null);
                textView2.setText(greetingData != null ? greetingData.getGreetingBody() : null);
                try {
                    if (StringUtilsKt.containsLinks(textView.getText().toString())) {
                        Linkify.addLinks(textView, 7);
                        textView2.setMovementMethod(LinkMovementMethod.getInstance());
                        textView.setTextIsSelectable(true);
                    } else {
                        textView.setTextIsSelectable(false);
                    }
                    if (!StringUtilsKt.containsLinks(textView2.getText().toString())) {
                        textView2.setTextIsSelectable(false);
                        return;
                    }
                    Linkify.addLinks(textView2, 7);
                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    textView2.setTextIsSelectable(true);
                    return;
                } catch (Exception e) {
                    fb.d.e(fb.g.a.p(), "Couldn't add linkify to greeting text", e);
                    return;
                }
            }
            if (holder instanceof MessageFooterViewHolder) {
                this.profileView = (ProfileView) holder.itemView.findViewById(R.id.apptentive_message_center_profile);
                MaterialTextView materialTextViewFindViewById = holder.itemView.findViewById(R.id.apptentive_message_center_status);
                Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById, "holder.itemView.findView…ve_message_center_status)");
                MaterialTextView materialTextView = materialTextViewFindViewById;
                materialTextView.setText(this.messageViewModel.getMessageSLA());
                if (StringUtilsKt.containsLinks(materialTextView.getText().toString())) {
                    materialTextView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                ProfileViewData profileData = ((MessageViewData) getItem(position)).getProfileData();
                if (profileData != null) {
                    ProfileView profileView = this.profileView;
                    if (profileView != null) {
                        profileView.setEmailHint(profileData.getEmailHint());
                    }
                    ProfileView profileView2 = this.profileView;
                    if (profileView2 != null) {
                        profileView2.setNameHint(profileData.getNameHint());
                    }
                    ConstraintLayout constraintLayout = this.profileView;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(profileData.getShowProfile() ? 0 : 8);
                    }
                    ProfileView profileView3 = this.profileView;
                    if (profileView3 != null) {
                        profileView3.updateName(this.restoreNameFromDraft);
                    }
                    ProfileView profileView4 = this.profileView;
                    if (profileView4 != null) {
                        profileView4.updateEmail(this.restoreEmailFromDraft);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Message message = ((MessageViewData) getItem(position)).getMessage();
        View view = holder.itemView;
        MaterialTextView materialTextViewFindViewById2 = view.findViewById(R.id.apptentive_message_group_time_stamp);
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.apptentive_message_inbound);
        MaterialTextView materialTextViewFindViewById3 = view.findViewById(R.id.apptentive_message_inbound_text);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.apptentive_message_inbound_attachments_layout);
        MaterialTextView materialTextViewFindViewById4 = view.findViewById(R.id.apptentive_message_inbound_time_stamp);
        MaterialTextView materialTextViewFindViewById5 = view.findViewById(R.id.apptentive_message_inbound_send_error);
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(R.id.apptentive_message_outbound);
        MaterialTextView materialTextViewFindViewById6 = view.findViewById(R.id.apptentive_message_outbound_text);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.apptentive_message_outbound_attachments_layout);
        MaterialTextView materialTextViewFindViewById7 = view.findViewById(R.id.apptentive_message_outbound_time_stamp);
        MaterialTextView materialTextViewFindViewById8 = view.findViewById(R.id.apptentive_message_outbound_sender_text);
        if ((message != null ? message.getGroupTimestamp() : null) != null && getItemCount() == 3 && Intrinsics.areEqual(message.getAutomated(), Boolean.TRUE) && message.getMessageStatus() == Message.Status.Sending) {
            i = 4;
        } else {
            i = (message != null ? message.getGroupTimestamp() : null) == null ? 8 : 0;
        }
        materialTextViewFindViewById2.setVisibility(i);
        materialTextViewFindViewById2.setText(message != null ? message.getGroupTimestamp() : null);
        if (message != null && message.getInbound()) {
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "inboundLayout");
            constraintLayoutFindViewById.setVisibility(0);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "outboundLayout");
            constraintLayoutFindViewById2.setVisibility(8);
            materialTextViewFindViewById3.setText(message.getBody());
            Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById3, "inboundText");
            String body = message.getBody();
            materialTextViewFindViewById3.setVisibility(!(body == null || body.length() == 0) ? 0 : 8);
            materialTextViewFindViewById3.setText(message.getBody());
            try {
                if (StringUtilsKt.containsLinks(materialTextViewFindViewById3.getText().toString())) {
                    Linkify.addLinks((TextView) materialTextViewFindViewById3, 7);
                    materialTextViewFindViewById3.setMovementMethod(LinkMovementMethod.getInstance());
                    materialTextViewFindViewById3.setTextIsSelectable(true);
                } else {
                    materialTextViewFindViewById3.setTextIsSelectable(false);
                }
            } catch (Exception e2) {
                fb.d.e(fb.g.a.p(), "Couldn't add linkify to inbound text", e2);
            }
            linearLayout.removeAllViews();
            Intrinsics.checkNotNullExpressionValue(linearLayout, "inboundAttachments");
            addAttachments(linearLayout, message);
            if (message.getMessageStatus() == Message.Status.Saved) {
                MessageCenterInteraction.Composer composer = this.messageViewModel.getMessageCenterModel().getComposer();
                if (composer == null || (messageStatus = composer.getSendOk()) == null) {
                    messageStatus = Message.Status.Sent;
                }
            } else {
                messageStatus = getMessageStatus(message.getMessageStatus());
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s • %s", Arrays.copyOf(new Object[]{messageStatus, DateUtilsKt.convertToDate$default(message.getCreatedAt(), null, 2, null)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            materialTextViewFindViewById4.setText(str);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (isAccessibilityEnabled(context)) {
                materialTextViewFindViewById4.setContentDescription(messageStatus.toString());
                materialTextViewFindViewById4.sendAccessibilityEvent(32768);
                materialTextViewFindViewById4.announceForAccessibility(messageStatus.toString());
            }
            Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById5, "inboundError");
            materialTextViewFindViewById5.setVisibility(message.getMessageStatus() == Message.Status.Failed ? 0 : 8);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "inboundLayout");
        constraintLayoutFindViewById.setVisibility(8);
        Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById5, "inboundError");
        materialTextViewFindViewById5.setVisibility(8);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "outboundLayout");
        constraintLayoutFindViewById2.setVisibility(0);
        materialTextViewFindViewById6.setText(message != null ? message.getBody() : null);
        try {
            if (StringUtilsKt.containsLinks(materialTextViewFindViewById6.getText().toString())) {
                Linkify.addLinks((TextView) materialTextViewFindViewById6, 7);
                materialTextViewFindViewById6.setMovementMethod(LinkMovementMethod.getInstance());
                materialTextViewFindViewById6.setTextIsSelectable(true);
            } else {
                materialTextViewFindViewById6.setTextIsSelectable(false);
            }
        } catch (Exception e3) {
            fb.d.e(fb.g.a.p(), "Couldn't add linkify to outbound text", e3);
        }
        Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById6, "outboundText");
        String body2 = message != null ? message.getBody() : null;
        materialTextViewFindViewById6.setVisibility(!(body2 == null || body2.length() == 0) ? 0 : 8);
        String name = (message == null || (sender2 = message.getSender()) == null) ? null : sender2.getName();
        if (name == null || name.length() == 0) {
            materialTextViewFindViewById8.setVisibility(8);
        } else {
            materialTextViewFindViewById8.setText((message == null || (sender = message.getSender()) == null) ? null : sender.getName());
        }
        if ((message != null ? Double.valueOf(message.getCreatedAt()) : null) != null) {
            materialTextViewFindViewById7.setText(DateUtilsKt.convertToDate$default(message.getCreatedAt(), null, 2, null));
        }
        linearLayout2.removeAllViews();
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "outboundAttachments");
        addAttachments(linearLayout2, message);
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.apptentive_item_message_header, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
            return new MessageHeaderViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.apptentive_item_message_bubble, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "view");
            return new MessageViewHolder(viewInflate2);
        }
        if (viewType != 2) {
            throw new IllegalArgumentException("Invalid View Type");
        }
        View viewInflate3 = layoutInflaterFrom.inflate(R.layout.apptentive_item_message_footer, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "view");
        return new MessageFooterViewHolder(viewInflate3);
    }

    public final void setEmailError(boolean value) {
        ProfileView profileView = this.profileView;
        if (profileView != null) {
            profileView.setEmailError(value);
        }
    }

    public final void setNameError(boolean value) {
        ProfileView profileView = this.profileView;
        if (profileView != null) {
            profileView.setNameError(value);
        }
    }

    public final void updateEmail(@Nullable String email) {
        if (email != null) {
            ProfileView profileView = this.profileView;
            if (profileView == null) {
                this.restoreEmailFromDraft = email;
            } else if (profileView != null) {
                profileView.updateEmail(email);
            }
        }
    }

    public final void updateName(@Nullable String name) {
        if (name != null) {
            ProfileView profileView = this.profileView;
            if (profileView == null) {
                this.restoreNameFromDraft = name;
            } else if (profileView != null) {
                profileView.updateName(name);
            }
        }
    }
}
