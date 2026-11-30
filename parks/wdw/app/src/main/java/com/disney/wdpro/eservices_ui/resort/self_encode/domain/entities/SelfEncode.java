package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.eservices_ui.resort.self_encode.domain.interfaces.Mappable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001b\u001a\u00020\u0000H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/interfaces/Mappable;", "title", "", "loaderTitle", "readyToEncode", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;", "successEncode", "errorEncode", "phones", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/PhoneNumber;", "interstitial", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;Ljava/util/List;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;)V", "getTitle", "()Ljava/lang/String;", "getLoaderTitle", "getReadyToEncode", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;", "getSuccessEncode", "getErrorEncode", "getPhones", "()Ljava/util/List;", "getInterstitial", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;", "toModel", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelfEncode implements Mappable<SelfEncode> {

    @NotNull
    private final EncodeModel errorEncode;

    @NotNull
    private final InsterstitialModel interstitial;

    @Nullable
    private final String loaderTitle;

    @NotNull
    private final List<PhoneNumber> phones;

    @NotNull
    private final EncodeModel readyToEncode;

    @NotNull
    private final EncodeModel successEncode;

    @Nullable
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public SelfEncode(@Nullable String str, @Nullable String str2, @NotNull EncodeModel encodeModel, @NotNull EncodeModel encodeModel2, @NotNull EncodeModel encodeModel3, @NotNull List<? extends PhoneNumber> list, @NotNull InsterstitialModel insterstitialModel) {
        Intrinsics.checkNotNullParameter(encodeModel, "readyToEncode");
        Intrinsics.checkNotNullParameter(encodeModel2, "successEncode");
        Intrinsics.checkNotNullParameter(encodeModel3, "errorEncode");
        Intrinsics.checkNotNullParameter(list, "phones");
        Intrinsics.checkNotNullParameter(insterstitialModel, "interstitial");
        this.title = str;
        this.loaderTitle = str2;
        this.readyToEncode = encodeModel;
        this.successEncode = encodeModel2;
        this.errorEncode = encodeModel3;
        this.phones = list;
        this.interstitial = insterstitialModel;
    }

    @NotNull
    public final EncodeModel getErrorEncode() {
        return this.errorEncode;
    }

    @NotNull
    public final InsterstitialModel getInterstitial() {
        return this.interstitial;
    }

    @Nullable
    public final String getLoaderTitle() {
        return this.loaderTitle;
    }

    @NotNull
    public final List<PhoneNumber> getPhones() {
        return this.phones;
    }

    @NotNull
    public final EncodeModel getReadyToEncode() {
        return this.readyToEncode;
    }

    @NotNull
    public final EncodeModel getSuccessEncode() {
        return this.successEncode;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.interfaces.Mappable
    @NotNull
    public SelfEncode toModel() {
        return this;
    }
}
