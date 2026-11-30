package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import mw.h2;
import mw.p1;
import mw.r1;
import mw.t1;
import mw.v1;
import mw.x1;
import mw.z1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b/\u00100J\u0011\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0014¢\u0006\u0004\b5\u00106J\u0011\u00108\u001a\u0004\u0018\u000107H\u0014¢\u0006\u0004\b8\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010:H\u0014¢\u0006\u0004\b;\u0010<J\u0011\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0014¢\u0006\u0004\bA\u0010BJ\u0011\u0010D\u001a\u0004\u0018\u00010CH\u0014¢\u0006\u0004\bD\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0014¢\u0006\u0004\bG\u0010HJ\u0011\u0010J\u001a\u0004\u0018\u00010IH\u0014¢\u0006\u0004\bJ\u0010KR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00190L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001c0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010NR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001f0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010NR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\"0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010NR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020%0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020(0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010NR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020+0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010NR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020.0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010NR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u0002010L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010NR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u0002040L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010NR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u0002070L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010NR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020:0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010NR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010NR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020=0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010NR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020@0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010NR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020C0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010NR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020F0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010NR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020I0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010N¨\u0006a"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryDatabase_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", C4Constants.LogDomain.DEFAULT, "clearAllTables", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", C4Constants.LogDomain.DEFAULT, "getRequiredTypeConverterClasses", "()Ljava/util/Map;", C4Constants.LogDomain.DEFAULT, "Lb9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lmw/u;", "l", "()Lmw/u;", "Lmw/z1;", "t", "()Lmw/z1;", "Lmw/c;", "f", "()Lmw/c;", "Lmw/n;", "k", "()Lmw/n;", "Lmw/a;", "e", "()Lmw/a;", "Lmw/h;", "g", "()Lmw/h;", "Lmw/f;", "h", "()Lmw/f;", "Lmw/n1;", "n", "()Lmw/n1;", "Lmw/r1;", "p", "()Lmw/r1;", "Lmw/t1;", "q", "()Lmw/t1;", "Lmw/l1;", "m", "()Lmw/l1;", "Lmw/p1;", "o", "()Lmw/p1;", "Lmw/l;", "j", "()Lmw/l;", "Lmw/h2;", "u", "()Lmw/h2;", "Lmw/j;", "i", "()Lmw/j;", "Lmw/v1;", "r", "()Lmw/v1;", "Lmw/x1;", "s", "()Lmw/x1;", "Lkotlin/Lazy;", "_itineraryCacheDao", "Lkotlin/Lazy;", "_resortItemDao", "_dlrResortItemDao", "_guestDao", "_diningItemDao", "_fastPassItemDao", "_fDSItemDao", "_lineEntitlementItemDao", "_nonBookableItemDao", "_personalScheduleItemDao", "_itineraryFacilityItemDao", "_nDREItemDao", "Lnw/a;", "_itineraryResponseDao", "_geniePlusItemDao", "_virtualQueueItemDao", "_flexEntitlementItemDao", "_premiumEntitlementItemDao", "_resortHotelBenefitItemDao", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ItineraryDatabase_Impl extends ItineraryDatabase {
    private final Lazy<mw.u> _itineraryCacheDao = LazyKt.lazy(new Function0() { // from class: mw.t0
        public final Object invoke() {
            return ItineraryDatabase_Impl.U(this.a);
        }
    });
    private final Lazy<z1> _resortItemDao = LazyKt.lazy(new Function0() { // from class: mw.k1
        public final Object invoke() {
            return ItineraryDatabase_Impl.d0(this.a);
        }
    });
    private final Lazy<mw.c> _dlrResortItemDao = LazyKt.lazy(new Function0() { // from class: mw.u0
        public final Object invoke() {
            return ItineraryDatabase_Impl.O(this.a);
        }
    });
    private final Lazy<mw.n> _guestDao = LazyKt.lazy(new Function0() { // from class: mw.v0
        public final Object invoke() {
            return ItineraryDatabase_Impl.T(this.a);
        }
    });
    private final Lazy<mw.a> _diningItemDao = LazyKt.lazy(new Function0() { // from class: mw.w0
        public final Object invoke() {
            return ItineraryDatabase_Impl.N(this.a);
        }
    });
    private final Lazy<mw.h> _fastPassItemDao = LazyKt.lazy(new Function0() { // from class: mw.x0
        public final Object invoke() {
            return ItineraryDatabase_Impl.Q(this.a);
        }
    });
    private final Lazy<mw.f> _fDSItemDao = LazyKt.lazy(new Function0() { // from class: mw.y0
        public final Object invoke() {
            return ItineraryDatabase_Impl.P(this.a);
        }
    });
    private final Lazy<mw.n1> _lineEntitlementItemDao = LazyKt.lazy(new Function0() { // from class: mw.z0
        public final Object invoke() {
            return ItineraryDatabase_Impl.X(this.a);
        }
    });
    private final Lazy<r1> _nonBookableItemDao = LazyKt.lazy(new Function0() { // from class: mw.a1
        public final Object invoke() {
            return ItineraryDatabase_Impl.Z(this.a);
        }
    });
    private final Lazy<t1> _personalScheduleItemDao = LazyKt.lazy(new Function0() { // from class: mw.b1
        public final Object invoke() {
            return ItineraryDatabase_Impl.a0(this.a);
        }
    });
    private final Lazy<mw.l1> _itineraryFacilityItemDao = LazyKt.lazy(new Function0() { // from class: mw.c1
        public final Object invoke() {
            return ItineraryDatabase_Impl.V(this.a);
        }
    });
    private final Lazy<p1> _nDREItemDao = LazyKt.lazy(new Function0() { // from class: mw.d1
        public final Object invoke() {
            return ItineraryDatabase_Impl.Y(this.a);
        }
    });
    private final Lazy<nw.a> _itineraryResponseDao = LazyKt.lazy(new Function0() { // from class: mw.e1
        public final Object invoke() {
            return ItineraryDatabase_Impl.W(this.a);
        }
    });
    private final Lazy<mw.l> _geniePlusItemDao = LazyKt.lazy(new Function0() { // from class: mw.f1
        public final Object invoke() {
            return ItineraryDatabase_Impl.S(this.a);
        }
    });
    private final Lazy<h2> _virtualQueueItemDao = LazyKt.lazy(new Function0() { // from class: mw.g1
        public final Object invoke() {
            return ItineraryDatabase_Impl.e0(this.a);
        }
    });
    private final Lazy<mw.j> _flexEntitlementItemDao = LazyKt.lazy(new Function0() { // from class: mw.h1
        public final Object invoke() {
            return ItineraryDatabase_Impl.R(this.a);
        }
    });
    private final Lazy<v1> _premiumEntitlementItemDao = LazyKt.lazy(new Function0() { // from class: mw.i1
        public final Object invoke() {
            return ItineraryDatabase_Impl.b0(this.a);
        }
    });
    private final Lazy<x1> _resortHotelBenefitItemDao = LazyKt.lazy(new Function0() { // from class: mw.j1
        public final Object invoke() {
            return ItineraryDatabase_Impl.c0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/itinerary_cache/domain/interactor/ItineraryDatabase_Impl$a", "Landroidx/room/m0;", "Lj9/b;", "connection", C4Constants.LogDomain.DEFAULT, "createAllTables", "(Lj9/b;)V", "dropAllTables", "onCreate", "onOpen", "onPreMigrate", "onPostMigrate", "Landroidx/room/m0$a;", "onValidateSchema", "(Lj9/b;)Landroidx/room/m0$a;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends androidx.room.m0 {
        a() {
            super(82600, "9c95d78178eaf23d71ec3f6f25279d7c", "7c17fae51b56b875ec671413216f7eaa");
        }

        public void createAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `resort_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `reservation_number` TEXT, `travel_plan_id` TEXT, `status` TEXT, `olci_eligibility` TEXT, `waterpark_access_eligible` INTEGER NOT NULL, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `dlr_resort_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `external_confirmation_number` INTEGER NOT NULL, `reservation_number` TEXT, `olci_eligibility` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_item` (`id` TEXT NOT NULL, `user_swid` TEXT, `entity_status` TEXT, `last_update` TEXT, `owner_id` TEXT, `type` TEXT, `manageable` INTEGER NOT NULL, `start_date_time` TEXT, `end_date_time` TEXT, `party_mix` TEXT, `asset` TEXT, `links` TEXT, PRIMARY KEY(`id`))");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `guest` (`id` TEXT NOT NULL, `user_swid` TEXT, `swid` TEXT, `guid` TEXT, `age_group` TEXT, `profile_href` TEXT, `first_name` TEXT, `last_name` TEXT, `avatar_id` TEXT, `guest_id` TEXT, `group_id` TEXT, `access_classification` TEXT, `group_classification` TEXT, `group_classification_description` TEXT, `age` INTEGER NOT NULL, `guest_type` TEXT, `avatar` TEXT, `emails` TEXT, `phones` TEXT, PRIMARY KEY(`id`))");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `accommodation` (`id` TEXT NOT NULL, `itinerary_id` TEXT, `resort_check_in_time` TEXT, `resort_check_out_time` TEXT, `status` TEXT, `name` TEXT, `arrival_date_time` TEXT, `departure_date_time` TEXT, `facility_id` TEXT, `resort_area` TEXT, `room` TEXT, `package_entitlement` TEXT, `party_mix` TEXT, `code` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_accommodation_itinerary_id` ON `accommodation` (`itinerary_id`)");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `dlr_accommodation` (`id` TEXT NOT NULL, `itinerary_id` TEXT, `status` TEXT, `name` TEXT, `arrival_date_time` TEXT, `departure_date_time` TEXT, `facility_id` TEXT, `resort_area` TEXT, `room` TEXT, `stay_length` TEXT, `code` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_dlr_accommodation_itinerary_id` ON `dlr_accommodation` (`itinerary_id`)");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `guest_identifier` (`guest_id` TEXT NOT NULL, `value` TEXT NOT NULL, `type` TEXT NOT NULL, PRIMARY KEY(`guest_id`, `value`, `type`), FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_guest` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `guest_id` TEXT, `itinerary_id` TEXT, `redeemable` INTEGER NOT NULL, `redemptions_allowed` TEXT, `redemptions_remaining` TEXT, `entitlement_id` TEXT, `order_id` TEXT, `item_id` TEXT, `mep_serial_number` TEXT, `booking_id` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_itinerary_guest_guest_id_itinerary_id` ON `itinerary_guest` (`guest_id`, `itinerary_id`)");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_itinerary_guest_guest_id` ON `itinerary_guest` (`guest_id`)");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_itinerary_guest_itinerary_id` ON `itinerary_guest` (`itinerary_id`)");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `accommodation_guest` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `accommodation_id` TEXT, `guest_id` TEXT, FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`accommodation_id`) REFERENCES `accommodation`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_accommodation_guest_accommodation_id_guest_id` ON `accommodation_guest` (`accommodation_id`, `guest_id`)");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_accommodation_guest_guest_id` ON `accommodation_guest` (`guest_id`)");
            j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_accommodation_guest_accommodation_id` ON `accommodation_guest` (`accommodation_id`)");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `accommodation_guest_role` (`accommodation_guest_id` INTEGER NOT NULL, `role` TEXT NOT NULL, PRIMARY KEY(`accommodation_guest_id`, `role`), FOREIGN KEY(`accommodation_guest_id`) REFERENCES `accommodation_guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_guest_role` (`itinerary_guest_id` INTEGER NOT NULL, `role` TEXT NOT NULL, PRIMARY KEY(`itinerary_guest_id`, `role`), FOREIGN KEY(`itinerary_guest_id`) REFERENCES `itinerary_guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `guest_relationship` (`guest_id` TEXT NOT NULL, `relationship` TEXT NOT NULL, PRIMARY KEY(`guest_id`, `relationship`), FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_facility_item` (`facility_itinerary_id` TEXT NOT NULL, `facility_id` TEXT, `facility_name` TEXT, `facility_avatar_url` TEXT, `land` TEXT, `location` TEXT, `resort_area` TEXT, `resort_check_in_time` TEXT, `resort_check_out_time` TEXT, `dine_event` TEXT, PRIMARY KEY(`facility_itinerary_id`), FOREIGN KEY(`facility_itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `dining_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `meal_period` TEXT, `credit_card_guaranteed` INTEGER NOT NULL, `allergies` TEXT, `special_request` TEXT, `dining_asset` TEXT, `dining_addons` TEXT, `specialRequests` TEXT, `allergies_list` TEXT, `prepaid` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `fast_pass_item` (`itinerary_id` TEXT NOT NULL, `kind` TEXT, `status` TEXT, `sub_type` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `non_bookable_item` (`itinerary_id` TEXT NOT NULL, `sub_type` TEXT, `entitlement_name` TEXT, `mobile_order_available` INTEGER NOT NULL, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `personal_schedule_item` (`itinerary_id` TEXT NOT NULL, `facility_name` TEXT, `entitlement_name` TEXT, `description` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `ndre_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `credit_card_guaranteed` INTEGER NOT NULL, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `fds_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_response` (`id` TEXT NOT NULL, `logged_in_guest_id` TEXT NOT NULL, `destination_id` TEXT, `on_boarding_party_today` INTEGER NOT NULL, `friends` TEXT, `profiles` TEXT, PRIMARY KEY(`id`))");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `line_entitlement_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `genie_plus_item` (`itinerary_id` TEXT NOT NULL, `features` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `virtual_queue_item` (`itinerary_id` TEXT NOT NULL, `boardingGroup` TEXT, `status` TEXT, `lineWaitTime` INTEGER NOT NULL, `expectedSummoningTime` TEXT, `contentId` TEXT, `redeemWithBarcode` INTEGER NOT NULL, `queueId` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `flex_entitlement_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `premium_entitlement_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `resort_hotel_benefit_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            j9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9c95d78178eaf23d71ec3f6f25279d7c')");
        }

        public void dropAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "DROP TABLE IF EXISTS `resort_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `dlr_resort_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `guest`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `accommodation`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `dlr_accommodation`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `guest_identifier`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_guest`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `accommodation_guest`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `accommodation_guest_role`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_guest_role`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `guest_relationship`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_facility_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `dining_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `fast_pass_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `non_bookable_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `personal_schedule_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `ndre_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `fds_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_response`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `line_entitlement_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `genie_plus_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `virtual_queue_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `flex_entitlement_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `premium_entitlement_item`");
            j9.a.a(connection, "DROP TABLE IF EXISTS `resort_hotel_benefit_item`");
        }

        public void onCreate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onOpen(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "PRAGMA foreign_keys = ON");
            ItineraryDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        public void onPostMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onPreMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            f9.c.a(connection);
        }

        public androidx.room.m0.a onValidateSchema(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap.put("confirmation_number", new f9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
            linkedHashMap.put("reservation_number", new f9.t.a("reservation_number", "TEXT", false, 0, (String) null, 1));
            linkedHashMap.put("travel_plan_id", new f9.t.a("travel_plan_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap.put("olci_eligibility", new f9.t.a("olci_eligibility", "TEXT", false, 0, (String) null, 1));
            linkedHashMap.put("waterpark_access_eligible", new f9.t.a("waterpark_access_eligible", "INTEGER", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar = new f9.t("resort_item", linkedHashMap, linkedHashSet, new LinkedHashSet());
            f9.t.b bVar = f9.t.e;
            f9.t tVarA = bVar.a(connection, "resort_item");
            if (!tVar.equals(tVarA)) {
                return new androidx.room.m0.a(false, "resort_item(com.disney.wdpro.itinerary_cache.model.entity.ResortItemEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap2.put("confirmation_number", new f9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
            linkedHashMap2.put("external_confirmation_number", new f9.t.a("external_confirmation_number", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap2.put("reservation_number", new f9.t.a("reservation_number", "TEXT", false, 0, (String) null, 1));
            linkedHashMap2.put("olci_eligibility", new f9.t.a("olci_eligibility", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar2 = new f9.t("dlr_resort_item", linkedHashMap2, linkedHashSet2, new LinkedHashSet());
            f9.t tVarA2 = bVar.a(connection, "dlr_resort_item");
            if (!tVar2.equals(tVarA2)) {
                return new androidx.room.m0.a(false, "dlr_resort_item(com.disney.wdpro.itinerary_cache.model.entity.DlrResortItemEntity).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "TEXT", true, 1, (String) null, 1));
            linkedHashMap3.put("user_swid", new f9.t.a("user_swid", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("entity_status", new f9.t.a("entity_status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("last_update", new f9.t.a("last_update", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("owner_id", new f9.t.a("owner_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("type", new f9.t.a("type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("manageable", new f9.t.a("manageable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap3.put("start_date_time", new f9.t.a("start_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("end_date_time", new f9.t.a("end_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("party_mix", new f9.t.a("party_mix", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("asset", new f9.t.a("asset", "TEXT", false, 0, (String) null, 1));
            linkedHashMap3.put("links", new f9.t.a("links", "TEXT", false, 0, (String) null, 1));
            f9.t tVar3 = new f9.t("itinerary_item", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
            f9.t tVarA3 = bVar.a(connection, "itinerary_item");
            if (!tVar3.equals(tVarA3)) {
                return new androidx.room.m0.a(false, "itinerary_item(com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity).\n Expected:\n" + tVar3 + "\n Found:\n" + tVarA3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "TEXT", true, 1, (String) null, 1));
            linkedHashMap4.put("user_swid", new f9.t.a("user_swid", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("swid", new f9.t.a("swid", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("guid", new f9.t.a("guid", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("age_group", new f9.t.a("age_group", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("profile_href", new f9.t.a("profile_href", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("first_name", new f9.t.a("first_name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("last_name", new f9.t.a("last_name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("avatar_id", new f9.t.a("avatar_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("guest_id", new f9.t.a("guest_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("group_id", new f9.t.a("group_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("access_classification", new f9.t.a("access_classification", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("group_classification", new f9.t.a("group_classification", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("group_classification_description", new f9.t.a("group_classification_description", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("age", new f9.t.a("age", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap4.put("guest_type", new f9.t.a("guest_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("avatar", new f9.t.a("avatar", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("emails", new f9.t.a("emails", "TEXT", false, 0, (String) null, 1));
            linkedHashMap4.put("phones", new f9.t.a("phones", "TEXT", false, 0, (String) null, 1));
            f9.t tVar4 = new f9.t("guest", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
            f9.t tVarA4 = bVar.a(connection, "guest");
            if (!tVar4.equals(tVarA4)) {
                return new androidx.room.m0.a(false, "guest(com.disney.wdpro.itinerary_cache.model.entity.GuestEntity).\n Expected:\n" + tVar4 + "\n Found:\n" + tVarA4);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "TEXT", true, 1, (String) null, 1));
            linkedHashMap5.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("resort_check_in_time", new f9.t.a("resort_check_in_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("resort_check_out_time", new f9.t.a("resort_check_out_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("name", new f9.t.a("name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("arrival_date_time", new f9.t.a("arrival_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("departure_date_time", new f9.t.a("departure_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("facility_id", new f9.t.a("facility_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("resort_area", new f9.t.a("resort_area", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("room", new f9.t.a("room", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("package_entitlement", new f9.t.a("package_entitlement", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("party_mix", new f9.t.a("party_mix", "TEXT", false, 0, (String) null, 1));
            linkedHashMap5.put("code", new f9.t.a("code", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            linkedHashSet3.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            linkedHashSet4.add(new f9.t.d("index_accommodation_itinerary_id", false, CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("ASC")));
            f9.t tVar5 = new f9.t("accommodation", linkedHashMap5, linkedHashSet3, linkedHashSet4);
            f9.t tVarA5 = bVar.a(connection, "accommodation");
            if (!tVar5.equals(tVarA5)) {
                return new androidx.room.m0.a(false, "accommodation(com.disney.wdpro.itinerary_cache.model.entity.AccommodationEntity).\n Expected:\n" + tVar5 + "\n Found:\n" + tVarA5);
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            linkedHashMap6.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "TEXT", true, 1, (String) null, 1));
            linkedHashMap6.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("name", new f9.t.a("name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("arrival_date_time", new f9.t.a("arrival_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("departure_date_time", new f9.t.a("departure_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("facility_id", new f9.t.a("facility_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("resort_area", new f9.t.a("resort_area", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("room", new f9.t.a("room", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("stay_length", new f9.t.a("stay_length", "TEXT", false, 0, (String) null, 1));
            linkedHashMap6.put("code", new f9.t.a("code", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            linkedHashSet5.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            linkedHashSet6.add(new f9.t.d("index_dlr_accommodation_itinerary_id", false, CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("ASC")));
            f9.t tVar6 = new f9.t("dlr_accommodation", linkedHashMap6, linkedHashSet5, linkedHashSet6);
            f9.t tVarA6 = bVar.a(connection, "dlr_accommodation");
            if (!tVar6.equals(tVarA6)) {
                return new androidx.room.m0.a(false, "dlr_accommodation(com.disney.wdpro.itinerary_cache.model.entity.DlrAccommodationEntity).\n Expected:\n" + tVar6 + "\n Found:\n" + tVarA6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            linkedHashMap7.put("guest_id", new f9.t.a("guest_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap7.put("value", new f9.t.a("value", "TEXT", true, 2, (String) null, 1));
            linkedHashMap7.put("type", new f9.t.a("type", "TEXT", true, 3, (String) null, 1));
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            linkedHashSet7.add(new f9.t.c("guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar7 = new f9.t("guest_identifier", linkedHashMap7, linkedHashSet7, new LinkedHashSet());
            f9.t tVarA7 = bVar.a(connection, "guest_identifier");
            if (!tVar7.equals(tVarA7)) {
                return new androidx.room.m0.a(false, "guest_identifier(com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity).\n Expected:\n" + tVar7 + "\n Found:\n" + tVarA7);
            }
            LinkedHashMap linkedHashMap8 = new LinkedHashMap();
            linkedHashMap8.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "INTEGER", true, 1, (String) null, 1));
            linkedHashMap8.put("guest_id", new f9.t.a("guest_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("redeemable", new f9.t.a("redeemable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap8.put("redemptions_allowed", new f9.t.a("redemptions_allowed", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("redemptions_remaining", new f9.t.a("redemptions_remaining", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("entitlement_id", new f9.t.a("entitlement_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("order_id", new f9.t.a("order_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("item_id", new f9.t.a("item_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("mep_serial_number", new f9.t.a("mep_serial_number", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("booking_id", new f9.t.a("booking_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap8.put("modifiable", new f9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap8.put("cancellable", new f9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            linkedHashSet8.add(new f9.t.c("guest", "NO ACTION", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            linkedHashSet8.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            LinkedHashSet linkedHashSet9 = new LinkedHashSet();
            linkedHashSet9.add(new f9.t.d("index_itinerary_guest_guest_id_itinerary_id", true, CollectionsKt.listOf(new String[]{"guest_id", "itinerary_id"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            linkedHashSet9.add(new f9.t.d("index_itinerary_guest_guest_id", false, CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("ASC")));
            linkedHashSet9.add(new f9.t.d("index_itinerary_guest_itinerary_id", false, CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("ASC")));
            f9.t tVar8 = new f9.t("itinerary_guest", linkedHashMap8, linkedHashSet8, linkedHashSet9);
            f9.t tVarA8 = bVar.a(connection, "itinerary_guest");
            if (!tVar8.equals(tVarA8)) {
                return new androidx.room.m0.a(false, "itinerary_guest(com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity).\n Expected:\n" + tVar8 + "\n Found:\n" + tVarA8);
            }
            LinkedHashMap linkedHashMap9 = new LinkedHashMap();
            linkedHashMap9.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "INTEGER", true, 1, (String) null, 1));
            linkedHashMap9.put("accommodation_id", new f9.t.a("accommodation_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap9.put("guest_id", new f9.t.a("guest_id", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet10 = new LinkedHashSet();
            linkedHashSet10.add(new f9.t.c("guest", "NO ACTION", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            linkedHashSet10.add(new f9.t.c("accommodation", "CASCADE", "NO ACTION", CollectionsKt.listOf("accommodation_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            LinkedHashSet linkedHashSet11 = new LinkedHashSet();
            linkedHashSet11.add(new f9.t.d("index_accommodation_guest_accommodation_id_guest_id", true, CollectionsKt.listOf(new String[]{"accommodation_id", "guest_id"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
            linkedHashSet11.add(new f9.t.d("index_accommodation_guest_guest_id", false, CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("ASC")));
            linkedHashSet11.add(new f9.t.d("index_accommodation_guest_accommodation_id", false, CollectionsKt.listOf("accommodation_id"), CollectionsKt.listOf("ASC")));
            f9.t tVar9 = new f9.t("accommodation_guest", linkedHashMap9, linkedHashSet10, linkedHashSet11);
            f9.t tVarA9 = bVar.a(connection, "accommodation_guest");
            if (!tVar9.equals(tVarA9)) {
                return new androidx.room.m0.a(false, "accommodation_guest(com.disney.wdpro.itinerary_cache.model.entity.AccommodationGuestEntity).\n Expected:\n" + tVar9 + "\n Found:\n" + tVarA9);
            }
            LinkedHashMap linkedHashMap10 = new LinkedHashMap();
            linkedHashMap10.put("accommodation_guest_id", new f9.t.a("accommodation_guest_id", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap10.put("role", new f9.t.a("role", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet12 = new LinkedHashSet();
            linkedHashSet12.add(new f9.t.c("accommodation_guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("accommodation_guest_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar10 = new f9.t("accommodation_guest_role", linkedHashMap10, linkedHashSet12, new LinkedHashSet());
            f9.t tVarA10 = bVar.a(connection, "accommodation_guest_role");
            if (!tVar10.equals(tVarA10)) {
                return new androidx.room.m0.a(false, "accommodation_guest_role(com.disney.wdpro.itinerary_cache.model.entity.AccommodationGuestRoleEntity).\n Expected:\n" + tVar10 + "\n Found:\n" + tVarA10);
            }
            LinkedHashMap linkedHashMap11 = new LinkedHashMap();
            linkedHashMap11.put("itinerary_guest_id", new f9.t.a("itinerary_guest_id", "INTEGER", true, 1, (String) null, 1));
            linkedHashMap11.put("role", new f9.t.a("role", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet13 = new LinkedHashSet();
            linkedHashSet13.add(new f9.t.c("itinerary_guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_guest_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar11 = new f9.t("itinerary_guest_role", linkedHashMap11, linkedHashSet13, new LinkedHashSet());
            f9.t tVarA11 = bVar.a(connection, "itinerary_guest_role");
            if (!tVar11.equals(tVarA11)) {
                return new androidx.room.m0.a(false, "itinerary_guest_role(com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity).\n Expected:\n" + tVar11 + "\n Found:\n" + tVarA11);
            }
            LinkedHashMap linkedHashMap12 = new LinkedHashMap();
            linkedHashMap12.put("guest_id", new f9.t.a("guest_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap12.put("relationship", new f9.t.a("relationship", "TEXT", true, 2, (String) null, 1));
            LinkedHashSet linkedHashSet14 = new LinkedHashSet();
            linkedHashSet14.add(new f9.t.c("guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar12 = new f9.t("guest_relationship", linkedHashMap12, linkedHashSet14, new LinkedHashSet());
            f9.t tVarA12 = bVar.a(connection, "guest_relationship");
            if (!tVar12.equals(tVarA12)) {
                return new androidx.room.m0.a(false, "guest_relationship(com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity).\n Expected:\n" + tVar12 + "\n Found:\n" + tVarA12);
            }
            LinkedHashMap linkedHashMap13 = new LinkedHashMap();
            linkedHashMap13.put("facility_itinerary_id", new f9.t.a("facility_itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap13.put("facility_id", new f9.t.a("facility_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("facility_name", new f9.t.a("facility_name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("facility_avatar_url", new f9.t.a("facility_avatar_url", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("land", new f9.t.a("land", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("location", new f9.t.a("location", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("resort_area", new f9.t.a("resort_area", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("resort_check_in_time", new f9.t.a("resort_check_in_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("resort_check_out_time", new f9.t.a("resort_check_out_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap13.put("dine_event", new f9.t.a("dine_event", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet15 = new LinkedHashSet();
            linkedHashSet15.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("facility_itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar13 = new f9.t("itinerary_facility_item", linkedHashMap13, linkedHashSet15, new LinkedHashSet());
            f9.t tVarA13 = bVar.a(connection, "itinerary_facility_item");
            if (!tVar13.equals(tVarA13)) {
                return new androidx.room.m0.a(false, "itinerary_facility_item(com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity).\n Expected:\n" + tVar13 + "\n Found:\n" + tVarA13);
            }
            LinkedHashMap linkedHashMap14 = new LinkedHashMap();
            linkedHashMap14.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap14.put("confirmation_number", new f9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("meal_period", new f9.t.a("meal_period", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("credit_card_guaranteed", new f9.t.a("credit_card_guaranteed", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap14.put("allergies", new f9.t.a("allergies", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("special_request", new f9.t.a("special_request", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("dining_asset", new f9.t.a("dining_asset", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("dining_addons", new f9.t.a("dining_addons", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("specialRequests", new f9.t.a("specialRequests", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("allergies_list", new f9.t.a("allergies_list", "TEXT", false, 0, (String) null, 1));
            linkedHashMap14.put("prepaid", new f9.t.a("prepaid", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet16 = new LinkedHashSet();
            linkedHashSet16.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar14 = new f9.t("dining_item", linkedHashMap14, linkedHashSet16, new LinkedHashSet());
            f9.t tVarA14 = bVar.a(connection, "dining_item");
            if (!tVar14.equals(tVarA14)) {
                return new androidx.room.m0.a(false, "dining_item(com.disney.wdpro.itinerary_cache.model.entity.DiningItemEntity).\n Expected:\n" + tVar14 + "\n Found:\n" + tVarA14);
            }
            LinkedHashMap linkedHashMap15 = new LinkedHashMap();
            linkedHashMap15.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap15.put("kind", new f9.t.a("kind", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("sub_type", new f9.t.a("sub_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("all_day", new f9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("multiple_experiencies", new f9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("multiple_locations", new f9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("multi_day", new f9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("multiple_parks", new f9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("guests_with_redemptions_remaining", new f9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("productName", new f9.t.a("productName", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("reservation_type", new f9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("override_times", new f9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("displayStartDate", new f9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("displayStartTime", new f9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("displayEndDate", new f9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("displayEndTime", new f9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("showStartTime", new f9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("operationalDay", new f9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("slot", new f9.t.a("slot", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("modifiable", new f9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("cancellable", new f9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("recommendation", new f9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("assets", new f9.t.a("assets", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("experience_ends_before_park_close", new f9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap15.put("show_start_date_time", new f9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap15.put("show_end_date_time", new f9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet17 = new LinkedHashSet();
            linkedHashSet17.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar15 = new f9.t("fast_pass_item", linkedHashMap15, linkedHashSet17, new LinkedHashSet());
            f9.t tVarA15 = bVar.a(connection, "fast_pass_item");
            if (!tVar15.equals(tVarA15)) {
                return new androidx.room.m0.a(false, "fast_pass_item(com.disney.wdpro.itinerary_cache.model.entity.FastPassItemEntity).\n Expected:\n" + tVar15 + "\n Found:\n" + tVarA15);
            }
            LinkedHashMap linkedHashMap16 = new LinkedHashMap();
            linkedHashMap16.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap16.put("sub_type", new f9.t.a("sub_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap16.put("entitlement_name", new f9.t.a("entitlement_name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap16.put("mobile_order_available", new f9.t.a("mobile_order_available", "INTEGER", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet18 = new LinkedHashSet();
            linkedHashSet18.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar16 = new f9.t("non_bookable_item", linkedHashMap16, linkedHashSet18, new LinkedHashSet());
            f9.t tVarA16 = bVar.a(connection, "non_bookable_item");
            if (!tVar16.equals(tVarA16)) {
                return new androidx.room.m0.a(false, "non_bookable_item(com.disney.wdpro.itinerary_cache.model.entity.NonBookableItemEntity).\n Expected:\n" + tVar16 + "\n Found:\n" + tVarA16);
            }
            LinkedHashMap linkedHashMap17 = new LinkedHashMap();
            linkedHashMap17.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap17.put("facility_name", new f9.t.a("facility_name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap17.put("entitlement_name", new f9.t.a("entitlement_name", "TEXT", false, 0, (String) null, 1));
            linkedHashMap17.put("description", new f9.t.a("description", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet19 = new LinkedHashSet();
            linkedHashSet19.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar17 = new f9.t("personal_schedule_item", linkedHashMap17, linkedHashSet19, new LinkedHashSet());
            f9.t tVarA17 = bVar.a(connection, "personal_schedule_item");
            if (!tVar17.equals(tVarA17)) {
                return new androidx.room.m0.a(false, "personal_schedule_item(com.disney.wdpro.itinerary_cache.model.entity.PersonalScheduleItemEntity).\n Expected:\n" + tVar17 + "\n Found:\n" + tVarA17);
            }
            LinkedHashMap linkedHashMap18 = new LinkedHashMap();
            linkedHashMap18.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap18.put("confirmation_number", new f9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
            linkedHashMap18.put("credit_card_guaranteed", new f9.t.a("credit_card_guaranteed", "INTEGER", true, 0, (String) null, 1));
            LinkedHashSet linkedHashSet20 = new LinkedHashSet();
            linkedHashSet20.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar18 = new f9.t("ndre_item", linkedHashMap18, linkedHashSet20, new LinkedHashSet());
            f9.t tVarA18 = bVar.a(connection, "ndre_item");
            if (!tVar18.equals(tVarA18)) {
                return new androidx.room.m0.a(false, "ndre_item(com.disney.wdpro.itinerary_cache.model.entity.NDREItemEntity).\n Expected:\n" + tVar18 + "\n Found:\n" + tVarA18);
            }
            LinkedHashMap linkedHashMap19 = new LinkedHashMap();
            linkedHashMap19.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap19.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("kind", new f9.t.a("kind", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("all_day", new f9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("multiple_experiencies", new f9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("multiple_locations", new f9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("multiple_parks", new f9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("guests_with_redemptions_remaining", new f9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("productName", new f9.t.a("productName", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("reservation_type", new f9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("override_times", new f9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("displayStartDate", new f9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("displayStartTime", new f9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("displayEndDate", new f9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("displayEndTime", new f9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("showStartTime", new f9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("operationalDay", new f9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("slot", new f9.t.a("slot", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("modifiable", new f9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("cancellable", new f9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("recommendation", new f9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("assets", new f9.t.a("assets", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("experience_ends_before_park_close", new f9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap19.put("show_start_date_time", new f9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap19.put("show_end_date_time", new f9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet21 = new LinkedHashSet();
            linkedHashSet21.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar19 = new f9.t("fds_item", linkedHashMap19, linkedHashSet21, new LinkedHashSet());
            f9.t tVarA19 = bVar.a(connection, "fds_item");
            if (!tVar19.equals(tVarA19)) {
                return new androidx.room.m0.a(false, "fds_item(com.disney.wdpro.itinerary_cache.model.entity.FDSItemEntity).\n Expected:\n" + tVar19 + "\n Found:\n" + tVarA19);
            }
            LinkedHashMap linkedHashMap20 = new LinkedHashMap();
            linkedHashMap20.put(MethodChannelParams.ID, new f9.t.a(MethodChannelParams.ID, "TEXT", true, 1, (String) null, 1));
            linkedHashMap20.put("logged_in_guest_id", new f9.t.a("logged_in_guest_id", "TEXT", true, 0, (String) null, 1));
            linkedHashMap20.put("destination_id", new f9.t.a("destination_id", "TEXT", false, 0, (String) null, 1));
            linkedHashMap20.put("on_boarding_party_today", new f9.t.a("on_boarding_party_today", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap20.put("friends", new f9.t.a("friends", "TEXT", false, 0, (String) null, 1));
            linkedHashMap20.put("profiles", new f9.t.a("profiles", "TEXT", false, 0, (String) null, 1));
            f9.t tVar20 = new f9.t("itinerary_response", linkedHashMap20, new LinkedHashSet(), new LinkedHashSet());
            f9.t tVarA20 = bVar.a(connection, "itinerary_response");
            if (!tVar20.equals(tVarA20)) {
                return new androidx.room.m0.a(false, "itinerary_response(com.disney.wdpro.itinerary_cache.model.entity.ItineraryResponseEntity).\n Expected:\n" + tVar20 + "\n Found:\n" + tVarA20);
            }
            LinkedHashMap linkedHashMap21 = new LinkedHashMap();
            linkedHashMap21.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap21.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("kind", new f9.t.a("kind", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("all_day", new f9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("multiple_experiencies", new f9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("multiple_locations", new f9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("multi_day", new f9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("multiple_parks", new f9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("guests_with_redemptions_remaining", new f9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("productName", new f9.t.a("productName", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("reservation_type", new f9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("override_times", new f9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("displayStartDate", new f9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("displayStartTime", new f9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("displayEndDate", new f9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("displayEndTime", new f9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("showStartTime", new f9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("operationalDay", new f9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("slot", new f9.t.a("slot", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("modifiable", new f9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("cancellable", new f9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("recommendation", new f9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("assets", new f9.t.a("assets", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("experience_ends_before_park_close", new f9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap21.put("show_start_date_time", new f9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap21.put("show_end_date_time", new f9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet22 = new LinkedHashSet();
            linkedHashSet22.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar21 = new f9.t("line_entitlement_item", linkedHashMap21, linkedHashSet22, new LinkedHashSet());
            f9.t tVarA21 = bVar.a(connection, "line_entitlement_item");
            if (!tVar21.equals(tVarA21)) {
                return new androidx.room.m0.a(false, "line_entitlement_item(com.disney.wdpro.itinerary_cache.model.entity.LineEntitlementItemEntity).\n Expected:\n" + tVar21 + "\n Found:\n" + tVarA21);
            }
            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
            linkedHashMap22.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap22.put("features", new f9.t.a("features", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet23 = new LinkedHashSet();
            linkedHashSet23.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar22 = new f9.t("genie_plus_item", linkedHashMap22, linkedHashSet23, new LinkedHashSet());
            f9.t tVarA22 = bVar.a(connection, "genie_plus_item");
            if (!tVar22.equals(tVarA22)) {
                return new androidx.room.m0.a(false, "genie_plus_item(com.disney.wdpro.itinerary_cache.model.entity.GeniePlusItemEntity).\n Expected:\n" + tVar22 + "\n Found:\n" + tVarA22);
            }
            LinkedHashMap linkedHashMap23 = new LinkedHashMap();
            linkedHashMap23.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap23.put("boardingGroup", new f9.t.a("boardingGroup", "TEXT", false, 0, (String) null, 1));
            linkedHashMap23.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap23.put("lineWaitTime", new f9.t.a("lineWaitTime", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap23.put("expectedSummoningTime", new f9.t.a("expectedSummoningTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap23.put("contentId", new f9.t.a("contentId", "TEXT", false, 0, (String) null, 1));
            linkedHashMap23.put("redeemWithBarcode", new f9.t.a("redeemWithBarcode", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap23.put("queueId", new f9.t.a("queueId", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet24 = new LinkedHashSet();
            linkedHashSet24.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar23 = new f9.t("virtual_queue_item", linkedHashMap23, linkedHashSet24, new LinkedHashSet());
            f9.t tVarA23 = bVar.a(connection, "virtual_queue_item");
            if (!tVar23.equals(tVarA23)) {
                return new androidx.room.m0.a(false, "virtual_queue_item(com.disney.wdpro.itinerary_cache.model.entity.VirtualQueueItemEntity).\n Expected:\n" + tVar23 + "\n Found:\n" + tVarA23);
            }
            LinkedHashMap linkedHashMap24 = new LinkedHashMap();
            linkedHashMap24.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap24.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("kind", new f9.t.a("kind", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("all_day", new f9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("multiple_experiencies", new f9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("multiple_locations", new f9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("multi_day", new f9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("multiple_parks", new f9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("guests_with_redemptions_remaining", new f9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("productName", new f9.t.a("productName", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("reservation_type", new f9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("override_times", new f9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("displayStartDate", new f9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("displayStartTime", new f9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("displayEndDate", new f9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("displayEndTime", new f9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("showStartTime", new f9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("operationalDay", new f9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("slot", new f9.t.a("slot", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("modifiable", new f9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("cancellable", new f9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("recommendation", new f9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("assets", new f9.t.a("assets", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("experience_ends_before_park_close", new f9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap24.put("show_start_date_time", new f9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap24.put("show_end_date_time", new f9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet25 = new LinkedHashSet();
            linkedHashSet25.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar24 = new f9.t("flex_entitlement_item", linkedHashMap24, linkedHashSet25, new LinkedHashSet());
            f9.t tVarA24 = bVar.a(connection, "flex_entitlement_item");
            if (!tVar24.equals(tVarA24)) {
                return new androidx.room.m0.a(false, "flex_entitlement_item(com.disney.wdpro.itinerary_cache.model.entity.FlexEntitlementItemEntity).\n Expected:\n" + tVar24 + "\n Found:\n" + tVarA24);
            }
            LinkedHashMap linkedHashMap25 = new LinkedHashMap();
            linkedHashMap25.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap25.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("kind", new f9.t.a("kind", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("all_day", new f9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("multiple_experiencies", new f9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("multiple_locations", new f9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("multi_day", new f9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("multiple_parks", new f9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("guests_with_redemptions_remaining", new f9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("productName", new f9.t.a("productName", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("reservation_type", new f9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("override_times", new f9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("displayStartDate", new f9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("displayStartTime", new f9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("displayEndDate", new f9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("displayEndTime", new f9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("showStartTime", new f9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("operationalDay", new f9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("slot", new f9.t.a("slot", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("modifiable", new f9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("cancellable", new f9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("recommendation", new f9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("assets", new f9.t.a("assets", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("experience_ends_before_park_close", new f9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap25.put("show_start_date_time", new f9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap25.put("show_end_date_time", new f9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet26 = new LinkedHashSet();
            linkedHashSet26.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar25 = new f9.t("premium_entitlement_item", linkedHashMap25, linkedHashSet26, new LinkedHashSet());
            f9.t tVarA25 = bVar.a(connection, "premium_entitlement_item");
            if (!tVar25.equals(tVarA25)) {
                return new androidx.room.m0.a(false, "premium_entitlement_item(com.disney.wdpro.itinerary_cache.model.entity.PremiumEntitlementItemEntity).\n Expected:\n" + tVar25 + "\n Found:\n" + tVarA25);
            }
            LinkedHashMap linkedHashMap26 = new LinkedHashMap();
            linkedHashMap26.put("itinerary_id", new f9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
            linkedHashMap26.put("status", new f9.t.a("status", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("kind", new f9.t.a("kind", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("all_day", new f9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("multiple_experiencies", new f9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("multiple_locations", new f9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("multi_day", new f9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("multiple_parks", new f9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("guests_with_redemptions_remaining", new f9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("productName", new f9.t.a("productName", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("reservation_type", new f9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("override_times", new f9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("displayStartDate", new f9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("displayStartTime", new f9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("displayEndDate", new f9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("displayEndTime", new f9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("showStartTime", new f9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("operationalDay", new f9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("slot", new f9.t.a("slot", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("modifiable", new f9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("cancellable", new f9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("recommendation", new f9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("assets", new f9.t.a("assets", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("experience_ends_before_park_close", new f9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
            linkedHashMap26.put("show_start_date_time", new f9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
            linkedHashMap26.put("show_end_date_time", new f9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
            LinkedHashSet linkedHashSet27 = new LinkedHashSet();
            linkedHashSet27.add(new f9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf(MethodChannelParams.ID)));
            f9.t tVar26 = new f9.t("resort_hotel_benefit_item", linkedHashMap26, linkedHashSet27, new LinkedHashSet());
            f9.t tVarA26 = bVar.a(connection, "resort_hotel_benefit_item");
            if (tVar26.equals(tVarA26)) {
                return new androidx.room.m0.a(true, (String) null);
            }
            return new androidx.room.m0.a(false, "resort_hotel_benefit_item(com.disney.wdpro.itinerary_cache.model.entity.ResortHotelBenefitItemEntity).\n Expected:\n" + tVar26 + "\n Found:\n" + tVarA26);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b N(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new b(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e O(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new e(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i P(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new i(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l Q(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new l(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o R(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new o(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r S(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new r(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u T(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new u(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w U(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new w(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 V(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new m0(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nw.b W(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new nw.b(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q0 X(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new q0(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 Y(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new t0(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w0 Z(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new w0(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z0 a0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new z0(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 b0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new c1(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h1 c0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new h1(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i1 d0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new i1(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 e0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new l1(itineraryDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(true, new String[]{"resort_item", "dlr_resort_item", "itinerary_item", "guest", "accommodation", "dlr_accommodation", "guest_identifier", "itinerary_guest", "accommodation_guest", "accommodation_guest_role", "itinerary_guest_role", "guest_relationship", "itinerary_facility_item", "dining_item", "fast_pass_item", "non_bookable_item", "personal_schedule_item", "ndre_item", "fds_item", "itinerary_response", "line_entitlement_item", "genie_plus_item", "virtual_queue_item", "flex_entitlement_item", "premium_entitlement_item", "resort_hotel_benefit_item"});
    }

    public List<b9.b> createAutoMigrations(Map<KClass<? extends b9.a>, ? extends b9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    protected androidx.room.r createInvalidationTracker() {
        return new androidx.room.r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"resort_item", "dlr_resort_item", "itinerary_item", "guest", "accommodation", "dlr_accommodation", "guest_identifier", "itinerary_guest", "accommodation_guest", "accommodation_guest_role", "itinerary_guest_role", "guest_relationship", "itinerary_facility_item", "dining_item", "fast_pass_item", "non_bookable_item", "personal_schedule_item", "ndre_item", "fds_item", "itinerary_response", "line_entitlement_item", "genie_plus_item", "virtual_queue_item", "flex_entitlement_item", "premium_entitlement_item", "resort_hotel_benefit_item"});
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.a e() {
        return (mw.a) this._diningItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.c f() {
        return (mw.c) this._dlrResortItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.h g() {
        return (mw.h) this._fastPassItemDao.getValue();
    }

    public Set<KClass<? extends b9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.u.class), w.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(z1.class), i1.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.c.class), e.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.n.class), u.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.a.class), b.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.h.class), l.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.f.class), i.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.n1.class), q0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(r1.class), w0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(t1.class), z0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.l1.class), m0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(p1.class), t0.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(nw.a.class), nw.b.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.l.class), r.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(h2.class), l1.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(mw.j.class), o.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(v1.class), c1.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(x1.class), h1.INSTANCE.a());
        return linkedHashMap;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.f h() {
        return (mw.f) this._fDSItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.j i() {
        return (mw.j) this._flexEntitlementItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.l j() {
        return (mw.l) this._geniePlusItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.n k() {
        return (mw.n) this._guestDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.u l() {
        return (mw.u) this._itineraryCacheDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.l1 m() {
        return (mw.l1) this._itineraryFacilityItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected mw.n1 n() {
        return (mw.n1) this._lineEntitlementItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected p1 o() {
        return (p1) this._nDREItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected r1 p() {
        return (r1) this._nonBookableItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected t1 q() {
        return (t1) this._personalScheduleItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected v1 r() {
        return (v1) this._premiumEntitlementItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected x1 s() {
        return (x1) this._resortHotelBenefitItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected z1 t() {
        return (z1) this._resortItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    protected h2 u() {
        return (h2) this._virtualQueueItemDao.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public androidx.room.m0 m344createOpenDelegate() {
        return new a();
    }
}
