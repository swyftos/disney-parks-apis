package com.disney.wdpro.support.ftue.step_by_step.half;

import android.content.ComponentCallbacks2;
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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.SupportComponentProvider;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.FullStackAnimator;
import com.disney.wdpro.support.ftue.ViewAnimator;
import com.disney.wdpro.support.ftue.ViewUtilKt;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepAdapter;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepFragment;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.ImageUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepByStepHalfFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001bH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0014J\u0012\u0010%\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020)2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0018\u00100\u001a\u00020#2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000102H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00064"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfFragment;", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepFragment;", "Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfViewModel;", "()V", AnalyticsConstants.ACTION, "Landroid/widget/Button;", "animator", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/FullStackAnimator;)V", "close", "Landroid/widget/TextView;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "description", "image", "Landroid/widget/ImageView;", "stepByStep", "Landroidx/recyclerview/widget/RecyclerView;", "stepByStepList", "", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", "title", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "getOrCreateViewModel", "factory", "injectThis", "", "observeLiveData", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "populateStepByStep", "stepList", "", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StepByStepHalfFragment extends StepByStepFragment<StepByStepHalfViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Button action;
    public FullStackAnimator animator;
    private TextView close;
    private CTA ctaAction;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private RecyclerView stepByStep;
    private TextView title;

    @Inject
    public ViewModelProvider.Factory viewModelProviderFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final List<StepByStepItemModel> stepByStepList = new ArrayList();

    @Override // com.disney.wdpro.support.ftue.step_by_step.StepByStepFragment, com.disney.wdpro.support.ftue.FtueFragment
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.disney.wdpro.support.ftue.step_by_step.StepByStepFragment, com.disney.wdpro.support.ftue.FtueFragment
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.disney.wdpro.support.ftue.step_by_step.StepByStepFragment, com.disney.wdpro.support.ftue.FtueFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final ViewModelProvider.Factory getViewModelProviderFactory() {
        ViewModelProvider.Factory factory = this.viewModelProviderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    public final void setViewModelProviderFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelProviderFactory = factory;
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

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public StepByStepHalfViewModel m105getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (StepByStepHalfViewModel) new ViewModelProvider((ViewModelStoreOwner) this, getViewModelProviderFactory()).get(StepByStepHalfViewModel.class);
    }

    public void injectThis() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ComponentCallbacks2 application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.support.SupportComponentProvider");
            ((SupportComponentProvider) application).getSupportComponent().inject(this);
        }
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString(FtueActivity.EXTRA_LOB_ID) : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString(FtueActivity.EXTRA_SUCCESS_URL) : null;
            if (string != null) {
                ((StepByStepHalfViewModel) getViewModel()).onLob(string, string2);
            }
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return LayoutInflater.from(requireContext()).inflate(R.layout.ftue_fragment_step_by_step_half, container, false);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.step_by_step);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "view.findViewById(R.id.step_by_step)");
        this.stepByStep = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.close)");
        this.close = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.action)");
        this.action = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.image)");
        this.image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.title)");
        this.title = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.description)");
        this.description = (TextView) viewFindViewById5;
        RecyclerView recyclerView = this.stepByStep;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
            recyclerView = null;
        }
        recyclerView.setVisibility(0);
        RecyclerView recyclerView2 = this.stepByStep;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView3 = this.stepByStep;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepByStep");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(new StepByStepAdapter(this.stepByStepList, R.layout.ftue_item_step_by_step_half));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        setAnimator(new FullStackAnimator(context));
        TextView textView2 = this.close;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepByStepHalfFragment.onViewCreated$lambda$3(this.f$0, view2);
            }
        });
        ViewAnimator.entry$default(getAnimator(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepByStepHalfFragment.onViewCreated$lambda$4(this.f$0, view2);
            }
        });
        TextView textView3 = this.description;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView3;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StepByStepHalfFragment.onViewCreated$lambda$6(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(StepByStepHalfFragment stepByStepHalfFragment, View view) {
        Intrinsics.checkNotNullParameter(stepByStepHalfFragment, "this$0");
        stepByStepHalfFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(StepByStepHalfFragment stepByStepHalfFragment, View view) {
        Intrinsics.checkNotNullParameter(stepByStepHalfFragment, "this$0");
        CTA cta = stepByStepHalfFragment.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        stepByStepHalfFragment.callAction(cta, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(StepByStepHalfFragment stepByStepHalfFragment, View view) {
        Intrinsics.checkNotNullParameter(stepByStepHalfFragment, "this$0");
        CTA cta = stepByStepHalfFragment.ctaDescription;
        CTA cta2 = null;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta3 = stepByStepHalfFragment.ctaDescription;
            if (cta3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            } else {
                cta2 = cta3;
            }
            stepByStepHalfFragment.callAction(cta2, false);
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

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        LiveData<StepByStepHalfModel> content = ((StepByStepHalfViewModel) getViewModel()).getContent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<StepByStepHalfModel, Unit> function1 = new Function1<StepByStepHalfModel, Unit>() { // from class: com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment.observeLiveData.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StepByStepHalfModel) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(StepByStepHalfModel stepByStepHalfModel) {
                TextView textView;
                String imageRef = stepByStepHalfModel.getImageDefinition().getImageRef();
                TextView textView2 = null;
                if (imageRef != null) {
                    StepByStepHalfFragment stepByStepHalfFragment = StepByStepHalfFragment.this;
                    ImageView imageView = stepByStepHalfFragment.image;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView = null;
                    }
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "image.context");
                    ImageView imageView2 = stepByStepHalfFragment.image;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView2 = null;
                    }
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
                }
                TextView textView3 = StepByStepHalfFragment.this.title;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                    textView3 = null;
                }
                ViewUtilKt.setTextView(textView3, stepByStepHalfModel.getTitle());
                TextView textView4 = StepByStepHalfFragment.this.description;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView = null;
                } else {
                    textView = textView4;
                }
                ViewUtilKt.setTextIconView$default(textView, stepByStepHalfModel.getDescription().getCta().getText(), stepByStepHalfModel.getDescription().getCta().getIcon(), null, 8, null);
                StepByStepHalfFragment.this.populateStepByStep(stepByStepHalfModel.getStepByStep());
                StepByStepHalfFragment stepByStepHalfFragment2 = StepByStepHalfFragment.this;
                Button button = stepByStepHalfFragment2.action;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
                    button = null;
                }
                stepByStepHalfFragment2.setActionButtonContent(button, stepByStepHalfModel.getAction(), stepByStepHalfModel.isComplete(), new FtueFragment.ButtonStyle(Integer.valueOf(R.drawable.ic_checkmark_inverted)));
                StepByStepHalfFragment.this.ctaAction = stepByStepHalfModel.getAction().getActionIncomplete();
                StepByStepHalfFragment.this.ctaDescription = stepByStepHalfModel.getDescription().getCta();
                TextView textView5 = StepByStepHalfFragment.this.close;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("close");
                } else {
                    textView2 = textView5;
                }
                textView2.setText(stepByStepHalfModel.getClose());
            }
        };
        content.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                StepByStepHalfFragment.observeLiveData$lambda$8(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$8(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: compiled from: StepByStepHalfFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfFragment;", "lob", "", "successUrl", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StepByStepHalfFragment newInstance(String lob, String successUrl) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            StepByStepHalfFragment stepByStepHalfFragment = new StepByStepHalfFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FtueActivity.EXTRA_LOB_ID, lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            stepByStepHalfFragment.setArguments(bundle);
            return stepByStepHalfFragment;
        }
    }
}
