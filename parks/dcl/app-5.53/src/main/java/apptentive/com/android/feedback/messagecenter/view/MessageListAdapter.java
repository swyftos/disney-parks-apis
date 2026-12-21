package apptentive.com.android.feedback.messagecenter.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.messagecenter.R;
import apptentive.com.android.feedback.messagecenter.view.custom.AttachmentBottomSheet;
import apptentive.com.android.feedback.messagecenter.view.custom.MessageCenterAttachmentThumbnailView;
import apptentive.com.android.feedback.messagecenter.view.custom.ProfileView;
import apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.model.Sender;
import apptentive.com.android.feedback.utils.DateUtilsKt;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MessageListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002%&B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0006\u0010\u0010\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\nJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rH\u0016J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001d\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\nJ\u0016\u0010!\u001a\u00020\u0013*\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/MessageListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "messageViewModel", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "(Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;)V", "profileView", "Lapptentive/com/android/feedback/messagecenter/view/custom/ProfileView;", "restoreEmailFromDraft", "", "restoreNameFromDraft", "getItemCount", "", "getItemViewType", "position", "getProfileEmail", "getProfileName", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setEmailError", "value", "", "setNameError", "updateEmail", "email", "updateName", "name", "addAttachments", "Landroid/widget/LinearLayout;", "message", "Lapptentive/com/android/feedback/model/Message;", "Companion", "DiffCallback", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageListAdapter extends ListAdapter<MessageViewData, RecyclerView.ViewHolder> {
    private static final int TYPE_FOOTER = 2;
    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEMS = 1;
    private final MessageCenterViewModel messageViewModel;
    private ProfileView profileView;
    private String restoreEmailFromDraft;
    private String restoreNameFromDraft;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageListAdapter(MessageCenterViewModel messageCenterViewModel) {
        super(new DiffCallback());
        Intrinsics.checkNotNullParameter(messageCenterViewModel, "messageViewModel");
        this.messageViewModel = messageCenterViewModel;
        this.restoreEmailFromDraft = "";
        this.restoreNameFromDraft = "";
    }

    public final String getProfileName() {
        ProfileView profileView = this.profileView;
        String profileName = profileView != null ? profileView.getProfileName() : null;
        return profileName == null ? "" : profileName;
    }

    public final String getProfileEmail() {
        ProfileView profileView = this.profileView;
        String profileEmail = profileView != null ? profileView.getProfileEmail() : null;
        if (profileEmail == null) {
            profileEmail = "";
        }
        return StringsKt.trim(profileEmail).toString();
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

    public final void updateEmail(String email) {
        if (email != null) {
            ProfileView profileView = this.profileView;
            if (profileView == null) {
                this.restoreEmailFromDraft = email;
            } else if (profileView != null) {
                profileView.updateEmail(email);
            }
        }
    }

    public final void updateName(String name) {
        if (name != null) {
            ProfileView profileView = this.profileView;
            if (profileView == null) {
                this.restoreNameFromDraft = name;
            } else if (profileView != null) {
                profileView.updateName(name);
            }
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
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
        if (viewType == 2) {
            View viewInflate3 = layoutInflaterFrom.inflate(R.layout.apptentive_item_message_footer, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "view");
            return new MessageFooterViewHolder(viewInflate3);
        }
        throw new IllegalArgumentException("Invalid View Type");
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
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Bitmap avatarBitmap;
        int i;
        Sender sender;
        Sender sender2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = true;
        if (holder instanceof MessageViewHolder) {
            Message message = ((MessageViewData) getItem(position)).getMessage();
            View view = holder.itemView;
            MaterialTextView materialTextViewFindViewById = view.findViewById(R.id.apptentive_message_group_time_stamp);
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.apptentive_message_inbound);
            MaterialTextView materialTextViewFindViewById2 = view.findViewById(R.id.apptentive_message_inbound_text);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.apptentive_message_inbound_attachments_layout);
            MaterialTextView materialTextViewFindViewById3 = view.findViewById(R.id.apptentive_message_inbound_time_stamp);
            MaterialTextView materialTextViewFindViewById4 = view.findViewById(R.id.apptentive_message_inbound_send_error);
            ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(R.id.apptentive_message_outbound);
            MaterialTextView materialTextViewFindViewById5 = view.findViewById(R.id.apptentive_message_outbound_text);
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.apptentive_message_outbound_attachments_layout);
            MaterialTextView materialTextViewFindViewById6 = view.findViewById(R.id.apptentive_message_outbound_time_stamp);
            MaterialTextView materialTextViewFindViewById7 = view.findViewById(R.id.apptentive_message_outbound_sender_text);
            if ((message != null ? message.getGroupTimestamp() : null) != null && getItemCount() == 3 && Intrinsics.areEqual(message.getAutomated(), Boolean.TRUE) && message.getMessageStatus() == Message.Status.Sending) {
                i = 4;
            } else {
                i = (message != null ? message.getGroupTimestamp() : null) == null ? 8 : 0;
            }
            materialTextViewFindViewById.setVisibility(i);
            materialTextViewFindViewById.setText(message != null ? message.getGroupTimestamp() : null);
            if (message != null && message.getInbound()) {
                Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "inboundLayout");
                constraintLayoutFindViewById.setVisibility(0);
                Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "outboundLayout");
                constraintLayoutFindViewById2.setVisibility(8);
                materialTextViewFindViewById2.setText(message.getBody());
                Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById2, "inboundText");
                String body = message.getBody();
                materialTextViewFindViewById2.setVisibility(!(body == null || body.length() == 0) ? 0 : 8);
                materialTextViewFindViewById2.setText(message.getBody());
                try {
                    if (StringUtilsKt.containsLinks(materialTextViewFindViewById2.getText().toString())) {
                        Linkify.addLinks((TextView) materialTextViewFindViewById2, 15);
                        materialTextViewFindViewById2.setMovementMethod(LinkMovementMethod.getInstance());
                        materialTextViewFindViewById2.setTextIsSelectable(true);
                    } else {
                        materialTextViewFindViewById2.setTextIsSelectable(false);
                    }
                } catch (Exception e) {
                    Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Couldn't add linkify to inbound text", e);
                }
                linearLayout.removeAllViews();
                Intrinsics.checkNotNullExpressionValue(linearLayout, "inboundAttachments");
                addAttachments(linearLayout, message);
                materialTextViewFindViewById3.setText((message.getMessageStatus() == Message.Status.Saved ? Message.Status.Sent : message.getMessageStatus()) + " • " + DateUtilsKt.convertToDate$default(message.getCreatedAt(), null, 2, null));
                Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById4, "inboundError");
                materialTextViewFindViewById4.setVisibility(message.getMessageStatus() == Message.Status.Failed ? 0 : 8);
                return;
            }
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "inboundLayout");
            constraintLayoutFindViewById.setVisibility(8);
            Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById4, "inboundError");
            materialTextViewFindViewById4.setVisibility(8);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "outboundLayout");
            constraintLayoutFindViewById2.setVisibility(0);
            materialTextViewFindViewById5.setText(message != null ? message.getBody() : null);
            try {
                if (StringUtilsKt.containsLinks(materialTextViewFindViewById5.getText().toString())) {
                    Linkify.addLinks((TextView) materialTextViewFindViewById5, 15);
                    materialTextViewFindViewById5.setMovementMethod(LinkMovementMethod.getInstance());
                    materialTextViewFindViewById5.setTextIsSelectable(true);
                } else {
                    materialTextViewFindViewById5.setTextIsSelectable(false);
                }
            } catch (Exception e2) {
                Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Couldn't add linkify to outbound text", e2);
            }
            Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById5, "outboundText");
            String body2 = message != null ? message.getBody() : null;
            if (body2 != null && body2.length() != 0) {
                z = false;
            }
            materialTextViewFindViewById5.setVisibility(!z ? 0 : 8);
            String name = (message == null || (sender2 = message.getSender()) == null) ? null : sender2.getName();
            if (name == null || name.length() == 0) {
                materialTextViewFindViewById7.setVisibility(8);
            } else {
                materialTextViewFindViewById7.setText((message == null || (sender = message.getSender()) == null) ? null : sender.getName());
            }
            if ((message != null ? Double.valueOf(message.getCreatedAt()) : null) != null) {
                materialTextViewFindViewById6.setText(DateUtilsKt.convertToDate$default(message.getCreatedAt(), null, 2, null));
            }
            linearLayout2.removeAllViews();
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "outboundAttachments");
            addAttachments(linearLayout2, message);
            return;
        }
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
                    Linkify.addLinks(textView, 15);
                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    textView.setTextIsSelectable(true);
                } else {
                    textView.setTextIsSelectable(false);
                }
                if (StringUtilsKt.containsLinks(textView2.getText().toString())) {
                    Linkify.addLinks(textView2, 15);
                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    textView2.setTextIsSelectable(true);
                    return;
                }
                textView2.setTextIsSelectable(false);
                return;
            } catch (Exception e3) {
                Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Couldn't add linkify to greeting text", e3);
                return;
            }
        }
        if (holder instanceof MessageFooterViewHolder) {
            this.profileView = (ProfileView) holder.itemView.findViewById(R.id.apptentive_message_center_profile);
            MaterialTextView materialTextViewFindViewById8 = holder.itemView.findViewById(R.id.apptentive_message_center_status);
            Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById8, "holder.itemView.findView…ve_message_center_status)");
            MaterialTextView materialTextView = materialTextViewFindViewById8;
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
                }
            }
        }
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

    public int getItemViewType(int position) {
        if (position == 0) {
            return 0;
        }
        return position == getCurrentList().size() - 1 ? 2 : 1;
    }

    public int getItemCount() {
        return getCurrentList().size();
    }

    /* JADX INFO: compiled from: MessageListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/MessageListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class DiffCallback extends DiffUtil.ItemCallback<MessageViewData> {
        public boolean areItemsTheSame(MessageViewData oldItem, MessageViewData newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.getListItemType() != newItem.getListItemType()) {
                return false;
            }
            Message message = oldItem.getMessage();
            String id = message != null ? message.getId() : null;
            Message message2 = newItem.getMessage();
            return Intrinsics.areEqual(id, message2 != null ? message2.getId() : null);
        }

        public boolean areContentsTheSame(MessageViewData oldItem, MessageViewData newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
