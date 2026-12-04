package O7;

import kotlin.Metadata;

/* JADX INFO: renamed from: O7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntertainmentTypeValue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"LO7/j;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum EnumC0715j {
    STAGE_SHOW("STAGE_SHOW"),
    PARADE("PARADE"),
    GREETING("GREETING"),
    ATMOSPHERE("ATMOSPHERE"),
    FIREWORKS("FIREWORKS"),
    SHOW_RESTAURANT_LUNCH("SHOW_RESTAURANT_LUNCH"),
    SHOW_RESTAURANT_DINNER("SHOW_RESTAURANT_DINNER"),
    WATERSIDE("WATERSIDE"),
    CASTLE_SHOW("CASTLE_SHOW"),
    GREETING_SHOW("GREETING_SHOW"),
    KIDS_PARTICIPATION_TYPE_SHOW("KIDS_PARTICIPATION_TYPE_SHOW"),
    SPECIAL_EVENT_PARADE("SPECIAL_EVENT_PARADE"),
    SPECIAL_EVENT_SHOW("SPECIAL_EVENT_SHOW"),
    GREETING_PARADE("GREETING_PARADE"),
    SHOW_RESTAURANT("SHOW_RESTAURANT"),
    WATER_AREA_SHOW("WATER_AREA_SHOW");

    private static final /* synthetic */ Ea.a s = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String value;

    EnumC0715j(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
