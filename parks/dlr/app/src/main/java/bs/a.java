package bs;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lbs/a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "UPDATE_NEEDED", "ALREADY_UP_TO_DATE", "UNKNOWN", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a {
    UPDATE_NEEDED,
    ALREADY_UP_TO_DATE,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bs.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lbs/a$a;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "mbp", "Lmt/b$e;", "device", "Lbs/a;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;Lmt/b$e;)Lbs/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo mbp, @Nullable HawkeyeDevice.Versions device) {
            Intrinsics.checkNotNullParameter(mbp, "mbp");
            if (device != null) {
                a aVar = (Intrinsics.areEqual(mbp.getFirmwareData().getMostRecentVersion(), device.getFirmwareVersion()) && Intrinsics.areEqual(mbp.getAssetData().getMostRecentVersion(), device.getAssetLibraryVersion())) ? a.ALREADY_UP_TO_DATE : a.UPDATE_NEEDED;
                if (aVar != null) {
                    return aVar;
                }
            }
            return a.UNKNOWN;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }
}
