package pd;

import android.app.Application;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u000e\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lpd/a;", "Lpd/u;", "<init>", "()V", "Lpd/n;", "T", "presentation", "Lpd/r;", "presentationUtilityProvider", "Lpd/m;", "a", "(Lpd/n;Lpd/r;)Lpd/m;", "Lkotlinx/coroutines/m0;", "Lkotlinx/coroutines/m0;", "exceptionHandler", "Lkotlinx/coroutines/p0;", "b", "Lkotlin/Lazy;", "c", "()Lkotlinx/coroutines/p0;", "mainScope", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAEPUIService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEPUIService.kt\ncom/adobe/marketing/mobile/services/ui/AEPUIService\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,103:1\n49#2,4:104\n*S KotlinDebug\n*F\n+ 1 AEPUIService.kt\ncom/adobe/marketing/mobile/services/ui/AEPUIService\n*L\n37#1:104,4\n*E\n"})
public final class a implements u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final m0 exceptionHandler = new c(m0.e0);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainScope = LazyKt.lazy(new b());

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/p0;", "f", "()Lkotlinx/coroutines/p0;"}, k = 3, mv = {1, 5, 1})
    static final class b extends Lambda implements Function0<p0> {
        b() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return q0.a(g1.c().plus(b3.b((f2) null, 1, (Object) null)).plus(a.this.exceptionHandler));
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"pd/a$c", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 AEPUIService.kt\ncom/adobe/marketing/mobile/services/ui/AEPUIService\n*L\n1#1,110:1\n39#2,4:111\n38#2,7:115\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements m0 {
        public c(m0.b bVar) {
            super(bVar);
        }

        public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
            ld.t.b("Services", "AEPUIService", "An error occurred while processing the presentation: " + exception.getMessage(), exception);
        }
    }

    private final p0 c() {
        return (p0) this.mainScope.getValue();
    }

    @Override // pd.u
    @NotNull
    public <T extends n<T>> m<T> a(@NotNull T presentation, @NotNull r presentationUtilityProvider) {
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "presentationUtilityProvider");
        Application applicationB = presentationUtilityProvider.b();
        if (applicationB == null) {
            throw new IllegalStateException("Application is null. Please provide a valid application instance.");
        }
        sd.b.Companion companion = sd.b.INSTANCE;
        companion.a().d(applicationB);
        if (presentation instanceof j) {
            return new vd.f((j) presentation, null, presentationUtilityProvider, companion.a(), c());
        }
        if (presentation instanceof pd.b) {
            return new qd.b((pd.b) presentation, null, presentationUtilityProvider, companion.a(), c());
        }
        if (presentation instanceof h) {
            h hVar = (h) presentation;
            return new td.c(hVar, new td.e(hVar.getSettings()), null, presentationUtilityProvider, companion.a(), c());
        }
        throw new IllegalArgumentException("Presentation type: " + presentation + " not supported");
    }
}
