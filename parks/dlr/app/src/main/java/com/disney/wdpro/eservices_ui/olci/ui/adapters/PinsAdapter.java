package com.disney.wdpro.eservices_ui.olci.ui.adapters;

import android.content.Context;
import android.view.View;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.SetPinSection;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.PinInnerItem;
import com.disney.wdpro.eservices_ui.olci.ui.views.PinEstablishedSection;
import com.disney.wdpro.eservices_ui.olci.ui.views.PinNotEstablishedSection;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;
import com.disney.wdpro.support.input.FloatLabelTextField;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u0000 $2\u00020\u0001:\u0003\"#$B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0016J\u0012\u0010\f\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0012J\u001c\u0010\u001a\u001a\u00020\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0092\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter;", "", "context", "Landroid/content/Context;", "olciAccessibilityUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAccessibilityUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAccessibilityUtils;)V", "itemsList", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/PinInnerItem;", "Lkotlin/collections/ArrayList;", "setPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;", "validatorListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter$ValidatorListener;", "onPinChangedListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter$OnPinChangedListener;", "pinItemsList", "", "getPinItemsList", "()Ljava/util/List;", "setItemsList", "", "items", "addHeader", "setListeners", "getPinSection", "Landroid/view/View;", "position", "", "isPinSection", "", "getHeaderResourceId", "ValidatorListener", "OnPinChangedListener", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PinsAdapter {
    public static final int ITEM_GUEST_PIN_HEADER = 44;
    public static final int ITEM_HEADER = 2;
    public static final int ITEM_PIN_ESTABLISHED = 1;
    public static final int ITEM_PIN_NOT_ESTABLISHED = 0;
    public static final int ITEM_YOUR_PIN_HEADER = 33;

    @NotNull
    private final Context context;

    @NotNull
    private final ArrayList<PinInnerItem> itemsList;

    @NotNull
    private final OlciAccessibilityUtils olciAccessibilityUtils;

    @Nullable
    private OnPinChangedListener onPinChangedListener;

    @Nullable
    private SetPinSection setPinSection;

    @Nullable
    private ValidatorListener validatorListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter$OnPinChangedListener;", "", "updatePinField", "", "pin", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/PinInnerItem;", "pinText", "", "updateConfirmPinField", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPinChangedListener {
        void updateConfirmPinField(@Nullable PinInnerItem pin, @Nullable String pinText);

        void updatePinField(@Nullable PinInnerItem pin, @Nullable String pinText);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&J0\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/PinsAdapter$ValidatorListener;", "", "validatePinEntry", "", "item", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/PinInnerItem;", "pinEntry", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "confirmPinEntry", "setPinSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SetPinSection;", "validateConfirmPinEntry", "validateSaveButton", "onUseForEveryoneCheckboxChanged", "isChecked", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ValidatorListener {
        void onUseForEveryoneCheckboxChanged(boolean isChecked);

        void validateConfirmPinEntry(@Nullable PinInnerItem item, @Nullable FloatLabelTextField pinEntry, @Nullable FloatLabelTextField confirmPinEntry, @Nullable SetPinSection setPinSection);

        void validatePinEntry(@Nullable PinInnerItem item, @Nullable FloatLabelTextField pinEntry, @Nullable FloatLabelTextField confirmPinEntry, @Nullable SetPinSection setPinSection);

        void validateSaveButton();
    }

    @Inject
    public PinsAdapter(@NotNull Context context, @NotNull OlciAccessibilityUtils olciAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(olciAccessibilityUtils, "olciAccessibilityUtils");
        this.context = context;
        this.olciAccessibilityUtils = olciAccessibilityUtils;
        this.itemsList = new ArrayList<>();
    }

    private void addHeader() {
        this.itemsList.add(new PinInnerItem(2));
    }

    public int getHeaderResourceId(int position) {
        int type = this.itemsList.get(position).getType();
        if (type == 2) {
            return R.layout.item_pins_header;
        }
        if (type == 33) {
            return R.layout.item_section_your_pin_header;
        }
        if (type != 44) {
            return 0;
        }
        return R.layout.item_section_guests_header;
    }

    @NotNull
    public List<PinInnerItem> getPinItemsList() {
        return this.itemsList;
    }

    @Nullable
    public View getPinSection(int position) {
        PinInnerItem pinInnerItem = this.itemsList.get(position);
        Intrinsics.checkNotNullExpressionValue(pinInnerItem, "get(...)");
        PinInnerItem pinInnerItem2 = pinInnerItem;
        int type = pinInnerItem2.getType();
        if (type == 0) {
            PinNotEstablishedSection pinNotEstablishedSection = new PinNotEstablishedSection(this.context, this.olciAccessibilityUtils, this.validatorListener, this.onPinChangedListener);
            pinNotEstablishedSection.setData(pinInnerItem2);
            pinNotEstablishedSection.setPinContent(this.setPinSection);
            return pinNotEstablishedSection;
        }
        if (type != 1) {
            return null;
        }
        PinEstablishedSection pinEstablishedSection = new PinEstablishedSection(this.context);
        pinEstablishedSection.setData(pinInnerItem2);
        pinEstablishedSection.setPinContent(this.setPinSection);
        return pinEstablishedSection;
    }

    public boolean isPinSection(int position) {
        PinInnerItem pinInnerItem = this.itemsList.get(position);
        Intrinsics.checkNotNullExpressionValue(pinInnerItem, "get(...)");
        return pinInnerItem.isPinSection();
    }

    public void setItemsList(@Nullable List<PinInnerItem> items) {
        this.itemsList.clear();
        addHeader();
        ArrayList<PinInnerItem> arrayList = this.itemsList;
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        arrayList.addAll(items);
    }

    public void setListeners(@Nullable ValidatorListener validatorListener, @Nullable OnPinChangedListener onPinChangedListener) {
        this.validatorListener = validatorListener;
        this.onPinChangedListener = onPinChangedListener;
    }

    public void setPinSection(@Nullable SetPinSection setPinSection) {
        this.setPinSection = setPinSection;
    }
}
