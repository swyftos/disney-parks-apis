package u70;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.a0;
import com.disney.wdpro.support.ftue.c0;
import com.disney.wdpro.support.ftue.d0;
import com.disney.wdpro.support.ftue.v;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004R\"\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010,R\u0016\u00104\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010,R\u0016\u00105\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00106¨\u0006:"}, d2 = {"Lu70/f;", "Lcom/disney/wdpro/support/ftue/v;", "Lu70/i;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "N0", "(Landroidx/lifecycle/u1$c;)Lu70/i;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "getViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/support/ftue/a0;", "animator", "Lcom/disney/wdpro/support/ftue/a0;", "M0", "()Lcom/disney/wdpro/support/ftue/a0;", "V0", "(Lcom/disney/wdpro/support/ftue/a0;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "Landroid/widget/TextView;", "close", "Landroid/widget/TextView;", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", CBSpecialEventsConstants.TITLE, "description", "background", "Landroid/view/View;", "card", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HalfStackFragment.kt\ncom/disney/wdpro/support/ftue/half_stack/HalfStackFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class f extends v<i> {
    private Button action;
    public a0 animator;
    private View background;
    private View card;
    private TextView close;
    private CTA ctaAction;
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

    /* JADX INFO: renamed from: u70.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lu70/f$a;", "", "<init>", "()V", "", "lob", "successUrl", "Lu70/f;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lu70/f;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HalfStackFragment.kt\ncom/disney/wdpro/support/ftue/half_stack/HalfStackFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a(@NotNull String lob, @Nullable String successUrl) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            f fVar = new f();
            Bundle bundle = new Bundle();
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            fVar.setArguments(bundle);
            return fVar;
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
    public static final Unit O0(f fVar, HalfStackModel hVar) {
        TextView textView;
        ImageView imageView;
        String imageRef = hVar.getImageDefinition().getImageRef();
        TextView textView2 = null;
        if (imageRef != null) {
            ImageView imageView2 = fVar.image;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView2 = null;
            }
            Context context = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageView imageView3 = fVar.image;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView = null;
            } else {
                imageView = imageView3;
            }
            r.k(context, imageRef, imageView, Integer.valueOf(h70.e.card_placeholder), null, false, null, 112, null);
        }
        TextView textView3 = fVar.title;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(CBSpecialEventsConstants.TITLE);
            textView3 = null;
        }
        d0.f(textView3, hVar.getTitle());
        int color = androidx.core.content.a.getColor(fVar.requireContext(), h70.c.disney_actionable_blue);
        TextView textView4 = fVar.description;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textView = null;
        } else {
            textView = textView4;
        }
        d0.e(textView, hVar.getDescription().getCta().getText(), hVar.getDescription().getCta().getIcon(), Integer.valueOf(color), null, 16, null);
        Button button = fVar.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setEnabled(hVar.getIsComplete());
        Button button2 = fVar.action;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button2 = null;
        }
        fVar.y0(button2, hVar.getAction(), hVar.getIsComplete(), new v.a(Integer.valueOf(h70.e.ic_checkmark_inverted)));
        fVar.ctaAction = hVar.getAction().getActionIncomplete();
        fVar.ctaDescription = hVar.getDescription().getCta();
        TextView textView5 = fVar.close;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close");
        } else {
            textView2 = textView5;
        }
        textView2.setText(hVar.getClose());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(f fVar, View view) {
        fVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(f fVar, View view) {
        CTA cta = fVar.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        v.i0(fVar, cta, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(f fVar, View view) {
        CTA cta = fVar.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta2 = fVar.ctaDescription;
            if (cta2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
                cta2 = null;
            }
            v.i0(fVar, cta2, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U0(f fVar, View view, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Rect rect = new Rect();
        View view2 = fVar.card;
        ImageView imageView = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            view2 = null;
        }
        view2.getGlobalVisibleRect(rect);
        if (!rect.contains(x, y)) {
            ImageView imageView2 = fVar.image;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
            } else {
                imageView = imageView2;
            }
            imageView.getGlobalVisibleRect(rect);
            if (!rect.contains(x, y)) {
                fVar.dismiss();
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.support.ftue.v
    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public a0 l0() {
        a0 a0Var = this.animator;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public i getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (i) new u1(this, getViewModelProviderFactory()).a(i.class);
    }

    public void V0(@NotNull a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "<set-?>");
        this.animator = a0Var;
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
        ((i) getViewModel()).K().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: u70.e
            public final Object invoke(Object obj) {
                return f.O0(this.a, (HalfStackModel) obj);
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
                ((i) getViewModel()).L(string, string2);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(h70.i.ftue_fragment_half_stack, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.v
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(h70.g.close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.close = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.action = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(h70.g.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(h70.g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.title = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(h70.g.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.description = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(h70.g.background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.background = viewFindViewById6;
        View viewFindViewById7 = view.findViewById(h70.g.card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.card = viewFindViewById7;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        V0(new a0(context));
        TextView textView = this.close;
        View view2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: u70.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                f.Q0(this.a, view3);
            }
        });
        c0.c(l0(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: u70.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                f.R0(this.a, view3);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: u70.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                f.T0(this.a, view3);
            }
        });
        View view3 = this.background;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("background");
        } else {
            view2 = view3;
        }
        view2.setOnTouchListener(new View.OnTouchListener() { // from class: u70.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                return f.U0(this.a, view4, motionEvent);
            }
        });
    }
}
