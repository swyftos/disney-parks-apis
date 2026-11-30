package com.disney.wdpro.commerce.admissionsoverview.ui.model;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\n\"\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/GeneralLoaderItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "text", "<init>", "(Ljava/lang/String;)V", "", "imageSrc", "(Ljava/lang/String;I)V", "getViewType", "()I", "I", "getImageSrc", "setImageSrc", "(I)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeneralLoaderItem implements g {
    private int imageSrc;

    @NotNull
    private String text;

    public GeneralLoaderItem(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
    }

    public final int getImageSrc() {
        return this.imageSrc;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 3;
    }

    public final void setImageSrc(int i) {
        this.imageSrc = i;
    }

    public final void setText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public GeneralLoaderItem(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.imageSrc = i;
    }
}
