package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionLightningTogglePreferenceHelper;", "", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getPreference", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "enable", "", "saveLightningToggle", "(Z)V", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/analytics/o;", "", "KEY_LIGHTNING_LANE_TOGGLE", "Ljava/lang/String;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLightningTogglePreferenceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLightningTogglePreferenceHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionLightningTogglePreferenceHelper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,29:1\n27#2,5:30\n*S KotlinDebug\n*F\n+ 1 OrionLightningTogglePreferenceHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionLightningTogglePreferenceHelper\n*L\n18#1:30,5\n*E\n"})
public final class OrionLightningTogglePreferenceHelper {

    @NotNull
    private final String KEY_LIGHTNING_LANE_TOGGLE;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public OrionLightningTogglePreferenceHelper(@OrionPreferences @NotNull SharedPreferences sharedPreferences, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.sharedPreferences = sharedPreferences;
        this.crashHelper = oVar;
        this.KEY_LIGHTNING_LANE_TOGGLE = "LIGHTNING_LANE_TOGGLE";
    }

    @NotNull
    public final Result<Boolean> getPreference() {
        o oVar = this.crashHelper;
        try {
            return new Result.Success(Boolean.valueOf(this.sharedPreferences.getBoolean(this.KEY_LIGHTNING_LANE_TOGGLE, false)));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    public final void saveLightningToggle(boolean enable) {
        this.sharedPreferences.edit().putBoolean(this.KEY_LIGHTNING_LANE_TOGGLE, enable).apply();
    }
}
