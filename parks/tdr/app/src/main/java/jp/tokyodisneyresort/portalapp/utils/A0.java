package jp.tokyodisneyresort.portalapp.utils;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: Refreshable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/A0;", "", "Lza/G;", "e", "()V", "Lkotlin/Function0;", "getOnFinishRefresh", "()LKa/a;", "setOnFinishRefresh", "(LKa/a;)V", "onFinishRefresh", "getOnRetryRefresh", "setOnRetryRefresh", "onRetryRefresh", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface A0 {
    void e();

    void setOnFinishRefresh(Ka.a<p079za.G> aVar);

    void setOnRetryRefresh(Ka.a<p079za.G> aVar);
}
