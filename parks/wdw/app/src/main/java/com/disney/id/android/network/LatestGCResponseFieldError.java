package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/network/LatestGCResponseFieldError;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "category", "inputName", UXProxyConstants.FlowControl.CONTENT_KEY, "Lcom/disney/id/android/network/LatestGCResponseErrorContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/network/LatestGCResponseErrorContent;)V", "getCode", "()Ljava/lang/String;", "getCategory", "getInputName", "getContent", "()Lcom/disney/id/android/network/LatestGCResponseErrorContent;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LatestGCResponseFieldError {
    public static final int $stable = 0;

    @SerializedName("category")
    @Nullable
    private final String category;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    @Nullable
    private final String code;

    @SerializedName(UXProxyConstants.FlowControl.CONTENT_KEY)
    @Nullable
    private final LatestGCResponseErrorContent content;

    @SerializedName("inputName")
    @Nullable
    private final String inputName;

    public LatestGCResponseFieldError() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ LatestGCResponseFieldError copy$default(LatestGCResponseFieldError latestGCResponseFieldError, String str, String str2, String str3, LatestGCResponseErrorContent latestGCResponseErrorContent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = latestGCResponseFieldError.code;
        }
        if ((i & 2) != 0) {
            str2 = latestGCResponseFieldError.category;
        }
        if ((i & 4) != 0) {
            str3 = latestGCResponseFieldError.inputName;
        }
        if ((i & 8) != 0) {
            latestGCResponseErrorContent = latestGCResponseFieldError.content;
        }
        return latestGCResponseFieldError.copy(str, str2, str3, latestGCResponseErrorContent);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInputName() {
        return this.inputName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LatestGCResponseErrorContent getContent() {
        return this.content;
    }

    @NotNull
    public final LatestGCResponseFieldError copy(@Nullable String code, @Nullable String category, @Nullable String inputName, @Nullable LatestGCResponseErrorContent content) {
        return new LatestGCResponseFieldError(code, category, inputName, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestGCResponseFieldError)) {
            return false;
        }
        LatestGCResponseFieldError latestGCResponseFieldError = (LatestGCResponseFieldError) other;
        return Intrinsics.areEqual(this.code, latestGCResponseFieldError.code) && Intrinsics.areEqual(this.category, latestGCResponseFieldError.category) && Intrinsics.areEqual(this.inputName, latestGCResponseFieldError.inputName) && Intrinsics.areEqual(this.content, latestGCResponseFieldError.content);
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final LatestGCResponseErrorContent getContent() {
        return this.content;
    }

    @Nullable
    public final String getInputName() {
        return this.inputName;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inputName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LatestGCResponseErrorContent latestGCResponseErrorContent = this.content;
        return iHashCode3 + (latestGCResponseErrorContent != null ? latestGCResponseErrorContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LatestGCResponseFieldError(code=" + this.code + ", category=" + this.category + ", inputName=" + this.inputName + ", content=" + this.content + ")";
    }

    public LatestGCResponseFieldError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable LatestGCResponseErrorContent latestGCResponseErrorContent) {
        this.code = str;
        this.category = str2;
        this.inputName = str3;
        this.content = latestGCResponseErrorContent;
    }

    public /* synthetic */ LatestGCResponseFieldError(String str, String str2, String str3, LatestGCResponseErrorContent latestGCResponseErrorContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : latestGCResponseErrorContent);
    }
}
