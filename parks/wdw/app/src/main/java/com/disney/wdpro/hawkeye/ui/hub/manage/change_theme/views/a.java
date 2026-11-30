package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.j;
import tu.l;
import tu.n;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0003*+,B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u000e2\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\u0010J\u0019\u0010\"\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\"\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;", "themeSelectionListener", "", "itemWidthInPx", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;ILcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "theme", "", "d0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;)V", "g0", "Landroid/view/ViewGroup;", "parent", "viewType", "f0", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$b;", "holder", "position", "e0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$b;I)V", "getItemCount", "()I", "", "themes", "h0", "(Ljava/util/List;)V", "o", "h", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;", "I", "Lcom/disney/wdpro/analytics/o;", "", "themesList", "Ljava/util/List;", "Companion", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeColorThemeGridRecyclerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeColorThemeGridRecyclerAdapter.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemeGridRecyclerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final class a extends RecyclerView.h<b> implements f {
    public static final float CARD_DESIGN_SCALE = 0.9f;
    public static final long CARD_DESIGN_SCALE_ANIMATION_DURATION = 200;
    public static final float ORIGINAL_SCALE = 1.0f;

    @NotNull
    private final o crashHelper;
    private final int itemWidthInPx;

    @NotNull
    private final c themeSelectionListener;

    @NotNull
    private List<HawkeyeThemeView.HawkeyeThemeUiModel> themesList;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;", "listener", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a;Landroid/view/View;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;)V", "", "animateSelection", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", MMEConstants.ML_MODEL, "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView;", "colorThemeView", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeColorThemeGridRecyclerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeColorThemeGridRecyclerAdapter.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemeGridRecyclerAdapter$HawkeyeThemesGridColorViewHolder\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,122:1\n29#2:123\n85#2,18:124\n*S KotlinDebug\n*F\n+ 1 HawkeyeColorThemeGridRecyclerAdapter.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemeGridRecyclerAdapter$HawkeyeThemesGridColorViewHolder\n*L\n93#1:123\n93#1:124,18\n*E\n"})
    public final class b extends RecyclerView.g0 {

        @NotNull
        private final HawkeyeThemeView colorThemeView;

        @NotNull
        private final c listener;
        final /* synthetic */ a this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a$b$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 HawkeyeColorThemeGridRecyclerAdapter.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemeGridRecyclerAdapter$HawkeyeThemesGridColorViewHolder\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,123:1\n89#2:124\n94#3,2:125\n88#4:127\n87#5:128\n*E\n"})
        public static final class C0043a implements Animator.AnimatorListener {
            final /* synthetic */ View $this_with$inlined;

            public C0043a(View view) {
                this.$this_with$inlined = view;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                View view = this.$this_with$inlined;
                view.setBackground(view.getResources().getDrawable(j.hawkeye_theme_selected_border, this.$this_with$inlined.getContext().getTheme()));
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull a aVar, @NotNull View view, c cVar) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(cVar, "listener");
            this.this$0 = aVar;
            this.listener = cVar;
            Object objFindViewById = view.findViewById(l.colorThemeItemView);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.colorThemeView = (HawkeyeThemeView) objFindViewById;
        }

        private final void animateSelection() {
            View view = ((RecyclerView.g0) this).itemView;
            CardView cardViewFindViewById = view.findViewById(l.themeContainerCardView);
            Property property = View.SCALE_X;
            PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, 1.0f, 0.9f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(cardViewFindViewById, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.0f, 0.9f));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new DecelerateInterpolator());
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
            objectAnimatorOfPropertyValuesHolder.addListener(new C0043a(view));
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(cardViewFindViewById, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.9f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.9f, 1.0f));
            objectAnimatorOfPropertyValuesHolder2.setInterpolator(new AccelerateInterpolator());
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "apply(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(200L);
            animatorSet.play(objectAnimatorOfPropertyValuesHolder2).after(objectAnimatorOfPropertyValuesHolder);
            animatorSet.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel, b bVar) {
            hawkeyeThemeUiModel.i(true);
            bVar.listener.h(hawkeyeThemeUiModel);
            return Unit.INSTANCE;
        }

        public final void d(@NotNull final HawkeyeThemeView.HawkeyeThemeUiModel model) {
            Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
            View view = ((RecyclerView.g0) this).itemView;
            a aVar = this.this$0;
            this.colorThemeView.c(model, aVar.crashHelper, aVar.itemWidthInPx);
            if (model.getSelected()) {
                animateSelection();
            } else {
                view.setBackground(null);
            }
            Intrinsics.checkNotNull(view);
            ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.b
                public final Object invoke() {
                    return a.b.e(model, this);
                }
            }, 1, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", MMEConstants.ML_MODEL, "", "h", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void h(@NotNull HawkeyeThemeView.HawkeyeThemeUiModel model);
    }

    public a(@NotNull c cVar, int i, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(cVar, "themeSelectionListener");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.themeSelectionListener = cVar;
        this.itemWidthInPx = i;
        this.crashHelper = oVar;
        this.themesList = new ArrayList();
    }

    private final void d0(HawkeyeThemeView.HawkeyeThemeUiModel theme) {
        if (this.themesList.contains(theme)) {
            notifyItemChanged(this.themesList.indexOf(theme));
        }
    }

    private final void g0(HawkeyeThemeView.HawkeyeThemeUiModel theme) {
        if (this.themesList.contains(theme)) {
            notifyItemChanged(this.themesList.indexOf(theme));
        }
    }

    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.d(this.themesList.get(position));
    }

    @NotNull
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt.inflate$default(parent, n.hawkeye_color_theme_grid_item_view, false, 2, (Object) null), this.themeSelectionListener);
    }

    public int getItemCount() {
        return this.themesList.size();
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.f
    public void h(@Nullable HawkeyeThemeView.HawkeyeThemeUiModel theme) {
        if (theme != null) {
            g0(theme);
        }
    }

    public final void h0(@NotNull List<HawkeyeThemeView.HawkeyeThemeUiModel> themes) {
        Intrinsics.checkNotNullParameter(themes, "themes");
        this.themesList.clear();
        this.themesList.addAll(themes);
        notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.f
    public void o(@Nullable HawkeyeThemeView.HawkeyeThemeUiModel theme) {
        if (theme != null) {
            d0(theme);
        }
    }
}
