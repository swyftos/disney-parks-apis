package bo.app;

import com.braze.models.IPutIntoJson;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class p5 implements IPutIntoJson {
    public static final a d = new a(null);
    private final UUID b;
    private final String c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p5 a() {
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            return new p5(uuidRandomUUID);
        }

        private a() {
        }

        public final p5 a(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            UUID uuidFromString = UUID.fromString(sessionId);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(sessionId)");
            return new p5(uuidFromString);
        }
    }

    public p5(UUID sessionIdUuid) {
        Intrinsics.checkNotNullParameter(sessionIdUuid, "sessionIdUuid");
        this.b = sessionIdUuid;
        String string = sessionIdUuid.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sessionIdUuid.toString()");
        this.c = string;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p5) && Intrinsics.areEqual(this.b, ((p5) obj).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return this.c;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public String getJsonObject() {
        return this.c;
    }
}
