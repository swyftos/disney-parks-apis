package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import android.content.Context;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressModalSection;
import com.disney.wdpro.eservices_ui.olci.mvp.model.EditAddressModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView;
import com.disney.wdpro.eservices_ui.olci.ui.views.OlciAddressFormView;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0018\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010\u001b\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010!\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020$H\u0007J\u0006\u0010%\u001a\u00020\fJ\u0006\u0010&\u001a\u00020\fJ\u0006\u0010'\u001a\u00020\fJ\u0006\u0010(\u001a\u00020\fJ\u0006\u0010)\u001a\u00020\fJ\u001a\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006."}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditAddressPresenter;", "", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditAddressModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditAddressModel;)V", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditAddressView;", "isRequiredScreen", "", "()Z", "setView", "", "loadData", "activity", "Landroid/app/Activity;", "updateAddressWithoutSavingToProfile", "billingAddress", "Lcom/disney/wdpro/service/model/Address;", "validateFields", "billingAddressFormView", "Lcom/disney/wdpro/eservices_ui/olci/ui/views/OlciAddressFormView;", "context", "Landroid/content/Context;", "getFieldsWithErrors", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "wasInformationChanged", "getFieldsToValidate", "register", "bus", "Lcom/squareup/otto/StickyEventBus;", "unregister", "updateAddress", "onUpdateContactEvent", "updateAccountEvent", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "startNetworkMonitoring", "stopNetworkMonitoring", "trackEditAddressBackButton", "trackEditAddressDismissButton", "trackAddressSaveToProfileButton", "trackEditAddressContinueButton", "postalCode", "", "stateOrProvince", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditAddressPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditAddressPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditAddressPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1869#2,2:154\n774#2:156\n865#2,2:157\n*S KotlinDebug\n*F\n+ 1 EditAddressPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditAddressPresenter\n*L\n58#1:154,2\n75#1:156\n75#1:157,2\n*E\n"})
public final class EditAddressPresenter {
    public static final int $stable = 8;

    @NotNull
    private final EditAddressModel model;

    @Nullable
    private EditAddressView view;

    @Inject
    public EditAddressPresenter(@NotNull EditAddressModel editAddressModel) {
        Intrinsics.checkNotNullParameter(editAddressModel, MMEConstants.ML_MODEL);
        this.model = editAddressModel;
    }

    private final List<AbstractFloatLabelTextField> getFieldsToValidate(OlciAddressFormView billingAddressFormView) {
        List fieldsToValidate = billingAddressFormView != null ? billingAddressFormView.getFieldsToValidate() : null;
        if (fieldsToValidate == null) {
            fieldsToValidate = CollectionsKt.emptyList();
        }
        return CollectionsKt.toList(fieldsToValidate);
    }

    private final List<AbstractFloatLabelTextField> getFieldsWithErrors(OlciAddressFormView billingAddressFormView) {
        List<AbstractFloatLabelTextField> fieldsToValidate = getFieldsToValidate(billingAddressFormView);
        ArrayList arrayList = new ArrayList();
        for (Object obj : fieldsToValidate) {
            if (!((AbstractFloatLabelTextField) obj).isValid()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean isRequiredScreen() {
        EditAddressModel editAddressModel = this.model;
        EditAddressView editAddressView = this.view;
        return editAddressModel.getBillingAddress(editAddressView != null ? editAddressView.getActivity() : null) == null;
    }

    private final boolean wasInformationChanged(OlciAddressFormView billingAddressFormView) {
        EditAddressModel editAddressModel = this.model;
        EditAddressView editAddressView = this.view;
        if (editAddressModel.getBillingAddress(editAddressView != null ? editAddressView.getActivity() : null) == null) {
            return false;
        }
        if ((billingAddressFormView != null ? billingAddressFormView.getAddress() : null) == null) {
            return false;
        }
        EditAddressModel editAddressModel2 = this.model;
        EditAddressView editAddressView2 = this.view;
        return !editAddressModel2.getBillingAddress(editAddressView2 != null ? editAddressView2.getActivity() : null).compareOnlyFields(billingAddressFormView.getAddress());
    }

    public final void loadData(@Nullable Activity activity) {
        EditAddressView editAddressView = this.view;
        if (editAddressView != null) {
            ReservationAddressModalSection reservationAddressModalSection = this.model.getReservationAddressModalSection(activity);
            String continueButtonText = this.model.getContinueButtonText(activity);
            Intrinsics.checkNotNullExpressionValue(continueButtonText, "getContinueButtonText(...)");
            editAddressView.setStaticContent(reservationAddressModalSection, continueButtonText);
            editAddressView.populateAddressInfo(this.model.getBillingAddress(activity), this.model.getCountryCode(activity));
            this.model.trackStateAddressScreen(editAddressView.getActivity());
        }
    }

    @Subscribe
    public final void onUpdateContactEvent(@NotNull ProfileManager.UpdateAccountEvent updateAccountEvent) {
        String reservationNumber;
        int i;
        Intrinsics.checkNotNullParameter(updateAccountEvent, "updateAccountEvent");
        EditAddressView editAddressView = this.view;
        if (editAddressView != null) {
            if (updateAccountEvent.isSuccess()) {
                this.model.saveAddressOnProfileAddressExtra(editAddressView.getActivity());
                editAddressView.goBack();
                return;
            }
            if (updateAccountEvent.isInvalidBillingAddress()) {
                EditAddressView editAddressView2 = this.view;
                if (editAddressView2 != null) {
                    editAddressView2.showInvalidAddressBanner();
                    return;
                }
                return;
            }
            if (updateAccountEvent.isInvalidValueFilthy()) {
                i = R.string.banner_invalid_value_filthy;
            } else {
                int i2 = R.string.profile_contact_update_failed;
                EditAddressModel editAddressModel = this.model;
                Activity activity = editAddressView.getActivity();
                ResortItem resortItem = editAddressModel.getResortItem(activity != null ? activity.getIntent() : null);
                if (resortItem == null || (reservationNumber = resortItem.getReservationNumber()) == null) {
                    EditAddressModel editAddressModel2 = this.model;
                    Activity activity2 = editAddressView.getActivity();
                    reservationNumber = editAddressModel2.getReservationNumber(activity2 != null ? activity2.getIntent() : null);
                }
                this.model.trackOLCIError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E4, reservationNumber);
                i = i2;
            }
            editAddressView.showErrorBanner(i);
        }
    }

    public final void register(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.register(this);
    }

    public final void setView(@Nullable EditAddressView view) {
        this.view = view;
    }

    public final void startNetworkMonitoring() {
        this.model.startNetworkMonitoring();
    }

    public final void stopNetworkMonitoring() {
        this.model.stopNetworkMonitoring();
    }

    public final void trackAddressSaveToProfileButton() {
        EditAddressModel editAddressModel = this.model;
        EditAddressView editAddressView = this.view;
        editAddressModel.trackAddressSaveToProfileButton(editAddressView != null ? editAddressView.getActivity() : null);
    }

    public final void trackEditAddressBackButton() {
        EditAddressModel editAddressModel = this.model;
        EditAddressView editAddressView = this.view;
        editAddressModel.trackEditAddressBackButton(editAddressView != null ? editAddressView.getActivity() : null);
    }

    public final void trackEditAddressContinueButton(@Nullable String postalCode, @Nullable String stateOrProvince) {
        EditAddressModel editAddressModel = this.model;
        EditAddressView editAddressView = this.view;
        editAddressModel.trackEditAddressContinueButton(postalCode, stateOrProvince, editAddressView != null ? editAddressView.getActivity() : null);
    }

    public final void trackEditAddressDismissButton() {
        EditAddressModel editAddressModel = this.model;
        EditAddressView editAddressView = this.view;
        editAddressModel.trackEditAddressDismissButton(editAddressView != null ? editAddressView.getActivity() : null);
    }

    public final void unregister(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.unregister(this);
    }

    public final void updateAddress(@Nullable Address billingAddress) {
        updateAddressWithoutSavingToProfile(billingAddress);
    }

    public final void updateAddressWithoutSavingToProfile(@Nullable Address billingAddress) {
        EditAddressModel editAddressModel = this.model;
        EditAddressView editAddressView = this.view;
        editAddressModel.saveAddress(billingAddress, editAddressView != null ? editAddressView.getActivity() : null);
        EditAddressView editAddressView2 = this.view;
        if (editAddressView2 != null) {
            editAddressView2.goBack();
        }
    }

    public final void validateFields(@Nullable OlciAddressFormView billingAddressFormView, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EditAddressView editAddressView = this.view;
        if (editAddressView != null) {
            if (!wasInformationChanged(billingAddressFormView) && !isRequiredScreen()) {
                if (getFieldsWithErrors(billingAddressFormView).isEmpty()) {
                    editAddressView.enableSaveButton();
                    return;
                } else {
                    editAddressView.disableSaveButton();
                    return;
                }
            }
            List<AbstractFloatLabelTextField> fieldsWithErrors = getFieldsWithErrors(billingAddressFormView);
            boolean zIsEmpty = fieldsWithErrors.isEmpty();
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
            for (AbstractFloatLabelTextField abstractFloatLabelTextField : fieldsWithErrors) {
                dVar.k(com.disney.wdpro.profile_ui.R.string.accessibility_alert_prefix);
                dVar.f(abstractFloatLabelTextField.getErrorMessage());
            }
            if (zIsEmpty) {
                editAddressView.enableSaveButton();
                return;
            }
            String string = dVar.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            editAddressView.disableSaveButtonWithAccessibilityError(string);
        }
    }
}
