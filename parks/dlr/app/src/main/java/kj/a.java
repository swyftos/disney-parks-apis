package kj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import ij.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.c;
import lj.d;
import lj.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lkj/a;", "Lij/f;", "Llj/e;", "urlProcessor", "Llj/b;", "eventConfigurator", "Llj/d;", "piiAnonymizer", "Llj/a;", "eventCompressor", "Llj/c;", "encryptor", "Lvi/b;", "libraryInterface", "<init>", "(Llj/e;Llj/b;Llj/d;Llj/a;Llj/c;Lvi/b;)V", "Lwi/b;", "rawEvent", "a", "(Lwi/b;)Lwi/b;", "Llj/e;", "b", "Llj/b;", "c", "Llj/d;", "d", "Llj/a;", "e", "Llj/c;", "f", "Lvi/b;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e urlProcessor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final lj.b eventConfigurator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final d piiAnonymizer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final lj.a eventCompressor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final c encryptor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    public a(e eVar, lj.b bVar, d dVar, lj.a aVar, c cVar, vi.b bVar2) {
        Intrinsics.checkNotNullParameter(eVar, "urlProcessor");
        Intrinsics.checkNotNullParameter(bVar, "eventConfigurator");
        Intrinsics.checkNotNullParameter(dVar, "piiAnonymizer");
        Intrinsics.checkNotNullParameter(aVar, "eventCompressor");
        Intrinsics.checkNotNullParameter(cVar, "encryptor");
        Intrinsics.checkNotNullParameter(bVar2, "libraryInterface");
        this.urlProcessor = eVar;
        this.eventConfigurator = bVar;
        this.piiAnonymizer = dVar;
        this.eventCompressor = aVar;
        this.encryptor = cVar;
        this.libraryInterface = bVar2;
    }

    @Override // ij.f
    @Nullable
    public wi.b a(wi.b rawEvent) {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Intrinsics.checkNotNullParameter(rawEvent, "rawEvent");
        if (rawEvent.getStatusCode() < 400) {
            return null;
        }
        zi.b configuration = this.libraryInterface.getConfiguration();
        JsonConfig.ApiErrors apiErrors = (configuration == null || (projectConfigurationB = configuration.b()) == null) ? null : projectConfigurationB.getApiErrors();
        wi.b bVarA = this.eventCompressor.a(this.piiAnonymizer.a(this.eventConfigurator.a(this.urlProcessor.a(rawEvent), apiErrors)));
        return ij.e.b(bVarA, apiErrors != null ? apiErrors.g() : null) ? this.encryptor.a(bVarA) : bVarA.c();
    }
}
