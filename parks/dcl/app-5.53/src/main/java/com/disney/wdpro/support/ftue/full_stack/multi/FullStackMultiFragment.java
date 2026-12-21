package com.disney.wdpro.support.ftue.full_stack.multi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.FullStackAnimator;
import com.disney.wdpro.support.ftue.ViewAnimator;
import com.disney.wdpro.support.ftue.ViewUtilKt;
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

/* JADX INFO: compiled from: FullStackMultiFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002CDB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;", "Lcom/disney/wdpro/support/ftue/FtueFragment;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel;", "<init>", "()V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/ViewModelProvider$Factory;)Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeLiveData", "Landroid/content/Intent;", "buildStepByStepIntent", "()Landroid/content/Intent;", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "animator", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/FullStackAnimator;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "Landroid/widget/Button;", "action", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "description", "Landroidx/recyclerview/widget/RecyclerView;", "permissions", "Landroidx/recyclerview/widget/RecyclerView;", "", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionItemModel;", "multiPermission", "Ljava/util/List;", "getMultiPermission", "()Ljava/util/List;", "", "lastPosition", "I", "Companion", "PermissionAdapter", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFullStackMultiFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackMultiFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
public final class FullStackMultiFragment extends FtueFragment<MultiViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Button action;
    public FullStackAnimator animator;
    private CTA ctaAction;
    private CTA ctaDescription;
    private TextView description;
    private ImageView image;
    private RecyclerView permissions;
    private TextView title;

    @Inject
    public ViewModelProvider.Factory viewModelProviderFactory;
    private final List<MultiPermissionItemModel> multiPermission = new ArrayList();
    private int lastPosition = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ MultiViewModel access$getViewModel(FullStackMultiFragment fullStackMultiFragment) {
        return (MultiViewModel) fullStackMultiFragment.getViewModel();
    }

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

    public final List<MultiPermissionItemModel> getMultiPermission() {
        return this.multiPermission;
    }

    @Override // com.disney.wdpro.commons.viewmodels.ViewModelFragment
    public MultiViewModel getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (MultiViewModel) new ViewModelProvider(this, getViewModelProviderFactory()).get(MultiViewModel.class);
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
            boolean z = arguments3 != null ? arguments3.getBoolean("ignoreOptionals", true) : true;
            if (string != null) {
                ((MultiViewModel) getViewModel()).onLob(string, string2, z);
            }
        }
    }

    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.ftue_fragment_full_multi, (ViewGroup) null);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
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
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.permissions);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "view.findViewById(R.id.permissions)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.permissions = recyclerView;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissions");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.permissions;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissions");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(new PermissionAdapter());
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        setAnimator(new FullStackAnimator(context));
        ViewAnimator.entry$default(getAnimator(), view, null, 2, null);
        Button button = this.action;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("action");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackMultiFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackMultiFragment.onViewCreated$lambda$3(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onViewCreated$lambda$2(FullStackMultiFragment fullStackMultiFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackMultiFragment, "this$0");
        CTA cta = fullStackMultiFragment.ctaAction;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaAction");
            cta = null;
        }
        super.callAction(cta, false);
        ((MultiViewModel) fullStackMultiFragment.getViewModel()).onActionClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(FullStackMultiFragment fullStackMultiFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackMultiFragment, "this$0");
        CTA cta = fullStackMultiFragment.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        super.callAction(cta, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        ((MultiViewModel) getViewModel()).getContent().observe(getViewLifecycleOwner(), new FullStackMultiFragment$sam$androidx_lifecycle_Observer$0(new Function1<MultiPermissionModel, Unit>() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment.observeLiveData.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MultiPermissionModel) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(MultiPermissionModel multiPermissionModel) {
                TextView textView;
                View view = FullStackMultiFragment.this.getView();
                if (view != null) {
                    view.setBackground(FullStackMultiFragment.this.createGradientDrawable(multiPermissionModel.getGradient()));
                }
                String imageRef = multiPermissionModel.getImageDefinition().getImageRef();
                Integer num = null;
                if (imageRef != null) {
                    FullStackMultiFragment fullStackMultiFragment = FullStackMultiFragment.this;
                    ImageView imageView = fullStackMultiFragment.image;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView = null;
                    }
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "image.context");
                    ImageView imageView2 = fullStackMultiFragment.image;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        imageView2 = null;
                    }
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R$drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
                }
                TextView textView2 = FullStackMultiFragment.this.title;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                    textView2 = null;
                }
                ViewUtilKt.setTextView(textView2, multiPermissionModel.getTitle());
                TextView textView3 = FullStackMultiFragment.this.description;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView = null;
                } else {
                    textView = textView3;
                }
                ViewUtilKt.setTextIconView$default(textView, multiPermissionModel.getDescription().getCta().getText(), multiPermissionModel.getDescription().getCta().getIcon(), null, null, 24, null);
                FullStackMultiFragment.this.getMultiPermission().clear();
                FullStackMultiFragment.this.getMultiPermission().addAll(multiPermissionModel.getMultiPermission());
                RecyclerView recyclerView = FullStackMultiFragment.this.permissions;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissions");
                    recyclerView = null;
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                Button button = FullStackMultiFragment.this.action;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("action");
                    button = null;
                }
                int i = 1;
                button.setEnabled(multiPermissionModel.getIsComplete() || multiPermissionModel.getAreRequiredCompleted());
                FullStackMultiFragment fullStackMultiFragment2 = FullStackMultiFragment.this;
                Button button2 = fullStackMultiFragment2.action;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("action");
                    button2 = null;
                }
                fullStackMultiFragment2.setActionButtonContent(button2, new ActionModel(multiPermissionModel.getAction(), multiPermissionModel.getAction()), multiPermissionModel.getIsComplete(), new FtueFragment.ButtonStyle(FullStackMultiFragment.this, num, i, num));
                FullStackMultiFragment.this.ctaAction = multiPermissionModel.getAction();
                FullStackMultiFragment.this.ctaDescription = multiPermissionModel.getDescription().getCta();
            }
        }));
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected Intent buildStepByStepIntent() {
        Intent intentBuildStepByStepIntent = super.buildStepByStepIntent();
        intentBuildStepByStepIntent.putExtra("ftue_permission_id", this.multiPermission.get(this.lastPosition).getId());
        return intentBuildStepByStepIntent;
    }

    /* JADX INFO: compiled from: FullStackMultiFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016J \u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter$PermissionViewHolder;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;", "(Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;)V", "getCheckboxImage", "Landroid/graphics/drawable/Drawable;", "isChecked", "", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "PermissionViewHolder", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class PermissionAdapter extends RecyclerView.Adapter<PermissionViewHolder> {
        public PermissionAdapter() {
        }

        public PermissionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.ftue_item_full_multi_permission, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …ermission, parent, false)");
            return new PermissionViewHolder(this, viewInflate);
        }

        public int getItemCount() {
            return FullStackMultiFragment.this.getMultiPermission().size();
        }

        private final Drawable getCheckboxImage(boolean isChecked) {
            if (isChecked) {
                return ContextCompat.getDrawable(FullStackMultiFragment.this.requireContext(), R$drawable.ic_checkbox_selected);
            }
            return ContextCompat.getDrawable(FullStackMultiFragment.this.requireContext(), R$drawable.ic_checkbox_default);
        }

        public void onBindViewHolder(PermissionViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            MultiPermissionItemModel multiPermissionItemModel = FullStackMultiFragment.this.getMultiPermission().get(position);
            holder.setCtaAction(multiPermissionItemModel.getAction().getActionIncomplete());
            holder.getCheckbox().setBackground(getCheckboxImage(multiPermissionItemModel.getIsComplete()));
            ViewUtilKt.setTextIconView$default(holder.getTitle(), multiPermissionItemModel.getTitle().getCta().getText(), multiPermissionItemModel.getTitle().getCta().getIcon(), null, null, 24, null);
            ViewUtilKt.setTextView(holder.getDescription(), multiPermissionItemModel.getDescription());
        }

        /* JADX INFO: compiled from: FullStackMultiFragment.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter$PermissionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "getCtaAction", "()Lcom/disney/wdpro/support/dashboard/CTA;", "setCtaAction", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "Landroid/widget/ImageView;", "checkbox", "Landroid/widget/ImageView;", "getCheckbox", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "description", "getDescription", "setDescription", "(Landroid/widget/TextView;)V", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public final class PermissionViewHolder extends RecyclerView.ViewHolder {
            private final ImageView checkbox;
            private CTA ctaAction;
            private TextView description;
            final /* synthetic */ PermissionAdapter this$0;
            private final TextView title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PermissionViewHolder(PermissionAdapter permissionAdapter, final View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.this$0 = permissionAdapter;
                View viewFindViewById = view.findViewById(R$id.checkbox);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.checkbox)");
                this.checkbox = (ImageView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R$id.title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.title)");
                this.title = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(R$id.description);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.description)");
                this.description = (TextView) viewFindViewById3;
                final FullStackMultiFragment fullStackMultiFragment = FullStackMultiFragment.this;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment$PermissionAdapter$PermissionViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FullStackMultiFragment.PermissionAdapter.PermissionViewHolder._init_$lambda$1(this.f$0, fullStackMultiFragment, view, view2);
                    }
                });
            }

            public final void setCtaAction(CTA cta) {
                this.ctaAction = cta;
            }

            public final ImageView getCheckbox() {
                return this.checkbox;
            }

            public final TextView getTitle() {
                return this.title;
            }

            public final TextView getDescription() {
                return this.description;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void _init_$lambda$1(PermissionViewHolder permissionViewHolder, FullStackMultiFragment fullStackMultiFragment, View view, View view2) {
                Intrinsics.checkNotNullParameter(permissionViewHolder, "this$0");
                Intrinsics.checkNotNullParameter(fullStackMultiFragment, "this$1");
                Intrinsics.checkNotNullParameter(view, "$itemView");
                CTA cta = permissionViewHolder.ctaAction;
                if (cta != null) {
                    RecyclerView recyclerView = fullStackMultiFragment.permissions;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("permissions");
                        recyclerView = null;
                    }
                    fullStackMultiFragment.lastPosition = recyclerView.getChildAdapterPosition(view);
                    FtueFragment.callAction$default(fullStackMultiFragment, cta, false, 2, null);
                    if ((cta.getAction() instanceof Action.DeepLink) && fullStackMultiFragment.isLocationCheckBox(((Action.DeepLink) cta.getAction()).getUrl())) {
                        FullStackMultiFragment.access$getViewModel(fullStackMultiFragment).setLocationRequested();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FullStackMultiFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;", "lob", "", "successUrl", "ignoreOptionals", "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nFullStackMultiFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullStackMultiFragment.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FullStackMultiFragment newInstance(String lob, String successUrl, boolean ignoreOptionals) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            FullStackMultiFragment fullStackMultiFragment = new FullStackMultiFragment();
            Bundle bundle = new Bundle();
            bundle.putString("feature", lob);
            if (successUrl != null) {
                bundle.putString("success", successUrl);
            }
            bundle.putBoolean("ignoreOptionals", ignoreOptionals);
            fullStackMultiFragment.setArguments(bundle);
            return fullStackMultiFragment;
        }
    }
}
