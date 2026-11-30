package com.disney.wdpro.ma.orion.ui.pam.confirmation.adapter.delegates;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.OrionContactUsSectionBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewType;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/analytics/o;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewHolder;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewType;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Lcom/disney/wdpro/analytics/o;", "Companion", "ContactUsSectionViewHolder", "ContactUsSectionViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamContactUsSectionDelegateAdapter implements c<ContactUsSectionViewHolder, ContactUsSectionViewType> {

    @NotNull
    private final MAAccessibilityManager accessibilityManager;

    @NotNull
    private final o crashHelper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int VIEW_TYPE = R.id.orion_contact_us_section_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionPamContactUsSectionDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactUsSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactUsSectionBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactUsSectionBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactUsSectionBinding;", "Landroid/widget/TextView;", "headerView", "Landroid/widget/TextView;", "descriptionView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ContactUsSectionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionContactUsSectionBinding binding;

        @NotNull
        private final TextView descriptionView;

        @NotNull
        private final TextView headerView;
        final /* synthetic */ OrionPamContactUsSectionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContactUsSectionViewHolder(@NotNull OrionPamContactUsSectionDelegateAdapter orionPamContactUsSectionDelegateAdapter, OrionContactUsSectionBinding orionContactUsSectionBinding) {
            super(orionContactUsSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionContactUsSectionBinding, "binding");
            this.this$0 = orionPamContactUsSectionDelegateAdapter;
            this.binding = orionContactUsSectionBinding;
            TextView textView = orionContactUsSectionBinding.contactUsTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "contactUsTextView");
            this.headerView = textView;
            TextView textView2 = orionContactUsSectionBinding.contactUsDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "contactUsDescriptionTextView");
            this.descriptionView = textView2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(OrionPamContactUsSectionDelegateAdapter orionPamContactUsSectionDelegateAdapter, ContactUsSectionViewType contactUsSectionViewType, ContactUsSectionViewHolder contactUsSectionViewHolder, View view) {
            if (orionPamContactUsSectionDelegateAdapter.accessibilityManager.isScreenReaderOn()) {
                try {
                    Intent intent = new Intent("android.intent.action.DIAL");
                    intent.setData(Uri.parse("tel:" + contactUsSectionViewType.getPhoneNumber()));
                    ((RecyclerView.g0) contactUsSectionViewHolder).itemView.getContext().startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    orionPamContactUsSectionDelegateAdapter.crashHelper.recordHandledException(e);
                }
            }
        }

        public final void bind(@NotNull final ContactUsSectionViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            final OrionPamContactUsSectionDelegateAdapter orionPamContactUsSectionDelegateAdapter = this.this$0;
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            ViewMargins viewMargins = item.getViewMargins();
            Intrinsics.checkNotNull(resources);
            marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            ((RecyclerView.g0) this).itemView.setLayoutParams(marginLayoutParams);
            this.headerView.setText(item.getContactUsHeader().getText());
            if (item.getPhoneNumber().length() > 0) {
                final String str = "tel:" + item.getPhoneNumber();
                URLSpan uRLSpan = new URLSpan(str) { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.adapter.delegates.OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewHolder$bind$1$urlSpan$1
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                    }
                };
                int iIndexOf$default = StringsKt.indexOf$default(item.getDescription(), item.getPhoneNumber(), 0, false, 6, (Object) null);
                int length = item.getPhoneNumber().length() + iIndexOf$default;
                SpannableString spannableString = new SpannableString(item.getDescription());
                spannableString.setSpan(uRLSpan, iIndexOf$default, length, 33);
                this.descriptionView.setText(spannableString);
                this.descriptionView.setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                this.descriptionView.setText(item.getDescription());
            }
            ((RecyclerView.g0) this).itemView.setContentDescription(item.getContactUsHeader().getAccessibilityText() + ", " + item.getDescriptionContentDescription());
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.adapter.delegates.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrionPamContactUsSectionDelegateAdapter.ContactUsSectionViewHolder.bind$lambda$0$1(orionPamContactUsSectionDelegateAdapter, item, this, view);
                }
            });
            r0.i(this.descriptionView);
        }

        @NotNull
        public final OrionContactUsSectionBinding getBinding() {
            return this.binding;
        }
    }

    public OrionPamContactUsSectionDelegateAdapter(@NotNull MAAccessibilityManager mAAccessibilityManager, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.accessibilityManager = mAAccessibilityManager;
        this.crashHelper = oVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ContactUsSectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionContactUsSectionBinding orionContactUsSectionBindingInflate = OrionContactUsSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionContactUsSectionBindingInflate, "inflate(...)");
        return new ContactUsSectionViewHolder(this, orionContactUsSectionBindingInflate);
    }

    public void onBindViewHolder(@NotNull ContactUsSectionViewHolder holder, @NotNull ContactUsSectionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J;\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0018HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/adapter/delegates/OrionPamContactUsSectionDelegateAdapter$ContactUsSectionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "contactUsHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "phoneNumber", "", "description", "descriptionContentDescription", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getContactUsHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPhoneNumber", "()Ljava/lang/String;", "getDescription", "getDescriptionContentDescription", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactUsSectionViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility contactUsHeader;

        @NotNull
        private final String description;

        @NotNull
        private final String descriptionContentDescription;

        @NotNull
        private final String phoneNumber;

        @NotNull
        private final ViewMargins viewMargins;

        public ContactUsSectionViewType(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "contactUsHeader");
            Intrinsics.checkNotNullParameter(str, "phoneNumber");
            Intrinsics.checkNotNullParameter(str2, "description");
            Intrinsics.checkNotNullParameter(str3, "descriptionContentDescription");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            this.contactUsHeader = textWithAccessibility;
            this.phoneNumber = str;
            this.description = str2;
            this.descriptionContentDescription = str3;
            this.viewMargins = viewMargins;
        }

        public static /* synthetic */ ContactUsSectionViewType copy$default(ContactUsSectionViewType contactUsSectionViewType, TextWithAccessibility textWithAccessibility, String str, String str2, String str3, ViewMargins viewMargins, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = contactUsSectionViewType.contactUsHeader;
            }
            if ((i & 2) != 0) {
                str = contactUsSectionViewType.phoneNumber;
            }
            if ((i & 4) != 0) {
                str2 = contactUsSectionViewType.description;
            }
            if ((i & 8) != 0) {
                str3 = contactUsSectionViewType.descriptionContentDescription;
            }
            if ((i & 16) != 0) {
                viewMargins = contactUsSectionViewType.viewMargins;
            }
            ViewMargins viewMargins2 = viewMargins;
            String str4 = str2;
            return contactUsSectionViewType.copy(textWithAccessibility, str, str4, str3, viewMargins2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getContactUsHeader() {
            return this.contactUsHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionContentDescription() {
            return this.descriptionContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final ContactUsSectionViewType copy(@NotNull TextWithAccessibility contactUsHeader, @NotNull String phoneNumber, @NotNull String description, @NotNull String descriptionContentDescription, @NotNull ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(contactUsHeader, "contactUsHeader");
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(descriptionContentDescription, "descriptionContentDescription");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            return new ContactUsSectionViewType(contactUsHeader, phoneNumber, description, descriptionContentDescription, viewMargins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactUsSectionViewType)) {
                return false;
            }
            ContactUsSectionViewType contactUsSectionViewType = (ContactUsSectionViewType) other;
            return Intrinsics.areEqual(this.contactUsHeader, contactUsSectionViewType.contactUsHeader) && Intrinsics.areEqual(this.phoneNumber, contactUsSectionViewType.phoneNumber) && Intrinsics.areEqual(this.description, contactUsSectionViewType.description) && Intrinsics.areEqual(this.descriptionContentDescription, contactUsSectionViewType.descriptionContentDescription) && Intrinsics.areEqual(this.viewMargins, contactUsSectionViewType.viewMargins);
        }

        @NotNull
        public final TextWithAccessibility getContactUsHeader() {
            return this.contactUsHeader;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getDescriptionContentDescription() {
            return this.descriptionContentDescription;
        }

        @NotNull
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        @NotNull
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return OrionPamContactUsSectionDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((((((this.contactUsHeader.hashCode() * 31) + this.phoneNumber.hashCode()) * 31) + this.description.hashCode()) * 31) + this.descriptionContentDescription.hashCode()) * 31) + this.viewMargins.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof ContactUsSectionViewType)) {
                return false;
            }
            ContactUsSectionViewType contactUsSectionViewType = (ContactUsSectionViewType) other;
            return Intrinsics.areEqual(this.contactUsHeader, contactUsSectionViewType.contactUsHeader) && Intrinsics.areEqual(this.description, contactUsSectionViewType.description);
        }

        @NotNull
        public String toString() {
            return "ContactUsSectionViewType(contactUsHeader=" + this.contactUsHeader + ", phoneNumber=" + this.phoneNumber + ", description=" + this.description + ", descriptionContentDescription=" + this.descriptionContentDescription + ", viewMargins=" + this.viewMargins + ")";
        }

        public /* synthetic */ ContactUsSectionViewType(TextWithAccessibility textWithAccessibility, String str, String str2, String str3, ViewMargins viewMargins, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 16) != 0) {
                int i2 = R.dimen.margin_normal;
                viewMargins = new ViewMargins(i2, R.dimen.margin_large, i2, R.dimen.no_margin);
            }
            this(textWithAccessibility, str, str2, str3, viewMargins);
        }
    }
}
