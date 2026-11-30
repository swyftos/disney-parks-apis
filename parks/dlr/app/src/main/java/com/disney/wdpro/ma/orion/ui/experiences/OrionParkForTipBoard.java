package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionParkForTipBoard;", "", OrionDeepLinkConstants.ID_KEY, "", "parkName", "iconResource", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getParkName", "getIconResource", "()I", "MAGIC_KINGDOM", "EPCOT", "DISNEY_HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND_PARK", "DISNEYLAND_CALIFORNIA", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionParkForTipBoard {
    MAGIC_KINGDOM("80007944", "Magic Kingdom Park", R.drawable.magic_kingdom),
    EPCOT("80007838", "Epcot", R.drawable.epcot),
    DISNEY_HOLLYWOOD_STUDIOS("80007998", "Disney's Hollywood Studios", R.drawable.hollywood_studios),
    ANIMAL_KINGDOM("80007823", "Disney's Animal Kingdom Park", R.drawable.animal_kingdom),
    DISNEYLAND_PARK("330339", "Disneyland Park", R.drawable.disneyland),
    DISNEYLAND_CALIFORNIA("336894", "Disney California Adventure Park", R.drawable.disneyland_california);

    private final int iconResource;

    @NotNull
    private final String id;

    @NotNull
    private final String parkName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionParkForTipBoard$Companion;", "", "<init>", "()V", "getParkById", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionParkForTipBoard;", OrionDeepLinkConstants.ID_KEY, "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionParkForTipBoard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionParkForTipBoard.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionParkForTipBoard$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,24:1\n1400#2,2:25\n*S KotlinDebug\n*F\n+ 1 OrionParkForTipBoard.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionParkForTipBoard$Companion\n*L\n20#1:25,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final OrionParkForTipBoard getParkById(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
            for (OrionParkForTipBoard orionParkForTipBoard : OrionParkForTipBoard.values()) {
                if (Intrinsics.areEqual(orionParkForTipBoard.getId(), id)) {
                    return orionParkForTipBoard;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    OrionParkForTipBoard(String str, String str2, int i) {
        this.id = str;
        this.parkName = str2;
        this.iconResource = i;
    }

    @NotNull
    public static EnumEntries<OrionParkForTipBoard> getEntries() {
        return $ENTRIES;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }
}
