package zd;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import ld.a0;
import ld.k0;
import ld.l;
import ld.m;
import ld.o;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\nB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0014"}, d2 = {"Lzd/g;", "Lld/l;", "<init>", "()V", "Lld/d;", "entity", "Lld/x;", "d", "(Lld/d;)Lld/x;", "", "a", "(Lld/d;)I", "Lld/m;", "processingResult", "", "b", "(Lld/d;Lld/m;)V", "Lld/a0;", "Lld/a0;", "networkService", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nSignalHitProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignalHitProcessor.kt\ncom/adobe/marketing/mobile/signal/internal/SignalHitProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
public final class g implements l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final a0 networkService;

    public g() {
        a0 a0VarH = k0.f().h();
        Intrinsics.checkNotNullExpressionValue(a0VarH, "getInstance().networkService");
        this.networkService = a0VarH;
    }

    private final x d(ld.d entity) {
        e eVarA = e.INSTANCE.a(entity);
        if (eVarA.getUrl().length() == 0) {
            t.f("Signal", "SignalHitProcessor", "Failed to build Signal request (URL is null).", new Object[0]);
            return null;
        }
        int iD = eVarA.d(0);
        if (iD <= 0) {
            iD = 2;
        }
        int i = iD;
        String str = eVarA.getApptentive.com.android.feedback.notifications.NotificationUtils.BODY_DEFAULT java.lang.String();
        r rVar = str.length() == 0 ? r.GET : r.POST;
        String contentType = eVarA.getContentType();
        Map mapEmptyMap = contentType.length() == 0 ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("Content-Type", contentType));
        String url = eVarA.getUrl();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return new x(url, rVar, bytes, mapEmptyMap, i, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(m mVar, x xVar, o oVar) {
        Intrinsics.checkNotNullParameter(mVar, "$processingResult");
        Intrinsics.checkNotNullParameter(xVar, "$request");
        if (oVar == null) {
            t.a("Signal", "SignalHitProcessor", "Network request returned null connection. Will retry request later.", new Object[0]);
            mVar.a(false);
            return;
        }
        int responseCode = oVar.getResponseCode();
        b bVar = b.a;
        if (ArraysKt.contains(bVar.a(), responseCode)) {
            t.a("Signal", "SignalHitProcessor", "Signal request (" + xVar.f() + ") successfully sent.", new Object[0]);
            mVar.a(true);
        } else if (ArraysKt.contains(bVar.b(), responseCode)) {
            t.a("Signal", "SignalHitProcessor", "Signal request failed with recoverable error (" + responseCode + ").Will retry sending the request (" + xVar.f() + ") later.", new Object[0]);
            mVar.a(false);
        } else {
            t.f("Signal", "SignalHitProcessor", "Signal request (" + xVar.f() + ") failed with unrecoverable error (" + responseCode + ").", new Object[0]);
            mVar.a(true);
        }
        Unit unit = Unit.INSTANCE;
        oVar.close();
    }

    @Override // ld.l
    public int a(@NotNull ld.d entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return 30;
    }

    @Override // ld.l
    public void b(@NotNull ld.d entity, @NotNull final m processingResult) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(processingResult, "processingResult");
        final x xVarD = d(entity);
        if (xVarD != null) {
            this.networkService.a(xVarD, new w() { // from class: zd.f
                @Override // ld.w
                public final void a(o oVar) {
                    g.e(processingResult, xVarD, oVar);
                }
            });
            return;
        }
        t.f("Signal", "SignalHitProcessor", "Drop this data entity as it's not able to convert it to a valid Signal request: " + entity.a(), new Object[0]);
        processingResult.a(true);
    }
}
