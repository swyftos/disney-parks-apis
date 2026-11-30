package com.disney.wdpro.support.dashboard.recommender;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.RecommenderCardType;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u00020\u00142\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040#¢\u0006\u0004\b%\u0010&R$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010*R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/VerticalModuleRecommenderCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "Lkotlin/collections/ArrayList;", "list", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Ljava/util/ArrayList;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "viewType", "layoutId", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "getAndUpdate", "(IILandroid/view/ViewGroup;)Landroid/view/View;", "inflateView", "", "preCache", "(Landroid/view/ViewGroup;)V", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;I)V", "onViewRecycled", "(Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;)V", "", "newList", "setData", "(Ljava/util/List;)V", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "standardViewType", "I", "sectionViewType", "onBoardingViewType", "Ljava/util/concurrent/ConcurrentHashMap;", "cachedViews", "Ljava/util/concurrent/ConcurrentHashMap;", "Lr/a;", "asyncLayoutInflater", "Lr/a;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class VerticalModuleRecommenderCardAdapter extends RecyclerView.h<TemplateViewHolderRecommenderCard> {

    @NotNull
    private final ActionHandler actionHandler;

    @Nullable
    private r.a asyncLayoutInflater;

    @NotNull
    private final ConcurrentHashMap<Integer, View> cachedViews;

    @NotNull
    private final ArrayList<RecommenderCellCardItem> list;
    private final int onBoardingViewType;
    private final int sectionViewType;
    private final int standardViewType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderCardType.values().length];
            try {
                iArr[RecommenderCardType.fullWidth.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderCardType.rightAligned.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderCardType.onboarding.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VerticalModuleRecommenderCardAdapter(@NotNull ArrayList<RecommenderCellCardItem> arrayList, @NotNull ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.list = arrayList;
        this.actionHandler = actionHandler;
        this.sectionViewType = 1;
        this.onBoardingViewType = 2;
        this.cachedViews = new ConcurrentHashMap<>();
    }

    private final View getAndUpdate(final int viewType, int layoutId, ViewGroup parent) {
        View viewRemove = this.cachedViews.remove(Integer.valueOf(viewType));
        r.a aVar = this.asyncLayoutInflater;
        if (aVar != null) {
            aVar.a(layoutId, parent, new r.a.e() { // from class: com.disney.wdpro.support.dashboard.recommender.q
                public final void a(View view, int i, ViewGroup viewGroup) {
                    VerticalModuleRecommenderCardAdapter.getAndUpdate$lambda$0(this.a, viewType, view, i, viewGroup);
                }
            });
        }
        return viewRemove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAndUpdate$lambda$0(VerticalModuleRecommenderCardAdapter verticalModuleRecommenderCardAdapter, int i, View view, int i2, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        verticalModuleRecommenderCardAdapter.cachedViews.put(Integer.valueOf(i), view);
    }

    private final View inflateView(int viewType, int layoutId, ViewGroup parent) {
        View andUpdate = getAndUpdate(viewType, layoutId, parent);
        if (andUpdate != null) {
            return andUpdate;
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    private final void preCache(ViewGroup parent) {
        r.a aVar = this.asyncLayoutInflater;
        if (aVar != null) {
            if (!this.cachedViews.contains(Integer.valueOf(this.standardViewType))) {
                aVar.a(h70.i.template_recommender_sub_card, parent, new r.a.e() { // from class: com.disney.wdpro.support.dashboard.recommender.r
                    public final void a(View view, int i, ViewGroup viewGroup) {
                        VerticalModuleRecommenderCardAdapter.preCache$lambda$0$0(this.a, view, i, viewGroup);
                    }
                });
            }
            if (!this.cachedViews.contains(Integer.valueOf(this.onBoardingViewType))) {
                aVar.a(h70.i.template_recommender_sub_card, parent, new r.a.e() { // from class: com.disney.wdpro.support.dashboard.recommender.s
                    public final void a(View view, int i, ViewGroup viewGroup) {
                        VerticalModuleRecommenderCardAdapter.preCache$lambda$0$1(this.a, view, i, viewGroup);
                    }
                });
            }
            if (this.cachedViews.contains(Integer.valueOf(this.sectionViewType))) {
                return;
            }
            aVar.a(h70.i.template_recommender_section_card, parent, new r.a.e() { // from class: com.disney.wdpro.support.dashboard.recommender.t
                public final void a(View view, int i, ViewGroup viewGroup) {
                    VerticalModuleRecommenderCardAdapter.preCache$lambda$0$2(this.a, view, i, viewGroup);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void preCache$lambda$0$0(VerticalModuleRecommenderCardAdapter verticalModuleRecommenderCardAdapter, View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        verticalModuleRecommenderCardAdapter.cachedViews.put(Integer.valueOf(verticalModuleRecommenderCardAdapter.standardViewType), view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void preCache$lambda$0$1(VerticalModuleRecommenderCardAdapter verticalModuleRecommenderCardAdapter, View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        verticalModuleRecommenderCardAdapter.cachedViews.put(Integer.valueOf(verticalModuleRecommenderCardAdapter.onBoardingViewType), view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void preCache$lambda$0$2(VerticalModuleRecommenderCardAdapter verticalModuleRecommenderCardAdapter, View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        verticalModuleRecommenderCardAdapter.cachedViews.put(Integer.valueOf(verticalModuleRecommenderCardAdapter.sectionViewType), view);
    }

    public int getItemCount() {
        return this.list.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getItemViewType(int position) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.list.get(position).getCardType().ordinal()];
        if (i == 1) {
            return this.standardViewType;
        }
        if (i == 2) {
            return this.sectionViewType;
        }
        if (i == 3) {
            return this.onBoardingViewType;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void setData(@NotNull List<RecommenderCellCardItem> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        androidx.recyclerview.widget.h.e eVarB = androidx.recyclerview.widget.h.b(new RecommenderCardDiffCallback(this.list, newList));
        Intrinsics.checkNotNullExpressionValue(eVarB, "calculateDiff(...)");
        this.list.clear();
        this.list.addAll(newList);
        eVarB.c(this);
    }

    public void onBindViewHolder(@NotNull TemplateViewHolderRecommenderCard holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecommenderCellCardItem recommenderCellCardItem = this.list.get(position);
        Intrinsics.checkNotNullExpressionValue(recommenderCellCardItem, "get(...)");
        holder.bind(recommenderCellCardItem);
    }

    @NotNull
    public TemplateViewHolderRecommenderCard onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.asyncLayoutInflater = new r.a(parent.getContext());
        preCache(parent);
        if (viewType == this.sectionViewType) {
            return new TemplateViewHolderRecommenderSectionCard(inflateView(this.sectionViewType, h70.i.template_recommender_section_card, parent), this.actionHandler);
        }
        return viewType == this.onBoardingViewType ? new TemplateViewHolderRecommenderOnboardingCard(inflateView(this.onBoardingViewType, h70.i.template_recommender_sub_card, parent), this.actionHandler) : new TemplateViewHolderRecommenderCard(inflateView(this.standardViewType, h70.i.template_recommender_sub_card, parent), this.actionHandler);
    }

    public void onViewRecycled(@NotNull TemplateViewHolderRecommenderCard holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.clearLottieAnimationOnViewRecycled();
    }
}
