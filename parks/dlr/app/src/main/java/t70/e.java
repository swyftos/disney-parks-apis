package t70;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.c0;
import com.disney.wdpro.support.ftue.d0;
import com.disney.wdpro.support.ftue.v;
import com.disney.wdpro.support.ftue.z;
import h70.i;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004R\"\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010*\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00104¨\u00068"}, d2 = {"Lt70/e;", "Lcom/disney/wdpro/support/ftue/v;", "Lt70/h;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "M0", "(Landroidx/lifecycle/u1$c;)Lt70/h;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "getViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/support/ftue/z;", "animator", "Lcom/disney/wdpro/support/ftue/z;", "L0", "()Lcom/disney/wdpro/support/ftue/z;", "T0", "(Lcom/disney/wdpro/support/ftue/z;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction2", "ctaDescription", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "action2", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", CBSpecialEventsConstants.TITLE, "Landroid/widget/TextView;", "description", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFullStackSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackSingleFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
public final class e extends v<h> {
    private Button action;
    private Button action2;
    public z animator;
    private CTA ctaAction;

    @Nullable
    private CTA ctaAction2;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private TextView title;

    @Inject
    public u1.c viewModelProviderFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: t70.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lt70/e$a;", "", "<init>", "()V", "", "lob", "successUrl", "Lt70/e;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lt70/e;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFullStackSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackSingleFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a(@NotNull String lob, @Nullable String successUrl) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            eVar.setArguments(bundle);
            return eVar;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N0(e eVar, SinglePermissionModel gVar) {
        ImageView imageView;
        View view = eVar.getView();
        if (view != null) {
            view.setBackground(eVar.j0(gVar.getGradient()));
        }
        String imageRef = gVar.getImageDefinition().getImageRef();
        Button button = null;
        if (imageRef != null) {
            ImageView imageView2 = eVar.image;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView2 = null;
            }
            Context context = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageView imageView3 = eVar.image;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView = null;
            } else {
                imageView = imageView3;
            }
            r.k(context, imageRef, imageView, Integer.valueOf(h70.e.card_placeholder), null, false, null, 112, null);
        }
        TextView textView = eVar.title;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(CBSpecialEventsConstants.TITLE);
            textView = null;
        }
        d0.f(textView, gVar.getTitle());
        TextView textView2 = eVar.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textView2 = null;
        }
        d0.d(textView2, gVar.getDescription().getCta().getText(), gVar.getDescription().getCta().getIcon(), null, gVar.getDescription().getDescriptionRichText());
        Button button2 = eVar.action;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button2 = null;
        }
        eVar.y0(button2, gVar.getAction(), gVar.getIsComplete(), new v.a(Integer.valueOf(h70.e.ic_checkmark)));
        eVar.ctaAction = gVar.getAction().getActionIncomplete();
        ActionModel actionModelB = gVar.getAction2();
        if (actionModelB != null) {
            Button button3 = eVar.action2;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("action2");
                button3 = null;
            }
            button3.setVisibility(0);
            Button button4 = eVar.action2;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("action2");
            } else {
                button = button4;
            }
            eVar.y0(button, actionModelB, gVar.getIsComplete(), new v.a(Integer.valueOf(h70.e.ic_checkmark)));
            eVar.ctaAction2 = actionModelB.getActionIncomplete();
        }
        eVar.ctaDescription = gVar.getDescription().getCta();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(e eVar, View view) {
        CTA cta = eVar.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        v.i0(eVar, cta, false, 2, null);
        ((h) eVar.getViewModel()).P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(e eVar, View view) {
        CTA cta = eVar.ctaAction2;
        if (cta != null) {
            ((h) eVar.getViewModel()).I(cta.getDynamicAnalytics());
            ((h) eVar.getViewModel()).N();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(e eVar, View view) {
        CTA cta = eVar.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta2 = eVar.ctaDescription;
            if (cta2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
                cta2 = null;
            }
            v.i0(eVar, cta2, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.support.ftue.v
    @NotNull
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public z l0() {
        z zVar = this.animator;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public h getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (h) new u1(this, getViewModelProviderFactory()).a(h.class);
    }

    public void T0(@NotNull z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<set-?>");
        this.animator = zVar;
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
        ((h) getViewModel()).L().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: t70.a
            public final Object invoke(Object obj) {
                return e.N0(this.a, (SinglePermissionModel) obj);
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
            if (string != null) {
                ((h) getViewModel()).Q(string, string2);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(i.ftue_fragment_full_single, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.v
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(h70.g.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.action = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.action2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.action2 = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(h70.g.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(h70.g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.title = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(h70.g.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.description = (TextView) viewFindViewById5;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        T0(new z(context));
        TextView textView = null;
        c0.c(l0(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: t70.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e.O0(this.a, view2);
            }
        });
        Button button2 = this.action2;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action2");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: t70.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e.Q0(this.a, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: t70.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e.R0(this.a, view2);
            }
        });
    }
}
