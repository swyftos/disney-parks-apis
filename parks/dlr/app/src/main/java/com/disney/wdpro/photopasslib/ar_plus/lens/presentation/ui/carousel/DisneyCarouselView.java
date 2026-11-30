package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ExpandIconView;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.snap.camerakit.support.widget.SnapButtonView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001pB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u0015\u0010(\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u000fJ\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\fJ\r\u0010,\u001a\u00020\u0014¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\n¢\u0006\u0004\b.\u0010\fJ\u0015\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0014¢\u0006\u0004\b0\u0010#J\u001b\u00104\u001a\u00020\n2\f\u00103\u001a\b\u0012\u0004\u0012\u00020201¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\u0014¢\u0006\u0004\b7\u0010#J\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0014¢\u0006\u0004\b9\u0010#J\r\u0010:\u001a\u00020\u0006¢\u0006\u0004\b:\u0010)J\r\u0010;\u001a\u00020\n¢\u0006\u0004\b;\u0010\fJ\u0017\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ!\u0010I\u001a\u00020\n2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0G¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0014¢\u0006\u0004\bL\u0010#J\u0017\u0010M\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\bM\u0010'J\u0015\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020$¢\u0006\u0004\bO\u0010'J\r\u0010P\u001a\u00020\n¢\u0006\u0004\bP\u0010\fR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\"\u0010h\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010]\u001a\u0004\bi\u0010-\"\u0004\bj\u0010#R\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010kR*\u0010m\u001a\u00020\u00142\u0006\u0010l\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010]\u001a\u0004\bm\u0010-\"\u0004\bn\u0010#R\u0018\u0010!\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010o¨\u0006q"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initViewPagerCallback", "()V", "selectedLensIndex", "setupExploreCtaVisibility", "(I)V", "position", "selectLens", "selectedPosition", "updateAccessibilitySelectedState", "", "isSelected", "updateItemAccessibilitySelectedState", "(IZ)V", "setUpAccessibilityService", "Landroid/view/View;", "viewFocused", "lensFocusedByAccessibility", "(Landroid/view/View;)V", "parent", "viewClicked", "lensClickedByAccessibility", "(Landroid/view/View;Landroid/view/View;)V", "isARPlusExploreEnabled", "setUpCarousel", "(Z)V", "", "contentDescription", "setUpAccessibilityForExploreCTA", "(Ljava/lang/String;)V", "currentIndexItem", "()I", "index", "setupExploreCtaForSingleLens", "isLastItemSelected", "()Z", "unregisterViewPagerCallback", "animateCarousel", "updateAnimateCarousel", "", "Lyk/a;", "lenses", "updateLenses", "(Ljava/util/List;)V", "show", "showExploreLensesCTA", "enabled", "toggleUserInteraction", "heightSpace", "selectDefaultLens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselItem;", "getLensView", "(I)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselItem;", "Lcom/snap/camerakit/support/widget/SnapButtonView$b;", "captureRequestListener", "setCaptureListener", "(Lcom/snap/camerakit/support/widget/SnapButtonView$b;)V", "Lwk/a;", "disneyLensCarouselListener", "setDisneyCarouselListener", "(Lwk/a;)V", "Lkotlin/Function1;", "onClickListener", "setInfoIconListener", "(Lkotlin/jvm/functions/Function1;)V", "isVisible", "setInfoIconVisibility", "setInfoIconContentDescription", "message", "showMessage", "takePhoto", "Landroidx/viewpager2/widget/ViewPager2;", "carouselLens", "Landroidx/viewpager2/widget/ViewPager2;", "Lcom/snap/camerakit/support/widget/SnapButtonView;", "captureButton", "Lcom/snap/camerakit/support/widget/SnapButtonView;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/ExpandIconView;", "infoLensButton", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/ExpandIconView;", "lastAccessibilityIndex", "I", "isUpdatingFromAccessibility", "Z", "Landroid/widget/ImageButton;", "exploreLensesIcon", "Landroid/widget/ImageButton;", "getExploreLensesIcon", "()Landroid/widget/ImageButton;", "setExploreLensesIcon", "(Landroid/widget/ImageButton;)V", "Landroidx/viewpager2/widget/ViewPager2$i;", "viewPagerPageCallback", "Landroidx/viewpager2/widget/ViewPager2$i;", "shouldApplyLensAccessibility", "getShouldApplyLensAccessibility", "setShouldApplyLensAccessibility", "Lwk/a;", "value", "isCarouselEnabled", "setCarouselEnabled", "Ljava/lang/Boolean;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyCarouselView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyCarouselView.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,408:1\n366#2:409\n257#2,2:410\n*S KotlinDebug\n*F\n+ 1 DisneyCarouselView.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselView\n*L\n237#1:409\n183#1:410,2\n*E\n"})
public final class DisneyCarouselView extends FrameLayout {
    public static final int DEFAULT_LENS_POSITION = 0;
    private static final int DEFAULT_PADDING = 0;
    private static final int EXPLORE_CTA_VISIBILITY_END_OFFSET = 3;
    private static final float FULL_ALPHA_OPACITY = 1.0f;
    private static final int SITE_PADDINGS = 2;

    @NotNull
    private SnapButtonView captureButton;

    @NotNull
    private ViewPager2 carouselLens;

    @Nullable
    private wk.a disneyLensCarouselListener;

    @NotNull
    private ImageButton exploreLensesIcon;

    @NotNull
    private ExpandIconView infoLensButton;

    @Nullable
    private Boolean isARPlusExploreEnabled;
    private boolean isCarouselEnabled;
    private boolean isUpdatingFromAccessibility;
    private int lastAccessibilityIndex;
    private boolean shouldApplyLensAccessibility;
    private ViewPager2.i viewPagerPageCallback;
    public static final int $stable = 8;

    @NotNull
    private static final ClosedFloatingPointRange<Float> RANGE_OFFSET_CAROUSEL_ANIMATION = RangesKt.rangeTo(0.0f, 1.0f);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DisneyCarouselView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void currentIndexItem$lambda$0(DisneyCarouselView disneyCarouselView, int i) {
        disneyCarouselView.carouselLens.setCurrentItem(i);
    }

    private final void initViewPagerCallback() {
        if (this.viewPagerPageCallback == null) {
            this.viewPagerPageCallback = new ViewPager2.i() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselView.initViewPagerCallback.1
                /* JADX WARN: Type inference failed for: r10v7, types: [android.view.View, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselItem, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ViewScale] */
                /* JADX WARN: Type inference failed for: r10v9, types: [android.view.View, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselItem, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ViewScale] */
                /* JADX WARN: Type inference failed for: r9v2, types: [android.view.View, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselItem, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ViewScale] */
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                    RecyclerView.h adapter;
                    RecyclerView.h adapter2;
                    RecyclerView.h adapter3;
                    super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                    if (DisneyCarouselView.RANGE_OFFSET_CAROUSEL_ANIMATION.contains(Float.valueOf(positionOffset))) {
                        DisneyCarouselView.this.setupExploreCtaVisibility(position);
                        DisneyCarouselItem lensView = DisneyCarouselView.this.getLensView(position - 1);
                        if (lensView != null) {
                            lensView.setScaleBoth(0.66f);
                            lensView.updateAlpha(1.0f);
                        }
                        ?? lensView2 = DisneyCarouselView.this.getLensView(position);
                        if (lensView2 != 0) {
                            DisneyCarouselView disneyCarouselView = DisneyCarouselView.this;
                            if (Intrinsics.areEqual(disneyCarouselView.isARPlusExploreEnabled, Boolean.TRUE) && (adapter3 = disneyCarouselView.carouselLens.getAdapter()) != null && position == adapter3.getItemCount() - 1) {
                                disneyCarouselView.getExploreLensesIcon().setX(lensView2.getX() + lensView2.getWidth());
                            }
                            lensView2.setScaleBoth(1.0f - (positionOffset * 0.33999997f));
                            lensView2.updateAlpha(positionOffset);
                        }
                        int i = position + 1;
                        ?? lensView3 = DisneyCarouselView.this.getLensView(i);
                        if (lensView3 != 0) {
                            DisneyCarouselView disneyCarouselView2 = DisneyCarouselView.this;
                            if (Intrinsics.areEqual(disneyCarouselView2.isARPlusExploreEnabled, Boolean.TRUE) && (adapter2 = disneyCarouselView2.carouselLens.getAdapter()) != null && i == adapter2.getItemCount() - 1) {
                                disneyCarouselView2.getExploreLensesIcon().setX(lensView3.getX() + lensView3.getWidth());
                            }
                            lensView3.setScaleBoth((0.33999997f * positionOffset) + 0.66f);
                            lensView3.updateAlpha(1.0f - positionOffset);
                        }
                        int i2 = position + 2;
                        ?? lensView4 = DisneyCarouselView.this.getLensView(i2);
                        if (lensView4 != 0) {
                            DisneyCarouselView disneyCarouselView3 = DisneyCarouselView.this;
                            if (Intrinsics.areEqual(disneyCarouselView3.isARPlusExploreEnabled, Boolean.TRUE) && (adapter = disneyCarouselView3.carouselLens.getAdapter()) != null && i2 == adapter.getItemCount() - 1) {
                                disneyCarouselView3.getExploreLensesIcon().setX(lensView4.getX() + lensView4.getWidth());
                            }
                            lensView4.setScaleBoth(0.66f);
                            lensView4.updateAlpha(1.0f);
                        }
                    }
                }

                public void onPageSelected(int position) {
                    super.onPageSelected(position);
                    DisneyCarouselView.this.selectLens(position);
                    DisneyCarouselView.this.setupExploreCtaVisibility(position);
                    DisneyCarouselView.this.updateAccessibilitySelectedState(position);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lensClickedByAccessibility(final View parent, final View viewClicked) {
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.g
            @Override // java.lang.Runnable
            public final void run() {
                DisneyCarouselView.lensClickedByAccessibility$lambda$0(this.a, viewClicked, parent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void lensClickedByAccessibility$lambda$0(DisneyCarouselView disneyCarouselView, View view, View view2) {
        disneyCarouselView.shouldApplyLensAccessibility = true;
        disneyCarouselView.selectLens(disneyCarouselView.carouselLens.getCurrentItem());
        if (view == null || disneyCarouselView.carouselLens.getCurrentItem() == 0) {
            return;
        }
        int i = Integer.parseInt(view.getTag().toString()) + 1;
        disneyCarouselView.infoLensButton.setAccessibilityTraversalAfter(view.getId());
        RecyclerView.h adapter = disneyCarouselView.carouselLens.getAdapter();
        if (i >= (adapter != null ? adapter.getItemCount() : 0)) {
            disneyCarouselView.infoLensButton.setAccessibilityTraversalBefore(disneyCarouselView.captureButton.getId());
        } else if (view2 != null) {
            disneyCarouselView.infoLensButton.setAccessibilityTraversalBefore(view2.findViewWithTag(String.valueOf(i)).getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lensFocusedByAccessibility(View viewFocused) {
        final int i;
        if (viewFocused == null || (i = Integer.parseInt(viewFocused.getTag().toString())) == this.lastAccessibilityIndex || i == this.carouselLens.getCurrentItem() || this.isUpdatingFromAccessibility) {
            return;
        }
        this.lastAccessibilityIndex = i;
        this.isUpdatingFromAccessibility = true;
        viewFocused.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.e
            @Override // java.lang.Runnable
            public final void run() {
                DisneyCarouselView.lensFocusedByAccessibility$lambda$0$0(this.a, i);
            }
        });
        this.shouldApplyLensAccessibility = false;
        wk.a aVar = this.disneyLensCarouselListener;
        if (aVar != null) {
            aVar.clearLens();
        }
        r.d(this.infoLensButton, false, 0L, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lensFocusedByAccessibility$lambda$0$0(DisneyCarouselView disneyCarouselView, int i) {
        disneyCarouselView.carouselLens.m(i, false);
        disneyCarouselView.isUpdatingFromAccessibility = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectLens(int position) {
        yk.a item;
        wk.a aVar;
        RecyclerView.h adapter = this.carouselLens.getAdapter();
        DisneyCarouselPagerAdapter disneyCarouselPagerAdapter = adapter instanceof DisneyCarouselPagerAdapter ? (DisneyCarouselPagerAdapter) adapter : null;
        if (disneyCarouselPagerAdapter == null || (item = disneyCarouselPagerAdapter.getItem(position)) == null || (aVar = this.disneyLensCarouselListener) == null) {
            return;
        }
        aVar.selectLens(item);
    }

    private final void setUpAccessibilityService() {
        this.carouselLens.getChildAt(0).setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselView.setUpAccessibilityService.1
            @Override // android.view.View.AccessibilityDelegate
            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                int eventType = event.getEventType();
                if (eventType == 1) {
                    DisneyCarouselView.this.lensClickedByAccessibility(host, child);
                } else if (eventType == 32768) {
                    DisneyCarouselView.this.lensFocusedByAccessibility(child);
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpCarousel$lambda$0(final DisneyCarouselView disneyCarouselView, boolean z) {
        disneyCarouselView.isARPlusExploreEnabled = Boolean.valueOf(z);
        DisplayMetrics screenMetrics = PhotoPassExtensionsUtils.getScreenMetrics(disneyCarouselView);
        int dimension = (screenMetrics.widthPixels - ((int) disneyCarouselView.getResources().getDimension(R.dimen.lenses_carousel_shutter))) / 2;
        ViewPager2 viewPager2 = disneyCarouselView.carouselLens;
        viewPager2.setAdapter(new DisneyCarouselPagerAdapter(new DisneyCarouselView$setUpCarousel$1$1$1(disneyCarouselView), new MutablePropertyReference0Impl(disneyCarouselView) { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselView$setUpCarousel$1$1$2
            public Object get() {
                return Boolean.valueOf(((DisneyCarouselView) ((CallableReference) this).receiver).getIsCarouselEnabled());
            }

            public void set(Object obj) {
                ((DisneyCarouselView) ((CallableReference) this).receiver).setCarouselEnabled(((Boolean) obj).booleanValue());
            }
        }));
        RecyclerView childAt = viewPager2.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = childAt;
        recyclerView.setPadding(dimension, 0, dimension, 0);
        recyclerView.setClipToPadding(false);
        disneyCarouselView.initViewPagerCallback();
        ViewPager2.i iVar = disneyCarouselView.viewPagerPageCallback;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerPageCallback");
            iVar = null;
        }
        viewPager2.j(iVar);
        r.g(disneyCarouselView.carouselLens, false, 0L, 3, (Object) null);
        r.g(disneyCarouselView.captureButton, false, 0L, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupExploreCtaForSingleLens$lambda$0(DisneyCarouselView disneyCarouselView) {
        disneyCarouselView.exploreLensesIcon.setScaleX(0.66f);
        disneyCarouselView.exploreLensesIcon.setScaleY(0.66f);
        disneyCarouselView.exploreLensesIcon.setX(disneyCarouselView.captureButton.getX() + disneyCarouselView.captureButton.getWidth());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupExploreCtaVisibility(final int selectedLensIndex) {
        final RecyclerView.h adapter;
        if (!Intrinsics.areEqual(this.isARPlusExploreEnabled, Boolean.TRUE) || (adapter = this.carouselLens.getAdapter()) == null) {
            return;
        }
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.h
            @Override // java.lang.Runnable
            public final void run() {
                DisneyCarouselView.setupExploreCtaVisibility$lambda$0$0(this.a, selectedLensIndex, adapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupExploreCtaVisibility$lambda$0$0(DisneyCarouselView disneyCarouselView, int i, RecyclerView.h hVar) {
        disneyCarouselView.exploreLensesIcon.setVisibility(i >= hVar.getItemCount() + (-3) ? 0 : 8);
        disneyCarouselView.exploreLensesIcon.setScaleX(0.66f);
        disneyCarouselView.exploreLensesIcon.setScaleY(0.66f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAccessibilitySelectedState(int selectedPosition) {
        updateItemAccessibilitySelectedState(selectedPosition - 1, false);
        updateItemAccessibilitySelectedState(selectedPosition + 1, false);
        updateItemAccessibilitySelectedState(selectedPosition, true);
    }

    private final void updateItemAccessibilitySelectedState(int position, boolean isSelected) {
        yk.a item;
        DisneyCarouselItem lensView;
        RecyclerView.h adapter = this.carouselLens.getAdapter();
        DisneyCarouselPagerAdapter disneyCarouselPagerAdapter = adapter instanceof DisneyCarouselPagerAdapter ? (DisneyCarouselPagerAdapter) adapter : null;
        if (disneyCarouselPagerAdapter == null || (item = disneyCarouselPagerAdapter.getItem(position)) == null || (lensView = getLensView(position)) == null) {
            return;
        }
        if (item.a()) {
            lensView.setLensDefault(position, disneyCarouselPagerAdapter.getItemCount(), isSelected);
        } else {
            lensView.updateContentDescription(position, disneyCarouselPagerAdapter.getItemCount(), isSelected);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateLenses$lambda$0(DisneyCarouselView disneyCarouselView, List list) {
        RecyclerView.h adapter = disneyCarouselView.carouselLens.getAdapter();
        DisneyCarouselPagerAdapter disneyCarouselPagerAdapter = adapter instanceof DisneyCarouselPagerAdapter ? (DisneyCarouselPagerAdapter) adapter : null;
        if (disneyCarouselPagerAdapter != null) {
            disneyCarouselPagerAdapter.updateItemList(list);
        }
    }

    public final int currentIndexItem() {
        return this.carouselLens.getCurrentItem();
    }

    @NotNull
    public final ImageButton getExploreLensesIcon() {
        return this.exploreLensesIcon;
    }

    @Nullable
    public final DisneyCarouselItem getLensView(int position) {
        RecyclerView childAt = this.carouselLens.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.q layoutManager = childAt.getLayoutManager();
        Object objFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(position) : null;
        if (objFindViewByPosition instanceof DisneyCarouselItem) {
            return (DisneyCarouselItem) objFindViewByPosition;
        }
        return null;
    }

    public final boolean getShouldApplyLensAccessibility() {
        return this.shouldApplyLensAccessibility;
    }

    public final int heightSpace() {
        int height = getHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        return (height + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0)) - this.infoLensButton.getHeight();
    }

    /* JADX INFO: renamed from: isCarouselEnabled, reason: from getter */
    public final boolean getIsCarouselEnabled() {
        return this.isCarouselEnabled;
    }

    public final boolean isLastItemSelected() {
        RecyclerView.h adapter = this.carouselLens.getAdapter();
        if (adapter != null) {
            if (this.carouselLens.getCurrentItem() == adapter.getItemCount() - 1) {
                return true;
            }
        }
        return false;
    }

    public final void selectDefaultLens() {
        currentIndexItem(0);
    }

    public final void setCaptureListener(@NotNull SnapButtonView.b captureRequestListener) {
        Intrinsics.checkNotNullParameter(captureRequestListener, "captureRequestListener");
        this.captureButton.setOnCaptureRequestListener(captureRequestListener);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setCarouselEnabled(boolean z) {
        this.carouselLens.setUserInputEnabled(z);
        this.infoLensButton.setEnabled(z);
        this.exploreLensesIcon.setEnabled(z);
        this.isCarouselEnabled = z;
    }

    public final void setDisneyCarouselListener(@NotNull wk.a disneyLensCarouselListener) {
        Intrinsics.checkNotNullParameter(disneyLensCarouselListener, "disneyLensCarouselListener");
        this.disneyLensCarouselListener = disneyLensCarouselListener;
    }

    public final void setExploreLensesIcon(@NotNull ImageButton imageButton) {
        Intrinsics.checkNotNullParameter(imageButton, "<set-?>");
        this.exploreLensesIcon = imageButton;
    }

    public final void setInfoIconContentDescription(@Nullable String contentDescription) {
        this.infoLensButton.setContentDescription(contentDescription);
    }

    public final void setInfoIconListener(@NotNull final Function1<? super View, Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.infoLensButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClickListener.invoke(view);
            }
        });
    }

    public final void setInfoIconVisibility(boolean isVisible) {
        r.e(this.infoLensButton, isVisible);
    }

    public final void setShouldApplyLensAccessibility(boolean z) {
        this.shouldApplyLensAccessibility = z;
    }

    public final void setUpAccessibilityForExploreCTA(@Nullable String contentDescription) {
        this.exploreLensesIcon.setContentDescription(contentDescription);
    }

    public final void setUpCarousel(final boolean isARPlusExploreEnabled) {
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.f
            @Override // java.lang.Runnable
            public final void run() {
                DisneyCarouselView.setUpCarousel$lambda$0(this.a, isARPlusExploreEnabled);
            }
        });
    }

    public final void setupExploreCtaForSingleLens() {
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.d
            @Override // java.lang.Runnable
            public final void run() {
                DisneyCarouselView.setupExploreCtaForSingleLens$lambda$0(this.a);
            }
        });
    }

    public final void showExploreLensesCTA(boolean show) {
        this.exploreLensesIcon.setVisibility(show ? 0 : 8);
    }

    public final void showMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.infoLensButton.showMessage(message);
    }

    public final void takePhoto() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        this.captureButton.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, 0, 0.0f, 0.0f, 0));
        this.captureButton.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis + ((long) 100), jUptimeMillis2 + ((long) 150), 1, 0.0f, 0.0f, 0));
    }

    public final void toggleUserInteraction(boolean enabled) {
        if (enabled) {
            setCarouselEnabled(true);
            this.captureButton.setEnabled(true);
        } else {
            setCarouselEnabled(false);
            this.captureButton.setEnabled(false);
        }
    }

    public final void unregisterViewPagerCallback() {
        ViewPager2.i iVar = this.viewPagerPageCallback;
        if (iVar != null) {
            ViewPager2 viewPager2 = this.carouselLens;
            if (iVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerPageCallback");
                iVar = null;
            }
            viewPager2.r(iVar);
        }
    }

    public final void updateAnimateCarousel(boolean animateCarousel) {
        RecyclerView.h adapter = this.carouselLens.getAdapter();
        DisneyCarouselPagerAdapter disneyCarouselPagerAdapter = adapter instanceof DisneyCarouselPagerAdapter ? (DisneyCarouselPagerAdapter) adapter : null;
        if (disneyCarouselPagerAdapter != null) {
            disneyCarouselPagerAdapter.updateAnimateCarousel(animateCarousel);
        }
    }

    public final void updateLenses(@NotNull final List<yk.a> lenses) {
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.b
            @Override // java.lang.Runnable
            public final void run() {
                DisneyCarouselView.updateLenses$lambda$0(this.a, lenses);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DisneyCarouselView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void currentIndexItem(final int index) {
        post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.c
            @Override // java.lang.Runnable
            public final void run() {
                DisneyCarouselView.currentIndexItem$lambda$0(this.a, index);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DisneyCarouselView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastAccessibilityIndex = -1;
        this.shouldApplyLensAccessibility = true;
        this.isCarouselEnabled = true;
        View viewInflate = View.inflate(context, R.layout.carousel_lens, this);
        ViewPager2 viewPager2FindViewById = viewInflate.findViewById(R.id.disney_carousel_view_pager);
        Intrinsics.checkNotNullExpressionValue(viewPager2FindViewById, "findViewById(...)");
        this.carouselLens = viewPager2FindViewById;
        SnapButtonView snapButtonViewFindViewById = viewInflate.findViewById(R.id.disney_capture_button);
        Intrinsics.checkNotNullExpressionValue(snapButtonViewFindViewById, "findViewById(...)");
        this.captureButton = snapButtonViewFindViewById;
        Object objFindViewById = viewInflate.findViewById(R.id.disney_lens_info_btn);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.infoLensButton = (ExpandIconView) objFindViewById;
        View viewFindViewById = viewInflate.findViewById(R.id.ar_plus_explore_lenses);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.exploreLensesIcon = (ImageButton) viewFindViewById;
        if (com.disney.wdpro.photopasscommons.ext.b.b(context)) {
            setUpAccessibilityService();
        }
    }

    public /* synthetic */ DisneyCarouselView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
