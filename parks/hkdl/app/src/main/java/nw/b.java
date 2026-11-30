package nw;

import androidx.room.f0;
import androidx.room.j;
import com.couchbase.lite.internal.core.C4Constants;
import j9.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import sw.ItineraryResponseEntity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lnw/b;", "Lnw/a;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "Lsw/s;", "__insertAdapterOfItineraryResponseEntity", "Landroidx/room/j;", "Companion", "b", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class b implements nw.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final f0 __db;
    private final j<ItineraryResponseEntity> __insertAdapterOfItineraryResponseEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"nw/b$a", "Landroidx/room/j;", "Lsw/s;", C4Constants.LogDomain.DEFAULT, "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", C4Constants.LogDomain.DEFAULT, "a", "(Lj9/d;Lsw/s;)V", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends j<ItineraryResponseEntity> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(d statement, ItineraryResponseEntity entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strJ = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.getId());
            if (strJ == null) {
                statement.p(1);
            } else {
                statement.S0(1, strJ);
            }
            String strJ2 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.getLoggedInGuestId());
            if (strJ2 == null) {
                statement.p(2);
            } else {
                statement.S0(2, strJ2);
            }
            String strJ3 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.getDestinationId());
            if (strJ3 == null) {
                statement.p(3);
            } else {
                statement.S0(3, strJ3);
            }
            statement.d(4, entity.getIsOnBoardingPartyToday() ? 1L : 0L);
            String strJ4 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.getFriends());
            if (strJ4 == null) {
                statement.p(5);
            } else {
                statement.S0(5, strJ4);
            }
            String strJ5 = com.disney.wdpro.itinerary_cache.model.util.d.j(entity.getProfiles());
            if (strJ5 == null) {
                statement.p(6);
            } else {
                statement.S0(6, strJ5);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `itinerary_response` (`id`,`logged_in_guest_id`,`destination_id`,`on_boarding_party_today`,`friends`,`profiles`) VALUES (?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: nw.b$b, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnw/b$b;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public b(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfItineraryResponseEntity = new a();
    }
}
