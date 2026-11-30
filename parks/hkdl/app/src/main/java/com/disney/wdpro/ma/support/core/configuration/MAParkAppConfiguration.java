package com.disney.wdpro.ma.support.core.configuration;

import android.annotation.SuppressLint;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.data.MAParkAppDestination;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0012j\b\u0012\u0004\u0012\u00020\b`\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", MMEConstants.EMPTY, "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lqm/n;", "crashHelper", "<init>", "(Lcom/disney/wdpro/commons/n;Lqm/n;)V", MMEConstants.EMPTY, "getTypeSafeDestinationCode", "(Lcom/disney/wdpro/commons/n;)Ljava/lang/String;", MMEConstants.EMPTY, "isWDW", "()Z", "isDLR", "Lcom/disney/wdpro/ma/support/core/data/MAParkAppDestination;", "getDestinationCode", "()Lcom/disney/wdpro/ma/support/core/data/MAParkAppDestination;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getPrivateDatabaseName", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/commons/n;", "Lqm/n;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMAParkAppConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAParkAppConfiguration.kt\ncom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,51:1\n27#2,5:52\n*S KotlinDebug\n*F\n+ 1 MAParkAppConfiguration.kt\ncom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration\n*L\n39#1:52,5\n*E\n"})
public final class MAParkAppConfiguration {
    private final n crashHelper;
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public MAParkAppConfiguration(@SuppressLint({"VisibleForTests"}) com.disney.wdpro.commons.n nVar, n nVar2) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(nVar2, "crashHelper");
        this.parkAppConfiguration = nVar;
        this.crashHelper = nVar2;
    }

    @SuppressLint({"VisibleForTests"})
    private final String getTypeSafeDestinationCode(com.disney.wdpro.commons.n nVar) {
        String strH = nVar.h();
        return strH == null ? MMEConstants.EMPTY : strH;
    }

    public final MAParkAppDestination getDestinationCode() {
        String typeSafeDestinationCode = getTypeSafeDestinationCode(this.parkAppConfiguration);
        if (Intrinsics.areEqual(typeSafeDestinationCode, "WDW")) {
            return MAParkAppDestination.WDW;
        }
        if (Intrinsics.areEqual(typeSafeDestinationCode, "DLR")) {
            return MAParkAppDestination.DLR;
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Non WDW or DLR destination found: " + getTypeSafeDestinationCode(this.parkAppConfiguration)));
        return null;
    }

    @SuppressLint({"VisibleForTests"})
    public final Result<String> getPrivateDatabaseName() {
        String strA;
        n nVar = this.crashHelper;
        try {
            com.disney.wdpro.commons.n.b bVarG = this.parkAppConfiguration.g();
            if (bVarG == null || (strA = bVarG.a()) == null) {
                throw new IllegalStateException("No private database name found");
            }
            return new Result.Success(strA);
        } catch (Exception e) {
            nVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    public final boolean isDLR() {
        return Intrinsics.areEqual(getTypeSafeDestinationCode(this.parkAppConfiguration), "DLR");
    }

    public final boolean isWDW() {
        return Intrinsics.areEqual(getTypeSafeDestinationCode(this.parkAppConfiguration), "WDW");
    }
}
