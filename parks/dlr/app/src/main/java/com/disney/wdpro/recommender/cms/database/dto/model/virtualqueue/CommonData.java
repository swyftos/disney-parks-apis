package com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/CommonData;", "", "<init>", "()V", "baseAssetPath", "", "getBaseAssetPath", "()Ljava/lang/String;", "setBaseAssetPath", "(Ljava/lang/String;)V", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class CommonData {

    @NotNull
    public static final String KEY = "common";

    @Nullable
    private String baseAssetPath;

    @Nullable
    public final String getBaseAssetPath() {
        return this.baseAssetPath;
    }

    public final void setBaseAssetPath(@Nullable String str) {
        this.baseAssetPath = str;
    }
}
