package com.disney.wdpro.photopasslib.config;

import com.disney.wdpro.commons.settings.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xk.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0016\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0004\"\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0004\"\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001f\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0004\"\u0004\b\u001e\u0010\u0006¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "", "Lcom/disney/wdpro/commons/settings/f$b;", "getVpwFeatureState", "()Lcom/disney/wdpro/commons/settings/f$b;", "setVpwFeatureState", "(Lcom/disney/wdpro/commons/settings/f$b;)V", "vpwFeatureState", "getDetailViewSecureState", "setDetailViewSecureState", "detailViewSecureState", "Lxk/a;", "getLensesGroupId", "()Lxk/a;", "setLensesGroupId", "(Lxk/a;)V", "lensesGroupId", "", "getPhotopassDscribeDoc", "()Ljava/lang/String;", "setPhotopassDscribeDoc", "(Ljava/lang/String;)V", "photopassDscribeDoc", "getArPlusState", "setArPlusState", "arPlusState", "getArPlusExploreState", "setArPlusExploreState", "arPlusExploreState", "getArPlusUnlockState", "setArPlusUnlockState", "arPlusUnlockState", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassSecretConfig {
    @NotNull
    f.b getArPlusExploreState();

    @NotNull
    f.b getArPlusState();

    @NotNull
    f.b getArPlusUnlockState();

    @NotNull
    f.b getDetailViewSecureState();

    @NotNull
    a getLensesGroupId();

    @NotNull
    String getPhotopassDscribeDoc();

    @NotNull
    f.b getVpwFeatureState();

    void setArPlusExploreState(@NotNull f.b bVar);

    void setArPlusState(@NotNull f.b bVar);

    void setArPlusUnlockState(@NotNull f.b bVar);

    void setDetailViewSecureState(@NotNull f.b bVar);

    void setLensesGroupId(@NotNull a aVar);

    void setPhotopassDscribeDoc(@NotNull String str);

    void setVpwFeatureState(@NotNull f.b bVar);
}
