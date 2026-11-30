package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialStateModel;", "Ljava/io/Serializable;", "title", "", "primaryButtonTitle", ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPrimaryButtonTitle", "getDescription", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InsterstitialStateModel implements Serializable {

    @Nullable
    private final String description;

    @Nullable
    private final String primaryButtonTitle;

    @Nullable
    private final String title;

    public InsterstitialStateModel() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public InsterstitialStateModel(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.title = str;
        this.primaryButtonTitle = str2;
        this.description = str3;
    }

    public /* synthetic */ InsterstitialStateModel(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
