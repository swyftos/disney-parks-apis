package com.disney.wdpro.eservices_ui.resort.config;

import android.content.Context;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.resort.detail.ResortReservationDetailFragment;
import com.disney.wdpro.eservices_ui.resort.detail.TabFragment;
import com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListFragment;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.facility.model.Facility;
import gp.j;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/ResortReservationTabs;", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "type", "Lgp/j$a;", "facet", "", "title", "<init>", "(Ljava/lang/String;ILcom/disney/wdpro/facility/model/Facility$FacilityDataType;Lgp/j$a;I)V", "Landroid/content/Context;", "context", "", "getTitle", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/detail/TabFragment;", "getTabFragment", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Lcom/disney/wdpro/eservices_ui/resort/detail/TabFragment;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getType", "()Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "Lgp/j$a;", "getFacet", "()Lgp/j$a;", "I", "MY_RESERVATION", "DINING_TAB", "GUEST_SERVICES_TAB", "RECREATION_TAB", "SHOPPING_TAB", "SPAS_TAB", "TOURS_TAB", "ENTERTAINMENT_TAB", "EVENTS_TAB", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ResortReservationTabs {
    MY_RESERVATION(null, null, R.string.my_reservation_tab),
    DINING_TAB(Facility.FacilityDataType.DINING, j.a.HIDE_TAB_DINING, R.string.dining_tab),
    GUEST_SERVICES_TAB(Facility.FacilityDataType.GUEST_SERVICES, j.a.HIDE_TAB_GUEST_SERVICES, R.string.guest_services_tab),
    RECREATION_TAB(Facility.FacilityDataType.RECREATION, j.a.HIDE_TAB_RECREATION, R.string.recreation_tab),
    SHOPPING_TAB(Facility.FacilityDataType.SHOPPING, j.a.HIDE_TAB_SHOPPING, R.string.shopping_tab),
    SPAS_TAB(Facility.FacilityDataType.SPAS, j.a.HIDE_TAB_SPAS, R.string.spas_tab),
    TOURS_TAB(Facility.FacilityDataType.TOURS, j.a.HIDE_TAB_TOURS, R.string.tours_tab),
    ENTERTAINMENT_TAB(Facility.FacilityDataType.ENTERTAINMENT, j.a.HIDE_TAB_ENTERTAINMENT, R.string.entertainment_tab),
    EVENTS_TAB(Facility.FacilityDataType.EVENTS, j.a.HIDE_TAB_EVENTS, R.string.events_tab);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @Nullable
    private final j.a facet;
    private final int title;

    @Nullable
    private final Facility.FacilityDataType type;

    ResortReservationTabs(Facility.FacilityDataType facilityDataType, j.a aVar, int i) {
        this.type = facilityDataType;
        this.facet = aVar;
        this.title = i;
    }

    @NotNull
    public static EnumEntries<ResortReservationTabs> getEntries() {
        return $ENTRIES;
    }

    @Nullable
    public final j.a getFacet() {
        return this.facet;
    }

    @NotNull
    public final TabFragment<?> getTabFragment(@Nullable ResortReservationModel resortReservationModel) {
        return this == MY_RESERVATION ? ResortReservationDetailFragment.INSTANCE.newInstance(resortReservationModel) : FacilitiesListFragment.INSTANCE.newInstance(this, resortReservationModel);
    }

    @NotNull
    public final String getTitle(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlueTextUtilKt.asEServicesGlueText(context.getString(this.title));
    }

    @Nullable
    public final Facility.FacilityDataType getType() {
        return this.type;
    }
}
