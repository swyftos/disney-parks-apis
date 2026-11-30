package l80;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.support.dashboard.CTA;
import g80.c0;
import g80.d0;
import g80.v;
import g80.z;
import j70.i;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import k80.StepByStepItemModel;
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
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0004R\"\u0010\u001e\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00104R\u0016\u0010<\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00104R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Ll80/e;", "Lk80/b;", "Ll80/h;", "<init>", "()V", "", "Lk80/c;", "stepList", "", "s3", "(Ljava/util/List;)V", "Landroidx/lifecycle/u1$c;", "factory", "n3", "(Landroidx/lifecycle/u1$c;)Ll80/h;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Q2", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "getViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lg80/z;", "animator", "Lg80/z;", "m3", "()Lg80/z;", "t3", "(Lg80/z;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "Landroidx/recyclerview/widget/RecyclerView;", "stepByStep", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", WalletWebAnalytics.STATUS_CLOSE, "Landroid/widget/TextView;", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "title", APIConstants.JsonKeys.DESCRIPTION, "", "stepByStepList", "Ljava/util/List;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepByStepHalfFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepHalfFragment.kt\ncom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class e extends k80.b<h> {
    private Button action;
    public z animator;
    private TextView close;
    private CTA ctaAction;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private RecyclerView stepByStep;
    private final List<StepByStepItemModel> stepByStepList = new ArrayList();
    private TextView title;

    @Inject
    public u1.c viewModelProviderFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: l80.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ll80/e$a;", "", "<init>", "()V", "", "lob", "successUrl", "Ll80/e;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ll80/e;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStepByStepHalfFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepHalfFragment.kt\ncom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(String lob, String successUrl) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putString(UserApiClientImpl.PARAM_EPC_FEATURE_KEY, lob);
            if (successUrl != null) {
                bundle.putString("success", successUrl);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o3(e eVar, StepByStepHalfModel gVar) {
        TextView textView;
        ImageView imageView;
        String imageRef = gVar.getImageDefinition().getImageRef();
        TextView textView2 = null;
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
            p.j(context, imageRef, imageView, Integer.valueOf(j70.e.card_placeholder), null, false, null, 112, null);
        }
        TextView textView3 = eVar.title;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            textView3 = null;
        }
        d0.f(textView3, gVar.getTitle());
        TextView textView4 = eVar.description;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(APIConstants.JsonKeys.DESCRIPTION);
            textView = null;
        } else {
            textView = textView4;
        }
        d0.e(textView, gVar.getDescription().getCta().getText(), gVar.getDescription().getCta().getIcon(), null, null, 24, null);
        eVar.s3(gVar.e());
        Button button = eVar.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        eVar.a3(button, gVar.getAction(), gVar.getIsComplete(), new v.a(Integer.valueOf(j70.e.ic_checkmark_inverted)));
        eVar.ctaAction = gVar.getAction().getActionIncomplete();
        eVar.ctaDescription = gVar.getDescription().getCta();
        TextView textView5 = eVar.close;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(WalletWebAnalytics.STATUS_CLOSE);
        } else {
            textView2 = textView5;
        }
        textView2.setText(gVar.getClose());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(e eVar, View view) {
        eVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q3(e eVar, View view) {
        CTA cta = eVar.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        eVar.G2(cta, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r3(e eVar, View view) {
        CTA cta = eVar.ctaDescription;
        CTA cta2 = null;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta3 = eVar.ctaDescription;
            if (cta3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            } else {
                cta2 = cta3;
            }
            eVar.G2(cta2, false);
        }
    }

    private final void s3(List<StepByStepItemModel> stepList) {
        if (stepList != null) {
            this.stepByStepList.clear();
            this.stepByStepList.addAll(stepList);
            RecyclerView recyclerView = this.stepByStep;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
                recyclerView = null;
            }
            RecyclerView.h adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    @Override // g80.v
    protected void Q2() {
        super.Q2();
        ((h) q2()).a0().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: l80.d
            public final Object invoke(Object obj) {
                return e.o3(this.a, (StepByStepHalfModel) obj);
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
    /* JADX INFO: renamed from: m3, reason: merged with bridge method [inline-methods] */
    public z K2() {
        z zVar = this.animator;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    /* JADX INFO: renamed from: n3, reason: merged with bridge method [inline-methods] */
    public h p2(u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (h) new u1(this, getViewModelProviderFactory()).a(h.class);
    }

    @Override // g80.v
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString(UserApiClientImpl.PARAM_EPC_FEATURE_KEY) : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("success") : null;
            if (string != null) {
                ((h) q2()).c0(string, string2);
            }
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return LayoutInflater.from(requireContext()).inflate(i.ftue_fragment_step_by_step_half, container, false);
    }

    @Override // g80.v
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(j70.g.step_by_step);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.stepByStep = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(j70.g.close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.close = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(j70.g.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.action = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(j70.g.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(j70.g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.title = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(j70.g.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.description = (TextView) viewFindViewById5;
        View view2 = this.stepByStep;
        TextView textView = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
            view2 = null;
        }
        view2.setVisibility(0);
        RecyclerView recyclerView = this.stepByStep;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.stepByStep;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(new k80.a(this.stepByStepList, i.ftue_item_step_by_step_half));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        t3(new z(context));
        TextView textView2 = this.close;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(WalletWebAnalytics.STATUS_CLOSE);
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: l80.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                e.p3(this.a, view3);
            }
        });
        c0.c(K2(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: l80.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                e.q3(this.a, view3);
            }
        });
        TextView textView3 = this.description;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(APIConstants.JsonKeys.DESCRIPTION);
        } else {
            textView = textView3;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: l80.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                e.r3(this.a, view3);
            }
        });
    }

    public void t3(z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<set-?>");
        this.animator = zVar;
    }
}
