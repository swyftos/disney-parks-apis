package com.disney.wdpro.opp.dine.monitoring.wasabi;

import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import hq.c;
import hq.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pq.f;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0006\n\u000b\f\r\u000e\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder;", "", "pickupMaterial", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial;", "pickupBarcodeExpire", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupBarcodeExpire;", "geofenceValidation", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation;", "PickupMaterial", "PickupBarcodeExpire", "GeofenceValidation", "MaterialRequest", "PickupMaterialErrorType", "GeofenceValidationErrorType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WasabiFoodPodEventRecorder {

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003#$%Bc\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\"\u0010\u0013\u0082\u0001\u0003&'(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation;", "", "", "eventName", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "facilityId", "orderUuid", "", "orderState", "pickupType", "<init>", "(Ljava/lang/String;Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getFacilityId", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GeofenceValidation {
        public static final int $stable = 0;

        @Nullable
        private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

        @NotNull
        private final String eventName;

        @Nullable
        private final String facilityId;

        @NotNull
        private final e logType;

        @Nullable
        private final Integer orderState;

        @Nullable
        private final String orderUuid;

        @Nullable
        private final String pickupType;

        @NotNull
        private final c state;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BW\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "facilityId", "orderUuid", "", "orderState", "pickupType", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends GeofenceValidation {
            public static final int $stable = 0;

            @Nullable
            private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final Integer orderState;

            @Nullable
            private final String orderUuid;

            @Nullable
            private final String pickupType;

            @NotNull
            private final c state;

            @JvmOverloads
            public Begin(@Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint) {
                this(null, null, entryPoint, null, null, null, null, 123, null);
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getFacilityId() {
                return this.facilityId;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @NotNull
            public e getLogType() {
                return this.logType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public Integer getOrderState() {
                return this.orderState;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getOrderUuid() {
                return this.orderUuid;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getPickupType() {
                return this.pickupType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @NotNull
            public c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint) {
                this(cVar, null, entryPoint, null, null, null, null, 122, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint) {
                this(cVar, eVar, entryPoint, null, null, null, null, 120, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str) {
                this(cVar, eVar, entryPoint, str, null, null, null, 112, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2) {
                this(cVar, eVar, entryPoint, str, str2, null, null, 96, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num) {
                this(cVar, eVar, entryPoint, str, str2, num, null, 64, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3) {
                super(null, null, null, null, null, null, null, null, 255, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.facilityId = str;
                this.orderUuid = str2;
                this.orderState = num;
                this.pickupType = str3;
            }

            public /* synthetic */ Begin(c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str, String str2, Integer num, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str3);
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u008f\u0001\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b#\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b+\u0010\"R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b/\u0010.R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b0\u0010\"¨\u00061"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "facilityId", "orderUuid", "", "orderState", "pickupType", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "", "configuredRadiusMeters", "distanceFromCenterMeters", "description", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "getErrorDescription", "Ljava/lang/Double;", "getConfiguredRadiusMeters", "()Ljava/lang/Double;", "getDistanceFromCenterMeters", "getDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends GeofenceValidation {
            public static final int $stable = 0;

            @Nullable
            private final Double configuredRadiusMeters;

            @Nullable
            private final String description;

            @Nullable
            private final Double distanceFromCenterMeters;

            @Nullable
            private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final GeofenceValidationErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final Integer orderState;

            @Nullable
            private final String orderUuid;

            @Nullable
            private final String pickupType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull GeofenceValidationErrorType geofenceValidationErrorType) {
                this(null, null, entryPoint, null, null, null, null, geofenceValidationErrorType, null, null, null, null, 3963, null);
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            @Nullable
            public final Double getConfiguredRadiusMeters() {
                return this.configuredRadiusMeters;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final Double getDistanceFromCenterMeters() {
                return this.distanceFromCenterMeters;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final GeofenceValidationErrorType getErrorType() {
                return this.errorType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getFacilityId() {
                return this.facilityId;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @NotNull
            public e getLogType() {
                return this.logType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public Integer getOrderState() {
                return this.orderState;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getOrderUuid() {
                return this.orderUuid;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getPickupType() {
                return this.pickupType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @NotNull
            public c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull GeofenceValidationErrorType geofenceValidationErrorType) {
                this(cVar, null, entryPoint, null, null, null, null, geofenceValidationErrorType, null, null, null, null, 3962, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull GeofenceValidationErrorType geofenceValidationErrorType) {
                this(cVar, eVar, entryPoint, null, null, null, null, geofenceValidationErrorType, null, null, null, null, 3960, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @NotNull GeofenceValidationErrorType geofenceValidationErrorType) {
                this(cVar, eVar, entryPoint, str, null, null, null, geofenceValidationErrorType, null, null, null, null, 3952, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @NotNull GeofenceValidationErrorType geofenceValidationErrorType) {
                this(cVar, eVar, entryPoint, str, str2, null, null, geofenceValidationErrorType, null, null, null, null, 3936, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull GeofenceValidationErrorType geofenceValidationErrorType) {
                this(cVar, eVar, entryPoint, str, str2, num, null, geofenceValidationErrorType, null, null, null, null, 3904, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull GeofenceValidationErrorType geofenceValidationErrorType) {
                this(cVar, eVar, entryPoint, str, str2, num, str3, geofenceValidationErrorType, null, null, null, null, 3840, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull GeofenceValidationErrorType geofenceValidationErrorType, @Nullable String str4) {
                this(cVar, eVar, entryPoint, str, str2, num, str3, geofenceValidationErrorType, str4, null, null, null, 3584, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull GeofenceValidationErrorType geofenceValidationErrorType, @Nullable String str4, @Nullable Double d) {
                this(cVar, eVar, entryPoint, str, str2, num, str3, geofenceValidationErrorType, str4, d, null, null, 3072, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull GeofenceValidationErrorType geofenceValidationErrorType, @Nullable String str4, @Nullable Double d, @Nullable Double d2) {
                this(cVar, eVar, entryPoint, str, str2, num, str3, geofenceValidationErrorType, str4, d, d2, null, 2048, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull GeofenceValidationErrorType geofenceValidationErrorType, @Nullable String str4, @Nullable Double d, @Nullable Double d2, @Nullable String str5) {
                super(null, null, null, null, null, null, null, null, 255, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(geofenceValidationErrorType, "errorType");
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.facilityId = str;
                this.orderUuid = str2;
                this.orderState = num;
                this.pickupType = str3;
                this.errorType = geofenceValidationErrorType;
                this.errorDescription = str4;
                this.configuredRadiusMeters = d;
                this.distanceFromCenterMeters = d2;
                this.description = str5;
            }

            public /* synthetic */ Failure(c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str, String str2, Integer num, String str3, GeofenceValidationErrorType geofenceValidationErrorType, String str4, Double d, Double d2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str3, geofenceValidationErrorType, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : d, (i & 1024) != 0 ? null : d2, (i & 2048) != 0 ? null : str5);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BW\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "facilityId", "orderUuid", "", "orderState", "pickupType", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends GeofenceValidation {
            public static final int $stable = 0;

            @Nullable
            private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final Integer orderState;

            @Nullable
            private final String orderUuid;

            @Nullable
            private final String pickupType;

            @NotNull
            private final c state;

            @JvmOverloads
            public Success(@Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint) {
                this(null, null, entryPoint, null, null, null, null, 123, null);
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getFacilityId() {
                return this.facilityId;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @NotNull
            public e getLogType() {
                return this.logType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public Integer getOrderState() {
                return this.orderState;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getOrderUuid() {
                return this.orderUuid;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @Nullable
            public String getPickupType() {
                return this.pickupType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder.GeofenceValidation
            @NotNull
            public c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint) {
                this(cVar, null, entryPoint, null, null, null, null, 122, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint) {
                this(cVar, eVar, entryPoint, null, null, null, null, 120, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str) {
                this(cVar, eVar, entryPoint, str, null, null, null, 112, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2) {
                this(cVar, eVar, entryPoint, str, str2, null, null, 96, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num) {
                this(cVar, eVar, entryPoint, str, str2, num, null, 64, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3) {
                super(null, null, null, null, null, null, null, null, 255, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.facilityId = str;
                this.orderUuid = str2;
                this.orderState = num;
                this.pickupType = str3;
            }

            public /* synthetic */ Success(c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str, String str2, Integer num, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str3);
            }
        }

        public /* synthetic */ GeofenceValidation(String str, c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str2, String str3, Integer num, String str4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, cVar, eVar, entryPoint, str2, str3, num, str4);
        }

        @Nullable
        public MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
            return this.entryPoint;
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        @Nullable
        public String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        public e getLogType() {
            return this.logType;
        }

        @Nullable
        public Integer getOrderState() {
            return this.orderState;
        }

        @Nullable
        public String getOrderUuid() {
            return this.orderUuid;
        }

        @Nullable
        public String getPickupType() {
            return this.pickupType;
        }

        @NotNull
        public c getState() {
            return this.state;
        }

        private GeofenceValidation(String str, c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str2, String str3, Integer num, String str4) {
            this.eventName = str;
            this.state = cVar;
            this.logType = eVar;
            this.entryPoint = entryPoint;
            this.facilityId = str2;
            this.orderUuid = str3;
            this.orderState = num;
            this.pickupType = str4;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ GeofenceValidation(String str, c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str2, String str3, Integer num, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String event = (i & 1) != 0 ? f.GeofenceValidation.getEvent() : str;
            c cVar2 = (i & 2) != 0 ? c.Begin : cVar;
            e eVar2 = (i & 4) != 0 ? e.INFO : eVar;
            MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint2 = (i & 8) != 0 ? null : entryPoint;
            String str5 = (i & 16) != 0 ? null : str2;
            String str6 = (i & 32) != 0 ? null : str3;
            Integer num2 = (i & 64) != 0 ? null : num;
            this(event, cVar2, eVar2, entryPoint2, str5, str6, num2, (i & 128) == 0 ? str4 : null, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LOCATION_SERVICES_OFF", "PRECISE_LOCATION_OFF", "NOT_IN_RANGE", "SERVICE", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GeofenceValidationErrorType {
        LOCATION_SERVICES_OFF("locationServicesOff"),
        PRECISE_LOCATION_OFF("preciseLocationOff"),
        NOT_IN_RANGE("notInRange"),
        SERVICE("service");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GeofenceValidationErrorType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GeofenceValidationErrorType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "INITIAL", "REFRESH", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MaterialRequest {
        INITIAL("initial"),
        REFRESH("refresh");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        MaterialRequest(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<MaterialRequest> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupBarcodeExpire;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupBarcodeExpire$Begin;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PickupBarcodeExpire {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B_\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b!\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\"\u0010\u001c¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupBarcodeExpire$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupBarcodeExpire;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "facilityId", "orderUuid", "", "orderState", "pickupType", "pickupMaterialRequestId", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "getPickupMaterialRequestId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends PickupBarcodeExpire {
            public static final int $stable = 0;

            @Nullable
            private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final Integer orderState;

            @Nullable
            private final String orderUuid;

            @NotNull
            private final String pickupMaterialRequestId;

            @Nullable
            private final String pickupType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str) {
                this(null, null, entryPoint, null, null, null, null, str, 123, null);
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
            }

            @Nullable
            public final MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final Integer getOrderState() {
                return this.orderState;
            }

            @Nullable
            public final String getOrderUuid() {
                return this.orderUuid;
            }

            @NotNull
            public final String getPickupMaterialRequestId() {
                return this.pickupMaterialRequestId;
            }

            @Nullable
            public final String getPickupType() {
                return this.pickupType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str) {
                this(cVar, null, entryPoint, null, null, null, null, str, 122, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str) {
                this(cVar, eVar, entryPoint, null, null, null, null, str, 120, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @NotNull String str2) {
                this(cVar, eVar, entryPoint, str, null, null, null, str2, 112, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str2, "pickupMaterialRequestId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull String str3) {
                this(cVar, eVar, entryPoint, str, str2, num, null, str3, 64, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @NotNull String str3) {
                this(cVar, eVar, entryPoint, str, str2, null, null, str3, 96, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str4, "pickupMaterialRequestId");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.facilityId = str;
                this.orderUuid = str2;
                this.orderState = num;
                this.pickupType = str3;
                this.pickupMaterialRequestId = str4;
            }

            public /* synthetic */ Begin(c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str, String str2, Integer num, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str3, str4);
            }
        }

        public /* synthetic */ PickupBarcodeExpire(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private PickupBarcodeExpire(String str) {
            this.eventName = str;
        }

        public /* synthetic */ PickupBarcodeExpire(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.PickupBarcodeExpire.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PickupMaterial {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001Bg\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "facilityId", "orderUuid", "", "orderState", "pickupType", "pickupMaterialRequestId", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "materialRequest", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "getPickupMaterialRequestId", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "getMaterialRequest", "()Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends PickupMaterial {
            public static final int $stable = 0;

            @Nullable
            private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final MaterialRequest materialRequest;

            @Nullable
            private final Integer orderState;

            @Nullable
            private final String orderUuid;

            @NotNull
            private final String pickupMaterialRequestId;

            @Nullable
            private final String pickupType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest) {
                this(null, null, entryPoint, null, null, null, null, str, materialRequest, 123, null);
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
            }

            @Nullable
            public final MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final MaterialRequest getMaterialRequest() {
                return this.materialRequest;
            }

            @Nullable
            public final Integer getOrderState() {
                return this.orderState;
            }

            @Nullable
            public final String getOrderUuid() {
                return this.orderUuid;
            }

            @NotNull
            public final String getPickupMaterialRequestId() {
                return this.pickupMaterialRequestId;
            }

            @Nullable
            public final String getPickupType() {
                return this.pickupType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest) {
                this(cVar, null, entryPoint, null, null, null, null, str, materialRequest, 122, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest) {
                this(cVar, eVar, entryPoint, null, null, null, null, str, materialRequest, 120, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @NotNull String str2, @NotNull MaterialRequest materialRequest) {
                this(cVar, eVar, entryPoint, str, null, null, null, str2, materialRequest, 112, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str2, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull String str3, @NotNull MaterialRequest materialRequest) {
                this(cVar, eVar, entryPoint, str, str2, num, null, str3, materialRequest, 64, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @NotNull String str3, @NotNull MaterialRequest materialRequest) {
                this(cVar, eVar, entryPoint, str, str2, null, null, str3, materialRequest, 96, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull String str4, @NotNull MaterialRequest materialRequest) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str4, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.facilityId = str;
                this.orderUuid = str2;
                this.orderState = num;
                this.pickupType = str3;
                this.pickupMaterialRequestId = str4;
                this.materialRequest = materialRequest;
            }

            public /* synthetic */ Begin(c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str, String str2, Integer num, String str3, String str4, MaterialRequest materialRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str3, str4, materialRequest);
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b#\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b(\u0010\"R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b/\u0010\"R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b0\u0010\"¨\u00061"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "facilityId", "orderUuid", "", "orderState", "pickupType", "pickupMaterialRequestId", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "materialRequest", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterialErrorType;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "description", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterialErrorType;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "getPickupMaterialRequestId", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "getMaterialRequest", "()Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterialErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterialErrorType;", "getErrorDescription", "getDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends PickupMaterial {
            public static final int $stable = 0;

            @Nullable
            private final String description;

            @Nullable
            private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final PickupMaterialErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final MaterialRequest materialRequest;

            @Nullable
            private final Integer orderState;

            @Nullable
            private final String orderUuid;

            @NotNull
            private final String pickupMaterialRequestId;

            @Nullable
            private final String pickupType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType) {
                this(null, null, entryPoint, null, null, null, null, str, materialRequest, pickupMaterialErrorType, null, null, 3195, null);
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final PickupMaterialErrorType getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final MaterialRequest getMaterialRequest() {
                return this.materialRequest;
            }

            @Nullable
            public final Integer getOrderState() {
                return this.orderState;
            }

            @Nullable
            public final String getOrderUuid() {
                return this.orderUuid;
            }

            @NotNull
            public final String getPickupMaterialRequestId() {
                return this.pickupMaterialRequestId;
            }

            @Nullable
            public final String getPickupType() {
                return this.pickupType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType) {
                this(cVar, null, entryPoint, null, null, null, null, str, materialRequest, pickupMaterialErrorType, null, null, 3194, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType) {
                this(cVar, eVar, entryPoint, null, null, null, null, str, materialRequest, pickupMaterialErrorType, null, null, 3192, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @NotNull String str2, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType) {
                this(cVar, eVar, entryPoint, str, null, null, null, str2, materialRequest, pickupMaterialErrorType, null, null, 3184, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str2, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull String str3, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType) {
                this(cVar, eVar, entryPoint, str, str2, num, null, str3, materialRequest, pickupMaterialErrorType, null, null, 3136, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull String str4, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType) {
                this(cVar, eVar, entryPoint, str, str2, num, str3, str4, materialRequest, pickupMaterialErrorType, null, null, 3072, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str4, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull String str4, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType, @Nullable String str5) {
                this(cVar, eVar, entryPoint, str, str2, num, str3, str4, materialRequest, pickupMaterialErrorType, str5, null, 2048, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str4, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @NotNull String str3, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType) {
                this(cVar, eVar, entryPoint, str, str2, null, null, str3, materialRequest, pickupMaterialErrorType, null, null, 3168, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull String str4, @NotNull MaterialRequest materialRequest, @NotNull PickupMaterialErrorType pickupMaterialErrorType, @Nullable String str5, @Nullable String str6) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str4, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(pickupMaterialErrorType, "errorType");
                String str7 = null;
                super(str7, 1, str7);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.facilityId = str;
                this.orderUuid = str2;
                this.orderState = num;
                this.pickupType = str3;
                this.pickupMaterialRequestId = str4;
                this.materialRequest = materialRequest;
                this.errorType = pickupMaterialErrorType;
                this.errorDescription = str5;
                this.description = str6;
            }

            public /* synthetic */ Failure(c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str, String str2, Integer num, String str3, String str4, MaterialRequest materialRequest, PickupMaterialErrorType pickupMaterialErrorType, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str3, str4, materialRequest, pickupMaterialErrorType, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : str6);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001B{\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b%\u0010 R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b&\u0010 R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b*\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b+\u0010$¨\u0006,"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "facilityId", "orderUuid", "", "orderState", "pickupType", "pickupMaterialRequestId", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "materialRequest", "expirationDate", "ttlSeconds", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;Ljava/lang/String;Ljava/lang/Integer;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUuid", "Ljava/lang/Integer;", "getOrderState", "()Ljava/lang/Integer;", "getPickupType", "getPickupMaterialRequestId", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "getMaterialRequest", "()Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "getExpirationDate", "getTtlSeconds", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends PickupMaterial {
            public static final int $stable = 0;

            @Nullable
            private final MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

            @NotNull
            private final String expirationDate;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final MaterialRequest materialRequest;

            @Nullable
            private final Integer orderState;

            @Nullable
            private final String orderUuid;

            @NotNull
            private final String pickupMaterialRequestId;

            @Nullable
            private final String pickupType;

            @NotNull
            private final c state;

            @Nullable
            private final Integer ttlSeconds;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest, @NotNull String str2) {
                this(null, null, entryPoint, null, null, null, null, str, materialRequest, str2, null, 1147, null);
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str2, "expirationDate");
            }

            @Nullable
            public final MobileOrderOrderDetailEventRecorder.EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final String getExpirationDate() {
                return this.expirationDate;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final MaterialRequest getMaterialRequest() {
                return this.materialRequest;
            }

            @Nullable
            public final Integer getOrderState() {
                return this.orderState;
            }

            @Nullable
            public final String getOrderUuid() {
                return this.orderUuid;
            }

            @NotNull
            public final String getPickupMaterialRequestId() {
                return this.pickupMaterialRequestId;
            }

            @Nullable
            public final String getPickupType() {
                return this.pickupType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            public final Integer getTtlSeconds() {
                return this.ttlSeconds;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest, @NotNull String str2) {
                this(cVar, null, entryPoint, null, null, null, null, str, materialRequest, str2, null, 1146, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str2, "expirationDate");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @NotNull String str, @NotNull MaterialRequest materialRequest, @NotNull String str2) {
                this(cVar, eVar, entryPoint, null, null, null, null, str, materialRequest, str2, null, 1144, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str2, "expirationDate");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @NotNull String str2, @NotNull MaterialRequest materialRequest, @NotNull String str3) {
                this(cVar, eVar, entryPoint, str, null, null, null, str2, materialRequest, str3, null, 1136, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str2, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str3, "expirationDate");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull String str3, @NotNull MaterialRequest materialRequest, @NotNull String str4) {
                this(cVar, eVar, entryPoint, str, str2, num, null, str3, materialRequest, str4, null, 1088, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str4, "expirationDate");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull String str4, @NotNull MaterialRequest materialRequest, @NotNull String str5) {
                this(cVar, eVar, entryPoint, str, str2, num, str3, str4, materialRequest, str5, null, 1024, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str4, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str5, "expirationDate");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @NotNull String str3, @NotNull MaterialRequest materialRequest, @NotNull String str4) {
                this(cVar, eVar, entryPoint, str, str2, null, null, str3, materialRequest, str4, null, 1120, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str4, "expirationDate");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull String str4, @NotNull MaterialRequest materialRequest, @NotNull String str5, @Nullable Integer num2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str4, "pickupMaterialRequestId");
                Intrinsics.checkNotNullParameter(materialRequest, "materialRequest");
                Intrinsics.checkNotNullParameter(str5, "expirationDate");
                String str6 = null;
                super(str6, 1, str6);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.facilityId = str;
                this.orderUuid = str2;
                this.orderState = num;
                this.pickupType = str3;
                this.pickupMaterialRequestId = str4;
                this.materialRequest = materialRequest;
                this.expirationDate = str5;
                this.ttlSeconds = num2;
            }

            public /* synthetic */ Success(c cVar, e eVar, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String str, String str2, Integer num, String str3, String str4, MaterialRequest materialRequest, String str5, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str3, str4, materialRequest, str5, (i & 1024) != 0 ? null : num2);
            }
        }

        public /* synthetic */ PickupMaterial(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private PickupMaterial(String str) {
            this.eventName = str;
        }

        public /* synthetic */ PickupMaterial(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.PickupMaterial.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterialErrorType;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "INVALID_REQUEST", "UNAUTHORIZED", "ORDER_NOT_FOUND", "ORDER_NOT_ELIGIBLE", "INVENTORY_INSUFFICIENT", "TOKEN_INVALID", "RATE_LIMITED", "POD_UNAVAILABLE", "POD_MAINTENANCE", "SIGNING_UNAVAILABLE", "DEPENDENCY_UNAVAILABLE", "SERVICE", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PickupMaterialErrorType {
        INVALID_REQUEST("INVALID_REQUEST"),
        UNAUTHORIZED("UNAUTHORIZED"),
        ORDER_NOT_FOUND("ORDER_NOT_FOUND"),
        ORDER_NOT_ELIGIBLE("ORDER_NOT_ELIGIBLE"),
        INVENTORY_INSUFFICIENT("INVENTORY_INSUFFICIENT"),
        TOKEN_INVALID("TOKEN_INVALID"),
        RATE_LIMITED("RATE_LIMITED"),
        POD_UNAVAILABLE("POD_UNAVAILABLE"),
        POD_MAINTENANCE("POD_MAINTENANCE"),
        SIGNING_UNAVAILABLE("SIGNING_UNAVAILABLE"),
        DEPENDENCY_UNAVAILABLE("DEPENDENCY_UNAVAILABLE"),
        SERVICE("service");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        PickupMaterialErrorType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<PickupMaterialErrorType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    void geofenceValidation(@NotNull GeofenceValidation params);

    void pickupBarcodeExpire(@NotNull PickupBarcodeExpire params);

    void pickupMaterial(@NotNull PickupMaterial params);
}
