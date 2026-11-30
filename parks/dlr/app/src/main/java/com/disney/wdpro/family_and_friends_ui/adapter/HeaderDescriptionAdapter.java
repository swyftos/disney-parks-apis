package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u001b\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewType;", "Landroid/content/Context;", "context", "", "layoutId", "<init>", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewHolder;Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewType;)V", "Landroid/content/Context;", "I", "HeaderDescriptionViewHolder", "HeaderDescriptionViewType", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HeaderDescriptionAdapter implements com.disney.wdpro.commons.adapter.c<HeaderDescriptionViewHolder, HeaderDescriptionViewType> {

    @NotNull
    private final Context context;
    private final int layoutId;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter;Landroid/view/ViewGroup;I)V", "Landroid/widget/TextView;", "headerText", "Landroid/widget/TextView;", "getHeaderText", "()Landroid/widget/TextView;", "headerDescription", "getHeaderDescription", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class HeaderDescriptionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView headerDescription;

        @NotNull
        private final TextView headerText;
        final /* synthetic */ HeaderDescriptionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderDescriptionViewHolder(@NotNull HeaderDescriptionAdapter headerDescriptionAdapter, ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = headerDescriptionAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.header_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.headerText = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.description_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.headerDescription = (TextView) viewFindViewById2;
        }

        @NotNull
        public final TextView getHeaderDescription() {
            return this.headerDescription;
        }

        @NotNull
        public final TextView getHeaderText() {
            return this.headerText;
        }
    }

    public HeaderDescriptionAdapter(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.layoutId = i;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public HeaderDescriptionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new HeaderDescriptionViewHolder(this, parent, this.layoutId);
    }

    public void onBindViewHolder(@NotNull HeaderDescriptionViewHolder holder, @NotNull HeaderDescriptionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getTitleResourceId() != -1) {
            holder.getHeaderText().setVisibility(0);
            holder.getHeaderText().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getTitleResourceId(), new String[0]));
            holder.getHeaderText().setContentDescription(new com.disney.wdpro.support.accessibility.d(this.context).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getTitleResourceId(), new String[0])).toString());
        } else {
            holder.getHeaderText().setVisibility(8);
        }
        if (item.getDescriptionResourceId() != -1) {
            holder.getHeaderDescription().setVisibility(0);
            holder.getHeaderDescription().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getDescriptionResourceId(), new String[0]));
        } else {
            holder.getHeaderDescription().setVisibility(8);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \r2\u00020\u0001:\u0001\rB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "", "viewType", "titleResourceId", "descriptionResourceId", "<init>", "(III)V", "getViewType", "()I", "I", "getTitleResourceId", "getDescriptionResourceId", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HeaderDescriptionViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int NONE_RESOURCE = -1;
        private final int descriptionResourceId;
        private final int titleResourceId;
        private final int viewType;

        public HeaderDescriptionViewType(int i, int i2, int i3) {
            this.viewType = i;
            this.titleResourceId = i2;
            this.descriptionResourceId = i3;
        }

        public final int getDescriptionResourceId() {
            return this.descriptionResourceId;
        }

        public final int getTitleResourceId() {
            return this.titleResourceId;
        }

        public int getViewType() {
            return this.viewType;
        }

        public /* synthetic */ HeaderDescriptionViewType(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, (i4 & 4) != 0 ? -1 : i3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderDescriptionAdapter(@NotNull Context context) {
        this(context, R.layout.item_header_description);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
