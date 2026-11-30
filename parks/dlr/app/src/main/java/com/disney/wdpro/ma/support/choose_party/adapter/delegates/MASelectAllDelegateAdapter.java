package com.disney.wdpro.ma.support.choose_party.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.choose_party.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.custom_view.MACheckBox;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewHolder;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewHolder;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "Companion", "Listener", "MASelectAllViewHolder", "MASelectAllViewType", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MASelectAllDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MASelectAllViewHolder, MASelectAllViewType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_select_all_view_type;

    @NotNull
    private final Listener listener;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "VIEW_TYPE", OppStringUtils.EMPTY_STRING, "getVIEW_TYPE", "()I", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MASelectAllDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", OppStringUtils.EMPTY_STRING, "onSelectAllGuestsSelected", OppStringUtils.EMPTY_STRING, "isSelected", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onSelectAllGuestsSelected(boolean isSelected);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "item", OppStringUtils.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MACheckBox;", "selectAllCheckBox", "Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MACheckBox;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MASelectAllViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ConstraintLayout container;

        @NotNull
        private final MACheckBox selectAllCheckBox;
        final /* synthetic */ MASelectAllDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MASelectAllViewHolder(@NotNull MASelectAllDelegateAdapter mASelectAllDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mASelectAllDelegateAdapter;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.ma_select_all_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.container = constraintLayoutFindViewById;
            MACheckBox mACheckBoxFindViewById = view.findViewById(R.id.ma_select_all_check_box);
            Intrinsics.checkNotNullExpressionValue(mACheckBoxFindViewById, "findViewById(...)");
            MACheckBox mACheckBox = mACheckBoxFindViewById;
            this.selectAllCheckBox = mACheckBox;
            ViewExtensionsKt.setAdditionalPadding$default(mACheckBox, view.getResources().getDimensionPixelSize(R.dimen.ma_padding_12), 0, 0, 0, 14, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(MASelectAllViewHolder mASelectAllViewHolder, MASelectAllDelegateAdapter mASelectAllDelegateAdapter) {
            mASelectAllDelegateAdapter.listener.onSelectAllGuestsSelected(!mASelectAllViewHolder.selectAllCheckBox.isChecked());
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull MASelectAllViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.selectAllCheckBox.setChecked(item.isSelectAllChecked());
            this.selectAllCheckBox.setText(item.getCheckboxText().getText());
            this.selectAllCheckBox.setClickable(false);
            ConstraintLayout constraintLayout = this.container;
            final MASelectAllDelegateAdapter mASelectAllDelegateAdapter = this.this$0;
            ViewExtensionsKt.setOnDebouncedClickListener$default(constraintLayout, 0, new Function0() { // from class: com.disney.wdpro.ma.support.choose_party.adapter.delegates.e
                public final Object invoke() {
                    return MASelectAllDelegateAdapter.MASelectAllViewHolder.bind$lambda$0(this.a, mASelectAllDelegateAdapter);
                }
            }, 1, null);
            Integer color = item.getColor();
            this.selectAllCheckBox.setTextColor(androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), color != null ? color.intValue() : R.color.hyperion_slate_900));
            if (item.getStyle() != null) {
                i.n(this.selectAllCheckBox, item.getStyle().intValue());
            }
            this.container.setContentDescription(item.getCheckboxText().getAccessibilityText());
        }
    }

    public MASelectAllDelegateAdapter(@NotNull Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MASelectAllViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MASelectAllViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_select_all, false, 2, null));
    }

    public void onBindViewHolder(@NotNull MASelectAllViewHolder holder, @NotNull MASelectAllViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ:\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isSelectAllChecked", OppStringUtils.EMPTY_STRING, "checkboxText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "color", OppStringUtils.EMPTY_STRING, "style", "<init>", "(ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Integer;Ljava/lang/Integer;)V", "()Z", "getCheckboxText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStyle", "compareContentTo", "other", "isTheSameAs", "getViewType", "component1", "component2", "component3", "component4", "copy", "(ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "equals", OppStringUtils.EMPTY_STRING, "hashCode", "toString", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MASelectAllViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility checkboxText;

        @Nullable
        private final Integer color;
        private final boolean isSelectAllChecked;

        @Nullable
        private final Integer style;

        public MASelectAllViewType(boolean z, @NotNull TextWithAccessibility textWithAccessibility, @Nullable Integer num, @Nullable Integer num2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "checkboxText");
            this.isSelectAllChecked = z;
            this.checkboxText = textWithAccessibility;
            this.color = num;
            this.style = num2;
        }

        public static /* synthetic */ MASelectAllViewType copy$default(MASelectAllViewType mASelectAllViewType, boolean z, TextWithAccessibility textWithAccessibility, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = mASelectAllViewType.isSelectAllChecked;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = mASelectAllViewType.checkboxText;
            }
            if ((i & 4) != 0) {
                num = mASelectAllViewType.color;
            }
            if ((i & 8) != 0) {
                num2 = mASelectAllViewType.style;
            }
            return mASelectAllViewType.copy(z, textWithAccessibility, num, num2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsSelectAllChecked() {
            return this.isSelectAllChecked;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getCheckboxText() {
            return this.checkboxText;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getColor() {
            return this.color;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getStyle() {
            return this.style;
        }

        @NotNull
        public final MASelectAllViewType copy(boolean isSelectAllChecked, @NotNull TextWithAccessibility checkboxText, @Nullable Integer color, @Nullable Integer style) {
            Intrinsics.checkNotNullParameter(checkboxText, "checkboxText");
            return new MASelectAllViewType(isSelectAllChecked, checkboxText, color, style);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MASelectAllViewType)) {
                return false;
            }
            MASelectAllViewType mASelectAllViewType = (MASelectAllViewType) other;
            return this.isSelectAllChecked == mASelectAllViewType.isSelectAllChecked && Intrinsics.areEqual(this.checkboxText, mASelectAllViewType.checkboxText) && Intrinsics.areEqual(this.color, mASelectAllViewType.color) && Intrinsics.areEqual(this.style, mASelectAllViewType.style);
        }

        @NotNull
        public final TextWithAccessibility getCheckboxText() {
            return this.checkboxText;
        }

        @Nullable
        public final Integer getColor() {
            return this.color;
        }

        @Nullable
        public final Integer getStyle() {
            return this.style;
        }

        public int getViewType() {
            return MASelectAllDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.isSelectAllChecked) * 31) + this.checkboxText.hashCode()) * 31;
            Integer num = this.color;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.style;
            return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        }

        public final boolean isSelectAllChecked() {
            return this.isSelectAllChecked;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof MASelectAllViewType) && Intrinsics.areEqual(this.checkboxText.getText(), ((MASelectAllViewType) other).checkboxText.getText());
        }

        @NotNull
        public String toString() {
            return "MASelectAllViewType(isSelectAllChecked=" + this.isSelectAllChecked + ", checkboxText=" + this.checkboxText + ", color=" + this.color + ", style=" + this.style + ")";
        }

        public /* synthetic */ MASelectAllViewType(boolean z, TextWithAccessibility textWithAccessibility, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? new TextWithAccessibility("Select All", null, 2, null) : textWithAccessibility, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
        }
    }
}
