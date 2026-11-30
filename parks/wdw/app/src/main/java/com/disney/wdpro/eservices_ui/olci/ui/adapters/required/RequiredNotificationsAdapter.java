package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.databinding.RequiredRoomNotificationsBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.RoomNotificationsContentBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.ExpandedCollapsedAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox;
import com.disney.wdpro.eservices_ui.olci.ui.views.NorgieBodyTextView;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.support.widget.ExpandableView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u000223B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0014\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J)\u0010\u001d\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u001e\"\u0004\b\u0001\u0010\u001f2\u0006\u0010\u000b\u001a\u0002H\u001e2\u0006\u0010 \u001a\u0002H\u001fH\u0016¢\u0006\u0002\u0010!J\u001c\u0010\"\u001a\u00020\u00192\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010 \u001a\u00020\u0003H\u0002J,\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00002\n\u0010\u000b\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0014\u0010'\u001a\u00020\u0019*\u00020%2\u0006\u0010 \u001a\u00020\u0003H\u0002J,\u0010(\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00002\n\u0010\u000b\u001a\u00060\u0002R\u00020\u0000H\u0002J,\u0010)\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00032\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010&\u001a\u00020\u0000H\u0002J\u001c\u0010*\u001a\u00020\u00192\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010+\u001a\u00020,H\u0002J\u001c\u0010-\u001a\u00020\u00192\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010+\u001a\u00020,H\u0002J\u0014\u0010.\u001a\u00020\u00192\n\u0010\u000b\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0014\u0010/\u001a\u00020\u00192\n\u0010\u000b\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0010\u00100\u001a\u00020\u00192\b\u00101\u001a\u0004\u0018\u00010\u0013R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0018\u00010\u0002R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u00064"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter$RequiredRoomNotificationsViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter$RequiredNotificationsListener;", "requiredViewModel", "holder", "expandedCollapsedAccessibilityDelegate", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/ExpandedCollapsedAccessibilityDelegate;", "key", "", "getKey", "()I", "emailNotification", "", "getEmailNotification", "()Ljava/lang/String;", "mobileNotification", "getMobileNotification", "setListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "VH", "T", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "setContent", "setFooter", "roomNotificationsContentBinding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/RoomNotificationsContentBinding;", "requiredNotificationsAdapter", "setArrivalDetail", "setMobile", "setEmail", "validateNotificationEmailEntry", "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "validateNotificationMobileEntry", "saveEmailOnViewModel", "saveMobileNumberOnViewModel", "setNotificationEmail", "profileEmail", "RequiredNotificationsListener", "RequiredRoomNotificationsViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredNotificationsAdapter implements RequiredDelegateAdapter<RequiredRoomNotificationsViewHolder, RequiredViewModel> {
    public static final int $stable = 8;

    @NotNull
    private final ExpandedCollapsedAccessibilityDelegate expandedCollapsedAccessibilityDelegate;

    @Nullable
    private RequiredRoomNotificationsViewHolder holder;

    @Nullable
    private RequiredNotificationsListener listener;

    @Nullable
    private RequiredViewModel requiredViewModel;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J&\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J&\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J&\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u001c\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter$RequiredNotificationsListener;", "", "validateNotificationEmailEntry", "", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;", OlciAnalyticsUtils.MOBILE_KEY, "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "validateNotificationMobileEntry", "emailTextFieldLostFocus", "emailTextField", "mobileTextField", "mobileTextFieldLostFocus", "validateForm", "onCheckboxUnchecked", "clearFocusAndHideKeyboardOnDoneAction", "onPrivacyPolicyTap", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RequiredNotificationsListener {
        void clearFocusAndHideKeyboardOnDoneAction();

        void emailTextFieldLostFocus(@Nullable LabelTextFieldWithCheckbox emailTextField, @Nullable LabelTextFieldWithCheckbox mobileTextField, @Nullable ResortCommunicationSection resortCommunicationSection);

        void mobileTextFieldLostFocus(@Nullable LabelTextFieldWithCheckbox emailTextField, @Nullable LabelTextFieldWithCheckbox mobileTextField, @Nullable ResortCommunicationSection resortCommunicationSection);

        void onCheckboxUnchecked();

        void onPrivacyPolicyTap();

        void validateForm(@Nullable LabelTextFieldWithCheckbox email, @Nullable LabelTextFieldWithCheckbox mobile);

        void validateNotificationEmailEntry(@Nullable LabelTextFieldWithCheckbox email, @Nullable LabelTextFieldWithCheckbox mobile, @Nullable ResortCommunicationSection resortCommunicationSection);

        void validateNotificationMobileEntry(@Nullable LabelTextFieldWithCheckbox email, @Nullable LabelTextFieldWithCheckbox mobile, @Nullable ResortCommunicationSection resortCommunicationSection);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter$RequiredRoomNotificationsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredRoomNotificationsBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredRoomNotificationsBinding;)V", "", "emailNotification", "", "setEmailText", "(Ljava/lang/String;)V", "mobileNotification", "setMobileText", "", "notificationsTermsAndConditions", "setNotificationsTermsAndConditions", "(Ljava/lang/CharSequence;)V", "title", "setNotificationsTitle", ResortConfigurationModel.MB_DESC_KEY, "setNotificationsDescription", "Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredRoomNotificationsBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredRoomNotificationsBinding;", "Landroid/widget/TextView;", "contentView", "Landroid/widget/TextView;", "getContentView", "()Landroid/widget/TextView;", "getEmail", "()Ljava/lang/String;", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "getMobile", OlciAnalyticsUtils.MOBILE_KEY, "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RequiredRoomNotificationsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final RequiredRoomNotificationsBinding binding;

        @NotNull
        private final TextView contentView;
        final /* synthetic */ RequiredNotificationsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequiredRoomNotificationsViewHolder(@NotNull RequiredNotificationsAdapter requiredNotificationsAdapter, RequiredRoomNotificationsBinding requiredRoomNotificationsBinding) {
            super(requiredRoomNotificationsBinding.getRoot());
            Intrinsics.checkNotNullParameter(requiredRoomNotificationsBinding, "binding");
            this.this$0 = requiredNotificationsAdapter;
            this.binding = requiredRoomNotificationsBinding;
            AppCompatTextView norgieBodyTextView = new NorgieBodyTextView(((RecyclerView.g0) this).itemView.getContext());
            this.contentView = norgieBodyTextView;
            norgieBodyTextView.setId(R.id.txt_notification_details);
        }

        @NotNull
        public final RequiredRoomNotificationsBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final TextView getContentView() {
            return this.contentView;
        }

        @NotNull
        public final String getEmail() {
            String text = this.binding.rncContent.rncTextFieldEmail.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            return text;
        }

        @NotNull
        public final String getMobile() {
            String text = this.binding.rncContent.rncTextFieldMobile.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            return text;
        }

        public final void setEmailText(@Nullable String emailNotification) {
            this.binding.rncContent.rncTextFieldEmail.setText(emailNotification);
        }

        public final void setMobileText(@Nullable String mobileNotification) {
            this.binding.rncContent.rncTextFieldMobile.setText(mobileNotification);
        }

        public final void setNotificationsDescription(@Nullable CharSequence description) {
            TextView textView = this.binding.rrnTxtRoomNotificationsIntro;
            textView.setText(description);
            textView.setContentDescription(description);
        }

        public final void setNotificationsTermsAndConditions(@Nullable CharSequence notificationsTermsAndConditions) {
            TextView textView = this.contentView;
            textView.setText(notificationsTermsAndConditions);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            this.binding.rncContent.rncFooter.rnfRoomNotificationExpandable.g();
        }

        public final void setNotificationsTitle(@Nullable CharSequence title) {
            TextView textView = this.binding.rrnTxtRoomNotificationsTitle;
            textView.setText(title);
            textView.setContentDescription("");
        }
    }

    @Inject
    public RequiredNotificationsAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.expandedCollapsedAccessibilityDelegate = new ExpandedCollapsedAccessibilityDelegate(context);
    }

    private final void saveEmailOnViewModel(RequiredRoomNotificationsViewHolder holder) {
        RequiredViewModel requiredViewModel = this.requiredViewModel;
        if (requiredViewModel != null) {
            requiredViewModel.setEmailNotification(holder.getEmail());
        }
    }

    private final void saveMobileNumberOnViewModel(RequiredRoomNotificationsViewHolder holder) {
        RequiredViewModel requiredViewModel = this.requiredViewModel;
        if (requiredViewModel != null) {
            requiredViewModel.setMobileNotification(holder.getMobile());
        }
    }

    private final void setArrivalDetail(RoomNotificationsContentBinding roomNotificationsContentBinding, RequiredViewModel requiredViewModel) {
        TextView textView = roomNotificationsContentBinding.rncTxtResortArrivalDetail;
        requiredViewModel.getResortCommunicationSection();
        textView.setText("");
        textView.setContentDescription("");
    }

    private final void setContent(RequiredRoomNotificationsViewHolder holder, RequiredViewModel item) {
        RoomNotificationsContentBinding roomNotificationsContentBinding = holder.getBinding().rncContent;
        Intrinsics.checkNotNull(roomNotificationsContentBinding);
        setEmail(roomNotificationsContentBinding, item, holder, this);
        setMobile(roomNotificationsContentBinding, item, this, holder);
        setArrivalDetail(roomNotificationsContentBinding, item);
        setFooter(roomNotificationsContentBinding, item, this, holder);
    }

    private final void setEmail(final RoomNotificationsContentBinding roomNotificationsContentBinding, final RequiredViewModel item, final RequiredRoomNotificationsViewHolder holder, final RequiredNotificationsAdapter requiredNotificationsAdapter) {
        final LabelTextFieldWithCheckbox labelTextFieldWithCheckbox = roomNotificationsContentBinding.rncTextFieldEmail;
        ResortCommunicationSection resortCommunicationSection = item.getResortCommunicationSection();
        labelTextFieldWithCheckbox.setFloatingLabel(resortCommunicationSection != null ? resortCommunicationSection.getEmailPlaceHolder() : null);
        labelTextFieldWithCheckbox.addFocusChangeListener(new LabelTextFieldWithCheckbox.FocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.j
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.FocusChangeListener
            public final void onFocusChanged(boolean z) {
                RequiredNotificationsAdapter.setEmail$lambda$0$0(holder, item, requiredNotificationsAdapter, labelTextFieldWithCheckbox, roomNotificationsContentBinding, z);
            }
        });
        labelTextFieldWithCheckbox.addTextWatcher(new LabelTextFieldWithCheckbox.TextChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.k
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.TextChangeListener
            public final void onTextChanged(String str) {
                RequiredNotificationsAdapter.setEmail$lambda$0$1(this.a, holder, this, roomNotificationsContentBinding, str);
            }
        });
        labelTextFieldWithCheckbox.addCheckboxChangeListener(new LabelTextFieldWithCheckbox.CheckboxChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.l
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.CheckboxChangeListener
            public final void onCheckedChanged(boolean z) {
                RequiredNotificationsAdapter.setEmail$lambda$0$2(holder, item, requiredNotificationsAdapter, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setEmail$lambda$0$0(RequiredRoomNotificationsViewHolder requiredRoomNotificationsViewHolder, RequiredViewModel requiredViewModel, RequiredNotificationsAdapter requiredNotificationsAdapter, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, RoomNotificationsContentBinding roomNotificationsContentBinding, boolean z) {
        if (z) {
            requiredRoomNotificationsViewHolder.setEmailText(requiredViewModel.getEmailNotification());
            return;
        }
        RequiredNotificationsListener requiredNotificationsListener = requiredNotificationsAdapter.listener;
        if (requiredNotificationsListener == null || requiredNotificationsListener == null) {
            return;
        }
        requiredNotificationsListener.emailTextFieldLostFocus(labelTextFieldWithCheckbox, roomNotificationsContentBinding.rncTextFieldMobile, requiredViewModel.getResortCommunicationSection());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setEmail$lambda$0$1(RequiredNotificationsAdapter requiredNotificationsAdapter, RequiredRoomNotificationsViewHolder requiredRoomNotificationsViewHolder, RequiredNotificationsAdapter requiredNotificationsAdapter2, RoomNotificationsContentBinding roomNotificationsContentBinding, String str) {
        RequiredNotificationsListener requiredNotificationsListener;
        requiredNotificationsAdapter.saveEmailOnViewModel(requiredRoomNotificationsViewHolder);
        if (requiredNotificationsAdapter2.listener == null || (requiredNotificationsListener = requiredNotificationsAdapter.listener) == null) {
            return;
        }
        requiredNotificationsListener.validateForm(roomNotificationsContentBinding.rncTextFieldEmail, roomNotificationsContentBinding.rncTextFieldMobile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setEmail$lambda$0$2(RequiredRoomNotificationsViewHolder requiredRoomNotificationsViewHolder, RequiredViewModel requiredViewModel, RequiredNotificationsAdapter requiredNotificationsAdapter, boolean z) {
        if (z) {
            requiredRoomNotificationsViewHolder.setEmailText(requiredViewModel.getEmailNotification());
        }
        requiredNotificationsAdapter.saveEmailOnViewModel(requiredRoomNotificationsViewHolder);
        ResortCommunicationSection resortCommunicationSection = requiredViewModel.getResortCommunicationSection();
        if (resortCommunicationSection != null) {
            requiredNotificationsAdapter.validateNotificationEmailEntry(requiredRoomNotificationsViewHolder, resortCommunicationSection);
        }
        RequiredNotificationsListener requiredNotificationsListener = requiredNotificationsAdapter.listener;
        if (requiredNotificationsListener == null || z || requiredNotificationsListener == null) {
            return;
        }
        requiredNotificationsListener.onCheckboxUnchecked();
    }

    private final void setFooter(RoomNotificationsContentBinding roomNotificationsContentBinding, RequiredViewModel item, final RequiredNotificationsAdapter requiredNotificationsAdapter, RequiredRoomNotificationsViewHolder holder) {
        ResortCommunicationSection resortCommunicationSection = item.getResortCommunicationSection();
        String additionalInformation = resortCommunicationSection != null ? resortCommunicationSection.getAdditionalInformation() : null;
        this.expandedCollapsedAccessibilityDelegate.setTitleTv(additionalInformation);
        TextView textView = roomNotificationsContentBinding.rncFooter.rnfTxtPrivacyPolicy;
        ResortCommunicationSection resortCommunicationSection2 = item.getResortCommunicationSection();
        textView.setText(resortCommunicationSection2 != null ? resortCommunicationSection2.getPrivacyPolicy() : null);
        textView.setContentDescription("");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequiredNotificationsAdapter.setFooter$lambda$0$0(this.a, view);
            }
        });
        ExpandableView expandableView = roomNotificationsContentBinding.rncFooter.rnfRoomNotificationExpandable;
        expandableView.p(additionalInformation, R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(expandableView.getContext(), R.color.disney_blue), holder.getContentView(), requiredNotificationsAdapter.expandedCollapsedAccessibilityDelegate);
        expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.e
            public final void a(ExpandableView expandableView2, boolean z) {
                RequiredNotificationsAdapter.setFooter$lambda$1$0(this.a, expandableView2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFooter$lambda$0$0(RequiredNotificationsAdapter requiredNotificationsAdapter, View view) {
        RequiredNotificationsListener requiredNotificationsListener = requiredNotificationsAdapter.listener;
        if (requiredNotificationsListener == null || requiredNotificationsListener == null) {
            return;
        }
        requiredNotificationsListener.onPrivacyPolicyTap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFooter$lambda$1$0(RequiredNotificationsAdapter requiredNotificationsAdapter, ExpandableView expandableView, boolean z) {
        requiredNotificationsAdapter.expandedCollapsedAccessibilityDelegate.setExpanded(!z);
    }

    private final void setMobile(final RoomNotificationsContentBinding roomNotificationsContentBinding, final RequiredViewModel item, final RequiredNotificationsAdapter requiredNotificationsAdapter, final RequiredRoomNotificationsViewHolder holder) {
        final LabelTextFieldWithCheckbox labelTextFieldWithCheckbox = roomNotificationsContentBinding.rncTextFieldMobile;
        ResortCommunicationSection resortCommunicationSection = item.getResortCommunicationSection();
        labelTextFieldWithCheckbox.setFloatingLabel(resortCommunicationSection != null ? resortCommunicationSection.getPhonePlaceHolder() : null);
        labelTextFieldWithCheckbox.addFocusChangeListener(new LabelTextFieldWithCheckbox.FocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.f
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.FocusChangeListener
            public final void onFocusChanged(boolean z) {
                RequiredNotificationsAdapter.setMobile$lambda$0$0(this.a, roomNotificationsContentBinding, labelTextFieldWithCheckbox, item, z);
            }
        });
        labelTextFieldWithCheckbox.addTextWatcher(new LabelTextFieldWithCheckbox.TextChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.g
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.TextChangeListener
            public final void onTextChanged(String str) {
                RequiredNotificationsAdapter.setMobile$lambda$0$1(this.a, holder, roomNotificationsContentBinding, labelTextFieldWithCheckbox, str);
            }
        });
        labelTextFieldWithCheckbox.addCheckboxChangeListener(new LabelTextFieldWithCheckbox.CheckboxChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.h
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.CheckboxChangeListener
            public final void onCheckedChanged(boolean z) {
                RequiredNotificationsAdapter.setMobile$lambda$0$2(this.a, holder, item, z);
            }
        });
        labelTextFieldWithCheckbox.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return RequiredNotificationsAdapter.setMobile$lambda$0$3(this.a, textView, i, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMobile$lambda$0$0(RequiredNotificationsAdapter requiredNotificationsAdapter, RoomNotificationsContentBinding roomNotificationsContentBinding, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, RequiredViewModel requiredViewModel, boolean z) {
        RequiredNotificationsListener requiredNotificationsListener = requiredNotificationsAdapter.listener;
        if (requiredNotificationsListener == null || z || requiredNotificationsListener == null) {
            return;
        }
        requiredNotificationsListener.mobileTextFieldLostFocus(roomNotificationsContentBinding.rncTextFieldEmail, labelTextFieldWithCheckbox, requiredViewModel.getResortCommunicationSection());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMobile$lambda$0$1(RequiredNotificationsAdapter requiredNotificationsAdapter, RequiredRoomNotificationsViewHolder requiredRoomNotificationsViewHolder, RoomNotificationsContentBinding roomNotificationsContentBinding, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, String str) {
        requiredNotificationsAdapter.saveMobileNumberOnViewModel(requiredRoomNotificationsViewHolder);
        RequiredNotificationsListener requiredNotificationsListener = requiredNotificationsAdapter.listener;
        if (requiredNotificationsListener == null || requiredNotificationsListener == null) {
            return;
        }
        requiredNotificationsListener.validateForm(roomNotificationsContentBinding.rncTextFieldEmail, labelTextFieldWithCheckbox);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMobile$lambda$0$2(RequiredNotificationsAdapter requiredNotificationsAdapter, RequiredRoomNotificationsViewHolder requiredRoomNotificationsViewHolder, RequiredViewModel requiredViewModel, boolean z) {
        if (requiredNotificationsAdapter.listener == null || z) {
            return;
        }
        requiredNotificationsAdapter.saveMobileNumberOnViewModel(requiredRoomNotificationsViewHolder);
        ResortCommunicationSection resortCommunicationSection = requiredViewModel.getResortCommunicationSection();
        if (resortCommunicationSection != null) {
            requiredNotificationsAdapter.validateNotificationMobileEntry(requiredRoomNotificationsViewHolder, resortCommunicationSection);
        }
        RequiredNotificationsListener requiredNotificationsListener = requiredNotificationsAdapter.listener;
        if (requiredNotificationsListener != null) {
            requiredNotificationsListener.onCheckboxUnchecked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setMobile$lambda$0$3(RequiredNotificationsAdapter requiredNotificationsAdapter, TextView textView, int i, KeyEvent keyEvent) {
        RequiredNotificationsListener requiredNotificationsListener = requiredNotificationsAdapter.listener;
        if (requiredNotificationsListener == null || i != 6 || requiredNotificationsListener == null) {
            return false;
        }
        requiredNotificationsListener.clearFocusAndHideKeyboardOnDoneAction();
        return false;
    }

    private final void validateNotificationEmailEntry(RequiredRoomNotificationsViewHolder holder, ResortCommunicationSection resortCommunicationSection) {
        RequiredNotificationsListener requiredNotificationsListener = this.listener;
        if (requiredNotificationsListener == null || requiredNotificationsListener == null) {
            return;
        }
        requiredNotificationsListener.validateNotificationEmailEntry(holder.getBinding().rncContent.rncTextFieldEmail, holder.getBinding().rncContent.rncTextFieldMobile, resortCommunicationSection);
    }

    private final void validateNotificationMobileEntry(RequiredRoomNotificationsViewHolder holder, ResortCommunicationSection resortCommunicationSection) {
        RequiredNotificationsListener requiredNotificationsListener = this.listener;
        if (requiredNotificationsListener == null || requiredNotificationsListener == null) {
            return;
        }
        requiredNotificationsListener.validateNotificationMobileEntry(holder.getBinding().rncContent.rncTextFieldEmail, holder.getBinding().rncContent.rncTextFieldMobile, resortCommunicationSection);
    }

    @Nullable
    public final String getEmailNotification() {
        RequiredViewModel requiredViewModel = this.requiredViewModel;
        if (requiredViewModel == null || requiredViewModel == null) {
            return null;
        }
        return requiredViewModel.getEmailNotification();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public int getKey() {
        return 1;
    }

    @Nullable
    public final String getMobileNotification() {
        RequiredViewModel requiredViewModel = this.requiredViewModel;
        if (requiredViewModel == null || requiredViewModel == null) {
            return null;
        }
        return requiredViewModel.getMobileNotification();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel");
        RequiredViewModel requiredViewModel = (RequiredViewModel) item;
        this.requiredViewModel = requiredViewModel;
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredRoomNotificationsViewHolder");
        RequiredRoomNotificationsViewHolder requiredRoomNotificationsViewHolder = (RequiredRoomNotificationsViewHolder) holder;
        this.holder = requiredRoomNotificationsViewHolder;
        requiredRoomNotificationsViewHolder.setNotificationsTitle(requiredViewModel.getNotificationsTitle());
        requiredRoomNotificationsViewHolder.setNotificationsDescription(requiredViewModel.getNotificationsDescription());
        requiredRoomNotificationsViewHolder.setNotificationsTermsAndConditions(requiredViewModel.getNotificationsTermsConditions());
        OlciViewModel olciViewModel = (OlciViewModel) item;
        requiredRoomNotificationsViewHolder.setEmailText(olciViewModel.getEmailNotification());
        requiredRoomNotificationsViewHolder.setMobileText(olciViewModel.getMobileNotification());
        setContent(requiredRoomNotificationsViewHolder, requiredViewModel);
        ResortCommunicationSection resortCommunicationSection = requiredViewModel.getResortCommunicationSection();
        if (resortCommunicationSection != null) {
            String emailNotification = olciViewModel.getEmailNotification();
            if (emailNotification != null && emailNotification.length() != 0) {
                validateNotificationEmailEntry(requiredRoomNotificationsViewHolder, resortCommunicationSection);
            }
            String mobileNotification = olciViewModel.getMobileNotification();
            if (mobileNotification == null || mobileNotification.length() == 0) {
                return;
            }
            validateNotificationMobileEntry(requiredRoomNotificationsViewHolder, resortCommunicationSection);
        }
    }

    public final void setListener(@Nullable RequiredNotificationsListener listener) {
        this.listener = listener;
    }

    public final void setNotificationEmail(@Nullable String profileEmail) {
        RequiredViewModel requiredViewModel = this.requiredViewModel;
        if (requiredViewModel != null) {
            if (requiredViewModel != null) {
                requiredViewModel.setEmailNotification(profileEmail);
            }
            RequiredRoomNotificationsViewHolder requiredRoomNotificationsViewHolder = this.holder;
            if (requiredRoomNotificationsViewHolder != null) {
                RequiredViewModel requiredViewModel2 = this.requiredViewModel;
                requiredRoomNotificationsViewHolder.setEmailText(requiredViewModel2 != null ? requiredViewModel2.getEmailNotification() : null);
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    @NotNull
    public RequiredRoomNotificationsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RequiredRoomNotificationsBinding requiredRoomNotificationsBindingInflate = RequiredRoomNotificationsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(requiredRoomNotificationsBindingInflate, "inflate(...)");
        return new RequiredRoomNotificationsViewHolder(this, requiredRoomNotificationsBindingInflate);
    }
}
