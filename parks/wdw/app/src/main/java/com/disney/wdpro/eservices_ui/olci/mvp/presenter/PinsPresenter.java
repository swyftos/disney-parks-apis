package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortPinSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.SetPinSection;
import com.disney.wdpro.eservices_ui.olci.manager.AvatarManager;
import com.disney.wdpro.eservices_ui.olci.mvp.model.PinsModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.PinInnerItem;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J0\u0010\u0014\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J&\u0010\u0016\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0012J0\u0010\u0019\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0012J\b\u0010\u001a\u001a\u00020\fH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\fH\u0012J\u0012\u0010\u001f\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010 \u001a\u00020\fH\u0016J \u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0012J0\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0016J\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\f2\u0006\u0010*\u001a\u00020+H\u0016J&\u0010\u000b\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u000200H\u0017J\b\u00101\u001a\u00020\fH\u0012J\b\u00102\u001a\u00020\fH\u0016J\u001c\u00103\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010\u000e2\b\u00105\u001a\u0004\u0018\u00010#H\u0016J\u001c\u00106\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010\u000e2\b\u00105\u001a\u0004\u0018\u00010#H\u0016J\b\u00107\u001a\u00020\fH\u0016J\b\u00108\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/PinsPresenter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter$ValidatorListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter$OnPinChangedListener;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/PinsModel;", "adapter", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/PinsModel;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter;)V", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/PinsView;", "validatePinEntry", "", "item", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/PinInnerItem;", "pinEntry", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "confirmPinEntry", "setPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;", "validateConfirmPinEntry", "validateSaveButton", "isPinEntryValid", "", "target", "validatePinsEntry", "validateFormData", "onUseForEveryoneCheckboxChanged", "isChecked", "", "updatePins", "setView", "loadData", "addPins", "itemHeaderTitle", "", "yourPinHeaderTitle", "guestPinHeaderTitle", "addPinsWhen", "position", "it", "register", "bus", "Lcom/squareup/otto/StickyEventBus;", "unregister", "textField", "onFetchGuestsAvatars", MMEConstants.CUSTOM_INFO_LOG, "Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager$AvatarEvent;", "updateAvatars", "savePinsAndReturn", "updatePinField", "pin", "pinText", "updateConfirmPinField", "trackPinsBackButton", "trackPinsDismissButton", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPinsPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinsPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/PinsPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1869#2,2:306\n1869#2,2:308\n1869#2,2:310\n1#3:312\n*S KotlinDebug\n*F\n+ 1 PinsPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/PinsPresenter\n*L\n123#1:306,2\n167#1:308,2\n254#1:310,2\n*E\n"})
public class PinsPresenter implements PinsAdapter.ValidatorListener, PinsAdapter.OnPinChangedListener {
    public static final int FIELD_EMPTY = -1;
    public static final int FIELD_WITHOUT_ERRORS = 1;
    public static final int FIELD_WITH_ERRORS = 2;

    @NotNull
    private final PinsAdapter adapter;

    @NotNull
    private final PinsModel model;

    @Nullable
    private PinsView view;
    public static final int $stable = 8;

    @Inject
    public PinsPresenter(@NotNull PinsModel pinsModel, @NotNull PinsAdapter pinsAdapter) {
        Intrinsics.checkNotNullParameter(pinsModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(pinsAdapter, "adapter");
        this.model = pinsModel;
        this.adapter = pinsAdapter;
    }

    private void addPins(String itemHeaderTitle, String yourPinHeaderTitle, String guestPinHeaderTitle) {
        PinsPresenter pinsPresenter;
        String str;
        String str2;
        String str3;
        PinsView pinsView = this.view;
        if (pinsView != null) {
            IntIterator it = CollectionsKt.getIndices(this.adapter.getPinItemsList()).iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                if (this.adapter.isPinSection(iNextInt)) {
                    pinsView.addView(this.adapter.getPinSection(iNextInt), iNextInt);
                    pinsPresenter = this;
                    str = itemHeaderTitle;
                    str2 = yourPinHeaderTitle;
                    str3 = guestPinHeaderTitle;
                } else {
                    pinsPresenter = this;
                    str = itemHeaderTitle;
                    str2 = yourPinHeaderTitle;
                    str3 = guestPinHeaderTitle;
                    pinsPresenter.addPinsWhen(iNextInt, pinsView, str, str2, str3);
                }
                this = pinsPresenter;
                itemHeaderTitle = str;
                yourPinHeaderTitle = str2;
                guestPinHeaderTitle = str3;
            }
        }
    }

    private int isPinEntryValid(PinInnerItem item, FloatLabelTextField target, SetPinSection setPinSection) {
        if (this.view == null) {
            return -1;
        }
        int iValidatePinEntry = validatePinEntry(target, item, setPinSection);
        if (iValidatePinEntry != 1) {
            if (item != null) {
                item.setPin(null);
            }
            validateFormData();
        }
        return iValidatePinEntry;
    }

    private void updateAvatars() {
        PinsView pinsView = this.view;
        if (pinsView != null) {
            IntIterator it = CollectionsKt.getIndices(this.adapter.getPinItemsList()).iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                if (this.adapter.isPinSection(iNextInt)) {
                    pinsView.updateAvatarUrl(this.adapter.getPinItemsList().get(iNextInt).getProfilePictureUrl(), iNextInt);
                }
            }
        }
    }

    private void updatePins() {
        PinsView pinsView = this.view;
        if (pinsView != null) {
            IntIterator it = CollectionsKt.getIndices(this.adapter.getPinItemsList()).iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                if (this.model.shouldEditPin(iNextInt) && this.adapter.isPinSection(iNextInt)) {
                    pinsView.removeView(iNextInt);
                    pinsView.addView(this.adapter.getPinSection(iNextInt), iNextInt);
                }
            }
        }
    }

    private void validatePinsEntry(PinInnerItem item, FloatLabelTextField pinEntry, FloatLabelTextField confirmPinEntry, SetPinSection setPinSection) {
        String text;
        PinsView pinsView = this.view;
        if (pinsView != null) {
            if (this.model.doPinsMatch(pinEntry != null ? pinEntry.getText() : null, confirmPinEntry != null ? confirmPinEntry.getText() : null)) {
                pinsView.removeError(confirmPinEntry);
                if (item != null) {
                    item.setPin(confirmPinEntry != null ? confirmPinEntry.getText() : null);
                }
                validateFormData();
                return;
            }
            if (item != null) {
                item.setPin(null);
            }
            if (confirmPinEntry != null && (text = confirmPinEntry.getText()) != null && text.length() > 0) {
                pinsView.showError(confirmPinEntry, setPinSection != null ? setPinSection.getPinMissMatch() : null);
                if (item != null) {
                    item.setConfirmPinError(2);
                }
                if (item != null) {
                    item.setConfirmPinErrorText(setPinSection != null ? setPinSection.getPinMissMatch() : null);
                }
            }
            validateFormData();
        }
    }

    public void addPinsWhen(int position, @NotNull PinsView it, @NotNull String itemHeaderTitle, @NotNull String yourPinHeaderTitle, @NotNull String guestPinHeaderTitle) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(itemHeaderTitle, "itemHeaderTitle");
        Intrinsics.checkNotNullParameter(yourPinHeaderTitle, "yourPinHeaderTitle");
        Intrinsics.checkNotNullParameter(guestPinHeaderTitle, "guestPinHeaderTitle");
        int headerResourceId = this.adapter.getHeaderResourceId(position);
        int type = this.adapter.getPinItemsList().get(position).getType();
        if (type == 2) {
            it.addViewHeader(headerResourceId, itemHeaderTitle);
        } else if (type != 33) {
            it.addViewGuestPinHeader(headerResourceId, guestPinHeaderTitle);
        } else {
            it.addViewYourPinHeader(headerResourceId, yourPinHeaderTitle);
        }
    }

    public void loadData() {
        SetPinSection setPinSection;
        ResortPinSection resortPinSection;
        CommonContent commonContent;
        PinsView pinsView = this.view;
        if (pinsView != null) {
            Activity activity = pinsView.getActivity();
            CheckInStaticContent olciStaticContent = this.model.getOlciStaticContent(activity);
            if (olciStaticContent == null || (setPinSection = olciStaticContent.getSetPinSection()) == null) {
                setPinSection = new SetPinSection(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
            }
            if (olciStaticContent == null || (resortPinSection = olciStaticContent.getResortPinSection()) == null) {
                resortPinSection = new ResortPinSection(null, null, null, null, null, null, 63, null);
            }
            if (olciStaticContent == null || (commonContent = olciStaticContent.getCommonContent()) == null) {
                commonContent = new CommonContent(null, null, null, null, 15, null);
            }
            pinsView.setTitleAndContentDescription(resortPinSection.getTitle(), resortPinSection.getTitleAccessibility());
            pinsView.setSaveButtonText(commonContent.getSaveLabel());
            this.adapter.setItemsList(this.model.getPinItems(activity));
            this.adapter.setPinSection(setPinSection);
            addPins(resortPinSection.getDescription(), setPinSection.getYourPin(), setPinSection.getManagePin());
            this.model.fetchGuestsAvatars(activity);
            this.model.trackStatePinsScreen(activity);
        }
    }

    @Subscribe
    public void onFetchGuestsAvatars(@NotNull AvatarManager.AvatarEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (this.view != null) {
            if (!event.isSuccess()) {
                event.getThrowable();
                return;
            }
            PinsModel pinsModel = this.model;
            List<PinInnerItem> pinItemsList = this.adapter.getPinItemsList();
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            pinsModel.setGuestsAvatars(pinItemsList, (HashMap) payload);
            updateAvatars();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter.ValidatorListener
    public void onUseForEveryoneCheckboxChanged(boolean isChecked) {
        if (this.view != null) {
            this.model.updateUseForEveryoneStatus(this.adapter.getPinItemsList(), isChecked);
            this.model.updateGuestsType(this.adapter.getPinItemsList(), isChecked);
            updatePins();
            validateSaveButton();
        }
    }

    public void register(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.register(this);
    }

    public void savePinsAndReturn() {
        Activity activity;
        PinsView pinsView = this.view;
        if (pinsView == null || (activity = pinsView.getActivity()) == null) {
            return;
        }
        this.model.savePins(activity, this.adapter.getPinItemsList());
        PinsModel pinsModel = this.model;
        pinsModel.trackPinsSaveButton(pinsModel.isUsingSamePinForEveryone(this.adapter.getPinItemsList()), this.model.getGuestsWithoutAPinCount(this.adapter.getPinItemsList()), activity);
        pinsView.goBack();
    }

    public void setView(@Nullable PinsView view) {
        this.view = view;
        if (view == null) {
            this.adapter.setListeners(null, null);
        } else {
            this.adapter.setListeners(this, this);
        }
    }

    public void trackPinsBackButton() {
        Activity activity;
        PinsView pinsView = this.view;
        if (pinsView == null || (activity = pinsView.getActivity()) == null) {
            return;
        }
        this.model.trackPinsBackButton(activity);
    }

    public void trackPinsDismissButton() {
        Activity activity;
        PinsView pinsView = this.view;
        if (pinsView == null || (activity = pinsView.getActivity()) == null) {
            return;
        }
        this.model.trackPinsDismissButton(activity);
    }

    public void unregister(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.unregister(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter.OnPinChangedListener
    public void updateConfirmPinField(@Nullable PinInnerItem pin, @Nullable String pinText) {
        if (this.view != null) {
            this.model.updateConfirmPin(this.adapter.getPinItemsList(), pin, pinText);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter.OnPinChangedListener
    public void updatePinField(@Nullable PinInnerItem pin, @Nullable String pinText) {
        this.model.updatePin(this.adapter.getPinItemsList(), pin, pinText);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter.ValidatorListener
    public void validateConfirmPinEntry(@Nullable PinInnerItem item, @Nullable FloatLabelTextField pinEntry, @Nullable FloatLabelTextField confirmPinEntry, @Nullable SetPinSection setPinSection) {
        if (item != null) {
            item.setConfirmPinError(isPinEntryValid(item, confirmPinEntry, setPinSection));
        }
        if (item == null || item.getConfirmPinError() != 1) {
            return;
        }
        validatePinsEntry(item, pinEntry, confirmPinEntry, setPinSection);
    }

    public void validateFormData() {
        PinsView pinsView = this.view;
        if (pinsView != null) {
            if (!this.model.validateFormData(this.adapter.getPinItemsList())) {
                pinsView.changeSaveButtonState(false);
            } else {
                pinsView.changeSaveButtonState(true);
                pinsView.moveFocusToSaveButton();
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter.ValidatorListener
    public void validatePinEntry(@Nullable PinInnerItem item, @Nullable FloatLabelTextField pinEntry, @Nullable FloatLabelTextField confirmPinEntry, @Nullable SetPinSection setPinSection) {
        if (item != null) {
            item.setPinError(isPinEntryValid(item, pinEntry, setPinSection));
        }
        if (item == null || item.getPinError() != 1) {
            return;
        }
        validatePinsEntry(item, pinEntry, confirmPinEntry, setPinSection);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter.ValidatorListener
    public void validateSaveButton() {
        PinsView pinsView = this.view;
        if (pinsView != null) {
            pinsView.changeSaveButtonState(this.model.validateSaveButton(this.adapter.getPinItemsList()));
        }
    }

    public int validatePinEntry(@Nullable FloatLabelTextField textField, @Nullable PinInnerItem item, @Nullable SetPinSection setPinSection) {
        String text = textField != null ? textField.getText() : null;
        if (this.view == null || text == null || text.length() == 0) {
            return -1;
        }
        if (!this.model.isValidLength(text) && text != null && text.length() != 0) {
            PinsView pinsView = this.view;
            if (pinsView != null) {
                pinsView.showError(textField, setPinSection != null ? setPinSection.getPinError() : null);
            }
            if (item != null) {
                item.setPinErrorText(setPinSection != null ? setPinSection.getPinError() : null);
            }
            return 2;
        }
        if (this.model.isRepeatingNumber(text) && text != null && text.length() != 0) {
            PinsView pinsView2 = this.view;
            if (pinsView2 != null) {
                pinsView2.showError(textField, setPinSection != null ? setPinSection.getPinNumberError() : null);
            }
            if (item != null) {
                item.setPinErrorText(setPinSection != null ? setPinSection.getPinNumberError() : null);
            }
            return 2;
        }
        if (!this.model.isSequential(text) || text == null || text.length() == 0) {
            return 1;
        }
        PinsView pinsView3 = this.view;
        if (pinsView3 != null) {
            pinsView3.showError(textField, setPinSection != null ? setPinSection.getPinNumberSequentialError() : null);
        }
        if (item != null) {
            item.setPinErrorText(setPinSection != null ? setPinSection.getPinNumberSequentialError() : null);
        }
        return 2;
    }
}
