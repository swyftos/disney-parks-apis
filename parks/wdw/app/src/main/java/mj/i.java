package mj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lmj/i;", "Lij/f;", "Lvi/b;", "libraryInterface", "Ljj/a;", "asymmetricCryptor", "Ljj/b;", "symmetricCryptor", "Lkotlin/Function0;", ResidentOffersDataFactory.EMPTY_STRING, "msTimer", "<init>", "(Lvi/b;Ljj/a;Ljj/b;Lkotlin/jvm/functions/Function0;)V", "Lwi/b;", "rawEvent", "a", "(Lwi/b;)Lwi/b;", "Lvi/b;", "b", "Ljj/a;", "c", "Ljj/b;", "Lmj/d;", "d", "Lmj/d;", "telemetrySender", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "e", "Ljava/util/List;", "urlMaskingPatterns", "Lmj/g;", "f", "Lmj/g;", "performanceManager", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i implements ij.f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final jj.a asymmetricCryptor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final jj.b symmetricCryptor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final d telemetrySender;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final List<String> urlMaskingPatterns;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final g performanceManager;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<Long> {
        public static final a l = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m57invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lwi/b;", "event", ResidentOffersDataFactory.EMPTY_STRING, "isBodyAttributeCollectionEnabled", "a", "(Lwi/b;Z)Lwi/b;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function2<wi.b, Boolean, wi.b> {
        public b() {
            super(2);
        }

        @Nullable
        public final wi.b a(wi.b bVar, boolean z) {
            wi.b bVarA;
            Intrinsics.checkNotNullParameter(bVar, "event");
            h hVar = new h(bVar, i.this.telemetrySender);
            zi.b configuration = i.this.libraryInterface.getConfiguration();
            JsonConfig.ProjectConfiguration projectConfigurationB = configuration != null ? configuration.b() : null;
            mj.a aVarA = c.a.a(bVar, projectConfigurationB != null ? projectConfigurationB.getApiErrorsV2() : null, hVar);
            if (aVarA == null) {
                return null;
            }
            i iVar = i.this;
            synchronized (iVar.urlMaskingPatterns) {
                bVarA = nj.g.a(bVar, iVar.urlMaskingPatterns);
            }
            return f.a(nj.a.b(nj.c.a(nj.e.a(nj.b.d(bVarA, aVarA, iVar.symmetricCryptor, iVar.telemetrySender), aVarA, iVar.symmetricCryptor, iVar.telemetrySender), aVarA, iVar.symmetricCryptor, iVar.asymmetricCryptor, projectConfigurationB), z, aVarA, iVar.symmetricCryptor, hVar, iVar.telemetrySender), aVarA, iVar.symmetricCryptor, iVar.telemetrySender);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((wi.b) obj, ((Boolean) obj2).booleanValue());
        }
    }

    public i(vi.b bVar, jj.a aVar, jj.b bVar2, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        Intrinsics.checkNotNullParameter(aVar, "asymmetricCryptor");
        Intrinsics.checkNotNullParameter(bVar2, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(function0, "msTimer");
        this.libraryInterface = bVar;
        this.asymmetricCryptor = aVar;
        this.symmetricCryptor = bVar2;
        d dVar = new d(bVar);
        this.telemetrySender = dVar;
        this.urlMaskingPatterns = new ArrayList();
        this.performanceManager = new g(function0, dVar);
    }

    @Override // ij.f
    @Nullable
    public wi.b a(wi.b rawEvent) {
        Intrinsics.checkNotNullParameter(rawEvent, "rawEvent");
        return this.performanceManager.c(rawEvent, new b());
    }

    public /* synthetic */ i(vi.b bVar, jj.a aVar, jj.b bVar2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, aVar, bVar2, (i & 8) != 0 ? a.l : function0);
    }
}
