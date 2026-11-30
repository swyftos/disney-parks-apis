package com.disney.wdpro.mmdp.data.model.common;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;", "", "urlPath", "", "resourceId", "", "placeholderFont", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpPeptasiaFontHolder;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/mmdp/data/model/common/MmdpPeptasiaFontHolder;)V", "getUrlPath", "()Ljava/lang/String;", "getResourceId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPlaceholderFont", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpPeptasiaFontHolder;", "component1", "component2", "component3", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/mmdp/data/model/common/MmdpPeptasiaFontHolder;)Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;", "equals", "", "other", "hashCode", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpImageHolder {

    @Nullable
    private final MmdpPeptasiaFontHolder placeholderFont;

    @Nullable
    private final Integer resourceId;

    @Nullable
    private final String urlPath;

    public MmdpImageHolder() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MmdpImageHolder copy$default(MmdpImageHolder mmdpImageHolder, String str, Integer num, MmdpPeptasiaFontHolder mmdpPeptasiaFontHolder, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpImageHolder.urlPath;
        }
        if ((i & 2) != 0) {
            num = mmdpImageHolder.resourceId;
        }
        if ((i & 4) != 0) {
            mmdpPeptasiaFontHolder = mmdpImageHolder.placeholderFont;
        }
        return mmdpImageHolder.copy(str, num, mmdpPeptasiaFontHolder);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrlPath() {
        return this.urlPath;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getResourceId() {
        return this.resourceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpPeptasiaFontHolder getPlaceholderFont() {
        return this.placeholderFont;
    }

    @NotNull
    public final MmdpImageHolder copy(@Nullable String urlPath, @Nullable Integer resourceId, @Nullable MmdpPeptasiaFontHolder placeholderFont) {
        return new MmdpImageHolder(urlPath, resourceId, placeholderFont);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpImageHolder)) {
            return false;
        }
        MmdpImageHolder mmdpImageHolder = (MmdpImageHolder) other;
        return Intrinsics.areEqual(this.urlPath, mmdpImageHolder.urlPath) && Intrinsics.areEqual(this.resourceId, mmdpImageHolder.resourceId) && Intrinsics.areEqual(this.placeholderFont, mmdpImageHolder.placeholderFont);
    }

    @Nullable
    public final MmdpPeptasiaFontHolder getPlaceholderFont() {
        return this.placeholderFont;
    }

    @Nullable
    public final Integer getResourceId() {
        return this.resourceId;
    }

    @Nullable
    public final String getUrlPath() {
        return this.urlPath;
    }

    public int hashCode() {
        String str = this.urlPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.resourceId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        MmdpPeptasiaFontHolder mmdpPeptasiaFontHolder = this.placeholderFont;
        return iHashCode2 + (mmdpPeptasiaFontHolder != null ? mmdpPeptasiaFontHolder.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MmdpImageHolder(urlPath=" + this.urlPath + ", resourceId=" + this.resourceId + ", placeholderFont=" + this.placeholderFont + ")";
    }

    public MmdpImageHolder(@Nullable String str, @Nullable Integer num, @Nullable MmdpPeptasiaFontHolder mmdpPeptasiaFontHolder) {
        this.urlPath = str;
        this.resourceId = num;
        this.placeholderFont = mmdpPeptasiaFontHolder;
    }

    public /* synthetic */ MmdpImageHolder(String str, Integer num, MmdpPeptasiaFontHolder mmdpPeptasiaFontHolder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : mmdpPeptasiaFontHolder);
    }
}
