package rrdmyaixwdidvtq;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλππππ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/core/api/EntitlementsService;", "", Bookmarks.ELEMENT, "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/serialization/JsonSerializationService;)V", "getSerializer", "()Lcom/inmobile/sse/serialization/JsonSerializationService;", "getStorage", "()Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "hasEntitlement", "", "entitlement", "Lcom/inmobile/sse/core/api/Entitlements;", "defaultToTrue", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0514 {

    /* JADX INFO: renamed from: Л041B041BЛ041B041BЛ, reason: contains not printable characters */
    public static int f3752041B041B041B041B = 2;

    /* JADX INFO: renamed from: Л041BЛ041B041B041BЛ, reason: contains not printable characters */
    public static int f3753041B041B041B041B = 0;

    /* JADX INFO: renamed from: Л041BЛЛ041B041BЛ, reason: contains not printable characters */
    public static int f3754041B041B041B = 91;

    /* JADX INFO: renamed from: ЛЛ041BЛ041B041BЛ, reason: contains not printable characters */
    public static int f3755041B041B041B = 1;

    /* JADX INFO: renamed from: Ы042BЫЫ042BЫЫ, reason: contains not printable characters */
    private final C0536 f3756042B042B;

    /* JADX INFO: renamed from: ЫЫ042BЫ042BЫЫ, reason: contains not printable characters */
    private final C0720 f3757042B042B;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλππππ$πππλπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/EntitlementsService$hasEntitlement$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0515 extends TypeToken<List<? extends String>> {
    }

    public C0514(C0536 storage, C0720 serializer) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f3756042B042B = storage;
        this.f3757042B042B = serializer;
    }

    /* JADX INFO: renamed from: Л041BЛЛЛЛ041B, reason: contains not printable characters */
    public static int m10282041B041B() {
        return 1;
    }

    /* JADX INFO: renamed from: ЛЛ041B041B041B041BЛ, reason: contains not printable characters */
    public static int m10283041B041B041B041B() {
        return 2;
    }

    /* JADX INFO: renamed from: ЛЛЛ041B041B041BЛ, reason: contains not printable characters */
    public static int m10284041B041B041B() {
        return 79;
    }

    /* JADX INFO: renamed from: ѫѫѫѫѫѫ046B, reason: contains not printable characters */
    public static /* synthetic */ boolean m10285046B(C0514 c0514, EnumC0544 enumC0544, boolean z, int i, Object obj) {
        if (((m10284041B041B041B() + f3755041B041B041B) * m10284041B041B041B()) % f3752041B041B041B041B != f3753041B041B041B041B) {
            if (((f3754041B041B041B + m10282041B041B()) * f3754041B041B041B) % f3752041B041B041B041B != f3753041B041B041B041B) {
                f3754041B041B041B = 66;
                f3753041B041B041B041B = m10284041B041B041B();
            }
            f3754041B041B041B = m10284041B041B041B();
            f3753041B041B041B041B = 52;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        int i2 = f3754041B041B041B;
        if (((f3755041B041B041B + i2) * i2) % f3752041B041B041B041B != f3753041B041B041B041B) {
            f3754041B041B041B = 3;
            f3753041B041B041B041B = m10284041B041B041B();
        }
        return c0514.m10286046B046B(enumC0544, z);
    }

    /* JADX INFO: renamed from: ѫ046Bѫѫѫѫ046B, reason: contains not printable characters */
    public final boolean m10286046B046B(EnumC0544 entitlement, boolean z) {
        List list;
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        String strM103870467046704670467 = C0536.m103870467046704670467(this.f3756042B042B, EnumC0512.f3743041C041C041C, "entitlements", null, 4, null);
        if (strM103870467046704670467 == null) {
            return z;
        }
        Type typeToken = new C0515().getType();
        C0720 c0720 = this.f3757042B042B;
        Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
        int i = f3754041B041B041B;
        if ((i * (f3755041B041B041B + i)) % m10283041B041B041B041B() != 0) {
            int i2 = f3754041B041B041B;
            if (((f3755041B041B041B + i2) * i2) % f3752041B041B041B041B != f3753041B041B041B041B) {
                f3754041B041B041B = 22;
                f3753041B041B041B041B = m10284041B041B041B();
            }
            f3754041B041B041B = m10284041B041B041B();
            f3753041B041B041B041B = m10284041B041B041B();
        }
        List list2 = (List) c0720.m11331042404240424(strM103870467046704670467, typeToken);
        if (z && ((list = list2) == null || list.isEmpty())) {
            return true;
        }
        boolean zContains = list2.contains(entitlement.m10445046B046B046B());
        int i3 = f3754041B041B041B;
        if ((i3 * (f3755041B041B041B + i3)) % f3752041B041B041B041B != 0) {
            f3754041B041B041B = 24;
            f3753041B041B041B041B = m10284041B041B041B();
        }
        return zContains;
    }
}
