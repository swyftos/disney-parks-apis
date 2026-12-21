package com.disney.wdpro.support.ftue.full_stack.single;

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
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.FullStackAnimator;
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

/* JADX INFO: compiled from: FullStackSingleFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004R\"\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010*\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00104¨\u00067"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment;", "Lcom/disney/wdpro/support/ftue/FtueFragment;", "Lcom/disney/wdpro/support/ftue/full_stack/single/SingleViewModel;", "<init>", "()V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/ViewModelProvider$Factory;)Lcom/disney/wdpro/support/ftue/full_stack/single/SingleViewModel;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "animator", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/FullStackAnimator;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction2", "ctaDescription", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "action2", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "description", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFullStackSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackSingleFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
public final class FullStackSingleFragment extends FtueFragment<SingleViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Button action;
    private Button action2;
    public FullStackAnimator animator;
    private CTA ctaAction;
    private CTA ctaAction2;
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
    public SingleViewModel getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (SingleViewModel) new ViewModelProvider(this, getViewModelProviderFactory()).get(SingleViewModel.class);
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
                ((SingleViewModel) getViewModel()).onLob(string, string2);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.ftue_fragment_full_single, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R$id.action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.action)");
        this.action = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.action2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.action2)");
        this.action2 = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.image)");
        this.image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.title)");
        this.title = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.description)");
        this.description = (TextView) viewFindViewById5;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        setAnimator(new FullStackAnimator(context));
        TextView textView = null;
        ViewAnimator.entry$default(getAnimator(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackSingleFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        Button button2 = this.action2;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action2");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackSingleFragment.onViewCreated$lambda$4(this.f$0, view2);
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
                FullStackSingleFragment.onViewCreated$lambda$6(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onViewCreated$lambda$2(FullStackSingleFragment fullStackSingleFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackSingleFragment, "this$0");
        CTA cta = fullStackSingleFragment.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        FtueFragment.callAction$default(fullStackSingleFragment, cta, false, 2, null);
        ((SingleViewModel) fullStackSingleFragment.getViewModel()).onActionClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onViewCreated$lambda$4(FullStackSingleFragment fullStackSingleFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackSingleFragment, "this$0");
        CTA cta = fullStackSingleFragment.ctaAction2;
        if (cta != null) {
            ((SingleViewModel) fullStackSingleFragment.getViewModel()).trackAction(cta.getDynamicAnalytics());
            ((SingleViewModel) fullStackSingleFragment.getViewModel()).onAction2Clicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(FullStackSingleFragment fullStackSingleFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackSingleFragment, "this$0");
        CTA cta = fullStackSingleFragment.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        if (cta.getIcon() != null) {
            CTA cta2 = fullStackSingleFragment.ctaDescription;
            if (cta2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
                cta2 = null;
            }
            FtueFragment.callAction$default(fullStackSingleFragment, cta2, false, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        ((SingleViewModel) getViewModel()).getContent().observe(getViewLifecycleOwner(), new FullStackSingleFragment$sam$androidx_lifecycle_Observer$0(new Function1<SinglePermissionModel, Unit>() { // from class: com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment.observeLiveData.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SinglePermissionModel) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SinglePermissionModel singlePermissionModel) {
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
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R$drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
                }
                TextView textView = FullStackSingleFragment.this.title;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                    textView = null;
                }
                ViewUtilKt.setTextView(textView, singlePermissionModel.getTitle());
                TextView textView2 = FullStackSingleFragment.this.description;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView2 = null;
                }
                ViewUtilKt.setTextIconView(textView2, singlePermissionModel.getDescription().getCta().getText(), singlePermissionModel.getDescription().getCta().getIcon(), null, singlePermissionModel.getDescription().getDescriptionRichText());
                FullStackSingleFragment fullStackSingleFragment2 = FullStackSingleFragment.this;
                Button button2 = fullStackSingleFragment2.action;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("action");
                    button2 = null;
                }
                fullStackSingleFragment2.setActionButtonContent(button2, singlePermissionModel.getAction(), singlePermissionModel.getIsComplete(), new FtueFragment.ButtonStyle(Integer.valueOf(R$drawable.ic_checkmark)));
                FullStackSingleFragment.this.ctaAction = singlePermissionModel.getAction().getActionIncomplete();
                ActionModel action2 = singlePermissionModel.getAction2();
                if (action2 != null) {
                    FullStackSingleFragment fullStackSingleFragment3 = FullStackSingleFragment.this;
                    Button button3 = fullStackSingleFragment3.action2;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("action2");
                        button3 = null;
                    }
                    button3.setVisibility(0);
                    Button button4 = fullStackSingleFragment3.action2;
                    if (button4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("action2");
                    } else {
                        button = button4;
                    }
                    fullStackSingleFragment3.setActionButtonContent(button, action2, singlePermissionModel.getIsComplete(), new FtueFragment.ButtonStyle(Integer.valueOf(R$drawable.ic_checkmark)));
                    fullStackSingleFragment3.ctaAction2 = action2.getActionIncomplete();
                }
                FullStackSingleFragment.this.ctaDescription = singlePermissionModel.getDescription().getCta();
            }
        }));
    }

    /* JADX INFO: compiled from: FullStackSingleFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment;", "lob", "", "successUrl", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nFullStackSingleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackSingleFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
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
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString("success", successUrl);
            }
            fullStackSingleFragment.setArguments(bundle);
            return fullStackSingleFragment;
        }
    }
}
