package com.disney.wdpro.dine.mvvm.specialrequests;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AboutSpecialRequestsDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsHeaderDescriptionRecyclerModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsRecyclerModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsHeaderDescriptionRecyclerModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsRecyclerModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreRecyclerModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestSelectionModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestsRecyclerModelWrapper;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001HB1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u0018J+\u0010\"\u001a\u00020!2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001eH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010\u0018J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-R \u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u00105\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010!0!0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020!068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R(\u0010:\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b?\u0010\u0018\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0016R(\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bA\u0010B\u0012\u0004\bG\u0010\u0018\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA$ActionsListener;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "specialRequestStoreHelper", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapper;", "specialRequestsResourceWrapper", "<init>", "(Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "specialRequestModel", "", "startFlow", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;)V", "onClearSelections", "()V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "onDietaryRequestCheckChanged", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;)V", "onAccessibilityRequestCheckChanged", "enableSaveIfNecessary", "", "originalSelectionList", "modifiedSelectionList", "", "isSelectionModified", "(Ljava/util/List;Ljava/util/List;)Z", "isExpanded", "onAboutExpandedStateChanged", "(Z)V", "onLearnMoreSelected", "onSaveSpecialRequests", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapper;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel$Status;", "recyclerModelWrapperLiveData", "Landroidx/lifecycle/r0;", "getRecyclerModelWrapperLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "kotlin.jvm.PlatformType", "mIsSaveCTAEnabled", "Landroidx/lifecycle/m0;", "isSaveCTAEnabled", "Landroidx/lifecycle/m0;", "()Landroidx/lifecycle/m0;", "originalSpecialRequestModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "getOriginalSpecialRequestModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "setOriginalSpecialRequestModel", "getOriginalSpecialRequestModel$annotations", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;", "currentWrapper", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;", "getCurrentWrapper", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;", "setCurrentWrapper", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;)V", "getCurrentWrapper$annotations", "Status", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecialRequestsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestsViewModel.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1586#2:139\n1661#2,3:140\n777#2:143\n873#2,2:144\n1068#2:146\n1586#2:147\n1661#2,3:148\n296#2,2:151\n1586#2:154\n1661#2,3:155\n1068#2:158\n1915#2,2:159\n1915#2,2:161\n1#3:153\n*S KotlinDebug\n*F\n+ 1 SpecialRequestsViewModel.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel\n*L\n60#1:139\n60#1:140,3\n60#1:143\n60#1:144,2\n60#1:146\n61#1:147\n61#1:148,3\n61#1:151,2\n69#1:154\n69#1:155,3\n69#1:158\n77#1:159,2\n78#1:161,2\n*E\n"})
public final class SpecialRequestsViewModel extends r1 implements DietaryRequestsDA.ActionsListener, AccessibilityRequestsDA.ActionsListener, AboutSpecialRequestsDA.ActionsListener, LearnMoreDA.ActionsListener {
    public SpecialRequestsRecyclerModelWrapper currentWrapper;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final m0<Boolean> isSaveCTAEnabled;

    @NotNull
    private final r0<Boolean> mIsSaveCTAEnabled;

    @NotNull
    private final BookingConfirmNavigator navigator;
    public SpecialRequestsModel originalSpecialRequestModel;

    @NotNull
    private final r0<Status> recyclerModelWrapperLiveData;

    @NotNull
    private final SpecialRequestStoreHelper specialRequestStoreHelper;

    @NotNull
    private final SpecialRequestsResourceWrapper specialRequestsResourceWrapper;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel$Status;", "", "<init>", "()V", "UpdateModels", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel$Status$UpdateModels;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Status {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel$Status$UpdateModels;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel$Status;", "model", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;)V", "getModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class UpdateModels extends Status {

            @NotNull
            private final SpecialRequestsRecyclerModelWrapper model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateModels(@NotNull SpecialRequestsRecyclerModelWrapper specialRequestsRecyclerModelWrapper) {
                super(null);
                Intrinsics.checkNotNullParameter(specialRequestsRecyclerModelWrapper, "model");
                this.model = specialRequestsRecyclerModelWrapper;
            }

            @NotNull
            public final SpecialRequestsRecyclerModelWrapper getModel() {
                return this.model;
            }
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Status() {
        }
    }

    @Inject
    public SpecialRequestsViewModel(@NotNull DineConfiguration dineConfiguration, @NotNull BookingConfirmNavigator bookingConfirmNavigator, @NotNull SpecialRequestStoreHelper specialRequestStoreHelper, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull SpecialRequestsResourceWrapper specialRequestsResourceWrapper) {
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(bookingConfirmNavigator, "navigator");
        Intrinsics.checkNotNullParameter(specialRequestStoreHelper, "specialRequestStoreHelper");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(specialRequestsResourceWrapper, "specialRequestsResourceWrapper");
        this.dineConfiguration = dineConfiguration;
        this.navigator = bookingConfirmNavigator;
        this.specialRequestStoreHelper = specialRequestStoreHelper;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.specialRequestsResourceWrapper = specialRequestsResourceWrapper;
        this.recyclerModelWrapperLiveData = new r0<>();
        r0<Boolean> r0Var = new r0<>(Boolean.FALSE);
        this.mIsSaveCTAEnabled = r0Var;
        this.isSaveCTAEnabled = r0Var;
    }

    public static /* synthetic */ void getCurrentWrapper$annotations() {
    }

    public static /* synthetic */ void getOriginalSpecialRequestModel$annotations() {
    }

    public final void enableSaveIfNecessary() {
        List<SpecialRequestSelectionModel> listEmptyList;
        List<SpecialRequestSelectionModel> listEmptyList2;
        List<SpecialRequestSelectionModel> dietaryRequests = getOriginalSpecialRequestModel().getDietaryRequests();
        if (dietaryRequests == null) {
            dietaryRequests = CollectionsKt.emptyList();
        }
        DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel = getCurrentWrapper().getDietaryRequestsRecyclerModel();
        if (dietaryRequestsRecyclerModel == null || (listEmptyList = dietaryRequestsRecyclerModel.getSpecialRequests()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        boolean zIsSelectionModified = isSelectionModified(dietaryRequests, listEmptyList);
        List<SpecialRequestSelectionModel> accessibilityRequests = getOriginalSpecialRequestModel().getAccessibilityRequests();
        if (accessibilityRequests == null) {
            accessibilityRequests = CollectionsKt.emptyList();
        }
        AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel = getCurrentWrapper().getAccessibilityRequestsRecyclerModel();
        if (accessibilityRequestsRecyclerModel == null || (listEmptyList2 = accessibilityRequestsRecyclerModel.getSpecialRequests()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        boolean z = zIsSelectionModified || isSelectionModified(accessibilityRequests, listEmptyList2);
        if (Intrinsics.areEqual(this.mIsSaveCTAEnabled.getValue(), Boolean.valueOf(z))) {
            return;
        }
        this.mIsSaveCTAEnabled.setValue(Boolean.valueOf(z));
    }

    @NotNull
    public final SpecialRequestsRecyclerModelWrapper getCurrentWrapper() {
        SpecialRequestsRecyclerModelWrapper specialRequestsRecyclerModelWrapper = this.currentWrapper;
        if (specialRequestsRecyclerModelWrapper != null) {
            return specialRequestsRecyclerModelWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentWrapper");
        return null;
    }

    @NotNull
    public final SpecialRequestsModel getOriginalSpecialRequestModel() {
        SpecialRequestsModel specialRequestsModel = this.originalSpecialRequestModel;
        if (specialRequestsModel != null) {
            return specialRequestsModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("originalSpecialRequestModel");
        return null;
    }

    @NotNull
    public final r0<Status> getRecyclerModelWrapperLiveData$dine_ui_release() {
        return this.recyclerModelWrapperLiveData;
    }

    @NotNull
    public final m0<Boolean> isSaveCTAEnabled() {
        return this.isSaveCTAEnabled;
    }

    public final boolean isSelectionModified(@NotNull List<SpecialRequestSelectionModel> originalSelectionList, @NotNull List<SpecialRequestSelectionModel> modifiedSelectionList) {
        Intrinsics.checkNotNullParameter(originalSelectionList, "originalSelectionList");
        Intrinsics.checkNotNullParameter(modifiedSelectionList, "modifiedSelectionList");
        int size = originalSelectionList.size();
        for (int i = 0; i < size; i++) {
            if (originalSelectionList.get(i).isSelected() != modifiedSelectionList.get(i).isSelected()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.dine.mvvm.specialrequests.adapter.AboutSpecialRequestsDA.ActionsListener
    public void onAboutExpandedStateChanged(boolean isExpanded) {
        this.dineAnalyticsHelper.trackActionSpecialRequestsExpand();
    }

    @Override // com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsDA.ActionsListener
    public void onAccessibilityRequestCheckChanged(@NotNull SpecialRequestSelectionModel specialRequestModel) {
        Intrinsics.checkNotNullParameter(specialRequestModel, "specialRequestModel");
        enableSaveIfNecessary();
        this.dineAnalyticsHelper.trackActionSpecialRequestsNeed(specialRequestModel.getName());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    public final void onClearSelections() {
        List<SpecialRequestSelectionModel> specialRequests;
        boolean z;
        String name;
        List<SpecialRequestSelectionModel> specialRequests2;
        this.dineAnalyticsHelper.trackActionSpecialRequestsClear();
        DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel = getCurrentWrapper().getDietaryRequestsRecyclerModel();
        if (dietaryRequestsRecyclerModel != null && (specialRequests2 = dietaryRequestsRecyclerModel.getSpecialRequests()) != null) {
            Iterator<T> it = specialRequests2.iterator();
            while (it.hasNext()) {
                ((SpecialRequestSelectionModel) it.next()).setSelected(false);
            }
        }
        AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel = getCurrentWrapper().getAccessibilityRequestsRecyclerModel();
        if (accessibilityRequestsRecyclerModel != null && (specialRequests = accessibilityRequestsRecyclerModel.getSpecialRequests()) != null) {
            for (SpecialRequestSelectionModel specialRequestSelectionModel : specialRequests) {
                if (!specialRequestSelectionModel.isPreSelected() || (name = specialRequestSelectionModel.getName()) == null) {
                    z = false;
                } else {
                    z = true;
                    if (!StringsKt.contains((CharSequence) name, (CharSequence) DineConstants.WHEELCHAIR_ACCESSIBILITY, true)) {
                        z = false;
                    }
                }
                specialRequestSelectionModel.setSelected(z);
            }
        }
        this.recyclerModelWrapperLiveData.setValue(new Status.UpdateModels(getCurrentWrapper()));
        enableSaveIfNecessary();
    }

    @Override // com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsDA.ActionsListener
    public void onDietaryRequestCheckChanged(@NotNull SpecialRequestSelectionModel specialRequestModel) {
        Intrinsics.checkNotNullParameter(specialRequestModel, "specialRequestModel");
        enableSaveIfNecessary();
        this.dineAnalyticsHelper.trackActionSpecialRequestsNeed(specialRequestModel.getName());
    }

    @Override // com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreDA.ActionsListener
    public void onLearnMoreSelected() {
        this.navigator.navigateToWebPage(this.dineConfiguration.getSpecialDietaryRestrictionsLink());
        this.dineAnalyticsHelper.trackActionSpecialRequestsAbout();
    }

    public final void onSaveSpecialRequests() {
        this.dineAnalyticsHelper.trackActionSpecialRequestsSave();
        SpecialRequestStoreHelper specialRequestStoreHelper = this.specialRequestStoreHelper;
        AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel = getCurrentWrapper().getAccessibilityRequestsRecyclerModel();
        Calendar selectedCalendar = accessibilityRequestsRecyclerModel != null ? accessibilityRequestsRecyclerModel.getSelectedCalendar() : null;
        DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel = getCurrentWrapper().getDietaryRequestsRecyclerModel();
        List<SpecialRequestSelectionModel> specialRequests = dietaryRequestsRecyclerModel != null ? dietaryRequestsRecyclerModel.getSpecialRequests() : null;
        AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel2 = getCurrentWrapper().getAccessibilityRequestsRecyclerModel();
        SpecialRequestStoreHelper.saveSpecialRequests$default(specialRequestStoreHelper, new SpecialRequestsModel(selectedCalendar, specialRequests, accessibilityRequestsRecyclerModel2 != null ? accessibilityRequestsRecyclerModel2.getSpecialRequests() : null, getOriginalSpecialRequestModel().getFinderItem()), false, 2, null);
    }

    public final void setCurrentWrapper(@NotNull SpecialRequestsRecyclerModelWrapper specialRequestsRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(specialRequestsRecyclerModelWrapper, "<set-?>");
        this.currentWrapper = specialRequestsRecyclerModelWrapper;
    }

    public final void setOriginalSpecialRequestModel(@NotNull SpecialRequestsModel specialRequestsModel) {
        Intrinsics.checkNotNullParameter(specialRequestsModel, "<set-?>");
        this.originalSpecialRequestModel = specialRequestsModel;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
    public final void startFlow(@NotNull SpecialRequestsModel specialRequestModel) {
        List mutableList;
        SpecialRequestSelectionModel specialRequestSelectionModel;
        AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel;
        Object next;
        Intrinsics.checkNotNullParameter(specialRequestModel, "specialRequestModel");
        setOriginalSpecialRequestModel(specialRequestModel);
        this.dineAnalyticsHelper.trackStateSpecialRequests(getOriginalSpecialRequestModel());
        List<SpecialRequestSelectionModel> dietaryRequests = specialRequestModel.getDietaryRequests();
        boolean z = dietaryRequests == null || dietaryRequests.isEmpty();
        List<SpecialRequestSelectionModel> accessibilityRequests = specialRequestModel.getAccessibilityRequests();
        boolean z2 = accessibilityRequests == null || accessibilityRequests.isEmpty();
        String id = specialRequestModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        boolean zContains = StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true);
        List<SpecialRequestSelectionModel> dietaryRequests2 = specialRequestModel.getDietaryRequests();
        List listSortedWith = null;
        if (dietaryRequests2 != null) {
            List<SpecialRequestSelectionModel> list = dietaryRequests2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SpecialRequestSelectionModel.copy$default((SpecialRequestSelectionModel) it.next(), null, null, false, false, false, 31, null));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!Intrinsics.areEqual(((SpecialRequestSelectionModel) obj).getName(), "Other")) {
                    arrayList2.add(obj);
                }
            }
            List listSortedWith2 = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsViewModel$startFlow$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((SpecialRequestSelectionModel) t).getName(), ((SpecialRequestSelectionModel) t2).getName());
                }
            });
            if (listSortedWith2 != null) {
                mutableList = CollectionsKt.toMutableList(listSortedWith2);
            } else {
                mutableList = null;
            }
        } else {
            mutableList = null;
        }
        List<SpecialRequestSelectionModel> dietaryRequests3 = specialRequestModel.getDietaryRequests();
        if (dietaryRequests3 != null) {
            List<SpecialRequestSelectionModel> list2 = dietaryRequests3;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(SpecialRequestSelectionModel.copy$default((SpecialRequestSelectionModel) it2.next(), null, null, false, false, false, 31, null));
            }
            Iterator it3 = arrayList3.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.areEqual(((SpecialRequestSelectionModel) next).getName(), "Other"));
            specialRequestSelectionModel = (SpecialRequestSelectionModel) next;
        } else {
            specialRequestSelectionModel = null;
        }
        if (specialRequestSelectionModel != null && mutableList != null) {
            mutableList.add(specialRequestSelectionModel);
        }
        DietaryRequestsHeaderDescriptionRecyclerModel dietaryRequestsHeaderDescriptionRecyclerModel = z ? null : new DietaryRequestsHeaderDescriptionRecyclerModel();
        DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel = z ? null : new DietaryRequestsRecyclerModel(mutableList);
        AccessibilityRequestsHeaderDescriptionRecyclerModel accessibilityRequestsHeaderDescriptionRecyclerModel = z2 ? null : new AccessibilityRequestsHeaderDescriptionRecyclerModel(!zContains);
        if (z2) {
            accessibilityRequestsRecyclerModel = null;
        } else {
            Calendar selectedCalendar = specialRequestModel.getSelectedCalendar();
            List<SpecialRequestSelectionModel> accessibilityRequests2 = specialRequestModel.getAccessibilityRequests();
            if (accessibilityRequests2 != null) {
                List<SpecialRequestSelectionModel> list3 = accessibilityRequests2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it4 = list3.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(SpecialRequestSelectionModel.copy$default((SpecialRequestSelectionModel) it4.next(), null, null, false, false, false, 31, null));
                }
                listSortedWith = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsViewModel$startFlow$$inlined$sortedBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((SpecialRequestSelectionModel) t).getName(), ((SpecialRequestSelectionModel) t2).getName());
                    }
                });
            }
            accessibilityRequestsRecyclerModel = new AccessibilityRequestsRecyclerModel(selectedCalendar, listSortedWith, zContains);
        }
        setCurrentWrapper(new SpecialRequestsRecyclerModelWrapper(dietaryRequestsHeaderDescriptionRecyclerModel, dietaryRequestsRecyclerModel, accessibilityRequestsHeaderDescriptionRecyclerModel, accessibilityRequestsRecyclerModel, null, new LearnMoreRecyclerModel(this.specialRequestsResourceWrapper.getLearnMoreContentDescription()), 16, null));
        this.recyclerModelWrapperLiveData.setValue(new Status.UpdateModels(getCurrentWrapper()));
    }
}
