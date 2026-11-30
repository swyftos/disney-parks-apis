package com.disney.cruise.disneycruise.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSuggestion;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.adapters.ShipSelectionAdapter;
import com.disney.cruise.disneycruise.model.ShipSelectionItem;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.utils.BottomOffsetDecoration;
import com.disney.cruise.disneycruise.viewmodels.ShipSelectionViewModel;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.analytics.AtHomeShipSelectionAnalytics;
import com.go.disney.disneycruise.athome.utils.ShipCode;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShipSelectionFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 K2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0014¢\u0006\u0004\b\"\u0010!R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b@\u0010\u0003\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010I¨\u0006L"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ShipSelectionFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "Lcom/disney/cruise/disneycruise/model/ShipSelectionItem;", "shipItem", "", "connectToWiFi", "(Lcom/disney/cruise/disneycruise/model/ShipSelectionItem;)V", "", "buildStaticShipList", "()Ljava/util/List;", "", "onboardTransitionShipName", "initOnboardTransitionConnection", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "enableShipNetworkMessageFeature", "()Z", "enableRefreshManagerFeature", "Lcom/disney/cruise/disneycruise/adapters/ShipSelectionAdapter;", "adapter", "Lcom/disney/cruise/disneycruise/adapters/ShipSelectionAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "staticShipList", "Ljava/util/List;", "Lcom/disney/cruise/disneycruise/viewmodels/ShipSelectionViewModel;", "viewModel", "Lcom/disney/cruise/disneycruise/viewmodels/ShipSelectionViewModel;", "getViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/ShipSelectionViewModel;", "setViewModel", "(Lcom/disney/cruise/disneycruise/viewmodels/ShipSelectionViewModel;)V", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "athomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "getAthomeConfigPreference", "()Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "setAthomeConfigPreference", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;)V", "Landroid/content/SharedPreferences;", "sharedPrefs", "Landroid/content/SharedPreferences;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", "setSharedPrefs", "(Landroid/content/SharedPreferences;)V", "getSharedPrefs$annotations", "Lcom/go/disney/disneycruise/athome/analytics/AtHomeShipSelectionAnalytics;", "analytics", "Lcom/go/disney/disneycruise/athome/analytics/AtHomeShipSelectionAnalytics;", "getAnalytics", "()Lcom/go/disney/disneycruise/athome/analytics/AtHomeShipSelectionAnalytics;", "setAnalytics", "(Lcom/go/disney/disneycruise/athome/analytics/AtHomeShipSelectionAnalytics;)V", "isChangingShipNetwork", "Z", "hasSelectedNewNetwork", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShipSelectionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShipSelectionFragment.kt\ncom/disney/cruise/disneycruise/fragments/ShipSelectionFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1#2:208\n295#3,2:209\n*S KotlinDebug\n*F\n+ 1 ShipSelectionFragment.kt\ncom/disney/cruise/disneycruise/fragments/ShipSelectionFragment\n*L\n171#1:209,2\n*E\n"})
public final class ShipSelectionFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex REGEX_WHITESPACE_SPLIT = new Regex("\\s+");
    private ShipSelectionAdapter adapter;

    @Inject
    public AtHomeShipSelectionAnalytics analytics;

    @Inject
    public AtHomeConfigPreference athomeConfigPreference;
    private boolean hasSelectedNewNetwork;
    private boolean isChangingShipNetwork;
    private RecyclerView recyclerView;

    @Inject
    public SharedPreferences sharedPrefs;
    private List<ShipSelectionItem> staticShipList;

    @Inject
    public ShipSelectionViewModel viewModel;

    @Named("CarryOverPrefs")
    public static /* synthetic */ void getSharedPrefs$annotations() {
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableRefreshManagerFeature() {
        return false;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableShipNetworkMessageFeature() {
        return false;
    }

    public final ShipSelectionViewModel getViewModel() {
        ShipSelectionViewModel shipSelectionViewModel = this.viewModel;
        if (shipSelectionViewModel != null) {
            return shipSelectionViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final AtHomeConfigPreference getAthomeConfigPreference() {
        AtHomeConfigPreference atHomeConfigPreference = this.athomeConfigPreference;
        if (atHomeConfigPreference != null) {
            return atHomeConfigPreference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("athomeConfigPreference");
        return null;
    }

    public final SharedPreferences getSharedPrefs() {
        SharedPreferences sharedPreferences = this.sharedPrefs;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPrefs");
        return null;
    }

    public final AtHomeShipSelectionAnalytics getAnalytics() {
        AtHomeShipSelectionAnalytics atHomeShipSelectionAnalytics = this.analytics;
        if (atHomeShipSelectionAnalytics != null) {
            return atHomeShipSelectionAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        String string2;
        List<String> listSplit;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        String str = null;
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        ((DclOnBoardAuthenticationComponentProvider) application).getDclOnBoardAuthenticationComponent().inject(this);
        Bundle arguments = getArguments();
        this.isChangingShipNetwork = arguments != null && arguments.getBoolean("linkYourStateroomOnChangeNetwork", false);
        this.staticShipList = buildStaticShipList();
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("shipName")) != null && (string2 = StringsKt.trim((CharSequence) string).toString()) != null && (listSplit = REGEX_WHITESPACE_SPLIT.split(string2, 0)) != null) {
            str = listSplit.get(1);
        }
        if (str != null) {
            initOnboardTransitionConnection(str);
        }
        getAnalytics().trackShipSelectionScreen();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_ship_selection_screen, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.ship_selection_recycler_view);
        this.recyclerView = recyclerView;
        ShipSelectionAdapter shipSelectionAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.height52);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.addItemDecoration(new BottomOffsetDecoration(dimensionPixelSize));
        List<ShipSelectionItem> list = this.staticShipList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticShipList");
            list = null;
        }
        this.adapter = new ShipSelectionAdapter(list, new Function1() { // from class: com.disney.cruise.disneycruise.fragments.ShipSelectionFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShipSelectionFragment.onViewCreated$lambda$1(this.f$0, (ShipSelectionItem) obj);
            }
        });
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        ShipSelectionAdapter shipSelectionAdapter2 = this.adapter;
        if (shipSelectionAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            shipSelectionAdapter = shipSelectionAdapter2;
        }
        recyclerView3.setAdapter(shipSelectionAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(ShipSelectionFragment shipSelectionFragment, ShipSelectionItem shipName) {
        Intrinsics.checkNotNullParameter(shipName, "shipName");
        shipSelectionFragment.connectToWiFi(shipName);
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.shipNetworkViewModel.isFetchingVoyage() && this.isChangingShipNetwork && this.hasSelectedNewNetwork) {
            this.hasSelectedNewNetwork = false;
            this.shipNetworkViewModel.fetchVoyageStatus();
        }
    }

    private final void connectToWiFi(ShipSelectionItem shipItem) {
        Context applicationContext;
        List<String> shipSSIDList = shipItem.getShipSSIDList();
        WifiManager wifiManager = null;
        WifiNetworkSuggestion wifiNetworkSuggestionBuild = shipSSIDList != null ? new WifiNetworkSuggestion.Builder().setSsid((String) CollectionsKt.first((List) shipSSIDList)).setIsAppInteractionRequired(false).build() : null;
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            wifiManager = (WifiManager) applicationContext.getSystemService(WifiManager.class);
        }
        if (wifiManager != null) {
            wifiManager.addNetworkSuggestions(CollectionsKt.listOf(wifiNetworkSuggestionBuild));
        }
        getSharedPrefs().edit().putString("selectedShipName", shipItem.getShipName()).apply();
        this.hasSelectedNewNetwork = true;
        getAnalytics().trackShipSelected(shipItem.getShipName());
        startActivity(new Intent("android.settings.panel.action.WIFI"));
    }

    private final List<ShipSelectionItem> buildStaticShipList() {
        ShipSelectionItem shipSelectionItem = new ShipSelectionItem("", null, null, 6, null);
        String string = getString(R$string.ship_selection_name_adventure);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ShipSelectionItem shipSelectionItem2 = new ShipSelectionItem(string, Integer.valueOf(R.drawable.ship_item_image_adventure), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_ADVENTURE)));
        String string2 = getString(R$string.ship_selection_name_destiny);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ShipSelectionItem shipSelectionItem3 = new ShipSelectionItem(string2, Integer.valueOf(R.drawable.ship_item_image_destiny), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_DESTINY)));
        String string3 = getString(R$string.ship_selection_name_dream);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        ShipSelectionItem shipSelectionItem4 = new ShipSelectionItem(string3, Integer.valueOf(R.drawable.ship_item_image_dream), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_DREAM)));
        String string4 = getString(R$string.ship_selection_name_fantasy);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        ShipSelectionItem shipSelectionItem5 = new ShipSelectionItem(string4, Integer.valueOf(R.drawable.ship_item_image_fantasy), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_FANTASY)));
        String string5 = getString(R$string.ship_selection_name_magic);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        ShipSelectionItem shipSelectionItem6 = new ShipSelectionItem(string5, Integer.valueOf(R.drawable.ship_item_image_magic), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_MAGIC)));
        String string6 = getString(R$string.ship_selection_name_treasure);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        ShipSelectionItem shipSelectionItem7 = new ShipSelectionItem(string6, Integer.valueOf(R.drawable.ship_item_image_treasure), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_TREASURE)));
        String string7 = getString(R$string.ship_selection_name_wish);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        ShipSelectionItem shipSelectionItem8 = new ShipSelectionItem(string7, Integer.valueOf(R.drawable.ship_item_image_wish), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_WISH)));
        String string8 = getString(R$string.ship_selection_name_wonder);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        return CollectionsKt.listOf((Object[]) new ShipSelectionItem[]{shipSelectionItem, shipSelectionItem2, shipSelectionItem3, shipSelectionItem4, shipSelectionItem5, shipSelectionItem6, shipSelectionItem7, shipSelectionItem8, new ShipSelectionItem(string8, Integer.valueOf(R.drawable.ship_item_image_wonder), getViewModel().parseSSIDList(getAthomeConfigPreference().getShipSpecificSSIDList(ShipCode.DISNEY_WONDER)))});
    }

    private final void initOnboardTransitionConnection(String onboardTransitionShipName) {
        List<ShipSelectionItem> list = this.staticShipList;
        Object obj = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticShipList");
            list = null;
        }
        for (Object obj2 : list) {
            if (StringsKt.contains((CharSequence) ((ShipSelectionItem) obj2).getShipName(), (CharSequence) onboardTransitionShipName, true)) {
                obj = obj2;
                break;
            }
        }
        ShipSelectionItem shipSelectionItem = (ShipSelectionItem) obj;
        if (shipSelectionItem == null) {
            return;
        }
        connectToWiFi(shipSelectionItem);
    }

    /* JADX INFO: compiled from: ShipSelectionFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ShipSelectionFragment$Companion;", "", "<init>", "()V", "ELEMENT_SHIP_NAME", "", "REGEX_WHITESPACE_SPLIT", "Lkotlin/text/Regex;", "ARG_SHIP_NAME_FROM_ONBOARD_TRANSITION", "", "ARG_LINK_YOUR_STATEROOM_ON_CHANGE_NETWORK", "PREFS_SELECTED_SHIP_NAME", "FLAG_IS_CHANGING_SHIP_NETWORK", "", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/ShipSelectionFragment;", "isChangingShipNetwork", "shipName", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShipSelectionFragment newInstance(boolean isChangingShipNetwork) {
            ShipSelectionFragment shipSelectionFragment = new ShipSelectionFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("linkYourStateroomOnChangeNetwork", isChangingShipNetwork);
            shipSelectionFragment.setArguments(bundle);
            return shipSelectionFragment;
        }

        public final ShipSelectionFragment newInstance(String shipName, boolean isChangingShipNetwork) {
            ShipSelectionFragment shipSelectionFragment = new ShipSelectionFragment();
            Bundle bundle = new Bundle();
            bundle.putString("shipName", shipName);
            bundle.putBoolean("linkYourStateroomOnChangeNetwork", isChangingShipNetwork);
            shipSelectionFragment.setArguments(bundle);
            return shipSelectionFragment;
        }
    }
}
