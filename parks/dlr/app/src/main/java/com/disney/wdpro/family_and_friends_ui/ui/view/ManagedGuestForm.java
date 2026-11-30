package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.PersonAutoCompleteListAdapter;
import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.util.DateUtils;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DatePickerTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.PickerTextField;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0087\u0001\u0088\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b#\u0010\u0019J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u000eJ\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010!J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u000eJ\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\u000eJ\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020.04H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\n2\u0006\u0010*\u001a\u00020'H\u0002¢\u0006\u0004\b7\u0010,J7\u0010?\u001a\u00020\n2\u0006\u00108\u001a\u00020.2\u0016\u0010<\u001a\u0012\u0012\u0004\u0012\u00020:09j\b\u0012\u0004\u0012\u00020:`;2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010C\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bC\u0010DJ)\u0010E\u001a\u00020\n2\u001a\u0010<\u001a\u0016\u0012\u0004\u0012\u00020:\u0018\u000109j\n\u0012\u0004\u0012\u00020:\u0018\u0001`;¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020:¢\u0006\u0004\bH\u0010IJ!\u0010M\u001a\u00020L2\b\u0010J\u001a\u0004\u0018\u00010\u00162\b\u0010K\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bM\u0010NR\"\u0010O\u001a\u00020\u000f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010WR\"\u0010`\u001a\u00020\u000f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b`\u0010P\u001a\u0004\ba\u0010R\"\u0004\bb\u0010TR\"\u0010c\u001a\u00020\u000f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bc\u0010P\u001a\u0004\bd\u0010R\"\u0004\be\u0010TR\"\u0010g\u001a\u00020f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010WR\u0016\u0010n\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010uR \u0010x\u001a\b\u0012\u0004\u0012\u00020.0w8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R$\u0010~\u001a\u0012\u0012\u0004\u0012\u00020.\u0012\b\u0012\u00060}R\u00020\u00000|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0085\u0001R\u0013\u0010\u0086\u0001\u001a\u00020'8F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010)¨\u0006\u0089\u0001"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "init", "(Landroid/util/AttributeSet;)V", "initFieldsToValidate", "()V", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/StringPickerTextField;", "picker", "entriesResId", "accessibleEntriesResId", "titleResId", "loadPickerContent", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/StringPickerTextField;III)V", "", "selectedAge", "onAgeChange", "(Ljava/lang/String;)V", "year", "monthOfYear", "dayOfMonth", "onBirthDateChanged", "(III)V", "selectedOption", "onInviteChanged", "(I)V", "selectedEntry", "shouldBirthDayBeRequired", "handleBirthDayIsRequiredAdult", "ageEntered", "handleBirthDayIsRequiredNonAdult", "", "shouldShowEmailField", "()Z", "show", "showEmailField", "(Z)V", "setFirstNameEmailHint", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "field", "addFieldToValidate", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;)V", "removeFieldToValidate", "notifyValidationLister", "", "filterFieldsWithErrors", "()Ljava/util/List;", "showInviteGuestRadioGroup", "textField", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lkotlin/collections/ArrayList;", "friendsList", "Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter$FilterType;", "filterType", "setAutoComplete", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;Ljava/util/ArrayList;Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter$FilterType;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;", "validationListener", "setOnFormValidationListener", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;)V", "updateAutoCompleteFromFriends", "(Ljava/util/ArrayList;)V", "uiPerson", "setFormInformation", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;)V", "xid", DeepLinkFamilyAndFriends.GUID, "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "getUIManagedFriendFromForm", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "titlePicker", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/StringPickerTextField;", "getTitlePicker", "()Lcom/disney/wdpro/family_and_friends_ui/ui/view/StringPickerTextField;", "setTitlePicker", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/StringPickerTextField;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAutoCompleteFloatLabelTextField;", "firstName", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAutoCompleteFloatLabelTextField;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "middleInitial", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "getMiddleInitial", "()Lcom/disney/wdpro/support/input/FloatLabelTextField;", "setMiddleInitial", "(Lcom/disney/wdpro/support/input/FloatLabelTextField;)V", "lastName", "suffixPicker", "getSuffixPicker", "setSuffixPicker", "agePicker", "getAgePicker", "setAgePicker", "Lcom/disney/wdpro/support/input/DatePickerTextField;", "birthdayPicker", "Lcom/disney/wdpro/support/input/DatePickerTextField;", "getBirthdayPicker", "()Lcom/disney/wdpro/support/input/DatePickerTextField;", "setBirthdayPicker", "(Lcom/disney/wdpro/support/input/DatePickerTextField;)V", Scopes.EMAIL, "inviteGuestMainContainer", "Landroid/widget/LinearLayout;", "Landroid/widget/RadioGroup;", "inviteGuestRadioGroup", "Landroid/widget/RadioGroup;", "Landroid/widget/TextView;", "guestManageThisGuestText", "Landroid/widget/TextView;", "emailInvitationCaption", "", "fieldsToValidate", "Ljava/util/Set;", "getFieldsToValidate", "()Ljava/util/Set;", "", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$GuestFormChangeListener;", "formChangeListenersMap", "Ljava/util/Map;", "Lcom/disney/wdpro/support/input/validation/b;", "birthdayEmptyValidator", "Lcom/disney/wdpro/support/input/validation/b;", "editMode", "Z", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;", "isFormValid", "GuestFormChangeListener", "OnFormValidationListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nManagedGuestForm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManagedGuestForm.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,463:1\n1869#2,2:464\n1869#2,2:467\n774#2:469\n865#2,2:470\n1#3:466\n*S KotlinDebug\n*F\n+ 1 ManagedGuestForm.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm\n*L\n82#1:464,2\n259#1:467,2\n421#1:469\n421#1:470,2\n*E\n"})
public class ManagedGuestForm extends LinearLayout {
    protected StringPickerTextField agePicker;

    @NotNull
    private final com.disney.wdpro.support.input.validation.b birthdayEmptyValidator;
    protected DatePickerTextField birthdayPicker;
    private boolean editMode;
    private GlueTextAutoCompleteFloatLabelTextField email;
    private TextView emailInvitationCaption;

    @NotNull
    private final Set<AbstractFloatLabelTextField> fieldsToValidate;
    private GlueTextAutoCompleteFloatLabelTextField firstName;

    @NotNull
    private final Map<AbstractFloatLabelTextField, GuestFormChangeListener> formChangeListenersMap;
    private TextView guestManageThisGuestText;
    private LinearLayout inviteGuestMainContainer;
    private RadioGroup inviteGuestRadioGroup;
    private GlueTextAutoCompleteFloatLabelTextField lastName;
    protected FloatLabelTextField middleInitial;
    protected StringPickerTextField suffixPicker;
    protected StringPickerTextField titlePicker;

    @Nullable
    private OnFormValidationListener validationListener;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$GuestFormChangeListener;", "Landroid/text/TextWatcher;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;)V", "beforeTextChanged", "", "s", "", TtmlNode.START, "", "count", TtmlNode.ANNOTATION_POSITION_AFTER, "onTextChanged", TtmlNode.ANNOTATION_POSITION_BEFORE, "afterTextChanged", "Landroid/text/Editable;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GuestFormChangeListener implements TextWatcher {
        public GuestFormChangeListener() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkNotNullParameter(s, "s");
            ManagedGuestForm.this.notifyValidationLister();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;", "", "onFormValidation", "", "isValid", "", "floatLabelTextFields", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnFormValidationListener {
        void onFormValidation(boolean isValid, @NotNull List<? extends AbstractFloatLabelTextField> floatLabelTextFields);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ManagedGuestForm(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void addFieldToValidate(AbstractFloatLabelTextField field) {
        this.fieldsToValidate.add(field);
        if (!this.formChangeListenersMap.containsKey(field)) {
            this.formChangeListenersMap.put(field, new GuestFormChangeListener());
        }
        field.getEditText().addTextChangedListener(this.formChangeListenersMap.get(field));
        notifyValidationLister();
    }

    private final List<AbstractFloatLabelTextField> filterFieldsWithErrors() {
        Set<AbstractFloatLabelTextField> set = this.fieldsToValidate;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!((AbstractFloatLabelTextField) obj).isValid()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void handleBirthDayIsRequiredAdult() {
        getBirthdayPicker().setLabel(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_birthday_hint, new String[0]));
        getBirthdayPicker().getValidators().remove(this.birthdayEmptyValidator);
        removeFieldToValidate(getBirthdayPicker());
        TextView textView = this.guestManageThisGuestText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestManageThisGuestText");
            textView = null;
        }
        textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_manage_plans_messaging, new String[0]));
        if (this.editMode) {
            return;
        }
        showInviteGuestRadioGroup(true);
        showEmailField(shouldShowEmailField());
    }

    private final void handleBirthDayIsRequiredNonAdult(int ageEntered) {
        getBirthdayPicker().setLabel(ProfileGlueTextUtilsKt.asRequiredLabel(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_birthday_required_hint, new String[0])));
        if (!getBirthdayPicker().getValidators().contains(this.birthdayEmptyValidator)) {
            getBirthdayPicker().addValidator(this.birthdayEmptyValidator);
        }
        addFieldToValidate(getBirthdayPicker());
        AbstractFloatLabelTextField abstractFloatLabelTextField = null;
        if (ageEntered >= 13) {
            AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.guestManageThisGuestText;
            if (abstractFloatLabelTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestManageThisGuestText");
            } else {
                abstractFloatLabelTextField = abstractFloatLabelTextField2;
            }
            abstractFloatLabelTextField.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_manage_plans_messaging, new String[0]));
            if (this.editMode) {
                return;
            }
            showInviteGuestRadioGroup(true);
            showEmailField(shouldShowEmailField());
            return;
        }
        TextView textView = this.guestManageThisGuestText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestManageThisGuestText");
            textView = null;
        }
        textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_you_have_to_manage_the_guest, new String[0]));
        showInviteGuestRadioGroup(false);
        showEmailField(false);
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.email;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
        } else {
            abstractFloatLabelTextField = abstractFloatLabelTextField3;
        }
        removeFieldToValidate(abstractFloatLabelTextField);
    }

    private final void init(AttributeSet attrs) {
        LayoutInflater.from(getContext()).inflate(R.layout.form_add_guest, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ManagedGuestForm, 0, 0);
        this.editMode = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ManagedGuestForm_editMode, false);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$3(ManagedGuestForm managedGuestForm, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        managedGuestForm.onAgeChange((String) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$7(ManagedGuestForm managedGuestForm, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        managedGuestForm.onInviteChanged(i);
    }

    private final void initFieldsToValidate() {
        Set<AbstractFloatLabelTextField> set = this.fieldsToValidate;
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.firstName;
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField = null;
        }
        set.add(abstractFloatLabelTextField);
        this.fieldsToValidate.add(getMiddleInitial());
        Set<AbstractFloatLabelTextField> set2 = this.fieldsToValidate;
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.lastName;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastName");
        } else {
            abstractFloatLabelTextField2 = abstractFloatLabelTextField3;
        }
        set2.add(abstractFloatLabelTextField2);
        this.fieldsToValidate.add(getAgePicker());
        this.fieldsToValidate.add(getBirthdayPicker());
        if (this.editMode) {
            this.fieldsToValidate.add(getTitlePicker());
            this.fieldsToValidate.add(getSuffixPicker());
        }
        Iterator<T> it = this.fieldsToValidate.iterator();
        while (it.hasNext()) {
            ((AbstractFloatLabelTextField) it.next()).getEditText().addTextChangedListener(new GuestFormChangeListener());
        }
    }

    private final void loadPickerContent(StringPickerTextField picker, int entriesResId, int accessibleEntriesResId, int titleResId) {
        ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), titleResId, new String[0]);
        picker.loadContent(getResources().getStringArray(entriesResId), getResources().getStringArray(accessibleEntriesResId), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), titleResId, new String[0]), getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyValidationLister() {
        OnFormValidationListener onFormValidationListener = this.validationListener;
        if (onFormValidationListener != null) {
            onFormValidationListener.onFormValidation(isFormValid(), filterFieldsWithErrors());
        }
    }

    private final void onAgeChange(String selectedAge) {
        shouldBirthDayBeRequired(selectedAge);
        String text = getBirthdayPicker().getText();
        if (text == null || text.length() == 0) {
            return;
        }
        String text2 = getBirthdayPicker().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String strCalculateBirthdayFromAge = FriendUtils.calculateBirthdayFromAge(selectedAge, text2, "MMMM dd, yyyy");
        getBirthdayPicker().getEditText().setText(strCalculateBirthdayFromAge);
        getBirthdayPicker().setDefaultDate(FriendUtils.getCalendarFromDatePickerString(strCalculateBirthdayFromAge, "MMMM dd, yyyy"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBirthDateChanged(int year, int monthOfYear, int dayOfMonth) {
        Locale locale = Locale.US;
        Calendar calendar = Calendar.getInstance(locale);
        calendar.setTime(x.v());
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.set(1, year);
        calendar2.set(2, monthOfYear);
        calendar2.set(5, dayOfMonth);
        Intrinsics.checkNotNull(calendar2);
        Intrinsics.checkNotNull(calendar);
        int diffYears = DateUtils.getDiffYears(calendar2, calendar);
        if (diffYears >= 0) {
            getAgePicker().setSelectedEntry(FriendUtils.convertAgeToString(diffYears));
            shouldBirthDayBeRequired((String) getAgePicker().getSelectedEntry());
            return;
        }
        AbstractFloatLabelTextField abstractFloatLabelTextField = null;
        getAgePicker().setText((String) null);
        getBirthdayPicker().setText((String) null);
        FloatLabelTextField floatLabelTextField = this.email;
        if (floatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            floatLabelTextField = null;
        }
        if (floatLabelTextField.getVisibility() != 0) {
            notifyValidationLister();
            return;
        }
        showEmailField(false);
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.email;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
        } else {
            abstractFloatLabelTextField = abstractFloatLabelTextField2;
        }
        removeFieldToValidate(abstractFloatLabelTextField);
        showInviteGuestRadioGroup(false);
    }

    private final void onInviteChanged(int selectedOption) {
        AbstractFloatLabelTextField abstractFloatLabelTextField = null;
        if (selectedOption != R.id.guest_invite_guest_option) {
            showEmailField(false);
            AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.email;
            if (abstractFloatLabelTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            } else {
                abstractFloatLabelTextField = abstractFloatLabelTextField2;
            }
            removeFieldToValidate(abstractFloatLabelTextField);
            return;
        }
        showEmailField(true);
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.email;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField3 = null;
        }
        addFieldToValidate(abstractFloatLabelTextField3);
        Set<AbstractFloatLabelTextField> set = this.fieldsToValidate;
        AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.email;
        if (abstractFloatLabelTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
        } else {
            abstractFloatLabelTextField = abstractFloatLabelTextField4;
        }
        set.add(abstractFloatLabelTextField);
    }

    private final void removeFieldToValidate(AbstractFloatLabelTextField field) {
        this.fieldsToValidate.remove(field);
        field.getEditText().removeTextChangedListener(this.formChangeListenersMap.get(field));
        this.formChangeListenersMap.remove(field);
        notifyValidationLister();
    }

    private final void setAutoComplete(AbstractFloatLabelTextField textField, ArrayList<UIPerson> friendsList, PersonAutoCompleteListAdapter.FilterType filterType) {
        final AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textField.getEditText();
        if (autoCompleteTextView != null) {
            Context context = autoCompleteTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PersonAutoCompleteListAdapter personAutoCompleteListAdapter = new PersonAutoCompleteListAdapter(context, friendsList, filterType);
            personAutoCompleteListAdapter.setClickListener(new PersonAutoCompleteListAdapter.ClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm$setAutoComplete$1$1$1
                @Override // com.disney.wdpro.family_and_friends_ui.adapter.PersonAutoCompleteListAdapter.ClickListener
                public void onAutoCompletePersonClick(UIPerson uiPerson) {
                    Intrinsics.checkNotNullParameter(uiPerson, "uiPerson");
                    this.this$0.setFormInformation(uiPerson);
                    autoCompleteTextView.dismissDropDown();
                }
            });
            autoCompleteTextView.setAdapter(personAutoCompleteListAdapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFirstNameEmailHint() {
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.email;
        AbstractFloatLabelTextField text = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField = null;
        }
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.firstName;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField2 = null;
        }
        if (abstractFloatLabelTextField2.validate()) {
            AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.firstName;
            if (abstractFloatLabelTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstName");
                abstractFloatLabelTextField3 = null;
            }
            String text2 = abstractFloatLabelTextField3.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            if (text2.length() > 0) {
                AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.firstName;
                if (abstractFloatLabelTextField4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("firstName");
                } else {
                    text = abstractFloatLabelTextField4;
                }
                text = text.getText();
            }
        }
        abstractFloatLabelTextField.setLabel(FriendUtils.getEmailHint(resources, text));
    }

    private final void shouldBirthDayBeRequired(String selectedEntry) {
        Intrinsics.checkNotNull(selectedEntry);
        int iConvertAgeToInt = FriendUtils.convertAgeToInt(selectedEntry);
        if (iConvertAgeToInt != 18) {
            getBirthdayPicker().setEmptyAllowed(false);
            handleBirthDayIsRequiredNonAdult(iConvertAgeToInt);
        } else {
            getBirthdayPicker().setEmptyAllowed(true);
            handleBirthDayIsRequiredAdult();
        }
        getBirthdayPicker().displayValidationStatus();
    }

    private final boolean shouldShowEmailField() {
        LinearLayout linearLayout = this.inviteGuestMainContainer;
        AbstractFloatLabelTextField abstractFloatLabelTextField = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteGuestMainContainer");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 0) {
            return false;
        }
        RadioGroup radioGroup = this.inviteGuestRadioGroup;
        if (radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteGuestRadioGroup");
            radioGroup = null;
        }
        if (radioGroup.getCheckedRadioButtonId() != R.id.guest_invite_guest_option) {
            return false;
        }
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.email;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
        } else {
            abstractFloatLabelTextField = abstractFloatLabelTextField2;
        }
        addFieldToValidate(abstractFloatLabelTextField);
        return true;
    }

    private final void showEmailField(boolean show) {
        setFirstNameEmailHint();
        FloatLabelTextField floatLabelTextField = this.email;
        if (floatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            floatLabelTextField = null;
        }
        floatLabelTextField.setVisibility(show ? 0 : 8);
        TextView textView = this.emailInvitationCaption;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emailInvitationCaption");
            textView = null;
        }
        textView.setVisibility(show ? 0 : 8);
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.email;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField = null;
        }
        abstractFloatLabelTextField.setText((String) null);
    }

    private final void showInviteGuestRadioGroup(boolean show) {
        TextView textView = this.guestManageThisGuestText;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestManageThisGuestText");
            textView = null;
        }
        textView.setVisibility(show ? 8 : 0);
        LinearLayout linearLayout2 = this.inviteGuestMainContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteGuestMainContainer");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(show ? 0 : 8);
    }

    @NotNull
    protected final StringPickerTextField getAgePicker() {
        StringPickerTextField stringPickerTextField = this.agePicker;
        if (stringPickerTextField != null) {
            return stringPickerTextField;
        }
        Intrinsics.throwUninitializedPropertyAccessException("agePicker");
        return null;
    }

    @NotNull
    protected final DatePickerTextField getBirthdayPicker() {
        DatePickerTextField datePickerTextField = this.birthdayPicker;
        if (datePickerTextField != null) {
            return datePickerTextField;
        }
        Intrinsics.throwUninitializedPropertyAccessException("birthdayPicker");
        return null;
    }

    @NotNull
    protected final Set<AbstractFloatLabelTextField> getFieldsToValidate() {
        return this.fieldsToValidate;
    }

    @NotNull
    protected final FloatLabelTextField getMiddleInitial() {
        FloatLabelTextField floatLabelTextField = this.middleInitial;
        if (floatLabelTextField != null) {
            return floatLabelTextField;
        }
        Intrinsics.throwUninitializedPropertyAccessException("middleInitial");
        return null;
    }

    @NotNull
    protected final StringPickerTextField getSuffixPicker() {
        StringPickerTextField stringPickerTextField = this.suffixPicker;
        if (stringPickerTextField != null) {
            return stringPickerTextField;
        }
        Intrinsics.throwUninitializedPropertyAccessException("suffixPicker");
        return null;
    }

    @NotNull
    protected final StringPickerTextField getTitlePicker() {
        StringPickerTextField stringPickerTextField = this.titlePicker;
        if (stringPickerTextField != null) {
            return stringPickerTextField;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titlePicker");
        return null;
    }

    @NotNull
    public final UIManagedFriend getUIManagedFriendFromForm(@Nullable String xid, @Nullable String guid) {
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.firstName;
        AbstractFloatLabelTextField text = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField = null;
        }
        String text2 = abstractFloatLabelTextField.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String string = StringsKt.trim(text2).toString();
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.lastName;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastName");
            abstractFloatLabelTextField2 = null;
        }
        String text3 = abstractFloatLabelTextField2.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        UIPerson.Builder builder = new UIPerson.Builder(string, StringsKt.trim(text3).toString(), false);
        builder.withTitle(getTitlePicker().getText());
        builder.withMiddleName(getMiddleInitial().getText());
        builder.withSuffix(getSuffixPicker().getText());
        if (xid == null || xid.length() == 0) {
            xid = null;
        }
        UIFriend.Builder builder2 = new UIFriend.Builder(builder, xid);
        String text4 = getAgePicker().getText();
        if (text4.length() == 0) {
            text4 = "-1";
        }
        Intrinsics.checkNotNullExpressionValue(text4, "ifEmpty(...)");
        builder2.withAge(FriendUtils.convertAgeToInt(text4));
        builder2.withDateOfBirth(getBirthdayPicker().getText());
        if (guid == null || guid.length() == 0) {
            guid = null;
        }
        UIManagedFriend.Builder builder3 = new UIManagedFriend.Builder(builder2, guid);
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.email;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField3 = null;
        }
        String text5 = abstractFloatLabelTextField3.getText();
        if (text5 != null && text5.length() != 0) {
            AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.email;
            if (abstractFloatLabelTextField4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            } else {
                text = abstractFloatLabelTextField4;
            }
            text = text.getText();
        }
        builder3.withEmail(text);
        return builder3.build();
    }

    public final boolean isFormValid() {
        for (AbstractFloatLabelTextField abstractFloatLabelTextField : this.fieldsToValidate) {
            if (!abstractFloatLabelTextField.isEmptyAllowed()) {
                String text = abstractFloatLabelTextField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    return false;
                }
            }
            if (!abstractFloatLabelTextField.validate()) {
                return false;
            }
        }
        return true;
    }

    protected final void setAgePicker(@NotNull StringPickerTextField stringPickerTextField) {
        Intrinsics.checkNotNullParameter(stringPickerTextField, "<set-?>");
        this.agePicker = stringPickerTextField;
    }

    protected final void setBirthdayPicker(@NotNull DatePickerTextField datePickerTextField) {
        Intrinsics.checkNotNullParameter(datePickerTextField, "<set-?>");
        this.birthdayPicker = datePickerTextField;
    }

    public final void setFormInformation(@NotNull UIPerson uiPerson) {
        UIManagedFriend uIManagedFriend;
        String email;
        Intrinsics.checkNotNullParameter(uiPerson, "uiPerson");
        getTitlePicker().setSelectedEntry(uiPerson.getTitle());
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.firstName;
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField = null;
        }
        abstractFloatLabelTextField.setText(uiPerson.getFirstName());
        getMiddleInitial().setText(uiPerson.getMiddleName());
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.lastName;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastName");
            abstractFloatLabelTextField3 = null;
        }
        abstractFloatLabelTextField3.setText(uiPerson.getLastName());
        getSuffixPicker().setSelectedEntry(uiPerson.getSuffix());
        AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.email;
        if (abstractFloatLabelTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField4 = null;
        }
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        abstractFloatLabelTextField4.setLabel(FriendUtils.getEmailHint(resources, uiPerson.getFirstName()));
        TextView textView = this.emailInvitationCaption;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emailInvitationCaption");
            textView = null;
        }
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        textView.setText(FriendUtils.getEmailInvitationCaption(resources2));
        if (uiPerson instanceof UIFriend) {
            UIFriend uIFriend = (UIFriend) uiPerson;
            int age = uIFriend.getAge();
            if (age >= 0) {
                getAgePicker().setSelectedEntry(FriendUtils.convertAgeToString(age));
                shouldBirthDayBeRequired((String) getAgePicker().getSelectedEntry());
            } else {
                getAgePicker().setText((String) null);
            }
            String dateOfBirth = uIFriend.getDateOfBirth();
            if (dateOfBirth != null && dateOfBirth.length() != 0) {
                getBirthdayPicker().getEditText().setText(uIFriend.getDateOfBirth());
                DatePickerTextField birthdayPicker = getBirthdayPicker();
                String dateOfBirth2 = uIFriend.getDateOfBirth();
                Intrinsics.checkNotNull(dateOfBirth2);
                birthdayPicker.setDefaultDate(FriendUtils.getCalendarFromDatePickerString(dateOfBirth2, "MMMM dd, yyyy"));
            }
        }
        if (!(uiPerson instanceof UIManagedFriend) || (email = (uIManagedFriend = (UIManagedFriend) uiPerson).getEmail()) == null || email.length() == 0) {
            return;
        }
        ((RadioButton) findViewById(R.id.guest_invite_guest_option)).setChecked(true);
        AbstractFloatLabelTextField abstractFloatLabelTextField5 = this.email;
        if (abstractFloatLabelTextField5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
        } else {
            abstractFloatLabelTextField2 = abstractFloatLabelTextField5;
        }
        abstractFloatLabelTextField2.setText(uIManagedFriend.getEmail());
    }

    protected final void setMiddleInitial(@NotNull FloatLabelTextField floatLabelTextField) {
        Intrinsics.checkNotNullParameter(floatLabelTextField, "<set-?>");
        this.middleInitial = floatLabelTextField;
    }

    public final void setOnFormValidationListener(@Nullable OnFormValidationListener validationListener) {
        this.validationListener = validationListener;
    }

    protected final void setSuffixPicker(@NotNull StringPickerTextField stringPickerTextField) {
        Intrinsics.checkNotNullParameter(stringPickerTextField, "<set-?>");
        this.suffixPicker = stringPickerTextField;
    }

    protected final void setTitlePicker(@NotNull StringPickerTextField stringPickerTextField) {
        Intrinsics.checkNotNullParameter(stringPickerTextField, "<set-?>");
        this.titlePicker = stringPickerTextField;
    }

    public final void updateAutoCompleteFromFriends(@Nullable ArrayList<UIPerson> friendsList) {
        if (friendsList != null) {
            AbstractFloatLabelTextField abstractFloatLabelTextField = this.firstName;
            AbstractFloatLabelTextField abstractFloatLabelTextField2 = null;
            if (abstractFloatLabelTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstName");
                abstractFloatLabelTextField = null;
            }
            setAutoComplete(abstractFloatLabelTextField, friendsList, PersonAutoCompleteListAdapter.FilterType.FIRST_NAME);
            AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.lastName;
            if (abstractFloatLabelTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastName");
                abstractFloatLabelTextField3 = null;
            }
            setAutoComplete(abstractFloatLabelTextField3, friendsList, PersonAutoCompleteListAdapter.FilterType.LAST_NAME);
            AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.email;
            if (abstractFloatLabelTextField4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            } else {
                abstractFloatLabelTextField2 = abstractFloatLabelTextField4;
            }
            setAutoComplete(abstractFloatLabelTextField2, friendsList, PersonAutoCompleteListAdapter.FilterType.EMAIL);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ManagedGuestForm(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ManagedGuestForm(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.fieldsToValidate = new LinkedHashSet();
        this.formChangeListenersMap = new LinkedHashMap();
        this.birthdayEmptyValidator = new com.disney.wdpro.support.input.validation.b();
        init(attributeSet);
    }

    protected void init() {
        Object objFindViewById = findViewById(R.id.guest_title_picker);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        setTitlePicker((StringPickerTextField) objFindViewById);
        getTitlePicker().setEmptyAllowed(this.editMode);
        loadPickerContent(getTitlePicker(), R.array.titles, R.array.accessibility_titles, R.array.fnf_title_picker_title);
        AbstractFloatLabelTextField abstractFloatLabelTextFieldFindViewById = findViewById(R.id.guest_first_name);
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextFieldFindViewById, "findViewById(...)");
        AbstractFloatLabelTextField abstractFloatLabelTextField = (GlueTextAutoCompleteFloatLabelTextField) abstractFloatLabelTextFieldFindViewById;
        this.firstName = abstractFloatLabelTextField;
        TextView textView = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField = null;
        }
        abstractFloatLabelTextField.addFilter(new InputFilter.LengthFilter(getResources().getInteger(R.integer.max_length_firstname)));
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.firstName;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField2 = null;
        }
        FriendUtils.setMultipleErrorMessagesForFirstName(abstractFloatLabelTextField2);
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.firstName;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField3 = null;
        }
        abstractFloatLabelTextField3.setIsNotValidShownOnFocus(false);
        AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.firstName;
        if (abstractFloatLabelTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstName");
            abstractFloatLabelTextField4 = null;
        }
        abstractFloatLabelTextField4.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.setFirstNameEmailHint();
            }
        });
        View viewFindViewById = findViewById(R.id.guest_middle_initial);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setMiddleInitial((FloatLabelTextField) viewFindViewById);
        FloatLabelTextField middleInitial = getMiddleInitial();
        com.disney.wdpro.support.input.validation.d dVar = new com.disney.wdpro.support.input.validation.d(getContext().getString(R.string.regex_middle_name));
        dVar.setErrorMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_middle_name_error_msg, new String[0]));
        middleInitial.addValidator(dVar);
        getMiddleInitial().addFilter(new InputFilter.LengthFilter(getResources().getInteger(R.integer.max_length_middlename)));
        getMiddleInitial().setEmptyAllowed(true);
        AbstractFloatLabelTextField abstractFloatLabelTextFieldFindViewById2 = findViewById(R.id.guest_last_name);
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextFieldFindViewById2, "findViewById(...)");
        AbstractFloatLabelTextField abstractFloatLabelTextField5 = (GlueTextAutoCompleteFloatLabelTextField) abstractFloatLabelTextFieldFindViewById2;
        this.lastName = abstractFloatLabelTextField5;
        if (abstractFloatLabelTextField5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastName");
            abstractFloatLabelTextField5 = null;
        }
        abstractFloatLabelTextField5.addFilter(new InputFilter.LengthFilter(getResources().getInteger(R.integer.max_length_lastname)));
        AbstractFloatLabelTextField abstractFloatLabelTextField6 = this.lastName;
        if (abstractFloatLabelTextField6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastName");
            abstractFloatLabelTextField6 = null;
        }
        FriendUtils.setMultipleErrorMessagesForLastName(abstractFloatLabelTextField6);
        AbstractFloatLabelTextField abstractFloatLabelTextField7 = this.lastName;
        if (abstractFloatLabelTextField7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastName");
            abstractFloatLabelTextField7 = null;
        }
        abstractFloatLabelTextField7.setIsNotValidShownOnFocus(false);
        Object objFindViewById2 = findViewById(R.id.guest_suffix_picker);
        Intrinsics.checkNotNullExpressionValue(objFindViewById2, "findViewById(...)");
        setSuffixPicker((StringPickerTextField) objFindViewById2);
        getSuffixPicker().setEmptyAllowed(this.editMode);
        loadPickerContent(getSuffixPicker(), R.array.suffix, R.array.accessibility_suffix, R.array.fnf_guest_suffix_hint);
        Object objFindViewById3 = findViewById(R.id.guest_age_picker);
        Intrinsics.checkNotNullExpressionValue(objFindViewById3, "findViewById(...)");
        setAgePicker((StringPickerTextField) objFindViewById3);
        getAgePicker().addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.l
            public final void onSelectionChanged(Object obj) {
                ManagedGuestForm.init$lambda$3(this.a, obj);
            }
        });
        View viewFindViewById2 = findViewById(R.id.guest_birthday_picker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setBirthdayPicker((DatePickerTextField) viewFindViewById2);
        getBirthdayPicker().setIsNotValidShownOnFocus(true);
        getBirthdayPicker().setLabel(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_birthday_hint, new String[0]));
        DatePickerTextField birthdayPicker = getBirthdayPicker();
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar2.m(getBirthdayPicker().getLabel());
        dVar2.m(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_birthday_info, new String[0]));
        birthdayPicker.setContentDescription(dVar2.toString());
        getBirthdayPicker().setMaxDate(Calendar.getInstance(Locale.US));
        getBirthdayPicker().l(new DatePickerDialog.OnDateSetListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.m
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                this.a.onBirthDateChanged(i, i2, i3);
            }
        });
        View viewFindViewById3 = findViewById(R.id.guest_will_manage_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.guestManageThisGuestText = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.guest_invitation_main_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.inviteGuestMainContainer = (LinearLayout) viewFindViewById4;
        TextView textView2 = (TextView) findViewById(R.id.guest_invitation_radio_group_title);
        textView2.setContentDescription(new com.disney.wdpro.support.accessibility.d(textView2.getContext()).f(textView2.getText().toString()).toString());
        View viewFindViewById5 = findViewById(R.id.guest_invitation_radio_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        RadioGroup radioGroup = (RadioGroup) viewFindViewById5;
        this.inviteGuestRadioGroup = radioGroup;
        if (radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteGuestRadioGroup");
            radioGroup = null;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.n
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                ManagedGuestForm.init$lambda$7(this.a, radioGroup2, i);
            }
        });
        AbstractFloatLabelTextField abstractFloatLabelTextFieldFindViewById3 = findViewById(R.id.guest_invitation_email);
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextFieldFindViewById3, "findViewById(...)");
        AbstractFloatLabelTextField abstractFloatLabelTextField8 = (GlueTextAutoCompleteFloatLabelTextField) abstractFloatLabelTextFieldFindViewById3;
        this.email = abstractFloatLabelTextField8;
        if (abstractFloatLabelTextField8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField8 = null;
        }
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        abstractFloatLabelTextField8.setContentDescriptionPrefix(FriendUtils.getEmailHint(resources, null));
        AbstractFloatLabelTextField abstractFloatLabelTextField9 = this.email;
        if (abstractFloatLabelTextField9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField9 = null;
        }
        abstractFloatLabelTextField9.getEditText().setInputType(33);
        AbstractFloatLabelTextField abstractFloatLabelTextField10 = this.email;
        if (abstractFloatLabelTextField10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField10 = null;
        }
        abstractFloatLabelTextField10.addValidator(new com.disney.wdpro.support.input.validation.d(Patterns.EMAIL_ADDRESS.pattern()));
        AbstractFloatLabelTextField abstractFloatLabelTextField11 = this.email;
        if (abstractFloatLabelTextField11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField11 = null;
        }
        abstractFloatLabelTextField11.addValidator(new com.disney.wdpro.support.input.validation.b());
        AbstractFloatLabelTextField abstractFloatLabelTextField12 = this.email;
        if (abstractFloatLabelTextField12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
            abstractFloatLabelTextField12 = null;
        }
        abstractFloatLabelTextField12.getEditText().setImeOptions(6);
        View viewFindViewById6 = findViewById(R.id.email_invitation_caption);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById6;
        this.emailInvitationCaption = textView3;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emailInvitationCaption");
        } else {
            textView = textView3;
        }
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        textView.setText(FriendUtils.getEmailInvitationCaption(resources2));
        initFieldsToValidate();
    }

    public /* synthetic */ ManagedGuestForm(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
