package com.go.disney.disneycruise.chat.presentation.fragments;

import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceUiTestTags;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.di.modules.DeskSelectionModule;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.DeskSelectionAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryRM;
import com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModel;
import com.go.disney.disneycruise.chat.presentation.views.VirtualGuestQueueLoader;
import com.go.disney.disneycruise.chat.utils.VirtualGuestChatAnimationUtilsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskSelectionFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001B\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001EB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0005H\u0014¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0014¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0014¢\u0006\u0004\b(\u0010\u0004R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0016\u0010@\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/DeskSelectionFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$OnItemListener;", "<init>", "()V", "", "initHeaderView", "initComponents", "", "show", "toggleContentAnimationState", "(Z)V", "toggleLoaderAnimationState", "toggleErrorState", "showLoadingViewAnimationEnded", "dismissLoadingViewAnimationEnded", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onPause", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "deskSelectionCategoryRM", "onCardClicked", "(Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;)V", "onCardCtaClicked", "onDataRefreshStarted", "onDataRefresh", "onDataRefreshFailure", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/DeskSelectionAdapter;", "deskSelectionAdapter", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/DeskSelectionAdapter;", "getDeskSelectionAdapter", "()Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/DeskSelectionAdapter;", "setDeskSelectionAdapter", "(Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/DeskSelectionAdapter;)V", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel;", "viewModel", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader;", "loader", "Lcom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader;", "deskSelectionContentContainer", "Landroid/view/View;", AssuranceUiTestTags.ErrorScreen.ERROR_VIEW, "Landroid/widget/TextView;", "headerChatTitle", "Landroid/widget/TextView;", "closeNavigationChatButton", "isStack", "Z", "com/go/disney/disneycruise/chat/presentation/fragments/DeskSelectionFragment$minuteChangeReceiver$1", "minuteChangeReceiver", "Lcom/go/disney/disneycruise/chat/presentation/fragments/DeskSelectionFragment$minuteChangeReceiver$1;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskSelectionFragment extends DclFragment implements DeskSelectionCategoryDelegate.OnItemListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TextView closeNavigationChatButton;

    @Inject
    public DeskSelectionAdapter deskSelectionAdapter;
    private View deskSelectionContentContainer;
    private View errorView;
    private TextView headerChatTitle;
    private boolean isStack;
    private VirtualGuestQueueLoader loader;
    private final DeskSelectionFragment$minuteChangeReceiver$1 minuteChangeReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$minuteChangeReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            DeskSelectionViewModel deskSelectionViewModel = this.this$0.viewModel;
            if (deskSelectionViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                deskSelectionViewModel = null;
            }
            deskSelectionViewModel.minuteChange();
        }
    };
    private RecyclerView recyclerView;
    private DeskSelectionViewModel viewModel;

    @JvmStatic
    public static final DeskSelectionFragment newInstance(boolean z) {
        return INSTANCE.newInstance(z);
    }

    public final DeskSelectionAdapter getDeskSelectionAdapter() {
        DeskSelectionAdapter deskSelectionAdapter = this.deskSelectionAdapter;
        if (deskSelectionAdapter != null) {
            return deskSelectionAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deskSelectionAdapter");
        return null;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        ((ChatComponentProvider) application).getChatComponent().plus(new DeskSelectionModule(this)).inject(this);
        initComponents();
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.trackDeskSelectionState();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_desk_selection, container, false);
        this.recyclerView = viewInflate != null ? (RecyclerView) viewInflate.findViewById(R$id.desk_selection_recycler_view) : null;
        this.loader = viewInflate != null ? (VirtualGuestQueueLoader) viewInflate.findViewById(R$id.loader) : null;
        this.deskSelectionContentContainer = viewInflate != null ? viewInflate.findViewById(R$id.desk_selection_content_container) : null;
        this.errorView = viewInflate != null ? viewInflate.findViewById(R$id.deskSelectionErrorContainer) : null;
        this.headerChatTitle = viewInflate != null ? (TextView) viewInflate.findViewById(R$id.headerChatTitle) : null;
        this.closeNavigationChatButton = viewInflate != null ? (TextView) viewInflate.findViewById(R$id.closeNavigationChatButton) : null;
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initHeaderView();
        View view2 = this.errorView;
        if (view2 != null && (textView = (TextView) view2.findViewById(R$id.errorMessage)) != null) {
            textView.setText(getString(R$string.desk_selection_error_message));
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(getDeskSelectionAdapter());
        }
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.viewCreated();
    }

    private final void initHeaderView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Object obj = arguments.get("DESK_SELECTION_STACK");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            this.isStack = zBooleanValue;
            if (zBooleanValue) {
                TextView textView = this.closeNavigationChatButton;
                if (textView != null) {
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DeskSelectionFragment.initHeaderView$lambda$2$lambda$1(this.f$0, view);
                        }
                    });
                }
            } else {
                TextView textView2 = this.closeNavigationChatButton;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        }
        TextView textView3 = this.headerChatTitle;
        if (textView3 != null) {
            textView3.setText(getString(R$string.desk_selection_header_title));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initHeaderView$lambda$2$lambda$1(DeskSelectionFragment deskSelectionFragment, View view) {
        deskSelectionFragment.requireActivity().finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        DeskSelectionViewModel deskSelectionViewModel2 = null;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.getTitle().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeskSelectionFragment.onActivityCreated$lambda$3(this.f$0, (String) obj);
            }
        });
        DeskSelectionViewModel deskSelectionViewModel3 = this.viewModel;
        if (deskSelectionViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel3 = null;
        }
        deskSelectionViewModel3.getCategories().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeskSelectionFragment.onActivityCreated$lambda$4(this.f$0, (List) obj);
            }
        });
        DeskSelectionViewModel deskSelectionViewModel4 = this.viewModel;
        if (deskSelectionViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel4 = null;
        }
        deskSelectionViewModel4.getNavigateToScreen().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeskSelectionFragment.onActivityCreated$lambda$5(this.f$0, (NavigationEntry) obj);
            }
        });
        DeskSelectionViewModel deskSelectionViewModel5 = this.viewModel;
        if (deskSelectionViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel5 = null;
        }
        deskSelectionViewModel5.getNavigateChatScreen().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeskSelectionFragment.onActivityCreated$lambda$6(this.f$0, (DeskSelectionViewModel.DeskChat) obj);
            }
        });
        DeskSelectionViewModel deskSelectionViewModel6 = this.viewModel;
        if (deskSelectionViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel6 = null;
        }
        deskSelectionViewModel6.getShowLoader().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeskSelectionFragment.onActivityCreated$lambda$7(this.f$0, (Boolean) obj);
            }
        });
        DeskSelectionViewModel deskSelectionViewModel7 = this.viewModel;
        if (deskSelectionViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel7 = null;
        }
        deskSelectionViewModel7.getShowContent().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeskSelectionFragment.onActivityCreated$lambda$8(this.f$0, (Boolean) obj);
            }
        });
        DeskSelectionViewModel deskSelectionViewModel8 = this.viewModel;
        if (deskSelectionViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            deskSelectionViewModel2 = deskSelectionViewModel8;
        }
        deskSelectionViewModel2.getShowError().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeskSelectionFragment.onActivityCreated$lambda$9(this.f$0, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$3(DeskSelectionFragment deskSelectionFragment, String str) {
        TextView textView = deskSelectionFragment.headerChatTitle;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$4(DeskSelectionFragment deskSelectionFragment, List list) {
        deskSelectionFragment.getDeskSelectionAdapter().setItems(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$5(DeskSelectionFragment deskSelectionFragment, NavigationEntry navigationEntry) {
        KeyEventDispatcher.Component activity = deskSelectionFragment.getActivity();
        NavigationExecutor navigationExecutor = activity instanceof NavigationExecutor ? (NavigationExecutor) activity : null;
        if (navigationExecutor != null) {
            navigationExecutor.navigate(null, navigationEntry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$6(DeskSelectionFragment deskSelectionFragment, DeskSelectionViewModel.DeskChat deskChat) {
        DclStackActivityType dclStackActivityType = deskSelectionFragment.stackListener;
        ChatFragment chatFragmentNewInstance = ChatFragment.newInstance(deskChat.getChatId(), deskChat.getDeskSelectionCategoryRM().getTitle());
        Intrinsics.checkNotNullExpressionValue(chatFragmentNewInstance, "newInstance(...)");
        dclStackActivityType.stepToTheRight(chatFragmentNewInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$7(DeskSelectionFragment deskSelectionFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        deskSelectionFragment.toggleLoaderAnimationState(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$8(DeskSelectionFragment deskSelectionFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        deskSelectionFragment.toggleContentAnimationState(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$9(DeskSelectionFragment deskSelectionFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        deskSelectionFragment.toggleErrorState(bool.booleanValue());
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= 33) {
            Context context = getContext();
            if (context != null) {
                context.registerReceiver(this.minuteChangeReceiver, new IntentFilter("android.intent.action.TIME_TICK"), 4);
            }
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                context2.registerReceiver(this.minuteChangeReceiver, new IntentFilter("android.intent.action.TIME_TICK"));
            }
        }
        if (this.isStack) {
            return;
        }
        focusOnViewForAccessibility(this.headerChatTitle, 550L);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Context context = getContext();
        if (context != null) {
            context.unregisterReceiver(this.minuteChangeReceiver);
        }
    }

    private final void initComponents() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        this.viewModel = (DeskSelectionViewModel) ViewModelProviders.of(this, ((ChatComponentProvider) application).getChatComponent().provideDeskSelectionViewModelFactory()).get(DeskSelectionViewModel.class);
    }

    /* JADX INFO: compiled from: DeskSelectionFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/DeskSelectionFragment$Companion;", "", "<init>", "()V", "DESK_SELECTION_STACK", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "newInstance", "Lcom/go/disney/disneycruise/chat/presentation/fragments/DeskSelectionFragment;", "isStack", "", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.aligator.FragmentNavigationEntry] */
        @JvmStatic
        public final FragmentNavigationEntry getNavigationEntry() {
            return new FragmentNavigationEntry.Builder(newInstance(true)).build2();
        }

        @JvmStatic
        public final DeskSelectionFragment newInstance(boolean isStack) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("DESK_SELECTION_STACK", isStack);
            DeskSelectionFragment deskSelectionFragment = new DeskSelectionFragment();
            deskSelectionFragment.setArguments(bundle);
            return deskSelectionFragment;
        }
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate.OnItemListener
    public void onCardClicked(DeskSelectionCategoryRM deskSelectionCategoryRM) {
        Intrinsics.checkNotNullParameter(deskSelectionCategoryRM, "deskSelectionCategoryRM");
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.onSectionSelected(deskSelectionCategoryRM);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate.OnItemListener
    public void onCardCtaClicked(DeskSelectionCategoryRM deskSelectionCategoryRM) {
        Intrinsics.checkNotNullParameter(deskSelectionCategoryRM, "deskSelectionCategoryRM");
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.onGuestServiceChatButtonClicked(deskSelectionCategoryRM);
    }

    private final void toggleContentAnimationState(boolean show) {
        if (show) {
            VirtualGuestChatAnimationUtilsKt.setFadeInTranslateYAnimation$default(this.deskSelectionContentContainer, 0L, 0.0f, 6, null);
        } else {
            VirtualGuestChatAnimationUtilsKt.setFadeOutTranslateYAnimation$default(this.deskSelectionContentContainer, 0L, 0.0f, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$toggleLoaderAnimationState$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskSelectionFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, DeskSelectionFragment.class, "showLoadingViewAnimationEnded", "showLoadingViewAnimationEnded()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DeskSelectionFragment) this.receiver).showLoadingViewAnimationEnded();
        }
    }

    private final void toggleLoaderAnimationState(boolean show) {
        if (show) {
            VirtualGuestQueueLoader virtualGuestQueueLoader = this.loader;
            if (virtualGuestQueueLoader != null) {
                VirtualGuestQueueLoader.setAnimationStatus$default(virtualGuestQueueLoader, null, 0L, new AnonymousClass1(this), 3, null);
                return;
            }
            return;
        }
        VirtualGuestQueueLoader virtualGuestQueueLoader2 = this.loader;
        if (virtualGuestQueueLoader2 != null) {
            VirtualGuestQueueLoader.removeAnimationStatus$default(virtualGuestQueueLoader2, 0L, new AnonymousClass2(this), 1, null);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment$toggleLoaderAnimationState$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeskSelectionFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, DeskSelectionFragment.class, "dismissLoadingViewAnimationEnded", "dismissLoadingViewAnimationEnded()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DeskSelectionFragment) this.receiver).dismissLoadingViewAnimationEnded();
        }
    }

    private final void toggleErrorState(boolean show) {
        if (show) {
            VirtualGuestChatAnimationUtilsKt.setFadeInTranslateYAnimation$default(this.errorView, 0L, 0.0f, 6, null);
        } else {
            VirtualGuestChatAnimationUtilsKt.setFadeOutTranslateYAnimation$default(this.errorView, 0L, 0.0f, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoadingViewAnimationEnded() {
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.loaderAnimationFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissLoadingViewAnimationEnded() {
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.dismissLoadingAnimationEnded();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefreshStarted() {
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.refreshDataStarted();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefresh() {
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.refreshDataEnded();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefreshFailure() {
        DeskSelectionViewModel deskSelectionViewModel = this.viewModel;
        if (deskSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            deskSelectionViewModel = null;
        }
        deskSelectionViewModel.refreshDataEnded();
    }
}
