package co;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: co.h, reason: from toString */
/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lco/h;", "", "Lco/f;", "header", "", "fitPins", "listToggle", "", "", "globalAnalyticsMap", "Lcom/disney/wdpro/commons/utils/q;", "cameraBounds", "<init>", "(Lco/f;Ljava/lang/Boolean;ZLjava/util/Map;Lcom/disney/wdpro/commons/utils/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lco/f;", "d", "()Lco/f;", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "Z", "e", "()Z", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "Lcom/disney/wdpro/commons/utils/q;", "a", "()Lcom/disney/wdpro/commons/utils/q;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapConfiguration {

    @Nullable
    private final com.disney.wdpro.commons.utils.q cameraBounds;

    @Nullable
    private final Boolean fitPins;

    @Nullable
    private final Map<String, String> globalAnalyticsMap;

    @Nullable
    private final HeaderModel header;
    private final boolean listToggle;

    public MapConfiguration(@Nullable HeaderModel headerModel, @Nullable Boolean bool, boolean z, @Nullable Map<String, String> map, @Nullable com.disney.wdpro.commons.utils.q qVar) {
        this.header = headerModel;
        this.fitPins = bool;
        this.listToggle = z;
        this.globalAnalyticsMap = map;
        this.cameraBounds = qVar;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final com.disney.wdpro.commons.utils.q getCameraBounds() {
        return this.cameraBounds;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getFitPins() {
        return this.fitPins;
    }

    @Nullable
    public final Map<String, String> c() {
        return this.globalAnalyticsMap;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HeaderModel getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getListToggle() {
        return this.listToggle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapConfiguration)) {
            return false;
        }
        MapConfiguration mapConfiguration = (MapConfiguration) other;
        return Intrinsics.areEqual(this.header, mapConfiguration.header) && Intrinsics.areEqual(this.fitPins, mapConfiguration.fitPins) && this.listToggle == mapConfiguration.listToggle && Intrinsics.areEqual(this.globalAnalyticsMap, mapConfiguration.globalAnalyticsMap) && Intrinsics.areEqual(this.cameraBounds, mapConfiguration.cameraBounds);
    }

    public int hashCode() {
        HeaderModel headerModel = this.header;
        int iHashCode = (headerModel == null ? 0 : headerModel.hashCode()) * 31;
        Boolean bool = this.fitPins;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.listToggle)) * 31;
        Map<String, String> map = this.globalAnalyticsMap;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        com.disney.wdpro.commons.utils.q qVar = this.cameraBounds;
        return iHashCode3 + (qVar != null ? qVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MapConfiguration(header=" + this.header + ", fitPins=" + this.fitPins + ", listToggle=" + this.listToggle + ", globalAnalyticsMap=" + this.globalAnalyticsMap + ", cameraBounds=" + this.cameraBounds + ")";
    }

    public /* synthetic */ MapConfiguration(HeaderModel headerModel, Boolean bool, boolean z, Map map, com.disney.wdpro.commons.utils.q qVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : headerModel, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : qVar);
    }
}
