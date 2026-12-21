package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ShipCode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/ShipCode;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "DISNEY_WISH", "DISNEY_TREASURE", "DISNEY_MAGIC", "DISNEY_WONDER", "DISNEY_DREAM", "DISNEY_FANTASY", "DISNEY_DESTINY", "DISNEY_ADVENTURE", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public enum ShipCode {
    DISNEY_WISH("WW"),
    DISNEY_TREASURE("WT"),
    DISNEY_MAGIC("DM"),
    DISNEY_WONDER("DW"),
    DISNEY_DREAM("DD"),
    DISNEY_FANTASY("DF"),
    DISNEY_DESTINY("WD"),
    DISNEY_ADVENTURE("DA");

    private final String code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ShipCode> getEntries() {
        return $ENTRIES;
    }

    ShipCode(String str) {
        this.code = str;
    }

    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: compiled from: ShipCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/ShipCode$Companion;", "", "<init>", "()V", "getShip", "Lcom/go/disney/disneycruise/athome/utils/ShipCode;", "code", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nShipCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShipCode.kt\ncom/go/disney/disneycruise/athome/utils/ShipCode$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,18:1\n1310#2,2:19\n*S KotlinDebug\n*F\n+ 1 ShipCode.kt\ncom/go/disney/disneycruise/athome/utils/ShipCode$Companion\n*L\n15#1:19,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShipCode getShip(String code) {
            for (ShipCode shipCode : ShipCode.values()) {
                if (Intrinsics.areEqual(shipCode.getCode(), code)) {
                    return shipCode;
                }
            }
            return null;
        }
    }
}
