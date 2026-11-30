package h80;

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
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import g80.ActionModel;
import g80.c0;
import g80.d0;
import g80.v;
import g80.z;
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
import v80.p;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002DEB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lh80/d;", "Lg80/v;", "Lh80/i;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "q3", "(Landroidx/lifecycle/u1$c;)Lh80/i;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Q2", "Landroid/content/Intent;", "F2", "()Landroid/content/Intent;", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "getViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lg80/z;", "animator", "Lg80/z;", "o3", "()Lg80/z;", "u3", "(Lg80/z;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", APIConstants.JsonKeys.DESCRIPTION, "Landroidx/recyclerview/widget/RecyclerView;", "permissions", "Landroidx/recyclerview/widget/RecyclerView;", "", "Lh80/g;", "multiPermission", "Ljava/util/List;", "p3", "()Ljava/util/List;", "", "lastPosition", "I", "Companion", "b", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final List<MultiPermissionItemModel> multiPermission = new ArrayList();
    private int lastPosition = -1;

    /* JADX INFO: renamed from: h80.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lh80/d$a;", "", "<init>", "()V", "", "lob", "successUrl", "", "ignoreOptionals", "Lh80/d;", "a", "(Ljava/lang/String;Ljava/lang/String;Z)Lh80/d;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFullStackMultiFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackMultiFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(String lob, String successUrl, boolean ignoreOptionals) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putString(UserApiClientImpl.PARAM_EPC_FEATURE_KEY, lob);
            if (successUrl != null) {
                bundle.putString("success", successUrl);
            }
            bundle.putBoolean("ignoreOptionals", ignoreOptionals);
            dVar.setArguments(bundle);
            return dVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0013\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lh80/d$b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lh80/d$b$a;", "Lh80/d;", "<init>", "(Lh80/d;)V", "", "isChecked", "Landroid/graphics/drawable/Drawable;", "I", "(Z)Landroid/graphics/drawable/Drawable;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "K", "(Landroid/view/ViewGroup;I)Lh80/d$b$a;", "getItemCount", "()I", "holder", "position", "", "J", "(Lh80/d$b$a;I)V", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.h<a> {

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lh80/d$b$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Lh80/d$b;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "getCtaAction", "()Lcom/disney/wdpro/support/dashboard/CTA;", "i", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "Landroid/widget/ImageView;", "checkbox", "Landroid/widget/ImageView;", "h", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", APIConstants.JsonKeys.DESCRIPTION, "getDescription", "setDescription", "(Landroid/widget/TextView;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class a extends RecyclerView.f0 {
            private final ImageView checkbox;
            private CTA ctaAction;
            private TextView description;
            final /* synthetic */ b this$0;
            private final TextView title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, final View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.this$0 = bVar;
                View viewFindViewById = view.findViewById(j70.g.checkbox);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.checkbox = (ImageView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(j70.g.title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.title = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(j70.g.description);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.description = (TextView) viewFindViewById3;
                final d dVar = d.this;
                view.setOnClickListener(new View.OnClickListener() { // from class: h80.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        d.b.a.g(this.a, dVar, view, view2);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void g(a aVar, d dVar, View view, View view2) {
                CTA cta = aVar.ctaAction;
                if (cta != null) {
                    RecyclerView recyclerView = dVar.permissions;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("permissions");
                        recyclerView = null;
                    }
                    dVar.lastPosition = recyclerView.x0(view);
                    v.H2(dVar, cta, false, 2, null);
                    if ((cta.getAction() instanceof Action.DeepLink) && dVar.O2(((Action.DeepLink) cta.getAction()).getUrl())) {
                        d.m3(dVar).X();
                    }
                }
            }

            public final TextView getDescription() {
                return this.description;
            }

            public final TextView getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final ImageView getCheckbox() {
                return this.checkbox;
            }

            public final void i(CTA cta) {
                this.ctaAction = cta;
            }
        }

        public b() {
        }

        private final Drawable I(boolean isChecked) {
            return isChecked ? androidx.core.content.a.getDrawable(d.this.requireContext(), j70.e.ic_checkbox_selected) : androidx.core.content.a.getDrawable(d.this.requireContext(), j70.e.ic_checkbox_default);
        }

        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(a holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            MultiPermissionItemModel gVar = d.this.p3().get(position);
            holder.i(gVar.getAction().getActionIncomplete());
            holder.getCheckbox().setBackground(I(gVar.getIsComplete()));
            d0.e(holder.getTitle(), gVar.getTitle().getCta().getText(), gVar.getTitle().getCta().getIcon(), null, null, 24, null);
            d0.f(holder.getDescription(), gVar.getDescription());
        }

        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(j70.i.ftue_item_full_multi_permission, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new a(this, viewInflate);
        }

        public int getItemCount() {
            return d.this.p3().size();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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

    public static final /* synthetic */ i m3(d dVar) {
        return (i) dVar.q2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r3(d dVar, MultiPermissionModel hVar) {
        TextView textView;
        ImageView imageView;
        View view = dVar.getView();
        if (view != null) {
            view.setBackground(dVar.I2(hVar.getGradient()));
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
            p.j(context, imageRef, imageView, Integer.valueOf(j70.e.card_placeholder), null, false, null, 112, null);
        }
        TextView textView2 = dVar.title;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            textView2 = null;
        }
        d0.f(textView2, hVar.getTitle());
        TextView textView3 = dVar.description;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(APIConstants.JsonKeys.DESCRIPTION);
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
        dVar.a3(button2, new ActionModel(hVar.getAction(), hVar.getAction()), hVar.getIsComplete(), new v.a(dVar, num, i, num));
        dVar.ctaAction = hVar.getAction();
        dVar.ctaDescription = hVar.getDescription().getCta();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(d dVar, View view) {
        CTA cta = dVar.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        super.G2(cta, false);
        ((i) dVar.q2()).d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(d dVar, View view) {
        CTA cta = dVar.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        super.G2(cta, false);
    }

    @Override // g80.v
    protected Intent F2() {
        Intent intentF2 = super.F2();
        intentF2.putExtra("ftue_permission_id", this.multiPermission.get(this.lastPosition).getId());
        return intentF2;
    }

    @Override // g80.v
    protected void Q2() {
        super.Q2();
        ((i) q2()).c0().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: h80.a
            public final Object invoke(Object obj) {
                return d.r3(this.a, (MultiPermissionModel) obj);
            }
        }));
    }

    public final u1.c getViewModelProviderFactory() {
        u1.c cVar = this.viewModelProviderFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    @Override // g80.v
    /* JADX INFO: renamed from: o3, reason: merged with bridge method [inline-methods] */
    public z K2() {
        z zVar = this.animator;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    @Override // g80.v
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString(UserApiClientImpl.PARAM_EPC_FEATURE_KEY) : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("success") : null;
            Bundle arguments3 = getArguments();
            boolean z = arguments3 != null ? arguments3.getBoolean("ignoreOptionals", true) : true;
            if (string != null) {
                ((i) q2()).e0(string, string2, z);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(j70.i.ftue_fragment_full_multi, (ViewGroup) null);
    }

    @Override // g80.v
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(j70.g.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.action = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(j70.g.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.image = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(j70.g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.title = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(j70.g.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.description = (TextView) viewFindViewById4;
        RecyclerView recyclerViewFindViewById = view.findViewById(j70.g.permissions);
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
        u3(new z(context));
        c0.c(K2(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: h80.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.s3(this.a, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(APIConstants.JsonKeys.DESCRIPTION);
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: h80.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.t3(this.a, view2);
            }
        });
    }

    public final List<MultiPermissionItemModel> p3() {
        return this.multiPermission;
    }

    /* JADX INFO: renamed from: q3, reason: merged with bridge method [inline-methods] */
    public i p2(u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (i) new u1(this, getViewModelProviderFactory()).a(i.class);
    }

    public void u3(z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<set-?>");
        this.animator = zVar;
    }
}
