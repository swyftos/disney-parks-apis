package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSession;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnFooterViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnHeaderViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.SelectedAddOnBottomSheetDetailModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.SelectedAddOnBottomSheetRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.AddOnConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.model.AddOnProductExtKt;
import com.disney.wdpro.dine.mvvm.common.model.ConfirmSessionExtKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.ActiveMutableLiveData;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.AddOnMedia;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import com.disney.wdpro.service.utils.Currency;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 n2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001nB1\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\"\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b(\u0010\u0018J\u001f\u0010-\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b/\u0010.J\u0017\u00102\u001a\u0002002\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u000200¢\u0006\u0004\b5\u00106J'\u0010<\u001a\u00020\u00162\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\n\b\u0002\u00109\u001a\u0004\u0018\u00010+H\u0000¢\u0006\u0004\b:\u0010;J\r\u0010=\u001a\u00020\u0016¢\u0006\u0004\b=\u0010'J/\u0010?\u001a\u00020\u00162\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\n\b\u0002\u00109\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010>\u001a\u00020 ¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00162\u0006\u0010*\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0016¢\u0006\u0004\bD\u0010'J\r\u0010E\u001a\u00020\u0016¢\u0006\u0004\bE\u0010'J\r\u0010F\u001a\u00020\u0016¢\u0006\u0004\bF\u0010'J\u0015\u0010G\u001a\u00020\u00162\u0006\u0010>\u001a\u00020 ¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\u00162\u0006\u0010I\u001a\u00020 ¢\u0006\u0004\bJ\u0010HJ\r\u0010K\u001a\u00020\u0016¢\u0006\u0004\bK\u0010'J\r\u0010L\u001a\u00020\u0016¢\u0006\u0004\bL\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010MR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010NR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010OR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010PR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\\\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010Y\"\u0004\b^\u0010[R\"\u0010_\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u0010W\u001a\u0004\b`\u0010Y\"\u0004\ba\u0010[R\u0018\u0010b\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010dR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001a0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010i\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006o"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Listener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "confirmSessionProvider", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "addOnSummaryResourceWrapper", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapper;", "addOnResourceWrapper", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigator;Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;", "buildAddOnModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "item", "", "restoreClickedAddOn", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "getAddOnStateLiveData$dine_ui_release", "()Landroidx/lifecycle/m0;", "getAddOnStateLiveData", "Landroid/os/Bundle;", "bundle", "", "isFromSeatingArea", "startFlow", "(Landroid/os/Bundle;Z)V", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "toConfirmOrPartyMix", "()V", "onAddOnClicked", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionModel;", "model", "", "newQuantity", "onStepperMinusClicked", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionModel;I)V", "onStepperPlusClicked", "", "groupId", "getConfirmAddOnsButtonText", "(Ljava/lang/String;)Ljava/lang/String;", "buttonText", "onUpdateButtonClicked", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/service/utils/Currency;", "previousPrice", "previousQuantity", "checkToShowCollapsedBottomSheet$dine_ui_release", "(Lcom/disney/wdpro/service/utils/Currency;Ljava/lang/Integer;)V", "checkToShowCollapsedBottomSheet", "onEditAddOnsClicked", "isCartOpen", "onDismissAddOnSelection", "(Lcom/disney/wdpro/service/utils/Currency;Ljava/lang/Integer;Z)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;", "onProductHeaderEditButtonClicked", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Model;)V", "trackActionSkip", "trackStateAddOnDetailsExpanded", "trackActionCloseCart", "trackActionContinue", "(Z)V", "isCancelled", "trackActionLeave", "trackAddOnStateLanding", "trackActionCancelAddOnSelection", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "confirmSession", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;", "addOnSelectionDelta", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;", "getAddOnSelectionDelta$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;", "setAddOnSelectionDelta$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;)V", "addOnSelectionDeltaUpdateRemove", "getAddOnSelectionDeltaUpdateRemove$dine_ui_release", "setAddOnSelectionDeltaUpdateRemove$dine_ui_release", "addOnSelectionDeltaUpdateAdd", "getAddOnSelectionDeltaUpdateAdd$dine_ui_release", "setAddOnSelectionDeltaUpdateAdd$dine_ui_release", "currentlySelectedAddOnItemModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "Z", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/ActiveMutableLiveData;", "addOnStateLiveData", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/ActiveMutableLiveData;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnHeaderViewBinder$Model;", "headerRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnHeaderViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnFooterViewBinder$Model;", "footerRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnFooterViewBinder$Model;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,293:1\n1#2:294\n1596#3:295\n1629#3,4:296\n37#4,2:300\n221#5:302\n221#5,2:303\n222#5:305\n221#5:306\n221#5,2:307\n222#5:309\n221#5,2:310\n*S KotlinDebug\n*F\n+ 1 AddOnViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnViewModel\n*L\n92#1:295\n92#1:296,4\n120#1:300,2\n176#1:302\n177#1:303,2\n176#1:305\n245#1:306\n246#1:307,2\n245#1:309\n276#1:310,2\n*E\n"})
public final class AddOnViewModel extends r1 implements AddOnItemDA.ActionsListener, AddOnSelectionViewBinder.AddOnSelectionOptionListener, AddOnSummaryProductHeaderDA.Listener {

    @NotNull
    public static final String ADD_ON_ITEM_CURRENTLY_DISPLAYED_KEY = "AddOnItemCurrentlyDisplayedKey";

    @NotNull
    public static final String ADD_ON_SELECTION_DELTA_KEY = "AddOnSelectionDeltaKey";

    @NotNull
    private final AddOnResourceWrapper addOnResourceWrapper;

    @NotNull
    private AddOnSelectionDelta addOnSelectionDelta;

    @NotNull
    private AddOnSelectionDelta addOnSelectionDeltaUpdateAdd;

    @NotNull
    private AddOnSelectionDelta addOnSelectionDeltaUpdateRemove;

    @NotNull
    private final ActiveMutableLiveData<AddOnState> addOnStateLiveData;

    @NotNull
    private final AddOnSummaryResourceWrapper addOnSummaryResourceWrapper;
    private ConfirmSession confirmSession;

    @NotNull
    private final ConfirmSessionProvider confirmSessionProvider;

    @Nullable
    private AddOnItemDA.Model currentlySelectedAddOnItemModel;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final AddOnFooterViewBinder.Model footerRecyclerModel;

    @NotNull
    private final AddOnHeaderViewBinder.Model headerRecyclerModel;
    private boolean isFromSeatingArea;

    @NotNull
    private final AddOnNavigator navigator;

    @Inject
    public AddOnViewModel(@NotNull AddOnNavigator addOnNavigator, @NotNull ConfirmSessionProvider confirmSessionProvider, @NotNull AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull AddOnResourceWrapper addOnResourceWrapper) {
        Intrinsics.checkNotNullParameter(addOnNavigator, "navigator");
        Intrinsics.checkNotNullParameter(confirmSessionProvider, "confirmSessionProvider");
        Intrinsics.checkNotNullParameter(addOnSummaryResourceWrapper, "addOnSummaryResourceWrapper");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(addOnResourceWrapper, "addOnResourceWrapper");
        this.navigator = addOnNavigator;
        this.confirmSessionProvider = confirmSessionProvider;
        this.addOnSummaryResourceWrapper = addOnSummaryResourceWrapper;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.addOnResourceWrapper = addOnResourceWrapper;
        this.addOnSelectionDelta = new AddOnSelectionDelta(null, 1, null);
        this.addOnSelectionDeltaUpdateRemove = new AddOnSelectionDelta(null, 1, null);
        this.addOnSelectionDeltaUpdateAdd = new AddOnSelectionDelta(null, 1, null);
        this.addOnStateLiveData = new ActiveMutableLiveData<>();
        this.headerRecyclerModel = new AddOnHeaderViewBinder.Model(addOnResourceWrapper.getHeaderText());
        this.footerRecyclerModel = new AddOnFooterViewBinder.Model(addOnResourceWrapper.getFooterDisclaimer());
    }

    private final AddOnRecyclerModelWrapper buildAddOnModelWrapper() {
        List listEmptyList;
        String url;
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        DiningOrder diningOrder = confirmSession.getDineConfirmModel().getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        DiningOrderItem item = diningOrder.getItem();
        List diningAddOnGroups = item != null ? item.getDiningAddOnGroups() : null;
        if (diningAddOnGroups == null || !(!diningAddOnGroups.isEmpty())) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            int size = diningAddOnGroups.size();
            List list = diningAddOnGroups;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AddOnGroup addOnGroup = (AddOnGroup) obj;
                String id = addOnGroup.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String name = addOnGroup.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Intrinsics.checkNotNull(addOnGroup);
                String descriptionTextOrEmpty = AvailableAddOnGroupKt.getDescriptionTextOrEmpty(addOnGroup);
                Currency currency = new Currency(addOnGroup.getLowestUnitPrice());
                Currency currency2 = new Currency(addOnGroup.getHighestUnitPrice());
                AddOnMedia addOnMedia = (AddOnMedia) addOnGroup.getMedia().get(AddOnConstants.GROUP_PHOTO_KEY);
                if (addOnMedia == null || (url = addOnMedia.getUrl()) == null) {
                    url = "";
                }
                arrayList.add(new AddOnItemDA.Model(id, name, descriptionTextOrEmpty, currency, currency2, url, i2, size));
                i = i2;
            }
            listEmptyList = CollectionsKt.toList(arrayList);
        }
        return new AddOnRecyclerModelWrapper(this.headerRecyclerModel, listEmptyList, this.footerRecyclerModel);
    }

    public static /* synthetic */ void checkToShowCollapsedBottomSheet$dine_ui_release$default(AddOnViewModel addOnViewModel, Currency currency, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            currency = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        addOnViewModel.checkToShowCollapsedBottomSheet$dine_ui_release(currency, num);
    }

    public static /* synthetic */ void onDismissAddOnSelection$default(AddOnViewModel addOnViewModel, Currency currency, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            currency = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        addOnViewModel.onDismissAddOnSelection(currency, num, z);
    }

    private final void restoreClickedAddOn(AddOnItemDA.Model item) {
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        Pair<String, List<com.disney.wdpro.commons.adapter.g>> addOnSelectionModels = ConfirmSessionExtKt.toAddOnSelectionModels(confirmSession, item.getGroupId(), this.addOnSelectionDelta);
        this.addOnStateLiveData.setValue(new AddOnState.ShowSelectedAddOn(new SelectedAddOnBottomSheetRecyclerModel(new SelectedAddOnBottomSheetDetailModel(item.getName(), item.getMinPrice()), (String) addOnSelectionModels.component1(), (List) addOnSelectionModels.component2()), this.addOnSelectionDelta.isNotEmpty(), getConfirmAddOnsButtonText(item.getGroupId())));
    }

    public static /* synthetic */ void startFlow$default(AddOnViewModel addOnViewModel, Bundle bundle, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        addOnViewModel.startFlow(bundle, z);
    }

    public final void checkToShowCollapsedBottomSheet$dine_ui_release(@Nullable Currency previousPrice, @Nullable Integer previousQuantity) {
        int totalQuantity;
        ConfirmSession confirmSession = this.confirmSession;
        ConfirmSession confirmSession2 = null;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        if (confirmSession.getAddOnSelectionState().getSelectedAddOnMap().isEmpty()) {
            this.addOnStateLiveData.setValue(AddOnState.HideBottomSheet.INSTANCE);
            return;
        }
        ActiveMutableLiveData<AddOnState> activeMutableLiveData = this.addOnStateLiveData;
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        int totalQuantity2 = confirmSession3.getAddOnSelectionState().getTotalQuantity();
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession4 = null;
        }
        Currency totalPrice = confirmSession4.getAddOnSelectionState().getTotalPrice();
        ConfirmSession confirmSession5 = this.confirmSession;
        if (confirmSession5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession5 = null;
        }
        List<com.disney.wdpro.commons.adapter.g> addOnEditModels = ConfirmSessionExtKt.toAddOnEditModels(confirmSession5, this.addOnSummaryResourceWrapper);
        if (previousPrice == null) {
            ConfirmSession confirmSession6 = this.confirmSession;
            if (confirmSession6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                confirmSession6 = null;
            }
            previousPrice = confirmSession6.getAddOnSelectionState().getTotalPrice();
        }
        Currency currency = previousPrice;
        if (previousQuantity != null) {
            totalQuantity = previousQuantity.intValue();
        } else {
            ConfirmSession confirmSession7 = this.confirmSession;
            if (confirmSession7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            } else {
                confirmSession2 = confirmSession7;
            }
            totalQuantity = confirmSession2.getAddOnSelectionState().getTotalQuantity();
        }
        activeMutableLiveData.setValue(new AddOnState.ShowCollapsedBottomSheet(new AddOnBottomSheetSummary(totalQuantity2, totalQuantity, totalPrice, currency, addOnEditModels)));
    }

    @NotNull
    /* JADX INFO: renamed from: getAddOnSelectionDelta$dine_ui_release, reason: from getter */
    public final AddOnSelectionDelta getAddOnSelectionDelta() {
        return this.addOnSelectionDelta;
    }

    @NotNull
    /* JADX INFO: renamed from: getAddOnSelectionDeltaUpdateAdd$dine_ui_release, reason: from getter */
    public final AddOnSelectionDelta getAddOnSelectionDeltaUpdateAdd() {
        return this.addOnSelectionDeltaUpdateAdd;
    }

    @NotNull
    /* JADX INFO: renamed from: getAddOnSelectionDeltaUpdateRemove$dine_ui_release, reason: from getter */
    public final AddOnSelectionDelta getAddOnSelectionDeltaUpdateRemove() {
        return this.addOnSelectionDeltaUpdateRemove;
    }

    @NotNull
    public final m0<AddOnState> getAddOnStateLiveData$dine_ui_release() {
        return this.addOnStateLiveData;
    }

    @NotNull
    public final String getConfirmAddOnsButtonText(@NotNull String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        AddOnResourceWrapper addOnResourceWrapper = this.addOnResourceWrapper;
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        return addOnResourceWrapper.getAddButtonText(confirmSession.isGroupInCart(groupId), this.addOnSelectionDelta.getNumberCurrentlyAddedAddOnsForGroup(groupId));
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDA.ActionsListener
    public void onAddOnClicked(@NotNull AddOnItemDA.Model item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.addOnSelectionDelta.clear();
        this.addOnSelectionDeltaUpdateAdd.clear();
        this.addOnSelectionDeltaUpdateRemove.clear();
        this.currentlySelectedAddOnItemModel = item;
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        Pair<String, List<com.disney.wdpro.commons.adapter.g>> addOnSelectionModels = ConfirmSessionExtKt.toAddOnSelectionModels(confirmSession, item.getGroupId(), this.addOnSelectionDelta);
        String str = (String) addOnSelectionModels.component1();
        List list = (List) addOnSelectionModels.component2();
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession2 = this.confirmSession;
        if (confirmSession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession2 = null;
        }
        String id = confirmSession2.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        String name = confirmSession3.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        int accessibilityPosition = item.getAccessibilityPosition();
        int accessibilityTotalItems = item.getAccessibilityTotalItems();
        String name2 = item.getName();
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new Triple(item.getGroupId(), 0, new Currency(0)));
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession4 = null;
        }
        spreadBuilder.addSpread(AddOnSelectionState.toAnalyticsProductList$default(confirmSession4.getAddOnSelectionState(), null, 1, null).toArray(new Triple[0]));
        dineAnalyticsHelper.trackActionAddOnCardTap(id, name, accessibilityPosition, accessibilityTotalItems, name2, CollectionsKt.listOf(spreadBuilder.toArray(new Triple[spreadBuilder.size()])));
        this.addOnStateLiveData.setValue(new AddOnState.ShowSelectedAddOn(new SelectedAddOnBottomSheetRecyclerModel(new SelectedAddOnBottomSheetDetailModel(item.getName(), item.getMinPrice()), str, list), false, getConfirmAddOnsButtonText(item.getGroupId())));
    }

    public final void onDismissAddOnSelection(@Nullable Currency previousPrice, @Nullable Integer previousQuantity, boolean isCartOpen) {
        this.currentlySelectedAddOnItemModel = null;
        this.addOnSelectionDelta.clear();
        this.addOnSelectionDeltaUpdateAdd.clear();
        this.addOnSelectionDeltaUpdateRemove.clear();
        if (isCartOpen) {
            trackActionCloseCart();
        }
        checkToShowCollapsedBottomSheet$dine_ui_release(previousPrice, previousQuantity);
    }

    public final void onEditAddOnsClicked() {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession = this.confirmSession;
        ConfirmSession confirmSession2 = null;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        String id = confirmSession.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        String name = confirmSession3.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession4 = null;
        }
        List<? extends Triple<String, Integer, ? extends Currency>> analyticsProductList$default = AddOnSelectionState.toAnalyticsProductList$default(confirmSession4.getAddOnSelectionState(), null, 1, null);
        ConfirmSession confirmSession5 = this.confirmSession;
        if (confirmSession5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession5 = null;
        }
        Currency totalPrice = confirmSession5.getAddOnSelectionState().getTotalPrice();
        ConfirmSession confirmSession6 = this.confirmSession;
        if (confirmSession6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession6 = null;
        }
        dineAnalyticsHelper.trackActionAddOnCart(id, name, analyticsProductList$default, totalPrice, confirmSession6.getAddOnSelectionState().getTotalQuantity());
        ActiveMutableLiveData<AddOnState> activeMutableLiveData = this.addOnStateLiveData;
        ConfirmSession confirmSession7 = this.confirmSession;
        if (confirmSession7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
        } else {
            confirmSession2 = confirmSession7;
        }
        activeMutableLiveData.setValue(new AddOnState.ShowEditableAddOnSelection(ConfirmSessionExtKt.toAddOnEditModels(confirmSession2, this.addOnSummaryResourceWrapper)));
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA.Listener
    public void onProductHeaderEditButtonClicked(@NotNull AddOnSummaryProductHeaderDA.Model model) {
        String groupId;
        Currency currency;
        AddOnGroup addOnGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        AddOnSummaryProductHeaderDA.Editable editable = model.getEditable();
        if (editable == null || (groupId = editable.getGroupId()) == null) {
            return;
        }
        ConfirmSession confirmSession = this.confirmSession;
        ConfirmSession confirmSession2 = null;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        Pair<String, List<com.disney.wdpro.commons.adapter.g>> addOnSelectionModels = ConfirmSessionExtKt.toAddOnSelectionModels(confirmSession, groupId, this.addOnSelectionDelta);
        String str = (String) addOnSelectionModels.component1();
        List list = (List) addOnSelectionModels.component2();
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        String id = confirmSession3.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession4 = null;
        }
        String name = confirmSession4.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ConfirmSession confirmSession5 = this.confirmSession;
        if (confirmSession5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession5 = null;
        }
        dineAnalyticsHelper.trackActionAddOnEditItem(id, name, confirmSession5.getAddOnSelectionState().toAnalyticsProductList(model.getEditable().getGroupId()));
        ActiveMutableLiveData<AddOnState> activeMutableLiveData = this.addOnStateLiveData;
        String title = model.getTitle();
        ConfirmSession confirmSession6 = this.confirmSession;
        if (confirmSession6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
        } else {
            confirmSession2 = confirmSession6;
        }
        AvailableAddOnGroup availableAddOnGroup = confirmSession2.getAvailableAddOns().get(groupId);
        if (availableAddOnGroup == null || (addOnGroup = availableAddOnGroup.getAddOnGroup()) == null || (currency = AvailableAddOnGroupKt.getPriceOrZero(addOnGroup)) == null) {
            currency = new Currency(0);
        }
        activeMutableLiveData.setValue(new AddOnState.ShowSelectedAddOn(new SelectedAddOnBottomSheetRecyclerModel(new SelectedAddOnBottomSheetDetailModel(title, currency), str, list), false, getConfirmAddOnsButtonText(groupId)));
    }

    public final void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putParcelable(ADD_ON_SELECTION_DELTA_KEY, this.addOnSelectionDelta);
        bundle.putParcelable(ADD_ON_ITEM_CURRENTLY_DISPLAYED_KEY, this.currentlySelectedAddOnItemModel);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionListener
    public void onStepperMinusClicked(@NotNull AddOnSelectionViewBinder.AddOnSelectionOptionModel model, int newQuantity) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.addOnSelectionDeltaUpdateRemove.increaseQuantity(model.getGroupId(), model.getProductId(), model.getPrice());
        this.addOnSelectionDelta.decreaseQuantity(model.getGroupId(), model.getProductId(), model.getPrice());
        this.addOnStateLiveData.setValue(new AddOnState.UpdateButtonState(this.addOnSelectionDelta.isNotEmpty(), getConfirmAddOnsButtonText(model.getGroupId())));
        model.setQuantity(newQuantity);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionListener
    public void onStepperPlusClicked(@NotNull AddOnSelectionViewBinder.AddOnSelectionOptionModel model, int newQuantity) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.addOnSelectionDeltaUpdateAdd.increaseQuantity(model.getGroupId(), model.getProductId(), model.getPrice());
        this.addOnSelectionDelta.increaseQuantity(model.getGroupId(), model.getProductId(), model.getPrice());
        this.addOnStateLiveData.setValue(new AddOnState.UpdateButtonState(this.addOnSelectionDelta.isNotEmpty(), getConfirmAddOnsButtonText(model.getGroupId())));
        model.setQuantity(newQuantity);
    }

    public final void onUpdateButtonClicked(@NotNull String buttonText) {
        AddOnSelectionDelta addOnSelectionDelta;
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        Currency currency = new Currency(confirmSession.getAddOnSelectionState().getTotalPrice().getCents());
        ConfirmSession confirmSession2 = this.confirmSession;
        if (confirmSession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession2 = null;
        }
        int totalQuantity = confirmSession2.getAddOnSelectionState().getTotalQuantity();
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        ConfirmSessionExtKt.updateQuantitiesWith(confirmSession3, this.addOnSelectionDelta);
        AddOnSelectionState addOnSelectionState = new AddOnSelectionState(null, 0, null, 7, null);
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession4 = null;
        }
        if (totalQuantity == confirmSession4.getAddOnSelectionState().getTotalQuantity()) {
            addOnSelectionDelta = this.addOnSelectionDelta;
        } else {
            ConfirmSession confirmSession5 = this.confirmSession;
            if (confirmSession5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                confirmSession5 = null;
            }
            addOnSelectionDelta = totalQuantity < confirmSession5.getAddOnSelectionState().getTotalQuantity() ? this.addOnSelectionDeltaUpdateAdd : this.addOnSelectionDeltaUpdateRemove;
        }
        for (Map.Entry<String, Map<String, Pair<Integer, Currency>>> entry : addOnSelectionDelta.getAddOnDeltaMap().entrySet()) {
            String key = entry.getKey();
            for (Map.Entry<String, Pair<Integer, Currency>> entry2 : entry.getValue().entrySet()) {
                String key2 = entry2.getKey();
                Pair<Integer, Currency> value = entry2.getValue();
                int iIntValue = ((Number) value.getFirst()).intValue();
                Currency currency2 = (Currency) value.getSecond();
                if (iIntValue >= 0) {
                    addOnSelectionState.add(key, key2, currency2, iIntValue);
                }
            }
        }
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession6 = this.confirmSession;
        if (confirmSession6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession6 = null;
        }
        int totalQuantity2 = confirmSession6.getAddOnSelectionState().getTotalQuantity();
        ConfirmSession confirmSession7 = this.confirmSession;
        if (confirmSession7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession7 = null;
        }
        String id = confirmSession7.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession8 = this.confirmSession;
        if (confirmSession8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession8 = null;
        }
        String name = confirmSession8.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dineAnalyticsHelper.trackActionAddSelectedAddOns(buttonText, totalQuantity, totalQuantity2, id, name, AddOnSelectionState.toAnalyticsProductList$default(addOnSelectionState, null, 1, null));
        onDismissAddOnSelection$default(this, currency, Integer.valueOf(totalQuantity), false, 4, null);
    }

    public final void setAddOnSelectionDelta$dine_ui_release(@NotNull AddOnSelectionDelta addOnSelectionDelta) {
        Intrinsics.checkNotNullParameter(addOnSelectionDelta, "<set-?>");
        this.addOnSelectionDelta = addOnSelectionDelta;
    }

    public final void setAddOnSelectionDeltaUpdateAdd$dine_ui_release(@NotNull AddOnSelectionDelta addOnSelectionDelta) {
        Intrinsics.checkNotNullParameter(addOnSelectionDelta, "<set-?>");
        this.addOnSelectionDeltaUpdateAdd = addOnSelectionDelta;
    }

    public final void setAddOnSelectionDeltaUpdateRemove$dine_ui_release(@NotNull AddOnSelectionDelta addOnSelectionDelta) {
        Intrinsics.checkNotNullParameter(addOnSelectionDelta, "<set-?>");
        this.addOnSelectionDeltaUpdateRemove = addOnSelectionDelta;
    }

    public final void startFlow(@Nullable Bundle bundle, boolean isFromSeatingArea) {
        AddOnSelectionDelta addOnSelectionDelta;
        this.isFromSeatingArea = isFromSeatingArea;
        this.confirmSession = this.confirmSessionProvider.getConfirmSession();
        this.addOnStateLiveData.setValue(new AddOnState.InitializeAdapter(buildAddOnModelWrapper()));
        ConfirmSession confirmSession = null;
        if (bundle == null || (addOnSelectionDelta = (AddOnSelectionDelta) bundle.getParcelable(ADD_ON_SELECTION_DELTA_KEY)) == null) {
            addOnSelectionDelta = new AddOnSelectionDelta(null, 1, null);
        }
        this.addOnSelectionDelta = addOnSelectionDelta;
        AddOnItemDA.Model model = bundle != null ? (AddOnItemDA.Model) bundle.getParcelable(ADD_ON_ITEM_CURRENTLY_DISPLAYED_KEY) : null;
        this.currentlySelectedAddOnItemModel = model;
        if (model == null) {
            ConfirmSession confirmSession2 = this.confirmSession;
            if (confirmSession2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                confirmSession2 = null;
            }
            if (!confirmSession2.getAddOnSelectionState().getSelectedAddOnMap().isEmpty()) {
                ActiveMutableLiveData<AddOnState> activeMutableLiveData = this.addOnStateLiveData;
                ConfirmSession confirmSession3 = this.confirmSession;
                if (confirmSession3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                    confirmSession3 = null;
                }
                int totalQuantity = confirmSession3.getAddOnSelectionState().getTotalQuantity();
                ConfirmSession confirmSession4 = this.confirmSession;
                if (confirmSession4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                    confirmSession4 = null;
                }
                Currency totalPrice = confirmSession4.getAddOnSelectionState().getTotalPrice();
                ConfirmSession confirmSession5 = this.confirmSession;
                if (confirmSession5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                    confirmSession5 = null;
                }
                List<com.disney.wdpro.commons.adapter.g> addOnEditModels = ConfirmSessionExtKt.toAddOnEditModels(confirmSession5, this.addOnSummaryResourceWrapper);
                ConfirmSession confirmSession6 = this.confirmSession;
                if (confirmSession6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                    confirmSession6 = null;
                }
                int totalQuantity2 = confirmSession6.getAddOnSelectionState().getTotalQuantity();
                ConfirmSession confirmSession7 = this.confirmSession;
                if (confirmSession7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                } else {
                    confirmSession = confirmSession7;
                }
                activeMutableLiveData.setValue(new AddOnState.ShowCollapsedBottomSheet(new AddOnBottomSheetSummary(totalQuantity, totalQuantity2, totalPrice, confirmSession.getAddOnSelectionState().getTotalPrice(), addOnEditModels)));
            }
        } else if (model != null) {
            restoreClickedAddOn(model);
        }
        trackAddOnStateLanding();
    }

    public final void toConfirmOrPartyMix() {
        ConfirmSession confirmSession = this.confirmSession;
        ConfirmSession confirmSession2 = null;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        if (Intrinsics.areEqual(confirmSession.getDineConfirmModel().getIsPrepaymentRequired(), Boolean.TRUE)) {
            AddOnNavigator addOnNavigator = this.navigator;
            ConfirmSession confirmSession3 = this.confirmSession;
            if (confirmSession3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            } else {
                confirmSession2 = confirmSession3;
            }
            addOnNavigator.toPartyMix(confirmSession2.getDineConfirmModel());
            return;
        }
        AddOnNavigator addOnNavigator2 = this.navigator;
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
        } else {
            confirmSession2 = confirmSession4;
        }
        addOnNavigator2.toConfirm(confirmSession2.getDineConfirmModel(), this.isFromSeatingArea);
    }

    public final void trackActionCancelAddOnSelection() {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        String id = confirmSession.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession2 = this.confirmSession;
        if (confirmSession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession2 = null;
        }
        String name = confirmSession2.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        dineAnalyticsHelper.trackActionCancelAddOnSelection(id, name, AddOnSelectionState.toAnalyticsProductList$default(confirmSession3.getAddOnSelectionState(), null, 1, null));
    }

    public final void trackActionCloseCart() {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        String id = confirmSession.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession2 = this.confirmSession;
        if (confirmSession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession2 = null;
        }
        String name = confirmSession2.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        dineAnalyticsHelper.trackActionCloseCart(id, name, AddOnSelectionState.toAnalyticsProductList$default(confirmSession3.getAddOnSelectionState(), null, 1, null));
    }

    public final void trackActionContinue(boolean isCartOpen) {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        String id = confirmSession.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession2 = this.confirmSession;
        if (confirmSession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession2 = null;
        }
        String name = confirmSession2.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        dineAnalyticsHelper.trackActionAddOnContinue(id, name, AddOnSelectionState.toAnalyticsProductList$default(confirmSession3.getAddOnSelectionState(), null, 1, null), isCartOpen);
    }

    public final void trackActionLeave(boolean isCancelled) {
        if (isCancelled) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            ConfirmSession confirmSession = this.confirmSession;
            if (confirmSession == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                confirmSession = null;
            }
            String id = confirmSession.getDineConfirmModel().getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            ConfirmSession confirmSession2 = this.confirmSession;
            if (confirmSession2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                confirmSession2 = null;
            }
            String name = confirmSession2.getDineConfirmModel().getFinderItem().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ConfirmSession confirmSession3 = this.confirmSession;
            if (confirmSession3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
                confirmSession3 = null;
            }
            dineAnalyticsHelper.trackActionLeaveConfirm(id, name, AddOnSelectionState.toAnalyticsProductList$default(confirmSession3.getAddOnSelectionState(), null, 1, null));
            return;
        }
        DineAnalyticsHelper dineAnalyticsHelper2 = this.dineAnalyticsHelper;
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession4 = null;
        }
        String id2 = confirmSession4.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        ConfirmSession confirmSession5 = this.confirmSession;
        if (confirmSession5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession5 = null;
        }
        String name2 = confirmSession5.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        ConfirmSession confirmSession6 = this.confirmSession;
        if (confirmSession6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession6 = null;
        }
        dineAnalyticsHelper2.trackActionLeaveCancel(id2, name2, AddOnSelectionState.toAnalyticsProductList$default(confirmSession6.getAddOnSelectionState(), null, 1, null));
    }

    public final void trackActionSkip() {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession = this.confirmSession;
        ConfirmSession confirmSession2 = null;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        String id = confirmSession.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
        } else {
            confirmSession2 = confirmSession3;
        }
        String name = confirmSession2.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dineAnalyticsHelper.trackActionSkipAddOn(id, name);
    }

    public final void trackAddOnStateLanding() {
        List<? extends AddOnGroup> listEmptyList;
        ConfirmSession confirmSession = null;
        AddOnSelectionState addOnSelectionState = new AddOnSelectionState(null, 0, null, 7, null);
        ConfirmSession confirmSession2 = this.confirmSession;
        if (confirmSession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession2 = null;
        }
        for (Map.Entry<String, AvailableAddOnGroup> entry : confirmSession2.getAvailableAddOns().entrySet()) {
            String key = entry.getKey();
            entry.getValue();
            addOnSelectionState.add(key, key, new Currency(0), 0);
        }
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        String id = confirmSession3.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession4 = this.confirmSession;
        if (confirmSession4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession4 = null;
        }
        String name = confirmSession4.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        List<? extends Triple<String, Integer, ? extends Currency>> analyticsProductList$default = AddOnSelectionState.toAnalyticsProductList$default(addOnSelectionState, null, 1, null);
        ConfirmSession confirmSession5 = this.confirmSession;
        if (confirmSession5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
        } else {
            confirmSession = confirmSession5;
        }
        DiningOrder diningOrder = confirmSession.getDineConfirmModel().getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        DiningOrderItem item = diningOrder.getItem();
        if (item == null || (listEmptyList = item.getDiningAddOnGroups()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        dineAnalyticsHelper.trackStateAddOnLanding(id, name, analyticsProductList$default, listEmptyList);
    }

    public final void trackStateAddOnDetailsExpanded() {
        AddOnSelectionState addOnSelectionState = new AddOnSelectionState(null, 0, null, 7, null);
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession = null;
        }
        for (Map.Entry<String, AvailableAddOnGroup> entry : confirmSession.getAvailableAddOns().entrySet()) {
            String key = entry.getKey();
            for (Map.Entry<String, AddOnProduct> entry2 : entry.getValue().getProducts().entrySet()) {
                String key2 = entry2.getKey();
                AddOnProduct value = entry2.getValue();
                addOnSelectionState.add(key, key2, AddOnProductExtKt.getPriceAsCurrency(value), value.getQuantity());
            }
        }
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        ConfirmSession confirmSession2 = this.confirmSession;
        if (confirmSession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession2 = null;
        }
        String id = confirmSession2.getDineConfirmModel().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ConfirmSession confirmSession3 = this.confirmSession;
        if (confirmSession3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
            confirmSession3 = null;
        }
        String name = confirmSession3.getDineConfirmModel().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dineAnalyticsHelper.trackStateAddOnDetails(id, name, AddOnSelectionState.toAnalyticsProductList$default(addOnSelectionState, null, 1, null));
    }
}
