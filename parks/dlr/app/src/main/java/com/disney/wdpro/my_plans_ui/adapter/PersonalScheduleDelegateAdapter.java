package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.decorator.ViewHolderUtils;
import com.disney.wdpro.my_plans_ui.model.UIPersonalScheduleItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/PersonalScheduleDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/PersonalScheduleDelegateAdapter$PersonalScheduleViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UIPersonalScheduleItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/PersonalScheduleDelegateAdapter$PersonalScheduleViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/PersonalScheduleDelegateAdapter$PersonalScheduleViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UIPersonalScheduleItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "PersonalScheduleViewHolder", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PersonalScheduleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PersonalScheduleViewHolder, UIPersonalScheduleItem> {

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/PersonalScheduleDelegateAdapter$PersonalScheduleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/PersonalScheduleDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "noteName", "Landroid/widget/TextView;", "getNoteName", "()Landroid/widget/TextView;", "noteLand", "getNoteLand", "Landroid/widget/LinearLayout;", "attributesContainer", "Landroid/widget/LinearLayout;", "getAttributesContainer", "()Landroid/widget/LinearLayout;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PersonalScheduleViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout attributesContainer;

        @NotNull
        private final TextView noteLand;

        @NotNull
        private final TextView noteName;
        final /* synthetic */ PersonalScheduleDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PersonalScheduleViewHolder(@NotNull PersonalScheduleDelegateAdapter personalScheduleDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_personal_schedule_card, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = personalScheduleDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_personal_schedule_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.noteName = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_personal_schedule_land);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.noteLand = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_itinerary_card_attributes);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.attributesContainer = (LinearLayout) viewFindViewById3;
        }

        @NotNull
        public final LinearLayout getAttributesContainer() {
            return this.attributesContainer;
        }

        @NotNull
        public final TextView getNoteLand() {
            return this.noteLand;
        }

        @NotNull
        public final TextView getNoteName() {
            return this.noteName;
        }
    }

    @Inject
    public PersonalScheduleDelegateAdapter(@NotNull x xVar, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.time = xVar;
        this.myPlansRepository = myPlansRepository;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PersonalScheduleViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PersonalScheduleViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull PersonalScheduleViewHolder holder, @NotNull UIPersonalScheduleItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        this.myPlansRepository.getNoteCardConfig();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        holder.getNoteName().setText(item.getName());
        ViewHolderUtils.setText(holder.getNoteLand(), item.getPark());
        holder.getAttributesContainer().removeAllViews();
        ViewHolderUtils.addAttributeWithSeparator(holder.getAttributesContainer(), context, this.myPlansRepository.getString(context.getString(R.string.personal_schedule_time)), this.time.D().format(item.getStartDate()));
    }
}
