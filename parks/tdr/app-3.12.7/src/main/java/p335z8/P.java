package p335z8;

import L7.N;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: compiled from: ParkInfoScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lz8/P;", "Lv8/a;", "<init>", "()V", "a", "h", "g", "e", "f", "b", "c", "d", "Lz8/P$a;", "Lz8/P$b;", "Lz8/P$c;", "Lz8/P$d;", "Lz8/P$e;", "Lz8/P$f;", "Lz8/P$g;", "Lz8/P$h;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class P implements a {

    /* JADX INFO: renamed from: z8.P$a, reason: from toString */
    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/P$a;", "Lz8/P;", "Ljava/util/Date;", "selectedDate", "<init>", "(Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "()Ljava/util/Date;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DateSelected extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Date selectedDate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateSelected(Date selectedDate) {
            super(null);
            C4448t.f(selectedDate, "selectedDate");
            this.selectedDate = selectedDate;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DateSelected) && C4448t.a(this.selectedDate, ((DateSelected) other).selectedDate);
        }

        public int hashCode() {
            return this.selectedDate.hashCode();
        }

        public String toString() {
            return "DateSelected(selectedDate=" + this.selectedDate + ")";
        }
    }

    /* JADX INFO: renamed from: z8.P$b, reason: from toString */
    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/P$b;", "Lz8/P;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "facilitySuspension", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FacilitySuspensionGot extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final FacilitySuspensionResponse facilitySuspension;

        public FacilitySuspensionGot(FacilitySuspensionResponse facilitySuspensionResponse) {
            super(null);
            this.facilitySuspension = facilitySuspensionResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FacilitySuspensionResponse getFacilitySuspension() {
            return this.facilitySuspension;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FacilitySuspensionGot) && C4448t.a(this.facilitySuspension, ((FacilitySuspensionGot) other).facilitySuspension);
        }

        public int hashCode() {
            FacilitySuspensionResponse facilitySuspensionResponse = this.facilitySuspension;
            if (facilitySuspensionResponse == null) {
                return 0;
            }
            return facilitySuspensionResponse.hashCode();
        }

        public String toString() {
            return "FacilitySuspensionGot(facilitySuspension=" + this.facilitySuspension + ")";
        }
    }

    /* JADX INFO: renamed from: z8.P$c, reason: from toString */
    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/P$c;", "Lz8/P;", "", "Ljava/util/Date;", "holidayDateList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HolidayDateGot extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Date> holidayDateList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HolidayDateGot(List<? extends Date> holidayDateList) {
            super(null);
            C4448t.f(holidayDateList, "holidayDateList");
            this.holidayDateList = holidayDateList;
        }

        public final List<Date> a() {
            return this.holidayDateList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HolidayDateGot) && C4448t.a(this.holidayDateList, ((HolidayDateGot) other).holidayDateList);
        }

        public int hashCode() {
            return this.holidayDateList.hashCode();
        }

        public String toString() {
            return "HolidayDateGot(holidayDateList=" + this.holidayDateList + ")";
        }
    }

    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/P$d;", "Lz8/P;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f61464a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.P$e, reason: from toString */
    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/P$e;", "Lz8/P;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "parkCalendars", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParkCalendarsGot extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<ParkOperationCalendar> parkCalendars;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ParkCalendarsGot(List<? extends ParkOperationCalendar> parkCalendars) {
            super(null);
            C4448t.f(parkCalendars, "parkCalendars");
            this.parkCalendars = parkCalendars;
        }

        public final List<ParkOperationCalendar> a() {
            return this.parkCalendars;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParkCalendarsGot) && C4448t.a(this.parkCalendars, ((ParkCalendarsGot) other).parkCalendars);
        }

        public int hashCode() {
            return this.parkCalendars.hashCode();
        }

        public String toString() {
            return "ParkCalendarsGot(parkCalendars=" + this.parkCalendars + ")";
        }
    }

    /* JADX INFO: renamed from: z8.P$f, reason: from toString */
    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/P$f;", "Lz8/P;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "parkCondition", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParkConditionGot extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final ParkConditionResponseV3 parkCondition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParkConditionGot(ParkConditionResponseV3 parkCondition) {
            super(null);
            C4448t.f(parkCondition, "parkCondition");
            this.parkCondition = parkCondition;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ParkConditionResponseV3 getParkCondition() {
            return this.parkCondition;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParkConditionGot) && C4448t.a(this.parkCondition, ((ParkConditionGot) other).parkCondition);
        }

        public int hashCode() {
            return this.parkCondition.hashCode();
        }

        public String toString() {
            return "ParkConditionGot(parkCondition=" + this.parkCondition + ")";
        }
    }

    /* JADX INFO: renamed from: z8.P$g, reason: from toString */
    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/P$g;", "Lz8/P;", "LL7/N;", "selectParkType", "<init>", "(LL7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/N;", "()LL7/N;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParkSelected extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final N selectParkType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParkSelected(N selectParkType) {
            super(null);
            C4448t.f(selectParkType, "selectParkType");
            this.selectParkType = selectParkType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final N getSelectParkType() {
            return this.selectParkType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParkSelected) && this.selectParkType == ((ParkSelected) other).selectParkType;
        }

        public int hashCode() {
            return this.selectParkType.hashCode();
        }

        public String toString() {
            return "ParkSelected(selectParkType=" + this.selectParkType + ")";
        }
    }

    /* JADX INFO: renamed from: z8.P$h, reason: from toString */
    /* JADX INFO: compiled from: ParkInfoScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/P$h;", "Lz8/P;", "", "Ljava/util/Date;", "useDateList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UseDateGot extends P {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Date> useDateList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public UseDateGot(List<? extends Date> useDateList) {
            super(null);
            C4448t.f(useDateList, "useDateList");
            this.useDateList = useDateList;
        }

        public final List<Date> a() {
            return this.useDateList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UseDateGot) && C4448t.a(this.useDateList, ((UseDateGot) other).useDateList);
        }

        public int hashCode() {
            return this.useDateList.hashCode();
        }

        public String toString() {
            return "UseDateGot(useDateList=" + this.useDateList + ")";
        }
    }

    public /* synthetic */ P(C4440k c4440k) {
        this();
    }

    private P() {
    }
}
