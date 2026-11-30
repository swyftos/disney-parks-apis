package ho;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.deeplink.s0;
import com.disney.wdpro.experiences.HybridExperiencesActivity;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lho/e;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", "context", "", "link", "Lio/c;", "experienceType", "Lcom/disney/wdpro/commons/i18n/a;", "locale", "", "c", "(Lcom/disney/wdpro/commons/deeplink/b;Landroid/content/Context;Ljava/lang/String;Lio/c;Lcom/disney/wdpro/commons/i18n/a;)V", "Lcom/disney/wdpro/commons/deeplink/c0;", "b", "(Landroid/content/Context;Lcom/disney/wdpro/commons/i18n/a;)Lcom/disney/wdpro/commons/deeplink/c0;", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 0;

    private final void c(com.disney.wdpro.commons.deeplink.b bVar, final Context context, String str, final io.c cVar, final com.disney.wdpro.commons.i18n.a aVar) {
        bVar.register(str, new Function1() { // from class: ho.d
            public final Object invoke(Object obj) {
                return e.d(context, cVar, aVar, (Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry d(Context context, io.c cVar, com.disney.wdpro.commons.i18n.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(HybridExperiencesActivity.INSTANCE.a(context, uri, cVar, aVar)).withLoginCheck().m();
    }

    @Singleton
    @NotNull
    public final c0 b(@Nullable Context context, @NotNull com.disney.wdpro.commons.i18n.a locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        c(bVar, context, s0.EXPERIENCES_VOTING.getLink(), io.c.VOTING, locale);
        c(bVar, context, s0.EXPERIENCES_FALCON.getLink(), io.c.FALCON, locale);
        return bVar;
    }
}
