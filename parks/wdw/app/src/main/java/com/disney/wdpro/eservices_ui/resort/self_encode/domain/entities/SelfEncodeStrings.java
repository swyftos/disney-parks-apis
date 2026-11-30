package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001BC\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\b\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeStrings;", "Ljava/io/Serializable;", "title", "", "loaderTitle", "readyToEncode", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;", "successEncode", "errorEncode", "interstitial", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;)V", "getTitle", "()Ljava/lang/String;", "getLoaderTitle", "getReadyToEncode", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;", "getSuccessEncode", "getErrorEncode", "getInterstitial", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SelfEncodeStrings implements Serializable {

    @NotNull
    private final EncodeModel errorEncode;

    @NotNull
    private final InsterstitialModel interstitial;

    @Nullable
    private final String loaderTitle;

    @NotNull
    private final EncodeModel readyToEncode;

    @NotNull
    private final EncodeModel successEncode;

    @Nullable
    private final String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelfEncodeStrings(@NotNull EncodeModel encodeModel, @NotNull EncodeModel encodeModel2, @NotNull EncodeModel encodeModel3) {
        this(null, null, encodeModel, encodeModel2, encodeModel3, null, 35, null);
        Intrinsics.checkNotNullParameter(encodeModel, "readyToEncode");
        Intrinsics.checkNotNullParameter(encodeModel2, "successEncode");
        Intrinsics.checkNotNullParameter(encodeModel3, "errorEncode");
    }

    @NotNull
    public EncodeModel getErrorEncode() {
        return this.errorEncode;
    }

    @NotNull
    public InsterstitialModel getInterstitial() {
        return this.interstitial;
    }

    @Nullable
    public String getLoaderTitle() {
        return this.loaderTitle;
    }

    @NotNull
    public EncodeModel getReadyToEncode() {
        return this.readyToEncode;
    }

    @NotNull
    public EncodeModel getSuccessEncode() {
        return this.successEncode;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelfEncodeStrings(@Nullable String str, @NotNull EncodeModel encodeModel, @NotNull EncodeModel encodeModel2, @NotNull EncodeModel encodeModel3) {
        this(str, null, encodeModel, encodeModel2, encodeModel3, null, 34, null);
        Intrinsics.checkNotNullParameter(encodeModel, "readyToEncode");
        Intrinsics.checkNotNullParameter(encodeModel2, "successEncode");
        Intrinsics.checkNotNullParameter(encodeModel3, "errorEncode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelfEncodeStrings(@Nullable String str, @Nullable String str2, @NotNull EncodeModel encodeModel, @NotNull EncodeModel encodeModel2, @NotNull EncodeModel encodeModel3) {
        this(str, str2, encodeModel, encodeModel2, encodeModel3, null, 32, null);
        Intrinsics.checkNotNullParameter(encodeModel, "readyToEncode");
        Intrinsics.checkNotNullParameter(encodeModel2, "successEncode");
        Intrinsics.checkNotNullParameter(encodeModel3, "errorEncode");
    }

    @JvmOverloads
    public SelfEncodeStrings(@Nullable String str, @Nullable String str2, @NotNull EncodeModel encodeModel, @NotNull EncodeModel encodeModel2, @NotNull EncodeModel encodeModel3, @NotNull InsterstitialModel insterstitialModel) {
        Intrinsics.checkNotNullParameter(encodeModel, "readyToEncode");
        Intrinsics.checkNotNullParameter(encodeModel2, "successEncode");
        Intrinsics.checkNotNullParameter(encodeModel3, "errorEncode");
        Intrinsics.checkNotNullParameter(insterstitialModel, "interstitial");
        this.title = str;
        this.loaderTitle = str2;
        this.readyToEncode = encodeModel;
        this.successEncode = encodeModel2;
        this.errorEncode = encodeModel3;
        this.interstitial = insterstitialModel;
    }

    public /* synthetic */ SelfEncodeStrings(String str, String str2, EncodeModel encodeModel, EncodeModel encodeModel2, EncodeModel encodeModel3, InsterstitialModel insterstitialModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, encodeModel, encodeModel2, encodeModel3, (i & 32) != 0 ? new InsterstitialModel(null, null, null, null, 15, null) : insterstitialModel);
    }
}
