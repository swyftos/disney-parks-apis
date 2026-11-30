package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u0000 )2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002*)B8\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\b2\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001f¢\u0006\u0004\b!\u0010\"R/\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselPagerAdapter$ItemCarouselViewHolder;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "clickedLens", "Lkotlin/Function0;", "", "isLensClickable", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", ARPlusLensActivity.VIEW_TYPE, "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselPagerAdapter$ItemCarouselViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselPagerAdapter$ItemCarouselViewHolder;I)V", "getItemCount", "()I", "Lyk/a;", "getItem", "(I)Lyk/a;", "animateCarousel", "updateAnimateCarousel", "(Z)V", "", "listItems", "updateItemList", "(Ljava/util/List;)V", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "", "disneyLensItems", "Ljava/util/List;", "Z", "Companion", "ItemCarouselViewHolder", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyCarouselPagerAdapter extends RecyclerView.h<ItemCarouselViewHolder> {
    private static final long LENS_ANIMATION_DURATION = 300;
    private static final int MAX_NUMBER_OF_ANIMATED_LENSES = 3;
    private boolean animateCarousel;

    @NotNull
    private final Function1<Integer, Unit> clickedLens;

    @NotNull
    private List<yk.a> disneyLensItems;

    @NotNull
    private final Function0<Boolean> isLensClickable;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselPagerAdapter$ItemCarouselViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselItem;", "carouselItemView", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselPagerAdapter;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselItem;)V", "Lyk/a;", "disneyCarouselLens", "", "animateLens", "", "bindData", "(Lyk/a;Z)V", "setViewInfo", "()V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselItem;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ItemCarouselViewHolder extends RecyclerView.g0 {

        @NotNull
        private final DisneyCarouselItem carouselItemView;
        final /* synthetic */ DisneyCarouselPagerAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ItemCarouselViewHolder(@NotNull final DisneyCarouselPagerAdapter disneyCarouselPagerAdapter, DisneyCarouselItem disneyCarouselItem) {
            super(disneyCarouselItem);
            Intrinsics.checkNotNullParameter(disneyCarouselItem, "carouselItemView");
            this.this$0 = disneyCarouselPagerAdapter;
            this.carouselItemView = disneyCarouselItem;
            disneyCarouselItem.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DisneyCarouselPagerAdapter.ItemCarouselViewHolder._init_$lambda$0(disneyCarouselPagerAdapter, this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(DisneyCarouselPagerAdapter disneyCarouselPagerAdapter, ItemCarouselViewHolder itemCarouselViewHolder, View view) {
            if (((Boolean) disneyCarouselPagerAdapter.isLensClickable.invoke()).booleanValue()) {
                disneyCarouselPagerAdapter.clickedLens.invoke(Integer.valueOf(itemCarouselViewHolder.getBindingAdapterPosition()));
            }
        }

        public final void bindData(@NotNull yk.a disneyCarouselLens, boolean animateLens) {
            Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
            if (disneyCarouselLens.a()) {
                this.carouselItemView.setLensDefault(getBindingAdapterPosition(), this.this$0.getItemCount(), false);
                return;
            }
            if (animateLens) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.carouselItemView.getContext(), R.anim.fade_in);
                animationLoadAnimation.setStartOffset(((long) getBindingAdapterPosition()) * DisneyCarouselPagerAdapter.LENS_ANIMATION_DURATION);
                this.carouselItemView.startAnimation(animationLoadAnimation);
            }
            this.carouselItemView.setLensInfo(disneyCarouselLens);
            this.carouselItemView.updateContentDescription(getBindingAdapterPosition(), this.this$0.getItemCount(), false);
        }

        public final void setViewInfo() {
            ConstraintLayout constraintLayout = this.carouselItemView;
            int bindingAdapterPosition = getBindingAdapterPosition();
            constraintLayout.setId(bindingAdapterPosition);
            constraintLayout.setTag(String.valueOf(bindingAdapterPosition));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DisneyCarouselPagerAdapter(@NotNull Function1<? super Integer, Unit> function1, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function1, "clickedLens");
        Intrinsics.checkNotNullParameter(function0, "isLensClickable");
        this.clickedLens = function1;
        this.isLensClickable = function0;
        this.disneyLensItems = new ArrayList();
    }

    @Nullable
    public final yk.a getItem(int position) {
        return (yk.a) CollectionsKt.getOrNull(this.disneyLensItems, position);
    }

    public int getItemCount() {
        return this.disneyLensItems.size();
    }

    public final void updateAnimateCarousel(boolean animateCarousel) {
        this.animateCarousel = animateCarousel;
    }

    public final void updateItemList(@NotNull List<yk.a> listItems) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        this.disneyLensItems.clear();
        this.disneyLensItems.addAll(listItems);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull ItemCarouselViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindData(this.disneyLensItems.get(position), this.animateCarousel && position < 4);
        holder.setViewInfo();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselItem] */
    @NotNull
    public ItemCarouselViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? disneyCarouselItem = new DisneyCarouselItem(context, null, 2, null);
        disneyCarouselItem.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new ItemCarouselViewHolder(this, disneyCarouselItem);
    }
}
