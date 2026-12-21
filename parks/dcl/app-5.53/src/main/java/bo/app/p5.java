package bo.app;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.braze.models.IPutIntoJson;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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

        public final p5 a(String str) {
            Intrinsics.checkNotNullParameter(str, AssuranceConstants.SocketURLKeys.SESSION_ID);
            UUID uuidFromString = UUID.fromString(str);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(sessionId)");
            return new p5(uuidFromString);
        }
    }

    public p5(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "sessionIdUuid");
        this.b = uuid;
        String string = uuid.toString();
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

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public String forJsonPut() {
        return this.c;
    }
}
