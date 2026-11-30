package com.disney.wdpro.support.ftue.half_stack;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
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
import com.disney.wdpro.support.ftue.HalfStackAnimator;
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

/* JADX INFO: compiled from: HalfStackFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0014J\u0012\u0010#\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J&\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010$\u001a\u0004\u0018\u00010%H\u0017J\u001a\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010%H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Lcom/disney/wdpro/support/ftue/half_stack/HalfStackFragment;", "Lcom/disney/wdpro/support/ftue/FtueFragment;", "Lcom/disney/wdpro/support/ftue/half_stack/HalfStackViewModel;", "()V", AnalyticsConstants.ACTION, "Landroid/widget/Button;", "animator", "Lcom/disney/wdpro/support/ftue/HalfStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/HalfStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/HalfStackAnimator;)V", "background", "Landroid/view/View;", "card", "close", "Landroid/widget/TextView;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "description", "image", "Landroid/widget/ImageView;", "title", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "getOrCreateViewModel", "factory", "injectThis", "", "observeLiveData", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HalfStackFragment extends FtueFragment<HalfStackViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Button action;
    public HalfStackAnimator animator;
    private View background;
    private View card;
    private TextView close;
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
    public HalfStackAnimator getAnimator() {
        HalfStackAnimator halfStackAnimator = this.animator;
        if (halfStackAnimator != null) {
            return halfStackAnimator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    public void setAnimator(HalfStackAnimator halfStackAnimator) {
        Intrinsics.checkNotNullParameter(halfStackAnimator, "<set-?>");
        this.animator = halfStackAnimator;
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public HalfStackViewModel m100getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (HalfStackViewModel) new ViewModelProvider((ViewModelStoreOwner) this, getViewModelProviderFactory()).get(HalfStackViewModel.class);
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
                ((HalfStackViewModel) getViewModel()).onLob(string, string2);
            }
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.ftue_fragment_half_stack, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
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
        View viewFindViewById6 = view.findViewById(R.id.background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "view.findViewById(R.id.background)");
        this.background = viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "view.findViewById(R.id.card)");
        this.card = viewFindViewById7;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        setAnimator(new HalfStackAnimator(context));
        TextView textView = this.close;
        View view2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                HalfStackFragment.onViewCreated$lambda$3(this.f$0, view3);
            }
        });
        ViewAnimator.entry$default(getAnimator(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                HalfStackFragment.onViewCreated$lambda$4(this.f$0, view3);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                HalfStackFragment.onViewCreated$lambda$6(this.f$0, view3);
            }
        });
        View view3 = this.background;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("background");
        } else {
            view2 = view3;
        }
        view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                return HalfStackFragment.onViewCreated$lambda$7(this.f$0, view4, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(HalfStackFragment halfStackFragment, View view) {
        Intrinsics.checkNotNullParameter(halfStackFragment, "this$0");
        halfStackFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(HalfStackFragment halfStackFragment, View view) {
        Intrinsics.checkNotNullParameter(halfStackFragment, "this$0");
        HalfStackFragment halfStackFragment2 = halfStackFragment;
        CTA cta = halfStackFragment.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        FtueFragment.callAction$default(halfStackFragment2, cta, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(HalfStackFragment halfStackFragment, View view) {
        Intrinsics.checkNotNullParameter(halfStackFragment, "this$0");
        CTA cta = halfStackFragment.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            HalfStackFragment halfStackFragment2 = halfStackFragment;
            CTA cta2 = halfStackFragment.ctaDescription;
            if (cta2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
                cta2 = null;
            }
            FtueFragment.callAction$default(halfStackFragment2, cta2, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$7(HalfStackFragment halfStackFragment, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(halfStackFragment, "this$0");
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Rect rect = new Rect();
        View view2 = halfStackFragment.card;
        ImageView imageView = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            view2 = null;
        }
        view2.getGlobalVisibleRect(rect);
        if (!rect.contains(x, y)) {
            ImageView imageView2 = halfStackFragment.image;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
            } else {
                imageView = imageView2;
            }
            imageView.getGlobalVisibleRect(rect);
            if (!rect.contains(x, y)) {
                halfStackFragment.dismiss();
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        LiveData<HalfStackModel> content = ((HalfStackViewModel) getViewModel()).getContent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<HalfStackModel, Unit> function1 = new Function1<HalfStackModel, Unit>() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment.observeLiveData.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((HalfStackModel) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(HalfStackModel halfStackModel) {
                String imageRef = halfStackModel.getImageDefinition().getImageRef();
                TextView textView = null;
                if (imageRef != null) {
                    HalfStackFragment halfStackFragment = HalfStackFragment.this;
                    ImageView imageView = halfStackFragment.image;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView = null;
                    }
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "image.context");
                    ImageView imageView2 = halfStackFragment.image;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView2 = null;
                    }
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
                }
                TextView textView2 = HalfStackFragment.this.title;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                    textView2 = null;
                }
                ViewUtilKt.setTextView(textView2, halfStackModel.getTitle());
                int color = ContextCompat.getColor(HalfStackFragment.this.requireContext(), R.color.disney_actionable_blue);
                TextView textView3 = HalfStackFragment.this.description;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView3 = null;
                }
                ViewUtilKt.setTextIconView(textView3, halfStackModel.getDescription().getCta().getText(), halfStackModel.getDescription().getCta().getIcon(), Integer.valueOf(color));
                Button button = HalfStackFragment.this.action;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
                    button = null;
                }
                button.setEnabled(halfStackModel.isComplete());
                HalfStackFragment halfStackFragment2 = HalfStackFragment.this;
                Button button2 = halfStackFragment2.action;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
                    button2 = null;
                }
                halfStackFragment2.setActionButtonContent(button2, halfStackModel.getAction(), halfStackModel.isComplete(), new FtueFragment.ButtonStyle(Integer.valueOf(R.drawable.ic_checkmark_inverted)));
                HalfStackFragment.this.ctaAction = halfStackModel.getAction().getActionIncomplete();
                HalfStackFragment.this.ctaDescription = halfStackModel.getDescription().getCta();
                TextView textView4 = HalfStackFragment.this.close;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("close");
                } else {
                    textView = textView4;
                }
                textView.setText(halfStackModel.getClose());
            }
        };
        content.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                HalfStackFragment.observeLiveData$lambda$8(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$8(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: compiled from: HalfStackFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/ftue/half_stack/HalfStackFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/half_stack/HalfStackFragment;", "lob", "", "successUrl", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HalfStackFragment newInstance(String lob, String successUrl) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            HalfStackFragment halfStackFragment = new HalfStackFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FtueActivity.EXTRA_LOB_ID, lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            halfStackFragment.setArguments(bundle);
            return halfStackFragment;
        }
    }
}
