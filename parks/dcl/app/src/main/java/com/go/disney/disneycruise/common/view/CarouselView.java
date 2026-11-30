package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.common.adapter.CardCarouselRM;
import com.go.disney.disneycruise.common.adapter.CarouselCardItemDA;
import com.go.disney.disneycruise.common.adapter.CarouselCardItemRM;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.model.CarouselCard;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.inmobile.MMEConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CarouselView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u001a\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J4\u0010\u001e\u001a.\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030 0\u001fj\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030 `!H\u0002J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CarouselView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "delegateEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", MMEConstants.ML_MODEL, "Lcom/go/disney/disneycruise/common/adapter/CardCarouselRM;", "viewedCards", "Landroid/util/SparseArray;", "", "carouselCardRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "sendPresentationEvents", "", "start", "end", "render", "setRecyclerItems", "cardsData", "", "Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemRM;", "getCarouselAdapterData", "Ljava/util/HashMap;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lkotlin/collections/HashMap;", "setEventListener", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselView.kt\ncom/go/disney/disneycruise/common/view/CarouselView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1567#2:162\n1598#2,4:163\n*S KotlinDebug\n*F\n+ 1 CarouselView.kt\ncom/go/disney/disneycruise/common/view/CarouselView\n*L\n124#1:162\n124#1:163,4\n*E\n"})
public final class CarouselView extends ConstraintLayout {
    private DclBaseAdapter adapter;
    private final RecyclerView carouselCardRecyclerView;
    private DelegateCarouselEventListener delegateEventListener;
    private CardCarouselRM model;
    private SparseArray<Boolean> viewedCards;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarouselView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CarouselView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarouselView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewedCards = new SparseArray<>();
        LayoutInflater.from(context).inflate(R$layout.view_carousel, (ViewGroup) this, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.carouselCardRecyclerView);
        this.carouselCardRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        DclBaseAdapter dclBaseAdapter = new DclBaseAdapter(getCarouselAdapterData(), context);
        this.adapter = dclBaseAdapter;
        recyclerView.setAdapter(dclBaseAdapter);
        recyclerView.setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(recyclerView) { // from class: com.go.disney.disneycruise.common.view.CarouselView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void sendAccessibilityEventUnchecked(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 32768) {
                    int i2 = Integer.parseInt(child.getTag().toString());
                    RecyclerView.LayoutManager layoutManager = CarouselView.this.carouselCardRecyclerView.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i2, 100);
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }

            @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCollectionInfo(null);
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.go.disney.disneycruise.common.view.CarouselView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
                if (linearLayoutManager != null) {
                    CarouselView carouselView = CarouselView.this;
                    if (carouselView.carouselCardRecyclerView.isShown()) {
                        carouselView.sendPresentationEvents(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastCompletelyVisibleItemPosition());
                    }
                }
            }
        });
    }

    public final void sendPresentationEvents(int start, int end) {
        List<CarouselCard> carouselCards;
        List<CarouselCard> carouselCards2;
        CarouselCard carouselCard;
        CardCarouselRM cardCarouselRM = this.model;
        if (cardCarouselRM == null || cardCarouselRM == null || (carouselCards = cardCarouselRM.getCarouselCards()) == null || !(!carouselCards.isEmpty()) || start > end) {
            return;
        }
        while (true) {
            if (!this.viewedCards.get(start, Boolean.FALSE).booleanValue()) {
                DelegateCarouselEventListener delegateCarouselEventListener = this.delegateEventListener;
                if (delegateCarouselEventListener != null) {
                    CardCarouselRM cardCarouselRM2 = this.model;
                    delegateCarouselEventListener.onItemVisibleEvent(1202, (cardCarouselRM2 == null || (carouselCards2 = cardCarouselRM2.getCarouselCards()) == null || (carouselCard = carouselCards2.get(start)) == null) ? null : carouselCard.getPresentationAnalytics());
                }
                this.viewedCards.put(start, Boolean.TRUE);
            }
            if (start == end) {
                return;
            } else {
                start++;
            }
        }
    }

    public final void render(CardCarouselRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        if (model.getCarouselCards() == null || model.getCarouselCards().isEmpty()) {
            return;
        }
        List<CarouselCard> carouselCards = model.getCarouselCards();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(carouselCards, 10));
        int i = 0;
        for (Object obj : carouselCards) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new CarouselCardItemRM((CarouselCard) obj, i, model.getCarouselCards().size()));
            i = i2;
        }
        setRecyclerItems(arrayList);
    }

    private final void setRecyclerItems(List<CarouselCardItemRM> cardsData) {
        this.adapter.setItems(cardsData);
    }

    private final HashMap<Integer, DelegateAdapter<?, ?>> getCarouselAdapterData() {
        HashMap<Integer, DelegateAdapter<?, ?>> map = new HashMap<>();
        map.put(167, new CarouselCardItemDA(new DelegateCarouselEventListener() { // from class: com.go.disney.disneycruise.common.view.CarouselView$getCarouselAdapterData$1$1
            @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
            public void onItemVisibleEvent(int actionEventId, Object analytics) {
            }

            @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
            public void onClickEvent(int actionEventId, Object action) {
                DelegateCarouselEventListener delegateCarouselEventListener = this.this$0.delegateEventListener;
                if (delegateCarouselEventListener != null) {
                    delegateCarouselEventListener.onClickEvent(actionEventId, action);
                }
            }
        }));
        return map;
    }

    public final void setEventListener(DelegateCarouselEventListener delegateEventListener) {
        Intrinsics.checkNotNullParameter(delegateEventListener, "delegateEventListener");
        this.delegateEventListener = delegateEventListener;
    }
}
