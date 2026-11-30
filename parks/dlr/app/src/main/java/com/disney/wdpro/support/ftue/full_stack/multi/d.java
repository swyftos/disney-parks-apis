package com.disney.wdpro.support.ftue.full_stack.multi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.c0;
import com.disney.wdpro.support.ftue.d0;
import com.disney.wdpro.support.ftue.v;
import com.disney.wdpro.support.ftue.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002DEB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/d;", "Lcom/disney/wdpro/support/ftue/v;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/i;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "Q0", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/support/ftue/full_stack/multi/i;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "Landroid/content/Intent;", "g0", "()Landroid/content/Intent;", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "getViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/support/ftue/z;", "animator", "Lcom/disney/wdpro/support/ftue/z;", "N0", "()Lcom/disney/wdpro/support/ftue/z;", "V0", "(Lcom/disney/wdpro/support/ftue/z;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", CBSpecialEventsConstants.TITLE, "Landroid/widget/TextView;", "description", "Landroidx/recyclerview/widget/RecyclerView;", "permissions", "Landroidx/recyclerview/widget/RecyclerView;", "", "Lcom/disney/wdpro/support/ftue/full_stack/multi/g;", "multiPermission", "Ljava/util/List;", "O0", "()Ljava/util/List;", "", "lastPosition", "I", "Companion", "b", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFullStackMultiFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackMultiFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
public final class d extends v<i> {
    private Button action;
    public z animator;
    private CTA ctaAction;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private RecyclerView permissions;
    private TextView title;

    @Inject
    public u1.c viewModelProviderFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final List<MultiPermissionItemModel> multiPermission = new ArrayList();
    private int lastPosition = -1;

    /* JADX INFO: renamed from: com.disney.wdpro.support.ftue.full_stack.multi.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/d$a;", "", "<init>", "()V", "", "lob", "successUrl", "", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "Lcom/disney/wdpro/support/ftue/full_stack/multi/d;", "a", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/support/ftue/full_stack/multi/d;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFullStackMultiFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackMultiFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a(@NotNull String lob, @Nullable String successUrl, boolean ignoreOptionals) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            bundle.putBoolean(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, ignoreOptionals);
            dVar.setArguments(bundle);
            return dVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0013\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/d$b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/d$b$a;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/d;", "<init>", "(Lcom/disney/wdpro/support/ftue/full_stack/multi/d;)V", "", "isChecked", "Landroid/graphics/drawable/Drawable;", "I", "(Z)Landroid/graphics/drawable/Drawable;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "K", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/ftue/full_stack/multi/d$b$a;", "getItemCount", "()I", "holder", "position", "", "J", "(Lcom/disney/wdpro/support/ftue/full_stack/multi/d$b$a;I)V", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.h<a> {

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/d$b$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/ftue/full_stack/multi/d$b;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "getCtaAction", "()Lcom/disney/wdpro/support/dashboard/CTA;", "f", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "Landroid/widget/ImageView;", "checkbox", "Landroid/widget/ImageView;", "e", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", CBSpecialEventsConstants.TITLE, "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "description", "getDescription", "setDescription", "(Landroid/widget/TextView;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class a extends RecyclerView.g0 {

            @NotNull
            private final ImageView checkbox;

            @Nullable
            private CTA ctaAction;

            @NotNull
            private TextView description;
            final /* synthetic */ b this$0;

            @NotNull
            private final TextView title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull b bVar, final View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.this$0 = bVar;
                View viewFindViewById = view.findViewById(h70.g.checkbox);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.checkbox = (ImageView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(h70.g.title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.title = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(h70.g.description);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.description = (TextView) viewFindViewById3;
                final d dVar = d.this;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        d.b.a.d(this.a, dVar, view, view2);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void d(a aVar, d dVar, View view, View view2) {
                CTA cta = aVar.ctaAction;
                if (cta != null) {
                    RecyclerView recyclerView = dVar.permissions;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("permissions");
                        recyclerView = null;
                    }
                    dVar.lastPosition = recyclerView.getChildAdapterPosition(view);
                    v.i0(dVar, cta, false, 2, null);
                    if ((cta.getAction() instanceof Action.DeepLink) && dVar.o0(((Action.DeepLink) cta.getAction()).getUrl())) {
                        d.L0(dVar).H();
                    }
                }
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final ImageView getCheckbox() {
                return this.checkbox;
            }

            public final void f(@Nullable CTA cta) {
                this.ctaAction = cta;
            }

            @NotNull
            public final TextView getDescription() {
                return this.description;
            }

            @NotNull
            public final TextView getTitle() {
                return this.title;
            }
        }

        public b() {
        }

        private final Drawable I(boolean isChecked) {
            return isChecked ? androidx.core.content.a.getDrawable(d.this.requireContext(), h70.e.ic_checkbox_selected) : androidx.core.content.a.getDrawable(d.this.requireContext(), h70.e.ic_checkbox_default);
        }

        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull a holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            MultiPermissionItemModel gVar = d.this.O0().get(position);
            holder.f(gVar.getAction().getActionIncomplete());
            holder.getCheckbox().setBackground(I(gVar.getIsComplete()));
            d0.e(holder.getTitle(), gVar.getTitle().getCta().getText(), gVar.getTitle().getCta().getIcon(), null, null, 24, null);
            d0.f(holder.getDescription(), gVar.getDescription());
        }

        @NotNull
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(h70.i.ftue_item_full_multi_permission, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new a(this, viewInflate);
        }

        public int getItemCount() {
            return d.this.O0().size();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public static final /* synthetic */ i L0(d dVar) {
        return (i) dVar.getViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(d dVar, MultiPermissionModel hVar) {
        TextView textView;
        ImageView imageView;
        View view = dVar.getView();
        if (view != null) {
            view.setBackground(dVar.j0(hVar.getGradient()));
        }
        String imageRef = hVar.getImageDefinition().getImageRef();
        Integer num = null;
        if (imageRef != null) {
            ImageView imageView2 = dVar.image;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView2 = null;
            }
            Context context = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageView imageView3 = dVar.image;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView = null;
            } else {
                imageView = imageView3;
            }
            r.k(context, imageRef, imageView, Integer.valueOf(h70.e.card_placeholder), null, false, null, 112, null);
        }
        TextView textView2 = dVar.title;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(CBSpecialEventsConstants.TITLE);
            textView2 = null;
        }
        d0.f(textView2, hVar.getTitle());
        TextView textView3 = dVar.description;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textView = null;
        } else {
            textView = textView3;
        }
        d0.e(textView, hVar.getDescription().getCta().getText(), hVar.getDescription().getCta().getIcon(), null, null, 24, null);
        dVar.multiPermission.clear();
        dVar.multiPermission.addAll(hVar.f());
        RecyclerView recyclerView = dVar.permissions;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissions");
            recyclerView = null;
        }
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        Button button = dVar.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        int i = 1;
        button.setEnabled(hVar.getIsComplete() || hVar.getAreRequiredCompleted());
        Button button2 = dVar.action;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button2 = null;
        }
        dVar.y0(button2, new ActionModel(hVar.getAction(), hVar.getAction()), hVar.getIsComplete(), new v.a(dVar, num, i, num));
        dVar.ctaAction = hVar.getAction();
        dVar.ctaDescription = hVar.getDescription().getCta();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(d dVar, View view) {
        CTA cta = dVar.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        super.h0(cta, false);
        ((i) dVar.getViewModel()).N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(d dVar, View view) {
        CTA cta = dVar.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        super.h0(cta, false);
    }

    @Override // com.disney.wdpro.support.ftue.v
    @NotNull
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public z l0() {
        z zVar = this.animator;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    @NotNull
    public final List<MultiPermissionItemModel> O0() {
        return this.multiPermission;
    }

    @NotNull
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public i getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (i) new u1(this, getViewModelProviderFactory()).a(i.class);
    }

    public void V0(@NotNull z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<set-?>");
        this.animator = zVar;
    }

    @Override // com.disney.wdpro.support.ftue.v
    @NotNull
    protected Intent g0() {
        Intent intentG0 = super.g0();
        intentG0.putExtra(FtueActivity.EXTRA_PERMISSION_ID, this.multiPermission.get(this.lastPosition).getId());
        return intentG0;
    }

    @NotNull
    public final u1.c getViewModelProviderFactory() {
        u1.c cVar = this.viewModelProviderFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    @Override // com.disney.wdpro.support.ftue.v
    protected void observeLiveData() {
        super.observeLiveData();
        ((i) getViewModel()).M().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.a
            public final Object invoke(Object obj) {
                return d.R0(this.a, (MultiPermissionModel) obj);
            }
        }));
    }

    @Override // com.disney.wdpro.support.ftue.v
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("feature") : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString(FtueActivity.EXTRA_SUCCESS_URL) : null;
            Bundle arguments3 = getArguments();
            boolean z = arguments3 != null ? arguments3.getBoolean(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, true) : true;
            if (string != null) {
                ((i) getViewModel()).P(string, string2, z);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(h70.i.ftue_fragment_full_multi, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.v
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(h70.g.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.action = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.image = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(h70.g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.title = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(h70.g.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.description = (TextView) viewFindViewById4;
        RecyclerView recyclerViewFindViewById = view.findViewById(h70.g.permissions);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.permissions = recyclerView;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissions");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.permissions;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissions");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(new b());
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        V0(new z(context));
        c0.c(l0(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.T0(this.a, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.U0(this.a, view2);
            }
        });
    }
}
