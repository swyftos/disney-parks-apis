package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.widget.CarouselItem;
import com.go.disney.disneycruise.widget.CarouselPage;
import com.go.disney.disneycruise.widget.CarouselView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VacationPlanningCarouselDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0003\u000f\u0010\u0011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/VacationPlanningCarouselDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/VacationPlanningCarouselDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/widget/CarouselItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/widget/adapter/delegate/VacationPlanningCarouselDelegate$CarouselListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/VacationPlanningCarouselDelegate$CarouselListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "Companion", "CarouselListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VacationPlanningCarouselDelegate implements Delegate<ViewHolder, CarouselItem> {
    private final CarouselListener listener;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VacationPlanningCarouselDelegate.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/VacationPlanningCarouselDelegate$CarouselListener;", "", "onPageSelected", "", "pos", "", "title", "", "pages", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface CarouselListener {
        void onPageSelected(int pos, String title, int pages);
    }

    public VacationPlanningCarouselDelegate(CarouselListener carouselListener) {
        Intrinsics.checkNotNullParameter(carouselListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = carouselListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, CarouselItem item) {
        if (holder != null) {
            holder.bind(item);
        }
    }

    /* JADX INFO: compiled from: VacationPlanningCarouselDelegate.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\"\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0002J\u0006\u0010\u0018\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/VacationPlanningCarouselDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/go/disney/disneycruise/widget/CarouselView$OnCarouselPageListener;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/VacationPlanningCarouselDelegate;Landroid/view/ViewGroup;)V", "carouselView", "Lcom/go/disney/disneycruise/widget/CarouselView;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "bind", "", "item", "Lcom/go/disney/disneycruise/widget/CarouselItem;", "onPageSelected", "pos", "", "title", "", "pages", "carouselPageAccessibilitySetup", "carouselTitle", "carouselPage", "resumeAnimation", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder implements CarouselView.OnCarouselPageListener {
        private final AccessibilityManager accessibilityManager;
        private final CarouselView carouselView;
        final /* synthetic */ VacationPlanningCarouselDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(VacationPlanningCarouselDelegate vacationPlanningCarouselDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_vacation_planning_carousel, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = vacationPlanningCarouselDelegate;
            Object objFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.carousel_images);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.carouselView = (CarouselView) objFindViewById;
            Object systemService = ((RecyclerView.ViewHolder) this).itemView.getContext().getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            this.accessibilityManager = (AccessibilityManager) systemService;
        }

        public final void bind(CarouselItem item) {
            if (!this.carouselView.getIsEmpty() || this.carouselView.getAnimStarted()) {
                return;
            }
            Intrinsics.checkNotNull(item);
            List<CarouselPage> pages = item.getPages();
            if (pages != null && !pages.isEmpty()) {
                carouselPageAccessibilitySetup(item.getPages().get(0).getTitle(), 1, item.getPages().size());
            }
            CarouselView carouselView = this.carouselView;
            LifecycleOwner lifecycleOwner = item.getLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(lifecycleOwner, "getLifecycleOwner(...)");
            carouselView.setLifecycleOwner(lifecycleOwner);
            this.carouselView.setPlaceholderResId(item.getPlaceholderResId());
            this.carouselView.setProgressAnimationEnabled((this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled()) ? false : true);
            this.carouselView.setFromAdapter(true);
            CarouselView carouselView2 = this.carouselView;
            List<CarouselPage> pages2 = item.getPages();
            Intrinsics.checkNotNullExpressionValue(pages2, "getPages(...)");
            carouselView2.setPages(pages2);
            this.carouselView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningCarouselDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VacationPlanningCarouselDelegate.ViewHolder.bind$lambda$0(this.f$0);
                }
            }, 250L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(ViewHolder viewHolder) {
            viewHolder.carouselView.sendAccessibilityEvent(8);
        }

        @Override // com.go.disney.disneycruise.widget.CarouselView.OnCarouselPageListener
        public void onPageSelected(int pos, String title, int pages) {
            this.this$0.listener.onPageSelected(pos, title, pages);
            carouselPageAccessibilitySetup(title, pos, pages);
            this.carouselView.setProgressAnimationEnabled((this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled()) ? false : true);
        }

        private final void carouselPageAccessibilitySetup(String carouselTitle, int carouselPage, int pages) {
            this.carouselView.setContentDescription(carouselTitle + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.accessibility_carousel_page, Integer.valueOf(carouselPage), Integer.valueOf(pages)));
        }

        public final void resumeAnimation() {
            if (this.carouselView.getAnimStarted()) {
                if (!this.carouselView.getResumedFromForeground() && this.carouselView.getIsProgressAnimationEnabled() && this.carouselView.getAnimStarted()) {
                    if (!this.carouselView.getFromBackground() && !this.carouselView.getFirstPage()) {
                        this.carouselView.resumeFromAdapter();
                        return;
                    } else {
                        this.carouselView.setFromBackground(false);
                        this.carouselView.setResumedFromForeground(true);
                        return;
                    }
                }
                if (this.carouselView.getResumedFromForeground()) {
                    this.carouselView.setResumedFromForeground(false);
                    this.carouselView.setForegroundFromAdapter();
                    return;
                }
                return;
            }
            this.carouselView.start();
            this.carouselView.setOnPageChangeListener(this);
        }
    }
}
