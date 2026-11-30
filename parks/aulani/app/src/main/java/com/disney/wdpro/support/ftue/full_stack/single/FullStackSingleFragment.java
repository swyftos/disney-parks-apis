package com.disney.wdpro.support.ftue.full_stack.single;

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
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.SupportComponentProvider;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.FullStackAnimator;
import com.disney.wdpro.support.ftue.ViewAnimator;
import com.disney.wdpro.support.ftue.ViewUtilKt;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.ImageUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullStackSingleFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0014J\u0012\u0010\u001f\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010!H\u0017J\u001a\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020#2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment;", "Lcom/disney/wdpro/support/ftue/FtueFragment;", "Lcom/disney/wdpro/support/ftue/full_stack/single/SingleViewModel;", "()V", AnalyticsConstants.ACTION, "Landroid/widget/Button;", "animator", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/FullStackAnimator;)V", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "description", "Landroid/widget/TextView;", "image", "Landroid/widget/ImageView;", "title", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "getOrCreateViewModel", "factory", "injectThis", "", "observeLiveData", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FullStackSingleFragment extends FtueFragment<SingleViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Button action;
    public FullStackAnimator animator;
    private CTA ctaAction;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private TextView title;

    @Inject
    public ViewModelProvider.Factory viewModelProviderFactory;

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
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

    @Override // com.disney.wdpro.support.ftue.FtueFragment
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
    public SingleViewModel m96getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (SingleViewModel) new ViewModelProvider((ViewModelStoreOwner) this, getViewModelProviderFactory()).get(SingleViewModel.class);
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
                ((SingleViewModel) getViewModel()).onLob(string, string2);
            }
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.ftue_fragment_full_single, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.action)");
        this.action = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.image)");
        this.image = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.title)");
        this.title = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.description)");
        this.description = (TextView) viewFindViewById4;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        setAnimator(new FullStackAnimator(context));
        TextView textView = null;
        ViewAnimator.entry$default(getAnimator(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackSingleFragment.onViewCreated$lambda$3(this.f$0, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackSingleFragment.onViewCreated$lambda$5(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(FullStackSingleFragment fullStackSingleFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackSingleFragment, "this$0");
        FullStackSingleFragment fullStackSingleFragment2 = fullStackSingleFragment;
        CTA cta = fullStackSingleFragment.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        FtueFragment.callAction$default(fullStackSingleFragment2, cta, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(FullStackSingleFragment fullStackSingleFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackSingleFragment, "this$0");
        CTA cta = fullStackSingleFragment.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            FullStackSingleFragment fullStackSingleFragment2 = fullStackSingleFragment;
            CTA cta2 = fullStackSingleFragment.ctaDescription;
            if (cta2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
                cta2 = null;
            }
            FtueFragment.callAction$default(fullStackSingleFragment2, cta2, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        LiveData<SinglePermissionModel> content = ((SingleViewModel) getViewModel()).getContent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<SinglePermissionModel, Unit> function1 = new Function1<SinglePermissionModel, Unit>() { // from class: com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment.observeLiveData.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SinglePermissionModel) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SinglePermissionModel singlePermissionModel) {
                TextView textView;
                View view = FullStackSingleFragment.this.getView();
                if (view != null) {
                    view.setBackground(FullStackSingleFragment.this.createGradientDrawable(singlePermissionModel.getGradient()));
                }
                String imageRef = singlePermissionModel.getImageDefinition().getImageRef();
                Button button = null;
                if (imageRef != null) {
                    FullStackSingleFragment fullStackSingleFragment = FullStackSingleFragment.this;
                    ImageView imageView = fullStackSingleFragment.image;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView = null;
                    }
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "image.context");
                    ImageView imageView2 = fullStackSingleFragment.image;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView2 = null;
                    }
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
                }
                TextView textView2 = FullStackSingleFragment.this.title;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                    textView2 = null;
                }
                ViewUtilKt.setTextView(textView2, singlePermissionModel.getTitle());
                TextView textView3 = FullStackSingleFragment.this.description;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView = null;
                } else {
                    textView = textView3;
                }
                ViewUtilKt.setTextIconView$default(textView, singlePermissionModel.getDescription().getCta().getText(), singlePermissionModel.getDescription().getCta().getIcon(), null, 8, null);
                FullStackSingleFragment fullStackSingleFragment2 = FullStackSingleFragment.this;
                Button button2 = fullStackSingleFragment2.action;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
                } else {
                    button = button2;
                }
                fullStackSingleFragment2.setActionButtonContent(button, singlePermissionModel.getAction(), singlePermissionModel.isComplete(), new FtueFragment.ButtonStyle(Integer.valueOf(R.drawable.ic_checkmark)));
                FullStackSingleFragment.this.ctaAction = singlePermissionModel.getAction().getActionIncomplete();
                FullStackSingleFragment.this.ctaDescription = singlePermissionModel.getDescription().getCta();
            }
        };
        content.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                FullStackSingleFragment.observeLiveData$lambda$6(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$6(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: compiled from: FullStackSingleFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment;", "lob", "", "successUrl", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FullStackSingleFragment newInstance(String lob, String successUrl) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            FullStackSingleFragment fullStackSingleFragment = new FullStackSingleFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FtueActivity.EXTRA_LOB_ID, lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            fullStackSingleFragment.setArguments(bundle);
            return fullStackSingleFragment;
        }
    }
}
