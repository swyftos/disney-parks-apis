package com.go.disney.disneycruise.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0093\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006\u0093\u0001\u0094\u0001\u0095\u0001B'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J!\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0019J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u000fJ\u0015\u0010)\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u001b\u00101\u001a\u00020\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\r2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\t¢\u0006\u0004\b8\u0010%J\u0015\u00109\u001a\u00020\r2\u0006\u00107\u001a\u00020\t¢\u0006\u0004\b9\u0010%J\u0015\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u001c¢\u0006\u0004\b;\u0010*J\u0015\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u001c¢\u0006\u0004\b=\u0010*J\u0015\u0010>\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u001c¢\u0006\u0004\b>\u0010*J\u0015\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u00020\t¢\u0006\u0004\b@\u0010%J\r\u0010A\u001a\u00020\r¢\u0006\u0004\bA\u0010\u000fJ!\u0010C\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010B\u001a\u00020\u001c¢\u0006\u0004\bC\u0010\u001fJ\r\u0010D\u001a\u00020\r¢\u0006\u0004\bD\u0010\u000fJ\r\u0010E\u001a\u00020\r¢\u0006\u0004\bE\u0010\u000fJ\r\u0010F\u001a\u00020\r¢\u0006\u0004\bF\u0010\u000fJ\u000f\u0010G\u001a\u00020\rH\u0007¢\u0006\u0004\bG\u0010\u000fJ\u000f\u0010H\u001a\u00020\rH\u0007¢\u0006\u0004\bH\u0010\u000fJ\r\u0010I\u001a\u00020\r¢\u0006\u0004\bI\u0010\u000fJ\u0011\u0010K\u001a\u0004\u0018\u00010JH\u0015¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\r2\u0006\u0010M\u001a\u00020JH\u0014¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\r2\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bS\u0010RJ\u0017\u0010T\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\bT\u0010%J\u0017\u0010U\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\bU\u0010%J\u0017\u0010X\u001a\u00020\u001c2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001e\u0010a\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001c\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00130c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010bR\u0016\u0010:\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010eR\u0016\u0010<\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010eR\u0016\u0010)\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010eR\u0016\u0010f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010[R\u0016\u0010g\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010[R\u0014\u0010h\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010[R\u0016\u0010?\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010[R\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010eR\"\u0010v\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010e\u001a\u0004\bv\u0010w\"\u0004\bx\u0010*R\"\u0010y\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010e\u001a\u0004\bz\u0010w\"\u0004\b{\u0010*R\"\u0010|\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010e\u001a\u0004\b}\u0010w\"\u0004\b~\u0010*R$\u0010\u007f\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010e\u001a\u0005\b\u0080\u0001\u0010w\"\u0005\b\u0081\u0001\u0010*R&\u0010\u0082\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010e\u001a\u0005\b\u0083\u0001\u0010w\"\u0005\b\u0084\u0001\u0010*R&\u0010\u0085\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010e\u001a\u0005\b\u0086\u0001\u0010w\"\u0005\b\u0087\u0001\u0010*R&\u0010\u0088\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010e\u001a\u0005\b\u0088\u0001\u0010w\"\u0005\b\u0089\u0001\u0010*R&\u0010\u008a\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010e\u001a\u0005\b\u008b\u0001\u0010w\"\u0005\b\u008c\u0001\u0010*R$\u0010>\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b>\u0010e\u001a\u0005\b\u008d\u0001\u0010w\"\u0005\b\u008e\u0001\u0010*R\u0019\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u008f\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0096\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/go/disney/disneycruise/widget/CarouselProgressView$ProgressViewListener;", "Lcom/go/disney/disneycruise/widget/CarouselListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initRecyclerView", "()V", "addProgressViews", "Lcom/go/disney/disneycruise/widget/CarouselPage;", "carouselPage", "Lcom/go/disney/disneycruise/widget/CarouselProgressView;", "createProgressView", "(Lcom/go/disney/disneycruise/widget/CarouselPage;)Lcom/go/disney/disneycruise/widget/CarouselProgressView;", "changeIndicatorsEmptyColor", "changeIndicatorsProgressColor", "getScreenWidth", "()I", "getProgressSize", "position", "", "smoothScrollToPosition", "setCarouselPosition", "(IZ)V", "getNextPosition", "(I)I", "getCurrentPosition", "getRealPosition", "pauseItem", "(I)V", "resumeItem", "addOnItemTouchListener", "addOnScrollListener", "showIndicators", "(Z)V", "Lcom/go/disney/disneycruise/widget/CarouselView$OnCarouselPageListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnPageChangeListener", "(Lcom/go/disney/disneycruise/widget/CarouselView$OnCarouselPageListener;)V", "", "carouselPages", "setPages", "(Ljava/util/List;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "setLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "color", "setIndicatorEmptyColor", "setIndicatorProgressColor", "swipeCanceled", "setSwipeCanceled", "userInteractionEnabled", "setUserInteractionEnabled", "showTitle", "placeholderResId", "setPlaceholderResId", "start", "withAnimation", "validateProgressPosition", "pause", "resume", "resumeFromAdapter", "setForeground", "setBackground", "setForegroundFromAdapter", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "carouselProgressView", "onAnimationEnd", "(Lcom/go/disney/disneycruise/widget/CarouselProgressView;)V", "onProgressTap", "onItemLongPress", "onItemTouchedUp", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "lastPageSelected", "I", "Landroid/widget/LinearLayout;", "progressContainer", "Landroid/widget/LinearLayout;", "carouselContext", "Landroid/content/Context;", "carouselPageList", "Ljava/util/List;", "", "progressViewList", "Z", "indicatorEmptyColor", "indicatorProgressColor", "titleTextAppearance", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "Lcom/go/disney/disneycruise/widget/CarouselAdapter;", "carouselAdapter", "Lcom/go/disney/disneycruise/widget/CarouselAdapter;", "Landroidx/recyclerview/widget/PagerSnapHelper;", "snapHelper", "Landroidx/recyclerview/widget/PagerSnapHelper;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "pausedAnim", "isProgressAnimationEnabled", "()Z", "setProgressAnimationEnabled", "resumedFromForeground", "getResumedFromForeground", "setResumedFromForeground", "fromBackground", "getFromBackground", "setFromBackground", "fromAdapter", "getFromAdapter", "setFromAdapter", "animStarted", "getAnimStarted", "setAnimStarted", "firstPage", "getFirstPage", "setFirstPage", "isEmpty", "setEmpty", "showShadow", "getShowShadow", "setShowShadow", "getShowTitle", "setShowTitle", "Lcom/go/disney/disneycruise/widget/CarouselView$OnCarouselPageListener;", "Landroidx/recyclerview/widget/RecyclerView;", "rvCarousel", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "SavedState", "OnCarouselPageListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CarouselView extends ConstraintLayout implements LifecycleObserver, CarouselProgressView.ProgressViewListener, CarouselListener {
    private final AccessibilityManager accessibilityManager;
    private boolean animStarted;
    private CarouselAdapter carouselAdapter;
    private Context carouselContext;
    private List<CarouselPage> carouselPageList;
    private boolean firstPage;
    private boolean fromAdapter;
    private boolean fromBackground;
    private int indicatorEmptyColor;
    private int indicatorProgressColor;
    private boolean isEmpty;
    private boolean isProgressAnimationEnabled;
    private int lastPageSelected;
    private LinearLayoutManager layoutManager;
    private OnCarouselPageListener listener;
    private boolean pausedAnim;
    private int placeholderResId;
    private final LinearLayout progressContainer;
    private List<CarouselProgressView> progressViewList;
    private boolean resumedFromForeground;
    private final RecyclerView rvCarousel;
    private boolean showIndicators;
    private boolean showShadow;
    private boolean showTitle;
    private PagerSnapHelper snapHelper;
    private boolean swipeCanceled;
    private final int titleTextAppearance;
    private boolean userInteractionEnabled;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CarouselView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselView$OnCarouselPageListener;", "", "onPageSelected", "", "pos", "", "title", "", "pages", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnCarouselPageListener {
        void onPageSelected(int pos, String title, int pages);
    }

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
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CarouselView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.progressViewList = new ArrayList();
        this.snapHelper = new PagerSnapHelper();
        this.isProgressAnimationEnabled = true;
        this.firstPage = true;
        this.isEmpty = true;
        View.inflate(context, R$layout.layout_carousel, this);
        this.rvCarousel = findViewById(R$id.rvCarousel);
        setFocusableInTouchMode(true);
        setImportantForAccessibility(1);
        this.progressContainer = (LinearLayout) findViewById(R$id.progress_view_container);
        this.carouselContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CarouselView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.indicatorEmptyColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CarouselView_indicatorEmptyColor, 0);
        this.indicatorProgressColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CarouselView_indicatorProgressColor, 0);
        this.showIndicators = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CarouselView_showIndicators, true);
        this.showShadow = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CarouselView_showTitleShadow, true);
        this.showTitle = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CarouselView_showTitle, true);
        this.swipeCanceled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CarouselView_cancelSwipe, false);
        this.userInteractionEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CarouselView_enableUserInteraction, true);
        this.titleTextAppearance = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CarouselView_titleTextAppearance, -1);
        this.placeholderResId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CarouselView_placeholderResId, 0);
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        typedArrayObtainStyledAttributes.recycle();
        initRecyclerView();
        showIndicators(this.showIndicators);
    }

    /* JADX INFO: renamed from: isProgressAnimationEnabled, reason: from getter */
    public final boolean getIsProgressAnimationEnabled() {
        return this.isProgressAnimationEnabled;
    }

    public final void setProgressAnimationEnabled(boolean z) {
        this.isProgressAnimationEnabled = z;
    }

    public final boolean getResumedFromForeground() {
        return this.resumedFromForeground;
    }

    public final void setResumedFromForeground(boolean z) {
        this.resumedFromForeground = z;
    }

    public final boolean getFromBackground() {
        return this.fromBackground;
    }

    public final void setFromBackground(boolean z) {
        this.fromBackground = z;
    }

    public final boolean getFromAdapter() {
        return this.fromAdapter;
    }

    public final void setFromAdapter(boolean z) {
        this.fromAdapter = z;
    }

    public final boolean getAnimStarted() {
        return this.animStarted;
    }

    public final void setAnimStarted(boolean z) {
        this.animStarted = z;
    }

    public final boolean getFirstPage() {
        return this.firstPage;
    }

    public final void setFirstPage(boolean z) {
        this.firstPage = z;
    }

    /* JADX INFO: renamed from: isEmpty, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    public final void setEmpty(boolean z) {
        this.isEmpty = z;
    }

    public final boolean getShowShadow() {
        return this.showShadow;
    }

    public final void setShowShadow(boolean z) {
        this.showShadow = z;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final void setShowTitle(boolean z) {
        this.showTitle = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initRecyclerView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.layoutManager = linearLayoutManager;
        this.rvCarousel.setLayoutManager(linearLayoutManager);
        this.rvCarousel.setHasFixedSize(true);
        this.snapHelper.attachToRecyclerView(this.rvCarousel);
        addOnScrollListener();
        addOnItemTouchListener();
    }

    public final void showIndicators(boolean showIndicators) {
        this.showIndicators = showIndicators;
        if (showIndicators) {
            this.progressContainer.setVisibility(0);
        } else {
            this.progressContainer.setVisibility(4);
        }
    }

    public final void setOnPageChangeListener(OnCarouselPageListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = listener;
    }

    public final void setPages(List<CarouselPage> carouselPages) {
        Intrinsics.checkNotNullParameter(carouselPages, "carouselPages");
        this.carouselPageList = carouselPages;
        CarouselAdapter carouselAdapter = new CarouselAdapter(carouselPages, new CarouselPageProperties(this.showTitle, this.showShadow, this.placeholderResId), this);
        this.carouselAdapter = carouselAdapter;
        this.rvCarousel.setAdapter(carouselAdapter);
        addProgressViews();
        this.isEmpty = false;
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public final void setIndicatorEmptyColor(int color) {
        this.indicatorEmptyColor = color;
        changeIndicatorsEmptyColor();
    }

    public final void setIndicatorProgressColor(int color) {
        this.indicatorProgressColor = color;
        changeIndicatorsProgressColor();
    }

    public final void setSwipeCanceled(boolean swipeCanceled) {
        this.swipeCanceled = swipeCanceled;
    }

    public final void setUserInteractionEnabled(boolean userInteractionEnabled) {
        this.userInteractionEnabled = userInteractionEnabled;
    }

    public final void showTitle(boolean showTitle) {
        this.showTitle = showTitle;
    }

    public final void setPlaceholderResId(int placeholderResId) {
        this.placeholderResId = placeholderResId;
    }

    private final void addProgressViews() {
        List<CarouselPage> list = this.carouselPageList;
        Intrinsics.checkNotNull(list);
        if (list.size() > 1) {
            this.progressViewList = new ArrayList();
            this.progressContainer.removeAllViews();
            List<CarouselPage> list2 = this.carouselPageList;
            Intrinsics.checkNotNull(list2);
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                List<CarouselPage> list3 = this.carouselPageList;
                Intrinsics.checkNotNull(list3);
                CarouselProgressView carouselProgressViewCreateProgressView = createProgressView(list3.get(i));
                this.progressContainer.addView(carouselProgressViewCreateProgressView);
                this.progressViewList.add(carouselProgressViewCreateProgressView);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CarouselProgressView createProgressView(CarouselPage carouselPage) {
        int progressSize = getProgressSize();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CarouselProgressView carouselProgressView = new CarouselProgressView(context, null, 0, 6, null);
        carouselProgressView.setLayoutParams(new ConstraintLayout.LayoutParams(progressSize, -1));
        carouselProgressView.setTransitionDuration(carouselPage.getDuration());
        carouselProgressView.setProgressViewListener(this);
        int i = this.indicatorEmptyColor;
        if (i != 0) {
            carouselProgressView.setIndicatorEmptyColor(i);
        }
        int i2 = this.indicatorProgressColor;
        if (i2 != 0) {
            carouselProgressView.setIndicatorProgressColor(i2);
        }
        return carouselProgressView;
    }

    private final void changeIndicatorsEmptyColor() {
        if (this.progressViewList.isEmpty()) {
            return;
        }
        int size = this.progressViewList.size();
        for (int i = 0; i < size; i++) {
            this.progressViewList.get(i).setIndicatorEmptyColor(this.indicatorEmptyColor);
        }
    }

    private final void changeIndicatorsProgressColor() {
        if (this.progressViewList.isEmpty()) {
            return;
        }
        int size = this.progressViewList.size();
        for (int i = 0; i < size; i++) {
            this.progressViewList.get(i).setIndicatorProgressColor(this.indicatorProgressColor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getScreenWidth() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    private final int getProgressSize() {
        int screenWidth = getScreenWidth();
        List<CarouselPage> list = this.carouselPageList;
        Intrinsics.checkNotNull(list);
        return screenWidth / list.size();
    }

    public final void start() {
        CarouselPage carouselPage;
        if (this.progressViewList.size() > 1) {
            RecyclerView recyclerView = this.rvCarousel;
            List<CarouselPage> list = this.carouselPageList;
            Intrinsics.checkNotNull(list);
            recyclerView.scrollToPosition(list.size() * 1000);
            int size = 0;
            if (!this.progressViewList.isEmpty() && this.isProgressAnimationEnabled) {
                this.progressViewList.get(0).startAnimation();
            } else {
                this.progressViewList.get(0).completeAnimation(false);
                OnCarouselPageListener onCarouselPageListener = this.listener;
                if (onCarouselPageListener != null) {
                    List<CarouselPage> list2 = this.carouselPageList;
                    String title = (list2 == null || (carouselPage = list2.get(0)) == null) ? null : carouselPage.getTitle();
                    List<CarouselPage> list3 = this.carouselPageList;
                    if (list3 != null) {
                        Intrinsics.checkNotNull(list3);
                        size = list3.size();
                    }
                    onCarouselPageListener.onPageSelected(1, title, size);
                }
            }
        }
        this.animStarted = true;
    }

    static /* synthetic */ void setCarouselPosition$default(CarouselView carouselView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        carouselView.setCarouselPosition(i, z);
    }

    private final void setCarouselPosition(int position, boolean smoothScrollToPosition) {
        if (smoothScrollToPosition) {
            this.rvCarousel.smoothScrollToPosition(position);
        } else {
            this.rvCarousel.scrollToPosition(position);
        }
    }

    private final int getNextPosition(int position) {
        List<CarouselPage> list = this.carouselPageList;
        Intrinsics.checkNotNull(list);
        int size = (position % list.size()) + 1;
        List<CarouselPage> list2 = this.carouselPageList;
        Intrinsics.checkNotNull(list2);
        if (size <= list2.size()) {
            return position + 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentPosition() {
        List<CarouselPage> list = this.carouselPageList;
        Intrinsics.checkNotNull(list);
        if (list.isEmpty()) {
            return 0;
        }
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        List<CarouselPage> list2 = this.carouselPageList;
        Intrinsics.checkNotNull(list2);
        return iFindFirstVisibleItemPosition % list2.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getRealPosition(int position) {
        List<CarouselPage> list = this.carouselPageList;
        Intrinsics.checkNotNull(list);
        if (list.isEmpty()) {
            return 0;
        }
        List<CarouselPage> list2 = this.carouselPageList;
        Intrinsics.checkNotNull(list2);
        if (position % list2.size() == -1) {
            return 0;
        }
        List<CarouselPage> list3 = this.carouselPageList;
        Intrinsics.checkNotNull(list3);
        return position % list3.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseItem(int position) {
        if (this.progressViewList.isEmpty()) {
            return;
        }
        this.progressViewList.get(position).pauseAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumeItem(int position) {
        if (this.progressViewList.isEmpty()) {
            return;
        }
        this.progressViewList.get(position).resumeAnimation();
    }

    public static /* synthetic */ void validateProgressPosition$default(CarouselView carouselView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        carouselView.validateProgressPosition(i, z);
    }

    public final void validateProgressPosition(int position, boolean withAnimation) {
        if (position == -1) {
            position = getCurrentPosition();
        }
        if (this.lastPageSelected == 0) {
            List<CarouselPage> list = this.carouselPageList;
            Intrinsics.checkNotNull(list);
            if (position == list.size() - 1) {
                List<CarouselPage> list2 = this.carouselPageList;
                Intrinsics.checkNotNull(list2);
                int size = list2.size() - 1;
                for (int i = 0; i < size; i++) {
                    CarouselProgressView.completeAnimation$default(this.progressViewList.get(i), false, 1, null);
                }
                return;
            }
        }
        if (position > 0) {
            for (int i2 = position - 1; -1 < i2; i2--) {
                CarouselProgressView.completeAnimation$default(this.progressViewList.get(i2), false, 1, null);
            }
        }
        List<CarouselPage> list3 = this.carouselPageList;
        Intrinsics.checkNotNull(list3);
        int size2 = list3.size();
        for (int i3 = position + 1; i3 < size2; i3++) {
            if (i3 < this.progressViewList.size()) {
                this.progressViewList.get(i3).stopAnimation();
            }
        }
    }

    public final void pause() {
        if (this.progressViewList.isEmpty()) {
            return;
        }
        pauseItem(getCurrentPosition());
    }

    public final void resume() {
        if (this.progressViewList.isEmpty()) {
            return;
        }
        resumeItem(getCurrentPosition());
    }

    public final void resumeFromAdapter() {
        int currentPosition;
        if (this.progressViewList.isEmpty()) {
            return;
        }
        List<CarouselProgressView> list = this.progressViewList;
        if (getCurrentPosition() == -1) {
            currentPosition = this.lastPageSelected;
        } else {
            currentPosition = getCurrentPosition();
        }
        list.get(currentPosition).resumeAnimationFromAdapter();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void setForeground() {
        if (this.progressViewList.size() <= 0 || this.fromAdapter) {
            return;
        }
        this.progressViewList.get(getRealPosition(getCurrentPosition())).setForeground();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void setBackground() {
        if (this.progressViewList.size() > 0) {
            int size = this.progressViewList.size();
            for (int i = 0; i < size; i++) {
                this.progressViewList.get(i).setBackground();
            }
        }
        this.fromBackground = true;
    }

    public final void setForegroundFromAdapter() {
        if (this.progressViewList.size() > 0) {
            this.progressViewList.get(getCurrentPosition()).setForeground();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super/*android.view.View*/.onSaveInstanceState());
        savedState.setLastPageSelected(this.lastPageSelected);
        return savedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof SavedState)) {
            super/*android.view.View*/.onRestoreInstanceState(state);
            return;
        }
        SavedState savedState = (SavedState) state;
        super/*android.view.View*/.onRestoreInstanceState(savedState.getSuperState());
        this.lastPageSelected = savedState.getLastPageSelected();
    }

    @Override // com.go.disney.disneycruise.widget.CarouselProgressView.ProgressViewListener
    public void onAnimationEnd(CarouselProgressView carouselProgressView) {
        Intrinsics.checkNotNullParameter(carouselProgressView, "carouselProgressView");
        if (this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        setCarouselPosition$default(this, getNextPosition(linearLayoutManager.findFirstVisibleItemPosition()), false, 2, null);
    }

    @Override // com.go.disney.disneycruise.widget.CarouselProgressView.ProgressViewListener
    public void onProgressTap(CarouselProgressView carouselProgressView) {
        int currentPosition;
        int realPosition;
        int iFindFirstVisibleItemPosition;
        Intrinsics.checkNotNullParameter(carouselProgressView, "carouselProgressView");
        if (!this.userInteractionEnabled || (currentPosition = getCurrentPosition()) == (realPosition = getRealPosition(this.progressViewList.indexOf(carouselProgressView)))) {
            return;
        }
        if (currentPosition > realPosition) {
            LinearLayoutManager linearLayoutManager = this.layoutManager;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager = null;
            }
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition() - (currentPosition - realPosition);
        } else {
            LinearLayoutManager linearLayoutManager2 = this.layoutManager;
            if (linearLayoutManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager2 = null;
            }
            iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition() + (realPosition - currentPosition);
        }
        setCarouselPosition(iFindFirstVisibleItemPosition, false);
        validateProgressPosition$default(this, getRealPosition(iFindFirstVisibleItemPosition), false, 2, null);
        this.progressViewList.get(getRealPosition(iFindFirstVisibleItemPosition)).startAnimation();
        this.lastPageSelected = getRealPosition(iFindFirstVisibleItemPosition);
    }

    private final void addOnItemTouchListener() {
        this.rvCarousel.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() { // from class: com.go.disney.disneycruise.widget.CarouselView.addOnItemTouchListener.1
            public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                if (!CarouselView.this.userInteractionEnabled || CarouselView.this.swipeCanceled) {
                    return true;
                }
                return super.onInterceptTouchEvent(rv, e);
            }
        });
    }

    private final void addOnScrollListener() {
        this.rvCarousel.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.go.disney.disneycruise.widget.CarouselView.addOnScrollListener.1
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                int size;
                CarouselPage carouselPage;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState != 0) {
                    if (newState != 1) {
                        return;
                    }
                    CarouselView.this.pausedAnim = true;
                    CarouselView carouselView = CarouselView.this;
                    carouselView.pauseItem(carouselView.getRealPosition(carouselView.lastPageSelected));
                    return;
                }
                if (CarouselView.this.lastPageSelected != CarouselView.this.getCurrentPosition()) {
                    OnCarouselPageListener onCarouselPageListener = CarouselView.this.listener;
                    if (onCarouselPageListener != null) {
                        int currentPosition = CarouselView.this.getCurrentPosition() + 1;
                        List list = CarouselView.this.carouselPageList;
                        String title = (list == null || (carouselPage = (CarouselPage) list.get(CarouselView.this.getCurrentPosition())) == null) ? null : carouselPage.getTitle();
                        if (CarouselView.this.carouselPageList != null) {
                            List list2 = CarouselView.this.carouselPageList;
                            Intrinsics.checkNotNull(list2);
                            size = list2.size();
                        } else {
                            size = 0;
                        }
                        onCarouselPageListener.onPageSelected(currentPosition, title, size);
                    }
                    if (CarouselView.this.pausedAnim) {
                        List list3 = CarouselView.this.progressViewList;
                        CarouselView carouselView2 = CarouselView.this;
                        CarouselProgressView.completeAnimation$default((CarouselProgressView) list3.get(carouselView2.getRealPosition(carouselView2.lastPageSelected)), false, 1, null);
                        CarouselView.this.pausedAnim = false;
                    }
                    if (CarouselView.this.getCurrentPosition() > 0) {
                        CarouselView.this.setFirstPage(false);
                    }
                    if (CarouselView.this.getIsProgressAnimationEnabled()) {
                        List list4 = CarouselView.this.progressViewList;
                        CarouselView carouselView3 = CarouselView.this;
                        LinearLayoutManager linearLayoutManager = carouselView3.layoutManager;
                        if (linearLayoutManager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                            linearLayoutManager = null;
                        }
                        ((CarouselProgressView) list4.get(carouselView3.getRealPosition(linearLayoutManager.findFirstVisibleItemPosition()))).startAnimation();
                    } else {
                        List list5 = CarouselView.this.progressViewList;
                        CarouselView carouselView4 = CarouselView.this;
                        LinearLayoutManager linearLayoutManager2 = carouselView4.layoutManager;
                        if (linearLayoutManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                            linearLayoutManager2 = null;
                        }
                        CarouselProgressView.completeAnimation$default((CarouselProgressView) list5.get(carouselView4.getRealPosition(linearLayoutManager2.findFirstVisibleItemPosition())), false, 1, null);
                    }
                    CarouselView.validateProgressPosition$default(CarouselView.this, 0, false, 1, null);
                    CarouselView carouselView5 = CarouselView.this;
                    carouselView5.lastPageSelected = carouselView5.getCurrentPosition();
                    return;
                }
                CarouselView.this.pausedAnim = false;
                CarouselView carouselView6 = CarouselView.this;
                carouselView6.resumeItem(carouselView6.getRealPosition(carouselView6.lastPageSelected));
            }
        });
    }

    @Override // com.go.disney.disneycruise.widget.CarouselListener
    public void onItemLongPress(int position) {
        if (this.userInteractionEnabled) {
            pause();
        }
    }

    @Override // com.go.disney.disneycruise.widget.CarouselListener
    public void onItemTouchedUp(int position) {
        if (this.userInteractionEnabled) {
            resume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.userInteractionEnabled) {
            return super/*android.view.ViewGroup*/.onInterceptTouchEvent(ev);
        }
        super/*android.view.View*/.onTouchEvent(ev);
        return false;
    }

    /* JADX INFO: compiled from: CarouselView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselView$SavedState;", "Landroid/view/View$BaseSavedState;", "superState", "Landroid/os/Parcelable;", "<init>", "(Landroid/os/Parcelable;)V", "in", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "lastPageSelected", "", "getLastPageSelected", "()I", "setLastPageSelected", "(I)V", "writeToParcel", "", "out", "flags", "describeContents", "CREATOR", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class SavedState extends View.BaseSavedState {
        private int lastPageSelected;

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public /* synthetic */ SavedState(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final int getLastPageSelected() {
            return this.lastPageSelected;
        }

        public final void setLastPageSelected(int i) {
            this.lastPageSelected = i;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.lastPageSelected = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            super.writeToParcel(out, flags);
            out.writeInt(this.lastPageSelected);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.widget.CarouselView$SavedState$CREATOR, reason: from kotlin metadata */
        /* JADX INFO: compiled from: CarouselView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselView$SavedState$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/go/disney/disneycruise/widget/CarouselView$SavedState;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/go/disney/disneycruise/widget/CarouselView$SavedState;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Companion implements Parcelable.Creator<SavedState> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SavedState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }
    }
}
