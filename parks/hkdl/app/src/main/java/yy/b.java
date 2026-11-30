package yy;

import androidx.room.f0;
import androidx.room.j;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import j9.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import xy.c;
import zy.DBToggleArrivalWindows;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lyy/b;", "Lyy/a;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "Lzy/b;", "__insertAdapterOfDBToggleArrivalWindows", "Landroidx/room/j;", "Lxy/a;", "__dBArrivalWindowTypeConverter", "Lxy/a;", "Lxy/c;", "__dBToggleArrivalWindowTypeConverter", "Lxy/c;", "Lxy/b;", "__dBAvailabilityMediaConverter", "Lxy/b;", "Companion", "b", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b extends yy.a {
    private final xy.a __dBArrivalWindowTypeConverter;
    private final xy.b __dBAvailabilityMediaConverter;
    private final c __dBToggleArrivalWindowTypeConverter;
    private final f0 __db;
    private final j<DBToggleArrivalWindows> __insertAdapterOfDBToggleArrivalWindows;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"yy/b$a", "Landroidx/room/j;", "Lzy/b;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lzy/b;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends j<DBToggleArrivalWindows> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(d statement, DBToggleArrivalWindows entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getId());
            statement.S0(2, entity.getLocationId());
            statement.S0(3, b.this.__dBArrivalWindowTypeConverter.b(entity.a()));
            statement.S0(4, b.this.__dBToggleArrivalWindowTypeConverter.b(entity.getType()));
            statement.d(5, entity.getUpdatedAt());
            entity.d();
            String strB = b.this.__dBAvailabilityMediaConverter.b(null);
            if (strB == null) {
                statement.p(6);
            } else {
                statement.S0(6, strB);
            }
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `mobile_order_arrival_windows` (`id`,`locationId`,`arrivalWindows`,`type`,`updatedAt`,`media`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: yy.b$b, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lyy/b$b;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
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
        this.__dBArrivalWindowTypeConverter = new xy.a();
        this.__dBToggleArrivalWindowTypeConverter = new c();
        this.__dBAvailabilityMediaConverter = new xy.b();
        this.__db = f0Var;
        this.__insertAdapterOfDBToggleArrivalWindows = new a();
    }
}
