package in0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import java.time.DateTimeException;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0017\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0017"}, d2 = {"Lin0/n;", "", "Ljava/time/ZoneId;", "zoneId", "<init>", "(Ljava/time/ZoneId;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/time/ZoneId;", "c", "()Ljava/time/ZoneId;", "b", "id", "Companion", "kotlinx-datetime"}, k = 1, mv = {1, RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, 1}, xi = 48)
@Serializable(with = jn0.h.class)
public class n {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final n b = new n(ZoneOffset.UTC);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ZoneId zoneId;

    /* JADX INFO: renamed from: in0.n$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin0/n$a;", "", "<init>", "()V", "", "zoneId", "Lin0/n;", "b", "(Ljava/lang/String;)Lin0/n;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "UTC", "Lin0/n;", "a", "()Lin0/n;", "kotlinx-datetime"}, k = 1, mv = {1, RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n a() {
            return n.b;
        }

        @NotNull
        public final n b(@NotNull String zoneId) throws Exception {
            Intrinsics.checkNotNullParameter(zoneId, "zoneId");
            try {
                ZoneId zoneIdOf = ZoneId.of(zoneId);
                if (zoneIdOf instanceof ZoneOffset) {
                    return new q((ZoneOffset) zoneIdOf);
                }
                Intrinsics.checkNotNullExpressionValue(zoneIdOf, "zone");
                return new n(zoneIdOf);
            } catch (Exception e) {
                if (e instanceof DateTimeException) {
                    throw new f(e);
                }
                throw e;
            }
        }

        @NotNull
        public final KSerializer<n> serializer() {
            return jn0.h.a;
        }

        private Companion() {
        }
    }

    public n(@NotNull ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        this.zoneId = zoneId;
    }

    @NotNull
    public final String b() {
        String id = this.zoneId.getId();
        Intrinsics.checkNotNullExpressionValue(id, "zoneId.id");
        return id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ZoneId getZoneId() {
        return this.zoneId;
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof n) && Intrinsics.areEqual(this.zoneId, ((n) other).zoneId);
        }
        return true;
    }

    public int hashCode() {
        return this.zoneId.hashCode();
    }

    @NotNull
    public String toString() {
        String string = this.zoneId.toString();
        Intrinsics.checkNotNullExpressionValue(string, "zoneId.toString()");
        return string;
    }
}
