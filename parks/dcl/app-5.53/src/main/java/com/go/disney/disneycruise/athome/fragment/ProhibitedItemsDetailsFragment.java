package com.go.disney.disneycruise.athome.fragment;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.views.CloseHeaderView;
import com.go.disney.disneycruise.common.adapter.CenteredTitleTextDA;
import com.go.disney.disneycruise.common.adapter.RichTextViewDA;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template46;
import com.go.disney.disneycruise.common.view.RoundedButton;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenAdapter;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.RichTextStyles;
import com.google.gson.JsonParseException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProhibitedItemsDetailsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0016H\u0002J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\u0016H\u0016J\b\u0010*\u001a\u00020\u0016H\u0016J\u0012\u0010+\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/ProhibitedItemsDetailsFragment;", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "<init>", "()V", "contentAdapter", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "toolbar", "Lcom/go/disney/disneycruise/athome/views/CloseHeaderView;", "sectionsContent", "Landroidx/recyclerview/widget/RecyclerView;", "acknowledgeButton", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "acknowledgeButtonModel", "Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "confirmationNumber", "", "template46", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template46;", "scrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setUpContentAdapter", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setupToolbar", "setupSectionsContent", "enableAcknowledgeButton", "setupAcknowledgeButton", "trackAnalytics", "analytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "trackState", "onDestroyView", "onHyperlinkClicked", "url", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nProhibitedItemsDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProhibitedItemsDetailsFragment.kt\ncom/go/disney/disneycruise/athome/fragment/ProhibitedItemsDetailsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1#2:235\n*E\n"})
public final class ProhibitedItemsDetailsFragment extends AtHomeBaseFragment implements OnHyperlinkClickListener {
    public static final String ARG_CONFIRMATION_NUMBER = "confirmation_number";
    public static final String ARG_TEMPLATE_JSON = "template_json";
    private static final boolean PROHIBITED_ITEMS_ACKNOWLEDGED = true;
    private static final boolean PROHIBITED_ITEMS_DISMISS = false;
    public static final String TAG = "ProhibitedItemsDetailsFragment";
    private RoundedButton acknowledgeButton;
    private RoundedButtonModel acknowledgeButtonModel;
    private String confirmationNumber;
    private GenericServiceDrivenAdapter contentAdapter;
    private RecyclerView.OnScrollListener scrollListener = new RecyclerView.OnScrollListener() { // from class: com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment$scrollListener$1
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            RoundedButtonModel roundedButtonModel = this.this$0.acknowledgeButtonModel;
            if (roundedButtonModel == null || roundedButtonModel.getIsEnabled() || recyclerView.canScrollVertically(1)) {
                return;
            }
            this.this$0.enableAcknowledgeButton();
        }
    };
    private RecyclerView sectionsContent;
    private Template46 template46;
    private CloseHeaderView toolbar;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str, String str2) {
        return INSTANCE.getNavigationEntry(str, str2);
    }

    @JvmStatic
    public static final ProhibitedItemsDetailsFragment newInstance(String str, String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) throws JsonParseException {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
        setUpContentAdapter();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.confirmationNumber = arguments.getString(ARG_CONFIRMATION_NUMBER);
            String string = arguments.getString(ARG_TEMPLATE_JSON);
            if (string != null) {
                Template templateFromJson = GenericSectionsMapper.getTemplateFromJson(string);
                this.template46 = templateFromJson instanceof Template46 ? (Template46) templateFromJson : null;
            }
        }
    }

    private final void setUpContentAdapter() {
        this.contentAdapter = new GenericServiceDrivenAdapter();
        GenericServiceDrivenAdapter genericServiceDrivenAdapter = null;
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        RichTextStyles richTextStyles = new RichTextStyles(Integer.valueOf(R$style.Polaris_TextAvenir_B_2_N), null, null, null, Integer.valueOf(R$style.Polaris_TextAvenir_B_2_N), Integer.valueOf(R$style.Polaris_TextAvenir_B_2_P), 14, null);
        sparseArrayCompat.put(190, new CenteredTitleTextDA());
        sparseArrayCompat.put(158, new RichTextViewDA(this, richTextStyles));
        GenericServiceDrivenAdapter genericServiceDrivenAdapter2 = this.contentAdapter;
        if (genericServiceDrivenAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        } else {
            genericServiceDrivenAdapter = genericServiceDrivenAdapter2;
        }
        genericServiceDrivenAdapter.registerDelegates(sparseArrayCompat);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_prohibited_items_details, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Template203 button;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        DclFoundationAtHomeActivity activity = getActivity();
        RoundedButtonModel model = null;
        DclFoundationAtHomeActivity dclFoundationAtHomeActivity = activity instanceof DclFoundationAtHomeActivity ? activity : null;
        if (dclFoundationAtHomeActivity != null) {
            dclFoundationAtHomeActivity.showHideTabBarWithoutAnimation(false);
        }
        this.toolbar = (CloseHeaderView) view.findViewById(R.id.toolbar);
        this.sectionsContent = view.findViewById(R.id.sectionsContent);
        this.acknowledgeButton = (RoundedButton) view.findViewById(R.id.acknowledgeButton);
        Template46 template46 = this.template46;
        if (template46 != null && (button = template46.getButton()) != null) {
            model = GenericSectionsMapperUtilsKt.toModel(button);
        }
        this.acknowledgeButtonModel = model;
        setupToolbar();
        setupSectionsContent();
        setupAcknowledgeButton();
    }

    private final void setupToolbar() {
        String title;
        CloseHeaderView closeHeaderView = this.toolbar;
        if (closeHeaderView != null) {
            closeHeaderView.setVisibility(0);
            Template46 template46 = this.template46;
            if (template46 == null || (title = template46.getTitle()) == null) {
                title = "";
            }
            closeHeaderView.setHeaderTitle(title);
            View viewFindViewById = closeHeaderView.findViewById(R.id.header_left_icon);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProhibitedItemsDetailsFragment.setupToolbar$lambda$4$lambda$3(this.f$0, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$4$lambda$3(ProhibitedItemsDetailsFragment prohibitedItemsDetailsFragment, View view) {
        Template415 dismissAnalytics;
        Template46 template46 = prohibitedItemsDetailsFragment.template46;
        if (template46 != null && (dismissAnalytics = template46.getDismissAnalytics()) != null) {
            prohibitedItemsDetailsFragment.trackAnalytics(dismissAnalytics);
        }
        DclFoundationAtHomeActivity activity = prohibitedItemsDetailsFragment.getActivity();
        DclFoundationAtHomeActivity dclFoundationAtHomeActivity = activity instanceof DclFoundationAtHomeActivity ? activity : null;
        if (dclFoundationAtHomeActivity != null) {
            dclFoundationAtHomeActivity.onProhibitedItemsClosed(false);
        }
    }

    private final void setupSectionsContent() {
        List<Template> sections;
        RecyclerView recyclerView = this.sectionsContent;
        GenericServiceDrivenAdapter genericServiceDrivenAdapter = null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            RecyclerView.Adapter adapter = this.contentAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
            recyclerView.addOnScrollListener(this.scrollListener);
        }
        Template46 template46 = this.template46;
        if (template46 != null && (sections = template46.getSections()) != null) {
            List<? extends RecyclerViewType> listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(sections, null, 2, null);
            GenericServiceDrivenAdapter genericServiceDrivenAdapter2 = this.contentAdapter;
            if (genericServiceDrivenAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            } else {
                genericServiceDrivenAdapter = genericServiceDrivenAdapter2;
            }
            genericServiceDrivenAdapter.setData(listMapTemplatesListIntoRmsList$default);
        }
        RecyclerView recyclerView2 = this.sectionsContent;
        if (recyclerView2 != null) {
            recyclerView2.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    ProhibitedItemsDetailsFragment.setupSectionsContent$lambda$8(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setupSectionsContent$lambda$8(ProhibitedItemsDetailsFragment prohibitedItemsDetailsFragment) throws NoWhenBranchMatchedException {
        RecyclerView recyclerView = prohibitedItemsDetailsFragment.sectionsContent;
        if (recyclerView == null || recyclerView.canScrollVertically(1) || recyclerView.canScrollVertically(-1)) {
            return;
        }
        prohibitedItemsDetailsFragment.enableAcknowledgeButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void enableAcknowledgeButton() throws NoWhenBranchMatchedException {
        RoundedButtonModel roundedButtonModel = this.acknowledgeButtonModel;
        if (roundedButtonModel == null || !roundedButtonModel.getIsEnabled()) {
            RecyclerView recyclerView = this.sectionsContent;
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(this.scrollListener);
            }
            RoundedButtonModel roundedButtonModel2 = this.acknowledgeButtonModel;
            if (roundedButtonModel2 != null) {
                roundedButtonModel2.setEnabled(true);
                AppCompatButton appCompatButton = this.acknowledgeButton;
                if (appCompatButton != null) {
                    appCompatButton.setEnabled(true);
                }
                RoundedButton roundedButton = this.acknowledgeButton;
                if (roundedButton != null) {
                    roundedButton.render(roundedButtonModel2);
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, com.go.disney.disneycruise.common.view.RoundedButton] */
    private final void setupAcknowledgeButton() throws NoWhenBranchMatchedException {
        final RoundedButtonModel roundedButtonModel = this.acknowledgeButtonModel;
        if (roundedButtonModel != null) {
            roundedButtonModel.setEnabled(false);
            ?? r1 = this.acknowledgeButton;
            if (r1 != 0) {
                r1.render(roundedButtonModel);
                r1.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProhibitedItemsDetailsFragment.setupAcknowledgeButton$lambda$13$lambda$12$lambda$11(roundedButtonModel, this, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAcknowledgeButton$lambda$13$lambda$12$lambda$11(RoundedButtonModel roundedButtonModel, ProhibitedItemsDetailsFragment prohibitedItemsDetailsFragment, View view) {
        Template203 button;
        Template414 action;
        Template415 analytics;
        if (roundedButtonModel.getIsEnabled()) {
            Template46 template46 = prohibitedItemsDetailsFragment.template46;
            if (template46 != null && (button = template46.getButton()) != null && (action = button.getAction()) != null && (analytics = action.getAnalytics()) != null) {
                prohibitedItemsDetailsFragment.trackAnalytics(analytics);
            }
            AtHomeGuestData atHomeGuestData = prohibitedItemsDetailsFragment.atHomeGuestData;
            if (atHomeGuestData != null) {
                atHomeGuestData.acknowledgeProhibitedItems(prohibitedItemsDetailsFragment.confirmationNumber);
            }
            DclFoundationAtHomeActivity activity = prohibitedItemsDetailsFragment.getActivity();
            DclFoundationAtHomeActivity dclFoundationAtHomeActivity = activity instanceof DclFoundationAtHomeActivity ? activity : null;
            if (dclFoundationAtHomeActivity != null) {
                dclFoundationAtHomeActivity.onProhibitedItemsClosed(true);
            }
        }
    }

    private final void trackAnalytics(Template415 analytics) {
        AtHomeAnalytics atHomeAnalytics;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderCreateSingleReservationAnalytics;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderCreateSingleReservationAnalytics2;
        String type = analytics.getType();
        if (Intrinsics.areEqual(type, "trackState")) {
            AtHomeAnalytics atHomeAnalytics2 = this.atHomeAnalytics;
            if (atHomeAnalytics2 == null || (analyticsBuilderCreateSingleReservationAnalytics2 = atHomeAnalytics2.createSingleReservationAnalytics()) == null) {
                return;
            }
            Map<String, String> data = analytics.getData();
            if (data != null) {
                analyticsBuilderCreateSingleReservationAnalytics2.addContextData(data);
            }
            String value = analytics.getValue();
            if (value != null) {
                analyticsBuilderCreateSingleReservationAnalytics2.trackState(value);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "trackAction") || (atHomeAnalytics = this.atHomeAnalytics) == null || (analyticsBuilderCreateSingleReservationAnalytics = atHomeAnalytics.createSingleReservationAnalytics()) == null) {
            return;
        }
        Map<String, String> data2 = analytics.getData();
        if (data2 != null) {
            analyticsBuilderCreateSingleReservationAnalytics.addContextData(data2);
        }
        String value2 = analytics.getValue();
        if (value2 != null) {
            analyticsBuilderCreateSingleReservationAnalytics.trackAction(value2);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        Template415 stateAnalytics;
        Template46 template46 = this.template46;
        if (template46 == null || (stateAnalytics = template46.getStateAnalytics()) == null) {
            return;
        }
        trackAnalytics(stateAnalytics);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroyView() {
        DclFoundationAtHomeActivity activity = getActivity();
        DclFoundationAtHomeActivity dclFoundationAtHomeActivity = activity instanceof DclFoundationAtHomeActivity ? activity : null;
        if (dclFoundationAtHomeActivity != null) {
            dclFoundationAtHomeActivity.showHideTabBarWithoutAnimation(true);
        }
        super.onDestroyView();
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        if (url != null) {
            Utils.openInBrowserDialog(url, requireContext());
        }
    }

    /* JADX INFO: compiled from: ProhibitedItemsDetailsFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J \u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/ProhibitedItemsDetailsFragment$Companion;", "", "<init>", "()V", "ARG_TEMPLATE_JSON", "", "ARG_CONFIRMATION_NUMBER", "TAG", "PROHIBITED_ITEMS_ACKNOWLEDGED", "", "PROHIBITED_ITEMS_DISMISS", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/ProhibitedItemsDetailsFragment;", "confirmationNumber", "templateJson", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "content", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ProhibitedItemsDetailsFragment newInstance(String confirmationNumber, String templateJson) {
            ProhibitedItemsDetailsFragment prohibitedItemsDetailsFragment = new ProhibitedItemsDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ProhibitedItemsDetailsFragment.ARG_CONFIRMATION_NUMBER, confirmationNumber);
            bundle.putString(ProhibitedItemsDetailsFragment.ARG_TEMPLATE_JSON, templateJson);
            prohibitedItemsDetailsFragment.setArguments(bundle);
            return prohibitedItemsDetailsFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String confirmationNumber, String content) {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance(confirmationNumber, content)).withContainerId(R$id.fragment_container).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
