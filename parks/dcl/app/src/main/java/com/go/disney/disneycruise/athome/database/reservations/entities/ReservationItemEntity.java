package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.model.reservation.ActivityBook;
import com.go.disney.disneycruise.athome.model.reservation.CelebrationRequest;
import com.go.disney.disneycruise.athome.model.reservation.DietaryRequests;
import com.go.disney.disneycruise.athome.model.reservation.DineSeatingPreference;
import com.go.disney.disneycruise.athome.model.reservation.Guest;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.OnlineCheckIn;
import com.go.disney.disneycruise.athome.model.reservation.PrepaidGratuities;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: compiled from: ReservationItemEntity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008c\u0001B±\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010%\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0007\u0012\b\u0010(\u001a\u0004\u0018\u00010)\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010-\u0012\b\u0010.\u001a\u0004\u0018\u00010/\u0012\b\u00100\u001a\u0004\u0018\u000101¢\u0006\u0004\b2\u00103J\u0006\u0010e\u001a\u00020fJ\t\u0010g\u001a\u00020\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010i\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010j\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010k\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010l\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010m\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00109J\u000b\u0010n\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010p\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00109J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010!HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0007HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010)HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010-HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010/HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u000101HÆ\u0003Jô\u0002\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010'\u001a\u00020\u00072\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u000101HÆ\u0001¢\u0006\u0003\u0010\u0086\u0001J\u0015\u0010\u0087\u0001\u001a\u00020\u00072\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u0089\u0001\u001a\u00030\u008a\u0001HÖ\u0001J\n\u0010\u008b\u0001\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010:\u001a\u0004\b;\u00109R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010:\u001a\u0004\b<\u00109R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010:\u001a\u0004\b=\u00109R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010:\u001a\u0004\b>\u00109R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010@R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010:\u001a\u0004\bB\u00109R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u00105R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u00105R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0016\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u00105R\u0018\u0010 \u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0016\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u00105R\u0018\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u00105R\u0018\u0010$\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00105R\u0011\u0010'\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0018\u0010(\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0018\u0010*\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0018\u0010,\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0018\u0010.\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0018\u00100\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010d¨\u0006\u008d\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationItemEntity;", "", "id", "", "bookActivities", "Lcom/go/disney/disneycruise/athome/model/reservation/ActivityBook;", "canViewFlight", "", "canViewActivities", "canViewHealthCard", "canViewKnowGo", "canViewInsurance", "celebrationRequests", "Lcom/go/disney/disneycruise/athome/model/reservation/CelebrationRequest;", "childAmenities", "closed", "confirmationNumber", "dietaryRequests", "Lcom/go/disney/disneycruise/athome/model/reservation/DietaryRequests;", "dineSeatingPreference", "Lcom/go/disney/disneycruise/athome/model/reservation/DineSeatingPreference;", AnalyticsConstants.END_DATE_REASON, "guests", "", "Lcom/go/disney/disneycruise/athome/model/reservation/Guest;", "invoice", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/InvoiceEntity;", OTUXParamsKeys.OT_UX_LINKS, "Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkEntity;", "onlineCheckin", "Lcom/go/disney/disneycruise/athome/model/reservation/OnlineCheckIn;", "reservationType", "sailingAsset", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/SailingAssetEntity;", "sailingId", AnalyticsConstants.START_DATE_REASON, "stateroom", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ItemStateroomEntity;", "status", "selected", "magicBand", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/MagicBandEntity;", "prepaidGratuities", "Lcom/go/disney/disneycruise/athome/model/reservation/PrepaidGratuities;", "specialRequestsOrServices", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestOrServicesEntity;", "prohibitedItems", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ProhibitedItemsContentEntity;", "portArrival", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ContentEntity;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/ActivityBook;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/athome/model/reservation/CelebrationRequest;Lcom/go/disney/disneycruise/athome/model/reservation/CelebrationRequest;Ljava/lang/Boolean;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/DietaryRequests;Lcom/go/disney/disneycruise/athome/model/reservation/DineSeatingPreference;Ljava/lang/String;Ljava/util/List;Lcom/go/disney/disneycruise/athome/database/reservations/entities/InvoiceEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkEntity;Lcom/go/disney/disneycruise/athome/model/reservation/OnlineCheckIn;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SailingAssetEntity;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/database/reservations/entities/ItemStateroomEntity;Ljava/lang/String;ZLcom/go/disney/disneycruise/athome/database/reservations/entities/MagicBandEntity;Lcom/go/disney/disneycruise/athome/model/reservation/PrepaidGratuities;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestOrServicesEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/ProhibitedItemsContentEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/ContentEntity;)V", "getId", "()Ljava/lang/String;", "getBookActivities", "()Lcom/go/disney/disneycruise/athome/model/reservation/ActivityBook;", "getCanViewFlight", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanViewActivities", "getCanViewHealthCard", "getCanViewKnowGo", "getCanViewInsurance", "getCelebrationRequests", "()Lcom/go/disney/disneycruise/athome/model/reservation/CelebrationRequest;", "getChildAmenities", "getClosed", "getConfirmationNumber", "getDietaryRequests", "()Lcom/go/disney/disneycruise/athome/model/reservation/DietaryRequests;", "getDineSeatingPreference", "()Lcom/go/disney/disneycruise/athome/model/reservation/DineSeatingPreference;", "getEndDate", "getGuests", "()Ljava/util/List;", "getInvoice", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/InvoiceEntity;", "getLinks", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkEntity;", "getOnlineCheckin", "()Lcom/go/disney/disneycruise/athome/model/reservation/OnlineCheckIn;", "getReservationType", "getSailingAsset", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/SailingAssetEntity;", "getSailingId", "getStartDate", "getStateroom", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/ItemStateroomEntity;", "getStatus", "getSelected", "()Z", "getMagicBand", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/MagicBandEntity;", "getPrepaidGratuities", "()Lcom/go/disney/disneycruise/athome/model/reservation/PrepaidGratuities;", "getSpecialRequestsOrServices", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestOrServicesEntity;", "getProhibitedItems", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/ProhibitedItemsContentEntity;", "getPortArrival", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/ContentEntity;", "toItem", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/ActivityBook;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/athome/model/reservation/CelebrationRequest;Lcom/go/disney/disneycruise/athome/model/reservation/CelebrationRequest;Ljava/lang/Boolean;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/DietaryRequests;Lcom/go/disney/disneycruise/athome/model/reservation/DineSeatingPreference;Ljava/lang/String;Ljava/util/List;Lcom/go/disney/disneycruise/athome/database/reservations/entities/InvoiceEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/LinkEntity;Lcom/go/disney/disneycruise/athome/model/reservation/OnlineCheckIn;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SailingAssetEntity;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/database/reservations/entities/ItemStateroomEntity;Ljava/lang/String;ZLcom/go/disney/disneycruise/athome/database/reservations/entities/MagicBandEntity;Lcom/go/disney/disneycruise/athome/model/reservation/PrepaidGratuities;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestOrServicesEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/ProhibitedItemsContentEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/ContentEntity;)Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationItemEntity;", "equals", "other", "hashCode", "", "toString", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
public final /* data */ class ReservationItemEntity {
    private final ActivityBook bookActivities;
    private final Boolean canViewActivities;
    private final Boolean canViewFlight;
    private final Boolean canViewHealthCard;
    private final Boolean canViewInsurance;
    private final Boolean canViewKnowGo;
    private final CelebrationRequest celebrationRequests;
    private final CelebrationRequest childAmenities;
    private final Boolean closed;
    private final String confirmationNumber;
    private final DietaryRequests dietaryRequests;
    private final DineSeatingPreference dineSeatingPreference;
    private final String endDate;
    private final List<Guest> guests;
    private final String id;
    private final InvoiceEntity invoice;
    private final LinkEntity links;
    private final MagicBandEntity magicBand;
    private final OnlineCheckIn onlineCheckin;
    private final ContentEntity portArrival;
    private final PrepaidGratuities prepaidGratuities;
    private final ProhibitedItemsContentEntity prohibitedItems;
    private final String reservationType;
    private final SailingAssetEntity sailingAsset;
    private final String sailingId;
    private final boolean selected;
    private final SpecialRequestOrServicesEntity specialRequestsOrServices;
    private final String startDate;
    private final ItemStateroomEntity stateroom;
    private final String status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReservationItemEntity copy$default(ReservationItemEntity reservationItemEntity, String str, ActivityBook activityBook, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, CelebrationRequest celebrationRequest, CelebrationRequest celebrationRequest2, Boolean bool6, String str2, DietaryRequests dietaryRequests, DineSeatingPreference dineSeatingPreference, String str3, List list, InvoiceEntity invoiceEntity, LinkEntity linkEntity, OnlineCheckIn onlineCheckIn, String str4, SailingAssetEntity sailingAssetEntity, String str5, String str6, ItemStateroomEntity itemStateroomEntity, String str7, boolean z, MagicBandEntity magicBandEntity, PrepaidGratuities prepaidGratuities, SpecialRequestOrServicesEntity specialRequestOrServicesEntity, ProhibitedItemsContentEntity prohibitedItemsContentEntity, ContentEntity contentEntity, int i, Object obj) {
        ContentEntity contentEntity2;
        ProhibitedItemsContentEntity prohibitedItemsContentEntity2;
        String str8 = (i & 1) != 0 ? reservationItemEntity.id : str;
        ActivityBook activityBook2 = (i & 2) != 0 ? reservationItemEntity.bookActivities : activityBook;
        Boolean bool7 = (i & 4) != 0 ? reservationItemEntity.canViewFlight : bool;
        Boolean bool8 = (i & 8) != 0 ? reservationItemEntity.canViewActivities : bool2;
        Boolean bool9 = (i & 16) != 0 ? reservationItemEntity.canViewHealthCard : bool3;
        Boolean bool10 = (i & 32) != 0 ? reservationItemEntity.canViewKnowGo : bool4;
        Boolean bool11 = (i & 64) != 0 ? reservationItemEntity.canViewInsurance : bool5;
        CelebrationRequest celebrationRequest3 = (i & 128) != 0 ? reservationItemEntity.celebrationRequests : celebrationRequest;
        CelebrationRequest celebrationRequest4 = (i & 256) != 0 ? reservationItemEntity.childAmenities : celebrationRequest2;
        Boolean bool12 = (i & 512) != 0 ? reservationItemEntity.closed : bool6;
        String str9 = (i & 1024) != 0 ? reservationItemEntity.confirmationNumber : str2;
        DietaryRequests dietaryRequests2 = (i & 2048) != 0 ? reservationItemEntity.dietaryRequests : dietaryRequests;
        DineSeatingPreference dineSeatingPreference2 = (i & 4096) != 0 ? reservationItemEntity.dineSeatingPreference : dineSeatingPreference;
        String str10 = (i & 8192) != 0 ? reservationItemEntity.endDate : str3;
        String str11 = str8;
        List list2 = (i & 16384) != 0 ? reservationItemEntity.guests : list;
        InvoiceEntity invoiceEntity2 = (i & 32768) != 0 ? reservationItemEntity.invoice : invoiceEntity;
        LinkEntity linkEntity2 = (i & 65536) != 0 ? reservationItemEntity.links : linkEntity;
        OnlineCheckIn onlineCheckIn2 = (i & PKIFailureInfo.unsupportedVersion) != 0 ? reservationItemEntity.onlineCheckin : onlineCheckIn;
        String str12 = (i & PKIFailureInfo.transactionIdInUse) != 0 ? reservationItemEntity.reservationType : str4;
        SailingAssetEntity sailingAssetEntity2 = (i & 524288) != 0 ? reservationItemEntity.sailingAsset : sailingAssetEntity;
        String str13 = (i & 1048576) != 0 ? reservationItemEntity.sailingId : str5;
        String str14 = (i & PKIFailureInfo.badSenderNonce) != 0 ? reservationItemEntity.startDate : str6;
        ItemStateroomEntity itemStateroomEntity2 = (i & 4194304) != 0 ? reservationItemEntity.stateroom : itemStateroomEntity;
        String str15 = (i & 8388608) != 0 ? reservationItemEntity.status : str7;
        boolean z2 = (i & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? reservationItemEntity.selected : z;
        MagicBandEntity magicBandEntity2 = (i & 33554432) != 0 ? reservationItemEntity.magicBand : magicBandEntity;
        PrepaidGratuities prepaidGratuities2 = (i & 67108864) != 0 ? reservationItemEntity.prepaidGratuities : prepaidGratuities;
        SpecialRequestOrServicesEntity specialRequestOrServicesEntity2 = (i & 134217728) != 0 ? reservationItemEntity.specialRequestsOrServices : specialRequestOrServicesEntity;
        ProhibitedItemsContentEntity prohibitedItemsContentEntity3 = (i & 268435456) != 0 ? reservationItemEntity.prohibitedItems : prohibitedItemsContentEntity;
        if ((i & PKIFailureInfo.duplicateCertReq) != 0) {
            prohibitedItemsContentEntity2 = prohibitedItemsContentEntity3;
            contentEntity2 = reservationItemEntity.portArrival;
        } else {
            contentEntity2 = contentEntity;
            prohibitedItemsContentEntity2 = prohibitedItemsContentEntity3;
        }
        return reservationItemEntity.copy(str11, activityBook2, bool7, bool8, bool9, bool10, bool11, celebrationRequest3, celebrationRequest4, bool12, str9, dietaryRequests2, dineSeatingPreference2, str10, list2, invoiceEntity2, linkEntity2, onlineCheckIn2, str12, sailingAssetEntity2, str13, str14, itemStateroomEntity2, str15, z2, magicBandEntity2, prepaidGratuities2, specialRequestOrServicesEntity2, prohibitedItemsContentEntity2, contentEntity2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DietaryRequests getDietaryRequests() {
        return this.dietaryRequests;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DineSeatingPreference getDineSeatingPreference() {
        return this.dineSeatingPreference;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    public final List<Guest> component15() {
        return this.guests;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final InvoiceEntity getInvoice() {
        return this.invoice;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final LinkEntity getLinks() {
        return this.links;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final OnlineCheckIn getOnlineCheckin() {
        return this.onlineCheckin;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getReservationType() {
        return this.reservationType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ActivityBook getBookActivities() {
        return this.bookActivities;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final SailingAssetEntity getSailingAsset() {
        return this.sailingAsset;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSailingId() {
        return this.sailingId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final ItemStateroomEntity getStateroom() {
        return this.stateroom;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final MagicBandEntity getMagicBand() {
        return this.magicBand;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final PrepaidGratuities getPrepaidGratuities() {
        return this.prepaidGratuities;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final SpecialRequestOrServicesEntity getSpecialRequestsOrServices() {
        return this.specialRequestsOrServices;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final ProhibitedItemsContentEntity getProhibitedItems() {
        return this.prohibitedItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getCanViewFlight() {
        return this.canViewFlight;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final ContentEntity getPortArrival() {
        return this.portArrival;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getCanViewActivities() {
        return this.canViewActivities;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getCanViewHealthCard() {
        return this.canViewHealthCard;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getCanViewKnowGo() {
        return this.canViewKnowGo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getCanViewInsurance() {
        return this.canViewInsurance;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CelebrationRequest getCelebrationRequests() {
        return this.celebrationRequests;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CelebrationRequest getChildAmenities() {
        return this.childAmenities;
    }

    public final ReservationItemEntity copy(String id, ActivityBook bookActivities, Boolean canViewFlight, Boolean canViewActivities, Boolean canViewHealthCard, Boolean canViewKnowGo, Boolean canViewInsurance, CelebrationRequest celebrationRequests, CelebrationRequest childAmenities, Boolean closed, String confirmationNumber, DietaryRequests dietaryRequests, DineSeatingPreference dineSeatingPreference, String endDate, List<? extends Guest> guests, InvoiceEntity invoice, LinkEntity links, OnlineCheckIn onlineCheckin, String reservationType, SailingAssetEntity sailingAsset, String sailingId, String startDate, ItemStateroomEntity stateroom, String status, boolean selected, MagicBandEntity magicBand, PrepaidGratuities prepaidGratuities, SpecialRequestOrServicesEntity specialRequestsOrServices, ProhibitedItemsContentEntity prohibitedItems, ContentEntity portArrival) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(reservationType, "reservationType");
        Intrinsics.checkNotNullParameter(sailingId, "sailingId");
        return new ReservationItemEntity(id, bookActivities, canViewFlight, canViewActivities, canViewHealthCard, canViewKnowGo, canViewInsurance, celebrationRequests, childAmenities, closed, confirmationNumber, dietaryRequests, dineSeatingPreference, endDate, guests, invoice, links, onlineCheckin, reservationType, sailingAsset, sailingId, startDate, stateroom, status, selected, magicBand, prepaidGratuities, specialRequestsOrServices, prohibitedItems, portArrival);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationItemEntity)) {
            return false;
        }
        ReservationItemEntity reservationItemEntity = (ReservationItemEntity) other;
        return Intrinsics.areEqual(this.id, reservationItemEntity.id) && Intrinsics.areEqual(this.bookActivities, reservationItemEntity.bookActivities) && Intrinsics.areEqual(this.canViewFlight, reservationItemEntity.canViewFlight) && Intrinsics.areEqual(this.canViewActivities, reservationItemEntity.canViewActivities) && Intrinsics.areEqual(this.canViewHealthCard, reservationItemEntity.canViewHealthCard) && Intrinsics.areEqual(this.canViewKnowGo, reservationItemEntity.canViewKnowGo) && Intrinsics.areEqual(this.canViewInsurance, reservationItemEntity.canViewInsurance) && Intrinsics.areEqual(this.celebrationRequests, reservationItemEntity.celebrationRequests) && Intrinsics.areEqual(this.childAmenities, reservationItemEntity.childAmenities) && Intrinsics.areEqual(this.closed, reservationItemEntity.closed) && Intrinsics.areEqual(this.confirmationNumber, reservationItemEntity.confirmationNumber) && Intrinsics.areEqual(this.dietaryRequests, reservationItemEntity.dietaryRequests) && Intrinsics.areEqual(this.dineSeatingPreference, reservationItemEntity.dineSeatingPreference) && Intrinsics.areEqual(this.endDate, reservationItemEntity.endDate) && Intrinsics.areEqual(this.guests, reservationItemEntity.guests) && Intrinsics.areEqual(this.invoice, reservationItemEntity.invoice) && Intrinsics.areEqual(this.links, reservationItemEntity.links) && Intrinsics.areEqual(this.onlineCheckin, reservationItemEntity.onlineCheckin) && Intrinsics.areEqual(this.reservationType, reservationItemEntity.reservationType) && Intrinsics.areEqual(this.sailingAsset, reservationItemEntity.sailingAsset) && Intrinsics.areEqual(this.sailingId, reservationItemEntity.sailingId) && Intrinsics.areEqual(this.startDate, reservationItemEntity.startDate) && Intrinsics.areEqual(this.stateroom, reservationItemEntity.stateroom) && Intrinsics.areEqual(this.status, reservationItemEntity.status) && this.selected == reservationItemEntity.selected && Intrinsics.areEqual(this.magicBand, reservationItemEntity.magicBand) && Intrinsics.areEqual(this.prepaidGratuities, reservationItemEntity.prepaidGratuities) && Intrinsics.areEqual(this.specialRequestsOrServices, reservationItemEntity.specialRequestsOrServices) && Intrinsics.areEqual(this.prohibitedItems, reservationItemEntity.prohibitedItems) && Intrinsics.areEqual(this.portArrival, reservationItemEntity.portArrival);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        ActivityBook activityBook = this.bookActivities;
        int iHashCode2 = (iHashCode + (activityBook == null ? 0 : activityBook.hashCode())) * 31;
        Boolean bool = this.canViewFlight;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canViewActivities;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.canViewHealthCard;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.canViewKnowGo;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.canViewInsurance;
        int iHashCode7 = (iHashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        CelebrationRequest celebrationRequest = this.celebrationRequests;
        int iHashCode8 = (iHashCode7 + (celebrationRequest == null ? 0 : celebrationRequest.hashCode())) * 31;
        CelebrationRequest celebrationRequest2 = this.childAmenities;
        int iHashCode9 = (iHashCode8 + (celebrationRequest2 == null ? 0 : celebrationRequest2.hashCode())) * 31;
        Boolean bool6 = this.closed;
        int iHashCode10 = (iHashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str = this.confirmationNumber;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        DietaryRequests dietaryRequests = this.dietaryRequests;
        int iHashCode12 = (iHashCode11 + (dietaryRequests == null ? 0 : dietaryRequests.hashCode())) * 31;
        DineSeatingPreference dineSeatingPreference = this.dineSeatingPreference;
        int iHashCode13 = (iHashCode12 + (dineSeatingPreference == null ? 0 : dineSeatingPreference.hashCode())) * 31;
        String str2 = this.endDate;
        int iHashCode14 = (((iHashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.guests.hashCode()) * 31;
        InvoiceEntity invoiceEntity = this.invoice;
        int iHashCode15 = (iHashCode14 + (invoiceEntity == null ? 0 : invoiceEntity.hashCode())) * 31;
        LinkEntity linkEntity = this.links;
        int iHashCode16 = (iHashCode15 + (linkEntity == null ? 0 : linkEntity.hashCode())) * 31;
        OnlineCheckIn onlineCheckIn = this.onlineCheckin;
        int iHashCode17 = (((iHashCode16 + (onlineCheckIn == null ? 0 : onlineCheckIn.hashCode())) * 31) + this.reservationType.hashCode()) * 31;
        SailingAssetEntity sailingAssetEntity = this.sailingAsset;
        int iHashCode18 = (((iHashCode17 + (sailingAssetEntity == null ? 0 : sailingAssetEntity.hashCode())) * 31) + this.sailingId.hashCode()) * 31;
        String str3 = this.startDate;
        int iHashCode19 = (iHashCode18 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ItemStateroomEntity itemStateroomEntity = this.stateroom;
        int iHashCode20 = (iHashCode19 + (itemStateroomEntity == null ? 0 : itemStateroomEntity.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode21 = (((iHashCode20 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31;
        MagicBandEntity magicBandEntity = this.magicBand;
        int iHashCode22 = (iHashCode21 + (magicBandEntity == null ? 0 : magicBandEntity.hashCode())) * 31;
        PrepaidGratuities prepaidGratuities = this.prepaidGratuities;
        int iHashCode23 = (iHashCode22 + (prepaidGratuities == null ? 0 : prepaidGratuities.hashCode())) * 31;
        SpecialRequestOrServicesEntity specialRequestOrServicesEntity = this.specialRequestsOrServices;
        int iHashCode24 = (iHashCode23 + (specialRequestOrServicesEntity == null ? 0 : specialRequestOrServicesEntity.hashCode())) * 31;
        ProhibitedItemsContentEntity prohibitedItemsContentEntity = this.prohibitedItems;
        int iHashCode25 = (iHashCode24 + (prohibitedItemsContentEntity == null ? 0 : prohibitedItemsContentEntity.hashCode())) * 31;
        ContentEntity contentEntity = this.portArrival;
        return iHashCode25 + (contentEntity != null ? contentEntity.hashCode() : 0);
    }

    public String toString() {
        return "ReservationItemEntity(id=" + this.id + ", bookActivities=" + this.bookActivities + ", canViewFlight=" + this.canViewFlight + ", canViewActivities=" + this.canViewActivities + ", canViewHealthCard=" + this.canViewHealthCard + ", canViewKnowGo=" + this.canViewKnowGo + ", canViewInsurance=" + this.canViewInsurance + ", celebrationRequests=" + this.celebrationRequests + ", childAmenities=" + this.childAmenities + ", closed=" + this.closed + ", confirmationNumber=" + this.confirmationNumber + ", dietaryRequests=" + this.dietaryRequests + ", dineSeatingPreference=" + this.dineSeatingPreference + ", endDate=" + this.endDate + ", guests=" + this.guests + ", invoice=" + this.invoice + ", links=" + this.links + ", onlineCheckin=" + this.onlineCheckin + ", reservationType=" + this.reservationType + ", sailingAsset=" + this.sailingAsset + ", sailingId=" + this.sailingId + ", startDate=" + this.startDate + ", stateroom=" + this.stateroom + ", status=" + this.status + ", selected=" + this.selected + ", magicBand=" + this.magicBand + ", prepaidGratuities=" + this.prepaidGratuities + ", specialRequestsOrServices=" + this.specialRequestsOrServices + ", prohibitedItems=" + this.prohibitedItems + ", portArrival=" + this.portArrival + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReservationItemEntity(String id, ActivityBook activityBook, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, CelebrationRequest celebrationRequest, CelebrationRequest celebrationRequest2, Boolean bool6, String str, DietaryRequests dietaryRequests, DineSeatingPreference dineSeatingPreference, String str2, List<? extends Guest> guests, InvoiceEntity invoiceEntity, LinkEntity linkEntity, OnlineCheckIn onlineCheckIn, String reservationType, SailingAssetEntity sailingAssetEntity, String sailingId, String str3, ItemStateroomEntity itemStateroomEntity, String str4, boolean z, MagicBandEntity magicBandEntity, PrepaidGratuities prepaidGratuities, SpecialRequestOrServicesEntity specialRequestOrServicesEntity, ProhibitedItemsContentEntity prohibitedItemsContentEntity, ContentEntity contentEntity) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(reservationType, "reservationType");
        Intrinsics.checkNotNullParameter(sailingId, "sailingId");
        this.id = id;
        this.bookActivities = activityBook;
        this.canViewFlight = bool;
        this.canViewActivities = bool2;
        this.canViewHealthCard = bool3;
        this.canViewKnowGo = bool4;
        this.canViewInsurance = bool5;
        this.celebrationRequests = celebrationRequest;
        this.childAmenities = celebrationRequest2;
        this.closed = bool6;
        this.confirmationNumber = str;
        this.dietaryRequests = dietaryRequests;
        this.dineSeatingPreference = dineSeatingPreference;
        this.endDate = str2;
        this.guests = guests;
        this.invoice = invoiceEntity;
        this.links = linkEntity;
        this.onlineCheckin = onlineCheckIn;
        this.reservationType = reservationType;
        this.sailingAsset = sailingAssetEntity;
        this.sailingId = sailingId;
        this.startDate = str3;
        this.stateroom = itemStateroomEntity;
        this.status = str4;
        this.selected = z;
        this.magicBand = magicBandEntity;
        this.prepaidGratuities = prepaidGratuities;
        this.specialRequestsOrServices = specialRequestOrServicesEntity;
        this.prohibitedItems = prohibitedItemsContentEntity;
        this.portArrival = contentEntity;
    }

    public /* synthetic */ ReservationItemEntity(String str, ActivityBook activityBook, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, CelebrationRequest celebrationRequest, CelebrationRequest celebrationRequest2, Boolean bool6, String str2, DietaryRequests dietaryRequests, DineSeatingPreference dineSeatingPreference, String str3, List list, InvoiceEntity invoiceEntity, LinkEntity linkEntity, OnlineCheckIn onlineCheckIn, String str4, SailingAssetEntity sailingAssetEntity, String str5, String str6, ItemStateroomEntity itemStateroomEntity, String str7, boolean z, MagicBandEntity magicBandEntity, PrepaidGratuities prepaidGratuities, SpecialRequestOrServicesEntity specialRequestOrServicesEntity, ProhibitedItemsContentEntity prohibitedItemsContentEntity, ContentEntity contentEntity, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, activityBook, bool, bool2, bool3, bool4, bool5, celebrationRequest, celebrationRequest2, bool6, str2, dietaryRequests, dineSeatingPreference, str3, list, invoiceEntity, linkEntity, onlineCheckIn, str4, sailingAssetEntity, str5, str6, itemStateroomEntity, str7, (i & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? false : z, magicBandEntity, prepaidGratuities, specialRequestOrServicesEntity, prohibitedItemsContentEntity, contentEntity);
    }

    public final String getId() {
        return this.id;
    }

    public final ActivityBook getBookActivities() {
        return this.bookActivities;
    }

    public final Boolean getCanViewFlight() {
        return this.canViewFlight;
    }

    public final Boolean getCanViewActivities() {
        return this.canViewActivities;
    }

    public final Boolean getCanViewHealthCard() {
        return this.canViewHealthCard;
    }

    public final Boolean getCanViewKnowGo() {
        return this.canViewKnowGo;
    }

    public final Boolean getCanViewInsurance() {
        return this.canViewInsurance;
    }

    public final CelebrationRequest getCelebrationRequests() {
        return this.celebrationRequests;
    }

    public final CelebrationRequest getChildAmenities() {
        return this.childAmenities;
    }

    public final Boolean getClosed() {
        return this.closed;
    }

    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final DietaryRequests getDietaryRequests() {
        return this.dietaryRequests;
    }

    public final DineSeatingPreference getDineSeatingPreference() {
        return this.dineSeatingPreference;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final List<Guest> getGuests() {
        return this.guests;
    }

    public final InvoiceEntity getInvoice() {
        return this.invoice;
    }

    public final LinkEntity getLinks() {
        return this.links;
    }

    public final OnlineCheckIn getOnlineCheckin() {
        return this.onlineCheckin;
    }

    public final String getReservationType() {
        return this.reservationType;
    }

    public final SailingAssetEntity getSailingAsset() {
        return this.sailingAsset;
    }

    public final String getSailingId() {
        return this.sailingId;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final ItemStateroomEntity getStateroom() {
        return this.stateroom;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final MagicBandEntity getMagicBand() {
        return this.magicBand;
    }

    public final PrepaidGratuities getPrepaidGratuities() {
        return this.prepaidGratuities;
    }

    public final SpecialRequestOrServicesEntity getSpecialRequestsOrServices() {
        return this.specialRequestsOrServices;
    }

    public final ProhibitedItemsContentEntity getProhibitedItems() {
        return this.prohibitedItems;
    }

    public final ContentEntity getPortArrival() {
        return this.portArrival;
    }

    public final Item toItem() {
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, this), (Class<Object>) Item.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Item) objFromJson;
    }

    /* JADX INFO: compiled from: ReservationItemEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationItemEntity$Companion;", "", "<init>", "()V", "fromItem", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationItemEntity;", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ReservationItemEntity fromItem(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Gson gson = new Gson();
            Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, item), (Class<Object>) ReservationItemEntity.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (ReservationItemEntity) objFromJson;
        }
    }
}
