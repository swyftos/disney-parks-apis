package com.disney.wdpro.support.ftue.step_by_step.single;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.FullStackAnimator;
import com.disney.wdpro.support.ftue.ViewAnimator;
import com.disney.wdpro.support.ftue.ViewUtilKt;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepAdapter;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepFragment;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import com.disney.wdpro.support.util.ImageUtils;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StepByStepSingleFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0004R\"\u0010\u001e\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00106R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment;", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepFragment;", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleViewModel;", "<init>", "()V", "", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", "stepList", "", "populateStepByStep", "(Ljava/util/List;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/ViewModelProvider$Factory;)Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleViewModel;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "animator", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/FullStackAnimator;)V", "Landroidx/recyclerview/widget/RecyclerView;", "stepByStep", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "description", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "", "stepByStepList", "Ljava/util/List;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nStepByStepSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepSingleFragment.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
public final class StepByStepSingleFragment extends StepByStepFragment<StepByStepSingleViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Button action;
    public FullStackAnimator animator;
    private CTA ctaAction;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private RecyclerView stepByStep;
    private final List<StepByStepItemModel> stepByStepList = new ArrayList();
    private TextView title;

    @Inject
    public ViewModelProvider.Factory viewModelProviderFactory;

    public final ViewModelProvider.Factory getViewModelProviderFactory() {
        ViewModelProvider.Factory factory = this.viewModelProviderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public FullStackAnimator getAnimator() {
        FullStackAnimator fullStackAnimator = this.animator;
        if (fullStackAnimator != null) {
            return fullStackAnimator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    public void setAnimator(FullStackAnimator fullStackAnimator) {
        Intrinsics.checkNotNullParameter(fullStackAnimator, "<set-?>");
        this.animator = fullStackAnimator;
    }

    @Override // com.disney.wdpro.commons.viewmodels.ViewModelFragment
    public StepByStepSingleViewModel getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (StepByStepSingleViewModel) new ViewModelProvider(this, getViewModelProviderFactory()).get(StepByStepSingleViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.ftue.FtueFragment, com.disney.wdpro.commons.BaseFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("feature") : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("success") : null;
            Bundle arguments3 = getArguments();
            String string3 = arguments3 != null ? arguments3.getString("ftue_permission_id") : null;
            if (string != null) {
                ((StepByStepSingleViewModel) getViewModel()).onLob(string, string2, string3);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.ftue_fragment_step_by_step_single, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.step_by_step);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "view.findViewById(R.id.step_by_step)");
        this.stepByStep = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(R$id.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.action)");
        this.action = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.image)");
        this.image = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.title)");
        this.title = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.description)");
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
        recyclerView2.setAdapter(new StepByStepAdapter(this.stepByStepList, R$layout.ftue_item_step_by_step_single));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        setAnimator(new FullStackAnimator(context));
        ViewAnimator.entry$default(getAnimator(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepByStepSingleFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepByStepSingleFragment.onViewCreated$lambda$4(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(StepByStepSingleFragment stepByStepSingleFragment, View view) {
        Intrinsics.checkNotNullParameter(stepByStepSingleFragment, "this$0");
        CTA cta = stepByStepSingleFragment.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        stepByStepSingleFragment.callAction(cta, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(StepByStepSingleFragment stepByStepSingleFragment, View view) {
        Intrinsics.checkNotNullParameter(stepByStepSingleFragment, "this$0");
        CTA cta = stepByStepSingleFragment.ctaDescription;
        CTA cta2 = null;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta3 = stepByStepSingleFragment.ctaDescription;
            if (cta3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            } else {
                cta2 = cta3;
            }
            stepByStepSingleFragment.callAction(cta2, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateStepByStep(List<StepByStepItemModel> stepList) {
        if (stepList != null) {
            this.stepByStepList.clear();
            this.stepByStepList.addAll(stepList);
            RecyclerView recyclerView = this.stepByStep;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
                recyclerView = null;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        ((StepByStepSingleViewModel) getViewModel()).getContent().observe(getViewLifecycleOwner(), new StepByStepSingleFragment$sam$androidx_lifecycle_Observer$0(new Function1<StepByStepSingleModel, Unit>() { // from class: com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment.observeLiveData.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StepByStepSingleModel) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(StepByStepSingleModel stepByStepSingleModel) {
                TextView textView;
                View view = StepByStepSingleFragment.this.getView();
                if (view != null) {
                    view.setBackground(StepByStepSingleFragment.this.createGradientDrawable(stepByStepSingleModel.getGradient()));
                }
                String imageRef = stepByStepSingleModel.getImageDefinition().getImageRef();
                Button button = null;
                if (imageRef != null) {
                    StepByStepSingleFragment stepByStepSingleFragment = StepByStepSingleFragment.this;
                    ImageView imageView = stepByStepSingleFragment.image;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView = null;
                    }
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "image.context");
                    ImageView imageView2 = stepByStepSingleFragment.image;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView2 = null;
                    }
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R$drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
                }
                TextView textView2 = StepByStepSingleFragment.this.title;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                    textView2 = null;
                }
                ViewUtilKt.setTextView(textView2, stepByStepSingleModel.getTitle());
                TextView textView3 = StepByStepSingleFragment.this.description;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView = null;
                } else {
                    textView = textView3;
                }
                ViewUtilKt.setTextIconView$default(textView, stepByStepSingleModel.getDescription().getCta().getText(), stepByStepSingleModel.getDescription().getCta().getIcon(), null, null, 24, null);
                StepByStepSingleFragment.this.populateStepByStep(stepByStepSingleModel.getSteps());
                StepByStepSingleFragment stepByStepSingleFragment2 = StepByStepSingleFragment.this;
                Button button2 = stepByStepSingleFragment2.action;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("action");
                } else {
                    button = button2;
                }
                stepByStepSingleFragment2.setActionButtonContent(button, stepByStepSingleModel.getAction(), stepByStepSingleModel.getIsComplete(), new FtueFragment.ButtonStyle(Integer.valueOf(R$drawable.ic_checkmark)));
                StepByStepSingleFragment.this.ctaAction = stepByStepSingleModel.getAction().getActionIncomplete();
                StepByStepSingleFragment.this.ctaDescription = stepByStepSingleModel.getDescription().getCta();
            }
        }));
    }

    /* JADX INFO: compiled from: StepByStepSingleFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment;", "lob", "", "successUrl", "permissionId", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nStepByStepSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepSingleFragment.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StepByStepSingleFragment newInstance(String lob, String successUrl, String permissionId) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            StepByStepSingleFragment stepByStepSingleFragment = new StepByStepSingleFragment();
            Bundle bundle = new Bundle();
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString("success", successUrl);
            }
            bundle.putString("ftue_permission_id", permissionId);
            stepByStepSingleFragment.setArguments(bundle);
            return stepByStepSingleFragment;
        }
    }
}
