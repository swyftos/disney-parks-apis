package or;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tq.b;
import xq.HawkeyeConfiguration;
import xq.c;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\tj\b\u0012\u0004\u0012\u00020\u0002`\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lor/a;", "Ltq/b;", "Lxq/a$b$a;", "Lxq/a;", "configurationRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ltq/b;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Ltq/b;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusConfigRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusConfigRepository.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/config/HawkeyeMagicBandPlusConfigRepository\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,30:1\n27#2,5:31\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusConfigRepository.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/config/HawkeyeMagicBandPlusConfigRepository\n*L\n20#1:31,5\n*E\n"})
public final class a implements b<HawkeyeConfiguration.b.MagicBandPlus> {

    @NotNull
    private final b<HawkeyeConfiguration> configurationRepository;

    @NotNull
    private final o crashHelper;

    public a(@NotNull b<HawkeyeConfiguration> bVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "configurationRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.configurationRepository = bVar;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // tq.b
    @NotNull
    public Result<HawkeyeConfiguration.b.MagicBandPlus> getContent() throws NoWhenBranchMatchedException {
        o oVar = this.crashHelper;
        try {
            Result.Success content = this.configurationRepository.getContent();
            if (!(content instanceof Result.Success)) {
                if (content instanceof Result.Failure) {
                    throw ((Result.Failure) content).getException();
                }
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeConfiguration.b bVar = ((HawkeyeConfiguration) content.getData()).a().get("MAGICBAND_PLUS");
            if (bVar == null) {
                throw new c("MAGICBAND_PLUS");
            }
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.cms.config.HawkeyeConfiguration.HawkeyeMediaTypeConfiguration.MagicBandPlus");
            return new Result.Success((HawkeyeConfiguration.b.MagicBandPlus) bVar);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
