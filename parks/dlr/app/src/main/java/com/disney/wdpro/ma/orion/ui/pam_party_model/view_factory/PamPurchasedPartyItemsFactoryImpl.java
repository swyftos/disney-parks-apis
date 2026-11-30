package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.PamPurchasedPartyModalScreenContent;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyItemsFactoryImpl;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyItemsFactory;", "bookedStatusViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyBookedStatusViewTypeProvider;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyBookedStatusViewTypeProvider;)V", "getShowPartyGuestHeading", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "guestHeading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getShowPartyGuestItems", "", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "showPartyGuests", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedPartyItemsFactoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedPartyItemsFactoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyItemsFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1869#2,2:34\n*S KotlinDebug\n*F\n+ 1 PamPurchasedPartyItemsFactoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyItemsFactoryImpl\n*L\n24#1:34,2\n*E\n"})
public final class PamPurchasedPartyItemsFactoryImpl implements PamPurchasedPartyItemsFactory {
    public static final int $stable = 0;

    @NotNull
    private final PamPurchasedPartyBookedStatusViewTypeProvider bookedStatusViewTypeProvider;

    @Inject
    public PamPurchasedPartyItemsFactoryImpl(@NotNull PamPurchasedPartyBookedStatusViewTypeProvider pamPurchasedPartyBookedStatusViewTypeProvider) {
        Intrinsics.checkNotNullParameter(pamPurchasedPartyBookedStatusViewTypeProvider, "bookedStatusViewTypeProvider");
        this.bookedStatusViewTypeProvider = pamPurchasedPartyBookedStatusViewTypeProvider;
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory.PamPurchasedPartyItemsFactory
    @NotNull
    public MADiffUtilAdapterItem getShowPartyGuestHeading(@NotNull TextWithAccessibility guestHeading) {
        Intrinsics.checkNotNullParameter(guestHeading, "guestHeading");
        return this.bookedStatusViewTypeProvider.getShowPartyGuestHeadingViewType(guestHeading);
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory.PamPurchasedPartyItemsFactory
    @NotNull
    public List<MADiffUtilAdapterItem> getShowPartyGuestItems(@NotNull PamPurchasedPartyModalScreenContent content, @Nullable List<ShowPartyGuests> showPartyGuests) {
        Intrinsics.checkNotNullParameter(content, "content");
        ArrayList arrayList = new ArrayList();
        if (showPartyGuests != null && (!showPartyGuests.isEmpty())) {
            Iterator<T> it = showPartyGuests.iterator();
            while (it.hasNext()) {
                arrayList.add(this.bookedStatusViewTypeProvider.getShowPartyGuestViewType((ShowPartyGuests) it.next()));
            }
        }
        return arrayList;
    }
}
