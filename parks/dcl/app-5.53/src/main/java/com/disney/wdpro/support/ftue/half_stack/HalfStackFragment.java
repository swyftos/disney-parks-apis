package com.disney.wdpro.support.ftue.half_stack;

import android.annotation.SuppressLint;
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
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.HalfStackAnimator;
import com.disney.wdpro.support.ftue.ViewAnimator;
import com.disney.wdpro.support.ftue.ViewUtilKt;
import com.disney.wdpro.support.util.ImageUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HalfStackFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004R\"\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010,R\u0016\u00104\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010,R\u0016\u00105\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/ftue/half_stack/HalfStackFragment;", "Lcom/disney/wdpro/support/ftue/FtueFragment;", "Lcom/disney/wdpro/support/ftue/half_stack/HalfStackViewModel;", "<init>", "()V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/ViewModelProvider$Factory;)Lcom/disney/wdpro/support/ftue/half_stack/HalfStackViewModel;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/support/ftue/HalfStackAnimator;", "animator", "Lcom/disney/wdpro/support/ftue/HalfStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/HalfStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/HalfStackAnimator;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "Landroid/widget/TextView;", "close", "Landroid/widget/TextView;", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "title", "description", "background", "Landroid/view/View;", "card", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HalfStackFragment.kt\ncom/disney/wdpro/support/ftue/half_stack/HalfStackFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class HalfStackFragment extends FtueFragment<HalfStackViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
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

    public final ViewModelProvider.Factory getViewModelProviderFactory() {
        ViewModelProvider.Factory factory = this.viewModelProviderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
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

    @Override // com.disney.wdpro.commons.viewmodels.ViewModelFragment
    public HalfStackViewModel getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (HalfStackViewModel) new ViewModelProvider(this, getViewModelProviderFactory()).get(HalfStackViewModel.class);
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
            if (string != null) {
                ((HalfStackViewModel) getViewModel()).onLob(string, string2);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.ftue_fragment_half_stack, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R$id.close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.close)");
        this.close = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.action)");
        this.action = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.image)");
        this.image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.title)");
        this.title = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.description)");
        this.description = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "view.findViewById(R.id.background)");
        this.background = viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.card);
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
                HalfStackFragment.onViewCreated$lambda$2(this.f$0, view3);
            }
        });
        ViewAnimator.entry$default(getAnimator(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                HalfStackFragment.onViewCreated$lambda$3(this.f$0, view3);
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
                HalfStackFragment.onViewCreated$lambda$5(this.f$0, view3);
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
                return HalfStackFragment.onViewCreated$lambda$6(this.f$0, view4, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(HalfStackFragment halfStackFragment, View view) {
        Intrinsics.checkNotNullParameter(halfStackFragment, "this$0");
        halfStackFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(HalfStackFragment halfStackFragment, View view) {
        Intrinsics.checkNotNullParameter(halfStackFragment, "this$0");
        CTA cta = halfStackFragment.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        FtueFragment.callAction$default(halfStackFragment, cta, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(HalfStackFragment halfStackFragment, View view) {
        Intrinsics.checkNotNullParameter(halfStackFragment, "this$0");
        CTA cta = halfStackFragment.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta2 = halfStackFragment.ctaDescription;
            if (cta2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
                cta2 = null;
            }
            FtueFragment.callAction$default(halfStackFragment, cta2, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$6(HalfStackFragment halfStackFragment, View view, MotionEvent motionEvent) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        ((HalfStackViewModel) getViewModel()).getContent().observe(getViewLifecycleOwner(), new HalfStackFragment$sam$androidx_lifecycle_Observer$0(new Function1<HalfStackModel, Unit>() { // from class: com.disney.wdpro.support.ftue.half_stack.HalfStackFragment.observeLiveData.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((HalfStackModel) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(HalfStackModel halfStackModel) {
                TextView textView;
                String imageRef = halfStackModel.getImageDefinition().getImageRef();
                TextView textView2 = null;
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
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R$drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
                }
                TextView textView3 = HalfStackFragment.this.title;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                    textView3 = null;
                }
                ViewUtilKt.setTextView(textView3, halfStackModel.getTitle());
                int color = ContextCompat.getColor(HalfStackFragment.this.requireContext(), R$color.disney_actionable_blue);
                TextView textView4 = HalfStackFragment.this.description;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView = null;
                } else {
                    textView = textView4;
                }
                ViewUtilKt.setTextIconView$default(textView, halfStackModel.getDescription().getCta().getText(), halfStackModel.getDescription().getCta().getIcon(), Integer.valueOf(color), null, 16, null);
                Button button = HalfStackFragment.this.action;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("action");
                    button = null;
                }
                button.setEnabled(halfStackModel.getIsComplete());
                HalfStackFragment halfStackFragment2 = HalfStackFragment.this;
                Button button2 = halfStackFragment2.action;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("action");
                    button2 = null;
                }
                halfStackFragment2.setActionButtonContent(button2, halfStackModel.getAction(), halfStackModel.getIsComplete(), new FtueFragment.ButtonStyle(Integer.valueOf(R$drawable.ic_checkmark_inverted)));
                HalfStackFragment.this.ctaAction = halfStackModel.getAction().getActionIncomplete();
                HalfStackFragment.this.ctaDescription = halfStackModel.getDescription().getCta();
                TextView textView5 = HalfStackFragment.this.close;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("close");
                } else {
                    textView2 = textView5;
                }
                textView2.setText(halfStackModel.getClose());
            }
        }));
    }

    /* JADX INFO: compiled from: HalfStackFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/ftue/half_stack/HalfStackFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/half_stack/HalfStackFragment;", "lob", "", "successUrl", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HalfStackFragment.kt\ncom/disney/wdpro/support/ftue/half_stack/HalfStackFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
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
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString("success", successUrl);
            }
            halfStackFragment.setArguments(bundle);
            return halfStackFragment;
        }
    }
}
