package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.GuestNotValidForResortException;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyAccommodation;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyAccommodationKt;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyOlciEligibility;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyOlciEligibilityKt;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItemKt;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.collect.g0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b$\b\u0017\u0018\u0000 |2\u00020\u0001:\u0001|BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0012¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0012¢\u0006\u0004\b!\u0010 J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010 J\u001b\u0010*\u001a\u0004\u0018\u00010\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b,\u0010+J\u0019\u0010-\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b-\u0010 J\u0019\u0010-\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b-\u00100J\u0019\u00101\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b1\u0010 J\u0019\u00102\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b2\u0010 J\u0017\u00103\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b3\u0010 J\u001d\u00105\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002040\u0013H\u0016¢\u0006\u0004\b5\u0010\u0018J\u0017\u00106\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b6\u0010 J\u0017\u00107\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b7\u0010 J\u0019\u00108\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b8\u0010 J\u0019\u00108\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b8\u00100J\u001f\u00109\u001a\u00020\u00162\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u0013H\u0016¢\u0006\u0004\b9\u0010\u0018J\u001f\u0010:\u001a\u00020\u00162\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\b:\u0010\u0018J\u0019\u0010;\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b;\u0010 J\u0019\u0010<\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b<\u00100J\u0019\u0010=\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\b?\u0010\u0018J\u0019\u0010@\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b@\u0010 J\u0019\u0010A\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bA\u00100J!\u0010B\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u0013H\u0016¢\u0006\u0004\bB\u0010\u0018J!\u0010C\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\bC\u0010\u0018J\u001f\u0010E\u001a\u0004\u0018\u00010\u001d2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0013H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u0004\u0018\u00010.2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020.0\u0013H\u0016¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\u0004\u0018\u00010\u001d2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0013H\u0016¢\u0006\u0004\bI\u0010FJ!\u0010J\u001a\u0004\u0018\u00010.2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u0013H\u0016¢\u0006\u0004\bJ\u0010HJ'\u0010K\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00132\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0013H\u0016¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00132\f\u0010D\u001a\b\u0012\u0004\u0012\u00020.0\u0013H\u0016¢\u0006\u0004\bM\u0010LJ!\u0010N\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u0013H\u0016¢\u0006\u0004\bN\u0010\u0018J!\u0010O\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\bO\u0010\u0018J!\u0010P\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\bP\u0010\u0018J!\u0010Q\u001a\u00020\u00162\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\bQ\u0010\u0018J\u0017\u0010R\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020.H\u0016¢\u0006\u0004\bR\u00100J\u0017\u0010R\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bR\u0010 J\u000f\u0010S\u001a\u00020\u0016H\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0016H\u0016¢\u0006\u0004\bU\u0010TJ!\u0010V\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\bV\u0010'J\u001b\u0010W\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010Z\u001a\u00020Y2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bZ\u0010[J)\u0010]\u001a\u00020\u00192\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u00132\b\b\u0002\u0010\\\u001a\u00020\u0019H\u0016¢\u0006\u0004\b]\u0010^J\u001b\u0010_\u001a\u0004\u0018\u00010\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b_\u0010+J!\u0010`\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010_\u001a\u00020\u0016H\u0016¢\u0006\u0004\b`\u0010'J!\u0010a\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010_\u001a\u00020\u0016H\u0016¢\u0006\u0004\ba\u0010'J\u0019\u0010b\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bb\u0010XJ!\u0010d\u001a\u00020\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010c\u001a\u00020\u0019H\u0016¢\u0006\u0004\bd\u0010eJ7\u0010i\u001a\u00020\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010f\u001a\u0004\u0018\u00010\u00192\b\u0010g\u001a\u0004\u0018\u00010\u00192\b\u0010h\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bk\u0010 J\u0019\u0010l\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bl\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010mR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010nR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010oR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\n\u0010pR\u0014\u0010\f\u001a\u00020\u000b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\f\u0010qR\u0014\u0010\u000e\u001a\u00020\r8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010sR\u0014\u0010t\u001a\u00020\u00168RX\u0092\u0004¢\u0006\u0006\u001a\u0004\bt\u0010TR\u0014\u0010u\u001a\u00020\u00168RX\u0092\u0004¢\u0006\u0006\u001a\u0004\bu\u0010TR\u0014\u0010v\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010TR\u0014\u0010w\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010TR\u0014\u0010x\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010TR\u0016\u0010{\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010z¨\u0006}"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferencesUtils", "Lim0/a;", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "commonNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "resortConfigurationChecker", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lim0/a;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;)V", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyAccommodation;", "accommodations", "", "disneyAccommodationSupportDigitalKey", "(Ljava/util/List;)Z", "", "facilityId", "getNumericFacilityId", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "isExpiredFolioCharges", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Z", "isExpiredReservation", "", "loadResortConfiguration", "()V", "resortIsDisneyOwned", "currentUserHasFolioAccess", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Z)Z", "currentUserHasDiningPlanAccess", "currentUserHasOLCIAccess", "currentUserHasOLCIAccessCheckError", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/lang/Boolean;", "currentUserHasCTAOLCIAccess", "currentUserHasDigitalKeyAccess", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "disneyResortItem", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)Z", "currentUserHasSelfEncodeMagicBandAccess", "currentUserHasMagicBandAccess", "showMagicBandCTA", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "isAnyAccommodationCheckedIn", "shouldDisplaySelfEncodeCTA", "shouldDisplayMagicBandCTA", "isRoomDetailsAvailable", "isCurrentGuestPartOfReservation", "isCurrentGuestPartOfReservationForDisneyResortItem", "isGuestManaged", "isGuestManagedForDisneyResortItem", "isDisneyResort", "(Ljava/lang/String;)Z", "isCurrentGuestPartOfDisneyReservation", "isPrimaryOrManagedGuest", "isPrimaryOrManagedGuestForDisneyResortItem", "isAnyDisneyAccommodationCheckedIn", "isAnyDisneyAccommodationCheckedInForDisneyResortItem", CheckInServiceConstantsKt.PATH_RESERVATIONS, "isGuestPartOfReservationOrManaged", "(Ljava/util/List;)Lcom/disney/wdpro/service/model/resort/ResortItem;", "isGuestPartOfReservationOrManagedForDisneyResortItem", "(Ljava/util/List;)Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "getPrimaryReservation", "getPrimaryReservationWithDisneyResortItem", "filterReservationsByStartDateAndStatus", "(Ljava/util/List;)Ljava/util/List;", "filterReservationsByStartDateAndStatusForDisneyResortItem", "isAnyAccommodationCheckedInOrReady", "isAnyDisneyAccommodationCheckedInOrReady", "isAnyAccommodationCheckedInOrCheckingIn", "isAnyAccommodationCheckedInCheckedOutOrCheckingIn", "isCheckInUpdatable", "isDeviceDeactivated", "()Z", "currentUserHasDiningPlanHistoryAccess", "hasUserAccessToUnlockFlowOfReservation", "getOlciStatus", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/lang/String;", "", "getDaysPendingToOlci", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)I", "separator", "getReservationGuest", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "hasOlciAccess", "isOlciAvailable", "isUpdateCheckInAvailable", "getResortCardState", "resortCardLastSync", "trackOlciWidgetEvent", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;)V", "cardLocation", "cardState", "errorCode", "trackResortStaticContent", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "hasMultipleRooms", "isCheckOutEnabled", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "Lim0/a;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "isFolioEnabled", "isDiningPlansEnabled", "isLoggedInUserAdult", "isOlciEnabled", "isDirectToRoomEnabled", "getEmergencyResortCopyForDTR", "()Ljava/lang/String;", "emergencyResortCopyForDTR", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessManager.kt\ncom/disney/wdpro/eservices_ui/commons/domain/AccessManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,716:1\n1761#2,3:717\n1869#2:720\n1870#2:722\n1563#2:723\n1634#2,3:724\n1761#2,3:727\n1761#2,3:730\n295#2,2:733\n295#2,2:735\n295#2,2:737\n295#2,2:739\n774#2:741\n865#2,2:742\n774#2:744\n865#2,2:745\n1056#2:747\n774#2:748\n865#2,2:749\n774#2:751\n865#2,2:752\n1056#2:754\n774#2:755\n865#2,2:756\n1056#2:758\n774#2:759\n865#2,2:760\n1056#2:762\n1563#2:763\n1634#2,3:764\n1761#2,3:767\n1761#2,3:770\n1761#2,3:773\n1374#2:776\n1460#2,2:777\n1563#2:779\n1634#2,3:780\n1462#2,3:783\n774#2:786\n865#2,2:787\n1563#2:789\n1634#2,3:790\n1761#2,3:793\n1#3:721\n*S KotlinDebug\n*F\n+ 1 AccessManager.kt\ncom/disney/wdpro/eservices_ui/commons/domain/AccessManager\n*L\n229#1:717,3\n251#1:720\n251#1:722\n298#1:723\n298#1:724,3\n355#1:727,3\n366#1:730,3\n373#1:733,2\n376#1:735,2\n381#1:737,2\n384#1:739,2\n396#1:741\n396#1:742,2\n398#1:744\n398#1:745,2\n400#1:747\n409#1:748\n409#1:749,2\n412#1:751\n412#1:752,2\n414#1:754\n428#1:755\n428#1:756,2\n430#1:758\n436#1:759\n436#1:760,2\n438#1:762\n447#1:763\n447#1:764,3\n452#1:767,3\n470#1:770,3\n495#1:773,3\n594#1:776\n594#1:777,2\n595#1:779\n595#1:780,3\n594#1:783,3\n597#1:786\n597#1:787,2\n680#1:789\n680#1:790,3\n682#1:793,3\n*E\n"})
public class AccessManager {

    @NotNull
    public static final String ACCOMMODATION_CHECKED_IN = "Checked In";

    @NotNull
    public static final String ACCOMMODATION_CHECKED_OUT = "Past Visit";

    @NotNull
    public static final String ACCOMMODATION_CHECKING_IN = "Checking In";

    @NotNull
    private static final String ACCOMMODATION_OLCO_ELIGIBLE = "OLCO_ELIGIBLE";

    @NotNull
    private static final String ACCOMMODATION_ROOM_ASSIGNED = "ROOM_ASSIGNED";

    @NotNull
    private static final String ACCOMMODATION_ROOM_READY = "ROOM_READY";

    @NotNull
    public static final String DEFAULT_STATE = "default";

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    public static final String OLCI_STATUS_ACTIVE = "ACTIVE";

    @NotNull
    public static final String OLCI_STATUS_COMPLETED = "COMPLETED";

    @NotNull
    public static final String OLCI_STATUS_DEFAULT = "DEFAULT";

    @NotNull
    public static final String OLCI_STATUS_ERROR = "olci_error";

    @NotNull
    public static final String OLCI_STATUS_NOT_APPLICABLE = "NOT APPLICABLE";

    @NotNull
    public static final String OLCI_STATUS_PENDING = "PENDING";

    @NotNull
    public static final String POST_OLCI_STATE = "postOLCI";

    @NotNull
    public static final String PRE_OLCI_STATE = "preOLCI";

    @NotNull
    private static final String REGEX_NON_NUMERIC = "[^\\d]";

    @NotNull
    public static final String ROOM_ASSIGNED_STATE = "roomAssigned";
    private static final int ZERO_DAYS = 0;

    @NotNull
    private final CommonNewRelicUtils commonNewRelicUtils;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final im0.a<m> facilityRepository;

    @NotNull
    private final CommonPreferencesUtils preferencesUtils;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final ResortConfigurationChecker resortConfigurationChecker;

    @NotNull
    private final ResortConfigurationHelper resortConfigurationHelper;

    @Inject
    public AccessManager(@NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull DateTimeUtils dateTimeUtils, @NotNull CommonPreferencesUtils commonPreferencesUtils, @NotNull im0.a<m> aVar, @NotNull CommonNewRelicUtils commonNewRelicUtils, @NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull ResortConfigurationChecker resortConfigurationChecker) {
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(aVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "commonNewRelicUtils");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        this.profileUserInfoManager = profileUserInfoManager;
        this.dateTimeUtils = dateTimeUtils;
        this.preferencesUtils = commonPreferencesUtils;
        this.facilityRepository = aVar;
        this.commonNewRelicUtils = commonNewRelicUtils;
        this.resortConfigurationHelper = resortConfigurationHelper;
        this.resortConfigurationChecker = resortConfigurationChecker;
    }

    private boolean disneyAccommodationSupportDigitalKey(List<? extends DisneyAccommodation> accommodations) {
        List<String> digitalKeyResorts;
        String numericFacilityId;
        String facilityId;
        ResortConfigurationModel.DigitalKeyToggles digitalKeyToggles = this.resortConfigurationHelper.getDigitalKeyToggles();
        if (digitalKeyToggles == null || (digitalKeyResorts = digitalKeyToggles.getDigitalKeyResorts()) == null) {
            return false;
        }
        for (String str : digitalKeyResorts) {
            Object obj = null;
            if (accommodations != null) {
                for (Object obj2 : accommodations) {
                    DisneyAccommodation disneyAccommodation = (DisneyAccommodation) obj2;
                    if (disneyAccommodation == null || (facilityId = disneyAccommodation.getFacilityId()) == null || (numericFacilityId = getNumericFacilityId(facilityId)) == null) {
                        numericFacilityId = "";
                    }
                    if (numericFacilityId.length() > 0 && Intrinsics.areEqual(numericFacilityId, str)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (DisneyAccommodation) obj;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    private String getNumericFacilityId(String facilityId) {
        return new Regex(REGEX_NON_NUMERIC).replace(facilityId, "");
    }

    public static /* synthetic */ String getReservationGuest$default(AccessManager accessManager, List list, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getReservationGuest");
        }
        if ((i & 2) != 0) {
            str = EventConstantsKt.CHECK_IN_COMMA_SYMBOL;
        }
        return accessManager.getReservationGuest(list, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable isCurrentGuestPartOfDisneyReservation$lambda$0(DisneyAccommodation disneyAccommodation) {
        return disneyAccommodation != null ? disneyAccommodation.getGuests() : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable isCurrentGuestPartOfDisneyReservation$lambda$1(Function1 function1, Object obj) {
        return (Iterable) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isCurrentGuestPartOfDisneyReservation$lambda$2(AccessManager accessManager, Guest guest) {
        return StringsKt.equals(accessManager.profileUserInfoManager.getXid(), guest != null ? guest.getXid() : null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isCurrentGuestPartOfDisneyReservation$lambda$3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private boolean isDiningPlansEnabled() {
        String enableResortDiningPlans;
        ResortConfigurationModel.DineToggles dineToggles = this.resortConfigurationHelper.getDineToggles();
        if (dineToggles == null || (enableResortDiningPlans = dineToggles.getEnableResortDiningPlans()) == null) {
            return true;
        }
        return Boolean.parseBoolean(enableResortDiningPlans);
    }

    private boolean isExpiredFolioCharges(ResortItem resortItem) {
        return this.dateTimeUtils.isExpiredFolioCharges(resortItem);
    }

    private boolean isExpiredReservation(ResortItem resortItem) {
        return this.dateTimeUtils.isExpiredReservation(resortItem);
    }

    private boolean isFolioEnabled() {
        String enableResortFolio;
        ResortConfigurationModel.FolioToggles folioToggles = this.resortConfigurationHelper.getFolioToggles();
        if (folioToggles == null || (enableResortFolio = folioToggles.getEnableResortFolio()) == null) {
            return true;
        }
        return Boolean.parseBoolean(enableResortFolio);
    }

    @Nullable
    public Boolean currentUserHasCTAOLCIAccess(@Nullable ResortItem resortItem) {
        return currentUserHasOLCIAccessCheckError(resortItem);
    }

    public boolean currentUserHasDigitalKeyAccess(@Nullable ResortItem resortItem) {
        DisneyResortItem disneyResortItem;
        if (resortItem == null || (disneyResortItem = DisneyResortItemKt.toDisneyResortItem(resortItem)) == null) {
            return false;
        }
        return currentUserHasDigitalKeyAccess(disneyResortItem);
    }

    public boolean currentUserHasDiningPlanAccess(@Nullable ResortItem resortItem, boolean resortIsDisneyOwned) {
        if (resortItem != null && resortIsDisneyOwned && isDiningPlansEnabled() && !isExpiredReservation(resortItem) && resortItem.hasPurchasedDiningPlans() && resortItem.isOlciFlowCompleted(resortItem.getOlciEligibility())) {
            return isGuestManaged(resortItem) || isCurrentGuestPartOfReservation(resortItem.getAccommodations());
        }
        return false;
    }

    public boolean currentUserHasDiningPlanHistoryAccess() {
        return this.resortConfigurationChecker.isResortDiningPlanHistoryEnabled();
    }

    public boolean currentUserHasFolioAccess(@Nullable ResortItem resortItem, boolean resortIsDisneyOwned) {
        if (resortItem != null && resortIsDisneyOwned && isFolioEnabled() && !isExpiredFolioCharges(resortItem) && isLoggedInUserAdult()) {
            return (this.dateTimeUtils.isOnGoingReservation(resortItem.getStartDateTime(), resortItem.getEndDateTime()) || resortItem.isOlciFlowCompleted(resortItem.getOlciEligibility())) && isCurrentGuestPartOfReservation(resortItem.getAccommodations());
        }
        return false;
    }

    public boolean currentUserHasMagicBandAccess(@Nullable ResortItem resortItem) {
        if (resortItem != null) {
            return (isCurrentGuestPartOfReservation(resortItem.getAccommodations()) || isGuestManaged(resortItem)) && !this.dateTimeUtils.isInTheLastDaysOfReservation(resortItem.getEndDateTime());
        }
        return false;
    }

    public boolean currentUserHasOLCIAccess(@Nullable ResortItem resortItem) {
        Boolean boolCurrentUserHasOLCIAccessCheckError = currentUserHasOLCIAccessCheckError(resortItem);
        if (boolCurrentUserHasOLCIAccessCheckError != null) {
            return boolCurrentUserHasOLCIAccessCheckError.booleanValue();
        }
        return false;
    }

    @Nullable
    public Boolean currentUserHasOLCIAccessCheckError(@Nullable ResortItem resortItem) {
        if (resortItem == null) {
            return Boolean.FALSE;
        }
        m mVar = (m) this.facilityRepository.get();
        String facilityId = resortItem.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        Facility facilityFindWithId = mVar.findWithId(facilityId);
        boolean z = false;
        boolean z2 = facilityFindWithId != null && facilityFindWithId.hasDisneyOwned();
        boolean zIsCurrentGuestPartOfReservation = isCurrentGuestPartOfReservation(resortItem.getAccommodations());
        boolean zIsOlciEnabled = isOlciEnabled();
        boolean zIsLoggedInUserAdult = isLoggedInUserAdult();
        trackOlciWidgetEvent(resortItem, "");
        if (z2 && zIsOlciEnabled && resortItem.getOlciEligibility() != null && zIsLoggedInUserAdult) {
            z = true;
        }
        return zIsCurrentGuestPartOfReservation ? Boolean.valueOf(z) : Boolean.valueOf(isGuestManaged(resortItem) & z);
    }

    public boolean currentUserHasSelfEncodeMagicBandAccess(@Nullable ResortItem resortItem) {
        Date time = Calendar.getInstance().getTime();
        if (resortItem == null) {
            return false;
        }
        if (!isCurrentGuestPartOfReservation(resortItem.getAccommodations()) && !isGuestManaged(resortItem)) {
            return false;
        }
        if (resortItem.getStartDateTime().before(time)) {
            return true;
        }
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        Intrinsics.checkNotNull(time);
        return dateTimeUtils.isSameDay(time, resortItem.getStartDateTime());
    }

    @Nullable
    public List<ResortItem> filterReservationsByStartDateAndStatus(@Nullable List<? extends ResortItem> reservations) {
        if (reservations == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : reservations) {
            if (isAnyDisneyAccommodationCheckedIn(((ResortItem) obj).getAccommodations())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.eservices_ui.commons.domain.AccessManager$filterReservationsByStartDateAndStatus$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((ResortItem) t).getStartDateTime(), ((ResortItem) t2).getStartDateTime());
            }
        });
    }

    @Nullable
    public List<DisneyResortItem> filterReservationsByStartDateAndStatusForDisneyResortItem(@NotNull List<? extends DisneyResortItem> reservations) {
        Intrinsics.checkNotNullParameter(reservations, CheckInServiceConstantsKt.PATH_RESERVATIONS);
        ArrayList arrayList = new ArrayList();
        for (Object obj : reservations) {
            if (isAnyDisneyAccommodationCheckedInForDisneyResortItem(((DisneyResortItem) obj).getAccommodations())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.eservices_ui.commons.domain.AccessManager$filterReservationsByStartDateAndStatusForDisneyResortItem$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((DisneyResortItem) t).getStartDateTime(), ((DisneyResortItem) t2).getStartDateTime());
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public int getDaysPendingToOlci(@Nullable ResortItem resortItem) {
        OlciEligibility olciEligibility;
        int iIntValue;
        if (resortItem == null || (olciEligibility = resortItem.getOlciEligibility()) == null) {
            return 1;
        }
        int leadTime = olciEligibility.getLeadTime();
        ResortConfigurationModel.OlciToggles olciToggles = this.resortConfigurationHelper.getOlciToggles();
        if (olciToggles == null) {
            iIntValue = 0;
        } else {
            String resortOlciGate = olciToggles.getResortOlciGate();
            Integer numValueOf = resortOlciGate != null ? Integer.valueOf(Integer.parseInt(resortOlciGate)) : null;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        }
        return leadTime - iIntValue;
    }

    @Nullable
    public String getEmergencyResortCopyForDTR() {
        ResortConfigurationModel.DTRToggles dtrToggles = this.resortConfigurationHelper.getDtrToggles();
        if (dtrToggles != null) {
            return dtrToggles.getEmergencyResortCopyForDTR();
        }
        return null;
    }

    @Nullable
    public String getOlciStatus(@Nullable ResortItem resortItem) {
        OlciEligibility olciEligibility;
        if (resortItem == null || (olciEligibility = resortItem.getOlciEligibility()) == null) {
            return null;
        }
        String status = olciEligibility.getStatus();
        return (getDaysPendingToOlci(resortItem) > 0 || !Intrinsics.areEqual(OLCI_STATUS_PENDING, status)) ? status : OLCI_STATUS_ACTIVE;
    }

    @Nullable
    public ResortItem getPrimaryReservation(@Nullable List<? extends ResortItem> reservations) {
        ArrayList arrayList;
        List<? extends ResortItem> listEmptyList = null;
        if (reservations != null) {
            arrayList = new ArrayList();
            for (Object obj : reservations) {
                if (isPrimaryOrManagedGuest((ResortItem) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        List<ResortItem> listFilterReservationsByStartDateAndStatus = filterReservationsByStartDateAndStatus(arrayList);
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!isAnyDisneyAccommodationCheckedIn(((ResortItem) obj2).getAccommodations())) {
                    arrayList2.add(obj2);
                }
            }
            listEmptyList = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.eservices_ui.commons.domain.AccessManager$getPrimaryReservation$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((ResortItem) t).getStartDateTime(), ((ResortItem) t2).getStartDateTime());
                }
            });
        }
        if (listFilterReservationsByStartDateAndStatus == null) {
            listFilterReservationsByStartDateAndStatus = CollectionsKt.emptyList();
        }
        ResortItem resortItemIsGuestPartOfReservationOrManaged = isGuestPartOfReservationOrManaged(listFilterReservationsByStartDateAndStatus);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return resortItemIsGuestPartOfReservationOrManaged == null ? isGuestPartOfReservationOrManaged(listEmptyList) : resortItemIsGuestPartOfReservationOrManaged;
    }

    @Nullable
    public DisneyResortItem getPrimaryReservationWithDisneyResortItem(@Nullable List<? extends DisneyResortItem> reservations) throws GuestNotValidForResortException {
        ArrayList arrayList;
        if (reservations != null) {
            arrayList = new ArrayList();
            for (Object obj : reservations) {
                if (isPrimaryOrManagedGuestForDisneyResortItem((DisneyResortItem) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            throw new GuestNotValidForResortException();
        }
        List<DisneyResortItem> listFilterReservationsByStartDateAndStatusForDisneyResortItem = filterReservationsByStartDateAndStatusForDisneyResortItem(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!isAnyDisneyAccommodationCheckedInForDisneyResortItem(((DisneyResortItem) obj2).getAccommodations())) {
                arrayList2.add(obj2);
            }
        }
        List<? extends DisneyResortItem> listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.eservices_ui.commons.domain.AccessManager$getPrimaryReservationWithDisneyResortItem$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((DisneyResortItem) t).getStartDateTime(), ((DisneyResortItem) t2).getStartDateTime());
            }
        });
        if (listFilterReservationsByStartDateAndStatusForDisneyResortItem == null) {
            listFilterReservationsByStartDateAndStatusForDisneyResortItem = CollectionsKt.emptyList();
        }
        DisneyResortItem disneyResortItemIsGuestPartOfReservationOrManagedForDisneyResortItem = isGuestPartOfReservationOrManagedForDisneyResortItem(listFilterReservationsByStartDateAndStatusForDisneyResortItem);
        return disneyResortItemIsGuestPartOfReservationOrManagedForDisneyResortItem == null ? isGuestPartOfReservationOrManagedForDisneyResortItem(listSortedWith) : disneyResortItemIsGuestPartOfReservationOrManagedForDisneyResortItem;
    }

    @NotNull
    public String getReservationGuest(@NotNull List<? extends Accommodation> accommodations, @NotNull String separator) {
        Collection collectionEmptyList;
        List guests;
        Intrinsics.checkNotNullParameter(accommodations, "accommodations");
        Intrinsics.checkNotNullParameter(separator, "separator");
        ArrayList arrayList = new ArrayList();
        for (Accommodation accommodation : accommodations) {
            if (accommodation == null || (guests = accommodation.getGuests()) == null) {
                collectionEmptyList = CollectionsKt.emptyList();
            } else {
                List list = guests;
                collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String xid = ((Guest) it.next()).getXid();
                    if (xid == null) {
                        xid = "";
                    }
                    collectionEmptyList.add(xid);
                }
            }
            CollectionsKt.addAll(arrayList, collectionEmptyList);
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listDistinct) {
            if (fb.m.b((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, separator, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public String getResortCardState(@Nullable ResortItem resortItem) {
        String facilityId;
        if (resortItem != null && (facilityId = resortItem.getFacilityId()) != null) {
            Facility facilityFindWithId = ((m) this.facilityRepository.get()).findWithId(facilityId);
            boolean z = facilityFindWithId != null && facilityFindWithId.hasDisneyOwned();
            Boolean boolHasOlciAccess = hasOlciAccess(resortItem);
            if (boolHasOlciAccess == null) {
                return OLCI_STATUS_ERROR;
            }
            if (hasUserAccessToUnlockFlowOfReservation(resortItem, z)) {
                return ROOM_ASSIGNED_STATE;
            }
            if (isOlciAvailable(resortItem, boolHasOlciAccess.booleanValue())) {
                return PRE_OLCI_STATE;
            }
            if (isUpdateCheckInAvailable(resortItem, boolHasOlciAccess.booleanValue())) {
                return POST_OLCI_STATE;
            }
        }
        return DEFAULT_STATE;
    }

    public boolean hasMultipleRooms(@Nullable ResortItem resortItem) {
        return (resortItem == null || resortItem.getAccommodations() == null || resortItem.getAccommodations().size() <= 1) ? false : true;
    }

    @Nullable
    public Boolean hasOlciAccess(@Nullable ResortItem resortItem) {
        Boolean boolCurrentUserHasOLCIAccessCheckError = currentUserHasOLCIAccessCheckError(resortItem);
        if (boolCurrentUserHasOLCIAccessCheckError == null) {
            return null;
        }
        return Boolean.valueOf((!Intrinsics.areEqual(OLCI_STATUS_PENDING, getOlciStatus(resortItem))) & boolCurrentUserHasOLCIAccessCheckError.booleanValue());
    }

    public boolean hasUserAccessToUnlockFlowOfReservation(@Nullable ResortItem resortItem, boolean resortIsDisneyOwned) {
        return isRoomDetailsAvailable(resortItem) && currentUserHasDigitalKeyAccess(resortItem) && resortIsDisneyOwned && !isDeviceDeactivated();
    }

    public boolean isAnyAccommodationCheckedIn(@NotNull List<? extends Accommodation> accommodations) {
        Intrinsics.checkNotNullParameter(accommodations, "accommodations");
        if (accommodations.isEmpty()) {
            return false;
        }
        List<? extends Accommodation> list = accommodations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.equals("Checked In", ((Accommodation) it.next()).getStatus(), true)) {
                return true;
            }
        }
        return false;
    }

    public boolean isAnyAccommodationCheckedInCheckedOutOrCheckingIn(@Nullable List<? extends DisneyAccommodation> accommodations) {
        List<? extends DisneyAccommodation> list = accommodations;
        if (list != null && !list.isEmpty()) {
            List<? extends DisneyAccommodation> list2 = accommodations;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (DisneyAccommodation disneyAccommodation : list2) {
                String status = disneyAccommodation != null ? disneyAccommodation.getStatus() : null;
                if (status != null && (StringsKt.equals(ACCOMMODATION_CHECKING_IN, status, true) || StringsKt.equals("Checked In", status, true) || StringsKt.equals(ACCOMMODATION_CHECKED_OUT, status, true) || StringsKt.equals(ACCOMMODATION_OLCO_ELIGIBLE, status, true) || StringsKt.equals(ACCOMMODATION_ROOM_READY, status, true))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAnyAccommodationCheckedInOrCheckingIn(@Nullable List<? extends DisneyAccommodation> accommodations) {
        List<? extends DisneyAccommodation> list = accommodations;
        if (list != null && !list.isEmpty()) {
            List<? extends DisneyAccommodation> list2 = accommodations;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (DisneyAccommodation disneyAccommodation : list2) {
                if ((disneyAccommodation != null ? disneyAccommodation.getStatus() : null) != null && (StringsKt.equals(ACCOMMODATION_CHECKING_IN, disneyAccommodation.getStatus(), true) || StringsKt.equals("Checked In", disneyAccommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_ROOM_ASSIGNED, disneyAccommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_OLCO_ELIGIBLE, disneyAccommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_ROOM_READY, disneyAccommodation.getStatus(), true))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAnyAccommodationCheckedInOrReady(@Nullable List<? extends Accommodation> accommodations) {
        ArrayList arrayList = null;
        if (accommodations != null) {
            List<? extends Accommodation> list = accommodations;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Accommodation accommodation : list) {
                arrayList2.add(accommodation != null ? DisneyAccommodationKt.toDisneyAccommodation(accommodation) : null);
            }
            arrayList = arrayList2;
        }
        return isAnyDisneyAccommodationCheckedInOrReady(arrayList);
    }

    public boolean isAnyDisneyAccommodationCheckedIn(@Nullable List<? extends Accommodation> accommodations) {
        List<? extends Accommodation> list = accommodations;
        if (list != null && !list.isEmpty()) {
            List<? extends Accommodation> list2 = accommodations;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (Accommodation accommodation : list2) {
                if ((accommodation != null ? accommodation.getStatus() : null) != null && (StringsKt.equals("Checked In", accommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_CHECKING_IN, accommodation.getStatus(), true))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAnyDisneyAccommodationCheckedInForDisneyResortItem(@Nullable List<? extends DisneyAccommodation> accommodations) {
        List<? extends DisneyAccommodation> list = accommodations;
        if (list != null && !list.isEmpty()) {
            List<? extends DisneyAccommodation> list2 = accommodations;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (DisneyAccommodation disneyAccommodation : list2) {
                if ((disneyAccommodation != null ? disneyAccommodation.getStatus() : null) != null && (StringsKt.equals("Checked In", disneyAccommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_CHECKING_IN, disneyAccommodation.getStatus(), true))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAnyDisneyAccommodationCheckedInOrReady(@Nullable List<? extends DisneyAccommodation> accommodations) {
        List<? extends DisneyAccommodation> list = accommodations;
        if (list != null && !list.isEmpty()) {
            List<? extends DisneyAccommodation> list2 = accommodations;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (DisneyAccommodation disneyAccommodation : list2) {
                if ((disneyAccommodation != null ? disneyAccommodation.getStatus() : null) != null && (StringsKt.equals("Checked In", disneyAccommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_ROOM_READY, disneyAccommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_OLCO_ELIGIBLE, disneyAccommodation.getStatus(), true))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isCheckInUpdatable(@NotNull DisneyResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        DisneyOlciEligibility olciEligibility = resortItem.getOlciEligibility();
        return Intrinsics.areEqual(OLCI_STATUS_COMPLETED, olciEligibility != null ? olciEligibility.getStatus() : null) && !this.dateTimeUtils.isOnGoingReservation(resortItem.getStartDateTime(), resortItem.getEndDateTime());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[EDGE_INSN: B:27:0x0079->B:29:0x0085 BREAK  A[LOOP:1: B:22:0x0065->B:42:?]] */
    public boolean isCheckOutEnabled(@Nullable ResortItem resortItem) {
        boolean zIsInTheLastTwoDaysOfReservation;
        if (resortItem != null) {
            Facility facilityFindWithId = ((m) this.facilityRepository.get()).findWithId(resortItem.getFacilityId());
            boolean z = facilityFindWithId != null && facilityFindWithId.hasDisneyOwned();
            if (hasMultipleRooms(resortItem)) {
                List accommodations = resortItem.getAccommodations();
                if (accommodations == null) {
                    zIsInTheLastTwoDaysOfReservation = false;
                    break;
                }
                List list = accommodations;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Boolean.valueOf(this.dateTimeUtils.isInTheLastTwoDaysOfReservation(((Accommodation) it.next()).getDepartureDateTime())));
                }
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            zIsInTheLastTwoDaysOfReservation = false;
                            break;
                        }
                        if (((Boolean) it2.next()).booleanValue()) {
                            zIsInTheLastTwoDaysOfReservation = true;
                            break;
                        }
                    }
                } else {
                    zIsInTheLastTwoDaysOfReservation = false;
                    break;
                }
            } else {
                zIsInTheLastTwoDaysOfReservation = this.dateTimeUtils.isInTheLastTwoDaysOfReservation(resortItem.getEndDateTime());
            }
            if (this.resortConfigurationChecker.isCheckOutEnabled() && isLoggedInUserAdult() && isCurrentGuestPartOfReservation(resortItem.getAccommodations()) && zIsInTheLastTwoDaysOfReservation && z) {
                return true;
            }
        }
        return false;
    }

    public boolean isCurrentGuestPartOfDisneyReservation(@Nullable List<? extends DisneyAccommodation> accommodations) {
        List<? extends DisneyAccommodation> list;
        String xid = this.profileUserInfoManager.getXid();
        if (xid == null || xid.length() == 0 || (list = accommodations) == null || list.isEmpty()) {
            return false;
        }
        g0 g0VarQ = g0.q(accommodations);
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.domain.a
            public final Object invoke(Object obj) {
                return AccessManager.isCurrentGuestPartOfDisneyReservation$lambda$0((DisneyAccommodation) obj);
            }
        };
        g0 g0VarZ = g0VarQ.z(new k() { // from class: com.disney.wdpro.eservices_ui.commons.domain.b
            public final Object apply(Object obj) {
                return AccessManager.isCurrentGuestPartOfDisneyReservation$lambda$1(function1, obj);
            }
        });
        final Function1 function2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.domain.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AccessManager.isCurrentGuestPartOfDisneyReservation$lambda$2(this.a, (Guest) obj));
            }
        };
        return g0VarZ.d(new t() { // from class: com.disney.wdpro.eservices_ui.commons.domain.d
            public final boolean apply(Object obj) {
                return AccessManager.isCurrentGuestPartOfDisneyReservation$lambda$3(function2, obj);
            }
        });
    }

    public boolean isCurrentGuestPartOfReservation(@Nullable List<? extends Accommodation> accommodations) {
        ArrayList arrayList;
        if (accommodations != null) {
            List<? extends Accommodation> list = accommodations;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(DisneyAccommodationKt.toDisneyAccommodation((Accommodation) it.next()));
            }
        } else {
            arrayList = null;
        }
        return isCurrentGuestPartOfDisneyReservation(arrayList);
    }

    public boolean isCurrentGuestPartOfReservationForDisneyResortItem(@Nullable List<? extends DisneyAccommodation> accommodations) {
        return isCurrentGuestPartOfDisneyReservation(accommodations);
    }

    public boolean isDeviceDeactivated() {
        return this.preferencesUtils.isDeviceDeactivated();
    }

    public boolean isDirectToRoomEnabled() {
        return this.resortConfigurationChecker.isDTREnabled();
    }

    public boolean isDisneyResort(@Nullable String facilityId) {
        Facility facilityFindWithId;
        if (facilityId == null || (facilityFindWithId = ((m) this.facilityRepository.get()).findWithId(facilityId)) == null) {
            return false;
        }
        return facilityFindWithId.hasDisneyOwned();
    }

    public boolean isGuestManaged(@Nullable ResortItem resortItem) {
        return this.profileUserInfoManager.isGuestManaged(resortItem);
    }

    public boolean isGuestManagedForDisneyResortItem(@Nullable DisneyResortItem disneyResortItem) {
        return this.profileUserInfoManager.isGuestManagedForDisneyResortItem(disneyResortItem);
    }

    @Nullable
    public ResortItem isGuestPartOfReservationOrManaged(@NotNull List<? extends ResortItem> reservations) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(reservations, CheckInServiceConstantsKt.PATH_RESERVATIONS);
        List<? extends ResortItem> list = reservations;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!isCurrentGuestPartOfReservation(((ResortItem) next).getAccommodations()));
        ResortItem resortItem = (ResortItem) next;
        for (Object obj2 : list) {
            if (isGuestManaged((ResortItem) obj2)) {
                obj = obj2;
                break;
            }
        }
        return resortItem == null ? (ResortItem) obj : resortItem;
    }

    @Nullable
    public DisneyResortItem isGuestPartOfReservationOrManagedForDisneyResortItem(@NotNull List<? extends DisneyResortItem> reservations) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(reservations, CheckInServiceConstantsKt.PATH_RESERVATIONS);
        List<? extends DisneyResortItem> list = reservations;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!isCurrentGuestPartOfReservationForDisneyResortItem(((DisneyResortItem) next).getAccommodations()));
        DisneyResortItem disneyResortItem = (DisneyResortItem) next;
        for (Object obj2 : list) {
            if (isGuestManagedForDisneyResortItem((DisneyResortItem) obj2)) {
                obj = obj2;
                break;
            }
        }
        return disneyResortItem == null ? (DisneyResortItem) obj : disneyResortItem;
    }

    public boolean isLoggedInUserAdult() {
        return this.profileUserInfoManager.isLoggedInUserAdult();
    }

    public boolean isOlciAvailable(@Nullable ResortItem resortItem, boolean hasOlciAccess) {
        return hasOlciAccess && Intrinsics.areEqual(OLCI_STATUS_ACTIVE, getOlciStatus(resortItem));
    }

    public boolean isOlciEnabled() {
        return this.resortConfigurationChecker.isOlciEnabled();
    }

    public boolean isPrimaryOrManagedGuest(@Nullable ResortItem resortItem) {
        if (isGuestManaged(resortItem)) {
            return true;
        }
        return isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null);
    }

    public boolean isPrimaryOrManagedGuestForDisneyResortItem(@Nullable DisneyResortItem disneyResortItem) {
        if (isGuestManagedForDisneyResortItem(disneyResortItem)) {
            return true;
        }
        return isCurrentGuestPartOfReservationForDisneyResortItem(disneyResortItem != null ? disneyResortItem.getAccommodations() : null);
    }

    public boolean isRoomDetailsAvailable(@Nullable ResortItem resortItem) {
        return isRoomDetailsAvailable(resortItem != null ? DisneyResortItemKt.toDisneyResortItem(resortItem) : null);
    }

    public boolean isUpdateCheckInAvailable(@Nullable ResortItem resortItem, boolean hasOlciAccess) {
        if (hasOlciAccess && Intrinsics.areEqual(OLCI_STATUS_COMPLETED, getOlciStatus(resortItem))) {
            return !this.dateTimeUtils.isOnGoingReservation(resortItem != null ? resortItem.getStartDateTime() : null, resortItem != null ? resortItem.getEndDateTime() : null);
        }
        return false;
    }

    public void loadResortConfiguration() {
        this.resortConfigurationHelper.load();
    }

    public boolean shouldDisplayMagicBandCTA(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        return !this.dateTimeUtils.isInTheLastDaysOfReservation(resortItem.getEndDateTime());
    }

    public boolean shouldDisplaySelfEncodeCTA(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        if (!this.dateTimeUtils.isOnGoingReservation(resortItem.getStartDateTime(), resortItem.getEndDateTime()) || !currentUserHasSelfEncodeMagicBandAccess(resortItem)) {
            return false;
        }
        List<? extends Accommodation> accommodations = resortItem.getAccommodations();
        Intrinsics.checkNotNullExpressionValue(accommodations, "getAccommodations(...)");
        return isAnyAccommodationCheckedIn(accommodations);
    }

    public boolean showMagicBandCTA(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        return (isCurrentGuestPartOfReservation(resortItem.getAccommodations()) || isGuestManaged(resortItem)) && this.dateTimeUtils.daysUntil(resortItem.getStartDateTime()) >= 0;
    }

    public void trackOlciWidgetEvent(@Nullable ResortItem resortItem, @NotNull String resortCardLastSync) {
        String facilityId;
        Intrinsics.checkNotNullParameter(resortCardLastSync, "resortCardLastSync");
        m mVar = (m) this.facilityRepository.get();
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            facilityId = "";
        }
        Facility facilityFindWithId = mVar.findWithId(facilityId);
        this.commonNewRelicUtils.trackOlciWidgetEvent(resortItem, Boolean.valueOf(facilityFindWithId != null && facilityFindWithId.hasDisneyOwned()), Boolean.valueOf(isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null)), Boolean.valueOf(isAnyAccommodationCheckedInOrReady(resortItem != null ? resortItem.getAccommodations() : null)), resortCardLastSync);
    }

    public void trackResortStaticContent(@Nullable ResortItem resortItem, @Nullable String cardLocation, @Nullable String cardState, @Nullable String errorCode) {
        this.commonNewRelicUtils.trackResortStaticContent(this.profileUserInfoManager.getSwid(), resortItem, cardLocation, cardState, errorCode);
    }

    public boolean isRoomDetailsAvailable(@Nullable DisneyResortItem disneyResortItem) {
        return disneyResortItem != null && this.dateTimeUtils.isOnGoingReservation(disneyResortItem.getStartDateTime(), disneyResortItem.getEndDateTime()) && isAnyDisneyAccommodationCheckedInOrReady(disneyResortItem.getAccommodations()) && DisneyOlciEligibilityKt.isOlciFlowCompleted(disneyResortItem.getOlciEligibility());
    }

    public boolean currentUserHasDigitalKeyAccess(@Nullable DisneyResortItem disneyResortItem) {
        List<DisneyAccommodation> accommodations;
        if (!this.resortConfigurationChecker.isDKEnabled() || disneyResortItem == null || (accommodations = disneyResortItem.getAccommodations()) == null || accommodations.isEmpty() || !disneyAccommodationSupportDigitalKey(disneyResortItem.getAccommodations())) {
            return false;
        }
        return disneyResortItem.getResortItem() == null || isCurrentGuestPartOfDisneyReservation(disneyResortItem.getAccommodations());
    }

    public boolean isCheckInUpdatable(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        try {
            return Intrinsics.areEqual(resortItem.getOlciEligibility().getStatus(), OLCI_STATUS_COMPLETED) && !this.dateTimeUtils.isOnGoingReservation(resortItem.getStartDateTime(), resortItem.getEndDateTime());
        } catch (Exception unused) {
        }
    }
}
