package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "assetId", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getText", "getTextAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCmsTextWithIcon implements MagicAccessDocumentValidation {

    @Nullable
    private final String assetId;

    @Nullable
    private final String text;

    @Nullable
    private final String textAccessibility;

    public OrionCmsTextWithIcon(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.assetId = str;
        this.text = str2;
        this.textAccessibility = str3;
    }

    public static /* synthetic */ OrionCmsTextWithIcon copy$default(OrionCmsTextWithIcon orionCmsTextWithIcon, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionCmsTextWithIcon.assetId;
        }
        if ((i & 2) != 0) {
            str2 = orionCmsTextWithIcon.text;
        }
        if ((i & 4) != 0) {
            str3 = orionCmsTextWithIcon.textAccessibility;
        }
        return orionCmsTextWithIcon.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    @NotNull
    public final OrionCmsTextWithIcon copy(@Nullable String assetId, @Nullable String text, @Nullable String textAccessibility) {
        return new OrionCmsTextWithIcon(assetId, text, textAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCmsTextWithIcon)) {
            return false;
        }
        OrionCmsTextWithIcon orionCmsTextWithIcon = (OrionCmsTextWithIcon) other;
        return Intrinsics.areEqual(this.assetId, orionCmsTextWithIcon.assetId) && Intrinsics.areEqual(this.text, orionCmsTextWithIcon.text) && Intrinsics.areEqual(this.textAccessibility, orionCmsTextWithIcon.textAccessibility);
    }

    @Nullable
    public final String getAssetId() {
        return this.assetId;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    public int hashCode() {
        String str = this.assetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textAccessibility;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.assetId;
        if (str == null || str.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("assetId");
        }
        String str2 = this.text;
        return (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT) : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "OrionCmsTextWithIcon(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
    }
}
