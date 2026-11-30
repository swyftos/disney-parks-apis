package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeViewHolder;
import com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0005&'()*B%\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001fR$\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedFriendToCreateViewType;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;", "onValidationListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;", "friendProvider", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormType;", "formType", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormType;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormViewHolder;Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedFriendToCreateViewType;)V", "", "isValid", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "fieldsWithErrors", "onFormValidation", "(ZLjava/util/List;)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormType;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "managedGuestForm", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "getManagedGuestForm", "()Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "ManagedGuestFormType", "ManagedGuestOnValidationListener", "FriendProvider", "ManagedGuestFormViewHolder", "ManagedFriendToCreateViewType", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManagedGuestFormAdapter implements com.disney.wdpro.commons.adapter.c<ManagedGuestFormViewHolder, ManagedFriendToCreateViewType>, ManagedGuestForm.OnFormValidationListener {

    @NotNull
    private ManagedGuestFormType formType;

    @Nullable
    private FriendProvider friendProvider;
    private ManagedGuestForm managedGuestForm;

    @Nullable
    private ManagedGuestOnValidationListener onValidationListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;", "", "provideFriendsToManagedGuestForm", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lkotlin/collections/ArrayList;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface FriendProvider {
        @NotNull
        ArrayList<UIPerson> provideFriendsToManagedGuestForm();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedFriendToCreateViewType;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "getUiManagedFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "setUiManagedFriend", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ManagedFriendToCreateViewType extends FadeRecyclerViewType {

        @Nullable
        private UIManagedFriend uiManagedFriend;

        public ManagedFriendToCreateViewType(@Nullable UIManagedFriend uIManagedFriend) {
            super(RecyclerViewConstants.ADD_MANAGED_GUEST_VIEW_TYPE);
            this.uiManagedFriend = uIManagedFriend;
        }

        @Nullable
        public final UIManagedFriend getUiManagedFriend() {
            return this.uiManagedFriend;
        }

        public final void setUiManagedFriend(@Nullable UIManagedFriend uIManagedFriend) {
            this.uiManagedFriend = uIManagedFriend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormType;", "", "<init>", "(Ljava/lang/String;I)V", "ALL_AGES", "CHILD_ONLY", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ManagedGuestFormType {
        ALL_AGES,
        CHILD_ONLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ManagedGuestFormType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestFormViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "layoutResId", "", "parent", "Landroid/view/ViewGroup;", "validationListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter;ILandroid/view/ViewGroup;Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;)V", "managedGuestForm", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "getManagedGuestForm", "()Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ManagedGuestFormViewHolder extends FadeViewHolder {

        @NotNull
        private final ManagedGuestForm managedGuestForm;
        final /* synthetic */ ManagedGuestFormAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ManagedGuestFormViewHolder(ManagedGuestFormAdapter managedGuestFormAdapter, @NotNull int i, @Nullable ViewGroup viewGroup, ManagedGuestForm.OnFormValidationListener onFormValidationListener) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = managedGuestFormAdapter;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            super(viewInflate);
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm");
            ManagedGuestForm managedGuestForm = (ManagedGuestForm) view;
            this.managedGuestForm = managedGuestForm;
            managedGuestForm.setOnFormValidationListener(onFormValidationListener);
            FriendProvider friendProvider = managedGuestFormAdapter.friendProvider;
            managedGuestForm.updateAutoCompleteFromFriends(friendProvider != null ? friendProvider.provideFriendsToManagedGuestForm() : null);
        }

        @NotNull
        public final ManagedGuestForm getManagedGuestForm() {
            return this.managedGuestForm;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;", "", "onFormValidationListener", "", "isValid", "", "fieldsWithErrors", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ManagedGuestOnValidationListener {
        void onFormValidationListener(boolean isValid, @NotNull List<? extends AbstractFloatLabelTextField> fieldsWithErrors);
    }

    public ManagedGuestFormAdapter(@Nullable ManagedGuestOnValidationListener managedGuestOnValidationListener, @Nullable FriendProvider friendProvider, @NotNull ManagedGuestFormType managedGuestFormType) {
        Intrinsics.checkNotNullParameter(managedGuestFormType, "formType");
        this.onValidationListener = managedGuestOnValidationListener;
        this.friendProvider = friendProvider;
        this.formType = managedGuestFormType;
    }

    @NotNull
    public final ManagedGuestForm getManagedGuestForm() {
        ManagedGuestForm managedGuestForm = this.managedGuestForm;
        if (managedGuestForm != null) {
            return managedGuestForm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("managedGuestForm");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm.OnFormValidationListener
    public void onFormValidation(boolean isValid, @NotNull List<? extends AbstractFloatLabelTextField> fieldsWithErrors) {
        Intrinsics.checkNotNullParameter(fieldsWithErrors, "fieldsWithErrors");
        ManagedGuestOnValidationListener managedGuestOnValidationListener = this.onValidationListener;
        if (managedGuestOnValidationListener != null) {
            managedGuestOnValidationListener.onFormValidationListener(isValid, fieldsWithErrors);
        }
    }

    @NotNull
    public ManagedGuestFormViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.formType == ManagedGuestFormType.CHILD_ONLY ? new ManagedGuestFormViewHolder(this, R.layout.item_form_add_child_guest, parent, this) : new ManagedGuestFormViewHolder(this, R.layout.item_form_add_guest, parent, this);
    }

    public void onBindViewHolder(@NotNull ManagedGuestFormViewHolder holder, @NotNull ManagedFriendToCreateViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ManagedGuestForm managedGuestForm = holder.getManagedGuestForm();
        UIManagedFriend uiManagedFriend = item.getUiManagedFriend();
        if (uiManagedFriend != null) {
            managedGuestForm.setFormInformation(uiManagedFriend);
        }
        FriendProvider friendProvider = this.friendProvider;
        managedGuestForm.updateAutoCompleteFromFriends(friendProvider != null ? friendProvider.provideFriendsToManagedGuestForm() : null);
        this.managedGuestForm = managedGuestForm;
        holder.changeFade(item.getFade());
    }

    public /* synthetic */ ManagedGuestFormAdapter(ManagedGuestOnValidationListener managedGuestOnValidationListener, FriendProvider friendProvider, ManagedGuestFormType managedGuestFormType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(managedGuestOnValidationListener, friendProvider, (i & 4) != 0 ? ManagedGuestFormType.ALL_AGES : managedGuestFormType);
    }
}
