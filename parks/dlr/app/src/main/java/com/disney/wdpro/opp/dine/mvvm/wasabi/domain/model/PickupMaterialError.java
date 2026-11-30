package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "INVENTORY_INSUFFICIENT", "POD_MAINTENANCE", "POD_UNAVAILABLE", "UPSTREAM_UNAVAILABLE", "DEPENDENCY_UNAVAILABLE", "OTHER", "isPodOfflineReachabilityError", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "showsInlineDenyScreen", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PickupMaterialError {
    INVENTORY_INSUFFICIENT,
    POD_MAINTENANCE,
    POD_UNAVAILABLE,
    UPSTREAM_UNAVAILABLE,
    DEPENDENCY_UNAVAILABLE,
    OTHER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "fromDetail", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "detail", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPickupMaterialError.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickupMaterialError.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PickupMaterialError fromDetail(@NotNull String detail) {
            Object next;
            Intrinsics.checkNotNullParameter(detail, "detail");
            Iterator it = PickupMaterialError.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((PickupMaterialError) next).name(), detail));
            PickupMaterialError pickupMaterialError = (PickupMaterialError) next;
            return pickupMaterialError == null ? PickupMaterialError.OTHER : pickupMaterialError;
        }

        private Companion() {
        }
    }

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickupMaterialError.values().length];
            try {
                iArr[PickupMaterialError.POD_UNAVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickupMaterialError.UPSTREAM_UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickupMaterialError.DEPENDENCY_UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PickupMaterialError.INVENTORY_INSUFFICIENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PickupMaterialError.POD_MAINTENANCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static EnumEntries<PickupMaterialError> getEntries() {
        return $ENTRIES;
    }

    public final boolean isPodOfflineReachabilityError() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        return i == 1 || i == 2 || i == 3;
    }

    public final boolean showsInlineDenyScreen() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 4 || i == 5) {
            return true;
        }
        return isPodOfflineReachabilityError();
    }
}
