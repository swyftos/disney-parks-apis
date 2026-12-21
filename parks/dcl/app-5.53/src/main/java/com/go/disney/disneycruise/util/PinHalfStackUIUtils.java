package com.go.disney.disneycruise.util;

import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewRM;
import com.go.disney.disneycruise.common.adapter.LabelViewRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.PurchasePinViewRM;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.LabelModel;
import com.go.disney.disneycruise.common.model.PurchasePinModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.items.HeaderHalfStackItem;
import com.go.disney.disneycruise.pinentry.model.PinHalfStackData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PinHalfStackUIUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002JJ\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J,\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\b¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/util/PinHalfStackUIUtils;", "", "<init>", "()V", "getConfirmPinHeaderRMs", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "title", "", "titleContentDescription", "getConfirmPinContentRMs", "description", "descriptionAccessibility", "pinPlaceHolder", "pinContentDescription", "helpButton", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "helpContentDescription", "getConfirmPinFooterRMs", "cancelButton", "confirmButton", "isConfirmEnabled", "", "getHalfStackDto", "Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "pinHalfStackData", "Lcom/go/disney/disneycruise/pinentry/model/PinHalfStackData;", "isValidPinEntered", "pinEntered", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PinHalfStackUIUtils {
    public static final PinHalfStackUIUtils INSTANCE = new PinHalfStackUIUtils();

    private PinHalfStackUIUtils() {
    }

    private final List<RecyclerViewType> getConfirmPinHeaderRMs(String title, String titleContentDescription) {
        List<RecyclerViewType> listListOf;
        return (title == null || (listListOf = CollectionsKt.listOf(new HeaderHalfStackItem(title, titleContentDescription))) == null) ? CollectionsKt.emptyList() : listListOf;
    }

    private final List<RecyclerViewType> getConfirmPinContentRMs(String description, String descriptionAccessibility, String pinPlaceHolder, String pinContentDescription, AssemblyButtonModel helpButton, String helpContentDescription) {
        int i = R.dimen.margin_xlarge;
        return CollectionsKt.listOf(new RecyclerViewType[]{new LabelViewRM(new LabelModel(description, null, Integer.valueOf(R$style.Polaris_TextAvenir_E_5_N), null, Integer.valueOf(i), Integer.valueOf(i), null, null, null, null, null, null, descriptionAccessibility, null, null, 28618, null)), new PurchasePinViewRM(new PurchasePinModel(pinPlaceHolder, helpButton != null ? helpButton.getLabel() : null, null, null, null, null, pinContentDescription, helpContentDescription, null, null, Integer.valueOf(R.dimen.margin_xlarge), 828, null), null, helpButton, 2, null), new ListItemDividerRM(true, Integer.valueOf(R$color.polaris_chrome_grey), null, null, null, 28, null)});
    }

    static /* synthetic */ List getConfirmPinFooterRMs$default(PinHalfStackUIUtils pinHalfStackUIUtils, AssemblyButtonModel assemblyButtonModel, AssemblyButtonModel assemblyButtonModel2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return pinHalfStackUIUtils.getConfirmPinFooterRMs(assemblyButtonModel, assemblyButtonModel2, z);
    }

    private final List<RecyclerViewType> getConfirmPinFooterRMs(AssemblyButtonModel cancelButton, AssemblyButtonModel confirmButton, boolean isConfirmEnabled) {
        return CollectionsKt.listOf(new RecyclerViewType[]{new BlankSpaceDelegate.Dimension(Integer.valueOf(R.dimen.margin_normal), null, 2, null), new ButtonsLayoutViewRM(CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(cancelButton != null ? cancelButton.getLabel() : null, RoundedButtonTheme.PRIMARY, null, false, null, cancelButton != null ? cancelButton.getAlt() : null, Integer.valueOf(R.dimen.margin_normal), Integer.valueOf(R.dimen.margin_xsmall), cancelButton, null, Integer.valueOf(R$id.pin_auth_cancel), 540, null), new RoundedButtonModel(confirmButton != null ? confirmButton.getLabel() : null, RoundedButtonTheme.SECONDARY, null, isConfirmEnabled, null, confirmButton != null ? confirmButton.getAlt() : null, Integer.valueOf(R.dimen.margin_xsmall), Integer.valueOf(R.dimen.margin_normal), confirmButton, null, Integer.valueOf(R$id.pin_auth_done), 532, null)})), new BlankSpaceDelegate.Dimension(Integer.valueOf(R.dimen.margin_normal), null, 2, null)});
    }

    public final HalfStackDto getHalfStackDto(PinHalfStackData pinHalfStackData) {
        return new HalfStackDto(getConfirmPinHeaderRMs(pinHalfStackData != null ? pinHalfStackData.getTitle() : null, pinHalfStackData != null ? pinHalfStackData.getTitleContentDescription() : null), getConfirmPinContentRMs(pinHalfStackData != null ? pinHalfStackData.getDescription() : null, pinHalfStackData != null ? pinHalfStackData.getDescriptionAccessibility() : null, pinHalfStackData != null ? pinHalfStackData.getPinPlaceHolder() : null, pinHalfStackData != null ? pinHalfStackData.getPinContentDescription() : null, pinHalfStackData != null ? pinHalfStackData.getHelpButton() : null, pinHalfStackData != null ? pinHalfStackData.getHelpLinkContentDescription() : null), getConfirmPinFooterRMs$default(this, pinHalfStackData != null ? pinHalfStackData.getCancelButton() : null, pinHalfStackData != null ? pinHalfStackData.getConfirmButton() : null, false, 4, null));
    }

    public final boolean isValidPinEntered(String pinEntered) {
        int length;
        return pinEntered != null && 1 <= (length = pinEntered.length()) && length < 5;
    }
}
