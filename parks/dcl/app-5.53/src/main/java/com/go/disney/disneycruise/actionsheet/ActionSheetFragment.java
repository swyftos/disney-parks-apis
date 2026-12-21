package com.go.disney.disneycruise.actionsheet;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.views.RecyclerItemClickListener;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.actionsheet.adapter.ActionSheetAdapter;
import com.go.disney.disneycruise.actionsheet.anim.ActionSheetAnimator;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.actionsheet.model.ViewModelFactory;
import com.go.disney.disneycruise.actionsheet.viewmodels.ActionSheetViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.common.base.Preconditions;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ActionSheetFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010&\u001a\u00020\u0016H\u0016J\b\u0010'\u001a\u00020\u0016H\u0002J\b\u0010(\u001a\u00020\u0016H\u0016J\u001a\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*H\u0002J\b\u0010-\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/ActionSheetFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "actionSheetViewModel", "Lcom/go/disney/disneycruise/actionsheet/viewmodels/ActionSheetViewModel;", "adapter", "Lcom/go/disney/disneycruise/actionsheet/adapter/ActionSheetAdapter;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/actionsheet/ActionItemListener;", "animator", "Lcom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator;", "actionSheetListView", "Landroidx/recyclerview/widget/RecyclerView;", "btnCloseActionSheet", "Landroid/widget/FrameLayout;", "actionSheetContainer", "closeButtonAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "observeLiveData", "onPause", "getTouchListener", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "", AnalyticsConstants.CLOSE_ACTION, "Companion", "OnChildAttachListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nActionSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionSheetFragment.kt\ncom/go/disney/disneycruise/actionsheet/ActionSheetFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1557#2:208\n1628#2,3:209\n*S KotlinDebug\n*F\n+ 1 ActionSheetFragment.kt\ncom/go/disney/disneycruise/actionsheet/ActionSheetFragment\n*L\n181#1:208\n181#1:209,3\n*E\n"})
public final class ActionSheetFragment extends DialogFragment implements TraceFieldInterface {
    public Trace _nr_trace;
    private FrameLayout actionSheetContainer;
    private RecyclerView actionSheetListView;
    private ActionSheetViewModel actionSheetViewModel;
    private ActionSheetAdapter adapter;
    private ActionSheetAnimator animator;
    private FrameLayout btnCloseActionSheet;
    private Analytics closeButtonAnalytics;
    private ActionItemListener listener;
    private ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final long DISMISS_DELAY = 1000;
    private static final long ACCESSIBILITY_FOCUS_DELAY = 1000;

    @JvmStatic
    @JvmOverloads
    public static final ActionSheetFragment newInstance(ArrayList<ActionItem> arrayList) {
        return INSTANCE.newInstance(arrayList);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    /* JADX INFO: compiled from: ActionSheetFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/ActionSheetFragment$Companion;", "", "<init>", "()V", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "Lkotlin/collections/ArrayList;", "actionItems", "Lcom/go/disney/disneycruise/common/model/Analytics;", "closeButtonAnalytics", "", "style", "Lcom/go/disney/disneycruise/actionsheet/ActionSheetFragment;", "newInstance", "(Ljava/util/ArrayList;Lcom/go/disney/disneycruise/common/model/Analytics;I)Lcom/go/disney/disneycruise/actionsheet/ActionSheetFragment;", "", "ACTION_ITEM", "Ljava/lang/String;", "CLOSE_BUTTON_ANALYTICS", "ACTION_SHEET_STYLE", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final ActionSheetFragment newInstance(ArrayList<ActionItem> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "actionItems");
            return newInstance$default(this, arrayList, null, 0, 6, null);
        }

        private Companion() {
        }

        public static /* synthetic */ ActionSheetFragment newInstance$default(Companion companion, ArrayList arrayList, Analytics analytics, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                analytics = null;
            }
            if ((i2 & 4) != 0) {
                i = R$style.DefaultActionSheetStyle;
            }
            return companion.newInstance(arrayList, analytics, i);
        }

        @JvmStatic
        @JvmOverloads
        public final ActionSheetFragment newInstance(ArrayList<ActionItem> actionItems, Analytics closeButtonAnalytics, int style) {
            Intrinsics.checkNotNullParameter(actionItems, "actionItems");
            ActionSheetFragment actionSheetFragment = new ActionSheetFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("actionItems", actionItems);
            bundle.putSerializable("closeButtonAnalytics", closeButtonAnalytics);
            bundle.putInt("actionSheetStyle", style);
            actionSheetFragment.setArguments(bundle);
            return actionSheetFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Preconditions.checkState(context instanceof ActionItemListener, "activity must implement " + ActionItemListener.class.getName(), new Object[0]);
        this.listener = (ActionItemListener) context;
    }

    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("ActionSheetFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ActionSheetFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ActionSheetFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Preconditions.checkState(getArguments() != null, "Arguments must be passed with actionItems", new Object[0]);
        Preconditions.checkState(requireArguments().containsKey("actionItems"), "Must pass action items in arguments", new Object[0]);
        Object obj = requireArguments().get("actionItems");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<com.go.disney.disneycruise.actionsheet.model.ActionItem>");
        this.closeButtonAnalytics = (Analytics) requireArguments().get("closeButtonAnalytics");
        ViewModelFactory viewModelFactory = new ViewModelFactory(new ActionSheetViewModel((ArrayList) obj));
        this.viewModelFactory = viewModelFactory;
        this.actionSheetViewModel = (ActionSheetViewModel) ViewModelProviders.of(this, viewModelFactory).get(ActionSheetViewModel.class);
        observeLiveData();
        TraceMachine.exitMethod();
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(getActivity(), R$style.ActionSheetDialog).show();
        alertDialogShow.setCanceledOnTouchOutside(true);
        Window window = alertDialogShow.getWindow();
        Intrinsics.checkNotNull(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        Intrinsics.checkNotNull(alertDialogShow);
        return alertDialogShow;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ActionSheetFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ActionSheetFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_action_sheet, (ViewGroup) null);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        RecyclerItemClickListener recyclerItemClickListener = new RecyclerItemClickListener(getContext(), new RecyclerItemClickListener.OnItemClickListener() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda3
            public final void onItemClick(View view2, int i) {
                ActionSheetFragment.onViewCreated$lambda$0(this.f$0, view2, i);
            }
        });
        this.animator = new ActionSheetAnimator(getContext());
        this.adapter = new ActionSheetAdapter(requireArguments().getInt("actionSheetStyle"));
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.actionSheetListView);
        this.actionSheetListView = recyclerViewFindViewById;
        FrameLayout frameLayout = null;
        if (recyclerViewFindViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            recyclerViewFindViewById = null;
        }
        RecyclerView.Adapter adapter = this.adapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            adapter = null;
        }
        recyclerViewFindViewById.setAdapter(adapter);
        RecyclerView recyclerView = this.actionSheetListView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.actionSheetListView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            recyclerView2 = null;
        }
        recyclerView2.setHasFixedSize(true);
        RecyclerView recyclerView3 = this.actionSheetListView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            recyclerView3 = null;
        }
        recyclerView3.addOnItemTouchListener(recyclerItemClickListener);
        FrameLayout frameLayout2 = (FrameLayout) view.findViewById(R$id.btnCloseActionSheet);
        this.btnCloseActionSheet = frameLayout2;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseActionSheet");
            frameLayout2 = null;
        }
        final Function2<View, MotionEvent, Boolean> touchListener = getTouchListener();
        frameLayout2.setOnTouchListener(new View.OnTouchListener() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return ActionSheetFragment.onViewCreated$lambda$1(touchListener, view2, motionEvent);
            }
        });
        FrameLayout frameLayout3 = (FrameLayout) view.findViewById(R$id.actionSheetContainer);
        this.actionSheetContainer = frameLayout3;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetContainer");
        } else {
            frameLayout = frameLayout3;
        }
        final Function2<View, MotionEvent, Boolean> touchListener2 = getTouchListener();
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return ActionSheetFragment.onViewCreated$lambda$2(touchListener2, view2, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ActionSheetFragment actionSheetFragment, View view, int i) {
        ActionSheetViewModel actionSheetViewModel = actionSheetFragment.actionSheetViewModel;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        actionSheetViewModel.selectActionItem(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$1(Function2 function2, View view, MotionEvent motionEvent) {
        return ((Boolean) function2.invoke(view, motionEvent)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$2(Function2 function2, View view, MotionEvent motionEvent) {
        return ((Boolean) function2.invoke(view, motionEvent)).booleanValue();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        View view = this.actionSheetListView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            view = null;
        }
        if (view.getVisibility() == 0) {
            View view3 = this.actionSheetListView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            } else {
                view2 = view3;
            }
            view2.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    ActionSheetFragment.onResume$lambda$4(this.f$0);
                }
            }, ACCESSIBILITY_FOCUS_DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$4(ActionSheetFragment actionSheetFragment) {
        if (actionSheetFragment.actionSheetListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
        }
        ViewGroup viewGroup = actionSheetFragment.actionSheetListView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            viewGroup = null;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt != null) {
            childAt.sendAccessibilityEvent(8);
        }
    }

    private final void observeLiveData() {
        ActionSheetViewModel actionSheetViewModel = this.actionSheetViewModel;
        ActionSheetViewModel actionSheetViewModel2 = null;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        actionSheetViewModel.getActionItems().observe(this, new Observer() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                ActionSheetFragment.observeLiveData$lambda$6(this.f$0, (ArrayList) obj);
            }
        });
        ActionSheetViewModel actionSheetViewModel3 = this.actionSheetViewModel;
        if (actionSheetViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel3 = null;
        }
        actionSheetViewModel3.getSelectedActionItem().observe(this, new Observer() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                ActionSheetFragment.observeLiveData$lambda$8(this.f$0, (Pair) obj);
            }
        });
        ActionSheetViewModel actionSheetViewModel4 = this.actionSheetViewModel;
        if (actionSheetViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
        } else {
            actionSheetViewModel2 = actionSheetViewModel4;
        }
        actionSheetViewModel2.getActionSheetClosed().observe(this, new Observer() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.close();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$6(ActionSheetFragment actionSheetFragment, ArrayList arrayList) {
        if (arrayList != null) {
            ActionSheetAnimator actionSheetAnimator = actionSheetFragment.animator;
            ActionSheetAdapter actionSheetAdapter = null;
            FrameLayout frameLayout = null;
            if (actionSheetAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animator");
                actionSheetAnimator = null;
            }
            actionSheetAnimator.setNumberOfItems(arrayList.size());
            if (arrayList.size() == 0) {
                ArrayList arrayList2 = new ArrayList();
                ActionSheetAnimator actionSheetAnimator2 = actionSheetFragment.animator;
                if (actionSheetAnimator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animator");
                    actionSheetAnimator2 = null;
                }
                FrameLayout frameLayout2 = actionSheetFragment.btnCloseActionSheet;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseActionSheet");
                } else {
                    frameLayout = frameLayout2;
                }
                actionSheetAnimator2.animateEntry(frameLayout, arrayList2);
                return;
            }
            RecyclerView recyclerView = actionSheetFragment.actionSheetListView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
                recyclerView = null;
            }
            FrameLayout frameLayout3 = actionSheetFragment.btnCloseActionSheet;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseActionSheet");
                frameLayout3 = null;
            }
            ActionSheetAnimator actionSheetAnimator3 = actionSheetFragment.animator;
            if (actionSheetAnimator3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animator");
                actionSheetAnimator3 = null;
            }
            recyclerView.addOnChildAttachStateChangeListener(new OnChildAttachListener(frameLayout3, actionSheetAnimator3, arrayList.size()));
            ActionSheetAdapter actionSheetAdapter2 = actionSheetFragment.adapter;
            if (actionSheetAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                actionSheetAdapter = actionSheetAdapter2;
            }
            actionSheetAdapter.setActionItems(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$8(ActionSheetFragment actionSheetFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, Constants.SELECTED_ITEM_KEY);
        ActionItemListener actionItemListener = actionSheetFragment.listener;
        ActionItemListener actionItemListener2 = null;
        if (actionItemListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            actionItemListener = null;
        }
        actionItemListener.onActionItemSelected(((Number) pair.getFirst()).intValue(), (ActionItem) pair.getSecond());
        ActionItemListener actionItemListener3 = actionSheetFragment.listener;
        if (actionItemListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        } else {
            actionItemListener2 = actionItemListener3;
        }
        actionItemListener2.trackActionSheetAnalytics(((ActionItem) pair.getSecond()).getAnalyticsText(), ((ActionItem) pair.getSecond()).getAnalyticsData());
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        ActionSheetViewModel actionSheetViewModel = this.actionSheetViewModel;
        FrameLayout frameLayout = null;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        if (actionSheetViewModel.getExecuteDelayedClose()) {
            FrameLayout frameLayout2 = this.btnCloseActionSheet;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseActionSheet");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    ActionSheetFragment.onPause$lambda$10(this.f$0);
                }
            }, DISMISS_DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPause$lambda$10(ActionSheetFragment actionSheetFragment) {
        ActionSheetViewModel actionSheetViewModel = actionSheetFragment.actionSheetViewModel;
        if (actionSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            actionSheetViewModel = null;
        }
        actionSheetViewModel.closeActionSheet();
    }

    private final Function2<View, MotionEvent, Boolean> getTouchListener() {
        return new Function2() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda8
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ActionSheetFragment.getTouchListener$lambda$11(this.f$0, (View) obj, (MotionEvent) obj2));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getTouchListener$lambda$11(ActionSheetFragment actionSheetFragment, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(motionEvent, DataLayer.EVENT_KEY);
        int action = motionEvent.getAction();
        RecyclerView recyclerView = null;
        if (action == 0) {
            ActionSheetAnimator actionSheetAnimator = actionSheetFragment.animator;
            if (actionSheetAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animator");
                actionSheetAnimator = null;
            }
            FrameLayout frameLayout = actionSheetFragment.btnCloseActionSheet;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseActionSheet");
                frameLayout = null;
            }
            RecyclerView recyclerView2 = actionSheetFragment.actionSheetListView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            } else {
                recyclerView = recyclerView2;
            }
            actionSheetAnimator.moveUp(frameLayout, recyclerView);
        } else if (action == 1) {
            ActionItemListener actionItemListener = actionSheetFragment.listener;
            if (actionItemListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                actionItemListener = null;
            }
            actionItemListener.trackActionSheetAnalytics(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_CLOSE_MAGIC_BANDS_ACTION, actionSheetFragment.closeButtonAnalytics);
            RecyclerView recyclerView3 = actionSheetFragment.actionSheetViewModel;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionSheetViewModel");
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.closeActionSheet();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close() {
        ViewGroup viewGroup = this.actionSheetListView;
        FrameLayout frameLayout = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
            viewGroup = null;
        }
        IntRange intRangeUntil = RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        IntIterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            ViewGroup viewGroup2 = this.actionSheetListView;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionSheetListView");
                viewGroup2 = null;
            }
            arrayList.add(viewGroup2.getChildAt(iNextInt));
        }
        ActionSheetAnimator actionSheetAnimator = this.animator;
        if (actionSheetAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animator");
            actionSheetAnimator = null;
        }
        FrameLayout frameLayout2 = this.btnCloseActionSheet;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseActionSheet");
        } else {
            frameLayout = frameLayout2;
        }
        actionSheetAnimator.animateExit(frameLayout, arrayList, new Function0() { // from class: com.go.disney.disneycruise.actionsheet.ActionSheetFragment$$ExternalSyntheticLambda9
            public final Object invoke() {
                return ActionSheetFragment.close$lambda$13(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit close$lambda$13(ActionSheetFragment actionSheetFragment) {
        if (actionSheetFragment.getActivity() != null) {
            actionSheetFragment.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ActionSheetFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/ActionSheetFragment$OnChildAttachListener;", "Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;", "Landroid/widget/FrameLayout;", "button", "Lcom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator;", "animator", "", "totalItems", "<init>", "(Landroid/widget/FrameLayout;Lcom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator;I)V", "Landroid/view/View;", "view", "", "onChildViewAttachedToWindow", "(Landroid/view/View;)V", "onChildViewDetachedFromWindow", "Landroid/widget/FrameLayout;", "getButton", "()Landroid/widget/FrameLayout;", "Lcom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator;", "getAnimator", "()Lcom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator;", "I", "getTotalItems", "()I", "itemsSoFar", "", OnBoardMetricsAnalyticsConstants.ITEMS, "Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private static final class OnChildAttachListener implements RecyclerView.OnChildAttachStateChangeListener {
        private final ActionSheetAnimator animator;
        private final FrameLayout button;
        private List<View> items;
        private int itemsSoFar;
        private final int totalItems;

        public void onChildViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public OnChildAttachListener(FrameLayout frameLayout, ActionSheetAnimator actionSheetAnimator, int i) {
            Intrinsics.checkNotNullParameter(frameLayout, "button");
            Intrinsics.checkNotNullParameter(actionSheetAnimator, "animator");
            this.button = frameLayout;
            this.animator = actionSheetAnimator;
            this.totalItems = i;
            this.items = new ArrayList();
        }

        public void onChildViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.itemsSoFar++;
            this.items.add(view);
            if (this.itemsSoFar == this.totalItems) {
                this.animator.animateEntry(this.button, this.items);
            }
        }
    }
}
