package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/NetworkErrorModel;", "Ljava/io/Serializable;", "title", "", ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NetworkErrorModel implements Serializable {

    @Nullable
    private final String description;

    @Nullable
    private final String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkErrorModel() {
        String str = null;
        this(str, str, 3, str);
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public NetworkErrorModel(@Nullable String str, @Nullable String str2) {
        this.title = str;
        this.description = str2;
    }

    public /* synthetic */ NetworkErrorModel(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
