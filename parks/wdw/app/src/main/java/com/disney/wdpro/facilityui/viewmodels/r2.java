package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facility.model.Schedule;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/r2;", "", "<init>", "()V", "b", "c", "a", "Lcom/disney/wdpro/facilityui/viewmodels/r2$a;", "Lcom/disney/wdpro/facilityui/viewmodels/r2$b;", "Lcom/disney/wdpro/facilityui/viewmodels/r2$c;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class r2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/r2$a;", "Lcom/disney/wdpro/facilityui/viewmodels/r2;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends r2 {

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.r2$b, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/r2$b;", "Lcom/disney/wdpro/facilityui/viewmodels/r2;", "", "Lcom/disney/wdpro/facility/model/Schedule;", "calendarSchedules", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetCalendarSchedules extends r2 {

        @NotNull
        private final List<Schedule> calendarSchedules;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetCalendarSchedules(@NotNull List<Schedule> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "calendarSchedules");
            this.calendarSchedules = list;
        }

        @NotNull
        public final List<Schedule> a() {
            return this.calendarSchedules;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetCalendarSchedules) && Intrinsics.areEqual(this.calendarSchedules, ((GetCalendarSchedules) other).calendarSchedules);
        }

        public int hashCode() {
            return this.calendarSchedules.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetCalendarSchedules(calendarSchedules=" + this.calendarSchedules + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/r2$c;", "Lcom/disney/wdpro/facilityui/viewmodels/r2;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends r2 {

        @NotNull
        public static final c INSTANCE = new c();

        private c() {
            super(null);
        }
    }

    public /* synthetic */ r2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private r2() {
    }
}
