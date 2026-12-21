package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DisneyShip.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/model/DisneyShip;", "", "key", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getDisplayName", "ADVENTURE", "DESTINY", "DREAM", "FANTASY", "MAGIC", "TREASURE", "WISH", "WONDER", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public enum DisneyShip {
    ADVENTURE("adventure", "Disney Adventure"),
    DESTINY("destiny", "Disney Destiny"),
    DREAM("dream", "Disney Dream"),
    FANTASY("fantasy", "Disney Fantasy"),
    MAGIC("magic", "Disney Magic"),
    TREASURE("treasure", "Disney Treasure"),
    WISH("wish", "Disney Wish"),
    WONDER("wonder", "Disney Wonder");

    private final String displayName;
    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    DisneyShip(String str, String str2) {
        this.key = str;
        this.displayName = str2;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: compiled from: DisneyShip.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/DisneyShip$Companion;", "", "<init>", "()V", "fromPrefs", "Lcom/go/disney/disneycruise/common/model/DisneyShip;", "value", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nDisneyShip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyShip.kt\ncom/go/disney/disneycruise/common/model/DisneyShip$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,25:1\n1310#2,2:26\n*S KotlinDebug\n*F\n+ 1 DisneyShip.kt\ncom/go/disney/disneycruise/common/model/DisneyShip$Companion\n*L\n19#1:26,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DisneyShip fromPrefs(String value) {
            for (DisneyShip disneyShip : DisneyShip.values()) {
                if (StringsKt.equals(disneyShip.getKey(), value, true)) {
                    return disneyShip;
                }
            }
            return null;
        }
    }
}
