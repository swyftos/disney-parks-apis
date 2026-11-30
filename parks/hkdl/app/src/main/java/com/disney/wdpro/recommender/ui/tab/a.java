package com.disney.wdpro.recommender.ui.tab;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import b40.e;
import b50.h0;
import b60.g;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.service.business.APIConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import h4.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l60.TabMenuModel;
import s9.k;
import s9.n;
import u50.f;
import x40.d;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 (2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002)*B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/tab/a$b;", "Lu50/f;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lu50/f;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "M", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/tab/a$b;", "holder", "position", "", "L", "(Lcom/disney/wdpro/recommender/ui/tab/a$b;I)V", "", "Ll60/a;", "items", "N", "(Ljava/util/List;)V", "", "J", "()Ljava/util/List;", "index", "I", "(I)Ll60/a;", "Lu50/f;", "Ljava/util/List;", "Lx40/e;", "recommenderThemer", "Lx40/e;", "K", "()Lx40/e;", "O", "(Lx40/e;)V", "Companion", "b", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabsMenuViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabsMenuViewAdapter.kt\ncom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,224:1\n360#2,7:225\n*S KotlinDebug\n*F\n+ 1 TabsMenuViewAdapter.kt\ncom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter\n*L\n59#1:225,7\n*E\n"})
public class a extends RecyclerView.h<b> {
    private List<TabMenuModel> items;
    private final f listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\fJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/a$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lb50/h0;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/ui/tab/a;Lb50/h0;)V", "Ll60/a;", "model", "", "t", "(Ll60/a;)V", "h", "()V", "g", "n", "q", "k", "p", "s", "r", "", "categoryPosition", "o", "(ILl60/a;)V", "i", "position", "u", "l", "m", "Lb50/h0;", "getBinding", "()Lb50/h0;", "Landroid/widget/TextView;", APIConstants.JsonKeys.NAME, "Landroid/widget/TextView;", "Landroid/view/View;", "selectionLine", "Landroid/view/View;", "Lcom/airbnb/lottie/LottieAnimationView;", "tabLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/animation/ObjectAnimator;", "selectionLineFadeIn", "Landroid/animation/ObjectAnimator;", "selectionLineFadeOut", "Landroid/animation/AnimatorSet;", "lineExpandAnim", "Landroid/animation/AnimatorSet;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabsMenuViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabsMenuViewAdapter.kt\ncom/disney/wdpro/recommender/ui/tab/TabsMenuViewAdapter$TabMenuViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
    public final class b extends RecyclerView.f0 {
        private final h0 binding;
        private final AnimatorSet lineExpandAnim;
        private final TextView name;
        private final View selectionLine;
        private final ObjectAnimator selectionLineFadeIn;
        private final ObjectAnimator selectionLineFadeOut;
        private final LottieAnimationView tabLottieView;
        final /* synthetic */ a this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.tab.a$b$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0007a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[l60.b.values().length];
                try {
                    iArr[l60.b.JUST_SELECTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[l60.b.JUST_DESELECTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[l60.b.SELECTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[l60.b.NEUTRAL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, h0 h0Var) {
            super(h0Var.getRoot());
            Intrinsics.checkNotNullParameter(h0Var, "binding");
            this.this$0 = aVar;
            this.binding = h0Var;
            TextView textView = h0Var.menuTabTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "menuTabTitle");
            this.name = textView;
            View view = h0Var.menuTabBottomSelectionLine;
            Intrinsics.checkNotNullExpressionValue(view, "menuTabBottomSelectionLine");
            this.selectionLine = view;
            LottieAnimationView lottieAnimationView = h0Var.menuTabIcon;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "menuTabIcon");
            this.tabLottieView = lottieAnimationView;
            ObjectAnimator objectAnimatorB = k.b(view, 0L, 0.0f, 0.0f, 7, null);
            objectAnimatorB.setStartDelay(500L);
            this.selectionLineFadeIn = objectAnimatorB;
            this.selectionLineFadeOut = k.d(view, 50L, 0.0f, 0.0f, 6, null);
            this.lineExpandAnim = k.f(view, TuplesKt.to(Float.valueOf(0.0f), 0L), TuplesKt.to(Float.valueOf(1.0f), 200L));
        }

        private final void g() {
            this.tabLottieView.A(0.8f, 1.0f);
            this.tabLottieView.t();
        }

        private final void h() {
            this.tabLottieView.A(0.0f, 0.8f);
            this.tabLottieView.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(String str, b bVar, a aVar, int i, View view) {
            MapsKt.mapOf(TuplesKt.to("text", StringsKt.replace$default(str, "\n", " ", false, 4, (Object) null)));
            bVar.binding.getRoot();
            aVar.K();
            d dVar = d.BackgroundBackgroundImageUrl;
            throw null;
        }

        private final void k(TabMenuModel model) {
            g();
            k.e(this.lineExpandAnim);
            n.e(this.selectionLine);
            r();
            model.i(l60.b.NEUTRAL);
        }

        private final void n(TabMenuModel model) {
            h();
            this.lineExpandAnim.start();
            s();
            model.i(l60.b.SELECTED);
        }

        private final void o(int categoryPosition, TabMenuModel model) {
            MapsKt.mapOf(new Pair[]{TuplesKt.to("text", StringsKt.replace$default(model.getName(), "\n", " ", false, 4, (Object) null)), TuplesKt.to("index", Integer.valueOf(categoryPosition + 1)), TuplesKt.to("total", Integer.valueOf(this.this$0.getItemCount()))});
            this.this$0.K();
            d dVar = d.BackgroundBackgroundImageUrl;
            throw null;
        }

        private final void p(TabMenuModel model) {
            this.tabLottieView.A(0.0f, 1.0f);
            this.tabLottieView.setProgress(0.0f);
            k.e(this.lineExpandAnim);
            n.e(this.selectionLine);
            r();
        }

        private final void q(TabMenuModel model) {
            this.tabLottieView.A(0.0f, 1.0f);
            this.tabLottieView.setProgress(0.8f);
            n.f(this.selectionLine);
            s();
        }

        private final void r() {
            this.name.setTextColor(h.d(this.binding.getRoot().getResources(), b40.b.hyperion_cool_gray_800, (Resources.Theme) null));
            this.name.setTypeface(h.h(this.binding.getRoot().getContext(), e.twdc_font_light));
        }

        private final void s() {
            this.name.setTextColor(h.d(this.binding.getRoot().getResources(), b40.b.recommender_error_message_background_blue, (Resources.Theme) null));
            this.name.setTypeface(h.h(this.binding.getRoot().getContext(), e.twdc_font_heavy));
        }

        private final void t(TabMenuModel model) {
            ViewGroup.LayoutParams layoutParams = this.binding.getRoot().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = model.getLeftMargin();
            marginLayoutParams.rightMargin = model.getRightMargin();
            if (model.getWidth() != 0) {
                marginLayoutParams.width = model.getWidth();
            }
            this.binding.getRoot().setLayoutParams(marginLayoutParams);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void i(final int categoryPosition, TabMenuModel model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            final String name = model.getName();
            this.name.setText(name);
            g.b(this.tabLottieView, model.getLottieUrl(), false, 2, null);
            ConstraintLayout root = this.binding.getRoot();
            final a aVar = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: l60.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.recommender.ui.tab.a.b.j(name, this, aVar, categoryPosition, view);
                }
            });
            u(categoryPosition, model);
        }

        public final void l() {
            this.selectionLineFadeIn.start();
        }

        public final void m() {
            this.selectionLineFadeOut.start();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void u(int position, TabMenuModel model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            t(model);
            int i = C0007a.$EnumSwitchMapping$0[model.getState().ordinal()];
            if (i == 1) {
                n(model);
            } else if (i == 2) {
                k(model);
            } else if (i == 3) {
                q(model);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                p(model);
            }
            o(position, model);
        }
    }

    public a(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = fVar;
        this.items = new ArrayList();
    }

    public final TabMenuModel I(int index) {
        return this.items.get(index);
    }

    public final List<TabMenuModel> J() {
        return this.items;
    }

    public final x40.e K() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.i(position, this.items.get(position));
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        h0 h0VarC = h0.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(h0VarC, "inflate(...)");
        return new b(this, h0VarC);
    }

    public final void N(List<TabMenuModel> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<TabMenuModel> list = this.items;
        list.clear();
        list.addAll(items);
    }

    public final void O(x40.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
    }

    public int getItemCount() {
        return this.items.size();
    }
}
