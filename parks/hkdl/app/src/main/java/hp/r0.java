package hp;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.dto.TodayScheduleDocument;
import com.disney.wdpro.facility.model.CalendarFacilitySchedules;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u0003+(\u001dB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\"2\u0006\u0010\u0017\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b*\u0010)J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010)J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00101¨\u00063"}, d2 = {"Lhp/r0;", "Ljs/d0;", "Lep/w;", "database", "Lcom/disney/wdpro/commons/x;", "time", "Lep/i;", "todayScheduleChannel", "calendarScheduleChannel", "<init>", "(Lep/w;Lcom/disney/wdpro/commons/x;Lep/i;Lep/i;)V", "Lep/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "deserializer", "", "i", "(Lep/b0;)Ljava/util/List;", "Ldp/g;", "j", "(Lep/b0;)Ldp/g;", "Ljava/util/Date;", "date", "", UXProxyConstants.FlowControl.TYPE_KEY, "l", "(Ljava/util/Date;Ljava/lang/String;)Ljava/util/List;", "Lcom/couchbase/lite/Query;", "k", "()Lcom/couchbase/lite/Query;", "a", "()Ljava/util/List;", "e", "()Ldp/g;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "", "g", "(Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/util/List;", "facilityId", "h", "(Ljava/lang/String;)Ljava/util/List;", "c", "(Ljava/util/Date;)Ljava/util/List;", "f", "b", "Lcom/disney/wdpro/facility/model/CalendarFacilitySchedules;", "d", "(Ljava/util/Date;)Ldp/g;", "Lep/w;", "Lcom/disney/wdpro/commons/x;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBScheduleDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBScheduleDAO.kt\ncom/disney/wdpro/dash/dao/CBScheduleDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,173:1\n23#2:174\n*S KotlinDebug\n*F\n+ 1 CBScheduleDAO.kt\ncom/disney/wdpro/dash/dao/CBScheduleDAO\n*L\n96#1:174\n*E\n"})
public final class r0 implements js.d0 {
    private static final SelectResult.As FACILITIES_SELECT_PROPERTY;
    private final ln0.i calendarScheduleChannel;
    private final ln0.w database;
    private final com.disney.wdpro.commons.x time;
    private final ln0.i todayScheduleChannel;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, d2 = {"Lhp/r0$a;", "Lep/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "", UXProxyConstants.FlowControl.TYPE_KEY, "<init>", "(Ljava/lang/String;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "map", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a implements ln0.b0<Schedule> {
        private final String type;

        /* JADX INFO: renamed from: hp.r0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"hp/r0$a$a", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "Lcom/disney/wdpro/facility/model/Schedule;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0085a extends TypeReference<List<? extends Schedule>> {
            C0085a() {
            }
        }

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, UXProxyConstants.FlowControl.TYPE_KEY);
            this.type = str;
        }

        @Override // ln0.b0
        public List<Schedule> deserialize(ObjectMapper objectMapper, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            Object objConvertValue = objectMapper.convertValue(map.get(this.type), new C0085a());
            Intrinsics.checkNotNullExpressionValue(objConvertValue, "convertValue(...)");
            return (List) objConvertValue;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, d2 = {"Lhp/r0$c;", "Lep/b0;", "Lcom/disney/wdpro/facility/model/Schedule;", "", "facilityId", "<init>", "(Ljava/lang/String;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "map", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class c implements ln0.b0<Schedule> {
        private final String facilityId;

        public c(String str) {
            this.facilityId = str;
        }

        @Override // ln0.b0
        public List<Schedule> deserialize(ObjectMapper objectMapper, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            TodayScheduleDocument todayScheduleDocument = (TodayScheduleDocument) objectMapper.convertValue(map, TodayScheduleDocument.class);
            String str = this.facilityId;
            List<Schedule> schedules = (str == null || str.length() == 0) ? todayScheduleDocument.getSchedules() : todayScheduleDocument.getSchedules(this.facilityId);
            Intrinsics.checkNotNullExpressionValue(schedules, "getSchedules(...)");
            return schedules;
        }

        public /* synthetic */ c(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    static {
        SelectResult.As asProperty = SelectResult.property("facilities");
        Intrinsics.checkNotNullExpressionValue(asProperty, "property(...)");
        FACILITIES_SELECT_PROPERTY = asProperty;
    }

    public r0(ln0.w wVar, com.disney.wdpro.commons.x xVar, ln0.i iVar, ln0.i iVar2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(iVar, "todayScheduleChannel");
        Intrinsics.checkNotNullParameter(iVar2, "calendarScheduleChannel");
        this.database = wVar;
        this.time = xVar;
        this.todayScheduleChannel = iVar;
        this.calendarScheduleChannel = iVar2;
    }

    private final List<Schedule> i(ln0.b0<Schedule> deserializer) {
        return new ln0.g(k(), null, deserializer, null, 10, null);
    }

    private final dp.g<Schedule> j(ln0.b0<Schedule> deserializer) {
        return new ln0.g(k(), null, deserializer, null, 10, null);
    }

    private final Query k() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            collectionA = this.database.H().getDefaultCollection();
            Intrinsics.checkNotNullExpressionValue(collectionA, "getDefaultCollection(...)");
        }
        Where where = QueryBuilder.select(new SelectResult[]{FACILITIES_SELECT_PROPERTY}).from(DataSource.collection(collectionA)).where(kp.f.a(this.database, this.todayScheduleChannel));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return where;
    }

    private final List<Schedule> l(Date date, String type) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return new dp.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property("parkHours"), SelectResult.property("refurbishments"), SelectResult.property("privateEvents")}).from(DataSource.collection(collectionA)).where(kp.f.a(this.database, this.calendarScheduleChannel).and(Expression.property(NotificationCenterActivity.NOTIFICATION_ID).equalTo(Expression.string(this.time.g(date, "dd-MM")))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new ln0.g(where, null, new a(type), null, 10, null);
    }

    @Override // js.d0
    public List<Schedule> a() {
        String str = null;
        return i(new c(str, 1, str));
    }

    @Override // js.d0
    public List<Schedule> b(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return l(date, "refurbishments");
    }

    @Override // js.d0
    public List<Schedule> c(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return l(date, "parkHours");
    }

    @Override // js.d0
    public dp.g<CalendarFacilitySchedules> d(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return new dp.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(kp.f.a(this.database, this.calendarScheduleChannel).and(Expression.property(NotificationCenterActivity.NOTIFICATION_ID).equalTo(Expression.string(this.time.g(date, "dd-MM")))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new ln0.g(where, CalendarFacilitySchedules.class, new kp.j(CalendarFacilitySchedules.class), null, 8, null);
    }

    @Override // js.d0
    public dp.g<Schedule> e() {
        String str = null;
        return j(new c(str, 1, str));
    }

    @Override // js.d0
    public List<Schedule> f(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return l(date, "privateEvents");
    }

    @Override // js.d0
    public List<Schedule> g(Facility.FacilityDataType type) {
        Intrinsics.checkNotNullParameter(type, UXProxyConstants.FlowControl.TYPE_KEY);
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return new ArrayList();
        }
        Where where = QueryBuilder.select(new SelectResult[]{FACILITIES_SELECT_PROPERTY}).from(DataSource.collection(collectionA)).where(kp.f.a(this.database, this.todayScheduleChannel).and(Expression.property(NotificationCenterActivity.NOTIFICATION_ID).equalTo(Expression.string(type.getType()))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        String str = null;
        return new ln0.g(where, null, new c(str, 1, str), null, 10, null);
    }

    @Override // js.d0
    public List<Schedule> h(String facilityId) {
        return i(new c(facilityId));
    }
}
