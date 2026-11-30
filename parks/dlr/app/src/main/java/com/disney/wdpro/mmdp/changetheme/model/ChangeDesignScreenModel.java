package com.disney.wdpro.mmdp.changetheme.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ:\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u001e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/model/ChangeDesignScreenModel;", "", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "listTitle", "", "Lcom/disney/wdpro/commons/adapter/g;", "screenListComponents", "saveCtaLabel", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "component1", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "component2", "()Ljava/util/List;", "component3", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)Lcom/disney/wdpro/mmdp/changetheme/model/ChangeDesignScreenModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getListTitle", "setListTitle", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "Ljava/util/List;", "getScreenListComponents", "setScreenListComponents", "(Ljava/util/List;)V", "getSaveCtaLabel", "setSaveCtaLabel", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ChangeDesignScreenModel {

    @Nullable
    private MmdpAccessibilityText listTitle;

    @Nullable
    private MmdpAccessibilityText saveCtaLabel;

    @Nullable
    private List<? extends g> screenListComponents;

    public ChangeDesignScreenModel() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChangeDesignScreenModel copy$default(ChangeDesignScreenModel changeDesignScreenModel, MmdpAccessibilityText mmdpAccessibilityText, List list, MmdpAccessibilityText mmdpAccessibilityText2, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = changeDesignScreenModel.listTitle;
        }
        if ((i & 2) != 0) {
            list = changeDesignScreenModel.screenListComponents;
        }
        if ((i & 4) != 0) {
            mmdpAccessibilityText2 = changeDesignScreenModel.saveCtaLabel;
        }
        return changeDesignScreenModel.copy(mmdpAccessibilityText, list, mmdpAccessibilityText2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getListTitle() {
        return this.listTitle;
    }

    @Nullable
    public final List<g> component2() {
        return this.screenListComponents;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAccessibilityText getSaveCtaLabel() {
        return this.saveCtaLabel;
    }

    @NotNull
    public final ChangeDesignScreenModel copy(@Nullable MmdpAccessibilityText listTitle, @Nullable List<? extends g> screenListComponents, @Nullable MmdpAccessibilityText saveCtaLabel) {
        return new ChangeDesignScreenModel(listTitle, screenListComponents, saveCtaLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangeDesignScreenModel)) {
            return false;
        }
        ChangeDesignScreenModel changeDesignScreenModel = (ChangeDesignScreenModel) other;
        return Intrinsics.areEqual(this.listTitle, changeDesignScreenModel.listTitle) && Intrinsics.areEqual(this.screenListComponents, changeDesignScreenModel.screenListComponents) && Intrinsics.areEqual(this.saveCtaLabel, changeDesignScreenModel.saveCtaLabel);
    }

    @Nullable
    public final MmdpAccessibilityText getListTitle() {
        return this.listTitle;
    }

    @Nullable
    public final MmdpAccessibilityText getSaveCtaLabel() {
        return this.saveCtaLabel;
    }

    @Nullable
    public final List<g> getScreenListComponents() {
        return this.screenListComponents;
    }

    public int hashCode() {
        MmdpAccessibilityText mmdpAccessibilityText = this.listTitle;
        int iHashCode = (mmdpAccessibilityText == null ? 0 : mmdpAccessibilityText.hashCode()) * 31;
        List<? extends g> list = this.screenListComponents;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        MmdpAccessibilityText mmdpAccessibilityText2 = this.saveCtaLabel;
        return iHashCode2 + (mmdpAccessibilityText2 != null ? mmdpAccessibilityText2.hashCode() : 0);
    }

    public final void setListTitle(@Nullable MmdpAccessibilityText mmdpAccessibilityText) {
        this.listTitle = mmdpAccessibilityText;
    }

    public final void setSaveCtaLabel(@Nullable MmdpAccessibilityText mmdpAccessibilityText) {
        this.saveCtaLabel = mmdpAccessibilityText;
    }

    public final void setScreenListComponents(@Nullable List<? extends g> list) {
        this.screenListComponents = list;
    }

    @NotNull
    public String toString() {
        return "ChangeDesignScreenModel(listTitle=" + this.listTitle + ", screenListComponents=" + this.screenListComponents + ", saveCtaLabel=" + this.saveCtaLabel + ")";
    }

    public ChangeDesignScreenModel(@Nullable MmdpAccessibilityText mmdpAccessibilityText, @Nullable List<? extends g> list, @Nullable MmdpAccessibilityText mmdpAccessibilityText2) {
        this.listTitle = mmdpAccessibilityText;
        this.screenListComponents = list;
        this.saveCtaLabel = mmdpAccessibilityText2;
    }

    public /* synthetic */ ChangeDesignScreenModel(MmdpAccessibilityText mmdpAccessibilityText, List list, MmdpAccessibilityText mmdpAccessibilityText2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mmdpAccessibilityText, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : mmdpAccessibilityText2);
    }
}
