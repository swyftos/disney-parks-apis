package w70;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.c0;
import com.disney.wdpro.support.ftue.d0;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import com.disney.wdpro.support.ftue.v;
import com.disney.wdpro.support.ftue.z;
import h70.i;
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
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0004R\"\u0010\u001e\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00106R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lw70/d;", "Lcom/disney/wdpro/support/ftue/step_by_step/b;", "Lw70/g;", "<init>", "()V", "", "Lcom/disney/wdpro/support/ftue/step_by_step/c;", "stepList", "", "Q0", "(Ljava/util/List;)V", "Landroidx/lifecycle/u1$c;", "factory", "L0", "(Landroidx/lifecycle/u1$c;)Lw70/g;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "getViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/support/ftue/z;", "animator", "Lcom/disney/wdpro/support/ftue/z;", "J0", "()Lcom/disney/wdpro/support/ftue/z;", "R0", "(Lcom/disney/wdpro/support/ftue/z;)V", "Landroidx/recyclerview/widget/RecyclerView;", "stepByStep", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", CBSpecialEventsConstants.TITLE, "Landroid/widget/TextView;", "description", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "", "stepByStepList", "Ljava/util/List;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepByStepSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepSingleFragment.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
public final class d extends com.disney.wdpro.support.ftue.step_by_step.b<g> {
    private Button action;
    public z animator;
    private CTA ctaAction;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private RecyclerView stepByStep;

    @NotNull
    private final List<StepByStepItemModel> stepByStepList = new ArrayList();
    private TextView title;

    @Inject
    public u1.c viewModelProviderFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: w70.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lw70/d$a;", "", "<init>", "()V", "", "lob", "successUrl", "permissionId", "Lw70/d;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lw70/d;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStepByStepSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepSingleFragment.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a(@NotNull String lob, @Nullable String successUrl, @Nullable String permissionId) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            bundle.putString(FtueActivity.EXTRA_PERMISSION_ID, permissionId);
            dVar.setArguments(bundle);
            return dVar;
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
    public static final Unit M0(d dVar, f fVar) {
        TextView textView;
        ImageView imageView;
        View view = dVar.getView();
        if (view != null) {
            view.setBackground(dVar.j0(fVar.getGradient()));
        }
        String imageRef = fVar.getImageDefinition().getImageRef();
        Button button = null;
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
        d0.f(textView2, fVar.getTitle());
        TextView textView3 = dVar.description;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textView = null;
        } else {
            textView = textView3;
        }
        d0.e(textView, fVar.getDescription().getCta().getText(), fVar.getDescription().getCta().getIcon(), null, null, 24, null);
        dVar.Q0(fVar.e());
        Button button2 = dVar.action;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
        } else {
            button = button2;
        }
        dVar.y0(button, fVar.getAction(), fVar.getIsComplete(), new v.a(Integer.valueOf(h70.e.ic_checkmark)));
        dVar.ctaAction = fVar.getAction().getActionIncomplete();
        dVar.ctaDescription = fVar.getDescription().getCta();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(d dVar, View view) {
        CTA cta = dVar.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        dVar.h0(cta, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(d dVar, View view) {
        CTA cta = dVar.ctaDescription;
        CTA cta2 = null;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta3 = dVar.ctaDescription;
            if (cta3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            } else {
                cta2 = cta3;
            }
            dVar.h0(cta2, false);
        }
    }

    private final void Q0(List<StepByStepItemModel> stepList) {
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

    @Override // com.disney.wdpro.support.ftue.v
    @NotNull
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public z l0() {
        z zVar = this.animator;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public g getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (g) new u1(this, getViewModelProviderFactory()).a(g.class);
    }

    public void R0(@NotNull z zVar) {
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
        ((g) getViewModel()).K().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: w70.a
            public final Object invoke(Object obj) {
                return d.M0(this.a, (f) obj);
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
            String string3 = arguments3 != null ? arguments3.getString(FtueActivity.EXTRA_PERMISSION_ID) : null;
            if (string != null) {
                ((g) getViewModel()).M(string, string2, string3);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(i.ftue_fragment_step_by_step_single, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.v
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(h70.g.step_by_step);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.stepByStep = recyclerViewFindViewById;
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
        RecyclerView recyclerView = this.stepByStep;
        TextView textView = null;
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
        recyclerView2.setAdapter(new com.disney.wdpro.support.ftue.step_by_step.a(this.stepByStepList, i.ftue_item_step_by_step_single));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        R0(new z(context));
        c0.c(l0(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: w70.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.N0(this.a, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: w70.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.O0(this.a, view2);
            }
        });
    }
}
