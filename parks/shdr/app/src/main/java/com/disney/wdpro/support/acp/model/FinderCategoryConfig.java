package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003JU\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FinderCategoryConfig;", "Ljava/io/Serializable;", "name", "", "image", "disabledImage", "order", "", ConfigurationName.KEY, "enable", "", "displayIn", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/util/List;)V", "getName", "()Ljava/lang/String;", "getImage", "getDisabledImage", "getOrder", "()I", "getKey", "getEnable", "()Z", "getDisplayIn", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinderCategoryConfig implements Serializable {
    private final String disabledImage;
    private final List<String> displayIn;
    private final boolean enable;
    private final String image;
    private final String key;
    private final String name;
    private final int order;

    public FinderCategoryConfig(String name, String image, String disabledImage, int i, String key, boolean z, List<String> displayIn) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(disabledImage, "disabledImage");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(displayIn, "displayIn");
        this.name = name;
        this.image = image;
        this.disabledImage = disabledImage;
        this.order = i;
        this.key = key;
        this.enable = z;
        this.displayIn = displayIn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinderCategoryConfig copy$default(FinderCategoryConfig finderCategoryConfig, String str, String str2, String str3, int i, String str4, boolean z, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = finderCategoryConfig.name;
        }
        if ((i2 & 2) != 0) {
            str2 = finderCategoryConfig.image;
        }
        if ((i2 & 4) != 0) {
            str3 = finderCategoryConfig.disabledImage;
        }
        if ((i2 & 8) != 0) {
            i = finderCategoryConfig.order;
        }
        if ((i2 & 16) != 0) {
            str4 = finderCategoryConfig.key;
        }
        if ((i2 & 32) != 0) {
            z = finderCategoryConfig.enable;
        }
        if ((i2 & 64) != 0) {
            list = finderCategoryConfig.displayIn;
        }
        boolean z2 = z;
        List list2 = list;
        String str5 = str4;
        String str6 = str3;
        return finderCategoryConfig.copy(str, str2, str6, i, str5, z2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisabledImage() {
        return this.disabledImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> component7() {
        return this.displayIn;
    }

    public final FinderCategoryConfig copy(String name, String image, String disabledImage, int order, String key, boolean enable, List<String> displayIn) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(disabledImage, "disabledImage");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(displayIn, "displayIn");
        return new FinderCategoryConfig(name, image, disabledImage, order, key, enable, displayIn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderCategoryConfig)) {
            return false;
        }
        FinderCategoryConfig finderCategoryConfig = (FinderCategoryConfig) other;
        return Intrinsics.areEqual(this.name, finderCategoryConfig.name) && Intrinsics.areEqual(this.image, finderCategoryConfig.image) && Intrinsics.areEqual(this.disabledImage, finderCategoryConfig.disabledImage) && this.order == finderCategoryConfig.order && Intrinsics.areEqual(this.key, finderCategoryConfig.key) && this.enable == finderCategoryConfig.enable && Intrinsics.areEqual(this.displayIn, finderCategoryConfig.displayIn);
    }

    public final String getDisabledImage() {
        return this.disabledImage;
    }

    public final List<String> getDisplayIn() {
        return this.displayIn;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public int hashCode() {
        return (((((((((((this.name.hashCode() * 31) + this.image.hashCode()) * 31) + this.disabledImage.hashCode()) * 31) + Integer.hashCode(this.order)) * 31) + this.key.hashCode()) * 31) + Boolean.hashCode(this.enable)) * 31) + this.displayIn.hashCode();
    }

    public String toString() {
        return "FinderCategoryConfig(name=" + this.name + ", image=" + this.image + ", disabledImage=" + this.disabledImage + ", order=" + this.order + ", key=" + this.key + ", enable=" + this.enable + ", displayIn=" + this.displayIn + ")";
    }
}
