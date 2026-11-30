package so;

import com.disney.wdpro.support.dashboard.Action;
import com.looksery.sdk.touch.Gestures;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: so.l, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J|\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b/\u0010\u0016¨\u00060"}, d2 = {"Lso/l;", "", "", "label", "", "iconLeft", "iconRight", "Lso/m;", "ctaType", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "Lkotlin/Function0;", "", "actionCallback", "", "analytics", "accessibleHint", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lso/m;Lcom/disney/wdpro/support/dashboard/Action;Lkotlin/jvm/functions/Function0;Ljava/util/Map;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lso/m;Lcom/disney/wdpro/support/dashboard/Action;Lkotlin/jvm/functions/Function0;Ljava/util/Map;Ljava/lang/String;)Lso/l;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "h", "Lso/m;", "f", "()Lso/m;", "Lcom/disney/wdpro/support/dashboard/Action;", "c", "()Lcom/disney/wdpro/support/dashboard/Action;", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "getAccessibleHint", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapPinCTA {

    @Nullable
    private final String accessibleHint;

    @NotNull
    private final Action action;

    @Nullable
    private final Function0<Unit> actionCallback;

    @Nullable
    private final Map<String, String> analytics;

    @NotNull
    private final m ctaType;

    @Nullable
    private final Integer iconLeft;

    @Nullable
    private final Integer iconRight;

    @NotNull
    private final String label;

    public MapPinCTA(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull m mVar, @NotNull Action action, @Nullable Function0<Unit> function0, @Nullable Map<String, String> map, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(mVar, "ctaType");
        Intrinsics.checkNotNullParameter(action, "action");
        this.label = str;
        this.iconLeft = num;
        this.iconRight = num2;
        this.ctaType = mVar;
        this.action = action;
        this.actionCallback = function0;
        this.analytics = map;
        this.accessibleHint = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MapPinCTA b(MapPinCTA mapPinCTA, String str, Integer num, Integer num2, m mVar, Action action, Function0 function0, Map map, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mapPinCTA.label;
        }
        if ((i & 2) != 0) {
            num = mapPinCTA.iconLeft;
        }
        if ((i & 4) != 0) {
            num2 = mapPinCTA.iconRight;
        }
        if ((i & 8) != 0) {
            mVar = mapPinCTA.ctaType;
        }
        if ((i & 16) != 0) {
            action = mapPinCTA.action;
        }
        if ((i & 32) != 0) {
            function0 = mapPinCTA.actionCallback;
        }
        if ((i & 64) != 0) {
            map = mapPinCTA.analytics;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str2 = mapPinCTA.accessibleHint;
        }
        Map map2 = map;
        String str3 = str2;
        Action action2 = action;
        Function0 function1 = function0;
        return mapPinCTA.a(str, num, num2, mVar, action2, function1, map2, str3);
    }

    @NotNull
    public final MapPinCTA a(@NotNull String label, @Nullable Integer iconLeft, @Nullable Integer iconRight, @NotNull m ctaType, @NotNull Action action, @Nullable Function0<Unit> actionCallback, @Nullable Map<String, String> analytics, @Nullable String accessibleHint) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        Intrinsics.checkNotNullParameter(action, "action");
        return new MapPinCTA(label, iconLeft, iconRight, ctaType, action, actionCallback, analytics, accessibleHint);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @Nullable
    public final Function0<Unit> d() {
        return this.actionCallback;
    }

    @Nullable
    public final Map<String, String> e() {
        return this.analytics;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapPinCTA)) {
            return false;
        }
        MapPinCTA mapPinCTA = (MapPinCTA) other;
        return Intrinsics.areEqual(this.label, mapPinCTA.label) && Intrinsics.areEqual(this.iconLeft, mapPinCTA.iconLeft) && Intrinsics.areEqual(this.iconRight, mapPinCTA.iconRight) && this.ctaType == mapPinCTA.ctaType && Intrinsics.areEqual(this.action, mapPinCTA.action) && Intrinsics.areEqual(this.actionCallback, mapPinCTA.actionCallback) && Intrinsics.areEqual(this.analytics, mapPinCTA.analytics) && Intrinsics.areEqual(this.accessibleHint, mapPinCTA.accessibleHint);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final m getCtaType() {
        return this.ctaType;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getIconLeft() {
        return this.iconLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getIconRight() {
        return this.iconRight;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        Integer num = this.iconLeft;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.iconRight;
        int iHashCode3 = (((((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.ctaType.hashCode()) * 31) + this.action.hashCode()) * 31;
        Function0<Unit> function0 = this.actionCallback;
        int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Map<String, String> map = this.analytics;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.accessibleHint;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public String toString() {
        return "MapPinCTA(label=" + this.label + ", iconLeft=" + this.iconLeft + ", iconRight=" + this.iconRight + ", ctaType=" + this.ctaType + ", action=" + this.action + ", actionCallback=" + this.actionCallback + ", analytics=" + this.analytics + ", accessibleHint=" + this.accessibleHint + ")";
    }

    public /* synthetic */ MapPinCTA(String str, Integer num, Integer num2, m mVar, Action action, Function0 function0, Map map, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? m.CUSTOM : mVar, action, (i & 32) != 0 ? null : function0, (i & 64) != 0 ? null : map, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : str2);
    }
}
