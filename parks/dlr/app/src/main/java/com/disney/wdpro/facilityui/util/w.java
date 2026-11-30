package com.disney.wdpro.facilityui.util;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.r0;
import androidx.lifecycle.r1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.viewmodels.c2;
import com.disney.wdpro.facilityui.viewmodels.g1;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0016\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020(¢\u0006\u0004\b)\u0010*J7\u0010-\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010,\u001a\u00020+2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104R\u0014\u00105\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/facilityui/util/w;", "", "<init>", "()V", "Landroidx/lifecycle/r1;", "viewModel", "", "n", "(Landroidx/lifecycle/r1;)Ljava/lang/Boolean;", "Lbo/j;", "binding", "", "mapType", "visible", "", "s", "(Lbo/j;Ljava/lang/String;Z)V", "f", "(Landroidx/lifecycle/r1;)V", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "listAdapter", "r", "(Lbo/j;Landroidx/lifecycle/r1;Landroidx/recyclerview/widget/RecyclerView$h;)V", "e", "(Lbo/j;)V", "Landroid/content/res/Resources;", "resources", "t", "(Lbo/j;Landroid/content/res/Resources;Z)V", "", "quantity", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "i", "(Landroid/content/res/Resources;ILcom/disney/wdpro/commons/utils/l;)Ljava/lang/String;", "j", "(Lbo/j;Landroidx/lifecycle/r1;)V", "q", "(Lbo/j;Ljava/lang/String;)V", "Lcom/disney/wdpro/facilityui/viewmodels/l0;", "m", "(Lbo/j;Lcom/disney/wdpro/facilityui/viewmodels/l0;)V", "", "slideOffset", "o", "(Lbo/j;FLjava/lang/String;Landroidx/lifecycle/r1;)V", "g", "(Lbo/j;Lcom/disney/wdpro/commons/utils/l;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "d", "(Landroidx/recyclerview/widget/RecyclerView;)V", "BOTTOM_SHEET_EXPANDED", "F", "FOCUS_DELAY", "I", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapViewUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapViewUtils.kt\ncom/disney/wdpro/facilityui/util/GenericMapViewUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
public final class w {
    private static final float BOTTOM_SHEET_EXPANDED = 1.0f;
    private static final int FOCUS_DELAY = 300;

    @NotNull
    public static final w INSTANCE = new w();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.SHOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/facilityui/util/w$b", "Landroidx/recyclerview/widget/w;", "Landroidx/core/view/a;", "getItemDelegate", "()Landroidx/core/view/a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends androidx.recyclerview.widget.w {
        final /* synthetic */ RecyclerView $recyclerView;

        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/util/w$b$a", "Landroidx/recyclerview/widget/w$a;", "Landroid/view/View;", "host", "Ly4/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends androidx.recyclerview.widget.w.a {
            final /* synthetic */ RecyclerView $recyclerView;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, RecyclerView recyclerView) {
                super(bVar);
                this.$recyclerView = recyclerView;
            }

            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                RecyclerView.g0 g0VarFindContainingViewHolder = this.$recyclerView.findContainingViewHolder(host);
                if ((g0VarFindContainingViewHolder instanceof com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a) || (g0VarFindContainingViewHolder instanceof com.disney.wdpro.facilityui.adapters.f)) {
                    info.t0((Object) null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RecyclerView recyclerView) {
            super(recyclerView);
            this.$recyclerView = recyclerView;
        }

        public androidx.core.view.a getItemDelegate() {
            return new a(this, this.$recyclerView);
        }
    }

    private w() {
    }

    private final void f(r1 viewModel) {
        if (viewModel instanceof c2) {
            ((c2) viewModel).C1("Filter_ExpandSwipe");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(bo.j jVar) {
        jVar.categoryHeaderContainer.sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(r1 r1Var, View view) {
        if (r1Var instanceof g1) {
            ((g1) r1Var).q0();
        } else if (r1Var instanceof c2) {
            ((c2) r1Var).S(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(r1 r1Var, View view) {
        if (r1Var instanceof g1) {
            ((g1) r1Var).q0();
        } else if (r1Var instanceof c2) {
            ((c2) r1Var).S(true);
        }
    }

    private final Boolean n(r1 viewModel) {
        if (viewModel instanceof com.disney.wdpro.facilityui.viewmodels.l0) {
            return ((com.disney.wdpro.facilityui.viewmodels.l0) viewModel).z();
        }
        return viewModel instanceof c2 ? Boolean.valueOf(((c2) viewModel).s0()) : Boolean.FALSE;
    }

    public static /* synthetic */ void p(w wVar, bo.j jVar, float f, String str, r1 r1Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            r1Var = null;
        }
        wVar.o(jVar, f, str, r1Var);
    }

    private final void s(bo.j binding, String mapType, boolean visible) {
        if (Intrinsics.areEqual("CuratedMap", mapType)) {
            binding.curatedMapCloseButtonShadow.setVisibility(visible ? 0 : 4);
        } else {
            binding.curatedMapCloseButtonShadow.setVisibility(4);
        }
    }

    public final void d(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        r0.n0(recyclerView, new b(recyclerView));
    }

    public final void e(@Nullable bo.j binding) {
        if (binding != null) {
            RelativeLayout relativeLayout = binding.mapListLoaderContainer;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "mapListLoaderContainer");
            VistaRadialLoader vistaRadialLoader = binding.mapListLoader;
            Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "mapListLoader");
            RecyclerView recyclerView = binding.mapListView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "mapListView");
            if (relativeLayout.getVisibility() == 0) {
                vistaRadialLoader.stop();
                relativeLayout.setVisibility(8);
                recyclerView.setVisibility(0);
            }
        }
    }

    public final void g(@Nullable final bo.j binding, @NotNull com.disney.wdpro.commons.utils.l glueTextUtil) {
        Intrinsics.checkNotNullParameter(glueTextUtil, "glueTextUtil");
        if (binding == null || binding.categoryNameAndCounterContainer.getVisibility() != 0) {
            return;
        }
        Context context = binding.getRoot().getContext();
        CharSequence text = binding.categoriesListTitle.getText();
        CharSequence text2 = binding.categoriesListCounter.getText();
        String string = context.getString(n2.cb_finder_list_accessibility_heading_suffix);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = glueTextUtil.c(string);
        if (strC.length() == 0) {
            strC = com.disney.wdpro.commons.utils.m.a(context.getString(n2.fast_drawer_heading));
        }
        LinearLayout linearLayout = binding.categoryHeaderContainer;
        String string2 = context.getString(n2.fast_drawer_heading_accessibility);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linearLayout.setContentDescription(glueTextUtil.g(string2, new Object[]{text, strC, text2}));
        binding.categoryHeaderContainer.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.util.v
            @Override // java.lang.Runnable
            public final void run() {
                w.h(binding);
            }
        }, 300L);
    }

    @NotNull
    public final String i(@NotNull Resources resources, int quantity, @NotNull com.disney.wdpro.commons.utils.l glueTextUtil) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(glueTextUtil, "glueTextUtil");
        if (quantity == 0) {
            return "";
        }
        if (quantity == 1) {
            String string = resources.getString(n2.cb_finder_list_option_count);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return glueTextUtil.c(string);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = resources.getString(n2.cb_finder_list_options_count);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(glueTextUtil.c(string2), Arrays.copyOf(new Object[]{Integer.valueOf(quantity)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void j(@Nullable bo.j binding, @NotNull final r1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (binding != null) {
            binding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.util.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    w.k(viewModel, view);
                }
            });
            binding.curatedMapCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.util.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    w.l(viewModel, view);
                }
            });
            w wVar = INSTANCE;
            RecyclerView recyclerView = binding.mapListView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "mapListView");
            wVar.d(recyclerView);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void m(@Nullable bo.j binding, @NotNull com.disney.wdpro.facilityui.viewmodels.l0 viewModel) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (binding != null) {
            int i = a.$EnumSwitchMapping$0[viewModel.v().ordinal()];
            if (i == 1) {
                binding.categoryNameAndCounterContainer.setVisibility(8);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                binding.categoryNameAndCounterContainer.setVisibility(0);
            }
        }
    }

    public final void o(@Nullable bo.j binding, float slideOffset, @Nullable String mapType, @Nullable r1 viewModel) {
        if (binding != null) {
            if (1.0f != slideOffset) {
                binding.mapListFragmentContainer.setBackground(j.a.b(binding.getRoot().getContext(), h2.bottom_sheet_background));
                INSTANCE.s(binding, mapType, false);
                return;
            }
            binding.mapListFragmentContainer.setBackground(j.a.b(binding.getRoot().getContext(), h2.bottom_sheet_background_full_height));
            w wVar = INSTANCE;
            wVar.s(binding, mapType, true);
            if (viewModel != null) {
                wVar.f(viewModel);
            }
        }
    }

    public final void q(@Nullable bo.j binding, @NotNull String mapType) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        if (binding != null) {
            if (Intrinsics.areEqual(mapType, "CuratedMap")) {
                binding.categoryNameAndCounterContainer.setVisibility(8);
                binding.curatedMapCloseButton.setVisibility(0);
            } else {
                binding.categoryNameAndCounterContainer.setVisibility(0);
                binding.curatedMapCloseButton.setVisibility(8);
            }
        }
    }

    public final void r(@Nullable bo.j binding, @Nullable r1 viewModel, @NotNull RecyclerView.h<? extends RecyclerView.g0> listAdapter) {
        String simpleName;
        Intrinsics.checkNotNullParameter(listAdapter, "listAdapter");
        if (binding != null) {
            RelativeLayout relativeLayout = binding.mapListLoaderContainer;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "mapListLoaderContainer");
            VistaRadialLoader vistaRadialLoader = binding.mapListLoader;
            Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "mapListLoader");
            LinearLayout linearLayout = binding.noResultsView;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "noResultsView");
            RecyclerView recyclerView = binding.mapListView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "mapListView");
            Boolean boolN = INSTANCE.n(viewModel);
            if (boolN != null) {
                boolean zBooleanValue = boolN.booleanValue();
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                int height = binding.mapListFragmentContainer.getHeight();
                if (zBooleanValue) {
                    if (layoutParams != null) {
                        layoutParams.height = height;
                    }
                } else if (layoutParams != null) {
                    double d = height;
                    layoutParams.height = (int) (d - (0.25d * d));
                }
                relativeLayout.setLayoutParams(layoutParams);
            }
            com.disney.wdpro.facilityui.viewmodels.l0 l0Var = viewModel instanceof com.disney.wdpro.facilityui.viewmodels.l0 ? (com.disney.wdpro.facilityui.viewmodels.l0) viewModel : null;
            if (l0Var == null || (simpleName = l0Var.w()) == null) {
                simpleName = viewModel != null ? viewModel.getClass().getSimpleName() : null;
                if (simpleName == null) {
                    simpleName = "Generic";
                }
            }
            VistaRadialLoader.j(vistaRadialLoader, (com.disney.wdpro.support.radial_spinner.g) null, new com.disney.wdpro.support.radial_spinner.a("FacilityList_" + simpleName, viewModel != null ? viewModel.getClass().getSimpleName() : "UnknownViewModel", (com.disney.wdpro.analytics.t.c) null, (com.disney.wdpro.analytics.t.b) null, (Map) null, 28, (DefaultConstructorMarker) null), 1, (Object) null);
            relativeLayout.setVisibility(0);
            vistaRadialLoader.u();
            recyclerView.setVisibility(8);
            if (listAdapter instanceof com.disney.wdpro.facilityui.adapters.e) {
                ((com.disney.wdpro.facilityui.adapters.e) listAdapter).T(CollectionsKt.emptyList());
            } else if (listAdapter instanceof com.disney.wdpro.facilityui.fragments.maplist.adapters.l) {
                ((com.disney.wdpro.facilityui.fragments.maplist.adapters.l) listAdapter).setItemsAndNotify(CollectionsKt.emptyList());
            }
            recyclerView.setAdapter(listAdapter);
            linearLayout.setVisibility(8);
        }
    }

    public final void t(@Nullable bo.j binding, @NotNull Resources resources, boolean visible) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (binding != null) {
            if (!visible) {
                binding.mapListView.setVisibility(0);
                binding.noResultsView.setVisibility(8);
            } else {
                binding.mapListView.setVisibility(8);
                binding.noResultsView.setVisibility(0);
                binding.noResultsView.sendAccessibilityEvent(8);
            }
        }
    }
}
