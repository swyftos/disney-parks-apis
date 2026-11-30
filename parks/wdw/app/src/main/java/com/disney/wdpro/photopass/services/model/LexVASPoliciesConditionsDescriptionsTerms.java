package com.disney.wdpro.photopass.services.model;

import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsDescriptionsTerms;", "", DineConstants.DEEP_LINK_PARAMETER_ID, "", "key", "", "text", DineCrashHelper.DINE_RESERVATION_TYPE, "usageType", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getKey", "()Ljava/lang/String;", "getText", "getType", "getUsageType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LexVASPoliciesConditionsDescriptionsTerms {
    private final long id;

    @NotNull
    private final String key;

    @NotNull
    private final String text;

    @NotNull
    private final String type;

    @NotNull
    private final String usageType;

    public LexVASPoliciesConditionsDescriptionsTerms(long j, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "text");
        Intrinsics.checkNotNullParameter(str3, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(str4, "usageType");
        this.id = j;
        this.key = str;
        this.text = str2;
        this.type = str3;
        this.usageType = str4;
    }

    public static /* synthetic */ LexVASPoliciesConditionsDescriptionsTerms copy$default(LexVASPoliciesConditionsDescriptionsTerms lexVASPoliciesConditionsDescriptionsTerms, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = lexVASPoliciesConditionsDescriptionsTerms.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = lexVASPoliciesConditionsDescriptionsTerms.key;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = lexVASPoliciesConditionsDescriptionsTerms.text;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = lexVASPoliciesConditionsDescriptionsTerms.type;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = lexVASPoliciesConditionsDescriptionsTerms.usageType;
        }
        return lexVASPoliciesConditionsDescriptionsTerms.copy(j2, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUsageType() {
        return this.usageType;
    }

    @NotNull
    public final LexVASPoliciesConditionsDescriptionsTerms copy(long id, @NotNull String key, @NotNull String text, @NotNull String type, @NotNull String usageType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(usageType, "usageType");
        return new LexVASPoliciesConditionsDescriptionsTerms(id, key, text, type, usageType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexVASPoliciesConditionsDescriptionsTerms)) {
            return false;
        }
        LexVASPoliciesConditionsDescriptionsTerms lexVASPoliciesConditionsDescriptionsTerms = (LexVASPoliciesConditionsDescriptionsTerms) other;
        return this.id == lexVASPoliciesConditionsDescriptionsTerms.id && Intrinsics.areEqual(this.key, lexVASPoliciesConditionsDescriptionsTerms.key) && Intrinsics.areEqual(this.text, lexVASPoliciesConditionsDescriptionsTerms.text) && Intrinsics.areEqual(this.type, lexVASPoliciesConditionsDescriptionsTerms.type) && Intrinsics.areEqual(this.usageType, lexVASPoliciesConditionsDescriptionsTerms.usageType);
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUsageType() {
        return this.usageType;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.key.hashCode()) * 31) + this.text.hashCode()) * 31) + this.type.hashCode()) * 31) + this.usageType.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASPoliciesConditionsDescriptionsTerms(id=" + this.id + ", key=" + this.key + ", text=" + this.text + ", type=" + this.type + ", usageType=" + this.usageType + ")";
    }
}
