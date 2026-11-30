package com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import iy.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx.j;
import u00.d;
import yx.f;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\b\u0017\u0018\u0000 \u001c2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\u001d\u001e\u001fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$b;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$b;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "K", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$c;", "holder", "position", "", "J", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$c;I)V", "", "Lsz/b;", "items", "L", "(Ljava/util/List;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$b;", "", "Ljava/util/List;", "Companion", "a", "b", "c", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuTabAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuTabAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n1869#2,2:211\n1869#2,2:213\n*S KotlinDebug\n*F\n+ 1 MenuTabAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter\n*L\n72#1:211,2\n119#1:213,2\n*E\n"})
public class a extends RecyclerView.h<c> {
    private List<sz.b> items;
    private final b listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$b;", "", "", "categoryPosition", "", "categoryName", "", "c", "(ILjava/lang/String;)V", "url", "categoryId", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void c(int categoryPosition, String categoryName);

        void h(String url, String categoryName, String categoryId);
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$c;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Liy/g;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a;Liy/g;)V", "Lsz/b;", "model", "", "k", "(Lsz/b;)V", "j", "()V", "i", "l", "", "categoryPosition", "g", "(ILsz/b;)V", "Landroid/widget/TextView;", "name", "Landroid/widget/TextView;", "Landroid/view/View;", "blueLine", "Landroid/view/View;", "Lcom/airbnb/lottie/LottieAnimationView;", "tabLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/animation/ObjectAnimator;", "blueLineFadeIn", "Landroid/animation/ObjectAnimator;", "blueLineFadeOut", "Landroid/animation/AnimatorSet;", "lineExpandAnim", "Landroid/animation/AnimatorSet;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenuTabAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuTabAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabAdapter$OppMenuTabViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
    public final class c extends RecyclerView.f0 {
        private final View blueLine;
        private final ObjectAnimator blueLineFadeIn;
        private final ObjectAnimator blueLineFadeOut;
        private final AnimatorSet lineExpandAnim;
        private final TextView name;
        private final LottieAnimationView tabLottieView;
        final /* synthetic */ a this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/a$c$a", "Lyx/f$c;", "", "url", "", "onError", "(Ljava/lang/String;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0017a implements f.c {
            final /* synthetic */ sz.b $model;
            final /* synthetic */ a this$0;

            C0017a(a aVar, sz.b bVar) {
                this.this$0 = aVar;
                this.$model = bVar;
            }

            @Override // yx.f.c
            public void onError(String url) {
                this.this$0.listener.h(this.$model.getLottieUrl(), this.$model.getName(), this.$model.getId());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, g gVar) {
            super(gVar.getRoot());
            Intrinsics.checkNotNullParameter(gVar, "binding");
            this.this$0 = aVar;
            TextView textView = gVar.oppDineMenuTabTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineMenuTabTitle");
            this.name = textView;
            View view = gVar.oppDineMenuTabBottomBlueLine;
            Intrinsics.checkNotNullExpressionValue(view, "oppDineMenuTabBottomBlueLine");
            this.blueLine = view;
            LottieAnimationView lottieAnimationView = gVar.oppDineMenuTabIcon;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "oppDineMenuTabIcon");
            this.tabLottieView = lottieAnimationView;
            ObjectAnimator objectAnimatorE = u00.f.e(view, 0L, 0.0f, 0.0f, 7, null);
            objectAnimatorE.setStartDelay(500L);
            this.blueLineFadeIn = objectAnimatorE;
            this.blueLineFadeOut = u00.f.g(view, 50L, 0.0f, 0.0f, 6, null);
            this.lineExpandAnim = u00.f.j(view, TuplesKt.to(Float.valueOf(0.0f), 0L), TuplesKt.to(Float.valueOf(1.0f), 200L));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(a aVar, int i, String str, View view) {
            aVar.listener.c(i, str);
        }

        private final void i() {
            u00.f.i(this.blueLineFadeIn);
            u00.f.i(this.blueLineFadeOut);
            u00.f.i(this.lineExpandAnim);
        }

        private final void j() {
            if (this.tabLottieView.r()) {
                this.tabLottieView.k();
            }
            d.b(this.tabLottieView);
            u00.g.d(this.blueLine);
        }

        private final void k(sz.b model) {
            if (model.getWasAnimated()) {
                u00.g.e(this.blueLine);
                d.a(this.tabLottieView);
            } else {
                model.j(true);
                this.tabLottieView.t();
                this.lineExpandAnim.start();
            }
            if (model.getPlayEnterAnimation()) {
                model.h(false);
                this.blueLineFadeIn.start();
            } else if (model.getPlayExitAnimation()) {
                model.i(false);
                this.blueLineFadeOut.start();
            }
        }

        private final void l(sz.b model) {
            View view = ((RecyclerView.f0) this).itemView;
            view.setContentDescription(new k70.d(view.getContext()).e(model.getName()).j(j.opp_dine_accessibility_menu_tabs_button).o());
        }

        public final void g(final int categoryPosition, sz.b model) {
            Intrinsics.checkNotNullParameter(model, "model");
            i();
            l(model);
            final String name = model.getName();
            this.name.setText(name);
            rz.a.a(this.tabLottieView, model.getLottieUrl(), new C0017a(this.this$0, model));
            View view = ((RecyclerView.f0) this).itemView;
            final a aVar = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: sz.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.a.c.h(aVar, categoryPosition, name, view2);
                }
            });
            if (model.getIsSelected()) {
                k(model);
            } else {
                j();
            }
        }
    }

    public a(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        this.listener = bVar;
        this.items = new ArrayList();
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.g(position, this.items.get(position));
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        g gVarC = g.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(gVarC, "inflate(...)");
        return new c(this, gVarC);
    }

    public final void L(List<sz.b> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<sz.b> list = this.items;
        list.clear();
        list.addAll(items);
    }

    public int getItemCount() {
        return this.items.size();
    }
}
