package com.disney.wdpro.mmdp.data.repositories.content.selectdesign;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignScreenContent;", "", "title", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "ctaButton", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getCtaButton", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpSelectYourDesignScreenContent {

    @NotNull
    private final MmdpAccessibilityText ctaButton;

    @NotNull
    private final MmdpAccessibilityText title;

    public MmdpSelectYourDesignScreenContent(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull MmdpAccessibilityText mmdpAccessibilityText2) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "title");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "ctaButton");
        this.title = mmdpAccessibilityText;
        this.ctaButton = mmdpAccessibilityText2;
    }

    public static /* synthetic */ MmdpSelectYourDesignScreenContent copy$default(MmdpSelectYourDesignScreenContent mmdpSelectYourDesignScreenContent, MmdpAccessibilityText mmdpAccessibilityText, MmdpAccessibilityText mmdpAccessibilityText2, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpSelectYourDesignScreenContent.title;
        }
        if ((i & 2) != 0) {
            mmdpAccessibilityText2 = mmdpSelectYourDesignScreenContent.ctaButton;
        }
        return mmdpSelectYourDesignScreenContent.copy(mmdpAccessibilityText, mmdpAccessibilityText2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpAccessibilityText getCtaButton() {
        return this.ctaButton;
    }

    @NotNull
    public final MmdpSelectYourDesignScreenContent copy(@NotNull MmdpAccessibilityText title, @NotNull MmdpAccessibilityText ctaButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        return new MmdpSelectYourDesignScreenContent(title, ctaButton);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpSelectYourDesignScreenContent)) {
            return false;
        }
        MmdpSelectYourDesignScreenContent mmdpSelectYourDesignScreenContent = (MmdpSelectYourDesignScreenContent) other;
        return Intrinsics.areEqual(this.title, mmdpSelectYourDesignScreenContent.title) && Intrinsics.areEqual(this.ctaButton, mmdpSelectYourDesignScreenContent.ctaButton);
    }

    @NotNull
    public final MmdpAccessibilityText getCtaButton() {
        return this.ctaButton;
    }

    @NotNull
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.ctaButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpSelectYourDesignScreenContent(title=" + this.title + ", ctaButton=" + this.ctaButton + ")";
    }
}
