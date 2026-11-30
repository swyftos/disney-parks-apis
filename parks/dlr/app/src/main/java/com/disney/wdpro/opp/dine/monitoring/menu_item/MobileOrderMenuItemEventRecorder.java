package com.disney.wdpro.opp.dine.monitoring.menu_item;

import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import hq.c;
import hq.e;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\b\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "", "addItem", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams;", "loadImage", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams;", "AddItemParams", "LoadImageParams", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderMenuItemEventRecorder {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AddItemParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$AddItemParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "itemUUID", "itemName", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getItemUUID", "getItemName", "getErrorDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends AddItemParams {
            public static final int $stable = 0;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final String facilityId;

            @Nullable
            private final String itemName;

            @NotNull
            private final String itemUUID;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
                this(cVar, null, str, str2, str3, str4, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "itemUUID");
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @Nullable
            public final String getItemName() {
                return this.itemName;
            }

            @NotNull
            public final String getItemUUID() {
                return this.itemUUID;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
                this(null, null, str, str2, str3, str4, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "itemUUID");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "itemUUID");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.itemUUID = str2;
                this.itemName = str3;
                this.errorDescription = str4;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, str3, str4);
            }
        }

        public /* synthetic */ AddItemParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private AddItemParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ AddItemParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.e.AddItem.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LoadImageParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001f\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder$LoadImageParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "itemName", "url", "itemUUID", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getItemName", "getUrl", "getItemUUID", "Ljava/lang/Exception;", "getError", "()Ljava/lang/Exception;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends LoadImageParams {
            public static final int $stable = 8;

            @Nullable
            private final Exception error;

            @NotNull
            private final String facilityId;

            @NotNull
            private final String itemName;

            @NotNull
            private final String itemUUID;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            @NotNull
            private final String url;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Exception exc) {
                this(cVar, null, str, str2, str3, str4, exc, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "itemName");
                Intrinsics.checkNotNullParameter(str3, "url");
                Intrinsics.checkNotNullParameter(str4, "itemUUID");
            }

            @Nullable
            public final Exception getError() {
                return this.error;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final String getItemName() {
                return this.itemName;
            }

            @NotNull
            public final String getItemUUID() {
                return this.itemUUID;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Exception exc) {
                this(null, null, str, str2, str3, str4, exc, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "itemName");
                Intrinsics.checkNotNullParameter(str3, "url");
                Intrinsics.checkNotNullParameter(str4, "itemUUID");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Exception exc) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "itemName");
                Intrinsics.checkNotNullParameter(str3, "url");
                Intrinsics.checkNotNullParameter(str4, "itemUUID");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.itemName = str2;
                this.url = str3;
                this.itemUUID = str4;
                this.error = exc;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, String str3, String str4, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, str3, str4, exc);
            }
        }

        public /* synthetic */ LoadImageParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private LoadImageParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ LoadImageParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.e.LoadImage.getEvent() : str, null);
        }
    }

    void addItem(@NotNull AddItemParams params);

    void loadImage(@NotNull LoadImageParams params);
}
