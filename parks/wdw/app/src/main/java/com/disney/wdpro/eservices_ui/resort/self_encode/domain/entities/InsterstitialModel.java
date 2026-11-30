package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;", "Ljava/io/Serializable;", "avatarDefaultImage", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialImageModel;", "magicBandDefaultImage", "closeButtonTitle", "", "interstitialStates", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialStatesModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialImageModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialImageModel;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialStatesModel;)V", "getAvatarDefaultImage", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialImageModel;", "getMagicBandDefaultImage", "getCloseButtonTitle", "()Ljava/lang/String;", "getInterstitialStates", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialStatesModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class InsterstitialModel implements Serializable {

    @Nullable
    private final InterstitialImageModel avatarDefaultImage;

    @Nullable
    private final String closeButtonTitle;

    @Nullable
    private final InterstitialStatesModel interstitialStates;

    @Nullable
    private final InterstitialImageModel magicBandDefaultImage;

    public InsterstitialModel() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    public InterstitialImageModel getAvatarDefaultImage() {
        return this.avatarDefaultImage;
    }

    @Nullable
    public String getCloseButtonTitle() {
        return this.closeButtonTitle;
    }

    @Nullable
    public InterstitialStatesModel getInterstitialStates() {
        return this.interstitialStates;
    }

    @Nullable
    public InterstitialImageModel getMagicBandDefaultImage() {
        return this.magicBandDefaultImage;
    }

    public InsterstitialModel(@Nullable InterstitialImageModel interstitialImageModel, @Nullable InterstitialImageModel interstitialImageModel2, @Nullable String str, @Nullable InterstitialStatesModel interstitialStatesModel) {
        this.avatarDefaultImage = interstitialImageModel;
        this.magicBandDefaultImage = interstitialImageModel2;
        this.closeButtonTitle = str;
        this.interstitialStates = interstitialStatesModel;
    }

    public /* synthetic */ InsterstitialModel(InterstitialImageModel interstitialImageModel, InterstitialImageModel interstitialImageModel2, String str, InterstitialStatesModel interstitialStatesModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : interstitialImageModel, (i & 2) != 0 ? null : interstitialImageModel2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : interstitialStatesModel);
    }
}
