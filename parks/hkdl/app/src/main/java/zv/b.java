package zv;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import javax.inject.Singleton;
import js.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lzv/b;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Ljs/j;", "experienceRepository", "Lqo/a;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;Ljs/j;)Lqo/a;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    @Singleton
    public final qo.a a(Context context, AuthenticationDataProvider authenticationDataProvider, j experienceRepository) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(experienceRepository, "experienceRepository");
        return new a(context, authenticationDataProvider, experienceRepository);
    }
}
