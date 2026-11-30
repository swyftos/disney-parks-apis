package gu;

import com.disney.wdpro.facility.model.Facility;
import com.google.android.gms.vision.face.Contour;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lgu/n;", "", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gu.n$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lgu/n$a;", "", "<init>", "()V", "Lau/w$a;", "facilityType", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "c", "(Lau/w$a;)[Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "Lau/x;", "item", "", "b", "(Lau/x;)Ljava/lang/String;", "facilityId", "a", "(Ljava/lang/String;)Ljava/lang/String;", "DEEPLINK_CONTEXT_PARAM", "Ljava/lang/String;", "HIDE_CTAS_PARAM", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: gu.n$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0080a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[au.w.a.values().length];
                try {
                    iArr[au.w.a.WAIT_TIMES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[au.w.a.ATTRACTIONS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[au.w.a.DINING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[au.w.a.ENTERTAINMENT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[au.w.a.EVENTS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[au.w.a.TOURS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[au.w.a.EVENTS_TOURS.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[au.w.a.RECREATION.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[au.w.a.RECREATION_ACTIVITY.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[au.w.a.SHOPPING.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[au.w.a.SPAS.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[au.w.a.SPAS_RECREATION.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[au.w.a.CHARACTERS.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[au.w.a.SPECIAL_EVENTS.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(String facilityId) {
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            String strSubstringAfter$default = StringsKt.substringAfter$default(facilityId, ';', (String) null, 2, (Object) null);
            return !StringsKt.startsWith$default(strSubstringAfter$default, "entityType=", false, 2, (Object) null) ? "" : StringsKt.substringBefore$default(StringsKt.substringAfter$default(strSubstringAfter$default, '=', (String) null, 2, (Object) null), ';', (String) null, 2, (Object) null);
        }

        public final String b(au.x item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getId() == null || item.getName() == null) {
                return null;
            }
            return item.getId() + item.getName().hashCode();
        }

        public final Facility.FacilityDataType[] c(au.w.a facilityType) {
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            switch (C0080a.$EnumSwitchMapping$0[facilityType.ordinal()]) {
                case 1:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS};
                case 2:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS};
                case 3:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.DINING};
                case 4:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.ENTERTAINMENT};
                case 5:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.EVENTS};
                case 6:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.TOURS};
                case 7:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.TOURS, Facility.FacilityDataType.EVENTS};
                case 8:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.RECREATION};
                case 9:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.RECREATION_ACTIVITY};
                case 10:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.SHOPPING};
                case 11:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.SPAS};
                case 12:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.SPAS, Facility.FacilityDataType.RECREATION};
                case Contour.NOSE_BOTTOM /* 13 */:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.THEME_PARK};
                case Contour.LEFT_CHEEK /* 14 */:
                    return new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS, Facility.FacilityDataType.DINING, Facility.FacilityDataType.ENTERTAINMENT, Facility.FacilityDataType.EVENTS, Facility.FacilityDataType.TOURS, Facility.FacilityDataType.RECREATION, Facility.FacilityDataType.SHOPPING, Facility.FacilityDataType.SPAS};
                default:
                    return null;
            }
        }

        private Companion() {
        }
    }
}
