package com.disney.wdpro.eservices_ui.resort.mvp.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.resort.config.ResortReservationTabs;
import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.eservices_ui.resort.dto.DTRError;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.facilityui.manager.k;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.s;
import gp.j;
import gp.v;
import gp.x;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0001`B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010#8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010,\u001a\u0004\u0018\u00010+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u00101\u001a\u0004\u0018\u0001008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R)\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u0017058\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R!\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010?\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\"\u0010B\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010@\u001a\u0004\bB\u0010A\"\u0004\bC\u0010\"R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00148\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010DR$\u0010F\u001a\u0004\u0018\u00010E8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0017\u0010L\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bL\u0010@\u001a\u0004\bL\u0010AR\u0017\u0010M\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bM\u0010AR\u0017\u0010N\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bN\u0010@\u001a\u0004\bO\u0010AR\"\u0010P\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010@\u001a\u0004\bP\u0010A\"\u0004\bQ\u0010\"R(\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010<\u001a\u0004\bS\u0010>\"\u0004\bT\u0010\u001cR\u001c\u0010Z\u001a\u0004\u0018\u00010U8VX\u0096\u0004¢\u0006\f\u0012\u0004\bX\u0010Y\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010AR\u0014\u0010\\\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010AR\u0014\u0010]\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010AR\u0014\u0010_\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\t¨\u0006a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;)V", "", "getViewType", "()I", "Lgp/x;", "getFinderItem", "()Lgp/x;", "Lgp/j$a;", "facetCategoryTypes", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "", "isFacetPresent", "(Lgp/j$a;Lcom/disney/wdpro/facilityui/manager/k;)Z", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "getDTRDetails", "()Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "", "Lcom/disney/wdpro/eservices_ui/resort/config/ResortReservationTabs;", "tabs", "", "updateAvailableTabs", "(Ljava/util/List;)V", "dtrDetails", "updateDTR", "(Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;)V", SelfEncodeAnalyticsUtils.IS_ELIGIBLE, "updateSelfEncodeEligibility", "(Z)V", "Lgp/v;", "finderItem", "Lgp/v;", "Lcom/disney/wdpro/facility/model/Address;", "resortAddress", "Lcom/disney/wdpro/facility/model/Address;", "getResortAddress", "()Lcom/disney/wdpro/facility/model/Address;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "reservation", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getReservation", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "getRoomDetails", "()Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "partyMembers", "Ljava/util/Map;", "getPartyMembers", "()Ljava/util/Map;", "buildingLocations", "Ljava/util/List;", "getBuildingLocations", "()Ljava/util/List;", "isAdult", "Z", "()Z", "isWaitingRoomServiceResponse", "setWaitingRoomServiceResponse", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", "dtrError", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", "getDtrError", "()Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", "setDtrError", "(Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;)V", "isDTRToggleON", "isCheckOutToggleON", "shouldShowViewAll", "getShouldShowViewAll", "isSelfEncodeEligible", "setSelfEncodeEligible", "availableTabs", "getAvailableTabs", "setAvailableTabs", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "getAccommodation", "()Lcom/disney/wdpro/service/model/resort/Accommodation;", "getAccommodation$annotations", "()V", "accommodation", "isResortIsDisneyOwned", "isDTREnable", "isDTRWelcomeMomentActive", "getNumberOfRooms", "numberOfRooms", "Builder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortReservationModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortReservationModel.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1869#2,2:194\n1869#2,2:196\n295#2,2:198\n*S KotlinDebug\n*F\n+ 1 ResortReservationModel.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel\n*L\n55#1:194,2\n68#1:196,2\n98#1:198,2\n*E\n"})
public class ResortReservationModel implements Serializable, g {

    @NotNull
    private List<? extends ResortReservationTabs> availableTabs;

    @Nullable
    private final List<x> buildingLocations;

    @Nullable
    private DTRDetails dtrDetails;

    @Nullable
    private DTRError dtrError;

    @Nullable
    private final v finderItem;
    private final boolean isAdult;
    private final boolean isCheckOutToggleON;
    private final boolean isDTRToggleON;
    private boolean isSelfEncodeEligible;
    private boolean isWaitingRoomServiceResponse;

    @NotNull
    private final Map<Integer, List<TravelPartyMember>> partyMembers;

    @Nullable
    private final ResortItem reservation;

    @Nullable
    private final Address resortAddress;

    @Nullable
    private final RoomDetails roomDetails;
    private final boolean shouldShowViewAll;

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00002\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\t¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\u0000¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b\n\u00106R(\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u00107\u001a\u0004\u0018\u00010\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u00108\u001a\u0004\b9\u0010:R(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u00107\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\b<\u0010=R(\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u00107\u001a\u0004\u0018\u00010\u001c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010>\u001a\u0004\b?\u0010@R(\u0010!\u001a\u0004\u0018\u00010 2\b\u00107\u001a\u0004\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\bB\u0010CR8\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00062\u0010\u00107\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010D\u001a\u0004\bE\u0010FR(\u0010G\u001a\u0004\u0018\u00010$2\b\u00107\u001a\u0004\u0018\u00010$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR$\u0010(\u001a\u00020\t2\u0006\u00107\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\bK\u00106R(\u0010M\u001a\u0004\u0018\u00010L2\b\u00107\u001a\u0004\u0018\u00010L8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR$\u0010+\u001a\u00020\t2\u0006\u00107\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u00105\u001a\u0004\bQ\u00106R$\u0010R\u001a\u00020\t2\u0006\u00107\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bR\u00105\u001a\u0004\bS\u00106¨\u0006T"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "partyMembers", "", "isAdult", "<init>", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/util/Map;Z)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "build", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "Lcom/disney/wdpro/facility/model/Address;", "resortAddress", "withResortAddress", "(Lcom/disney/wdpro/facility/model/Address;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "Lgp/v;", "finderItem", "withFinderItem", "(Lgp/v;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "Lgp/x;", "buildingLocations", "withBuildingLocations", "(Ljava/util/List;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "withRoomDetails", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "dtrDetails", "withDTRDetails", "(Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", ResortConfigurationModel.ERROR_KEY, "withDTRError", "(Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "dtrToggleON", "withDTRToggleON", "(Z)Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "checkOutToggleON", "withCheckOutToggleON", "withViewAll", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel$Builder;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "Ljava/util/Map;", "getPartyMembers", "()Ljava/util/Map;", "Z", "()Z", "value", "Lgp/v;", "getFinderItem", "()Lgp/v;", "Lcom/disney/wdpro/facility/model/Address;", "getResortAddress", "()Lcom/disney/wdpro/facility/model/Address;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "getRoomDetails", "()Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "getDtrDetails", "()Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "Ljava/util/List;", "getBuildingLocations", "()Ljava/util/List;", "dtrError", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", "getDtrError", "()Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", "getDtrToggleON", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/k;", "getFacetCategoryConfig", "()Lcom/disney/wdpro/facilityui/manager/k;", "getCheckOutToggleON", "shouldShowViewAll", "getShouldShowViewAll", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder implements Serializable {

        @Nullable
        private List<? extends x> buildingLocations;
        private boolean checkOutToggleON;

        @Nullable
        private DTRDetails dtrDetails;

        @Nullable
        private DTRError dtrError;
        private boolean dtrToggleON;

        @Nullable
        private k facetCategoryConfig;

        @Nullable
        private v finderItem;
        private final boolean isAdult;

        @NotNull
        private final Map<Integer, List<TravelPartyMember>> partyMembers;

        @Nullable
        private Address resortAddress;

        @NotNull
        private final ResortItem resortItem;

        @Nullable
        private RoomDetails roomDetails;
        private boolean shouldShowViewAll;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder(@NotNull ResortItem resortItem, @NotNull Map<Integer, ? extends List<TravelPartyMember>> map, boolean z) {
            Intrinsics.checkNotNullParameter(resortItem, "resortItem");
            Intrinsics.checkNotNullParameter(map, "partyMembers");
            this.resortItem = resortItem;
            this.partyMembers = map;
            this.isAdult = z;
        }

        @NotNull
        public final ResortReservationModel build() {
            s.u(this.resortItem, "resortItem cannot be null", new Object[0]);
            s.u(this.partyMembers, "partyMembers cannot be null", new Object[0]);
            return new ResortReservationModel(this, null);
        }

        @Nullable
        public final List<x> getBuildingLocations() {
            return this.buildingLocations;
        }

        public final boolean getCheckOutToggleON() {
            return this.checkOutToggleON;
        }

        @Nullable
        public final DTRDetails getDtrDetails() {
            return this.dtrDetails;
        }

        @Nullable
        public final DTRError getDtrError() {
            return this.dtrError;
        }

        public final boolean getDtrToggleON() {
            return this.dtrToggleON;
        }

        @Nullable
        public final k getFacetCategoryConfig() {
            return this.facetCategoryConfig;
        }

        @Nullable
        public final v getFinderItem() {
            return this.finderItem;
        }

        @NotNull
        public final Map<Integer, List<TravelPartyMember>> getPartyMembers() {
            return this.partyMembers;
        }

        @Nullable
        public final Address getResortAddress() {
            return this.resortAddress;
        }

        @NotNull
        public final ResortItem getResortItem() {
            return this.resortItem;
        }

        @Nullable
        public final RoomDetails getRoomDetails() {
            return this.roomDetails;
        }

        public final boolean getShouldShowViewAll() {
            return this.shouldShowViewAll;
        }

        /* JADX INFO: renamed from: isAdult, reason: from getter */
        public final boolean getIsAdult() {
            return this.isAdult;
        }

        @NotNull
        public final Builder withBuildingLocations(@Nullable List<? extends x> buildingLocations) {
            this.buildingLocations = buildingLocations;
            return this;
        }

        @NotNull
        public final Builder withCheckOutToggleON(boolean checkOutToggleON) {
            this.checkOutToggleON = checkOutToggleON;
            return this;
        }

        @NotNull
        public final Builder withDTRDetails(@Nullable DTRDetails dtrDetails) {
            this.dtrDetails = dtrDetails;
            return this;
        }

        @NotNull
        public final Builder withDTRError(@Nullable DTRError error) {
            this.dtrError = error;
            return this;
        }

        @NotNull
        public final Builder withDTRToggleON(boolean dtrToggleON) {
            this.dtrToggleON = dtrToggleON;
            return this;
        }

        @NotNull
        public final Builder withFinderItem(@Nullable v finderItem) {
            this.finderItem = finderItem;
            return this;
        }

        @NotNull
        public final Builder withResortAddress(@Nullable Address resortAddress) {
            this.resortAddress = resortAddress;
            return this;
        }

        @NotNull
        public final Builder withRoomDetails(@Nullable RoomDetails roomDetails) {
            this.roomDetails = roomDetails;
            return this;
        }

        @NotNull
        public final Builder withViewAll() {
            this.shouldShowViewAll = true;
            return this;
        }
    }

    public /* synthetic */ ResortReservationModel(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ void getAccommodation$annotations() {
    }

    @Nullable
    public Accommodation getAccommodation() {
        ResortItem resortItem;
        List<Accommodation> accommodations;
        ResortItem resortItem2 = this.reservation;
        Accommodation accommodation = null;
        List accommodations2 = resortItem2 != null ? resortItem2.getAccommodations() : null;
        if (accommodations2 != null && !accommodations2.isEmpty() && (resortItem = this.reservation) != null && (accommodations = resortItem.getAccommodations()) != null) {
            for (Accommodation accommodation2 : accommodations) {
                if (accommodation2 != null) {
                    accommodation = accommodation2;
                }
            }
        }
        return accommodation;
    }

    @NotNull
    public List<ResortReservationTabs> getAvailableTabs() {
        return this.availableTabs;
    }

    @Nullable
    public final List<x> getBuildingLocations() {
        return this.buildingLocations;
    }

    @Nullable
    /* JADX INFO: renamed from: getDTRDetails, reason: from getter */
    public DTRDetails getDtrDetails() {
        return this.dtrDetails;
    }

    @Nullable
    public DTRError getDtrError() {
        return this.dtrError;
    }

    @Nullable
    public x getFinderItem() {
        return this.finderItem;
    }

    public int getNumberOfRooms() {
        ResortItem resortItem;
        List<Accommodation> accommodations;
        ResortItem resortItem2 = this.reservation;
        List accommodations2 = resortItem2 != null ? resortItem2.getAccommodations() : null;
        int i = 0;
        if (accommodations2 != null && !accommodations2.isEmpty() && (resortItem = this.reservation) != null && (accommodations = resortItem.getAccommodations()) != null) {
            for (Accommodation accommodation : accommodations) {
                if (accommodation != null && accommodation.getRoom() != null) {
                    i++;
                }
            }
        }
        return i;
    }

    @NotNull
    public final Map<Integer, List<TravelPartyMember>> getPartyMembers() {
        return this.partyMembers;
    }

    @Nullable
    public final ResortItem getReservation() {
        return this.reservation;
    }

    @Nullable
    public final Address getResortAddress() {
        return this.resortAddress;
    }

    @Nullable
    public final RoomDetails getRoomDetails() {
        return this.roomDetails;
    }

    public final boolean getShouldShowViewAll() {
        return this.shouldShowViewAll;
    }

    public int getViewType() {
        return 0;
    }

    /* JADX INFO: renamed from: isAdult, reason: from getter */
    public final boolean getIsAdult() {
        return this.isAdult;
    }

    /* JADX INFO: renamed from: isCheckOutToggleON, reason: from getter */
    public final boolean getIsCheckOutToggleON() {
        return this.isCheckOutToggleON;
    }

    public boolean isDTREnable() {
        DTRDetails dTRDetails = this.dtrDetails;
        if (dTRDetails != null) {
            return dTRDetails.getShowDTRHub();
        }
        return false;
    }

    /* JADX INFO: renamed from: isDTRToggleON, reason: from getter */
    public final boolean getIsDTRToggleON() {
        return this.isDTRToggleON;
    }

    public boolean isDTRWelcomeMomentActive() {
        if (isDTREnable()) {
            DTRDetails dTRDetails = this.dtrDetails;
            if (dTRDetails != null ? dTRDetails.isWelcomeMomentActive() : false) {
                return true;
            }
        }
        return false;
    }

    public boolean isFacetPresent(@NotNull j.a facetCategoryTypes, @Nullable k facetCategoryConfig) {
        List<FacilityFacet> facets;
        Intrinsics.checkNotNullParameter(facetCategoryTypes, "facetCategoryTypes");
        v vVar = this.finderItem;
        Object obj = null;
        if (vVar != null && (facets = vVar.getFacets()) != null) {
            for (Object obj2 : facets) {
                if (Intrinsics.areEqual(((FacilityFacet) obj2).getFacetId(), facetCategoryConfig != null ? facetCategoryConfig.j(facetCategoryTypes) : null)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (FacilityFacet) obj;
        }
        return obj != null;
    }

    public boolean isResortIsDisneyOwned() {
        Facility facilityK;
        v vVar = this.finderItem;
        if (vVar == null || (facilityK = vVar.k()) == null) {
            return false;
        }
        return facilityK.hasDisneyOwned();
    }

    /* JADX INFO: renamed from: isSelfEncodeEligible, reason: from getter */
    public boolean getIsSelfEncodeEligible() {
        return this.isSelfEncodeEligible;
    }

    /* JADX INFO: renamed from: isWaitingRoomServiceResponse, reason: from getter */
    public boolean getIsWaitingRoomServiceResponse() {
        return this.isWaitingRoomServiceResponse;
    }

    public void setAvailableTabs(@NotNull List<? extends ResortReservationTabs> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.availableTabs = list;
    }

    public void setDtrError(@Nullable DTRError dTRError) {
        this.dtrError = dTRError;
    }

    public void setSelfEncodeEligible(boolean z) {
        this.isSelfEncodeEligible = z;
    }

    public void setWaitingRoomServiceResponse(boolean z) {
        this.isWaitingRoomServiceResponse = z;
    }

    public void updateAvailableTabs(@NotNull List<? extends ResortReservationTabs> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        setAvailableTabs(tabs);
    }

    public void updateDTR(@Nullable DTRDetails dtrDetails) {
        this.dtrDetails = dtrDetails;
    }

    public void updateSelfEncodeEligibility(boolean isEligible) {
        setSelfEncodeEligible(isEligible);
    }

    private ResortReservationModel(Builder builder) {
        this.availableTabs = CollectionsKt.emptyList();
        this.finderItem = builder.getFinderItem();
        this.resortAddress = builder.getResortAddress();
        this.reservation = builder.getResortItem();
        this.roomDetails = builder.getRoomDetails();
        this.partyMembers = builder.getPartyMembers();
        this.buildingLocations = builder.getBuildingLocations();
        this.isAdult = builder.getIsAdult();
        this.dtrDetails = builder.getDtrDetails();
        setDtrError(builder.getDtrError());
        this.isDTRToggleON = builder.getDtrToggleON();
        this.isCheckOutToggleON = builder.getCheckOutToggleON();
        this.shouldShowViewAll = builder.getShouldShowViewAll();
    }
}
