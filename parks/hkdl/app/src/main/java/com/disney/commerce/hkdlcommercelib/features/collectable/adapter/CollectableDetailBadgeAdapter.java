package com.disney.commerce.hkdlcommercelib.features.collectable.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import v80.k;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableDetailBadgeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableDetailBadgeAdapter$ViewHolder;", "Lkotlin/Function1;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableItem;", C4Constants.LogDomain.DEFAULT, "onBadgeClicked", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "viewGroup", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableDetailBadgeAdapter$ViewHolder;", "viewHolder", "position", "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableDetailBadgeAdapter$ViewHolder;I)V", "getItemCount", "()I", "Lkotlin/jvm/functions/Function1;", C4Constants.LogDomain.DEFAULT, "value", "collectables", "Ljava/util/List;", "getCollectables", "()Ljava/util/List;", "setCollectables", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CollectableDetailBadgeAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private List<CollectableItem> collectables;
    private final Function1<CollectableItem, Unit> onBadgeClicked;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableDetailBadgeAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroidx/cardview/widget/CardView;", "badgeCardView", "Landroidx/cardview/widget/CardView;", "getBadgeCardView", "()Landroidx/cardview/widget/CardView;", "Landroid/widget/ImageView;", "badge", "Landroid/widget/ImageView;", "getBadge", "()Landroid/widget/ImageView;", "lockImageView", "getLockImageView", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final ImageView badge;
        private final CardView badgeCardView;
        private final ImageView lockImageView;
        private final View view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            CardView cardViewFindViewById = view.findViewById(R.id.badgeCardView);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.badgeCardView = cardViewFindViewById;
            View viewFindViewById = view.findViewById(R.id.badgeImageView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.badge = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.lockBackgroundImageView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.lockImageView = (ImageView) viewFindViewById2;
        }

        public final ImageView getBadge() {
            return this.badge;
        }

        public final CardView getBadgeCardView() {
            return this.badgeCardView;
        }

        public final ImageView getLockImageView() {
            return this.lockImageView;
        }

        public final View getView() {
            return this.view;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CollectableDetailBadgeAdapter(Function1<? super CollectableItem, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onBadgeClicked");
        this.onBadgeClicked = function1;
        this.collectables = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(CollectableDetailBadgeAdapter collectableDetailBadgeAdapter, CollectableItem collectableItem, View view) {
        collectableDetailBadgeAdapter.onBadgeClicked.invoke(collectableItem);
    }

    public final List<CollectableItem> getCollectables() {
        return this.collectables;
    }

    public int getItemCount() {
        return this.collectables.size();
    }

    public final void setCollectables(List<CollectableItem> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.collectables = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(final ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        final CollectableItem collectableItem = this.collectables.get(position);
        k.a(collectableItem.getImageUrl(), viewHolder.getBadge(), Integer.valueOf(R.drawable.badge_100_3x));
        viewHolder.getLockImageView().setVisibility(collectableItem.isAchieved() ? 8 : 0);
        viewHolder.getBadgeCardView().setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollectableDetailBadgeAdapter.onBindViewHolder$lambda$0$0(this.a, collectableItem, view);
            }
        });
        viewHolder.getView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.adapter.CollectableDetailBadgeAdapter.onBindViewHolder.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                viewHolder.getBadgeCardView().setRadius(((int) ((viewHolder.getView().getMeasuredWidth() * Resources.getSystem().getDisplayMetrics().density) + 0.5f)) / 2.0f);
                viewHolder.getView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.commerce_collectable_detail_badge, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }
}
