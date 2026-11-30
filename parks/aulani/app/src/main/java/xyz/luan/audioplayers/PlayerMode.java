package xyz.luan.audioplayers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PlayerMode.kt */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lxyz/luan/audioplayers/PlayerMode;", "", "<init>", "(Ljava/lang/String;I)V", "MEDIA_PLAYER", "LOW_LATENCY", "audioplayers_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PlayerMode {
    MEDIA_PLAYER,
    LOW_LATENCY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<PlayerMode> getEntries() {
        return $ENTRIES;
    }
}
