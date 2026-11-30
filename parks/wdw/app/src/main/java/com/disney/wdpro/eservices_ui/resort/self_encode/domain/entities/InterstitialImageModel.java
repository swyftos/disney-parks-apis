package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InterstitialImageModel;", "Ljava/io/Serializable;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class InterstitialImageModel implements Serializable {

    @Nullable
    private final String url;

    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialImageModel() {
        String str = null;
        this(str, 1, str);
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }

    public InterstitialImageModel(@Nullable String str) {
        this.url = str;
    }

    public /* synthetic */ InterstitialImageModel(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
