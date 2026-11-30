package com.disney.wdpro.ma.orion.ui.pam.confirmation.adapter.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionLabelWithValue;
import com.disney.wdpro.ma.orion.ui.confirmation.views.OrionContactInfoDetailsView;
import com.disney.wdpro.ma.orion.ui.databinding.OrionContactInfoSectionBinding;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewHolder;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewType;)V", "Companion", "ContactInfoSectionViewHolder", "ContactInfoSectionViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamContactInfoSectionDelegateAdapter implements c<ContactInfoSectionViewHolder, ContactInfoSectionViewType> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.orion_contact_info_section_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionPamContactInfoSectionDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactInfoSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactInfoSectionBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactInfoSectionBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactInfoSectionBinding;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/views/OrionContactInfoDetailsView;", "detailsView", "Lcom/disney/wdpro/ma/orion/ui/confirmation/views/OrionContactInfoDetailsView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ContactInfoSectionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionContactInfoSectionBinding binding;

        @NotNull
        private final OrionContactInfoDetailsView detailsView;
        final /* synthetic */ OrionPamContactInfoSectionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContactInfoSectionViewHolder(@NotNull OrionPamContactInfoSectionDelegateAdapter orionPamContactInfoSectionDelegateAdapter, OrionContactInfoSectionBinding orionContactInfoSectionBinding) {
            super(orionContactInfoSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionContactInfoSectionBinding, "binding");
            this.this$0 = orionPamContactInfoSectionDelegateAdapter;
            this.binding = orionContactInfoSectionBinding;
            OrionContactInfoDetailsView orionContactInfoDetailsView = orionContactInfoSectionBinding.contactInfoDetailsView;
            Intrinsics.checkNotNullExpressionValue(orionContactInfoDetailsView, "contactInfoDetailsView");
            this.detailsView = orionContactInfoDetailsView;
        }

        public final void bind(@NotNull ContactInfoSectionViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            ViewMargins viewMargins = item.getViewMargins();
            Intrinsics.checkNotNull(resources);
            marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            ((RecyclerView.g0) this).itemView.setLayoutParams(marginLayoutParams);
            this.detailsView.setUpView(item.getEmail(), item.getPhone());
        }

        @NotNull
        public final OrionContactInfoSectionBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ContactInfoSectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionContactInfoSectionBinding orionContactInfoSectionBindingInflate = OrionContactInfoSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionContactInfoSectionBindingInflate, "inflate(...)");
        return new ContactInfoSectionViewHolder(this, orionContactInfoSectionBindingInflate);
    }

    public void onBindViewHolder(@NotNull ContactInfoSectionViewHolder holder, @NotNull ContactInfoSectionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactInfoSectionDelegateAdapter$ContactInfoSectionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "email", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", GuestMetadata.PHONE, "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getEmail", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", "getPhone", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactInfoSectionViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final OrionLabelWithValue email;

        @NotNull
        private final OrionLabelWithValue phone;

        @NotNull
        private final ViewMargins viewMargins;

        public ContactInfoSectionViewType(@NotNull OrionLabelWithValue orionLabelWithValue, @NotNull OrionLabelWithValue orionLabelWithValue2, @NotNull ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(orionLabelWithValue, "email");
            Intrinsics.checkNotNullParameter(orionLabelWithValue2, GuestMetadata.PHONE);
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            this.email = orionLabelWithValue;
            this.phone = orionLabelWithValue2;
            this.viewMargins = viewMargins;
        }

        public static /* synthetic */ ContactInfoSectionViewType copy$default(ContactInfoSectionViewType contactInfoSectionViewType, OrionLabelWithValue orionLabelWithValue, OrionLabelWithValue orionLabelWithValue2, ViewMargins viewMargins, int i, Object obj) {
            if ((i & 1) != 0) {
                orionLabelWithValue = contactInfoSectionViewType.email;
            }
            if ((i & 2) != 0) {
                orionLabelWithValue2 = contactInfoSectionViewType.phone;
            }
            if ((i & 4) != 0) {
                viewMargins = contactInfoSectionViewType.viewMargins;
            }
            return contactInfoSectionViewType.copy(orionLabelWithValue, orionLabelWithValue2, viewMargins);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionLabelWithValue getEmail() {
            return this.email;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionLabelWithValue getPhone() {
            return this.phone;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final ContactInfoSectionViewType copy(@NotNull OrionLabelWithValue email, @NotNull OrionLabelWithValue phone, @NotNull ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(email, "email");
            Intrinsics.checkNotNullParameter(phone, GuestMetadata.PHONE);
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            return new ContactInfoSectionViewType(email, phone, viewMargins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactInfoSectionViewType)) {
                return false;
            }
            ContactInfoSectionViewType contactInfoSectionViewType = (ContactInfoSectionViewType) other;
            return Intrinsics.areEqual(this.email, contactInfoSectionViewType.email) && Intrinsics.areEqual(this.phone, contactInfoSectionViewType.phone) && Intrinsics.areEqual(this.viewMargins, contactInfoSectionViewType.viewMargins);
        }

        @NotNull
        public final OrionLabelWithValue getEmail() {
            return this.email;
        }

        @NotNull
        public final OrionLabelWithValue getPhone() {
            return this.phone;
        }

        @NotNull
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return OrionPamContactInfoSectionDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((this.email.hashCode() * 31) + this.phone.hashCode()) * 31) + this.viewMargins.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof ContactInfoSectionViewType)) {
                return false;
            }
            ContactInfoSectionViewType contactInfoSectionViewType = (ContactInfoSectionViewType) other;
            return Intrinsics.areEqual(this.email, contactInfoSectionViewType.email) && Intrinsics.areEqual(this.phone, contactInfoSectionViewType.phone);
        }

        @NotNull
        public String toString() {
            return "ContactInfoSectionViewType(email=" + this.email + ", phone=" + this.phone + ", viewMargins=" + this.viewMargins + ")";
        }

        public /* synthetic */ ContactInfoSectionViewType(OrionLabelWithValue orionLabelWithValue, OrionLabelWithValue orionLabelWithValue2, ViewMargins viewMargins, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                int i2 = R.dimen.margin_normal;
                int i3 = R.dimen.margin_large;
                viewMargins = new ViewMargins(i2, i3, i2, i3);
            }
            this(orionLabelWithValue, orionLabelWithValue2, viewMargins);
        }
    }
}
