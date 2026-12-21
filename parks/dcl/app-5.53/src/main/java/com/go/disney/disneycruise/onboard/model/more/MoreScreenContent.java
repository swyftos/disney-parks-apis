package com.go.disney.disneycruise.onboard.model.more;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoreScreenContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/more/MoreScreenContent;", "", AnalyticsConstants.EVENT_ID, "", "moreScreen", "Lcom/google/gson/JsonElement;", "<init>", "(ILcom/google/gson/JsonElement;)V", "getId", "()I", "getMoreScreen", "()Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MoreScreenContent {
    private final int id;
    private final JsonElement moreScreen;

    public static /* synthetic */ MoreScreenContent copy$default(MoreScreenContent moreScreenContent, int i, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = moreScreenContent.id;
        }
        if ((i2 & 2) != 0) {
            jsonElement = moreScreenContent.moreScreen;
        }
        return moreScreenContent.copy(i, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getMoreScreen() {
        return this.moreScreen;
    }

    public final MoreScreenContent copy(int id, JsonElement moreScreen) {
        return new MoreScreenContent(id, moreScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreScreenContent)) {
            return false;
        }
        MoreScreenContent moreScreenContent = (MoreScreenContent) other;
        return this.id == moreScreenContent.id && Intrinsics.areEqual(this.moreScreen, moreScreenContent.moreScreen);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        JsonElement jsonElement = this.moreScreen;
        return iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode());
    }

    public String toString() {
        return "MoreScreenContent(id=" + this.id + ", moreScreen=" + this.moreScreen + ")";
    }

    public MoreScreenContent(int i, JsonElement jsonElement) {
        this.id = i;
        this.moreScreen = jsonElement;
    }

    public /* synthetic */ MoreScreenContent(int i, JsonElement jsonElement, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, jsonElement);
    }

    public final int getId() {
        return this.id;
    }

    public final JsonElement getMoreScreen() {
        return this.moreScreen;
    }
}
