package tv;

import android.content.Context;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import com.disney.hkdlprofile.utils.JwtUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\r"}, d2 = {"Ltv/a;", "Lnx/b;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "", "getAccessToken", "()Ljava/lang/String;", "getGuestSwid", "Landroid/content/Context;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements nx.b {
    private static final C0135a Companion = new C0135a(null);
    private final Context context;

    /* JADX INFO: renamed from: tv.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ltv/a$a;", "", "<init>", "()V", "", "SWID_CLAIM", "Ljava/lang/String;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class C0135a {
        public /* synthetic */ C0135a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0135a() {
        }
    }

    @Inject
    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.context = context;
    }

    public String getAccessToken() {
        return LocalLoginTokenDataSource.INSTANCE.getProfileA2SAccessToken(this.context);
    }

    public String getGuestSwid() {
        String profileSessionToken = LocalLoginTokenDataSource.INSTANCE.getProfileSessionToken(this.context);
        if (profileSessionToken == null) {
            return null;
        }
        return JwtUtils.INSTANCE.getClaim(profileSessionToken, "swid");
    }
}
