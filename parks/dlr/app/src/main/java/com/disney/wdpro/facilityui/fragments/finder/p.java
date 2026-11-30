package com.disney.wdpro.facilityui.fragments.finder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\r\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/p;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/finder/p$b;", "Lcom/disney/wdpro/facilityui/fragments/finder/x;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "b", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/finder/p$b;", "viewHolder", "item", "", "a", "(Lcom/disney/wdpro/facilityui/fragments/finder/p$b;Lcom/disney/wdpro/facilityui/fragments/finder/x;)V", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p implements com.disney.wdpro.commons.adapter.c<b, GenericFacilityTypeUIModel> {
    public static final int HEXADECIMAL_RADIX = 16;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/p$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/finder/p;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/facilityui/fragments/finder/x;", "facilityTypeUIModel", "", "c", "(Lcom/disney/wdpro/facilityui/fragments/finder/x;)V", "parentView", "Landroid/view/ViewGroup;", "Landroid/widget/TextView;", "facilityTypeIcon", "Landroid/widget/TextView;", "facilityTypeTitle", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 {

        @NotNull
        private final TextView facilityTypeIcon;

        @NotNull
        private final TextView facilityTypeTitle;

        @NotNull
        private final ViewGroup parentView;
        final /* synthetic */ p this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull p pVar, ViewGroup viewGroup) {
            super(viewGroup);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = pVar;
            this.parentView = viewGroup;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(j2.facilityTypeIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.facilityTypeIcon = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(j2.facilityTypeTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.facilityTypeTitle = (TextView) viewFindViewById2;
        }

        public final void c(@NotNull GenericFacilityTypeUIModel facilityTypeUIModel) {
            Intrinsics.checkNotNullParameter(facilityTypeUIModel, "facilityTypeUIModel");
            this.facilityTypeTitle.setText(facilityTypeUIModel.getCategory().getName());
            TextView textView = this.facilityTypeIcon;
            Integer intOrNull = StringsKt.toIntOrNull(facilityTypeUIModel.getCategory().getIcon(), 16);
            textView.setText(intOrNull != null ? String.valueOf((char) intOrNull.intValue()) : null);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b viewHolder, @NotNull GenericFacilityTypeUIModel item) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(item, "item");
        viewHolder.c(item);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.facility_type_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new b(this, (ViewGroup) viewInflate);
    }
}
