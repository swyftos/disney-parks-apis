package com.disney.wdpro.support.ftue.full_stack.multi;

import android.content.ComponentCallbacks2;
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
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.FullStackAnimator;
import com.disney.wdpro.support.ftue.ViewAnimator;
import com.disney.wdpro.support.ftue.ViewUtilKt;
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

/* JADX INFO: compiled from: FullStackMultiFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000256B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010#\u001a\u00020$H\u0014J\u0010\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001eH\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020(H\u0014J\u0012\u0010*\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J&\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u0010+\u001a\u0004\u0018\u00010,H\u0017J\u001a\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020.2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00067"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;", "Lcom/disney/wdpro/support/ftue/FtueFragment;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel;", "()V", AnalyticsConstants.ACTION, "Landroid/widget/Button;", "animator", "Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/FullStackAnimator;", "setAnimator", "(Lcom/disney/wdpro/support/ftue/FullStackAnimator;)V", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "ctaDescription", "description", "Landroid/widget/TextView;", "image", "Landroid/widget/ImageView;", "lastPosition", "", "multiPermission", "", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionItemModel;", "getMultiPermission", "()Ljava/util/List;", "permissions", "Landroidx/recyclerview/widget/RecyclerView;", "title", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "buildStepByStepIntent", "Landroid/content/Intent;", "getOrCreateViewModel", "factory", "injectThis", "", "observeLiveData", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "Companion", "PermissionAdapter", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final List<MultiPermissionItemModel> multiPermission = new ArrayList();
    private int lastPosition = -1;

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

    public final List<MultiPermissionItemModel> getMultiPermission() {
        return this.multiPermission;
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public MultiViewModel m91getOrCreateViewModel(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (MultiViewModel) new ViewModelProvider((ViewModelStoreOwner) this, getViewModelProviderFactory()).get(MultiViewModel.class);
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
            Bundle arguments3 = getArguments();
            boolean z = arguments3 != null ? arguments3.getBoolean(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, true) : true;
            if (string != null) {
                ((MultiViewModel) getViewModel()).onLob(string, string2, z);
            }
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.ftue_fragment_full_multi, (ViewGroup) null);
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
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.permissions);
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
            Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackMultiFragment.onViewCreated$lambda$3(this.f$0, view2);
            }
        });
        TextView textView2 = this.description;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("description");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FullStackMultiFragment.onViewCreated$lambda$4(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(FullStackMultiFragment fullStackMultiFragment, View view) {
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
    public static final void onViewCreated$lambda$4(FullStackMultiFragment fullStackMultiFragment, View view) {
        Intrinsics.checkNotNullParameter(fullStackMultiFragment, "this$0");
        CTA cta = fullStackMultiFragment.ctaDescription;
        if (cta == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaDescription");
            cta = null;
        }
        super.callAction(cta, false);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected void observeLiveData() {
        super.observeLiveData();
        LiveData<MultiPermissionModel> content = ((MultiViewModel) getViewModel()).getContent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<MultiPermissionModel, Unit> function1 = new Function1<MultiPermissionModel, Unit>() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment.observeLiveData.1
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
                    ImageUtils.loadImage$default(context, imageRef, imageView2, Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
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
                ViewUtilKt.setTextIconView$default(textView, multiPermissionModel.getDescription().getCta().getText(), multiPermissionModel.getDescription().getCta().getIcon(), null, 8, null);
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
                    Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
                    button = null;
                }
                int i = 1;
                button.setEnabled(multiPermissionModel.isComplete() || multiPermissionModel.getAreRequiredCompleted());
                FullStackMultiFragment fullStackMultiFragment2 = FullStackMultiFragment.this;
                Button button2 = fullStackMultiFragment2.action;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.ACTION);
                    button2 = null;
                }
                fullStackMultiFragment2.setActionButtonContent(button2, new ActionModel(multiPermissionModel.getAction(), multiPermissionModel.getAction()), multiPermissionModel.isComplete(), new FtueFragment.ButtonStyle(FullStackMultiFragment.this, num, i, num));
                FullStackMultiFragment.this.ctaAction = multiPermissionModel.getAction();
                FullStackMultiFragment.this.ctaDescription = multiPermissionModel.getDescription().getCta();
            }
        };
        content.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                FullStackMultiFragment.observeLiveData$lambda$5(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$5(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    @Override // com.disney.wdpro.support.ftue.FtueFragment
    protected Intent buildStepByStepIntent() {
        Intent intentBuildStepByStepIntent = super.buildStepByStepIntent();
        intentBuildStepByStepIntent.putExtra(FtueActivity.EXTRA_PERMISSION_ID, this.multiPermission.get(this.lastPosition).getId());
        return intentBuildStepByStepIntent;
    }

    /* JADX INFO: compiled from: FullStackMultiFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016J \u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter$PermissionViewHolder;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;", "(Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;)V", "getCheckboxImage", "Landroid/graphics/drawable/Drawable;", "isChecked", "", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "PermissionViewHolder", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class PermissionAdapter extends RecyclerView.Adapter<PermissionViewHolder> {
        public PermissionAdapter() {
        }

        public PermissionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ftue_item_full_multi_permission, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …ermission, parent, false)");
            return new PermissionViewHolder(this, viewInflate);
        }

        public int getItemCount() {
            return FullStackMultiFragment.this.getMultiPermission().size();
        }

        private final Drawable getCheckboxImage(boolean isChecked) {
            if (isChecked) {
                return ContextCompat.getDrawable(FullStackMultiFragment.this.requireContext(), R.drawable.ic_checkbox_selected);
            }
            return ContextCompat.getDrawable(FullStackMultiFragment.this.requireContext(), R.drawable.ic_checkbox_default);
        }

        public void onBindViewHolder(PermissionViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            MultiPermissionItemModel multiPermissionItemModel = FullStackMultiFragment.this.getMultiPermission().get(position);
            holder.setCtaAction(multiPermissionItemModel.getAction().getActionIncomplete());
            holder.getCheckbox().setBackground(getCheckboxImage(multiPermissionItemModel.isComplete()));
            ViewUtilKt.setTextIconView$default(holder.getTitle(), multiPermissionItemModel.getTitle().getCta().getText(), multiPermissionItemModel.getTitle().getCta().getIcon(), null, 8, null);
            ViewUtilKt.setTextView(holder.getDescription(), multiPermissionItemModel.getDescription());
        }

        /* JADX INFO: compiled from: FullStackMultiFragment.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter$PermissionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$PermissionAdapter;Landroid/view/View;)V", "checkbox", "Landroid/widget/ImageView;", "getCheckbox", "()Landroid/widget/ImageView;", "ctaAction", "Lcom/disney/wdpro/support/dashboard/CTA;", "getCtaAction", "()Lcom/disney/wdpro/support/dashboard/CTA;", "setCtaAction", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "description", "Landroid/widget/TextView;", "getDescription", "()Landroid/widget/TextView;", "setDescription", "(Landroid/widget/TextView;)V", "title", "getTitle", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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
                View viewFindViewById = view.findViewById(R.id.checkbox);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.checkbox)");
                this.checkbox = (ImageView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R.id.title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.title)");
                this.title = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(R.id.description);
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

            public final CTA getCtaAction() {
                return this.ctaAction;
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

            public final void setDescription(TextView textView) {
                Intrinsics.checkNotNullParameter(textView, "<set-?>");
                this.description = textView;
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
                }
            }
        }
    }

    /* JADX INFO: compiled from: FullStackMultiFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;", "lob", "", "successUrl", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ FullStackMultiFragment newInstance$default(Companion companion, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            return companion.newInstance(str, str2, z);
        }

        public final FullStackMultiFragment newInstance(String lob, String successUrl, boolean ignoreOptionals) {
            Intrinsics.checkNotNullParameter(lob, "lob");
            FullStackMultiFragment fullStackMultiFragment = new FullStackMultiFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FtueActivity.EXTRA_LOB_ID, lob);
            if (successUrl != null) {
                bundle.putString(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            bundle.putBoolean(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, ignoreOptionals);
            fullStackMultiFragment.setArguments(bundle);
            return fullStackMultiFragment;
        }
    }
}
